package com.sof;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Parser {

    private final ObjectMapper mapper = new ObjectMapper(); //instantiate the mapper

    public List<Event> parse(String json) throws IOException {
        List<Event> events = new ArrayList<>();
        JsonNode root = mapper.readTree(json); //create a tree from the JSON

        if(root.isEmpty()) { //return empty list if response is empty
            return new ArrayList<>();
        }

        for(JsonNode node : root) { //loop through each event, extracting the type of event and name of repo
            String type = node.get("type").asText();
            String name = node.get("repo").get("name").asText();
            Event event = new Event(type, name);
            events.add(event);
        }

        return events;
    }
}
