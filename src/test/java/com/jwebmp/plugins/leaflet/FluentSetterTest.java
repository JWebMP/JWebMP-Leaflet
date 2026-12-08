package com.jwebmp.plugins.leaflet;

import com.jwebmp.plugins.leaflet.options.LatitudeLongitudeBounds;
import com.jwebmp.plugins.leaflet.options.Layer;
import com.jwebmp.plugins.leaflet.options.layers.InteractiveLayer;
import com.jwebmp.plugins.leaflet.options.layers.MarkerLayer;
import com.jwebmp.plugins.leaflet.options.layers.TileLayer;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Every fluent setter returns the generic self type, not the concrete class and not void, so subclasses keep their own type.
 */
class FluentSetterTest {

    @Test
    void everyInstanceSetterReturnsTheSelfTypeVariable() {
        List<String> offenders = new ArrayList<>();
        int checked = 0;
        for (Class<?> type : List.of(Leaflet.class, LeafletFeature.class, LeafletOptions.class, Layer.class,
                InteractiveLayer.class, MarkerLayer.class, TileLayer.class, LatitudeLongitudeBounds.class)) {
            assertEquals(1, type.getTypeParameters().length, type + " must be declared X<J extends X<J>>");
            for (Method method : type.getDeclaredMethods()) {
                if (!method.getName().startsWith("set") || !Modifier.isPublic(method.getModifiers())
                        || Modifier.isStatic(method.getModifiers())) {
                    continue;
                }
                checked++;
                if (!(method.getGenericReturnType() instanceof TypeVariable<?> variable)
                        || !variable.getName().equals(type.getTypeParameters()[0].getName())) {
                    offenders.add(type.getSimpleName() + "." + method.getName() + " returns " + method.getGenericReturnType());
                }
            }
        }
        assertTrue(checked > 60, "expected to inspect the options and layer setters, checked " + checked);
        assertTrue(offenders.isEmpty(), offenders.toString());
    }

    @Test
    void settersChainOnTheConcreteSubclassType() {
        MarkerLayer<?> marker = new MarkerLayer<>(1, 2).setTitle("t").setAlt("a").setDraggable(true).setOpacity(0.5);
        assertEquals("t", marker.getTitle());
        TileLayer<?> tiles = new TileLayer<>("/a/{z}/{x}/{y}.png").setAttribution("x").setInteractive(false).setMaxZoom(5);
        assertEquals(5, tiles.getMaxZoom());
        assertSame(tiles, tiles.setTms(true));
    }
}
