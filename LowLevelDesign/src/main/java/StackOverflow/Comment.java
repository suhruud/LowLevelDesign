package StackOverflow;

import java.time.LocalDateTime;
import java.util.List;

public class Comment {
    String comment;
    Member createdBy;
    int upvotes;
    int flags;
    LocalDateTime createdOn;

    List<ChangeLog<Comment>> changeLogs;

    public void upvote(){
        // check for duplicate upvote by same user
        // update reputation of member
        upvotes++;
    }

    public void flag(){
        flags++;
    }
}
