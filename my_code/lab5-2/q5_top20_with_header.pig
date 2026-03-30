-- Q5: Same as Q4 but save output with header row using CSVExcelStorage
-- Output: movieId, genres, rating, title (with header)
REGISTER /opt/pig/lib/piggybank.jar;
movies = LOAD 'movies.csv' USING org.apache.pig.piggybank.storage.CSVExcelStorage(',', 'NO_MULTILINE', 'UNIX') AS (movieId:int, title:chararray, genres:chararray);
ratings = LOAD 'rating.txt' USING PigStorage('\t') AS (userId:int, movieId:int, rating:int, timestamp:long);
adventure = FILTER movies BY genres MATCHES '.*Adventure.*';
top_ratings = FILTER ratings BY rating == 5;
joined = JOIN adventure BY movieId, top_ratings BY movieId;
projected = FOREACH joined GENERATE adventure::movieId AS movieId, adventure::genres AS genres, top_ratings::rating AS rating, adventure::title AS title;
unique = DISTINCT projected;
sorted = ORDER unique BY movieId ASC;
top20 = LIMIT sorted 20;
STORE top20 INTO 'q5_output' USING org.apache.pig.piggybank.storage.CSVExcelStorage(',', 'NO_MULTILINE', 'UNIX', 'WRITE_OUTPUT_HEADER');
