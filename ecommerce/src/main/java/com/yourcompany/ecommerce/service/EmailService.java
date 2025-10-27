package com.yourcompany.ecommerce.service;

import com.yourcompany.ecommerce.entity.Order;
import com.yourcompany.ecommerce.entity.User;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class EmailService {
    
    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);
    
    public void sendOrderConfirmation(Order order, User user) {
        logger.info("Sending order confirmation email to: {}", user.getEmail());
        logger.info("Order ID: {}, Total: {}", order.getId(), order.getTotalAmount());
        
        // In a real application, you would integrate with an email service like:
        // - SendGrid
        // - AWS SES
        // - Mailgun
        // - JavaMailSender
        
        // For now, we'll just log the email content
        String emailContent = buildOrderConfirmationEmail(order, user);
        logger.info("Email content: {}", emailContent);
    }
    
    public void sendOrderStatusUpdate(Order order, User user, String newStatus) {
        logger.info("Sending order status update email to: {}", user.getEmail());
        logger.info("Order ID: {}, New Status: {}", order.getId(), newStatus);
        
        String emailContent = buildOrderStatusUpdateEmail(order, user, newStatus);
        logger.info("Email content: {}", emailContent);
    }
    
    public void sendWelcomeEmail(User user) {
        logger.info("Sending welcome email to: {}", user.getEmail());
        
        String emailContent = buildWelcomeEmail(user);
        logger.info("Email content: {}", emailContent);
    }
    
    private String buildOrderConfirmationEmail(Order order, User user) {
        StringBuilder email = new StringBuilder();
        email.append("Xin chào ").append(user.getUsername()).append(",\n\n");
        email.append("Cảm ơn bạn đã đặt hàng tại Hamaz Ecommerce!\n\n");
        email.append("Chi tiết đơn hàng:\n");
        email.append("- Mã đơn hàng: #").append(order.getId()).append("\n");
        email.append("- Ngày đặt: ").append(order.getOrderDate()).append("\n");
        email.append("- Tổng tiền: ").append(order.getTotalAmount()).append(" VND\n\n");
        email.append("Chúng tôi sẽ xử lý đơn hàng của bạn trong thời gian sớm nhất.\n\n");
        email.append("Trân trọng,\n");
        email.append("Đội ngũ Hamaz Ecommerce");
        
        return email.toString();
    }
    
    private String buildOrderStatusUpdateEmail(Order order, User user, String newStatus) {
        StringBuilder email = new StringBuilder();
        email.append("Xin chào ").append(user.getUsername()).append(",\n\n");
        email.append("Đơn hàng #").append(order.getId()).append(" của bạn đã được cập nhật trạng thái.\n\n");
        email.append("Trạng thái mới: ").append(newStatus).append("\n\n");
        
        if ("COMPLETED".equals(newStatus)) {
            email.append("Đơn hàng đã được giao thành công! Cảm ơn bạn đã mua sắm.\n\n");
        } else if ("CANCELED".equals(newStatus)) {
            email.append("Đơn hàng đã bị hủy. Nếu bạn có thắc mắc, vui lòng liên hệ hỗ trợ.\n\n");
        }
        
        email.append("Trân trọng,\n");
        email.append("Đội ngũ Hamaz Ecommerce");
        
        return email.toString();
    }
    
    private String buildWelcomeEmail(User user) {
        StringBuilder email = new StringBuilder();
        email.append("Xin chào ").append(user.getUsername()).append(",\n\n");
        email.append("Chào mừng bạn đến với Hamaz Ecommerce!\n\n");
        email.append("Tài khoản của bạn đã được tạo thành công.\n");
        email.append("Bây giờ bạn có thể:\n");
        email.append("- Duyệt và mua sắm hàng ngàn sản phẩm\n");
        email.append("- Theo dõi đơn hàng của bạn\n");
        email.append("- Quản lý thông tin cá nhân\n\n");
        email.append("Chúc bạn mua sắm vui vẻ!\n\n");
        email.append("Trân trọng,\n");
        email.append("Đội ngũ Hamaz Ecommerce");
        
        return email.toString();
    }
}




