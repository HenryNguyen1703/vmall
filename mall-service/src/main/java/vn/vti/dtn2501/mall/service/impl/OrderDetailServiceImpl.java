package vn.vti.dtn2501.mall.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import vn.vti.dtn2501.common.api.exeption.VMallException;
import vn.vti.dtn2501.mall.entity.Order;
import vn.vti.dtn2501.mall.entity.OrderDetail;
import vn.vti.dtn2501.mall.entity.Product;
import vn.vti.dtn2501.mall.exception.ExceptionEnum;
import vn.vti.dtn2501.mall.payload.request.CreateOrderDetailRequest;
import vn.vti.dtn2501.mall.payload.response.CreateOrderDetailResponse;
import vn.vti.dtn2501.mall.repository.OrderDetailRepository;
import vn.vti.dtn2501.mall.repository.OrderRepository;
import vn.vti.dtn2501.mall.repository.ProductRepository;
import vn.vti.dtn2501.mall.service.IOrderDetailService;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderDetailServiceImpl implements IOrderDetailService {

    private final OrderDetailRepository orderDetailRepository;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Override
    public CreateOrderDetailResponse createOrderDetail(CreateOrderDetailRequest request) {
        if (request.getProductId() == null || request.getProductId() <= 0 ||
        request.getOrderId() == null || request.getOrderId() <= 0 ||
        request.getQuantity() <= 0) {
            throw new VMallException(ExceptionEnum.NOT_NULL_OR_LESS_THAN_OR_EQUAL_TO_ZERO);
        }
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new VMallException(ExceptionEnum.NOT_FOUND_PRODUCT_ID));
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new VMallException(ExceptionEnum.NOT_FOUND_ORDER_ID));
        log.info("Add {} {} to orderId {}]",
                request.getQuantity(),
                product.getProductName(),
                order.getId()
        );
        OrderDetail orderDetail = new OrderDetail();
        orderDetail.setProduct(product);
        orderDetail.setOrder(order);
        orderDetail.setQuantity(request.getQuantity());

        //Calculate subtotal
        Long subtotal = request.getQuantity() * product.getPrice();
        orderDetail.setSubtotal(subtotal);

        OrderDetail save = orderDetailRepository.save(orderDetail);
        CreateOrderDetailResponse createOrderDetailResponse = new CreateOrderDetailResponse();
        createOrderDetailResponse.setOrderId(save.getOrder().getId());
        createOrderDetailResponse.setProductName(product.getProductName());
        createOrderDetailResponse.setQuantity(request.getQuantity());
        createOrderDetailResponse.setSubtotal(subtotal);
        log.info("Save {} to order id {} successfully",
                product.getProductName(),
                request.getOrderId());
        return createOrderDetailResponse;
    }
}
