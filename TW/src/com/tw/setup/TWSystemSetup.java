/*
 * Copyright (c) 2021 SAP SE or an SAP affiliate company. All rights reserved.
 */
package com.tw.setup;

import static com.tw.constants.TWConstants.PLATFORM_LOGO_CODE;

import de.hybris.platform.core.initialization.SystemSetup;

import java.io.InputStream;

import com.tw.constants.TWConstants;
import com.tw.service.TWService;


@SystemSetup(extension = TWConstants.EXTENSIONNAME)
public class TWSystemSetup
{
	private final TWService TWService;

	public TWSystemSetup(final TWService TWService)
	{
		this.TWService = TWService;
	}

	@SystemSetup(process = SystemSetup.Process.ALL, type = SystemSetup.Type.ESSENTIAL)
	public void createEssentialData()
	{
		TWService.createLogo(PLATFORM_LOGO_CODE);
	}

	private InputStream getImageStream()
	{
		return TWSystemSetup.class.getResourceAsStream("/TW/sap-hybris-platform.png");
	}
}
