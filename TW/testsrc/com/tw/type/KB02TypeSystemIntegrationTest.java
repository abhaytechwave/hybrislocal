package com.tw.type;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;

import org.junit.Test;

import com.tw.model.BrandSaleBrandModel;

import de.hybris.bootstrap.annotations.IntegrationTest;
import de.hybris.platform.core.model.product.ProductModel;
import de.hybris.platform.servicelayer.ServicelayerBaseTest;
import de.hybris.platform.servicelayer.model.ModelService;

import jakarta.annotation.Resource;

@IntegrationTest
public class KB02TypeSystemIntegrationTest extends ServicelayerBaseTest
{
	@Resource
	private ModelService modelService;

	@Test
	public void shouldDefaultFeaturedFlagForNewProduct()
	{
		final ProductModel product = modelService.create(ProductModel.class);
		product.setCode("KB02-NEW-" + System.nanoTime());
		modelService.save(product);

		final ProductModel reloaded = modelService.get(product.getPk());
		assertThat(reloaded.getFeaturedFlag()).isFalse();
	}

	@Test
	public void shouldKeepLegacyNullUntilBackfill()
	{
		final ProductModel product = modelService.create(ProductModel.class);
		product.setCode("KB02-OLD-" + System.nanoTime());
		product.setFeaturedFlag(null);
		modelService.save(product);

		final ProductModel reloaded = modelService.get(product.getPk());
		assertThat(reloaded.getFeaturedFlag()).isNull();
	}

	@Test
	public void shouldReassignBrandSaleBrandAfterReload()
	{
		final BrandSaleBrandModel brandA = createBrand("KB02-A-" + System.nanoTime());
		final BrandSaleBrandModel brandB = createBrand("KB02-B-" + System.nanoTime());
		final ProductModel product = modelService.create(ProductModel.class);
		product.setCode("KB02-PRODUCT-" + System.nanoTime());
		product.setBrandSaleBrand(brandA);
		modelService.save(product);

		modelService.detach(product);
		final ProductModel reloadedProduct = modelService.get(product.getPk());
		reloadedProduct.setBrandSaleBrand(brandB);
		modelService.save(reloadedProduct);
		modelService.detach(reloadedProduct);

		final ProductModel reassigned = modelService.get(product.getPk());
		final BrandSaleBrandModel reloadedBrandA = modelService.get(brandA.getPk());
		final BrandSaleBrandModel reloadedBrandB = modelService.get(brandB.getPk());
		final Set<ProductModel> productsA = reloadedBrandA.getProducts();
		final Set<ProductModel> productsB = reloadedBrandB.getProducts();

		assertThat(reassigned.getBrandSaleBrand()).isEqualTo(reloadedBrandB);
		assertThat(productsA).doesNotContain(reassigned);
		assertThat(productsB).containsOnly(reassigned);
	}

	private BrandSaleBrandModel createBrand(final String code)
	{
		final BrandSaleBrandModel brand = modelService.create(BrandSaleBrandModel.class);
		brand.setCode(code);
		modelService.save(brand);
		return brand;
	}
}
