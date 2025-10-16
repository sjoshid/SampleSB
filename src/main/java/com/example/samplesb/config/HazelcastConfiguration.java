package com.example.samplesb.config;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.client.config.ClientConfig;
import com.hazelcast.core.HazelcastInstance;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HazelcastConfiguration {
  @Value("${hz.ips}")
  public String[] ips;

  @Bean
  public ClientConfig hazelcastClientConfig() {
    ClientConfig config = new ClientConfig();
    config.getNetworkConfig().addAddress(ips);
    return config;
  }

  @Bean
  public HazelcastInstance hazelcastClientInstance(ClientConfig clientConfig) {
    return HazelcastClient.newHazelcastClient(clientConfig);
  }
}
