import { format } from 'date-fns';

// Enum for log levels
export enum LogLevel {
  DEBUG = 0,
  INFO = 1,
  WARN = 2,
  ERROR = 3,
  SILENT = 4
}

// Interface for logger configuration
export interface LoggerConfig {
  level?: LogLevel;
  outputMethod?: 'console' | 'file';
  logFilePath?: string;
}

// Default configuration
const DEFAULT_CONFIG: LoggerConfig = {
  level: LogLevel.INFO,
  outputMethod: 'console'
}

class Logger {
  private config: LoggerConfig;

  constructor(config: LoggerConfig = {}) {
    this.config = { ...DEFAULT_CONFIG, ...config };
  }

  // Private method to format log message
  private formatLogMessage(
    level: string, 
    ...args: any[]
  ): string {
    const timestamp = format(new Date(), 'yyyy-MM-dd HH:mm:ss.SSS');
    const formattedArgs = args.map(arg => 
      typeof arg === 'object' ? JSON.stringify(arg) : arg
    ).join(' ');

    return `[${timestamp}] [${level.toUpperCase()}] ${formattedArgs}`;
  }

  // Private method to log messages based on level
  private log(
    level: LogLevel, 
    levelName: string, 
    ...args: any[]
  ) {
    // Only log if current level is less than or equal to configured level
    if (level >= (this.config.level ?? LogLevel.INFO)) {
      const message = this.formatLogMessage(levelName, ...args);
      
      switch(this.config.outputMethod) {
        case 'console':
          this.logToConsole(level, message, ...args);
          break;
        case 'file':
          this.logToFile(level, message);
          break;
        default:
          this.logToConsole(level, message, ...args);
      }
    }
  }

  // Log to console with different methods based on log level
  private logToConsole(level: LogLevel, message: string, ...args: any[]) {
    switch(level) {
      case LogLevel.ERROR:
        console.error(message, ...args);
        break;
      case LogLevel.WARN:
        console.warn(message, ...args);
        break;
      case LogLevel.INFO:
        console.info(message, ...args);
        break;
      case LogLevel.DEBUG:
        console.debug(message, ...args);
        break;
    }
  }

  // Log to file (placeholder - would require fs implementation)
  private logToFile(level: LogLevel, message: string) {
    // TODO: Implement file logging
    console.warn('File logging not implemented');
  }

  // Public logging methods
  debug(...args: any[]) {
    this.log(LogLevel.DEBUG, 'debug', ...args);
  }

  info(...args: any[]) {
    this.log(LogLevel.INFO, 'info', ...args);
  }

  warn(...args: any[]) {
    this.log(LogLevel.WARN, 'warn', ...args);
  }

  error(...args: any[]) {
    this.log(LogLevel.ERROR, 'error', ...args);
    
    // For error logs, also log the stack trace if an Error object is passed
    const errorObj = args.find((arg) => arg instanceof Error);
    if (errorObj) {
      console.error(errorObj.stack);
    }
  }
}

// Singleton logger instance
export const logger = new Logger();

// Function to configure logger globally
export function configureLogger(config: LoggerConfig) {
  Object.assign(logger, new Logger(config));
}

export default logger;
