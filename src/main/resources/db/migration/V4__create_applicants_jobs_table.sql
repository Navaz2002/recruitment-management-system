CREATE TABLE applicants_jobs(

    applicant_id BIGINT NOT NULL,
    job_id BIGINT NOT NULL,
    PRIMARY KEY(applicant_id, job_id),
    CONSTRAINT fk_profiles_applicants_jobs FOREIGN KEY(applicant_id) REFERENCES profiles(id) ON DELETE CASCADE,
    CONSTRAINT fk_jobs_applicants_jobs FOREIGN KEY(job_id) REFERENCES jobs(id) ON DELETE NO ACTION,
    CONSTRAINT unq_applicant_id_job_id UNIQUE(applicant_id, job_id)

);