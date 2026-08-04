package com.sof;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Event {

    private String type;
    private String name;

    public Event(String type, String name) {
        this.type = type;
        this.name = name;
    }

    public String getType() { return type; }

    public String getRepoName() { return name; }

    public String getDescription() {
        switch(type) { //statement to be returned for each type
            case "PushEvent":
                return "- Pushed commits to " + name;

            case "CreateEvent":
                return "- Created something in " + name;

            case "WatchEvent":
                return "- Starred " + name;

            case "ForkEvent":
                return "- Forked " + name;

            case "IssuesEvent":
                return "- Created an issue in " + name;

            case "PullRequestEvent":
                return "- Created a pull request in " + name;

            default:
                return "- Did " + type + " in " + name;
        }
    }
}
