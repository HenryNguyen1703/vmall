package vn.vti.dtn2501.mall.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import vn.vti.dtn2501.common.api.exeption.VMallException;
import vn.vti.dtn2501.mall.entity.Product;
import vn.vti.dtn2501.mall.entity.ProductCategory;
import vn.vti.dtn2501.mall.exception.ExceptionEnum;
import vn.vti.dtn2501.mall.payload.request.CreateProductRequest;
import vn.vti.dtn2501.mall.payload.response.CreateProductResponse;
import vn.vti.dtn2501.mall.payload.response.PaymentResponse;
import vn.vti.dtn2501.mall.repository.ProductCategoryRepository;
import vn.vti.dtn2501.mall.repository.ProductRepository;
import vn.vti.dtn2501.mall.service.IProductService;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements IProductService {

    private final ProductRepository productRepository;

    private final ProductCategoryRepository productCategoryRepository;

    @Override
    public CreateProductResponse create(CreateProductRequest request) {
        if(request == null || request.getProductName().isEmpty()
                || request.getProductCategoryId() == null
                || request.getPrice() == null || request.getPrice() < 0) {
            throw new VMallException(ExceptionEnum.PRODUCT_ERROR);
        }

        ProductCategory productCategory = productCategoryRepository.findById(request.getProductCategoryId())
                .orElseThrow(() -> new VMallException(ExceptionEnum.NOT_FOUND_CATEGORY_ID));
        log.info("Create product: [{}, {}]"
                , request.getProductName()
                , request.getPrice());
        Product newProduct = new Product();
        newProduct.setProductName(request.getProductName());
        newProduct.setPrice(request.getPrice());
        newProduct.setProductCategory(productCategory);
        Product saveProduct = productRepository.save(newProduct);
        return new CreateProductResponse(saveProduct.getProductName(), saveProduct.getPrice(), saveProduct.getProductCategory().getId());
    }
}
