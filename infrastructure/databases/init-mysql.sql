-- RevHub Microservices Database Initialization Script

-- Create databases for each service
CREATE DATABASE IF NOT EXISTS revhub_users;
CREATE DATABASE IF NOT EXISTS revhub_posts;
CREATE DATABASE IF NOT EXISTS revhub_social;
CREATE DATABASE IF NOT EXISTS revhub_files;
CREATE DATABASE IF NOT EXISTS revhub_saga;

-- Create service-specific users
CREATE USER IF NOT EXISTS 'user_service'@'%' IDENTIFIED BY 'user_pass';
CREATE USER IF NOT EXISTS 'post_service'@'%' IDENTIFIED BY 'post_pass';
CREATE USER IF NOT EXISTS 'social_service'@'%' IDENTIFIED BY 'social_pass';
CREATE USER IF NOT EXISTS 'saga_service'@'%' IDENTIFIED BY 'saga_pass';

-- Grant permissions to service users
GRANT ALL PRIVILEGES ON revhub_users.* TO 'user_service'@'%';
GRANT ALL PRIVILEGES ON revhub_posts.* TO 'post_service'@'%';
GRANT ALL PRIVILEGES ON revhub_social.* TO 'social_service'@'%';
GRANT ALL PRIVILEGES ON revhub_saga.* TO 'saga_service'@'%';

-- Grant root access to all databases for development
GRANT ALL PRIVILEGES ON revhub_users.* TO 'root'@'%';
GRANT ALL PRIVILEGES ON revhub_posts.* TO 'root'@'%';
GRANT ALL PRIVILEGES ON revhub_social.* TO 'root'@'%';
GRANT ALL PRIVILEGES ON revhub_saga.* TO 'root'@'%';

-- Flush privileges to apply changes
FLUSH PRIVILEGES;

-- Display created databases
SHOW DATABASES;