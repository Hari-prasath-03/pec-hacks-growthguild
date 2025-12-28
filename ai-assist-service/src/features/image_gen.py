import os
import base64
from langchain_google_genai import ChatGoogleGenerativeAI
from langchain_core.messages import HumanMessage
from pydantic import SecretStr

# Configuration
model = os.getenv("GENAI_MODEL", "gemini-2.5-flash-image")
api_key = os.getenv("RAJ_GEMINI_API_KEY", "AIzaSyCUwtU2ltnmF80NoDAwNQpkDF944dVSw7Y")

if not api_key:
    raise ValueError("GEMINI_API_KEY environment variable is not set.")

llm = ChatGoogleGenerativeAI(
    model=model,
    temperature=0.2,
    api_key=api_key,
)

PROMPT_ENGINEERING_INSTRUCTION = """Enhance the provided product image while preserving the exact original product design, shape, size, proportions, colors, materials, and craftsmanship.

The product must remain centered, fully visible, and unobstructed. Do not add, remove, or modify any physical elements of the product.

Improve visual quality only through:
- Clean, soft, diffused lighting to clearly reveal texture, material finish, and handcrafted details
- Improved sharpness and clarity without over-smoothing
- Balanced exposure and natural color accuracy

Camera angle: retain the original angle from the input image
Lighting: soft studio-style diffused lighting with gentle shadows for depth
Background: replace or clean up to a neutral, minimal background (plain studio white, light gray, or subtle artisan-friendly surface) without distractions
Focus: sharp focus on the entire product, realistic depth of field
Composition: centered framing with clean negative space suitable for e-commerce, catalogs, and marketplace listings

Maintain a premium, authentic, handmade aesthetic. The result should look like a professionally photographed artisan product, not a digitally altered or mass-produced item.

Strictly exclude:
- Any text, logos, watermarks
- Human faces or hands
- Decorative props or unrealistic effects

Output a high-resolution, realistic product image suitable for online marketplaces and social media listings.
"""

def generate_enhanced_image(image: bytes) -> bytes:
    image_data = base64.b64encode(image).decode("utf-8")

    message = HumanMessage(
        content=[
            {
                "type": "text",
                "text": PROMPT_ENGINEERING_INSTRUCTION
            },
            {
                "type": "image_url",
                "image_url": {
                    "url": f"data:image/jpeg;base64,{image_data}"
                }
            }
        ]
    )

    response = llm.invoke([message])
    return response["content"][1]["image_url"]["url"].split(",")[1].encode("utf-8")