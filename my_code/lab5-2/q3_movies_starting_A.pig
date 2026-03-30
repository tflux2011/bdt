-- Q3: Find the number of movies for each genre that start with letter "A" or "a"
REGISTER /opt/pig/lib/piggybank.jar;
movies = LOAD 'movies.csv' USING org.apache.pig.piggybank.storage.CSVExcelStorage(',', 'NO_MULTILINE', 'UNIX') AS (movieId:int, title:chararray, genres:chararray);
a_movies = FILTER movies BY (title MATCHES 'A.*' OR title MATCHES 'a.*');
genre_flat = FOREACH a_movies GENERATE FLATTEN(TOKENIZE(genres, '|')) AS genre;
grp = GROUP genre_flat BY genre;
genre_count = FOREACH grp GENERATE group AS genre, COUNT(genre_flat) AS cnt;
sorted = ORDER genre_count BY genre ASC;
DUMP sorted;
