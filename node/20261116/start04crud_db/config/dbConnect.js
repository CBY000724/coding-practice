const fs = require("node:fs");
const path = require("node:path");
const Database = require("better-sqlite3");

const dataDirectory = path.join(__dirname, "data");
fs.mkdirSync(dataDirectory, { recursive: true });

const database = new Database(path.join(dataDirectory, "contacts.sqlite"));
database.pragma("foreign_keys = ON");
database.exec(`
  CREATE TABLE IF NOT EXISTS contacts (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    email TEXT,
    phone TEXT NOT NULL,
    office TEXT,
    createdAt TEXT NOT NULL DEFAULT (datetime('now')),
    updatedAt TEXT NOT NULL DEFAULT (datetime('now'))
  );
`);

const contactCount = database.prepare("SELECT COUNT(*) AS count FROM contacts").get().count;
if (contactCount === 0) {
  const insertContact = database.prepare(
    "INSERT INTO contacts (name, email, phone, office) VALUES (?, ?, ?, ?)"
  );
  const seedContacts = database.transaction(() => {
    insertContact.run("홍길동", "hong@example.com", "010-0000-0001", "서울");
    insertContact.run("김민수", "kim@example.com", "010-0000-0002", "부산");
    insertContact.run("이서연", "lee@example.com", "010-0000-0003", "대전");
  });
  seedContacts();
}

module.exports = () => database;
