package org.example.session02_b5.controller;


import org.example.session02_b5.service.GenieService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/genie")
public class GenieController {
    private final GenieService service;
    public GenieController(GenieService service) {
        this.service = service;
    }
    @PostMapping("/wish1")
    public ResponseEntity<?> wish1(@RequestBody String wish) {
        return ResponseEntity.ok(service.wish1(wish));
    }
    @PutMapping("/wish2")
    public ResponseEntity<?> wish2(@RequestBody String wish) {
        return ResponseEntity.ok(service.wish2(wish));
    }
    @GetMapping("/wish3")
    public ResponseEntity<?> wish3() {
        return ResponseEntity.ok(service.wish3());
    }
    @GetMapping("/history")
    public ResponseEntity<?> history() {
        return ResponseEntity.ok(service.getHistory());
    }
    @GetMapping("/remaining")
    public ResponseEntity<?> remaining() {
        return ResponseEntity.ok(service.getWishesLeft());
    }
}
