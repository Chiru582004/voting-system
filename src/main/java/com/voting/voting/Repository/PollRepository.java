package com.voting.voting.Repository;

import com.voting.voting.Entity.Poll;
import com.voting.voting.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PollRepository extends JpaRepository<Poll, Long> {
    List<Poll> findByCreator(User creator);
    List<Poll> findByIsPublishedTrue();
}