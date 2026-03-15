INSERT INTO m_attractions
(attraction_name,min_age,max_age,min_height,max_height,guardian_flg,guardian_max)
VALUES
('RollerCoaster',0,0,120,200,false,0),
('HauntedHouse',7,0,0,0,true,12),
('KidsCar',5,0,0,0,true,12),
('FreeFall',12,0,140,0,false,0),
('MerryGoRound',3,8,0,0,false,0);

INSERT INTO m_wait
(attraction_id,wait_num,wait_time)
VALUES
(1,1,5),
(2,2,10),
(3,3,15),
(4,4,20),
(5,5,25);