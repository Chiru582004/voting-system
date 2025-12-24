package com.voting.voting.Controller;

// ... other imports
import com.voting.voting.DTO.PollOptionResponse;
import com.voting.voting.DTO.PollRequest;
import com.voting.voting.DTO.PollResponse;
import com.voting.voting.Entity.Poll;
import com.voting.voting.Entity.PollOptionData;
import com.voting.voting.Entity.User;
import com.voting.voting.Repository.PollRepository;
import com.voting.voting.Repository.UserRepository;
import com.voting.voting.Repository.VoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.print.DocFlavor;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID; // For generating unique option IDs
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@RestController
@RequestMapping("/api/polls")
public class PollController {

    @Autowired
    private PollRepository pollRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private VoteRepository voteRepository; // Needed for vote counts

    // Create a new poll
    @PostMapping("/user/{userId}")
    public ResponseEntity<PollResponse> createPoll(@PathVariable Long userId, @RequestBody PollRequest request) {
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return ResponseEntity.badRequest().build();
        }

        Poll poll = new Poll();
        poll.setQuestion(request.getQuestion());
        poll.setIsPublished(request.getIsPublished());
        poll.setCreatedAt(LocalDateTime.now());
        poll.setUpdatedAt(LocalDateTime.now());
        poll.setCreator(user);

        // Create the list of options with unique IDs
        List<String> optionTexts = request.getOptions();
        List<PollOptionData> options = IntStream.range(1, optionTexts.size())
                .mapToObj(i -> new PollOptionData((long) i, optionTexts.get(i))) // Cast index 'i' to long
                .collect(Collectors.toList());

        poll.setOptions(options);

        Poll savedPoll = pollRepository.save(poll);

        // Build and return the response DTO
        return ResponseEntity.ok(mapPollToResponse(savedPoll));
    }

    // Get poll by ID
    @GetMapping("/{id}")
    public ResponseEntity<PollResponse> getPollById(@PathVariable Long id) {
        Poll poll = pollRepository.findById(id).orElse(null);
        if (poll == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(mapPollToResponse(poll));
    }

    // Helper method to map Poll entity to PollResponse DTO
    private PollResponse mapPollToResponse(Poll poll) {
        PollResponse response = new PollResponse();
        response.setId(poll.getId());
        response.setQuestion(poll.getQuestion());
        response.setPublished(poll.getIsPublished());
        response.setCreatedAt(poll.getCreatedAt());
        response.setUpdatedAt(poll.getUpdatedAt());
        response.setCreatorId(poll.getCreator().getId());

        // Map options and calculate vote counts for each
        List<PollOptionResponse> optionResponses = poll.getOptions().stream().map(opt -> {
            PollOptionResponse dto = new PollOptionResponse();
            dto.setId(opt.getId()); // opt.getId() is now a Long
            dto.setQuestion(opt.getQuestion());
            dto.setPollId(poll.getId());
            // This requires a custom query in your VoteRepository
            long count = voteRepository.countByPollAndOptionId(poll, opt.getId());
            dto.setVoteCount(count);
            return dto;
        }).collect(Collectors.toList());

        response.setOptions(optionResponses);
        return response;
    }
}