Bajaj SQL Webhook – 22BCE1794

This project is developed as part of the Bajaj Finserv Health Coding Challenge.
It demonstrates integration of SQL database queries with a webhook API to process requests and return structured responses.

👤 Student Details

Name: Navya Sri Duddela

Registration Number: 22BCE1794

📂 Repository Structure
bajaj-sql-webhook-22bce1794/
│
├── sql/               # SQL schema & sample data
│   └── testdb.sql
│
├── src/               # Source code for webhook
│   └── app.py         # Main server code (Flask example)
│
├── README.md          # Project documentation
└── requirements.txt   # Python dependencies

⚙️ Setup Instructions
1. Clone the repository
git clone https://github.com/22BCE1794/bajaj-sql-webhook-22bce1794.git
cd bajaj-sql-webhook-22bce1794

2. Install dependencies
pip install -r requirements.txt

3. Setup Database

Ensure H2 / MySQL / SQLite is running.

Import schema & sample data from sql/testdb.sql.

# Example for SQLite
sqlite3 testdb.db < sql/testdb.sql

4. Run the Webhook Server
python src/app.py


The server will start on:

http://localhost:5000/bajaj

📡 API Endpoint
POST /bajaj
Request Body
{
  "student_id": "22BCE1794",
  "query": "SELECT * FROM books"
}

Sample Response
{
  "student_id": "22BCE1794",
  "data": [
    {
      "book_id": 1,
      "title": "Introduction to SQL",
      "author": "John Smith",
      "year": 2020
    }
  ]
}

✅ Features

Database connectivity (SQL)

Webhook API integration

JSON request & response format

Handles multiple queries dynamically
