-- Q2: Find the userId of the oldest female user whose occupation is "lawyer"
users = LOAD 'users.txt' USING PigStorage('|') AS (userId:int, age:int, gender:chararray, occupation:chararray, zipCode:chararray);
female_lawyers = FILTER users BY gender == 'F' AND occupation == 'lawyer';
sorted = ORDER female_lawyers BY age DESC;
oldest = LIMIT sorted 1;
result = FOREACH oldest GENERATE userId;
DUMP result;
