from flask import Flask, request, jsonify
from flask_cors import CORS  # 🚨 1. Importi CORS hna
import requests
import random

app = Flask(__name__)
CORS(app)  # 🚨 2. Active CORS bech t-khali Angular (port 4200) t-connector toul!

# URL mte3 el-Backend Spring Boot
SPRING_BOOT_URL = "http://localhost:8080/api/quality/check"

@app.route('/api/ai/analyze', methods=['POST'])
def analyze_image():
    data = request.get_json()
    if not data or 'imageUrl' not in data or 'targetSize' not in data:
        return jsonify({"error": "Missing parameters (imageUrl or targetSize)"}), 400

    image_url = data['imageUrl']
    target_size = data['targetSize']

    # --- 🤖 Simulation du Traitement d'image (OpenCV/AI Logic) ---
    # Hna f-el-79i9a n7ottou l-contours mte3 OpenCV bech n-9isou el-waist w l-length
    # Na3mlou simulation b-des valeurs s7a7 9rab lil réalité mte3 Sartex (en cm)
    detected_waist = round(random.uniform(38.0, 44.0), 2)
    detected_length = round(random.uniform(100.0, 105.0), 2)

    # 📥 Prepare el-Data bech n-aba9thouha lil Backend Spring Boot
    payload = {
        "waist": detected_waist,
        "length": detected_length,
        "targetSize": target_size,
        "imageUrl": image_url
    }

    try:
        # Envoi automatique lil Spring Boot via une requête POST
        response = requests.post(SPRING_BOOT_URL, json=payload)
        backend_result = response.json()
        
        return jsonify({
            "message": "AI analysis completed and sent to backend successfully!",
            "ai_detected": {
                "waist_cm": detected_waist,
                "length_cm": detected_length
            },
            "backend_response": backend_result
        }), 200

    except requests.exceptions.ConnectionError:
        return jsonify({
            "error": "Could not connect to Spring Boot Backend. Make sure it's running on port 8080!"
        }), 500

if __name__ == '__main__':
    # Run el-serveur Python 3la port 5000
    app.run(port=5000, debug=True)