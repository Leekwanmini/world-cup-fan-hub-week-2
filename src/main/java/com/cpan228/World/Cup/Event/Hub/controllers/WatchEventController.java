package com.cpan228.World.Cup.Event.Hub.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.cpan228.World.Cup.Event.Hub.model.WatchEvent;
import com.cpan228.World.Cup.Event.Hub.service.MatchService;
import com.cpan228.World.Cup.Event.Hub.service.WatchEventService;

import jakarta.validation.Valid;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

@Controller
public class WatchEventController {

    private WatchEventService watchEventService;
    private MatchService matchService;

    public WatchEventController(
            WatchEventService watchEventService,
            MatchService matchService){

        this.watchEventService = watchEventService;
        this.matchService = matchService;
    }

    @GetMapping("/create-event")
    public String displayCreateEvent(Model model){
        model.addAttribute("watchEvent", new WatchEvent());
        model.addAttribute("matches", matchService.getMatchList());
        return "create-event";
    }

    @PostMapping("/create-event")
    public String createEvent(@Valid WatchEvent watchEvent,BindingResult bindingResult,
            Model model){
        if(bindingResult.hasErrors()){
            model.addAttribute("matches", matchService.getMatchList());
            return "create-event";
        }

        if(watchEvent.getMatch() != null){
            watchEvent.setMatch(matchService.getMatchById(watchEvent.getMatch().getId()));
        }// I created getMatchById in MatchService.java

        watchEventService.addEvent(watchEvent);
        return "redirect:/event";
    }

    @GetMapping("/event")
    public String displayEvents(Model model){

        model.addAttribute(
                "event",
                watchEventService.getWatchEventList());
        return "event";
    }
}
