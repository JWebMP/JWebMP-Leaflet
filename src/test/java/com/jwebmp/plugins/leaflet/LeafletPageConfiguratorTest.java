package com.jwebmp.plugins.leaflet;

import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgStyleSheet;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.services.IPageConfigurator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LeafletPageConfiguratorTest {

    @Test
    void declaresTheNpmPackageOnTheStable19Line() {
        TsDependency dependency = LeafletPageConfigurator.class.getAnnotation(TsDependency.class);
        assertNotNull(dependency);
        assertEquals("leaflet", dependency.value());
        // 2.0 is still a beta (and ESM only); the caret range must not be able to select it
        assertEquals("^1.9.4", dependency.version());
    }

    @Test
    void scriptAndStylesheetUseThePathsThatShipInTheNpmPackage() {
        NgScript script = LeafletPageConfigurator.class.getAnnotation(NgScript.class);
        assertEquals("node_modules/leaflet/dist/leaflet.js", script.value());
        NgStyleSheet css = LeafletPageConfigurator.class.getAnnotation(NgStyleSheet.class);
        assertEquals("node_modules/leaflet/dist/leaflet.css", css.value());
    }

    @Test
    void isDiscoveredThroughTheServiceLoader() {
        var descriptor = LeafletPageConfigurator.class.getModule().getDescriptor();
        assertNotNull(descriptor, "the plugin must run as a named JPMS module");
        assertEquals("com.jwebmp.plugins.leaflet", descriptor.name());
        boolean provided = descriptor.provides().stream()
                .filter(p -> p.service().equals(IPageConfigurator.class.getName()))
                .anyMatch(p -> p.providers().contains(LeafletPageConfigurator.class.getName()));
        assertTrue(provided, "module-info must provide LeafletPageConfigurator as an IPageConfigurator");
        try (var in = LeafletPageConfigurator.class.getResourceAsStream(
                "/META-INF/services/" + IPageConfigurator.class.getName())) {
            assertNotNull(in);
            assertEquals(LeafletPageConfigurator.class.getName(), new String(in.readAllBytes()).trim());
        } catch (java.io.IOException e) {
            throw new java.io.UncheckedIOException(e);
        }
    }

    @Test
    void canBeSwitchedOff() {
        try {
            LeafletPageConfigurator.setEnabled(false);
            assertFalse(new LeafletPageConfigurator().enabled());
        } finally {
            LeafletPageConfigurator.setEnabled(true);
        }
        assertTrue(LeafletPageConfigurator.isEnabled());
    }
}
