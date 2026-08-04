package com.sof;

public class GithubException extends Exception {

    public GithubException(String message) {
        super(message);
    }

    public static class UserNotFoundException extends GithubException {

        public UserNotFoundException(String message) {
            super(message);
        }
    }

    public static class RateLimitException extends GithubException {

        public RateLimitException(String message) {
            super(message);
        }
    }

    public static class NetworkException extends GithubException {

        public NetworkException(String message) {
            super(message);
        }
    }

    public static class ApiException extends GithubException {

        public ApiException(String message) {
            super(message);
        }
    }

    public static class JSONException extends GithubException {
        public JSONException(String message) {
            super(message);
        }
    }
}
