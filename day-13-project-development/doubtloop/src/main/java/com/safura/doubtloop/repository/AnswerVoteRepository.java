package com.safura.doubtloop.repository;

import com.safura.doubtloop.entity.AnswerVote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnswerVoteRepository extends JpaRepository<AnswerVote, Long> {

    boolean existsByAnswerIdAndUserId(Long answerId, Long userId);
}
