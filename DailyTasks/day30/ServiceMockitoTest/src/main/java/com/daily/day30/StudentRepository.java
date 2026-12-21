package com.daily.day30;

import java.util.Optional;

public interface StudentRepository {
    Optional<Student> findById(long id);
}