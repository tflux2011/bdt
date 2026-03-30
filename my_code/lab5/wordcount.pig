-- Word Count using Apache Pig
-- Lab 5 - Question 1

-- Load the input file, each line as a single field
lines = LOAD 'InputForWC.txt' AS (line:chararray);

-- Tokenize each line into words (splits on whitespace including tabs)
words = FOREACH lines GENERATE FLATTEN(TOKENIZE(line)) AS word;

-- Group by each word
grouped = GROUP words BY word;

-- Count occurrences of each word
wordcount = FOREACH grouped GENERATE group AS word, COUNT(words) AS count;

-- Order by word alphabetically
sorted = ORDER wordcount BY word;

-- Display the results
DUMP sorted;
