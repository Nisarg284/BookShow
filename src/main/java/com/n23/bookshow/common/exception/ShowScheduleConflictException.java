package com.n23.bookshow.common.exception;

public class ShowScheduleConflictException extends RuntimeException {
    public ShowScheduleConflictException(Long screenId) {
        super("Screen" + screenId + " already has a show scheduled during this time.");
    }
}
