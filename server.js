// server.js
import express from "express";
import cors from "cors";
import dotenv from "dotenv";
import mysql from "mysql2/promise";
import jwt from "jsonwebtoken";

dotenv.config();
const app = express();
app.use(cors());
app.use(express.json());

// ----------------------------
// DB Connection
// ----------------------------
let db;
async function connectDB() {
    try {
        db = await mysql.createConnection({
            host: process.env.DB_HOST || "localhost",
            user: process.env.DB_USER || "root",
            password: process.env.DB_PASSWORD || "",
            database: process.env.DB_NAME || "cinnamon",
        });
        console.log("✅ DB connected successfully");
    } catch (err) {
        console.error("❌ DB connection failed:", err.message);
    }
}
connectDB();

// ----------------------------
// Helper: fetch latest service info for a user
// ----------------------------
async function getServiceInfo(keyword, userId) {
    try {
        const [rows] = await db.execute(
            `SELECT
                 cbr.id AS serviceId,
                 cbr.totalPrice AS totalCost,
                 cbr.status,
                 pp.plantationSize AS landSize,
                 cp.cinnamonType AS serviceType,
                 cbr.note,
                 cbr.userLat,
                 cbr.userLng,
                 cbr.paymentMethod,
                 cbr.created_at AS time
             FROM cinnamon_buying_requests cbr
                 LEFT JOIN cinnamon_prices cp ON cbr.cinnamon_id = cp.id
                 LEFT JOIN plantation_prices pp ON pp.userId = cbr.userId
             WHERE cbr.userId = ?
             ORDER BY cbr.id DESC
                 LIMIT 1`,
            [userId]
        );

        if (!rows.length) return "❌ No service data found.";

        const data = rows[0];

        switch (keyword) {
            case "total":
                return `💳 Your total for the current order is Rs ${data.totalCost || "0"}.`;
            case "status":
                return `📦 Your service status is: ${data.status || "N/A"}.`;
            case "land":
                return `🌱 Your cinnamon plantation size is: ${data.landSize || "N/A"}.`;
            case "service type":
                return `🔹 Your cinnamon type is: ${data.serviceType || "N/A"}.`;
            case "location":
                const lat = data.userLat != null ? data.userLat : "N/A";
                const lng = data.userLng != null ? data.userLng : "N/A";
                return `📍 Your location coordinates: (${lat}, ${lng})`;
            case "payment":
                return `💳 Your payment method is: ${data.paymentMethod || "N/A"}`;
            case "note":
                return `📝 Your note: ${data.note || "No notes available."}`;
            default:
                return null;
        }
    } catch (err) {
        console.error("Error fetching user data:", err.message);
        return "❌ Error fetching data from DB.";
    }
}

// ----------------------------
// Chatbot endpoint
// ----------------------------
app.post("/api/v1/chatbot", async (req, res) => {
    const { message, token, userId: bodyUserId } = req.body;
    if (!message || message.trim() === "") return res.json({ reply: "Please type a message." });

    // Extract userId from JWT or fallback
    let userId = bodyUserId || 1; // default to 1
    if (token) {
        try {
            const payload = jwt.verify(token, process.env.JWT_SECRET || "secret123");
            if (payload.id) userId = payload.id;
        } catch (e) {
            console.error("Invalid token:", e.message);
        }
    }

    // clean message
    const msg = message.trim().toLowerCase().replace(/[^\w\s]/gi, '');
    let reply = "I couldn't understand that. Try asking about total, status, land, service type, location, payment, or note.";

    // ----- Keyword Matching -----
    if (/(hello|hi|hey)/.test(msg)) {
        reply = "Hello! 👋 Welcome to Cinnamon Plantation.";
    } else if (/(how to order|order)/.test(msg)) {
        reply = "📝 Select cinnamon, submit request (sign in required), and choose a payment method.";
    } else if (/(price|cost|rates)/.test(msg)) {
        reply = "💰 Check the price list: Grade A $15/kg, Grade B $10/kg, Ground $12/500g.";
    } else if (/(delivery|ship|shipping)/.test(msg)) {
        reply = "🚚 Delivery is 2-5 business days, free for orders above $100.";
    } else if (/(total)/.test(msg)) {
        reply = await getServiceInfo("total", userId);
    } else if (/(status|progress)/.test(msg)) {
        reply = await getServiceInfo("status", userId);
    } else if (/(land|acre|acres)/.test(msg)) {
        reply = await getServiceInfo("land", userId);
    } else if (/(service type|type of service)/.test(msg)) {
        reply = await getServiceInfo("service type", userId);
    } else if (/(location|lat|lng)/.test(msg)) {
        reply = await getServiceInfo("location", userId);
    } else if (/(payment|method)/.test(msg)) {
        reply = await getServiceInfo("payment", userId);
    } else if (/(note|remarks)/.test(msg)) {
        reply = await getServiceInfo("note", userId);
    }

    res.json({ reply });
});

// ----------------------------
// Start server
// ----------------------------
const PORT = process.env.PORT || 8080;
app.listen(PORT, () => console.log(`Server running on port ${PORT}`));