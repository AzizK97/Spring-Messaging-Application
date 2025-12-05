package tn.rnu.eniso.messagingapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.rnu.eniso.messagingapp.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
