package com.prakash.Ecommerce_Multivendor.serviceImpl;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.prakash.Ecommerce_Multivendor.domain.OrderStatus;
import com.prakash.Ecommerce_Multivendor.domain.PaymentStatus;
import com.prakash.Ecommerce_Multivendor.entity.Address;
import com.prakash.Ecommerce_Multivendor.entity.Cart;
import com.prakash.Ecommerce_Multivendor.entity.CartItem;
import com.prakash.Ecommerce_Multivendor.entity.Order;
import com.prakash.Ecommerce_Multivendor.entity.OrderItem;
import com.prakash.Ecommerce_Multivendor.entity.User;
import com.prakash.Ecommerce_Multivendor.repository.AddressRepository;
import com.prakash.Ecommerce_Multivendor.repository.OrderItemRepository;
import com.prakash.Ecommerce_Multivendor.repository.OrderRepository;
import com.prakash.Ecommerce_Multivendor.service.OrderService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
	
	private final OrderRepository orderRepository;
	private final AddressRepository addressRepository;
	private final OrderItemRepository orderItemRepository;
	
	@Override
	public Set<Order> createOrder(User user, Address shippingAddress, Cart cart) throws Exception {
		
		if(!user.getAddresses().contains(shippingAddress)) {
			user.getAddresses().add(shippingAddress);
		}
		
		Address address = addressRepository.save(shippingAddress);
		
		Map<Long, List<CartItem>> itemsBySeller = cart.getCartItems().stream()
				.collect(Collectors.groupingBy(item->item.getProduct().getSeller().getId()));
		
		Set<Order> orders = new HashSet<>();
		
		for(Map.Entry<Long, List<CartItem>> entry : itemsBySeller.entrySet()) {
			
			Long sellerId = entry.getKey();
			
			List<CartItem> items = entry.getValue();
			
			int totalOrderPrice = items.stream().mapToInt(CartItem::getSellingPrice).sum();
			int totalItem = items.stream().mapToInt(CartItem::getQuantity).sum();
			
			Order createdOrder = new Order();
			
			createdOrder.setUser(user);
			createdOrder.setSellerId(sellerId);
			createdOrder.setTotalMrpPrice(totalOrderPrice);
			createdOrder.setTotalSellingPrice(totalOrderPrice);
			createdOrder.setTotalItem(totalItem);
			createdOrder.setShippingAddress(address);
			createdOrder.setOrderStatus(OrderStatus.PENDING);
			createdOrder.getPaymentDetails().setStatus(PaymentStatus.PENDING);
			
			Order savedOrder = orderRepository.save(createdOrder);
			
			orders.add(savedOrder);
			
			
			List<OrderItem> orderItems = new ArrayList<>();
			
			for(CartItem item : items ) {
				OrderItem orderItem = new OrderItem();
				
				orderItem.setOrder(savedOrder);
				orderItem.setMrpPrice(item.getMrpPrice());
				orderItem.setProduct(item.getProduct());
				orderItem.setQuantity(item.getQuantity());
				orderItem.setSize(item.getSize());
				orderItem.setSellingPrice(item.getSellingPrice());
				orderItem.setUserId(item.getUserId());
				savedOrder.getOrderItems().add(orderItem);
				
				OrderItem savedOrderItem = orderItemRepository.save(orderItem);
				orderItems.add(savedOrderItem);
				
			}
			
			
			
		}
		
		return orders;
	}

	@Override
	public Order findOrderById(Long id) throws Exception {
		
		return orderRepository.findById(id).orElseThrow(()-> new Exception("order not found"));
	}

	@Override
	public List<Order> usersOrderHistory(Long userId) throws Exception {
		
		return orderRepository.findByUserId(userId);
	}

	@Override
	public List<Order> sellersOrder(Long sellerId) throws Exception {
		
		return orderRepository.findBySellerId(sellerId);
	}

	@Override
	public Order updateOrderStatus(Long orderId, OrderStatus orderStatus) throws Exception {
	
		
		Order order= findOrderById(orderId);
		
		order.setOrderStatus(orderStatus);
		
		
		return orderRepository.save(order);
	}

	@Override
	public Order cancelOrder(Long orderId, User user) throws Exception {

		Order order = findOrderById(orderId);
		
		
		if(!user.getId().equals(order.getUser().getId())) {
			throw new Exception("you don't have access to this order");
		}

		order.setOrderStatus(OrderStatus.CANCELLED);
		
		
		return orderRepository.save(order);
	}

	@Override
	public OrderItem getOrderItemById(Long id) throws Exception {
		
		return orderItemRepository.findById(id).orElseThrow(()-> new Exception("Order item not exists"));
	}

}
