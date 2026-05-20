package org.tayatu;

import java.util.*;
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
        PriorityQueue<UserActivity> minHeap = new PriorityQueue<>(
                TOP_N_USERS +1 ,
                Comparator.comparingInt(UserActivity::getActivityCount)
        );


        this.userActivityMapping.forEach((user, userActivity) ->{
            minHeap.add(userActivity);

            if(minHeap.size() > TOP_N_USERS ){
                minHeap.poll();
            }
        });
        List<UserActivity> topUsersList = new ArrayList<>(minHeap);
//        topUsersList.sort(
//                (a, b) ->
//                        Integer.compare(b.getActivityCount(), a.getActivityCount())
//        );
        topUsersList.sort(Comparator.comparingInt(UserActivity::getActivityCount).reversed());

        return topUsersList.stream().map(UserActivity::getUser).toList();
    }

}
