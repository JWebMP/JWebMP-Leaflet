package com.jwebmp.plugins.leaflet;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.generics.LatitudeLongitueArray;
import com.jwebmp.plugins.leaflet.options.LatitudeLongitudeBounds;
import com.jwebmp.plugins.leaflet.options.layers.MarkerLayer;
import com.jwebmp.plugins.leaflet.options.layers.TileLayer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Invalid coordinates and zoom levels are rejected on the server, at the setter or, for combinations, when the page renders.
 */
class LeafletValidationTest {

    private static Leaflet<?> map() {
        Leaflet<?> map = new Leaflet<>();
        map.setID("v");
        return map;
    }

    @Test
    void latitudeOutOfRangeIsRejected() {
        LeafletOptions<?> options = map().getOptions();
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> options.setCenter(new LatitudeLongitueArray(90.0001, 0.0)));
        assertTrue(e.getMessage().contains("latitude"), e.getMessage());
        assertThrows(IllegalArgumentException.class, () -> options.setCenter(new LatitudeLongitueArray(-91.0, 0.0)));
        assertNull(options.getCenter(), "a rejected centre must not be stored");
    }

    @Test
    void longitudeOutOfRangeIsRejected() {
        LeafletOptions<?> options = map().getOptions();
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> options.setCenter(new LatitudeLongitueArray(0.0, 180.5)));
        assertTrue(e.getMessage().contains("longitude"), e.getMessage());
        assertThrows(IllegalArgumentException.class, () -> options.setCenter(new LatitudeLongitueArray(0.0, -181.0)));
    }

    @Test
    void nonFiniteAndMissingCoordinatesAreRejected() {
        LeafletOptions<?> options = map().getOptions();
        assertThrows(IllegalArgumentException.class, () -> options.setCenter(new LatitudeLongitueArray(Double.NaN, 0.0)));
        assertThrows(IllegalArgumentException.class, () -> options.setCenter(new LatitudeLongitueArray(0.0, Double.POSITIVE_INFINITY)));
        assertThrows(IllegalArgumentException.class, () -> options.setCenter(new LatitudeLongitueArray()));
        // null clears the centre
        assertDoesNotThrow(() -> options.setCenter(null));
    }

    @Test
    void zoomOutOfRangeIsRejected() {
        LeafletOptions<?> options = map().getOptions();
        assertThrows(IllegalArgumentException.class, () -> options.setZoom(-1));
        assertThrows(IllegalArgumentException.class, () -> options.setZoom(31));
        assertThrows(IllegalArgumentException.class, () -> options.setZoom(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> options.setMinZoom(-0.5));
        assertThrows(IllegalArgumentException.class, () -> options.setMaxZoom(1000));
        assertNull(options.getZoom());
        assertDoesNotThrow(() -> options.setZoom(0));
        assertDoesNotThrow(() -> options.setZoom(30));
        assertDoesNotThrow(() -> options.setZoom(2.5));
    }

    @Test
    void zoomOutsideTheMinMaxWindowFailsWhenThePageRenders() {
        Leaflet<?> map = map();
        map.getOptions().setMinZoom(5).setMaxZoom(10).setZoom(12);
        Page<?> page = new Page<>();
        page.getOptions().setDynamicRender(false);
        page.getBody().add(new DivSimple<>().add(map));

        Throwable thrown = assertThrows(Throwable.class, page::renderJavascript);

        Throwable root = thrown;
        while (root.getCause() != null && !(root instanceof IllegalArgumentException)) {
            root = root.getCause();
        }
        assertInstanceOf(IllegalArgumentException.class, root, thrown.toString());
        assertTrue(root.getMessage().contains("above maxZoom"), root.getMessage());
    }

    @Test
    void zoomBelowMinAndInvertedMinMaxAreRejected() {
        LeafletOptions<?> below = map().getOptions().setMinZoom(5).setZoom(2);
        assertTrue(assertThrows(IllegalArgumentException.class, below::validate).getMessage().contains("below minZoom"));

        LeafletOptions<?> inverted = map().getOptions().setMinZoom(9).setMaxZoom(4);
        assertTrue(assertThrows(IllegalArgumentException.class, inverted::validate).getMessage().contains("must not be greater than maxZoom"));

        LeafletOptions<?> window = map().getOptions().setMinZoom(2).setMaxZoom(18).setZoom(18);
        assertDoesNotThrow(window::validate);
    }

    @Test
    void viscosityMustBeAFraction() {
        LeafletOptions<?> options = map().getOptions();
        assertThrows(IllegalArgumentException.class, () -> options.setMaxBoundsViscosity(1.5));
        assertThrows(IllegalArgumentException.class, () -> options.setMaxBoundsViscosity(-0.1));
        assertDoesNotThrow(() -> options.setMaxBoundsViscosity(0.0));
        assertDoesNotThrow(() -> options.setMaxBoundsViscosity(1.0));
    }

    @Test
    void boundsNeedTwoValidCorners() {
        LatitudeLongitudeBounds<?> bounds = new LatitudeLongitudeBounds<>();
        assertThrows(IllegalArgumentException.class, bounds::validate, "no corners");
        bounds.add(10, 10);
        assertThrows(IllegalArgumentException.class, bounds::validate, "one corner");
        bounds.add(20, 20);
        assertDoesNotThrow(bounds::validate);
        assertThrows(IllegalArgumentException.class, () -> bounds.add(30, 30), "a third corner");

        assertThrows(IllegalArgumentException.class, () -> new LatitudeLongitudeBounds<>().add(95, 0));
        assertThrows(IllegalArgumentException.class, () -> new LatitudeLongitudeBounds<>().add(0, 200));

        // corners added through the list are checked when rendered
        LatitudeLongitudeBounds<?> sneaky = new LatitudeLongitudeBounds<>();
        sneaky.getRectangleBounds().add(new LatitudeLongitueArray(51.0, 68.0));
        sneaky.getRectangleBounds().add(new LatitudeLongitueArray(152.0, 598.0));
        assertThrows(IllegalArgumentException.class, sneaky::validate);
        assertThrows(IllegalArgumentException.class, sneaky::toJavaScript);
    }

    @Test
    void invalidMaxBoundsFailWhenTheMapIsRendered() {
        LatitudeLongitudeBounds<?> sneaky = new LatitudeLongitudeBounds<>();
        sneaky.getRectangleBounds().add(new LatitudeLongitueArray(51.0, 68.0));
        LeafletOptions<?> options = map().getOptions().setMaxBounds(sneaky);

        assertThrows(IllegalArgumentException.class, options::validate);
    }

    @Test
    void markerPositionIsValidated() {
        assertThrows(IllegalArgumentException.class, () -> new MarkerLayer<>(91, 0));
        assertThrows(IllegalArgumentException.class, () -> new MarkerLayer<>(0, -181));
        assertThrows(IllegalArgumentException.class, () -> new MarkerLayer<>().setLatLng(null));
        assertThrows(IllegalArgumentException.class, () -> new MarkerLayer<>().toJavaScript(), "a marker with no position");
        assertThrows(IllegalArgumentException.class, () -> new MarkerLayer<>(0, 0).setOpacity(1.1));
        assertEquals("L.marker([-90.0,180.0],{})", new MarkerLayer<>(-90, 180).toJavaScript());
    }

    @Test
    void tileLayerNeedsAUrlAndASaneZoomRange() {
        assertThrows(IllegalArgumentException.class, () -> new TileLayer<>(""));
        assertThrows(IllegalArgumentException.class, () -> new TileLayer<>("  "));
        assertThrows(IllegalArgumentException.class, () -> new TileLayer<>(null));
        assertThrows(IllegalArgumentException.class, () -> new TileLayer<>().toJavaScript());
        assertThrows(IllegalArgumentException.class, () -> new TileLayer<>("/t/{z}/{x}/{y}.png").setMaxZoom(-1));
        assertThrows(IllegalArgumentException.class, () -> new TileLayer<>("/t/{z}/{x}/{y}.png").setTileSize(0));
        assertThrows(IllegalArgumentException.class, () -> new TileLayer<>("/t/{z}/{x}/{y}.png").setMinZoom(8).setMaxZoom(3).toJavaScript());
    }

    @Test
    void nullLayersAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> map().addLayer(null));
        LeafletOptions<?> options = map().getOptions();
        assertDoesNotThrow(() -> options.setLayers(null));
        assertEquals(0, options.getLayers().length);
    }
}
