package StackOverflow;

import java.util.List;

public class Member {
    Account account;
    int reputation;
    List<Badge> badges;
    public boolean createQuestion(Question question){
        //logic to check if the member has enough reputation to ask a question
        return true;
    }

    public boolean createAnswer(Answer answer){
        //logic to check if the member has enough reputation to answer a question
        return true;
    }

    public boolean createComment(Comment comment){
        //logic to check if the member has enough reputation to comment on a question or answer
        return true;
    }

    public boolean flagQuestion(Question question){
        //logic to check if the member has enough reputation to flag a question
        return true;
    }

    public boolean flagAnswer(Answer answer){
        //logic to check if the member has enough reputation to flag an answer
        return true;
    }
}
