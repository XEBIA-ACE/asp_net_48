'use strict';

const test = require('node:test');
const assert = require('node:assert/strict');
const { start } = require('../src/server');

test('AC-1: startup fails fast when required environment variables are missing', async () => {
  await assert.rejects(() => start({}), /Missing required environment variables/);
});

test('AC-1: startup fails without leaking credentials when PostgreSQL is unreachable', async () => {
  const env = {
    PORT: '0',
    PGHOST: '127.0.0.1',
    PGPORT: '1',
    PGDATABASE: 'accounts',
    PGUSER: 'svc',
    PGPASSWORD: 'test-password',
  };
  await assert.rejects(
    () => start(env),
    (err) => {
      assert.match(err.message, /Failed to connect to PostgreSQL/);
      assert.doesNotMatch(err.message, /test-password/);
      return true;
    },
  );
});

// Full end-to-end check against a real database; runs only when PG* env vars are provided.
const hasDb = ['PGHOST', 'PGPORT', 'PGDATABASE', 'PGUSER', 'PGPASSWORD'].every(
  (name) => process.env[name],
);

test('AC-1: service starts with env config and /health responds', { skip: !hasDb }, async () => {
  const { server, close } = await start({ ...process.env, PORT: '0' });
  try {
    const res = await fetch(`http://127.0.0.1:${server.address().port}/health`);
    assert.equal(res.status, 200);
    assert.deepEqual(await res.json(), { status: 'ok' });
  } finally {
    await close();
  }
});
