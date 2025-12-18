package com.surekha.portfolio.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.surekha.portfolio.entity.ContactMessage;
public interface ContactMessageRepository extends JpaRepository<ContactMessage, Long> {
}