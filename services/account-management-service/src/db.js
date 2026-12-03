'use strict';

const { Pool } = require('pg');

// Decision (not constrained by spec): use a pg connection Pool, verified eagerly at
// startup with `SELECT 1`. No schema, migrations, or queries are defined for this story.

function createPool(dbConfig) {
  return new Pool({
    host: dbConfig.host,
    port: dbConfig.port,
    database: dbConfig.database,
    user: dbConfig.user,
    password: dbConfig.password,
    ssl: dbConfig.ssl,
  });
}

async function verifyConnection(pool) {
  const client = await pool.connect();
  try {
    await client.query('SELECT 1');
  } finally {
    client.release();
  }
}

module.exports = { createPool, verifyConnection };
