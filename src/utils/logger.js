const fs = require('fs');
const path = require('path');

class Logger {
  constructor(config = {}) {
    // Default configuration
    this.config = {
      level: config.level || 'info',
      outputDestination: config.outputDestination || 'console',
      logFilePath: config.logFilePath || path.join(process.cwd(), 'app.log'),
      format: config.format || 'default'
    };

    // Log levels in order of severity
    this.levels = ['debug', 'info', 'warn', 'error'];
  }

  // Check if the current log level should be output
  _shouldLog(level) {
    return this.levels.indexOf(level) >= this.levels.indexOf(this.config.level);
  }

  // Format log message
  _formatMessage(level, ...args) {
    const timestamp = new Date().toISOString();
    const formattedArgs = args.map(arg => {
      if (arg instanceof Error) {
        return `${arg.message}\n${arg.stack}`;
      }
      return typeof arg === 'object' ? JSON.stringify(arg) : arg;
    });

    return `[${timestamp}] [${level.toUpperCase()}] ${formattedArgs.join(' ')}`;
  }

  // Write log to destination
  _writeLog(level, ...args) {
    if (!this._shouldLog(level)) return;

    const message = this._formatMessage(level, ...args);

    if (this.config.outputDestination === 'file') {
      try {
        fs.appendFileSync(this.config.logFilePath, message + '\n');
      } catch (err) {
        console.error('Failed to write to log file:', err);
        // Fallback to console if file logging fails
        console[level](message);
      }
    } else {
      // Default to console
      console[level](message);
    }
  }

  // Log methods for different levels
  debug(...args) {
    this._writeLog('debug', ...args);
  }

  info(...args) {
    this._writeLog('info', ...args);
  }

  warn(...args) {
    this._writeLog('warn', ...args);
  }

  error(...args) {
    this._writeLog('error', ...args);
  }

  // Method to change log level dynamically
  setLevel(level) {
    if (this.levels.includes(level)) {
      this.config.level = level;
    } else {
      throw new Error(`Invalid log level. Must be one of: ${this.levels.join(', ')}`);
    }
  }

  // Method to change output destination
  setOutputDestination(destination, filePath) {
    if (destination === 'file' && filePath) {
      this.config.outputDestination = 'file';
      this.config.logFilePath = filePath;
    } else if (destination === 'console') {
      this.config.outputDestination = 'console';
    } else {
      throw new Error('Invalid output destination. Must be "console" or "file".');
    }
  }
}

// Export a function to create logger instances
module.exports = (config) => new Logger(config);
