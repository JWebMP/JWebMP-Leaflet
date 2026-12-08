/*
 * Copyright (C) 2017 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

package com.jwebmp.plugins.leaflet;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.jwebmp.core.generics.LatitudeLongitueArray;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import com.jwebmp.plugins.leaflet.options.LeafletJs;
import com.jwebmp.plugins.leaflet.options.CRS;
import com.jwebmp.plugins.leaflet.options.LatitudeLongitudeBounds;
import com.jwebmp.plugins.leaflet.options.Layer;

import java.util.ArrayList;
import java.util.List;

/**
 * The central class of the API — it is used to create a map on a page and manipulate it.
 *
 * @author GedMarc
 * @since 09 Jun 2017
 */
public class LeafletOptions<J extends LeafletOptions<J>>
		extends JavaScriptPart<J>
{


	/**
	 * Whether Paths should be rendered on a Canvas renderer. By default, all Paths are rendered in a SVG renderer.*
	 */
	private Boolean preferCanvas;
	/**
	 * Whether a attribution control is added to the map by default.*
	 */
	private Boolean attributionControl;
	/**
	 * Whether a zoom control is added to the map by default.*
	 */
	private Boolean zoomControl;
	/**
	 * Set it to false if you don't want popups to close when user clicks the map.*
	 */
	private Boolean closePopupOnClick;
	/**
	 * Forces the map's zoom level to always be a multiple of this, particularly right after a fitBounds() or a pinch-zoom. By default, the zoom level snaps to the nearest integer;
	 * lower values (e.g.
	 * 0.5 or 0.1) allow for greater granularity. A value of 0 means the zoom level will not be snapped after fitBounds or a pinch-zoom.*
	 */
	private Number zoomSnap;
	/**
	 * Controls how much the map's zoom level will change after a zoomIn(), zoomOut(), pressing + or - on the keyboard, or using the zoom controls. Values smaller than 1 (e.g. 0.5)
	 * allow for greater
	 * granularity.*
	 */
	private Number zoomDelta;
	/**
	 * Whether the map automatically handles browser window resize to update itself.*
	 */
	private Boolean trackResize;
	/**
	 * Whether the map can be zoomed to a rectangular area specified by dragging the mouse while pressing the shift key.*
	 */
	private Boolean boxZoom;
	/**
	 * Whether the map can be zoomed in by double clicking on it and zoomed out by double clicking while holding shift. If passed 'center', double-click zoom will zoom to the
	 * center of the view
	 * regardless of where the mouse was.*
	 */
	private Boolean doubleClickZoom;
	/**
	 * Whether the map be draggable with mouse/touch or not.*
	 */
	private Boolean dragging;
	/**
	 * The Coordinate Reference System to use. Don't change this if you're not sure what it means.*
	 */
	@JsonIgnore
	private CRS crs;
	/**
	 * Initial geographic center of the map*
	 */
	private LatitudeLongitueArray center;
	/**
	 * Initial map zoom level*
	 */
	private Number zoom;
	/**
	 * Minimum zoom level of the map. Overrides any minZoom option set on map layers.*
	 */
	private Number minZoom;
	/**
	 * Maximum zoom level of the map. Overrides any maxZoom option set on map layers.*
	 */
	private Number maxZoom;
	/**
	 * Array of layers that will be added to the map initially*
	 */
	@JsonIgnore
	private final List<Layer<?>> layers = new ArrayList<>();
	/**
	 * When this option is set, the map restricts the view to the given geographical bounds, bouncing the user back if the user tries to pan outside the view. To set the
	 * restriction dynamically, use
	 * setMaxBounds method.*
	 */
	private LatitudeLongitudeBounds<?> maxBounds;
	/**
	 * Whether the map zoom animation is enabled. By default it's enabled in all browsers that support CSS3 Transitions except Android.*
	 */
	private Boolean zoomAnimation;
	/**
	 * Won't animate zoom if the zoom difference exceeds this value.*
	 */
	private Number zoomAnimationThreshold;
	/**
	 * Whether the tile fade animation is enabled. By default it's enabled in all browsers that support CSS3 Transitions except Android.*
	 */
	private Boolean fadeAnimation;
	/**
	 * Whether markers animate their zoom with the zoom animation, if disabled they will disappear for the length of the animation. By default it's enabled in all browsers that
	 * support CSS3
	 * Transitions except Android.*
	 */
	private Boolean markerZoomAnimation;
	/**
	 * Defines the maximum size of a CSS translation transform. The default value should not be changed unless a web browser positions layers in the wrong place after doing a large
	 * panBy.*
	 */
	private Number transform3DLimit;
	/**
	 * If enabled, panning of the map will have an inertia effect where the map builds momentum while dragging and continues moving in the same direction for some time. Feels
	 * especially nice on touch
	 * devices. Enabled by default unless running on old Android devices.*
	 */
	private Boolean inertia;
	/**
	 * The rate with which the inertial movement slows down, in pixels/second².*
	 */
	private Number inertiaDeceleration;
	/**
	 * Max speed of the inertial movement, in pixels/second.*
	 */
	private Number inertiaMaxSpeed;
	/**
	 * *
	 */
	private Number easeLinearity;
	/**
	 * With this option enabled, the map tracks when you pan to another "copy" of the world and seamlessly jumps to the original one so that all overlays like markers and vector
	 * layers are still
	 * visible.*
	 */
	private Boolean worldCopyJump;
	/**
	 * If maxBounds is set, this option will control how solid the bounds are when dragging the map around. The default value of 0.0 allows the user to drag outside the bounds at
	 * normal speed, higher
	 * values will slow down map dragging outside bounds, and 1.0 makes the bounds fully solid, preventing the user from dragging outside the bounds.*
	 */
	private Number maxBoundsViscosity;
	/**
	 * Makes the map focusable and allows users to navigate the map with keyboard arrows and +/- keys.*
	 */
	private Boolean keyboard;
	/**
	 * Amount of pixels to pan when pressing an arrow key.*
	 */
	private Number keyboardPanDelta;
	/**
	 * Whether the map can be zoomed by using the mouse wheel. If passed 'center', it will zoom to the center of the view regardless of where the mouse was.*
	 */
	private Boolean scrollWheelZoom;
	/**
	 * Limits the rate at which a wheel can fire (in milliseconds). By default user can't zoom via wheel more often than once per 40 ms.*
	 */
	private Number wheelDebounceTime;
	/**
	 * How many scroll pixels (as reported by L.DomEvent.getWheelDelta) mean a change of one full zoom level. Smaller values will make wheel-zooming faster (and vice versa).*
	 */
	private Number wheelPxPerZoomLevel;
	/**
	 * Enables simulation of contextmenu event, default is true for mobile Safari (Leaflet 1.9 replaced the removed tap handler with this option).*
	 */
	private Boolean tapHold;
	/**
	 * The max number of pixels a user can shift his finger during touch for it to be considered a valid tap.*
	 */
	private Number tapTolerance;
	/**
	 * Whether the map can be zoomed by touch-dragging with two fingers. If passed 'center', it will zoom to the center of the view regardless of where the touch events (fingers)
	 * were. Enabled for
	 * touch-capable web browsers except for old Androids.*
	 */
	private Boolean touchZoom;
	/**
	 * Set it to false if you don't want the map to zoom beyond min/max zoom and then bounce back when pinch-zooming.*
	 */
	private Boolean bounceAtZoomLimits;

	/**
	 * Constructs a new leaflet options
	 */
	public LeafletOptions()
	{
		//Nothing needed here
	}

	/**
	 * Whether Paths should be rendered on a Canvas renderer. By default, all Paths are rendered in a SVG renderer.
	 *
	 * @return
	 */
	public Boolean getPreferCanvas()
	{
		return preferCanvas;
	}

	/**
	 * Whether Paths should be rendered on a Canvas renderer. By default, all Paths are rendered in a SVG renderer.
	 *
	 * @param preferCanvas
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setPreferCanvas(Boolean preferCanvas)
	{
		this.preferCanvas = preferCanvas;
		return (J) this;
	}

	/**
	 * Whether a attribution control is added to the map by default.
	 *
	 * @return
	 */
	public Boolean getAttributionControl()
	{
		return attributionControl;
	}

	/**
	 * Whether a attribution control is added to the map by default.
	 *
	 * @param attributionControl
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setAttributionControl(Boolean attributionControl)
	{
		this.attributionControl = attributionControl;
		return (J) this;
	}

	/**
	 * Whether a zoom control is added to the map by default.
	 *
	 * @return
	 */
	public Boolean getZoomControl()
	{
		return zoomControl;
	}

	/**
	 * Whether a zoom control is added to the map by default.
	 *
	 * @param zoomControl
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setZoomControl(Boolean zoomControl)
	{
		this.zoomControl = zoomControl;
		return (J) this;
	}

	/**
	 * Set it to false if you don't want popups to close when user clicks the map.
	 *
	 * @return
	 */
	public Boolean getClosePopupOnClick()
	{
		return closePopupOnClick;
	}

	/**
	 * Set it to false if you don't want popups to close when user clicks the map.
	 *
	 * @param closePopupOnClick
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setClosePopupOnClick(Boolean closePopupOnClick)
	{
		this.closePopupOnClick = closePopupOnClick;
		return (J) this;
	}

	/**
	 * Forces the map's zoom level to always be a multiple of this, particularly right after a fitBounds() or a pinch-zoom. By default, the zoom level snaps to the nearest integer;
	 * lower values (e.g.
	 * 0.5 or 0.1) allow for greater granularity. A value of 0 means the zoom level will not be snapped after fitBounds or a pinch-zoom.
	 *
	 * @return
	 */
	public Number getZoomSnap()
	{
		return zoomSnap;
	}

	/**
	 * Forces the map's zoom level to always be a multiple of this, particularly right after a fitBounds() or a pinch-zoom. By default, the zoom level snaps to the nearest integer;
	 * lower values (e.g.
	 * 0.5 or 0.1) allow for greater granularity. A value of 0 means the zoom level will not be snapped after fitBounds or a pinch-zoom.
	 *
	 * @param zoomSnap
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setZoomSnap(Number zoomSnap)
	{
		this.zoomSnap = zoomSnap;
		return (J) this;
	}

	/**
	 * Controls how much the map's zoom level will change after a zoomIn(), zoomOut(), pressing + or - on the keyboard, or using the zoom controls. Values smaller than 1 (e.g. 0.5)
	 * allow for greater
	 * granularity.
	 *
	 * @return
	 */
	public Number getZoomDelta()
	{
		return zoomDelta;
	}

	/**
	 * Controls how much the map's zoom level will change after a zoomIn(), zoomOut(), pressing + or - on the keyboard, or using the zoom controls. Values smaller than 1 (e.g. 0.5)
	 * allow for greater
	 * granularity.
	 *
	 * @param zoomDelta
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setZoomDelta(Number zoomDelta)
	{
		this.zoomDelta = zoomDelta;
		return (J) this;
	}

	/**
	 * Whether the map automatically handles browser window resize to update itself.
	 *
	 * @return
	 */
	public Boolean getTrackResize()
	{
		return trackResize;
	}

	/**
	 * Whether the map automatically handles browser window resize to update itself.
	 *
	 * @param trackResize
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setTrackResize(Boolean trackResize)
	{
		this.trackResize = trackResize;
		return (J) this;
	}

	/**
	 * Whether the map can be zoomed to a rectangular area specified by dragging the mouse while pressing the shift key.
	 *
	 * @return
	 */
	public Boolean getBoxZoom()
	{
		return boxZoom;
	}

	/**
	 * Whether the map can be zoomed to a rectangular area specified by dragging the mouse while pressing the shift key.
	 *
	 * @param boxZoom
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setBoxZoom(Boolean boxZoom)
	{
		this.boxZoom = boxZoom;
		return (J) this;
	}

	/**
	 * Whether the map can be zoomed in by double clicking on it and zoomed out by double clicking while holding shift. If passed 'center', double-click zoom will zoom to the
	 * center of the view
	 * regardless of where the mouse was.
	 *
	 * @return
	 */
	public Boolean getDoubleClickZoom()
	{
		return doubleClickZoom;
	}

	/**
	 * Whether the map can be zoomed in by double clicking on it and zoomed out by double clicking while holding shift. If passed 'center', double-click zoom will zoom to the
	 * center of the view
	 * regardless of where the mouse was.
	 *
	 * @param doubleClickZoom
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setDoubleClickZoom(Boolean doubleClickZoom)
	{
		this.doubleClickZoom = doubleClickZoom;
		return (J) this;
	}

	/**
	 * Whether the map be draggable with mouse/touch or not.
	 *
	 * @return
	 */
	public Boolean getDragging()
	{
		return dragging;
	}

	/**
	 * Whether the map be draggable with mouse/touch or not.
	 *
	 * @param dragging
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setDragging(Boolean dragging)
	{
		this.dragging = dragging;
		return (J) this;
	}

	/**
	 * The Coordinate Reference System to use. Don't change this if you're not sure what it means.
	 *
	 * @return
	 */
	public CRS getCrs()
	{
		return crs;
	}

	/**
	 * The Coordinate Reference System to use. Don't change this if you're not sure what it means.
	 *
	 * @param crs
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setCrs(CRS crs)
	{
		this.crs = crs;
		return (J) this;
	}

	/**
	 * Initial geographic center of the map
	 *
	 * @return
	 */
	public LatitudeLongitueArray getCenter()
	{
		return center;
	}

	/**
	 * Initial geographic center of the map
	 *
	 * @param center
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setCenter(LatitudeLongitueArray center)
	{
		LeafletJs.requireLatLng("center", center, true);
		this.center = center;
		return (J) this;
	}

	/**
	 * Initial map zoom level
	 *
	 * @return
	 */
	public Number getZoom()
	{
		return zoom;
	}

	/**
	 * Initial map zoom level
	 *
	 * @param zoom
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setZoom(Number zoom)
	{
		LeafletJs.requireZoom("zoom", zoom);
		this.zoom = zoom;
		return (J) this;
	}

	/**
	 * Minimum zoom level of the map. Overrides any minZoom option set on map layers.
	 *
	 * @return
	 */
	public Number getMinZoom()
	{
		return minZoom;
	}

	/**
	 * Minimum zoom level of the map. Overrides any minZoom option set on map layers.
	 *
	 * @param minZoom
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setMinZoom(Number minZoom)
	{
		LeafletJs.requireZoom("minZoom", minZoom);
		this.minZoom = minZoom;
		return (J) this;
	}

	/**
	 * Maximum zoom level of the map. Overrides any maxZoom option set on map layers.
	 *
	 * @return
	 */
	public Number getMaxZoom()
	{
		return maxZoom;
	}

	/**
	 * Maximum zoom level of the map. Overrides any maxZoom option set on map layers.
	 *
	 * @param maxZoom
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setMaxZoom(Number maxZoom)
	{
		LeafletJs.requireZoom("maxZoom", maxZoom);
		this.maxZoom = maxZoom;
		return (J) this;
	}

	/**
	 * Array of layers that will be added to the map initially
	 *
	 * @return
	 */
	public Layer<?>[] getLayers()
	{
		return layers.toArray(new Layer<?>[0]);
	}

	/**
	 * Adds a layer to the map. Tile layers are added first by Leaflet in the order given, markers are added to the map after it is created.
	 *
	 * @param layer
	 * 		The layer to add, not null
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J addLayer(Layer<?> layer)
	{
		if (layer == null)
		{
			throw new IllegalArgumentException("A Leaflet layer must not be null");
		}
		layers.add(layer);
		return (J) this;
	}

	/**
	 * Array of layers that will be added to the map initially
	 *
	 * @param layers
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setLayers(Layer<?>[] layers)
	{
		this.layers.clear();
		if (layers != null)
		{
			for (Layer<?> layer : layers)
			{
				addLayer(layer);
			}
		}
		return (J) this;
	}

	/**
	 * When this option is set, the map restricts the view to the given geographical bounds, bouncing the user back if the user tries to pan outside the view. To set the
	 * restriction dynamically, use
	 * setMaxBounds method.
	 *
	 * @return
	 */
	public LatitudeLongitudeBounds<?> getMaxBounds()
	{
		return maxBounds;
	}

	/**
	 * When this option is set, the map restricts the view to the given geographical bounds, bouncing the user back if the user tries to pan outside the view. To set the
	 * restriction dynamically, use
	 * setMaxBounds method.
	 *
	 * @param maxBounds
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setMaxBounds(LatitudeLongitudeBounds<?> maxBounds)
	{
		this.maxBounds = maxBounds;
		return (J) this;
	}

	/**
	 * Whether the map zoom animation is enabled. By default it's enabled in all browsers that support CSS3 Transitions except Android.
	 *
	 * @return
	 */
	public Boolean getZoomAnimation()
	{
		return zoomAnimation;
	}

	/**
	 * Whether the map zoom animation is enabled. By default it's enabled in all browsers that support CSS3 Transitions except Android.
	 *
	 * @param zoomAnimation
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setZoomAnimation(Boolean zoomAnimation)
	{
		this.zoomAnimation = zoomAnimation;
		return (J) this;
	}

	/**
	 * Won't animate zoom if the zoom difference exceeds this value.
	 *
	 * @return
	 */
	public Number getZoomAnimationThreshold()
	{
		return zoomAnimationThreshold;
	}

	/**
	 * Won't animate zoom if the zoom difference exceeds this value.
	 *
	 * @param zoomAnimationThreshold
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setZoomAnimationThreshold(Number zoomAnimationThreshold)
	{
		this.zoomAnimationThreshold = zoomAnimationThreshold;
		return (J) this;
	}

	/**
	 * Whether the tile fade animation is enabled. By default it's enabled in all browsers that support CSS3 Transitions except Android.
	 *
	 * @return
	 */
	public Boolean getFadeAnimation()
	{
		return fadeAnimation;
	}

	/**
	 * Whether the tile fade animation is enabled. By default it's enabled in all browsers that support CSS3 Transitions except Android.
	 *
	 * @param fadeAnimation
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setFadeAnimation(Boolean fadeAnimation)
	{
		this.fadeAnimation = fadeAnimation;
		return (J) this;
	}

	/**
	 * Whether markers animate their zoom with the zoom animation, if disabled they will disappear for the length of the animation. By default it's enabled in all browsers that
	 * support CSS3
	 * Transitions except Android.
	 *
	 * @return
	 */
	public Boolean getMarkerZoomAnimation()
	{
		return markerZoomAnimation;
	}

	/**
	 * Whether markers animate their zoom with the zoom animation, if disabled they will disappear for the length of the animation. By default it's enabled in all browsers that
	 * support CSS3
	 * Transitions except Android.
	 *
	 * @param markerZoomAnimation
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setMarkerZoomAnimation(Boolean markerZoomAnimation)
	{
		this.markerZoomAnimation = markerZoomAnimation;
		return (J) this;
	}

	/**
	 * Defines the maximum size of a CSS translation transform. The default value should not be changed unless a web browser positions layers in the wrong place after doing a large
	 * panBy.
	 *
	 * @return
	 */
	public Number getTransform3DLimit()
	{
		return transform3DLimit;
	}

	/**
	 * Defines the maximum size of a CSS translation transform. The default value should not be changed unless a web browser positions layers in the wrong place after doing a large
	 * panBy.
	 *
	 * @param transform3DLimit
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setTransform3DLimit(Number transform3DLimit)
	{
		this.transform3DLimit = transform3DLimit;
		return (J) this;
	}

	/**
	 * If enabled, panning of the map will have an inertia effect where the map builds momentum while dragging and continues moving in the same direction for some time. Feels
	 * especially nice on touch
	 * devices. Enabled by default unless running on old Android devices.
	 *
	 * @return
	 */
	public Boolean getInertia()
	{
		return inertia;
	}

	/**
	 * If enabled, panning of the map will have an inertia effect where the map builds momentum while dragging and continues moving in the same direction for some time. Feels
	 * especially nice on touch
	 * devices. Enabled by default unless running on old Android devices.
	 *
	 * @param inertia
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setInertia(Boolean inertia)
	{
		this.inertia = inertia;
		return (J) this;
	}

	/**
	 * The rate with which the inertial movement slows down, in pixels/second².
	 *
	 * @return
	 */
	public Number getInertiaDeceleration()
	{
		return inertiaDeceleration;
	}

	/**
	 * The rate with which the inertial movement slows down, in pixels/second².
	 *
	 * @param inertiaDeceleration
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setInertiaDeceleration(Number inertiaDeceleration)
	{
		this.inertiaDeceleration = inertiaDeceleration;
		return (J) this;
	}

	/**
	 * Max speed of the inertial movement, in pixels/second.
	 *
	 * @return
	 */
	public Number getInertiaMaxSpeed()
	{
		return inertiaMaxSpeed;
	}

	/**
	 * Max speed of the inertial movement, in pixels/second.
	 *
	 * @param inertiaMaxSpeed
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setInertiaMaxSpeed(Number inertiaMaxSpeed)
	{
		this.inertiaMaxSpeed = inertiaMaxSpeed;
		return (J) this;
	}

	/**
	 * Max speed of the inertial movement, in pixels/second.
	 *
	 * @return
	 */
	public Number getEaseLinearity()
	{
		return easeLinearity;
	}

	/**
	 * Max speed of the inertial movement, in pixels/second.
	 *
	 * @param easeLinearity
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setEaseLinearity(Number easeLinearity)
	{
		this.easeLinearity = easeLinearity;
		return (J) this;
	}

	/**
	 * With this option enabled, the map tracks when you pan to another "copy" of the world and seamlessly jumps to the original one so that all overlays like markers and vector
	 * layers are still
	 * visible.
	 *
	 * @return
	 */
	public Boolean getWorldCopyJump()
	{
		return worldCopyJump;
	}

	/**
	 * With this option enabled, the map tracks when you pan to another "copy" of the world and seamlessly jumps to the original one so that all overlays like markers and vector
	 * layers are still
	 * visible.
	 *
	 * @param worldCopyJump
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setWorldCopyJump(Boolean worldCopyJump)
	{
		this.worldCopyJump = worldCopyJump;
		return (J) this;
	}

	/**
	 * If maxBounds is set, this option will control how solid the bounds are when dragging the map around. The default value of 0.0 allows the user to drag outside the bounds at
	 * normal speed, higher
	 * values will slow down map dragging outside bounds, and 1.0 makes the bounds fully solid, preventing the user from dragging outside the bounds.
	 *
	 * @return
	 */
	public Number getMaxBoundsViscosity()
	{
		return maxBoundsViscosity;
	}

	/**
	 * If maxBounds is set, this option will control how solid the bounds are when dragging the map around. The default value of 0.0 allows the user to drag outside the bounds at
	 * normal speed, higher
	 * values will slow down map dragging outside bounds, and 1.0 makes the bounds fully solid, preventing the user from dragging outside the bounds.
	 *
	 * @param maxBoundsViscosity
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setMaxBoundsViscosity(Number maxBoundsViscosity)
	{
		if (maxBoundsViscosity != null && (Double.isNaN(maxBoundsViscosity.doubleValue()) || maxBoundsViscosity.doubleValue() < 0 || maxBoundsViscosity.doubleValue() > 1))
		{
			throw new IllegalArgumentException("Leaflet maxBoundsViscosity must be between 0.0 and 1.0 but was " + maxBoundsViscosity);
		}
		this.maxBoundsViscosity = maxBoundsViscosity;
		return (J) this;
	}

	/**
	 * Makes the map focusable and allows users to navigate the map with keyboard arrows and +/- keys.
	 *
	 * @return
	 */
	public Boolean getKeyboard()
	{
		return keyboard;
	}

	/**
	 * Makes the map focusable and allows users to navigate the map with keyboard arrows and +/- keys.
	 *
	 * @param keyboard
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setKeyboard(Boolean keyboard)
	{
		this.keyboard = keyboard;
		return (J) this;
	}

	/**
	 * Amount of pixels to pan when pressing an arrow key.
	 *
	 * @return
	 */
	public Number getKeyboardPanDelta()
	{
		return keyboardPanDelta;
	}

	/**
	 * Amount of pixels to pan when pressing an arrow key.
	 *
	 * @param keyboardPanDelta
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setKeyboardPanDelta(Number keyboardPanDelta)
	{
		this.keyboardPanDelta = keyboardPanDelta;
		return (J) this;
	}

	/**
	 * Whether the map can be zoomed by using the mouse wheel. If passed 'center', it will zoom to the center of the view regardless of where the mouse was.
	 *
	 * @return
	 */
	public Boolean getScrollWheelZoom()
	{
		return scrollWheelZoom;
	}

	/**
	 * Whether the map can be zoomed by using the mouse wheel. If passed 'center', it will zoom to the center of the view regardless of where the mouse was.
	 *
	 * @param scrollWheelZoom
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setScrollWheelZoom(Boolean scrollWheelZoom)
	{
		this.scrollWheelZoom = scrollWheelZoom;
		return (J) this;
	}

	/**
	 * Limits the rate at which a wheel can fire (in milliseconds). By default user can't zoom via wheel more often than once per 40 ms.
	 *
	 * @return
	 */
	public Number getWheelDebounceTime()
	{
		return wheelDebounceTime;
	}

	/**
	 * Limits the rate at which a wheel can fire (in milliseconds). By default user can't zoom via wheel more often than once per 40 ms.
	 *
	 * @param wheelDebounceTime
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setWheelDebounceTime(Number wheelDebounceTime)
	{
		this.wheelDebounceTime = wheelDebounceTime;
		return (J) this;
	}

	/**
	 * How many scroll pixels (as reported by L.DomEvent.getWheelDelta) mean a change of one full zoom level. Smaller values will make wheel-zooming faster (and vice versa).
	 *
	 * @return
	 */
	public Number getWheelPxPerZoomLevel()
	{
		return wheelPxPerZoomLevel;
	}

	/**
	 * How many scroll pixels (as reported by L.DomEvent.getWheelDelta) mean a change of one full zoom level. Smaller values will make wheel-zooming faster (and vice versa).
	 *
	 * @param wheelPxPerZoomLevel
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setWheelPxPerZoomLevel(Number wheelPxPerZoomLevel)
	{
		this.wheelPxPerZoomLevel = wheelPxPerZoomLevel;
		return (J) this;
	}

	/**
	 * Enables simulation of contextmenu event, default is true for mobile Safari.
	 *
	 * @return
	 */
	public Boolean getTapHold()
	{
		return tapHold;
	}

	/**
	 * Enables simulation of contextmenu event, default is true for mobile Safari.
	 *
	 * @param tapHold
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setTapHold(Boolean tapHold)
	{
		this.tapHold = tapHold;
		return (J) this;
	}

	/**
	 * The max number of pixels a user can shift his finger during touch for it to be considered a valid tap.
	 *
	 * @return
	 */
	public Number getTapTolerance()
	{
		return tapTolerance;
	}

	/**
	 * The max number of pixels a user can shift his finger during touch for it to be considered a valid tap.
	 *
	 * @param tapTolerance
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setTapTolerance(Number tapTolerance)
	{
		this.tapTolerance = tapTolerance;
		return (J) this;
	}

	/**
	 * Whether the map can be zoomed by touch-dragging with two fingers. If passed 'center', it will zoom to the center of the view regardless of where the touch events (fingers)
	 * were. Enabled for
	 * touch-capable web browsers except for old Androids.
	 *
	 * @return
	 */
	public Boolean getTouchZoom()
	{
		return touchZoom;
	}

	/**
	 * Whether the map can be zoomed by touch-dragging with two fingers. If passed 'center', it will zoom to the center of the view regardless of where the touch events (fingers)
	 * were. Enabled for
	 * touch-capable web browsers except for old Androids.
	 *
	 * @param touchZoom
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setTouchZoom(Boolean touchZoom)
	{
		this.touchZoom = touchZoom;
		return (J) this;
	}

	/**
	 * Set it to false if you don't want the map to zoom beyond min/max zoom and then bounce back when pinch-zooming.
	 *
	 * @return
	 */
	public Boolean getBounceAtZoomLimits()
	{
		return bounceAtZoomLimits;
	}

	/**
	 * Set it to false if you don't want the map to zoom beyond min/max zoom and then bounce back when pinch-zooming.
	 *
	 * @param bounceAtZoomLimits
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public J setBounceAtZoomLimits(Boolean bounceAtZoomLimits)
	{
		this.bounceAtZoomLimits = bounceAtZoomLimits;
		return (J) this;
	}

	/**
	 * Validates the combination of options. Called when the map script is rendered, so options set after construction are
	 * checked as a whole: the initial zoom must lie between minZoom and maxZoom, minZoom must not exceed maxZoom and the
	 * bounds must be a valid south-west / north-east pair.
	 *
	 * @return this
	 *
	 * @throws IllegalArgumentException
	 * 		when the options contradict each other or a coordinate is outside the valid range
	 */
	@SuppressWarnings("unchecked")
	public J validate()
	{
		LeafletJs.requireLatLng("center", center, true);
		LeafletJs.requireZoom("zoom", zoom);
		LeafletJs.requireZoom("minZoom", minZoom);
		LeafletJs.requireZoom("maxZoom", maxZoom);
		if (minZoom != null && maxZoom != null && minZoom.doubleValue() > maxZoom.doubleValue())
		{
			throw new IllegalArgumentException("Leaflet minZoom (" + minZoom + ") must not be greater than maxZoom (" + maxZoom + ")");
		}
		if (zoom != null && minZoom != null && zoom.doubleValue() < minZoom.doubleValue())
		{
			throw new IllegalArgumentException("Leaflet zoom (" + zoom + ") must not be below minZoom (" + minZoom + ")");
		}
		if (zoom != null && maxZoom != null && zoom.doubleValue() > maxZoom.doubleValue())
		{
			throw new IllegalArgumentException("Leaflet zoom (" + zoom + ") must not be above maxZoom (" + maxZoom + ")");
		}
		if (maxBounds != null)
		{
			maxBounds.validate();
		}
		return (J) this;
	}

}
