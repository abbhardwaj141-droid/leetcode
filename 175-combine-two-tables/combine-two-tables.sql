# Write your MySQL query statement below
Select p.FirstName,p.LastName,a.city,a.state
from Person p
LEFT JOIN Address a
on p.PersonId=a.PersonId;