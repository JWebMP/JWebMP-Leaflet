package com.jwebmp.plugins.leaflet.options.layers;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.jwebmp.core.generics.LatitudeLongitueArray;
import com.jwebmp.plugins.leaflet.options.LeafletJs;

/**
 * L.Marker is used to display clickable/draggable icons on the map. The default Leaflet icon is used, which needs the
 * {@code images} folder of the leaflet npm package to be served next to its stylesheet.
 *
 * @param <J>
 * 		The self type
 *
 * @author GedMarc
 * @since 10 Jun 2017
 */
public class MarkerLayer<J extends MarkerLayer<J>>
		extends InteractiveLayer<J>
{
	/**
	 * The position of the marker
	 */
	@JsonIgnore
	private LatitudeLongitueArray latLng;
	/**
	 * Text for the browser tooltip that appear on marker hover
	 */
	private String title;
	/**
	 * Text for the alt attribute of the icon image
	 */
	private String alt;
	/**
	 * Whether the marker is draggable with mouse/touch or not
	 */
	private Boolean draggable;
	/**
	 * Whether the marker can be tabbed to with a keyboard and clicked by pressing enter
	 */
	private Boolean keyboard;
	/**
	 * The opacity of the marker, 0 to 1
	 */
	private Number opacity;
	/**
	 * If true, the marker will get on top of others when you hover the mouse over it
	 */
	private Boolean riseOnHover;
	/**
	 * By default, marker images zIndex is set automatically based on its latitude. Use this option if you want to put the marker on top of all others (or below), specifying a
	 * high value like 1000 (or high negative value, respectively).
	 */
	@JsonProperty("zIndexOffset")
	private Number zIndexOffset;
	/**
	 * Popup content bound to the marker, shown when it is clicked. Leaflet treats it as HTML.
	 */
	@JsonIgnore
	private String popup;

	/**
	 * Constructs a marker with no position, which must be set before it renders
	 */
	public MarkerLayer()
	{
		//Nothing needed
	}

	/**
	 * Constructs a marker at a position
	 *
	 * @param latitude
	 * 		The latitude, -90 to 90
	 * @param longitude
	 * 		The longitude, -180 to 180
	 *
	 * @throws IllegalArgumentException
	 * 		when the position is out of range
	 */
	public MarkerLayer(double latitude, double longitude)
	{
		setLatLng(new LatitudeLongitueArray(latitude, longitude));
	}

	/**
	 * The position of the marker
	 *
	 * @return the position
	 */
	public LatitudeLongitueArray getLatLng()
	{
		return latLng;
	}

	/**
	 * The position of the marker
	 *
	 * @param latLng
	 * 		The position, latitude -90 to 90 and longitude -180 to 180
	 *
	 * @return this
	 *
	 * @throws IllegalArgumentException
	 * 		when the position is missing or out of range
	 */
	@SuppressWarnings("unchecked")
	public J setLatLng(LatitudeLongitueArray latLng)
	{
		LeafletJs.requireLatLng("marker position", latLng, false);
		this.latLng = latLng;
		return (J) this;
	}

	/**
	 * Text for the browser tooltip that appear on marker hover
	 *
	 * @return the title
	 */
	public String getTitle()
	{
		return title;
	}

	/**
	 * Text for the browser tooltip that appear on marker hover
	 *
	 * @param title
	 * 		The title
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setTitle(String title)
	{
		this.title = title;
		return (J) this;
	}

	/**
	 * Text for the alt attribute of the icon image
	 *
	 * @return the alt text
	 */
	public String getAlt()
	{
		return alt;
	}

	/**
	 * Text for the alt attribute of the icon image
	 *
	 * @param alt
	 * 		The alt text
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setAlt(String alt)
	{
		this.alt = alt;
		return (J) this;
	}

	/**
	 * Whether the marker is draggable with mouse/touch or not
	 *
	 * @return the draggable flag
	 */
	public Boolean getDraggable()
	{
		return draggable;
	}

	/**
	 * Whether the marker is draggable with mouse/touch or not
	 *
	 * @param draggable
	 * 		If draggable
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setDraggable(Boolean draggable)
	{
		this.draggable = draggable;
		return (J) this;
	}

	/**
	 * Whether the marker can be tabbed to with a keyboard and clicked by pressing enter
	 *
	 * @return the keyboard flag
	 */
	public Boolean getKeyboard()
	{
		return keyboard;
	}

	/**
	 * Whether the marker can be tabbed to with a keyboard and clicked by pressing enter
	 *
	 * @param keyboard
	 * 		If keyboard accessible
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setKeyboard(Boolean keyboard)
	{
		this.keyboard = keyboard;
		return (J) this;
	}

	/**
	 * The opacity of the marker
	 *
	 * @return the opacity
	 */
	public Number getOpacity()
	{
		return opacity;
	}

	/**
	 * The opacity of the marker
	 *
	 * @param opacity
	 * 		0.0 to 1.0
	 *
	 * @return this
	 *
	 * @throws IllegalArgumentException
	 * 		when outside 0 to 1
	 */
	@SuppressWarnings("unchecked")
	public J setOpacity(Number opacity)
	{
		LeafletJs.requireUnit("marker opacity", opacity);
		this.opacity = opacity;
		return (J) this;
	}

	/**
	 * If true, the marker will get on top of others when you hover the mouse over it
	 *
	 * @return the flag
	 */
	public Boolean getRiseOnHover()
	{
		return riseOnHover;
	}

	/**
	 * If true, the marker will get on top of others when you hover the mouse over it
	 *
	 * @param riseOnHover
	 * 		If it rises
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setRiseOnHover(Boolean riseOnHover)
	{
		this.riseOnHover = riseOnHover;
		return (J) this;
	}

	/**
	 * The z-index offset of the marker
	 *
	 * @return the offset
	 */
	@JsonProperty("zIndexOffset")
	public Number getZIndexOffset()
	{
		return zIndexOffset;
	}

	/**
	 * The z-index offset of the marker
	 *
	 * @param zIndexOffset
	 * 		The offset
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setZIndexOffset(Number zIndexOffset)
	{
		this.zIndexOffset = zIndexOffset;
		return (J) this;
	}

	/**
	 * The popup content, shown when the marker is clicked
	 *
	 * @return the popup content
	 */
	public String getPopup()
	{
		return popup;
	}

	/**
	 * Binds a popup to the marker. Leaflet shows the content as HTML, so escape any untrusted text before passing it.
	 *
	 * @param popup
	 * 		The popup content, null for none
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setPopup(String popup)
	{
		this.popup = popup;
		return (J) this;
	}

	@Override
	public String toJavaScript()
	{
		if (latLng == null)
		{
			throw new IllegalArgumentException("A Leaflet marker needs a position");
		}
		StringBuilder sb = new StringBuilder("L.marker(").append(LeafletJs.latLng(latLng)).append(',').append(LeafletJs.json(this)).append(')');
		if (popup != null && !popup.isEmpty())
		{
			sb.append(".bindPopup(").append(LeafletJs.quote(popup)).append(')');
		}
		return sb.toString();
	}
}
