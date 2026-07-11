package com.examly.springapp.controller;

import com.examly.springapp.model.SocialConnection;
import com.examly.springapp.service.SocialConnectionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/social")
public class SocialConnectionController {

    private final SocialConnectionService socialConnectionService;

    public SocialConnectionController(SocialConnectionService socialConnectionService) {
        this.socialConnectionService = socialConnectionService;
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<SocialConnection>> getConnectionsForUser(@PathVariable Long userId) {
        return ResponseEntity.ok(socialConnectionService.getConnectionsForUser(userId));
    }

    @GetMapping("/user/{userId}/requests")
    public ResponseEntity<List<SocialConnection>> getIncomingRequests(@PathVariable Long userId) {
        return ResponseEntity.ok(socialConnectionService.getIncomingRequests(userId));
    }

    @PostMapping
    public ResponseEntity<SocialConnection> sendRequest(@RequestBody SocialConnection connection) {
        return ResponseEntity.ok(socialConnectionService.sendRequest(connection));
    }

    // body example: {"status": "ACCEPTED"}  or {"status": "DECLINED"}
    @PutMapping("/{id}/respond")
    public ResponseEntity<SocialConnection> respondToRequest(@PathVariable Long id, @RequestBody Map<String, String> body) {
        SocialConnection.Status status = SocialConnection.Status.valueOf(body.get("status"));
        return ResponseEntity.ok(socialConnectionService.respondToRequest(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> removeConnection(@PathVariable Long id) {
        socialConnectionService.removeConnection(id);
        return ResponseEntity.ok("Connection removed successfully");
    }
}
