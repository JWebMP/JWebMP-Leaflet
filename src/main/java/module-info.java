module com.jwebmp.plugins.leaflet {
    exports com.jwebmp.plugins.leaflet;
    exports com.jwebmp.plugins.leaflet.options;
    exports com.jwebmp.plugins.leaflet.options.layers;

    requires transitive com.jwebmp.core;
    requires com.jwebmp.client;
    requires com.jwebmp.core.base.angular.client;
    requires com.guicedee.client;
    requires com.guicedee.jsonrepresentation;
    requires tools.jackson.databind;
    requires com.fasterxml.jackson.annotation;
    requires jakarta.validation;

    provides com.jwebmp.core.services.IPageConfigurator with
            com.jwebmp.plugins.leaflet.LeafletPageConfigurator;
    provides com.guicedee.client.services.config.IGuiceScanModuleExclusions with
            com.jwebmp.plugins.leaflet.implementations.LeafletExclusionsModule;
    provides com.guicedee.client.services.config.IGuiceScanJarExclusions with
            com.jwebmp.plugins.leaflet.implementations.LeafletExclusionsModule;

    opens com.jwebmp.plugins.leaflet to
            tools.jackson.databind,
            com.jwebmp.core,
            com.google.guice;
    opens com.jwebmp.plugins.leaflet.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.leaflet.options.layers to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.leaflet.implementations to
            com.google.guice;
}
