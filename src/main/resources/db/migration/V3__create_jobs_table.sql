
 CREATE TABLE jobs(

    id BIGINT AUTO_INCREMENT NOT NULL,
    title VARCHAR(255) NOT NULL,
    DESCRIPTION TEXT NOT NULL,
    posted_on TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    total_applications INT NOT NULL,
    company_name VARCHAR(255) NOT NULL,
    posted_by BIGINT,
    PRIMARY KEY(id),
    CONSTRAINT fk_users_jobs FOREIGN KEY(posted_by) REFERENCES users(id) ON DELETE NO ACTION,
    CONSTRAINT unq_title_company_name UNIQUE(title, company_name)


 );