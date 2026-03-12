package de.zalando.demo.playpal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import de.zalando.demo.playpal.domain.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {

	Optional<Account> findByOwnerName(String ownerName);
}
