package com.pp.test.graphql;


import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class User {
    private final String name;
    private final String address;
    private final Double salary;
}
