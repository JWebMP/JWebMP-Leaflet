package com.jwebmp.plugins.leaflet.options;

import com.jwebmp.core.generics.LatitudeLongitueArray;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;

/**
 * Validation and script formatting shared by the Leaflet options and layers. Everything that ends up inside the
 * generated map script goes through here, so out of range coordinates and zoom levels are rejected on the server
 * instead of surfacing as a blank or mis-positioned map in the browser.
 *
 * @author GedMarc
 */
public final class LeafletJs
{
	/**
	 * The highest zoom level accepted. Tile services stop at about 22; Leaflet itself has no hard limit, but anything
	 * beyond this is a mistake.
	 */
	public static final int MAX_ZOOM = 30;

	private LeafletJs()
	{
	}

	/**
	 * Validates a latitude / longitude pair: both finite, latitude within -90..90 and longitude within -180..180.
	 *
	 * @param name
	 * 		The option name used in the message
	 * @param value
	 * 		The pair
	 * @param nullAllowed
	 * 		If null clears the value rather than being an error
	 *
	 * @throws IllegalArgumentException
	 * 		when the pair is missing or out of range
	 */
	public static void requireLatLng(String name, LatitudeLongitueArray value, boolean nullAllowed)
	{
		if (value == null)
		{
			if (nullAllowed)
			{
				return;
			}
			throw new IllegalArgumentException("Leaflet " + name + " must not be null");
		}
		requireLatLng(name, value.getX(), value.getY());
	}

	/**
	 * Validates a latitude / longitude pair.
	 *
	 * @param name
	 * 		The option name used in the message
	 * @param lat
	 * 		The latitude
	 * @param lng
	 * 		The longitude
	 *
	 * @throws IllegalArgumentException
	 * 		when the pair is missing or out of range
	 */
	public static void requireLatLng(String name, Double lat, Double lng)
	{
		if (lat == null || lng == null || lat.isNaN() || lng.isNaN() || lat.isInfinite() || lng.isInfinite())
		{
			throw new IllegalArgumentException("Leaflet " + name + " needs a finite latitude and longitude but was [" + lat + ", " + lng + "]");
		}
		if (lat < -90.0 || lat > 90.0)
		{
			throw new IllegalArgumentException("Leaflet " + name + " latitude must be between -90 and 90 but was " + lat);
		}
		if (lng < -180.0 || lng > 180.0)
		{
			throw new IllegalArgumentException("Leaflet " + name + " longitude must be between -180 and 180 but was " + lng);
		}
	}

	/**
	 * Validates a zoom level: finite and between 0 and {@link #MAX_ZOOM}. Null clears the value.
	 *
	 * @param name
	 * 		The option name used in the message
	 * @param zoom
	 * 		The zoom level
	 *
	 * @throws IllegalArgumentException
	 * 		when the zoom is not a number in range
	 */
	public static void requireZoom(String name, Number zoom)
	{
		if (zoom == null)
		{
			return;
		}
		double value = zoom.doubleValue();
		if (Double.isNaN(value) || Double.isInfinite(value) || value < 0 || value > MAX_ZOOM)
		{
			throw new IllegalArgumentException("Leaflet " + name + " must be between 0 and " + MAX_ZOOM + " but was " + zoom);
		}
	}

	/**
	 * Validates that a number is a finite fraction between 0 and 1, such as an opacity.
	 *
	 * @param name
	 * 		The option name used in the message
	 * @param value
	 * 		The value, null is allowed
	 */
	public static void requireUnit(String name, Number value)
	{
		if (value == null)
		{
			return;
		}
		double d = value.doubleValue();
		if (Double.isNaN(d) || d < 0 || d > 1)
		{
			throw new IllegalArgumentException("Leaflet " + name + " must be between 0.0 and 1.0 but was " + value);
		}
	}

	/**
	 * Renders an options object as JSON, with {@code {}} when nothing is set
	 *
	 * @param part
	 * 		The options
	 *
	 * @return the JSON object text
	 */
	public static String json(JavaScriptPart<?> part)
	{
		String text = part.toString();
		return text == null || text.isBlank() ? "{}" : text;
	}

	/**
	 * Formats a validated pair as the {@code [lat,lng]} array Leaflet accepts.
	 *
	 * @param value
	 * 		The pair
	 *
	 * @return the script array
	 */
	public static String latLng(LatitudeLongitueArray value)
	{
		requireLatLng("coordinate", value, false);
		return "[" + value.getX() + "," + value.getY() + "]";
	}

	/**
	 * Quotes text as a JavaScript string literal that is safe inside an inline script element.
	 *
	 * @param text
	 * 		The text, null renders as an empty string
	 *
	 * @return the quoted literal
	 */
	public static String quote(String text)
	{
		StringBuilder sb = new StringBuilder("\"");
		if (text != null)
		{
			for (int i = 0; i < text.length(); i++)
			{
				char c = text.charAt(i);
				switch (c)
				{
					case '"' -> sb.append("\\\"");
					case '\\' -> sb.append("\\\\");
					case '\n' -> sb.append("\\n");
					case '\r' -> sb.append("\\r");
					case '\t' -> sb.append("\\t");
					case '<' -> sb.append("\\u003c");
					case '>' -> sb.append("\\u003e");
					case '&' -> sb.append("\\u0026");
					case ' ' -> sb.append("\\u2028");
					case ' ' -> sb.append("\\u2029");
					default ->
					{
						if (c < 0x20)
						{
							sb.append(String.format("\\u%04x", (int) c));
						}
						else
						{
							sb.append(c);
						}
					}
				}
			}
		}
		return sb.append('"').toString();
	}
}
