package com.voting.voting.Controller;

import com.voting.voting.DTO.*;
import com.voting.voting.Entity.*;
import com.voting.voting.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/votes")
public class VoteController {

    @Autowired
    private VoteRepository voteRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PollRepository pollOptionRepository;

    // Cast a vote
    @PostMapping
    public ResponseEntity<VoteResponse> castVote(@RequestBody VoteRequest request) {
        Optional<User> userOpt = userRepository.findById(request.getUserId());
        Optional<Poll> optionOpt = pollOptionRepository.findById(request.getPollOptionId());

        if (userOpt.isEmpty() || optionOpt.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        User user = userOpt.get();
        Poll option = optionOpt.get();

        // Prevent duplicate voting
        if (voteRepository.findByUserAndPoll(user, option).isPresent()) {
            return ResponseEntity.badRequest().build();
        }

        Vote vote = new Vote();
        vote.setUser(user);
        vote.setPoll(option);

        Vote savedVote = voteRepository.save(vote);

        VoteResponse response = new VoteResponse();
        response.setId(savedVote.getId());
        response.setUserId(user.getId());
        response.setPollOptionId(option.getId());
        response.setPollOptionText(option.getQuestion());
        response.setPollQuestion(option.getQuestion());

        return ResponseEntity.ok(response);
    }
}
