package com.example.hashmap.bad;

import java.util.Objects;

public class PoorHashUser {
    private final String email;
    public PoorHashUser(String email) {
        this.email = email;
    }

    @Override

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PoorHashUser that)) return false;
        return Objects.equals(email, that.email);

    }

    @Override
    public int hashCode() {
        return 1;
    }
}
