 CREATE TABLE profiles(

     id BIGINT NOT NULL,
	 name VARCHAR(255) NOT NULL,
     email VARCHAR(255) NOT NULL,
     phone VARCHAR(12),
     education TEXT,
     skills TEXT,
     resume_file_address VARCHAR(255),
     experience TEXT,
     PRIMARY KEY(id),
     CONSTRAINT fk_users_profiles FOREIGN KEY(id) REFERENCES USERS(id) ON DELETE CASCADE

 );