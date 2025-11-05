package com.jwt.example.models;

public class JwtResponse {

    private String jwtToken;
    private String username;

    // Private constructor so objects can only be created using the Builder
    private JwtResponse(Builder builder) {
        this.jwtToken = builder.jwtToken;
        this.username = builder.username;
    }

    // Getters
    public String getJwtToken() {
        return jwtToken;
    }

    public String getUsername() {
        return username;
    }

    // Static nested Builder class
    public static class Builder {
        private String jwtToken;
        private String username;

        public Builder jwtToken(String jwtToken) {
            this.jwtToken = jwtToken;
            return this;
        }

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public JwtResponse build() {
            return new JwtResponse(this);
        }
    }

    // Static method to start builder chain
    public static Builder builder() {
        return new Builder();
    }
}
