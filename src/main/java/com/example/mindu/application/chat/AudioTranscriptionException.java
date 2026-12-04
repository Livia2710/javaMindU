package com.example.mindu.application.chat;

public class AudioTranscriptionException extends RuntimeException {
    private final int upstreamStatus;

    public AudioTranscriptionException(int upstreamStatus) {
        super("Mila transcription request failed");
        this.upstreamStatus = upstreamStatus;
    }

    public int getUpstreamStatus() {
        return upstreamStatus;
    }
}
