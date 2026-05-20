package org.tayatu;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


public class ActivityTracker {
    private static final int TOP_N_USERS = 3;
    private final  ConcurrentHashMap<String, UserActivity> userActivityMapping;


    public ActivityTracker() {
        this.userActivityMapping = new ConcurrentHashMap<>();
    }

    public void addActivity(String user, String activity){
        UserActivity userActivity = this.userActivityMapping.computeIfAbsent(user, UserActivity::new);
        userActivity.logActivity(activity);
    }

    public List<String> getTopUsers(){
        return userActivityMapping.entrySet().stream()
                .map(e -> Map.entry(e.getKey(), e.getValue().getActivityCount()))
                .sorted((a, b) -> Integer.compare(b.getValue(), a.getValue()))
                .limit(TOP_N_USERS)
                .map(Map.Entry::getKey)
                .toList();
    }

}
