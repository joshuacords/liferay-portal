/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.liferay.portal.search.web.internal.util;

import com.liferay.portal.kernel.search.SearchContext;
import com.liferay.portal.search.internal.searcher.SearchResponseImpl;
import com.liferay.portal.search.searcher.SearchResponse;
import com.liferay.portal.search.web.internal.search.results.portlet.shared.search.SearchResultsPortletSharedSearchContributor;
import com.liferay.portal.test.rule.LiferayUnitTestRule;

import org.junit.Assert;
import org.junit.ClassRule;
import org.junit.Rule;
import org.junit.Test;

/**
 * @author Rodrigo Guedes de Souza
 */
public class LimitResultCountAccuracyUtilTest {

	@ClassRule
	@Rule
	public static final LiferayUnitTestRule liferayUnitTestRule =
		LiferayUnitTestRule.INSTANCE;

	@Test
	public void testIsLimitResultCountAccuracy() {
		SearchContext searchContext = new SearchContext();

		SearchResponse searchResponse = new SearchResponseImpl(searchContext);

		Assert.assertFalse(
			LimitResultCountAccuracyUtil.isLimitResultCountAccuracy(
				searchResponse));

		searchContext.setAttribute(
			SearchResultsPortletSharedSearchContributor.
				ATTRIBUTE_KEY_LIMIT_RESULT_COUNT_ACCURACY,
			Boolean.TRUE);

		Assert.assertTrue(
			LimitResultCountAccuracyUtil.isLimitResultCountAccuracy(
				searchResponse));
	}

}