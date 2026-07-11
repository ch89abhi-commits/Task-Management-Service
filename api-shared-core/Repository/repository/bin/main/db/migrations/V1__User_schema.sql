CREATE TABLE IF NOT EXISTS users(
    id BIGINT NOT NULL,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(200) NOT NULL,
    PRIMARY KEY (id)
);

 

CREATE TABLE IF NOT EXISTS  projects(
    id BIGINT  NOT NULL ,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    project_title TEXT NOT NULL ,
    project_description TEXT NOT NULL ,
    project_status VARCHAR(255) NOT NULL ,
    project_priority VARCHAR(255) NOT NULL ,
    project_data BIGINT NOT NULL ,
    deleted_at DATETIME ,
    deleted TINYINT(1) NOT NULL,

    PRIMARY KEY (id),
    CONSTRAINT fk_project_data FOREIGN KEY (project_data) REFERENCES Task_data(id) 



);
 

 CREATE TABLE IF NOT EXISTS tasks(
    id BIGINT  NOT NULL ,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    project_id BIGINT NOT NULL,
    task_status VARCHAR(255) NOT NULL,
    task_description TEXT NOT NULL,
    task_deadline DATETIME NOT NULL,
    task_information BIGINT NOT NULL,
    deleted_at DATETIME ,
    deleted TINYINT(1) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_task_information FOREIGN KEY (task_information) REFERENCES task_data(id),
    CONSTRAINT fk_project_id FOREIGN KEY (project_id) REFERENCES projects(id)
 );


 



 



 