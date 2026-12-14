7 days 7 projects to get good at backend

1 -> URL Shortener

I have built a URL shortener. When a URL is longer than usual, it can be shortened with the help of this app.
The long URL is converted into a short link, which is the server address followed by a random code (for example, http://localhost:8080/ai/wfb554).

I tested it with Postman. It has one POST method and one GET method, and they work as below.

POST: When the user sends a link, it first checks whether the link is valid by checking that it starts with https://.
If it does, the link is stored in the longurl variable and a code is generated for it. The code is 6 characters long: the first 3 are random letters and the last 3 are random digits. The code and its link are then saved together in the table.

GET: When the user requests a code, the query in the repository finds the link for that code, and the user is redirected to the original link.

I have added error codes for the different errors (400 for an invalid link, 404 for an unknown code).

Database: urlshortner, and the table inside it is shortentable.

Production ideas: Base62 codes from the ID (no collisions), an index on short_code, a Redis cache, and click analytics.
