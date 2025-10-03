package com.poll.pollapp.controller;

import com.poll.pollapp.model.Poll;
import com.poll.pollapp.service.PollService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PollController {
    private final PollService pollService;

    public PollController(PollService pollService) {
        this.pollService = pollService;   //consturactor inj
    }

    // list all polls

    @GetMapping("/")
    public String listAll(Model model) {
        model.addAttribute("polls", pollService.getAllPolls());
        model.addAttribute("poll", new Poll()); // form için boş obje

        return "polls";
    }

    //add new poll
    @PostMapping("/polls")
    public String createPoll(@ModelAttribute Poll poll) {
        pollService.savePoll(poll);
        return "redirect:/";
    }
    //vote

    @PostMapping("/vote/{id}")
    public String vote(@PathVariable Long id){
        pollService.vote(id);
        return "redirect:/";
    }
}
