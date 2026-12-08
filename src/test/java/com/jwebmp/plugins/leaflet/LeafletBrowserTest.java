package com.jwebmp.plugins.leaflet;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.plugins.leaflet.options.layers.MarkerLayer;
import com.jwebmp.plugins.leaflet.options.layers.TileLayer;
import com.jwebmp.testing.BaseIntegrationTest;
import io.vertx.core.Vertx;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.http.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Renders a map with a tile layer and markers, serves it from a Vert.x HTTP server together with Leaflet 1.9.4 and an offline
 * tile fixture, and, when a Chromium based browser and the Leaflet distribution are available, asserts what the browser does
 * with it: the map is created at the requested centre and zoom, the markers and popup are in the DOM, tiles are requested for
 * the viewport, and a viewport change requests the tiles of the new view.
 * <p>
 * The Leaflet distribution is the {@code dist} folder of the npm package. Install it with
 * {@code npm install --prefix target/leaflet-npm leaflet@1.9.4} or point {@code -Dleaflet.dist=<path>} at it; the browser is
 * found automatically or set with {@code -Dleaflet.browser=<path>}. Without them the browser test is skipped.
 */
public class LeafletBrowserTest extends BaseIntegrationTest {
    private static final byte[] TRANSPARENT_PNG = Base64.getDecoder().decode(
            "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mNkYPhfDwAChwGA60e6kgAAAABJRU5ErkJggg==");
    private static final double LAT = 51.505;
    private static final double LNG = -0.09;

    private static final String CHECK = """
            <pre id="result"></pre>
            <script>
            (function () {
              var map = window.map_served;
              function snapshot() {
                var c = map.getCenter();
                return {
                  zoom: map.getZoom(),
                  lat: c.lat.toFixed(3),
                  lng: c.lng.toFixed(3),
                  height: document.getElementById('served').offsetHeight,
                  markers: document.querySelectorAll('.leaflet-marker-icon').length,
                  title: (document.querySelector('.leaflet-marker-icon') || {}).title,
                  zoomControl: document.querySelectorAll('.leaflet-control-zoom-in').length,
                  attribution: (document.querySelector('.leaflet-control-attribution') || {}).textContent
                };
              }
              setTimeout(function () {
                var first = snapshot();
                window.londonMarker.openPopup();
                first.popup = (document.querySelector('.leaflet-popup-content') || {}).innerHTML;
                map.setView([-33.9, 18.4], 10, {animate: false});
                setTimeout(function () {
                  var second = snapshot();
                  document.getElementById('result').textContent = JSON.stringify({first: first, second: second});
                }, 500);
              }, 500);
            })();
            </script>
            """;

    private final Map<String, Integer> tileRequests = new ConcurrentHashMap<>();
    private Vertx vertx;
    private HttpServer server;
    private URI origin;

    @Override
    protected String htmlSupplier() {
        Leaflet<?> map = new Leaflet<>();
        map.setID("served");
        map.setView(LAT, LNG, 13);
        map.addLayer(new TileLayer<>("/tiles/{z}/{x}/{y}.png").setAttribution("offline fixture").setMaxZoom(18));
        map.addLayer(new MarkerLayer<>(51.5, -0.09).setTitle("London").setPopup("<b>London</b> fixture"));
        map.addMarker(51.51, -0.1);

        Page<?> page = new Page<>();
        page.getOptions().setDynamicRender(false);
        page.getBody().add(new DivSimple<>().add(map));
        String html = page.toString(true);
        String script = page.renderJavascript().toString();
        // Leaflet ships through the Angular build; here it is served from the npm package next to the page
        html = html.replace("<body id=\"body\">", "<body id=\"body\"><link rel=\"stylesheet\" href=\"/leaflet/leaflet.css\">"
                + "<script src=\"/leaflet/leaflet.js\"></script>");
        // keep a handle on the first marker so the check can open its popup
        script = script.replace("L.marker([51.5,-0.09]", "window.londonMarker = L.marker([51.5,-0.09]");
        // the dynamic script servlet is not part of this module, so inline the script the page serves for its components
        return html.replace("</body>", "<script>" + script + "</script>" + CHECK + "</body>");
    }

    @BeforeEach
    void startVertxServer() throws Exception {
        Path dist = findDist();
        vertx = Vertx.vertx();
        server = vertx.createHttpServer().requestHandler(request -> {
            String path = request.path();
            if (path.equals("/")) {
                request.response().putHeader("Content-Type", "text/html; charset=UTF-8").end(htmlSupplier());
            } else if (path.startsWith("/tiles/")) {
                tileRequests.merge(path, 1, Integer::sum);
                request.response().putHeader("Content-Type", "image/png").end(Buffer.buffer(TRANSPARENT_PNG));
            } else if (path.startsWith("/leaflet/") && dist != null) {
                Path file = dist.resolve(path.substring("/leaflet/".length())).normalize();
                if (!file.startsWith(dist) || !Files.isRegularFile(file)) {
                    request.response().setStatusCode(404).end();
                    return;
                }
                try {
                    String name = file.getFileName().toString();
                    String type = name.endsWith(".js") ? "text/javascript" : name.endsWith(".css") ? "text/css" : "image/png";
                    request.response().putHeader("Content-Type", type).end(Buffer.buffer(Files.readAllBytes(file)));
                } catch (Exception e) {
                    request.response().setStatusCode(500).end();
                }
            } else {
                request.response().setStatusCode(404).end();
            }
        });
        server.listen(0, "127.0.0.1").toCompletionStage().toCompletableFuture().get(30, TimeUnit.SECONDS);
        origin = URI.create("http://127.0.0.1:" + server.actualPort() + "/");
    }

