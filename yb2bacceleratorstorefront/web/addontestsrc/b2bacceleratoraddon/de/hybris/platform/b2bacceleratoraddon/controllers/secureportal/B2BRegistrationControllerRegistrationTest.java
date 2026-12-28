/*
 * Copyright (c) 2026 SAP SE or an SAP affiliate company. All rights reserved.
 */
package de.hybris.platform.b2bacceleratoraddon.controllers.secureportal;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import de.hybris.bootstrap.annotations.UnitTest;

import java.nio.charset.StandardCharsets;

import org.junit.Test;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;
import org.springframework.core.io.ByteArrayResource;


@UnitTest
public class B2BRegistrationControllerRegistrationTest
{
	private static final String XML_OVERRIDE_BEAN = "registerPageController";
	private static final String COMPONENT_SCAN_BEAN = "b2BRegistrationController";

	private static final String SPRING_CONFIG = """
			<?xml version="1.0" encoding="UTF-8"?>
			<beans xmlns="http://www.springframework.org/schema/beans"
			       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
			       xmlns:context="http://www.springframework.org/schema/context"
			       xsi:schemaLocation="http://www.springframework.org/schema/beans
			           http://www.springframework.org/schema/beans/spring-beans.xsd
			           http://www.springframework.org/schema/context
			           http://www.springframework.org/schema/context/spring-context.xsd">
			    <context:component-scan base-package="de.hybris.platform.b2bacceleratoraddon" scope-resolver="de.hybris.platform.spring.IgnoreTenantScopeMetadataResolver">
			        <context:exclude-filter type="regex" expression="de\\.hybris\\.platform\\.b2bacceleratoraddon\\.controllers\\.secureportal\\.B2BRegistrationController"/>
			    </context:component-scan>
			    <bean name="registerPageController" class="de.hybris.platform.b2bacceleratoraddon.controllers.secureportal.B2BRegistrationController"/>
			</beans>
			""";

	@Test
	public void shouldRegisterB2BRegistrationControllerOnlyOnceViaXmlOverride()
	{
		final DefaultListableBeanFactory beanFactory = new DefaultListableBeanFactory();
		new XmlBeanDefinitionReader(beanFactory)
				.loadBeanDefinitions(new ByteArrayResource(SPRING_CONFIG.getBytes(StandardCharsets.UTF_8)));

		final String[] beanNames = beanFactory.getBeanNamesForType(B2BRegistrationController.class);

		assertEquals(1, beanNames.length);
		assertTrue(beanFactory.containsBeanDefinition(XML_OVERRIDE_BEAN));
		assertFalse(beanFactory.containsBeanDefinition(COMPONENT_SCAN_BEAN));
	}
}
