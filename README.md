# GrowthGuild Commerce Stack

Full-stack hackathon-ready platform that helps artisans launch products fast. It ships a secure auth service, product catalog microservice, API gateway, and an AI Assist service that extracts product data from images, polishes artisan stories, and uplifts images for marketplace-quality listings.

## Architecture
- **AI Assist (FastAPI, Python)**: Text/image augmentation backed by Google Gemini and OpenRouter models.
- **Auth Service (Spring Boot)**: JWT-based authentication and user management.
- **Product Service (Spring Boot + MongoDB)**: Product CRUD and catalog logic.
- **API Gateway (Spring Cloud Gateway)**: Entry point, routing, and cross-cutting concerns.
- **MongoDB**: Primary datastore for product data.
- **Docker Compose**: One-command orchestration for all services.

## Core Features
- **Image-to-Product JSON**: Upload an image and get structured product metadata (title, category, attributes, dimensions, tags) aligned to a canonical schema.
- **Story Enhancement**: Turn raw artisan narratives into warm, publish-ready copy while preserving authenticity.
- **Image Enhancement**: Clean backgrounds, better lighting, and sharper focus while keeping the original product intact.
- **Secure Auth & Gateway**: Centralized gateway with isolated auth/product microservices and shared secrets via env files.
- **Cloud-native Ready**: Containerized services, stateless app layers, and externalized configuration.

## Hackathon Track Callouts
- **OpenRouter**: Image enhancement uses OpenRouter-hosted models (e.g., `google/gemini-2.5-flash-image`) for high-quality upgrades.
- **Google Gemini**: Product extraction and story enhancement run on Gemini via LangChain, giving strong multimodal reasoning.
- **ElevenLabs (extension-ready)**: Plug in voiceovers for product stories or narrated listings; add a thin adapter in AI Assist to call ElevenLabs TTS.
- **Requestly (testing/debug)**: Ideal for mocking API responses, rewriting endpoints during judging demos, or capturing AI payloads without code changes.
- **Insforge (CI/CD)**: Wire the Docker images into Insforge pipelines for quick preview environments and gated deploys.
- **Cloudflare**: Front the gateway with Cloudflare for caching, WAF, TLS, and custom rules; Argo tunnels can secure private demos.

## Quickstart (Docker Compose)
1) Ensure Docker is running.
2) Populate env files: [secret/auth.env](secret/auth.env) and [secret/product.env](secret/product.env) with required keys (see vars below).
3) Build and run: `docker compose up --build`.
4) Gateway: http://localhost:8080
5) AI Assist direct (optional dev port): http://localhost:8086

## API (AI Assist)
- `GET /ai/health` → healthcheck.
- `POST /ai/extract-features` (multipart `file`) → structured product JSON.
- `POST /ai/story-enhance` (JSON `{ "story": "..." }`) → refined narrative.
- `POST /ai/image-enhance` (multipart `file`) → enhanced image bytes/base64 (model-dependent).

## Environment Variables
- **AI Assist**: `GEMINI_API_KEY`, `GENAI_MODEL` (default `gemini-2.5-flash`), `OPENROUTER_API_KEY`, `OPENROUTER_MODEL` (default `google/gemini-2.5-flash-image`).
- **Auth/Product**: Typical Spring Boot `SPRING_PROFILES_ACTIVE`, `MONGODB_URI`, JWT secrets; store them in [secret/auth.env](secret/auth.env) and [secret/product.env](secret/product.env).

## Local Dev (AI Assist)
```bash
cd ai-assist-service
python -m venv .venv
. .venv/Scripts/activate  # PowerShell: .venv\Scripts\Activate.ps1
pip install -r requirements.txt
uvicorn src.app:app --reload --port 8086
```

## How it works (AI Assist highlights)
- Uses LangChain with Gemini for multimodal prompts to extract canonical product JSON and to rewrite artisan stories.
- Uses OpenRouter for image-upscale/enhance prompts with strict preservation of product geometry and materials.
- Cleans AI JSON outputs before returning to clients.

## Demo Ideas for Jury
- Upload a product photo → live JSON extraction + gateway-routed response.
- Paste a raw artisan story → instant, humanized copy ready for listing.
- Show before/after product images enhanced via OpenRouter.

## Roadmap
- Add ElevenLabs narration endpoint for audio-ready product stories.
- Add Cloudflare cache rules and WAF templates around the gateway.
- Ship Insforge pipeline templates and Requestly recipes for demo day.

## Contributing
1) Fork/branch.
2) Add or update tests (unit/integration where applicable).
3) Use conventional commits if possible.

## License
Specify your license here (e.g., MIT/Apache-2.0).
