package com.poll.pollapp.service;

import com.poll.pollapp.model.Option;
import com.poll.pollapp.model.Poll;
import com.poll.pollapp.repository.OptionRepository;
import com.poll.pollapp.repository.PollRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OptionService {
    private final OptionRepository optionRepository;
    private final PollRepository pollRepository;

    public void deleteOption(Long id){
        optionRepository.deleteById(id);
    }

    public Option addOption(Long pollId, String optionName){
        Poll poll = pollRepository.findById(pollId)
                .orElseThrow(() -> new RuntimeException("Poll not found "));

        Option option = Option.builder()
                .text(optionName)
                .vote(0)
                .poll(poll)
                .build();

        return optionRepository.save(option);
    }
}
