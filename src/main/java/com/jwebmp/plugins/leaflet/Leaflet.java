package com.jwebmp.plugins.leaflet;

import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.generics.LatitudeLongitueArray;
import com.jwebmp.core.plugins.ComponentInformation;
import com.jwebmp.plugins.leaflet.options.LatitudeLongitudeBounds;
import com.jwebmp.plugins.leaflet.options.Layer;
import com.jwebmp.plugins.leaflet.options.layers.MarkerLayer;
import com.jwebmp.plugins.leaflet.options.layers.TileLayer;

/**
 * Leaflet is the leading open-source JavaScript library for mobile-friendly interactive maps. This is the map container; the
 * map needs a height to be visible, so a new one is {@value #DEFAULT_HEIGHT}px high; change it with {@code getCss().getDimensions().setHeight(...)}.
 *
 * @param <J>
 * 		The self type
 *
 * @author GedMarc
 * @since 09 Jun 2017
 */
@ComponentInformation(name = "Leaflet JS Maps",
		description = "Leaflet is the leading open-source JavaScript library for mobile-friendly interactive maps. Weighing just about 38 KB of JS, it has all the mapping features most developers ever need.",
		url = "https://leafletjs.com")
public class Leaflet<J extends Leaflet<J>>
		extends DivSimple<J>
{
	/**
	 * The height in pixels given to a new map
	 */
	public static final int DEFAULT_HEIGHT = 400;

	/**
	 * The feature for this map
	 */
	private LeafletFeature<?> feature;

	/*
	 * Constructs a new Leaflet
	 */
	public Leaflet()
	{
		// a Leaflet map has no height of its own, so give it one that callers can override
		getCss().getDimensions().setHeight(DEFAULT_HEIGHT);
		addFeature(getFeature());
	}

	/**
	 * Returns the feature for this component
	 *
	 * @return the feature
	 */
	public LeafletFeature<?> getFeature()
	{
		if (feature == null)
		{
			feature = new LeafletFeature<>(this);
		}
		return feature;
	}

	/**
	 * Sets the feature for this map
	 *
	 * @param feature
	 * 		The feature
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setFeature(LeafletFeature<?> feature)
	{
		this.feature = feature;
		return (J) this;
	}

	@Override
	public LeafletOptions<?> getOptions()
	{
		return getFeature().getOptions();
	}

	/**
	 * Sets the initial viewport, the map centre and zoom level
	 *
	 * @param latitude
	 * 		The latitude, -90 to 90
	 * @param longitude
	 * 		The longitude, -180 to 180
	 * @param zoom
	 * 		The zoom level, 0 to 30
	 *
	 * @return this
	 *
	 * @throws IllegalArgumentException
	 * 		when the centre or zoom is out of range
	 */
	@SuppressWarnings("unchecked")
	public J setView(double latitude, double longitude, int zoom)
	{
		getOptions().setCenter(new LatitudeLongitueArray(latitude, longitude));
		getOptions().setZoom(zoom);
		return (J) this;
	}

	/**
	 * Fits the viewport to a rectangle once the map is created
	 *
	 * @param bounds
	 * 		The bounds
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J fitBounds(LatitudeLongitudeBounds<?> bounds)
	{
		getFeature().setFitBounds(bounds);
		return (J) this;
	}

	/**
	 * Adds a layer, such as a tile layer or marker, to the map
	 *
	 * @param layer
	 * 		The layer
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J addLayer(Layer<?> layer)
	{
		getOptions().addLayer(layer);
		return (J) this;
	}

	/**
	 * Adds a tile layer from a URL template
	 *
	 * @param urlTemplate
	 * 		The template, containing {x}, {y} and {z}
	 *
	 * @return this
	 */
	public J addTileLayer(String urlTemplate)
	{
		return addLayer(new TileLayer<>(urlTemplate));
	}

	/**
	 * Adds a marker at a position
	 *
	 * @param latitude
	 * 		The latitude, -90 to 90
	 * @param longitude
	 * 		The longitude, -180 to 180
	 *
	 * @return this
	 *
	 * @throws IllegalArgumentException
	 * 		when the position is out of range
	 */
	public J addMarker(double latitude, double longitude)
	{
		return addLayer(new MarkerLayer<>(latitude, longitude));
	}

	@Override
	public int hashCode()
	{
		int result = super.hashCode();
		result = 31 * result + getFeature().hashCode();
		return result;
	}

	@Override
	public boolean equals(Object o)
	{
		if (this == o)
		{
			return true;
		}
		if (!(o instanceof Leaflet<?> leaflet))
		{
			return false;
		}
		return super.equals(o) && getFeature().equals(leaflet.getFeature());
	}
}