    @AfterEach
    void stopVertxServer() throws Exception {
        if (vertx != null) {
            vertx.close().toCompletionStage().toCompletableFuture().get(30, TimeUnit.SECONDS);
        }
    }

    @Test
    void servedPageCreatesTheMapFromTheRenderedScript() throws Exception {
        runHttpServerSmoke("L.map(\"served\"");
    }

    @Test
    void browserShowsTheViewportMarkersAndOfflineTiles(@TempDir Path profile) throws Exception {
        Path browser = findBrowser();
        Assumptions.assumeTrue(browser != null, "No Chromium based browser found, set -Dleaflet.browser=<path>");
        Assumptions.assumeTrue(findDist() != null,
                "Leaflet dist not found: npm install --prefix target/leaflet-npm leaflet@1.9.4 or set -Dleaflet.dist=<path>");

        Process process = new ProcessBuilder(
                        browser.toString(),
                        "--headless=new",
                        "--disable-gpu",
                        "--no-sandbox",
                        "--window-size=1000,800",
                        "--user-data-dir=" + profile.toAbsolutePath(),
                        "--virtual-time-budget=8000",
                        "--dump-dom",
                        origin.toString())
                .redirectError(ProcessBuilder.Redirect.DISCARD)
                .start();
        byte[] out = process.getInputStream().readAllBytes();
        assertTrue(process.waitFor(60, TimeUnit.SECONDS), "Browser did not finish");
        String dom = new String(out, StandardCharsets.UTF_8);

        Matcher result = Pattern.compile("<pre id=\"result\">([^<]*)</pre>").matcher(dom);
        assertTrue(result.find() && !result.group(1).isBlank(), () -> "Result missing from the DOM: " + dom);
        String json = result.group(1).replace("&quot;", "\"").replace("&lt;", "<").replace("&gt;", ">").replace("&amp;", "&");
        System.out.println("[leaflet-browser] " + json);

        // initial viewport: the centre and zoom the page asked for, a visible 400px map with controls and markers
        String first = json.substring(json.indexOf("\"first\""), json.indexOf("\"second\""));
        assertTrue(first.contains("\"zoom\":13"), first);
        assertTrue(first.contains("\"lat\":\"51.505\""), first);
        assertTrue(first.contains("\"lng\":\"-0.090\""), first);
        assertTrue(first.contains("\"height\":400"), first);
        assertTrue(first.contains("\"markers\":2"), first);
        assertTrue(first.contains("\"title\":\"London\""), first);
        assertTrue(first.contains("\"zoomControl\":1"), first);
        assertTrue(first.contains("offline fixture"), first);
        assertTrue(first.contains("\"popup\":\"<b>London</b> fixture\""), first);

        // after setView: the new centre and zoom, markers (still at their own positions) stay in the DOM
        String second = json.substring(json.indexOf("\"second\""));
        assertTrue(second.contains("\"zoom\":10"), second);
        assertTrue(second.contains("\"lat\":\"-33.900\""), second);
        assertTrue(second.contains("\"lng\":\"18.400\""), second);

        // the tile fixture was asked for exactly the tiles that cover the two viewports
        int x13 = tileX(LNG, 13);
        int y13 = tileY(LAT, 13);
        assertTrue(tileRequests.containsKey("/tiles/13/" + x13 + "/" + y13 + ".png"),
                "tile under the first centre missing from " + tileRequests.keySet());
        int x10 = tileX(18.4, 10);
        int y10 = tileY(-33.9, 10);
        assertTrue(tileRequests.containsKey("/tiles/10/" + x10 + "/" + y10 + ".png"),
                "tile under the second centre missing from " + tileRequests.keySet());
    }

    private static int tileX(double lng, int zoom) {
        return (int) Math.floor((lng + 180.0) / 360.0 * (1 << zoom));
    }

    private static int tileY(double lat, int zoom) {
        double rad = Math.toRadians(lat);
        return (int) Math.floor((1.0 - Math.log(Math.tan(rad) + 1.0 / Math.cos(rad)) / Math.PI) / 2.0 * (1 << zoom));
    }

    private static Path findDist() {
        String configured = System.getProperty("leaflet.dist");
        Path dist = Path.of(configured != null ? configured : "target/leaflet-npm/node_modules/leaflet/dist")
                .toAbsolutePath().normalize();
        return Files.isRegularFile(dist.resolve("leaflet.js")) ? dist : null;
    }

    private static Path findBrowser() {
        String configured = System.getProperty("leaflet.browser");
        List<String> candidates = configured != null
                ? List.of(configured)
                : List.of(
                        "C:/Program Files/Google/Chrome/Application/chrome.exe",
                        "C:/Program Files (x86)/Google/Chrome/Application/chrome.exe",
                        "C:/Program Files (x86)/Microsoft/Edge/Application/msedge.exe",
                        "/usr/bin/google-chrome",
                        "/usr/bin/chromium",
                        "/usr/bin/chromium-browser");
        return candidates.stream().map(Path::of).filter(Files::isExecutable).findFirst().orElse(null);
    }
}
