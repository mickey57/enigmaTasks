Task 2
Project uses Mapstruct, before run use mvn compile

Examples of Postman request:

POST localhost:8080/api/tasks/add
{
    "title": "Zjesc ryz",
    "description": "Wziac widelec i zjesc z talerza",
    "status": "IN_PROGRESS",
    "endDate": "2025-09-12"
}

POST localhost:8080/api/tasks/add
{
    "title": "Zjesc zupe",
    "description": "Wziac lyzke i zjesc z talerza",
    "status": "IN_PROGRESS",
    "endDate": "2025-09-12"
}

=====================================================================

POST localhost:8080/api/users/add
{
    "name": "Jan",
    "lastName": "Kowalski",
    "email": "Jan@Kowalski.pl"
}

POST localhost:8080/api/users/add
{
    "name": "Piotr",
    "lastName": "Nowak",
    "email": "Piotr@Nowak.pl"
}

POST localhost:8080/api/users/add
{
    "name": "Jan",
    "lastName": "Niezbedny",
    "email": "Jan@Niezbedny.pl"
}

======================================================================
PATCH localhost:8080/api/tasks/1/assign/1

PATCH localhost:8080/api/tasks/1/assign/2

======================================================================

POST localhost:8080/api/users/search
{
    "dataOption":"all",
    "searchCriteriaList":[
        {
            "filterKey":"email",
            "operation":"bw",
            "value": "Ja"
        }
    ],
    "sortKey": "name",
    "sortDirection": "dsc",
    "page": 0,
    "size": 10
}

=======================================================================

POST localhost:8080/api/tasks/search
{
    "dataOption":"all",
    "searchCriteriaList":[
        {
            "filterKey":"description",
            "operation":"cn",
            "value": "tal"
        }
    ],
    "sortKey": "title",
    "sortDirection": "asc",
    "page": 0,
    "size": 10
}

=======================================================================

PATCH localhost:8080/api/tasks/1/status?status=DONE

=======================================================================

PUT localhost:8080/api/tasks/1
{
    "title": "Wypic mleko",
    "description": "Wziac slomke i wypic z kubka",
    "status": "IN_PROGRESS",
    "endDate": "2025-10-12"
}


=======================================================================

DELETE localhost:8080/api/users/1

DELETE localhost:8080/api/tasks/1

