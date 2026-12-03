'use strict';

const test = require('node:test');
const assert = require('node:assert/strict');
const { loadConfig, ConfigError } = require('../src/config');

const validEnv = {
  PORT: '3000',
  PGHOST: 'db.example.internal',
  PGPORT: '5432',
  PGDATABASE: 'accounts',
  PGUSER: 'svc',
  PGPASSWORD: 'test-password',
};

test('AC-1: loads configuration from environment variables only', () => {
  const config = loadConfig(validEnv);
  assert.equal(config.port, 3000);
  assert.deepEqual(config.db, {
    host: 'db.example.internal',
    port: 5432,
    database: 'accounts',
    user: 'svc',
    password: validEnv.PGPASSWORD,
    ssl: false,
  });
});

test('AC-1: enables SSL when PGSSL=true', () => {
  const config = loadConfig({ ...validEnv, PGSSL: 'true' });
  assert.deepEqual(config.db.ssl, { rejectUnauthorized: true });
});

test('AC-1: missing variables raise ConfigError naming variables but not values', () => {
  const env = { ...validEnv };
  delete env.PGHOST;
  delete env.PORT;
  assert.throws(
    () => loadConfig(env),
    (err) => {
      assert.ok(err instanceof ConfigError);
      assert.match(err.message, /PORT/);
      assert.match(err.message, /PGHOST/);
      assert.doesNotMatch(err.message, /test-password/);
      return true;
    },
  );
});

test('AC-1: invalid port is rejected', () => {
  assert.throws(() => loadConfig({ ...validEnv, PORT: 'abc' }), ConfigError);
});
