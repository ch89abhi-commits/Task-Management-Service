
CREATE TABLE IF NOT EXISTS task_data(
    id BIGINT NOT NULL ,
    task_description MEDIUMTEXT ,
    task_approach MEDIUMTEXT,
    task_handling MEDIUMTEXT,
    PRIMARY KEY(id)
);


CREATE TABLE IF NOT EXISTS users(
    id BIGINT NOT NULL,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(200) NOT NULL,
    PRIMARY KEY (id)
);

 
/* 
CREATE TABLE IF NOT EXISTS  projects(
    id BIGINT  NOT NULL ,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    project_title VARCHAR(150) NOT NULL ,
    project_description TEXT NOT NULL ,
    project_status VARCHAR(70) NOT NULL ,
    project_priority VARCHAR(70) NOT NULL ,
    project_data BIGINT NOT NULL ,
    deleted_at DATETIME ,

    PRIMARY KEY (id),
    CONSTRAINT fk_project_data FOREIGN KEY (project_data) REFERENCES task_data(id) 
); */
 
 CREATE TABLE IF NOT EXISTS tasks(
    id BIGINT  NOT NULL ,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    task_title VARCHAR(255) NOT NULL,
    task_status VARCHAR(255) NOT NULL,
    task_description TEXT NOT NULL,
    task_deadline DATETIME NOT NULL,
    task_priority VARCHAR(70) NOT NULL ,
    parent_task_id BIGINT ,
    task_info_id BIGINT NOT NULL,
    deleted_at DATETIME ,
    
    PRIMARY KEY (id),
    CONSTRAINT fk_task_information_id FOREIGN KEY (task_info_id) REFERENCES task_data(id),
    CONSTRAINT fk_parent_task_id FOREIGN KEY (parent_task_id) REFERENCES tasks(id)
    

 );

 
CREATE TABLE IF NOT EXISTS task_comments(
    id BIGINT  NOT NULL ,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    task_message MEDIUMTEXT NOT NULL,
    task_id BIGINT  NOT NULL,
    deleted_at DATETIME ,
   
    PRIMARY KEY(id),
    CONSTRAINT fk_task_comment_id FOREIGN KEY (task_id) REFERENCES tasks(id) 

);



CREATE TABLE IF NOT EXISTS task_authority(
    id BIGINT NOT NULL,
    task_id BIGINT NOT NULL,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    user_id BIGINT NOT NULL,
    user_role VARCHAR(255) NOT NULL,
    deleted_at DATETIME,
    PRIMARY KEY(id),
    CONSTRAINT fk_task_id FOREIGN KEY(task_id) REFERENCES tasks(id)

);


CREATE TABLE IF NOT EXISTS task_mapped_authority(
    task_id BIGINT NOT  NULL,
    authority_id BIGINT NOT NULL,
    PRIMARY KEY (task_id,authority_id),

    CONSTRAINT fk_mapped_task_id FOREIGN KEY (task_id) REFERENCES tasks(id) on delete CASCADE,
    CONSTRAINT fk_mapped_authority_id FOREIGN KEY (authority_id) REFERENCES task_authority(id) on delete CASCADE
);




 



 