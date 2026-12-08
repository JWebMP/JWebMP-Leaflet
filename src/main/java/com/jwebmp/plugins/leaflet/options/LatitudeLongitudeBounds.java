package com.jwebmp.plugins.leaflet.options;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonValue;
import com.jwebmp.core.generics.LatitudeLongitueArray;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;

import java.util.ArrayList;
import java.util.List;

/**
 * A rectangular geographical area on a map, given as two opposite corners (conventionally south-west then north-east). All Leaflet methods that accept
 * LatLngBounds objects also accept them in a simple array form, which is what this renders.
 *
 * @param <J>
 * 		The self type
 *
 * @author GedMarc
 * @since 10 Jun 2017
 */
public class LatitudeLongitudeBounds<J extends LatitudeLongitudeBounds<J>>
		extends JavaScriptPart<J>
{
	/**
	 * The corners, exactly two once valid: south-west then north-east
	 */
	@JsonIgnore
	private List<LatitudeLongitueArray> rectangleBounds;

	/*
	 * Constructs a new LatitudeLongitudeBounds
	 */
	public LatitudeLongitudeBounds()
	{
		//Nothing needed
	}

	/**
	 * The corners of the rectangle, as the south-west and north-east points.
	 *
	 * @return the live list of corners
	 */
	@JsonValue
	public List<LatitudeLongitueArray> getRectangleBounds()
	{
		if (rectangleBounds == null)
		{
			rectangleBounds = new ArrayList<>();
		}
		return rectangleBounds;
	}

	/**
	 * Sets the corners of the rectangle, as the south-west and north-east points.
	 *
	 * @param rectangleBounds
	 * 		The two corners
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setRectangleBounds(List<LatitudeLongitueArray> rectangleBounds)
	{
		this.rectangleBounds = rectangleBounds;
		return (J) this;
	}

	/**
	 * Adds the next corner of the rectangle. The first is the south-west corner, the second the north-east corner.
	 *
	 * @param latitude
	 * 		The latitude, -90 to 90
	 * @param longitude
	 * 		The longitude, -180 to 180
	 *
	 * @return this
	 *
	 * @throws IllegalArgumentException
	 * 		when the point is out of range or two corners are already present
	 */
	@SuppressWarnings("unchecked")
	public J add(double latitude, double longitude)
	{
		LeafletJs.requireLatLng("bounds corner", latitude, longitude);
		if (getRectangleBounds().size() >= 2)
		{
			throw new IllegalArgumentException("Leaflet bounds take exactly two corners (south-west and north-east)");
		}
		getRectangleBounds().add(new LatitudeLongitueArray(latitude, longitude));
		return (J) this;
	}

	/**
	 * Validates the corners: exactly two, each a valid latitude and longitude. Leaflet normalises the corner order itself.
	 *
	 * @return this
	 *
	 * @throws IllegalArgumentException
	 * 		when the bounds are not a valid rectangle
	 */
	@SuppressWarnings("unchecked")
	public J validate()
	{
		List<LatitudeLongitueArray> corners = getRectangleBounds();
		if (corners.size() != 2)
		{
			throw new IllegalArgumentException("Leaflet bounds need exactly two corners but had " + corners.size());
		}
		for (LatitudeLongitueArray corner : corners)
		{
			LeafletJs.requireLatLng("bounds corner", corner, false);
		}
		return (J) this;
	}

	/**
	 * The script array {@code [[lat,lng],[lat,lng]]}, validated
	 *
	 * @return the script array
	 */
	public String toJavaScript()
	{
		validate();
		return "[" + LeafletJs.latLng(getRectangleBounds().get(0)) + "," + LeafletJs.latLng(getRectangleBounds().get(1)) + "]";
	}
}
