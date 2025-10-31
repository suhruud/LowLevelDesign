package StackOverflow;

import java.time.LocalDateTime;
import java.util.List;

public class Answer {
    String answer;
    Member createdBy;
    List<Comment> commentList;
    int upvotes;
    int flags;
    boolean accepted;
    LocalDateTime createdOn;
    List<ChangeLog<Answer>> changeLogs;

    public void edit(String newAnswer){
        this.answer = newAnswer;
    }

    public void flag(){
        flags++;
    }

    public void upvote(){
        // check for duplicate upvote by same user
        // update reputation of member
        upvotes++;
    }



}
