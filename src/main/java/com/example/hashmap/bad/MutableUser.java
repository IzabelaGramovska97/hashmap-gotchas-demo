package com.example.hashmap.bad;

import java.util.Objects;

public class MutableUser {
    private String email;

    public MutableUser(String email) {
        this.email = email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MutableUser that)) return false;
        return Objects.equals(email, that.email);

    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }
}
