package com.ifs.service;

import com.ifs.domain.PaymentMethod;
import com.ifs.model.PaymentOrder;
import com.ifs.payload.dto.BookingDTO;
import com.ifs.payload.dto.UserDTO;
import com.ifs.payload.response.PaymentLinkResponse;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;

public interface PaymentService {

    PaymentLinkResponse createOrder(UserDTO user,
                                    BookingDTO booking,
                                    PaymentMethod paymentMethod) throws RazorpayException, StripeException;

    PaymentOrder getPaymentOrderById(Long id) throws Exception;

    PaymentOrder getPaymentOrderByPaymentId(String paymentId);

    PaymentLink createRazorPaymentLink(UserDTO user,
                                       Long amount,
                                       Long orderId) throws RazorpayException;

    String createStripePaymentLink(UserDTO user,
                                     Long amount,
                                     Long orderId) throws StripeException;

    Boolean proceedPayment(PaymentOrder paymentOrder, String PaymentId,
                           String paymentLinkId) throws RazorpayException;




}
