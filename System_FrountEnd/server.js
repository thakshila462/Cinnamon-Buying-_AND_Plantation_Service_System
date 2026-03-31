import express from "express";
import cors from "cors";
import dotenv from "dotenv";
import mysql from "mysql2/promise";

dotenv.config();
const app = express();
app.use(cors());
app.use(express.json());

// DB Connection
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

// Fetch latest service info for a user
async function getServiceInfo(userId = 1) {
    try {
        const [rows] = await db.execute(
            `SELECT
                 cbr.id AS serviceId,
                 cbr.totalPrice AS totalCost,
                 cbr.status,
                 pp.plantationSize AS landSize,
                 cp.cinnamonType AS serviceType,
                 cbr.note,
                 cbr.created_at AS requestTime,
                 cbr.userLat,
                 cbr.userLng,
                 cbr.shopLat,
                 cbr.shopLng,
                 cbr.paymentMethod,
                 cbr.bankProofFileName
             FROM cinnamon_buying_requests cbr
                 LEFT JOIN cinnamon_prices cp ON cbr.cinnamon_id = cp.id
                 LEFT JOIN plantation_prices pp ON pp.userId = cbr.userId
             WHERE cbr.userId = ?
             ORDER BY cbr.id DESC
             LIMIT 1`,
            [userId]
        );

        return rows[0] || null;
    } catch (err) {
        console.error(err.message);
        return null;
    }
}

// Chatbot endpoint
app.post("/api/v1/chatbot", async (req, res) => {
    const { message, userId = 1 } = req.body;
    if (!message || message.trim() === "") return res.json({ reply: "Please type a message." });

    const msg = message.trim().toLowerCase();
    const data = await getServiceInfo(userId);

    if (!data) return res.json({ reply: "You don't have any service requests yet." });

    let reply = "I couldn't understand that. Ask about total, status, land, service type, note.";

    if (/(hello|hi|hey)/i.test(msg)) {
        reply = "Hello! 👋 Welcome to Cinnamon Plantation.";
    } else if (/(how to order|order)/i.test(msg)) {
        reply = "📝 Select cinnamon, submit request (sign in required), and choose payment method.";
    } else if (/(price|cost|rates)/i.test(msg)) {
        reply = "💰 Check the price list: Grade A $15/kg, Grade B $10/kg, Ground $12/500g.";
    } else if (/(delivery|ship|shipping)/i.test(msg)) {
        reply = "🚚 Delivery: 2-5 business days, free above $100.";
    } else if (/(total)/i.test(msg)) {
        reply = `💳 Your total cost: Rs ${data.totalCost || "N/A"}`;
    } else if (/(status|progress)/i.test(msg)) {
        reply = `📦 Your service status: ${data.status || "N/A"}`;
    } else if (/(land|acre|acres)/i.test(msg)) {
        reply = `🌱 Your land size: ${data.landSize || "N/A"}`;
    } else if (/(service type|type of service)/i.test(msg)) {
        reply = `🔹 Cinnamon type: ${data.serviceType || "N/A"}`;
    } else if (/(note|remark)/i.test(msg)) {
        reply = `📝 Your note: ${data.note || "No notes provided."}`;
    } else if (/(location)/i.test(msg)) {
        reply = `📍 Your coordinates: (${data.userLat || "N/A"}, ${data.userLng || "N/A"})`;
    } else if (/(shop)/i.test(msg)) {
        reply = `🏪 Shop coordinates: (${data.shopLat || "N/A"}, ${data.shopLng || "N/A"})`;
    } else if (/(payment)/i.test(msg)) {
        reply = `💰 Payment method: ${data.paymentMethod || "N/A"}${data.bankProofFileName ? " (proof: " + data.bankProofFileName + ")" : ""}`;
    }

    res.json({ reply });
});

const PORT = process.env.PORT || 8080;
app.listen(PORT, () => console.log(`Server running on port ${PORT}`));