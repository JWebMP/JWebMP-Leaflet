package com.jwebmp.plugins.leaflet;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.generics.LatitudeLongitueArray;
import com.jwebmp.plugins.leaflet.options.CRS;
import com.jwebmp.plugins.leaflet.options.LatitudeLongitudeBounds;
import com.jwebmp.plugins.leaflet.options.layers.MarkerLayer;
import com.jwebmp.plugins.leaflet.options.layers.TileLayer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Renders the map through the real page entry point and asserts on the observable output: the markup the page serves and the
 * script the page serves for its components.
 */
class LeafletRenderTest {

    private static Page<?> pageWith(Leaflet<?> map) {
        Page<?> page = new Page<>();
        page.getOptions().setDynamicRender(false);
        page.getBody().add(new DivSimple<>().add(map));
        return page;
    }

    private static String html(Leaflet<?> map) {
        return pageWith(map).toString(true);
    }

    private static String script(Leaflet<?> map) {
        return pageWith(map).renderJavascript().toString();
    }

    @Test
    void rendersTheContainerWithItsIdAndHeight() {
        Leaflet<?> map = new Leaflet<>();
        map.setID("map1");

        String html = html(map);

        assertTrue(html.contains("<div id=\"map1\""), html);
        assertTrue(html.contains("height:400px") || html.contains("height: 400px"), html);
    }

    @Test
    void theContainerKeepsItsIdWithoutSettingOne() {
        // the map is created from the element id, so a generated id has to be rendered as well
        Leaflet<?> map = new Leaflet<>();

        String html = html(map);

        assertTrue(html.contains("id=\"" + map.getID() + "\""), html);
        assertTrue(script(map).contains("L.map(\"" + map.getID() + "\""));
    }

    @Test
    void heightCanBeOverridden() {
        Leaflet<?> map = new Leaflet<>();
        map.setID("tall");
        map.getCss().getDimensions().setHeight(720);

        String html = html(map);

        assertTrue(html.contains("720px"), html);
        assertFalse(html.contains("400px"), html);
    }

    @Test
    void viewportAndOptionsAreSerialisedForLMap() {
        Leaflet<?> map = new Leaflet<>();
        map.setID("m");
        map.setView(51.505, -0.09, 13);
        map.getOptions()
           .setZoomControl(false)
           .setDragging(true)
           .setZoomSnap(0.5)
           .setMinZoom(3)
           .setMaxZoom(18)
           .setMaxBoundsViscosity(1.0)
           .setMaxBounds(new LatitudeLongitudeBounds<>().add(50.0, -1.0).add(52.0, 1.0));

        String js = script(map);

        assertTrue(js.contains("window.map_m = L.map(\"m\", {"), js);
        assertTrue(js.contains("\"center\" : [51.505,-0.09]"), js);
        assertTrue(js.contains("\"zoom\" : 13"), js);
        assertTrue(js.contains("\"zoomControl\" : false"), js);
        assertTrue(js.contains("\"dragging\" : true"), js);
        assertTrue(js.contains("\"zoomSnap\" : 0.5"), js);
        assertTrue(js.contains("\"minZoom\" : 3"), js);
        assertTrue(js.contains("\"maxZoom\" : 18"), js);
        assertTrue(js.contains("\"maxBoundsViscosity\" : 1.0"), js);
        assertTrue(js.contains("\"maxBounds\" : [ [50.0,-1.0], [52.0,1.0] ]"), js);
        // layers and crs are not plain options
        assertFalse(js.contains("\"layers\""), js);
        assertFalse(js.contains("\"crs\""), js);
    }

    @Test
    void emptyOptionsStillCreateTheMap() {
        Leaflet<?> map = new Leaflet<>();
        map.setID("bare");

        assertTrue(script(map).contains("window.map_bare = L.map(\"bare\", {})"), script(map));
    }

    @Test
    void crsIsRenderedAsTheLeafletObjectNotAString() {
        Leaflet<?> map = new Leaflet<>();
        map.setID("crs");
        map.getOptions().setCrs(CRS.EPSG4326).setZoom(2);

        String js = script(map);

        assertTrue(js.contains("{crs:L.CRS.EPSG4326}"), js);
        assertFalse(js.contains("\"L.CRS"), js);
    }

