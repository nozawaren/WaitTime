CREATE TABLE IF NOT EXISTS m_attractions(
    attraction_id INT PRIMARY KEY AUTO_INCREMENT,
    attraction_name VARCHAR(100), 
    min_age int,
    max_age int,
    min_height int,
    max_height int,
    guardian_flg boolean,
    guardian_max int 
);
CREATE TABLE IF NOT EXISTS m_wait(
	attraction_id INT,
	wait_num int,
	wait_time int,
    CONSTRAINT fk_attraction FOREIGN KEY (attraction_id) REFERENCES m_attractions(attraction_id)
);