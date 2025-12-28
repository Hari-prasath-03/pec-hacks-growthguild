import json

def parse_string(raw_string: str) -> dict:
    try:
        cleaned_str = raw_string.strip()
        if cleaned_str.startswith("```"):
            lines = cleaned_str.splitlines()
            if lines[0].startswith("```"):
                lines = lines[1:]
            if lines[-1].startswith("```"):
                lines = lines[:-1]
            cleaned_str = "\n".join(lines).strip()

        return json.loads(cleaned_str)
        
    except json.JSONDecodeError as e:
        print(f"Failed to parse JSON: {e}")
        return {}