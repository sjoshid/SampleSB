package com.example.samplesb.service;

import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class HazelcastService {
  private final HazelcastInstance hazelcastClientInstance;

  @EventListener(ApplicationReadyEvent.class)
  public void init() {
    hazelcastClientInstance.getMap("family");
  }

  public void insertInMap(String key, String value) {
    IMap<String, String> map = hazelcastClientInstance.getMap("family");ljafdlsj

    map.put(key,value);

  }

  public String lookup(String key) {
    IMap<String, String> map = hazelcastClientInstance.getMap("family");
    return map.get(key);
  }
  public boolean isIsomorphic(String s, String t) {
    char [] schar = s.toCharArray();
    Map<Character, Integer> cnt1 = new HashMap<>();

    for (char c: schar) {
      int cnt = cnt1.computeIfAbsent(c, k -> 0) + 1;
    }
    Set<Integer> values = new HashSet<>(cnt1.values());
    return true;

  }
}
