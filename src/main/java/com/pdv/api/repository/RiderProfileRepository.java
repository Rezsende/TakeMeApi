package com.pdv.api.repository;

import com.pdv.api.model.RiderProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RiderProfileRepository extends JpaRepository<RiderProfile, Long> {
}
