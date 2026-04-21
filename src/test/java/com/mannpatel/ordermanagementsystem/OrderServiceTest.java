package com.mannpatel.ordermanagementsystem;

import com.mannpatel.ordermanagementsystem.model.*;
import com.mannpatel.ordermanagementsystem.repository.*;
import com.mannpatel.ordermanagementsystem.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private OrderService orderService;

    private Customer customer;
    private Product product;
    private Order order;

    @BeforeEach
    void setUp() {
        customer = new Customer();
        customer.setId(1L);
        customer.setName("Mann Patel");
        customer.setEmail("mann@example.com");
        customer.setPhone("437-679-3875");

        product = new Product();
        product.setId(1L);
        product.setName("MacBook Pro");
        product.setPrice(1999.99);
        product.setStockQuantity(10);

        order = new Order();
        order.setId(1L);
        order.setCustomer(customer);
        order.setStatus(Order.OrderStatus.PENDING);
    }

    @Test
    void testGetAllOrders() {
        when(orderRepository.findAll()).thenReturn(Arrays.asList(order));
        List<Order> orders = orderService.getAllOrders();
        assertEquals(1, orders.size());
        assertEquals(Order.OrderStatus.PENDING, orders.get(0).getStatus());
    }

    @Test
    void testGetOrderById() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        Optional<Order> found = orderService.getOrderById(1L);
        assertTrue(found.isPresent());
        assertEquals(1L, found.get().getId());
    }

    @Test
    void testGetOrdersByCustomer() {
        when(orderRepository.findByCustomerId(1L)).thenReturn(Arrays.asList(order));
        List<Order> orders = orderService.getOrdersByCustomer(1L);
        assertEquals(1, orders.size());
    }

    @Test
    void testUpdateOrderStatus() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        when(orderRepository.save(order)).thenReturn(order);
        Order updated = orderService.updateOrderStatus(1L, Order.OrderStatus.CONFIRMED);
        assertEquals(Order.OrderStatus.CONFIRMED, updated.getStatus());
        verify(orderRepository, times(1)).save(order);
    }

    @Test
    void testCreateOrder() {
        OrderItem item = new OrderItem();
        item.setProduct(product);
        item.setQuantity(2);

        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(orderRepository.save(any(Order.class))).thenReturn(order);

        Order created = orderService.createOrder(1L, Arrays.asList(item));
        assertNotNull(created);
        verify(orderRepository, times(1)).save(any(Order.class));
    }
}