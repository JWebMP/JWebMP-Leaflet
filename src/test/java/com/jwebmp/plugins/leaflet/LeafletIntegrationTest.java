package com.jwebmp.plugins.leaflet;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.plugins.leaflet.options.layers.MarkerLayer;
import com.jwebmp.testing.BaseIntegrationTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Serves a rendered page over HTTP using the shared testlib fixture and asserts on the fetched response body.
 */
class LeafletIntegrationTest extends BaseIntegrationTest {

    @Override
    protected String htmlSupplier() {
        Leaflet<?> map = new Leaflet<>();
        map.setID("served");
        map.setView(51.505, -0.09, 13);
        map.addTileLayer("/tiles/{z}/{x}/{y}.png");
        map.addLayer(new MarkerLayer<>(51.5, -0.09).setTitle("London"));

        Page<?> page = new Page<>();
        page.getOptions().setDynamicRender(false);
        page.getBody().add(new DivSimple<>().add(map));
        // the dynamic script servlet is not part of this module, so inline the script the page serves for its components
        return page.toString(true).replace("</body>", "<script>" + page.renderJavascript() + "</script></body>");
    }

    @Test
    @DisplayName("Served page contains the map container and its script")
    void servedPageCarriesTheMap() throws Exception {
        runHttpServerSmoke("id=\"served\"");
    }

    @Override
    protected void validateComponentConsistency(String html) {
        super.validateComponentConsistency(html);
        assertTrue(html.contains("window.map_served = L.map(\"served\""), html);
        assertTrue(html.contains("\"center\" : [51.505,-0.09]"), html);
        assertTrue(html.contains("\"zoom\" : 13"), html);
        assertTrue(html.contains("L.tileLayer(\"/tiles/{z}/{x}/{y}.png\""), html);
        assertTrue(html.contains("L.marker([51.5,-0.09]"), html);
    }
}
