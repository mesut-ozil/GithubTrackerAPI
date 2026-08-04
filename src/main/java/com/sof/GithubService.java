package com.sof;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;

import static java.time.temporal.ChronoUnit.SECONDS;

public class GithubService {

    private final HttpClient client;
    private final Parser parser;

    public GithubService() {
        parser = new Parser();
        client = HttpClient.newHttpClient(); //creates new client
    }

    public List<Event> getUserEvents(String username) throws GithubException {
        String url = "https://api.github.com/users/" + username + "/events"; //URL endpoint for user events

        HttpRequest request = HttpRequest.newBuilder()
                .timeout(Duration.of(10, SECONDS))
                .uri(URI.create(url))
                .header("Accept", "application/vnd.github+json")
                .GET()
                .build(); //HTTP request to be sent to API. Specifies recommended header as well as the method

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString()); //Sending request, with response given as a string
            int status = response.statusCode();
            switch(status) { //handles status codes
                case 200: //normal
                    try {
                        return parser.parse(response.body());
                    } catch (IOException e) {
                        throw new GithubException.JSONException("Unable to read JSON");
                    }
                case 404: //user not found
                    throw new GithubException.UserNotFoundException("404 error. User " + username + " not found");
                case 403: //rate limit exceeded
                    throw new GithubException.RateLimitException("Rate limit exceeded. Please try again later");
                default: //default case for any other status codes
                    throw new GithubException.ApiException("GitHub API returned an unexpected error: " + status);
            }
        } catch (IOException e) { //handles communication exceptions
            throw new GithubException.NetworkException("Could not connect to GitHub");
        } catch (InterruptedException e) {
            throw new GithubException.NetworkException("Request interrupted");
        }
    }
}
