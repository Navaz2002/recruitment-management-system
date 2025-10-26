package com.navaz.rms.repositories;


import com.navaz.rms.entities.Job;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface JobRepository extends CrudRepository<Job, Long> {

    @Query("select j from Job j join fetch j.applicants where j.id = :id")
    Optional<Job> findByIdWithProfiles(@Param("id") Long jobId);

    boolean existsByTitleAndCompanyName(String title, String companyName);

}
