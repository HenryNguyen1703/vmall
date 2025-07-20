package vn.vti.dtn2501.mall.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import vn.vti.dtn2501.common.api.exeption.VMallException;
import vn.vti.dtn2501.mall.client.AccountClient;
import vn.vti.dtn2501.mall.client.NotificationClient;
import vn.vti.dtn2501.mall.entity.Order;
import vn.vti.dtn2501.mall.entity.OrderDetail;
import vn.vti.dtn2501.mall.exception.ExceptionEnum;
import vn.vti.dtn2501.mall.payload.request.PaymentRequest;
import vn.vti.dtn2501.mall.payload.request.SendNotificationRequest;
import vn.vti.dtn2501.mall.payload.response.AccountInformationResponse;
import vn.vti.dtn2501.mall.payload.response.PaymentResponse;
import vn.vti.dtn2501.mall.repository.OrderDetailRepository;
import vn.vti.dtn2501.mall.repository.OrderRepository;
import vn.vti.dtn2501.mall.service.IOrderService;
import org.springframework.beans.factory.annotation.Value;
import vn.vti.dtn2501.queue.common.Producer;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements IOrderService {

    private final OrderRepository orderRepository;
    private final AccountClient accountClient;
    private final OrderDetailRepository orderDetailRepository;

    private final NotificationClient notificationClient;

    private final Producer<SendNotificationRequest> producer;


    @Value("${sale.percent}")
    private int salePercent;

    @Override
    public void createOrder() {
        Jwt jwt = (Jwt) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String username = jwt.getSubject();
        AccountInformationResponse accountInformationResponse = accountClient.getAccountInformation(username);

        Order order = new Order();
        order.setUserName(accountInformationResponse.getUserName());
        order.setEmail(accountInformationResponse.getEmail());
        order.setPhone(accountInformationResponse.getPhone());
        Order save = orderRepository.save(order);
        log.info("Order created: {}", save);
    }

    @Override
    public PaymentResponse payment(PaymentRequest request) {
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new VMallException(ExceptionEnum.NOT_FOUND_ORDER_ID));

        //Check order is completed
        if(order.getStatus() == Order.Status.COMPLETED){
            log.error("Order {} already completed", request.getOrderId());
            throw new VMallException(ExceptionEnum.ORDER_IS_COMPLETED);
        }

        //Check userName and order.getUserName
        Jwt jwt = (Jwt) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String username = jwt.getSubject();
        if(!username.equals(order.getUserName())){
            log.error("Order {} is not owner of user {}", request.getOrderId(), username);
            throw new VMallException(ExceptionEnum.IS_CORRECT_USER_OF_ORDER);
        }

        //Check order has any products
        Optional<List<OrderDetail>> list = orderDetailRepository.findAllByOrderId(request.getOrderId());
        if (list.isEmpty()) {
            log.error("Order {} does not have any products", request.getOrderId());
            throw new VMallException(ExceptionEnum.LIST_ORDER_IS_EMPTY);
        }

        //Calculate total
        List<OrderDetail> orderDetails = list.get();
        log.info("Calculate for orderId {}", request.getOrderId());
        Long total = 0L;
        for (OrderDetail orderDetail : orderDetails) {
            total += orderDetail.getSubtotal();
        }

        total = (total*(100-salePercent))/100;

        //Save order
        order.setTotal(total);
        order.setStatus(Order.Status.COMPLETED);
        Order save = orderRepository.save(order);
        log.info("Order id {} payment successful", request.getOrderId());
        PaymentResponse paymentResponse = new PaymentResponse();
        paymentResponse.setUserName(save.getUserName());
        paymentResponse.setEmail(save.getEmail());
        paymentResponse.setPhone(save.getPhone());
        paymentResponse.setTotal(total);
        log.info("Payment successful: {}", paymentResponse);

        //SendNotification
        SendNotificationRequest sendNotificationRequest = new SendNotificationRequest();
        sendNotificationRequest.setTo(order.getEmail());
        sendNotificationRequest.setContent("Payment successful for username " + order.getUserName());
//        notificationClient.sendNotification(sendNotificationRequest);
        producer.fire(sendNotificationRequest);
        log.info("Payment successful for username {}", order.getUserName());

        return paymentResponse;
    }
}
