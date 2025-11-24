package org.ilya.universalpasswordmanager.repository;

import org.ilya.universalpasswordmanager.entity.Password;
import org.ilya.universalpasswordmanager.entity.Site;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PasswordRepository extends JpaRepository<Password, Long> {
    List<Password> findBySite(Site site);
    int countBySiteId(Long siteId);
}
