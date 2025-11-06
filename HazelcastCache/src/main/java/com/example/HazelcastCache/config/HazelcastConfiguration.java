package com.example.HazelcastCache.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.hazelcast.config.Config;
import com.hazelcast.config.EvictionConfig;
import com.hazelcast.config.EvictionPolicy;
import com.hazelcast.config.MaxSizePolicy;

@Configuration
public class HazelcastConfiguration {
	@Bean
	public Config hazelcastConfig() {
		Config config = new Config();
		config.setInstanceName("hazelcast-instance");
		config.getMapConfig("products").setTimeToLiveSeconds(0)
				.setEvictionConfig(new EvictionConfig().setSize(200).setMaxSizePolicy(MaxSizePolicy.FREE_HEAP_SIZE)
						.setEvictionPolicy(EvictionPolicy.LRU));

		return config;

	}

}
