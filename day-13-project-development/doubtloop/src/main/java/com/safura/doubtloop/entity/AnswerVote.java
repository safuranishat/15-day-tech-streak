package com.safura.doubtloop.entity;

import jakarta.persistence.*;

@Entity
@Table(
    name = "answer_votes",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"answer_id", "user_id"}
    )
)
public class AnswerVote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "answer_id")
    private Answer answer;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    public AnswerVote() {
    }

    public AnswerVote(Answer answer, User user) {
        this.answer = answer;
        this.user = user;
    }
}
