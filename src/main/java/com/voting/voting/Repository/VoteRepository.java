package com.voting.voting.Repository;

import com.voting.voting.Entity.Poll;
import com.voting.voting.Entity.Vote;
import com.voting.voting.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface VoteRepository extends JpaRepository<Vote, Long> {
    List<Vote> findByOptionId(Poll pollOption);
    Optional<Vote> findByUserAndPoll(User user, Poll poll);
    long countByOptionId(Long optionId);
    long countByPollAndOptionId(Poll poll, Long optionId);


}