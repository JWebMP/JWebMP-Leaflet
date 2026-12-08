package com.jwebmp.plugins.leaflet;

import com.jwebmp.core.Feature;
import com.jwebmp.core.base.ComponentHierarchyBase;
import com.jwebmp.plugins.leaflet.options.LatitudeLongitudeBounds;
import com.jwebmp.plugins.leaflet.options.Layer;
import com.jwebmp.plugins.leaflet.options.LeafletJs;


/**
 * Creates the Leaflet map on its component: {@code L.map(id, options)}, then adds the layers and fits the viewport. The map is
 * published as the global {@code map_<id>} so scripts can keep working with it afterwards.
 *
 * @param <J>
 * 		The self type
 *
 * @author GedMarc
 * @since 09 Jun 2017
 */
public class LeafletFeature<J extends LeafletFeature<J>>
		extends Feature<J, LeafletOptions<?>, J>
{
	/**
	 * Bounds the viewport is fitted to once the map exists
	 */
	private LatitudeLongitudeBounds<?> fitBounds;

	/*
	 * Constructs a new LeafletFeature
	 */
	public LeafletFeature(ComponentHierarchyBase component)
	{
		super("LeafletFeature", component);
		// the map is created from the element id, so it has to be in the markup
		component.setRenderIDAttribute(true);
	}

	/**
	 * The name of the global the map is published as for a component id
	 *
	 * @param componentId
	 * 		The id of the map component
	 *
	 * @return {@code map_} followed by the id, with anything that is not valid in an identifier replaced
	 */
	public static String mapVariable(String componentId)
	{
		return "map_" + componentId.replaceAll("[^A-Za-z0-9_$]", "_");
	}

	/**
	 * Adding a feature to a component renders it once, before the caller has had the chance to set any options. The script is
	 * therefore rebuilt from the current options every time it is rendered, which is also where they are validated.
	 */
	@Override
	public StringBuilder renderJavascript()
	{
		getQueries().clear();
		setRenderAfterLoad(false);
		return super.renderJavascript();
	}

	@Override
	protected void assignFunctionsToComponent()
	{
		LeafletOptions<?> options = getOptions();
		options.validate();
		String id = getComponent().asBase()
		                          .getID();
		String map = "window." + mapVariable(id);

		String optionsScript = LeafletJs.json(options);
		if (options.getCrs() != null)
		{
			optionsScript = "Object.assign(" + optionsScript + ",{crs:" + options.getCrs()
			                                                                        .toJavaScript() + "})";
		}
		StringBuilder script = new StringBuilder();
		script.append(map)
		      .append(" = L.map(")
		      .append(LeafletJs.quote(id))
		      .append(", ")
		      .append(optionsScript)
		      .append(");")
		      .append('\n');
		for (Layer<?> layer : options.getLayers())
		{
			script.append(layer.toJavaScript())
			      .append(".addTo(")
			      .append(map)
			      .append(");")
			      .append('\n');
		}
		if (fitBounds != null)
		{
			script.append(map)
			      .append(".fitBounds(")
			      .append(fitBounds.toJavaScript())
			      .append(");")
			      .append('\n');
		}
		addQuery(script.toString());
	}

	/**
	 * The bounds the viewport is fitted to after the map has been created, or null
	 *
	 * @return the bounds
	 */
	public LatitudeLongitudeBounds<?> getFitBounds()
	{
		return fitBounds;
	}

	/**
	 * Fits the viewport to the bounds once the map is created, which sets the centre and zoom to show them all. Needs no
	 * initial centre and zoom on the options.
	 *
	 * @param fitBounds
	 * 		The bounds, validated when rendered
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J setFitBounds(LatitudeLongitudeBounds<?> fitBounds)
	{
		this.fitBounds = fitBounds;
		return (J) this;
	}

	/**
	 * Returns the options
	 *
	 * @return the options, created on demand
	 */
	@Override
	public LeafletOptions<?> getOptions()
	{
		if (super.getOptions() == null)
		{
			setOptions(new LeafletOptions<>());
		}
		return super.getOptions();
	}
}
