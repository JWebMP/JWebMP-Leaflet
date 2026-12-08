package com.jwebmp.plugins.leaflet.implementations;

import com.guicedee.client.services.config.IGuiceScanJarExclusions;
import com.guicedee.client.services.config.IGuiceScanModuleExclusions;

import java.util.LinkedHashSet;
import java.util.Set;

/** SPI services and direct resource access do not require scanning this library. */
public class LeafletExclusionsModule
		implements IGuiceScanModuleExclusions<LeafletExclusionsModule>,
		IGuiceScanJarExclusions<LeafletExclusionsModule>
{
	@Override
	public Set<String> excludeModules()
	{
		return Set.of("com.jwebmp.plugins.leaflet");
	}

	@Override
	public Set<String> excludeJars()
	{
		Set<String> jars = new LinkedHashSet<>();
		jars.add("leaflet.jar");
		for (int digit = 0; digit <= 9; digit++)
		{
			jars.add("leaflet-" + digit + "*.jar");
		}
		return jars;
	}
}
