package com.example.hashmap.good;

import java.util.Objects;

public class GoodUser {
    private final String email;
    public GoodUser(String email) {
        this.email = email;
    }

    @Override

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof GoodUser that)) return false;
        return Objects.equals(email, that.email);

    }

    @Override
    public int hashCode() {
        return Objects.hash(email);

    }
}
