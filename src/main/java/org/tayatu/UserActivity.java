package org.tayatu;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class UserActivity {
    private final String user;
    private final AtomicInteger activityCount;
    private final Deque<String> activities;
    private static final int MAX_ACTIVITIES_SIZE = 10;

    public UserActivity(String user) {
        this.user = user;
        this.activityCount = new AtomicInteger(0);
        this.activities = new ArrayDeque<>();
    }

    public synchronized void logActivity(String activity) {
        activityCount.incrementAndGet();
        activities.addLast(activity);
        if (activities.size() > MAX_ACTIVITIES_SIZE) {
            activities.pollFirst();
        }
    }

    public String getUser() {
        return user;
    }

    public synchronized List<String> getActivities() {
        return new ArrayList<>(this.activities);
    }

    public int getActivityCount() {
        return this.activityCount.get();
    }
}
