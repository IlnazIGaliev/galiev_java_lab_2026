package ru.galiev.domain.repository;

import ru.galiev.domain.model.*;
import java.util.*;
public interface StudentRepository {
    Optional<Student> findByEmail(String email);
}
