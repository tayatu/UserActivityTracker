package org.tayatu;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicInteger;

public class UserActivity {
    private final String user;
    private final AtomicInteger activityCount;
    private final ConcurrentLinkedDeque<String> activities;
    private static final int MAX_ACTIVITIES_SIZE = 10;

    public UserActivity(String user) {
        this.user = user;
        this.activityCount = new AtomicInteger(0);
        this.activities = new ConcurrentLinkedDeque<>();
    }

    private void updateActivityCount(){
        this.activityCount.incrementAndGet();
    }

    public void logActivity(String activity) {
        updateActivityCount();
        activities.addLast(activity);

        while (activities.size() > MAX_ACTIVITIES_SIZE) {
            activities.pollFirst();
        }

    }

    public String getUser() {
        return user;
    }

    // Helper to read the history safely without exposing the raw queue
    public List<String> getActivities() {
        return new ArrayList<>(this.activities);
    }

    public int getActivityCount() {
        return  this.activityCount.get();
    }
}