    @Test
    void markersAndTileLayersAreAddedToTheMap() {
        Leaflet<?> map = new Leaflet<>();
        map.setID("lay");
        map.setView(51.505, -0.09, 13);
        map.addLayer(new TileLayer<>("/tiles/{z}/{x}/{y}.png").setAttribution("fixture").setMaxZoom(19).setOpacity(0.8));
        map.addLayer(new MarkerLayer<>(51.5, -0.09).setTitle("London").setDraggable(true).setPopup("<b>London</b>"));
        map.addMarker(51.51, -0.1);

        String js = script(map);

        assertTrue(js.contains("L.tileLayer(\"/tiles/{z}/{x}/{y}.png\",{"), js);
        assertTrue(js.contains("\"attribution\" : \"fixture\""), js);
        assertTrue(js.contains("\"maxZoom\" : 19"), js);
        assertTrue(js.contains(").addTo(window.map_lay);"), js);
        assertTrue(js.contains("L.marker([51.5,-0.09],{"), js);
        assertTrue(js.contains("\"title\" : \"London\""), js);
        assertTrue(js.contains("\"draggable\" : true"), js);
        assertTrue(js.contains(".bindPopup(\"\\u003cb\\u003eLondon\\u003c/b\\u003e\")"), js);
        assertTrue(js.contains("L.marker([51.51,-0.1],{})"), js);
        // the tile layer is created before the markers, so markers sit on top of the tiles
        assertTrue(js.indexOf("L.tileLayer") < js.indexOf("L.marker"), js);
        // the tile url is not an option passed to Leaflet
        assertFalse(js.contains("urlTemplate"), js);
    }

    @Test
    void fitBoundsIsAppliedAfterTheMapIsCreated() {
        Leaflet<?> map = new Leaflet<>();
        map.setID("fit");
        map.fitBounds(new LatitudeLongitudeBounds<>().add(-34.0, 18.0).add(-33.0, 19.0));

        String js = script(map);

        assertTrue(js.contains("window.map_fit.fitBounds([[-34.0,18.0],[-33.0,19.0]]);"), js);
        assertTrue(js.indexOf("L.map") < js.indexOf("fitBounds"), js);
    }

    @Test
    void textIsEscapedSoItCannotBreakOutOfTheScript() {
        Leaflet<?> map = new Leaflet<>();
        map.setID("esc");
        map.addLayer(new MarkerLayer<>(1, 1).setTitle("a\"b\\c").setPopup("</script><script>alert(1)</script>\u2028"));

        String js = script(map);

        assertFalse(js.contains("</script>"), js);
        assertFalse(js.contains("<script>"), js);
        assertTrue(js.contains("\\u003c/script\\u003e"), js);
        assertTrue(js.contains("\\u2028"), js);
        assertTrue(js.contains("\"title\" : \"a\\\"b\\\\c\""), js);
    }

    @Test
    void renderingAgainPicksUpOptionsChangedAfterTheFirstRender() {
        Leaflet<?> map = new Leaflet<>();
        map.setID("again");
        assertTrue(script(map).contains("L.map(\"again\", {})"));

        map.setView(10, 20, 5);

        assertTrue(script(map).contains("\"center\" : [10.0,20.0]"), script(map));
    }

    @Test
    void identifiersFromComponentIdsAreSafe() {
        assertEquals("map_a_b_c", LeafletFeature.mapVariable("a-b.c"));
        Leaflet<?> map = new Leaflet<>();
        map.setID("my-map");

        String js = script(map);

        assertTrue(js.contains("window.map_my_map = L.map(\"my-map\""), js);
    }

    @Test
    void centreAcceptsTheBoundaryCoordinates() {
        Leaflet<?> map = new Leaflet<>();
        map.setID("edge");
        map.getOptions().setCenter(new LatitudeLongitueArray(-90.0, 180.0)).setZoom(0);

        assertTrue(script(map).contains("\"center\" : [-90.0,180.0]"), script(map));
        assertTrue(script(map).contains("\"zoom\" : 0"), script(map));
    }
}
