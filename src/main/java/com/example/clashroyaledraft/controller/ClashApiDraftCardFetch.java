package com.example.clashroyaledraft.controller;

import com.example.clashroyaledraft.dto.Player;
import com.example.clashroyaledraft.feign.ClashApiPlayerClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClashApiDraftCardFetch {

    private final ClashApiPlayerClient clashApiPlayerClient;

    public ClashApiDraftCardFetch(ClashApiPlayerClient clashApiPlayerClient) {
        this.clashApiPlayerClient = clashApiPlayerClient;
    }

    @GetMapping(value = "/getPlayer/{playerid}", produces = "application/json")
    public ResponseEntity<Player> getPlayer(@PathVariable String playerid) {
        return ResponseEntity.ok(clashApiPlayerClient.getPlayer(playerid));
    }
}
