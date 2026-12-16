package com.nd2k.follow_up.feed.core.domain;

public record FeedStats(int count, long totalDurationInMinutes, long averageInMinutes, long cumulativeDurationInMinutes) {
}
