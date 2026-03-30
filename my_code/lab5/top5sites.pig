-- Top 5 Most Visited Sites by Users Aged 18-25
-- Lab 5 - Question 2

-- Load users data
users = LOAD 'users.csv' USING PigStorage(',') AS (user_id:int, name:chararray, age:int);

-- Load pages (visited sites) data
pages = LOAD 'pages.csv' USING PigStorage(',') AS (user_id:int, url:chararray);

-- Filter users aged between 18 and 25
young_users = FILTER users BY (age >= 18) AND (age <= 25);

-- Join filtered users with pages on user_id
joined = JOIN young_users BY user_id, pages BY user_id;

-- Extract the url from the joined result
visits = FOREACH joined GENERATE pages::url AS url;

-- Group by url to count visits
grouped = GROUP visits BY url;

-- Count visits per site
visit_counts = FOREACH grouped GENERATE group AS url, COUNT(visits) AS visit_count;

-- Order by visit count descending
sorted = ORDER visit_counts BY visit_count DESC;

-- Limit to top 5
top5 = LIMIT sorted 5;

-- Display results
DUMP top5;
