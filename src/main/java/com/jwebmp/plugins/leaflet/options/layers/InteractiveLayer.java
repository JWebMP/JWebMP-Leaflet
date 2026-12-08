package com.jwebmp.plugins.leaflet.options.layers;

import com.jwebmp.plugins.leaflet.options.Layer;

/**
 * A layer that can emit mouse events
 *
 * @param <J>
 * 		The self type
 *
 * @author GedMarc
 * @since 10 Jun 2017
 */
public abstract class InteractiveLayer<J extends InteractiveLayer<J>>
		extends Layer<J>
{
	/**
	 * If false, the layer will not emit mouse events and will act as a part of the underlying map.
	 */
	private Boolean interactive;

	/*
	 * Constructs a new InteractiveLayer
	 */
	public InteractiveLayer()
	{
		//Nothing needed
	}

	/**
	 * If false, the layer will not emit mouse events and will act as a part of the underlying map.
	 *
	 * @return the interactive flag
	 */
	public Boolean getInteractive()
	{
		return interactive;
	}

	/**
	 * If false, the layer will not emit mouse events and will act as a part of the underlying map.
	 *
	 * @param interactive
	 * 		If the layer should be interactive
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setInteractive(Boolean interactive)
	{
		this.interactive = interactive;
		return (J) this;
	}
}
