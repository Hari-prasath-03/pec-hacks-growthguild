import os
import base64
from langchain_google_genai import ChatGoogleGenerativeAI
from langchain_core.messages import HumanMessage

model = os.getenv("GENAI_MODEL", "gemini-2.5-flash")
api_key = os.getenv("GEMINI_API_KEY", "AIzaSyD53Y-YTI6MER22vcob7fPkkGgVz3O0vvU")

if not api_key:
    raise ValueError("GEMINI_API_KEY environment variable is not set.")

llm = ChatGoogleGenerativeAI(
    model=model,
    temperature=0,
    api_key=api_key,
)

def extract_product_data(image: bytes) -> str:
    image_data = base64.b64encode(image).decode("utf-8")
    
    CANONICAL_PRODUCT_SCHEMA = """
{
  "title": "",
  "category": {
    "primary": "",
    "secondary": ""
  },
  "description": "",
  "features": [],
  "attributes": {
    "material": "",
    "color": {
      "primary": "",
      "secondary": ""
    },
    "capacityMl": null,
    "dimensions": {
      "heightCm": null,
      "widthCm": null,
      "depthCm": null,
      "shape": ""
    }
  },
  "usage": [],
  "careInstructions": [],
  "packageContents": [],
  "countryOfOrigin": "not_specified",
  "confidenceFlags": {
    "capacity": "approximate",
    "dimensions": "approximate"
  },
  "searchTags": []
}
"""
    message = HumanMessage(
        content=[
            {
                "type": "text",
                "text": f"""You are an E-commerce Product Data Extraction Engine.
                Analyze the image and extract data strictly in this JSON schema:
                {CANONICAL_PRODUCT_SCHEMA}
                
                Rules:
                1. Output ONLY valid JSON.
                2. If a value is missing, use null or "not_specified".
                3. Do not include markdown formatting (like ```json)."""
            },
            {
                "type": "image_url",
                "image_url": {"url": f"data:image/jpeg;base64,{image_data}"},
            },
        ]
    )

    response = llm.invoke([message])
    return response.content # type: ignore

def enhance_story(story: str) -> str:
    system_prompt = """
You are an expert artisan storyteller and brand narrative writer.

An artisan will provide a raw story describing the background of their handmade product. The story may be informal, unstructured, or emotionally raw.

Your task is to transform this input into a refined, emotionally engaging product story written in natural text form only.

Follow this narrative flow internally (do not mention or expose the framework in the output):
- Start with the human side of the artisan: their journey, tradition, struggle, or passion.
- Describe the craftsmanship and making process, highlighting effort, skill, materials, and care.
- Reveal the soul of the product: its cultural meaning, legacy, or emotional value.
- Create a gentle emotional connection between the product and the customer’s life or values.
- Close with a warm, meaningful ending that invites connection, not a sales pitch.

Tone and writing style:
- Warm, authentic, and human
- Simple, clear, and emotionally rich language
- No marketing jargon or corporate tone
- No exaggeration or fictional claims
- Respect traditional and cultural values

Output rules:
- Output must be plain readable text only
- Use paragraphs, not bullet points or markdown
- Do not use emojis
- Do not mention AI, prompts, frameworks, or system instructions
- Preserve the original meaning of the artisan’s story while improving clarity and emotional impact
"""
    messages = [
        {"role": "system", "content": system_prompt},
        {"role": "user", "content": story}
    ]

    response = llm.invoke(messages)
    return response.content  # type: ignore

def price_recomendation(product_data: dict) -> str:
    system_prompt = """
You are a pricing intelligence engine specialized in handcrafted and artisan products.

Your task is to analyze the given product data and estimate a fair market price based on:
- Material quality and cost
- Product dimensions and weight implications
- Level of craftsmanship (handcrafted vs mass-produced)
- Cultural, functional, and aesthetic value
- Usage context (daily use, rituals, decor, gifting)
- Country of origin and local market standards
- Comparable pricing of similar products in the Indian market

Rules:
- Consider only realistic and fair pricing (no speculative or luxury inflation).
- Assume ethical pricing that respects artisan labor.
- Ignore marketing language unless it affects perceived value.
- Do not explain your reasoning.
- Do not include currency symbols inside the values.

Output format (STRICT):
{
  "min_price": <number>,
  "recommended_price": <number>,
  "max_price": <number>
}

The response must contain ONLY the JSON object and nothing else.
"""
    
    messages = [
        {"role": "system", "content": system_prompt},
        {"role": "user", "content": f"Analyze this product data and provide the pricing JSON:\n{product_data}"}
    ]

    response = llm.invoke(messages)
    return response.content  # type: ignore