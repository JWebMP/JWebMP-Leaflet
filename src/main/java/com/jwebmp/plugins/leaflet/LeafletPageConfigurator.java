package com.jwebmp.plugins.leaflet;

import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgStyleSheet;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.plugins.PluginInformation;
import com.jwebmp.core.plugins.PluginStatus;
import com.jwebmp.core.services.IPage;
import com.jwebmp.core.services.IPageConfigurator;
import jakarta.validation.constraints.NotNull;

/**
 * Declares Leaflet (npm {@code leaflet}) for the Angular build. Leaflet 1.9.x is a plain script library with no jQuery
 * dependency; it defines the global {@code L} that the map script uses. The images the stylesheet refers to (layer switcher
 * and the default marker icon) ship in the same package.
 * <p>
 * Leaflet 2.0 is still a beta (2.0.0-beta.6 at the time of writing) and ESM only, so the stable 1.9 line is the supported one.
 */
@PluginInformation(pluginName = "Leaflet JS",
		pluginDescription = "Leaflet is the leading open-source JavaScript library for mobile-friendly interactive maps. Weighing just about 38 KB of JS, it has all the mapping features most developers ever need.",
		pluginUniqueName = "leaflet-js",
		pluginVersion = "1.9.4",
		pluginCategories = "mapping,mobile, interactive, layers, heatmaps, pinpoints,ui,web ui, framework",
		pluginSubtitle = "Leaflet is designed with simplicity, performance and usability in mind. It works efficiently across all major desktop and mobile platforms, can be extended with lots of plugins, has a beautiful, easy to use and well-documented API and a simple, readable source code that is a joy to contribute to.",
		pluginSourceUrl = "https://github.com/Leaflet/Leaflet",
		pluginWikiUrl = "https://github.com/JWebMP/JWebMP-Leaflet/wiki",
		pluginGitUrl = "https://github.com/JWebMP/JWebMP-Leaflet",
		pluginIconUrl = "",
		pluginIconImageUrl = "",
		pluginOriginalHomepage = "https://leafletjs.com",
		pluginDownloadUrl = "https://mvnrepository.com/artifact/com.jwebmp.plugins/leaflet",
		pluginGroupId = "com.jwebmp.plugins",
		pluginArtifactId = "leaflet",
		pluginModuleName = "com.jwebmp.plugins.leaflet",
		pluginStatus = PluginStatus.Released,
		pluginLastUpdatedDate = "2026/12/09"
)
@TsDependency(value = "leaflet", version = "^1.9.4")
@NgScript(value = "node_modules/leaflet/dist/leaflet.js", sortOrder = 20)
@NgStyleSheet("node_modules/leaflet/dist/leaflet.css")
public class LeafletPageConfigurator
		implements IPageConfigurator<LeafletPageConfigurator>
{
	/**
	 * If this configurator is enabled
	 */
	private static boolean enabled = true;

	/*
	 * Constructs a new LeafletPageConfigurator
	 */
	public LeafletPageConfigurator()
	{
		//Nothing needed
	}

	/**
	 * Method isEnabled returns the enabled of this LeafletPageConfigurator object.
	 * <p>
	 * If this configurator is enabled
	 *
	 * @return the enabled (type boolean) of this LeafletPageConfigurator object.
	 */
	public static boolean isEnabled()
	{
		return LeafletPageConfigurator.enabled;
	}

	/**
	 * Method setEnabled sets the enabled of this LeafletPageConfigurator object.
	 * <p>
	 * If this configurator is enabled
	 *
	 * @param mustEnable
	 * 		the enabled of this LeafletPageConfigurator object.
	 */
	public static void setEnabled(boolean mustEnable)
	{
		LeafletPageConfigurator.enabled = mustEnable;
	}

	@NotNull
	@Override
	public IPage<?> configure(IPage<?> page)
	{
		return page;
	}

	@Override
	public boolean enabled()
	{
		return LeafletPageConfigurator.enabled;
	}
}
