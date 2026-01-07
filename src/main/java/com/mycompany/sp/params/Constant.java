package com.mycompany.sp.params;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Centralized constants for the application.
 * Follows the custom rule of using UPPER_SNAKE_CASE for constants.
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class Constant {
    // Common separators
    public static final String DOT_SEPARATOR = ".";
    public static final String COMMA_SEPARATOR = ",";
    public static final String HYPHEN_SEPARATOR = "-";

    // Default values
    public static final Integer INTEGER_ZERO = 0;
    public static final Integer DEFAULT_PAGE_SIZE = 20;
    public static final String DEFAULT_SORT_DIRECTION = "ASC";

    // System-wide configuration
    public static final String DEFAULT_CHARSET = "UTF-8";
    public static final String DEFAULT_DATE_FORMAT = "yyyy-MM-dd";
    public static final String DEFAULT_DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

    // Validation constants
    public static final int MAX_STRING_LENGTH = 255;
    public static final int MAX_DESCRIPTION_LENGTH = 1000;

    // Facility and system identifiers
    public static final String FACILITY_ID_DEFAULT = "MAIN";
    public static final String SYSTEM_IDENTIFIER_PREFIX = "wms";
}
