Nexus ZTA: Zero-Trust Architecture Platform

Nexus ZTA is a microservices-based security platform demonstrating Zero-Trust Architecture (ZTA) principles. It implements a Policy Enforcement Point (PEP) at the Gateway level to ensure continuous identity verification before granting access to sensitive internal resources.

🚀 Key Technical Features

Microservices Architecture: Built with Spring Boot 3.4 and Spring Cloud 2024.

Zero-Trust Gateway: Utilizes Spring Cloud Gateway (Reactive/Netty) for non-blocking security filtering.

Identity Verification: Simulated biometric/FIDO2 challenge-response flow to establish trust.

Custom Security Filter: A custom ZeroTrustGatewayFilterFactory that performs continuous verification of the X-Nexus-Trust-Token.

Decoupled Security: Identity Engine (8081) and Gateway (8080) isolation.

🏗️ Architecture Flow

Request: User attempts to access /api/secure/** via Port 8080.

Interception: The Gateway detects the request and checks for a valid X-Nexus-Trust-Token.

Identity Portal: If unauthorized, the user must use the Nexus Portal (8081) to establish trust via biometric simulation.

Validation: The Gateway validates the generated token and routes the request to the internal service.

📂 Project Structure

nexus-common: Shared POJOs and security utilities.

nexus-gateway: The "Shield" (Policy Enforcement Point).

nexus-auth-engine: The Identity Provider and Secure Resource holder.

🛠️ How to Run

Prerequisites: Java 21+ and Maven.

Start Auth Engine: Run NexusAuthApplication.java (Port 8081).

Start Gateway: Run NexusGatewayApplication.java (Port 8080).

Access Portal: Open http://localhost:8081/index.html to generate a token.

🛡️ Security Demonstration

Accessing the resource without a token:

curl http://localhost:8080/api/secure/data
# Result: 401 Unauthorized


Accessing with a verified Trust Token:

curl -H "X-Nexus-Trust-Token: <your-token>" http://localhost:8080/api/secure/data
# Result: 200 OK (Confidential Data Received)
