package com.sof;

import java.net.http.HttpResponse;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: github-activity <username>");
        }
        else if (args.length > 1) {
            System.out.println("Too many arguments");
        }
        else {
            String user = args[0];
            System.out.println("Fetching activity of user " + user);
            GithubService api = new GithubService();
            try {
                List<Event> response = api.getUserEvents(user);
                if(response.isEmpty()) {
                    System.out.println("No recent activity");
                    return;
                }

                for(Event event : response) {
                    System.out.println(event.getDescription());
                }
            }
            catch (GithubException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}