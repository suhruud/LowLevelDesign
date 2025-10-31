package StackOverflow;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

public class Question implements Search {
    String questionText;
    String title;
    Member askedBy;
    List<Answer> answers;
    List<Comment> comments;

    Set<Tag> tags;

    Bounty bounty;

    QuestionStatus questionStatus;

    List<ChangeLog<Question>> changeLogs;

    int upvotes;
    int views;

    LocalDateTime createdOn;

    public void edit(Question question) {
        // edit logic
    }

    public void delete() {
    }

    public void undelete() {
    }

    public void upvote(Member member) {
        // check for duplicate upvote by same user
        // update reputation of member
        upvotes++;
    }

    @Override
    public List<Question> search(String query) {
        // logic to search questions based on query
        return List.of();
    }
}
