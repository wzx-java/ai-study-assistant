CREATE DATABASE IF NOT EXISTS ai_study;

USE ai_study;


CREATE TABLE `sys_user` (
                            `id` bigint NOT NULL AUTO_INCREMENT,
                            `username` varchar(50) NOT NULL,
                            `password` varchar(255) NOT NULL,
                            `nickname` varchar(50) DEFAULT NULL,
                            `email` varchar(100) DEFAULT NULL,
                            `avatar` varchar(255) DEFAULT NULL,
                            `status` int NOT NULL DEFAULT '1',
                            `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
                            `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                            PRIMARY KEY (`id`),
                            UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


CREATE TABLE `study_plan` (
                              `id` bigint NOT NULL AUTO_INCREMENT,
                              `user_id` bigint NOT NULL,
                              `title` varchar(100) NOT NULL,
                              `description` text,
                              `start_date` date DEFAULT NULL,
                              `end_date` date DEFAULT NULL,
                              `status` int NOT NULL DEFAULT '1',
                              `create_time` datetime DEFAULT NULL,
                              `update_time` datetime DEFAULT NULL,
                              PRIMARY KEY (`id`),
                              KEY `idx_user_status_time` (`user_id`,`status`,`create_time`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


CREATE TABLE `study_task` (
                              `id` bigint NOT NULL AUTO_INCREMENT,
                              `plan_id` bigint NOT NULL,
                              `user_id` bigint NOT NULL,
                              `title` varchar(100) NOT NULL,
                              `description` text,
                              `status` int NOT NULL,
                              `deadline` date DEFAULT NULL,
                              `create_time` datetime DEFAULT NULL,
                              `update_time` datetime DEFAULT NULL,
                              PRIMARY KEY (`id`),
                              KEY `idx_plan_user_status_time` (`plan_id`,`user_id`,`status`,`create_time`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `study_record` (
                                `id` bigint NOT NULL AUTO_INCREMENT,
                                `user_id` bigint NOT NULL,
                                `plan_id` bigint DEFAULT NULL,
                                `task_id` bigint DEFAULT NULL,
                                `title` varchar(100) NOT NULL,
                                `content` text,
                                `duration` int NOT NULL,
                                `record_date` date NOT NULL,
                                `create_time` datetime DEFAULT NULL,
                                `update_time` datetime DEFAULT NULL,
                                PRIMARY KEY (`id`),
                                KEY `idx_record_user_id` (`user_id`),
                                KEY `idx_record_user_date` (`user_id`,`record_date`),
                                KEY `idx_record_plan_user` (`plan_id`,`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci
;