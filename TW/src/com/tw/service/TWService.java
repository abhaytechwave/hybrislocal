/*
 * Copyright (c) 2021 SAP SE or an SAP affiliate company. All rights reserved.
 */
package com.tw.service;

public interface TWService
{
	String getHybrisLogoUrl(String logoCode);

	void createLogo(String logoCode);
}
