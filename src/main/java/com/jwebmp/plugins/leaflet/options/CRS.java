package com.jwebmp.plugins.leaflet.options;

/**
 * The coordinate reference systems Leaflet defines, used to project geographical points into pixel (screen) coordinates and
 * back. Leaflet's default is {@link #EPSG3857}. To use a reference system that is not defined here, take a look at the
 * Proj4Leaflet plugin.
 *
 * @author GedMarc
 * @since 10 Jun 2017
 */
public enum CRS
{
	/**
	 * The most common CRS for online maps, used by almost all free and commercial tile providers (Spherical Mercator).
	 */
	EPSG3857("L.CRS.EPSG3857"),
	/**
	 * Elliptical Mercator projection, used by some tile providers.
	 */
	EPSG3395("L.CRS.EPSG3395"),
	/**
	 * Equirectangular projection (plate carree), used by WMS services.
	 */
	EPSG4326("L.CRS.EPSG4326"),
	/**
	 * A simple CRS that maps longitude and latitude into x and y directly, for non geographical maps.
	 */
	Simple("L.CRS.Simple");

	private final String script;

	CRS(String script)
	{
		this.script = script;
	}

	/**
	 * The script expression that evaluates to this CRS in the browser
	 *
	 * @return the JavaScript reference
	 */
	public String toJavaScript()
	{
		return script;
	}
}
