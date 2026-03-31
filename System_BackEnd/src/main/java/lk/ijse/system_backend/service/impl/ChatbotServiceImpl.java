package lk.ijse.system_backend.service.impl;

import lk.ijse.system_backend.entity.ServiceRequest;
import lk.ijse.system_backend.Repository.ServiceRequestRepository;
import lk.ijse.system_backend.service.ChatbotService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChatbotServiceImpl implements ChatbotService {

    private final ServiceRequestRepository serviceRequestRepository;

    @Override
    public String getReply(Long userId, String message) {
        // fetch the latest service request for the user
        ServiceRequest req = serviceRequestRepository
                .findTopByUser_IdOrderByIdDesc(userId)
                .orElse(null);

        if (req == null) {
            return "You don't have any service requests yet.";
        }

        message = message.toLowerCase();

        // total cost
        if (message.contains("total")) {
            return "💳 Your total cost is Rs " + String.valueOf(req.getTotalCost());
        }

        // status
        if (message.contains("status")) {
            return "📦 Your request status is " + (req.getStatus() != null ? req.getStatus() : "N/A");
        }

        // land size
        if (message.contains("land") || message.contains("acre") || message.contains("acres")) {
            return "🌱 Your land size is " + String.valueOf(req.getLandSize());
        }

        // service type
        if (message.contains("service")) {
            return "🔹 Your service type is " + (req.getServiceType() != null ? req.getServiceType() : "N/A");
        }

        // location coordinates
        if (message.contains("location") || message.contains("lat") || message.contains("lng")) {
            String lat = String.valueOf(req.getUserLat());
            String lng = String.valueOf(req.getUserLng());
            return "📍 Your location coordinates: (" + lat + ", " + lng + ")";
        }

        // optional: shop location
        if (message.contains("shop location")) {
            String lat = String.valueOf(req.getShopLat());
            String lng = String.valueOf(req.getShopLng());
            return "🏪 Shop location coordinates: (" + lat + ", " + lng + ")";
        }

        // bank/payment info
        if (message.contains("payment") || message.contains("bank")) {
            if (req.getPaymentMethod() != null) {
                return "💰 Payment method: " + req.getPaymentMethod()
                        + (req.getBankProofFileName() != null ? " (proof uploaded: " + req.getBankProofFileName() + ")" : "");
            } else {
                return "💰 Payment method not yet selected.";
            }
        }

        // default fallback
        return "I couldn't understand that. Ask me about your service (total, status, land, service type, location, payment).";
    }
}