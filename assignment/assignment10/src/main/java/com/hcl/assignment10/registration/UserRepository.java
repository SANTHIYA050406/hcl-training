package com.hcl.assignment10.registration;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Repository: hides the details of how users are stored.
public class UserRepository {
    private final List<String> users = new ArrayList<>();
    public void save(String name, String email) { users.add(name + " <" + email + ">"); }
    public List<String> findAll() { return Collections.unmodifiableList(users); }
}