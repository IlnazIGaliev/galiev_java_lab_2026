package ru.galiev.repository;

import ru.galiev.entities.*;
import java.util.*;
public interface StudentRepository {
    Optional<Student> findByEmail(String email);
}
