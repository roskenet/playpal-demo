package de.zalando.demo.playpal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import de.zalando.demo.playpal.domain.Transfer;

public interface TransferRepository extends JpaRepository<Transfer, Long> {
}
