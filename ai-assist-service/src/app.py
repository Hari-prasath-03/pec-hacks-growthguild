from fastapi import FastAPI, UploadFile, File, Form, HTTPException
from fastapi.responses import Response
from features.text_gen import extract_product_data, enhance_story, price_recomendation
from features.image_gen import generate_enhanced_image
from utils.parse_json import parse_string
from model.dto import StoryRequest

app = FastAPI()

@app.get("/ai/health")
def read_root():
    return { "status": "UP", "service": "ai-assist-service" }

@app.post("/ai/extract-features")
async def extract_features_endpoint(file: UploadFile = File(...)):
    if not file.content_type or not file.content_type.startswith("image/"):
        raise HTTPException(status_code=400, detail="File provided is not an image.")
    
    try:
        image_bytes = await file.read()        
        result = extract_product_data(image_bytes)
        parsed_result = parse_string(result)
        return parsed_result
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))
    
@app.post("/ai/story-enhance")
def enhance_story_endpoint(story: StoryRequest):
    try:
        enhanced_story = enhance_story(story.story)
        return {"enhanced_story": enhanced_story}
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))
    
@app.post("/ai/price-recomendation")
def price_recommendation_endpoint(product_data: dict):
    try:
        recommended_price = price_recomendation(product_data)
        return {"recommended_price": parse_string(recommended_price)}
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))
    
@app.post("/ai/enhance-image")
async def enhance_image_endpoint(file: UploadFile = File(...)):
    if not file.content_type or not file.content_type.startswith("image/"):
        raise HTTPException(status_code=400, detail="File provided is not an image.")

    try:
        image_bytes = await file.read()        
        result = generate_enhanced_image(image_bytes)
        return {"extracted_data": result}
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))

if __name__ == "__main__":
    import uvicorn
    uvicorn.run(app, host="0.0.0.0", port=8086)