package org.ilya.universalpasswordmanager.repository;

import org.ilya.universalpasswordmanager.entity.Site;
import org.ilya.universalpasswordmanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SiteRepository extends JpaRepository<Site, Long> {
    List<Site> findByUser(User user);
    Optional<Site> findByUrlAndUserId(String url, Long userId);
}