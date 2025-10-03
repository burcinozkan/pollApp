package com.poll.pollapp.service;

import com.poll.pollapp.model.Option;
import com.poll.pollapp.model.Poll;
import com.poll.pollapp.repository.OptionRepository;
import com.poll.pollapp.repository.PollRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PollService {

    private final PollRepository  pollRepository;
    private final OptionRepository optionRepository;

    public List<Poll> getAllPolls() {
        return pollRepository.findAll();
    }

    public Poll savePoll(Poll poll) {
        for(Option option : poll.getOptions()) {
            option.setPoll(poll);
        }
        return pollRepository.save(poll);
    }

    public Poll getPollById(long id) {
        return pollRepository.findById(id).orElse(null);
    }

    public void vote(long optionId) {
        Option opt = optionRepository.findById(optionId).orElse(null);
        opt.setVote(opt.getVote() + 1);
        optionRepository.save(opt);
    }

}
