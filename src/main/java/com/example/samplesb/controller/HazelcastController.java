package com.example.samplesb.controller;

import com.example.samplesb.service.HazelcastService;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class HazelcastController {
  private final HazelcastService hazelcastService;

  @PostMapping(value = "/create", consumes = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<String> create(@RequestBody Map<String, String> req) {
    hazelcastService.insertInMap(req.get("key"), req.get("value"));
    return ResponseEntity.ok("Insert key and value");
  }

  @GetMapping(value = "/lookup/{key}", produces = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<String> lookup(@PathVariable String key) {
    String value = hazelcastService.lookup(key);
    return ResponseEntity.ok(value);
  }
}
