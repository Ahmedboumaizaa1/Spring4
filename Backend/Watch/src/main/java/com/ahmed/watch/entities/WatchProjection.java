package com.ahmed.watch.entities;

import org.springframework.data.rest.core.config.Projection;

@Projection(name="nomWatch",types= {Watch.class})
public interface WatchProjection {
	public String getNomWatch();
}
