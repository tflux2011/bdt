-- Q1: Find the number of male users whose occupation is "lawyer"
users = LOAD 'users.txt' USING PigStorage('|') AS (userId:int, age:int, gender:chararray, occupation:chararray, zipCode:chararray);
male_lawyers = FILTER users BY gender == 'M' AND occupation == 'lawyer';
grp = GROUP male_lawyers ALL;
cnt = FOREACH grp GENERATE COUNT(male_lawyers) AS total;
DUMP cnt;
