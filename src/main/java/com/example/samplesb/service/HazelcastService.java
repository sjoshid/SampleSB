package com.example.samplesb.service;

import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HazelcastService {
  private final HazelcastInstance hazelcastClientInstance;

  @EventListener(ApplicationReadyEvent.class)
  public void init() {
    hazelcastClientInstance.getMap("family");
  }

  public void insertInMap(String key, String value) {
    IMap<String, String> map = hazelcastClientInstance.getMap("family");
    map.put(key,value);
  }

  public String lookup(String key) {
    IMap<String, String> map = hazelcastClientInstance.getMap("family");
    return map.get(key);
  }
}
