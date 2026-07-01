"""
create_screenshot_report.py

Combines all PNG screenshots from the /screenshots folder into a single
PDF file (TestExecutionProof.pdf), with each screenshot labeled by its
filename (which describes the test scenario/step).

Usage (run from the project root, after `mvn test` has generated screenshots):
    pip install pillow
    python scripts/create_screenshot_report.py
"""

import os
from PIL import Image, ImageDraw, ImageFont

SCREENSHOT_DIR = "screenshots"
OUTPUT_PDF = "TestExecutionProof.pdf"

# Human-readable descriptions matched to screenshot filenames.
DESCRIPTIONS = {
    "01_login_page_loaded": "Login page loaded successfully - navigation test",
    "02_login_form_filled": "Form input test - username & password entered",
    "03_login_success_secure_page": "Button click test - login successful, redirected to secure page",
    "04_invalid_login_form_filled": "Negative test - invalid credentials entered",
    "05_invalid_login_error_message": "Validation test - error message displayed for invalid login",
    "06_homepage_loaded": "Page navigation test - homepage loaded and heading verified",
    "07_navigated_to_checkboxes_page": "Link click test - navigated to Checkboxes page",
    "08_navigated_to_dropdown_page": "Link click test - navigated to Dropdown page",
    "09_checkbox_toggled": "Checkbox interaction test - state toggled successfully",
    "10_dropdown_option_selected": "Dropdown (select element) test - Option 2 selected",
    "11_elements_added_via_button": "Button click test - elements dynamically added",
    "12_element_removed_via_button": "Button click test - element removed via Delete button",
}


def build_pdf():
    if not os.path.isdir(SCREENSHOT_DIR):
        print(f"No '{SCREENSHOT_DIR}' folder found. Run 'mvn test' first.")
        return

    files = sorted(f for f in os.listdir(SCREENSHOT_DIR) if f.lower().endswith(".png"))
    if not files:
        print("No screenshots found. Run 'mvn test' first.")
        return

    pages = []
    for fname in files:
        key = os.path.splitext(fname)[0]
        description = DESCRIPTIONS.get(key, key.replace("_", " ").title())

        img = Image.open(os.path.join(SCREENSHOT_DIR, fname)).convert("RGB")

        # Add a caption strip above the screenshot
        caption_height = 60
        canvas = Image.new("RGB", (img.width, img.height + caption_height), "white")
        draw = ImageDraw.Draw(canvas)
        try:
            font = ImageFont.truetype("DejaVuSans-Bold.ttf", 20)
        except IOError:
            font = ImageFont.load_default()
        draw.text((15, 15), description, fill="black", font=font)
        canvas.paste(img, (0, caption_height))

        pages.append(canvas)

    pages[0].save(OUTPUT_PDF, save_all=True, append_images=pages[1:])
    print(f"Created {OUTPUT_PDF} with {len(pages)} pages.")


if __name__ == "__main__":
    build_pdf()
