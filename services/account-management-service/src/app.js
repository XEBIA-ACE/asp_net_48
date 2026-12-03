'use strict';

const express = require('express');

// Decision (not constrained by spec): GET /health returns 200 {"status":"ok"} as a
// liveness indication only. It performs no dependency checks and exposes no config.
function createApp() {
  const app = express();
  app.disable('x-powered-by');

  app.get('/health', (req, res) => {
    res.status(200).json({ status: 'ok' });
  });

  app.use((req, res) => {
    res.status(404).json({ error: 'Not Found' });
  });

  // eslint-disable-next-line no-unused-vars
  app.use((err, req, res, next) => {
    console.error(`Unhandled request error: ${err && err.name ? err.name : 'Error'}`);
    res.status(500).json({ error: 'Internal Server Error' });
  });

  return app;
}

module.exports = { createApp };
