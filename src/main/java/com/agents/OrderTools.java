package com.agents;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;

import java.util.Map;

public class OrderTools {
    private static final Map<String, String> ORDERS = Map.of(
            "ORD-1001", "{\"orderId\":\"ORD-1001\",\"status\":\"SHIPPED\",\"eta\":\"2 days\"}",
            "ORD-1002", "{\"orderId\":\"ORD-1002\",\"status\":\"DELIVERED\",\"eta\":\"delivered today\"}",
            "ORD-1003", "{\"orderId\":\"ORD-1003\",\"status\":\"PAYMENT_PENDING\",\"eta\":\"unknown\"}"
    );

    @Tool("""
            Get the status of an order by order id
            Use this tool when the user asks about their order and its status
            """)
    public String getOrderStatus(@P("Order id, for example ORD-1001") String orderId) {
        String key = orderId == null ? "" : orderId.trim().toUpperCase();

        String order = ORDERS.get(key);
        if(order == null) {
            return "{\"orderId\":\"" + key + "\", \"status\" : \"NOT_FOUND\"}";
        }
        return order;
    }
}
