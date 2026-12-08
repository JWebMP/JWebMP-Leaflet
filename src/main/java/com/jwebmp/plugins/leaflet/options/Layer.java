package com.jwebmp.plugins.leaflet.options;

import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;

/**
 * Defines a layer available for the leaflet map. Layers are not part of the options object sent to {@code L.map}; the map
 * script creates each one with {@link #toJavaScript()} and adds it to the map.
 *
 * @param <J>
 * 		The self type
 *
 * @author GedMarc
 * @since 10 Jun 2017
 */
public abstract class Layer<J extends Layer<J>>
		extends JavaScriptPart<J>
{
	/**
	 * String to be shown in the attribution control, describes the layer data, e.g. "© Mapbox".
	 */
	private String attribution;

	/**
	 * Constructs a new layer object
	 */
	public Layer()
	{
		//Nothing needed
	}

	/**
	 * String to be shown in the attribution control, describes the layer data, e.g. "© Mapbox".
	 *
	 * @return the attribution
	 */
	public String getAttribution()
	{
		return attribution;
	}

	/**
	 * String to be shown in the attribution control, describes the layer data, e.g. "© Mapbox".
	 *
	 * @param attribution
	 * 		The attribution, shown as HTML by Leaflet
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setAttribution(String attribution)
	{
		this.attribution = attribution;
		return (J) this;
	}

	/**
	 * The script expression that creates this layer, for example {@code L.marker([51.5,-0.09], {...})}. Validates the layer.
	 *
	 * @return the JavaScript expression that evaluates to the Leaflet layer
	 *
	 * @throws IllegalArgumentException
	 * 		when the layer is not valid
	 */
	public abstract String toJavaScript();
}
