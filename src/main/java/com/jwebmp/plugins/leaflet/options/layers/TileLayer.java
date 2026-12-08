package com.jwebmp.plugins.leaflet.options.layers;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.jwebmp.plugins.leaflet.options.LeafletJs;

/**
 * L.TileLayer is used to load and display tile layers on the map, from a URL template such as
 * {@code https://tile.example.com/{z}/{x}/{y}.png}. Without a tile layer a map shows only its background and its overlays.
 *
 * @param <J>
 * 		The self type
 *
 * @author GedMarc
 */
public class TileLayer<J extends TileLayer<J>>
		extends InteractiveLayer<J>
{
	/**
	 * The URL template of the tiles
	 */
	@JsonIgnore
	private String urlTemplate;
	/**
	 * The minimum zoom level down to which this layer will be displayed (inclusive)
	 */
	private Number minZoom;
	/**
	 * The maximum zoom level up to which this layer will be displayed (inclusive)
	 */
	private Number maxZoom;
	/**
	 * Maximum zoom number the tile source has available. If it is specified, the tiles on all zoom levels higher than maxNativeZoom will be loaded from maxNativeZoom level and
	 * auto-scaled.
	 */
	private Number maxNativeZoom;
	/**
	 * Width and height of tiles in the grid
	 */
	private Number tileSize;
	/**
	 * Opacity of the tiles, 0 to 1
	 */
	private Number opacity;
	/**
	 * The explicit zIndex of the tile layer
	 */
	@JsonProperty("zIndex")
	private Number zIndex;
	/**
	 * If true, inverses Y axis numbering for tiles (turn this on for TMS services)
	 */
	private Boolean tms;
	/**
	 * The zoom number used in tile URLs will be offset with this value
	 */
	private Number zoomOffset;
	/**
	 * URL to the tile image to show in place of the tile that failed to load
	 */
	private String errorTileUrl;

	/**
	 * Constructs a tile layer with no URL, which must be set before it renders
	 */
	public TileLayer()
	{
		//Nothing needed
	}

	/**
	 * Constructs a tile layer
	 *
	 * @param urlTemplate
	 * 		The URL template, containing {x}, {y} and {z}
	 */
	public TileLayer(String urlTemplate)
	{
		setUrlTemplate(urlTemplate);
	}

	/**
	 * The URL template of the tiles
	 *
	 * @return the template
	 */
	public String getUrlTemplate()
	{
		return urlTemplate;
	}

	/**
	 * The URL template of the tiles, which may use {x}, {y}, {z}, {s} (subdomain) and {r} (retina)
	 *
	 * @param urlTemplate
	 * 		The template, not blank
	 *
	 * @return this
	 *
	 * @throws IllegalArgumentException
	 * 		when the template is blank
	 */
	@SuppressWarnings("unchecked")
	public J setUrlTemplate(String urlTemplate)
	{
		if (urlTemplate == null || urlTemplate.isBlank())
		{
			throw new IllegalArgumentException("A Leaflet tile layer needs a URL template");
		}
		this.urlTemplate = urlTemplate;
		return (J) this;
	}

	/**
	 * The minimum zoom level of this layer
	 *
	 * @return the zoom
	 */
	public Number getMinZoom()
	{
		return minZoom;
	}

	/**
	 * The minimum zoom level down to which this layer will be displayed
	 *
	 * @param minZoom
	 * 		The zoom, 0 to 30
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setMinZoom(Number minZoom)
	{
		LeafletJs.requireZoom("tile layer minZoom", minZoom);
		this.minZoom = minZoom;
		return (J) this;
	}

	/**
	 * The maximum zoom level of this layer
	 *
	 * @return the zoom
	 */
	public Number getMaxZoom()
	{
		return maxZoom;
	}

	/**
	 * The maximum zoom level up to which this layer will be displayed
	 *
	 * @param maxZoom
	 * 		The zoom, 0 to 30
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setMaxZoom(Number maxZoom)
	{
		LeafletJs.requireZoom("tile layer maxZoom", maxZoom);
		this.maxZoom = maxZoom;
		return (J) this;
	}

	/**
	 * The maximum zoom the tile source has available
	 *
	 * @return the zoom
	 */
	public Number getMaxNativeZoom()
	{
		return maxNativeZoom;
	}

	/**
	 * The maximum zoom the tile source has available; higher levels are scaled from it
	 *
	 * @param maxNativeZoom
	 * 		The zoom, 0 to 30
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setMaxNativeZoom(Number maxNativeZoom)
	{
		LeafletJs.requireZoom("tile layer maxNativeZoom", maxNativeZoom);
		this.maxNativeZoom = maxNativeZoom;
		return (J) this;
	}

	/**
	 * The tile size in pixels
	 *
	 * @return the size
	 */
	public Number getTileSize()
	{
		return tileSize;
	}

	/**
	 * Width and height of tiles in the grid
	 *
	 * @param tileSize
	 * 		The size in pixels, greater than zero
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setTileSize(Number tileSize)
	{
		if (tileSize != null && (Double.isNaN(tileSize.doubleValue()) || tileSize.doubleValue() <= 0))
		{
			throw new IllegalArgumentException("Leaflet tileSize must be greater than zero but was " + tileSize);
		}
		this.tileSize = tileSize;
		return (J) this;
	}

	/**
	 * The opacity of the tiles
	 *
	 * @return the opacity
	 */
	public Number getOpacity()
	{
		return opacity;
	}

	/**
	 * The opacity of the tiles
	 *
	 * @param opacity
	 * 		0.0 to 1.0
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setOpacity(Number opacity)
	{
		LeafletJs.requireUnit("tile layer opacity", opacity);
		this.opacity = opacity;
		return (J) this;
	}

	/**
	 * The explicit zIndex of the tile layer
	 *
	 * @return the zIndex
	 */
	@JsonProperty("zIndex")
	public Number getZIndex()
	{
		return zIndex;
	}

	/**
	 * The explicit zIndex of the tile layer
	 *
	 * @param zIndex
	 * 		The index
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setZIndex(Number zIndex)
	{
		this.zIndex = zIndex;
		return (J) this;
	}

	/**
	 * If true, inverses Y axis numbering for tiles
	 *
	 * @return the flag
	 */
	public Boolean getTms()
	{
		return tms;
	}

	/**
	 * If true, inverses Y axis numbering for tiles (turn this on for TMS services)
	 *
	 * @param tms
	 * 		If TMS
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setTms(Boolean tms)
	{
		this.tms = tms;
		return (J) this;
	}

	/**
	 * The zoom offset used in tile URLs
	 *
	 * @return the offset
	 */
	public Number getZoomOffset()
	{
		return zoomOffset;
	}

	/**
	 * The zoom number used in tile URLs will be offset with this value
	 *
	 * @param zoomOffset
	 * 		The offset
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setZoomOffset(Number zoomOffset)
	{
		this.zoomOffset = zoomOffset;
		return (J) this;
	}

	/**
	 * URL of the tile shown in place of a tile that failed to load
	 *
	 * @return the URL
	 */
	public String getErrorTileUrl()
	{
		return errorTileUrl;
	}

	/**
	 * URL to the tile image to show in place of the tile that failed to load
	 *
	 * @param errorTileUrl
	 * 		The URL
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setErrorTileUrl(String errorTileUrl)
	{
		this.errorTileUrl = errorTileUrl;
		return (J) this;
	}

	@Override
	public String toJavaScript()
	{
		if (urlTemplate == null)
		{
			throw new IllegalArgumentException("A Leaflet tile layer needs a URL template");
		}
		if (minZoom != null && maxZoom != null && minZoom.doubleValue() > maxZoom.doubleValue())
		{
			throw new IllegalArgumentException("Leaflet tile layer minZoom (" + minZoom + ") must not be greater than maxZoom (" + maxZoom + ")");
		}
		return "L.tileLayer(" + LeafletJs.quote(urlTemplate) + "," + LeafletJs.json(this) + ")";
	}
}
