/*
 * Copyright (c) 2021 SAP SE or an SAP affiliate company. All rights reserved.
 */
package com.tw.controller;

import static com.tw.constants.TWConstants.PLATFORM_LOGO_CODE;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import com.tw.service.TWService;


@Controller
public class TWHelloController
{
	@Autowired
	private TWService TWService;

	@GetMapping("/")
	public String printWelcome(final ModelMap model)
	{
		model.addAttribute("logoUrl", TWService.getHybrisLogoUrl(PLATFORM_LOGO_CODE));
		return "welcome";
	}
}
