use world;

select Name,LifeExpectancy,Population,Region from country 
where Continent ='Europe' and Population between 10000000 and 50000000 and LifeExpectancy is not null 
order by LifeExpectancy desc,name;

select Name,Continent, Region from country
where (Continent ='Europe' or continent ='Africa')
	and name like 'A%'
order by Continent,Name;

select Name, IndepYear, GovernmentForm, Population
from country
where GovernmentForm = 'Republic'
  and IndepYear between 1950 and 1970
  and Population > 10000000
order by IndepYear, Name;

select name, continent, population, governmentform
from country
where IndepYear is null 
and population>0
order by population desc,name;

select name, continent, gnp, gnpold,LifeExpectancy
from country
where GNP<GNPOld
and LifeExpectancy<60
order by continent,name;

select Name, CountryCode, District, Population
from city
where CountryCode in ('ESP', 'FRA', 'ITA', 'DEU')
  and Population >= 500000
order by CountryCode, Population desc;

select Name, District, Population
from city
where CountryCode = 'CHN'
order by Population desc
limit 10;

select CountryCode,Language,Percentage
from countrylanguage
where Percentage='100' and IsOfficial='T'
order by CountryCode,Language;



select Name,GovernmentForm,Population
from country
where Continent = 'Europe' 
and ( GovernmentForm like '%Monarchy%' or Population>50000000)
order by Population desc,Name;



select Continent, SUM(Population) as Poblacion_total, COUNT(Name) as N_paises
from country
group by Continent
having COUNT(Name) > 20
order by N_paises desc;


SELECT Region, COUNT(Name) AS N_paises, SUM(Population) AS Poblacion_total
FROM country
GROUP BY Region
HAVING COUNT(Name) > 4 AND SUM(Population) > 100000000
ORDER BY Poblacion_total DESC;



SELECT IndepYear, COUNT(*) AS N_paises, SUM(Population) AS Poblacion_total
FROM country
where IndepYear is not null
GROUP BY IndepYear
HAVING COUNT(*) > 3
ORDER BY N_paises DESC, IndepYear;


SELECT Continent, COUNT(*) AS N_paises, AVG(LifeExpectancy) AS Media_vida
FROM country
WHERE LifeExpectancy IS NOT NULL
GROUP BY Continent
HAVING COUNT(*) > 9 AND AVG(LifeExpectancy) > 70
ORDER BY Media_vida DESC;

select Language, COUNT(*) AS N_paises
from countrylanguage
where IsOfficial = 'T'
group by Language
having COUNT(*)>5
order by N_paises desc, Language;

select Language, COUNT(*) AS N_paises,  AVG(Percentage) AS Media_porcentaje
from countrylanguage
group by Language
having COUNT(*)>2 and AVG(Percentage)>50
order by Media_porcentaje desc,Language;

select CountryCode, COUNT(*) AS N_ciudades, max(Population) as ciudad_poblada, sum(Population) as suma_poblacion
from City
group by CountryCode
having count(*)>=50
order by N_ciudades desc;

select CountryCode, District, COUNT(*) AS N_ciudades, sum(Population) as suma_poblacion
from City
group by CountryCode, District
having COUNT(*)>=4 and  sum(Population)>10000000
order by suma_poblacion desc;

select region, COUNT(*) AS N_paises, min(LifeExpectancy) as MIn_esperanza, max(LifeExpectancy) as Max_esperanza
from country
group by region
having COUNT(*)>=5 and min(LifeExpectancy)<50 and max(LifeExpectancy)>75
order by MIn_esperanza,Region;