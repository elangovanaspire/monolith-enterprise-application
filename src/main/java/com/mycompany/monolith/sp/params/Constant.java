package com.mycompany.monolith.sp.params;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class Constant {
    public static final String DOT_SEPARATOR = ".";
    public static final Integer INTEGER_ZERO = 0;
    public static final String DEFAULT_FACILITY_ID = "DEFAULT_FACILITY";
    public static final int MAX_PAGE_SIZE = 5000;
}
