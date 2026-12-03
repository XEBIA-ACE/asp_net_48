'use strict';

const { loadConfig } = require('./config');
const { createPool, verifyConnection } = require('./db');
const { createApp } = require('./app');

async function start(env = process.env) {
  const config = loadConfig(env);

  const pool = createPool(config.db);
  // Prevent idle-client errors from crashing the process; log without connection details.
  pool.on('error', (err) => {
    console.error(`PostgreSQL pool error: ${err.code || err.name}`);
  });

  try {
    await verifyConnection(pool);
  } catch (err) {
    await pool.end().catch(() => {});
    const reason = err.code || err.name || 'unknown error';
    throw new Error(`Failed to connect to PostgreSQL (${reason})`);
  }

  const app = createApp();
  const server = await new Promise((resolve, reject) => {
    const s = app.listen(config.port, () => resolve(s));
    s.on('error', reject);
  });

  const close = async () => {
    await new Promise((resolve) => server.close(() => resolve()));
    await pool.end();
  };

  return { server, pool, close };
}

if (require.main === module) {
  start()
    .then(({ server, close }) => {
      console.log(`Account Management Service listening on port ${server.address().port}`);
      const shutdown = (signal) => {
        console.log(`Received ${signal}, shutting down`);
        close()
          .then(() => process.exit(0))
          .catch(() => process.exit(1));
      };
      process.on('SIGINT', () => shutdown('SIGINT'));
      process.on('SIGTERM', () => shutdown('SIGTERM'));
    })
    .catch((err) => {
      console.error(`Startup failed: ${err.message}`);
      process.exit(1);
    });
}

module.exports = { start };
