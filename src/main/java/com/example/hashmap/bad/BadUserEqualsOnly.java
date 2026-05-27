package com.example.hashmap.bad;

import java.util.Objects;

public class BadUserEqualsOnly {
    private final String email;

    public BadUserEqualsOnly(String email) {
        this.email = email;
    }

    @Override

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BadUserEqualsOnly that)) return false;
        return Objects.equals(email, that.email);
    }
}
