-- Purpose: enforce uniqueness for favorites by (username, fruit_id)
-- Database: MySQL 8+
-- Run this script manually once in competition_db.

USE competition_db;

-- 1) Check duplicate pairs before cleanup
SELECT username, fruit_id, COUNT(*) AS dup_count
FROM favorite
GROUP BY username, fruit_id
HAVING COUNT(*) > 1;

-- 2) Cleanup duplicates safely.
-- Assumption: table favorite has an auto-increment primary key column named id.
-- If your PK name is different, adjust the SQL below before running.
DELETE f1
FROM favorite f1
JOIN favorite f2
  ON f1.username = f2.username
 AND f1.fruit_id = f2.fruit_id
 AND f1.id > f2.id;

-- 3) Add unique index to guarantee data integrity in concurrent requests
CREATE UNIQUE INDEX uk_favorite_username_fruit
ON favorite (username, fruit_id);
