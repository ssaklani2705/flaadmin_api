package com.webelement.esgadminportal.common;

import java.math.BigDecimal;

public interface StateWiseAmountProjection {
	String getState();
	BigDecimal getTotalAmount();
}
