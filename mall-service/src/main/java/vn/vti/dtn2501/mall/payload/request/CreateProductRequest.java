package vn.vti.dtn2501.mall.payload.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateProductRequest {
    private String productName;
    private Long price;
    private Long productCategoryId;
}
