'use strict';

// Configuration is read exclusively from environment variables (SCAFFOLD-SVC-001, AC-1).
// No secrets, hostnames, or endpoints are hardcoded here.

const REQUIRED_VARS = ['PORT', 'PGHOST', 'PGPORT', 'PGDATABASE', 'PGUSER', 'PGPASSWORD'];

class ConfigError extends Error {
  constructor(message) {
    super(message);
    this.name = 'ConfigError';
  }
}

function parsePort(name, value) {
  const port = Number(value);
  if (!Number.isInteger(port) || port < 0 || port > 65535) {
    throw new ConfigError(`Environment variable ${name} must be a valid TCP port`);
  }
  return port;
}

function parseBoolean(name, value) {
  if (value === undefined || value === '') return false;
  const normalized = String(value).toLowerCase();
  if (['true', '1', 'yes'].includes(normalized)) return true;
  if (['false', '0', 'no'].includes(normalized)) return false;
  throw new ConfigError(`Environment variable ${name} must be a boolean (true/false)`);
}

function loadConfig(env = process.env) {
  const missing = REQUIRED_VARS.filter((name) => env[name] === undefined || env[name] === '');
  if (missing.length > 0) {
    // Only variable names are reported, never values.
    throw new ConfigError(`Missing required environment variables: ${missing.join(', ')}`);
  }

  const ssl = parseBoolean('PGSSL', env.PGSSL);
  // PGSSL_REJECT_UNAUTHORIZED defaults to true when SSL is enabled.
  const rejectUnauthorized =
    env.PGSSL_REJECT_UNAUTHORIZED === undefined || env.PGSSL_REJECT_UNAUTHORIZED === ''
      ? true
      : parseBoolean('PGSSL_REJECT_UNAUTHORIZED', env.PGSSL_REJECT_UNAUTHORIZED);

  return Object.freeze({
    port: parsePort('PORT', env.PORT),
    db: Object.freeze({
      host: env.PGHOST,
      port: parsePort('PGPORT', env.PGPORT),
      database: env.PGDATABASE,
      user: env.PGUSER,
      password: env.PGPASSWORD,
      ssl: ssl ? { rejectUnauthorized } : false,
    }),
  });
}

module.exports = { loadConfig, ConfigError, REQUIRED_VARS };
