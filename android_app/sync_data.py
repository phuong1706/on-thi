#!/usr/bin/env python3
"""Extract APP_DATA and LIBRARY_DATA from d:\\HUST\\study_tracker.html into Android assets."""

from __future__ import annotations

import json
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
TRACKER_HTML = ROOT / "study_tracker.html"
OUT_JSON = Path(__file__).resolve().parent / "app" / "src" / "main" / "assets" / "study_plan.json"
BASE_URL = "https://phuong1706.github.io/on-thi/"


def extract_braced_block(text: str, marker: str) -> str:
    idx = text.find(marker)
    if idx == -1:
        raise ValueError(f"Marker not found: {marker}")
    brace_start = text.find("{", idx)
    if brace_start == -1:
        raise ValueError(f"Opening brace not found after: {marker}")

    depth = 0
    in_string = False
    string_char = ""
    escaped = False
    for i in range(brace_start, len(text)):
        ch = text[i]
        if in_string:
            if escaped:
                escaped = False
            elif ch == "\\":
                escaped = True
            elif ch == string_char:
                in_string = False
        else:
            if ch in ('"', "'"):
                in_string = True
                string_char = ch
            elif ch == "{":
                depth += 1
            elif ch == "}":
                depth -= 1
                if depth == 0:
                    return text[brace_start : i + 1]
    raise ValueError(f"Unclosed brace block for: {marker}")


def js_object_to_json(js_obj: str) -> str:
    # Quote known unquoted keys in LIBRARY_DATA
    keys = ["maps", "solutions", "subject", "title", "href", "html", "pdf", "docx"]
    pattern = re.compile(r"([{\[,]\s*)(" + "|".join(keys) + r")(\s*:)")
    converted = pattern.sub(r'\1"\2"\3', js_obj)
    # Remove trailing commas if any
    converted = re.sub(r",(\s*[}\]])", r"\1", converted)
    return converted


def main() -> None:
    html = TRACKER_HTML.read_text(encoding="utf-8")

    app_data_raw = extract_braced_block(html, "const APP_DATA =")
    app_data = json.loads(app_data_raw)

    lib_data_raw = extract_braced_block(html, "const LIBRARY_DATA =")
    lib_data = json.loads(js_object_to_json(lib_data_raw))

    payload = {
        "baseUrl": BASE_URL,
        "exams": app_data["exams"],
        "schedule": app_data["schedule"],
        "topics": app_data["topics"],
        "examSuggestions": app_data.get("examSuggestions", []),
        "maps": lib_data["maps"],
        "solutions": lib_data["solutions"],
    }

    OUT_JSON.parent.mkdir(parents=True, exist_ok=True)
    OUT_JSON.write_text(json.dumps(payload, ensure_ascii=False, indent=2), encoding="utf-8")

    total_slots = sum(len(d["slots"]) for d in payload["schedule"])
    total_topics = sum(len(v) for v in payload["topics"].values())
    print(f"Wrote {OUT_JSON}")
    print(
        f"Counts -> exams={len(payload['exams'])}, "
        f"days={len(payload['schedule'])}, "
        f"slots={total_slots}, "
        f"topics={total_topics}, "
        f"maps={len(payload['maps'])}, "
        f"solutions={len(payload['solutions'])}"
    )


if __name__ == "__main__":
    main()
