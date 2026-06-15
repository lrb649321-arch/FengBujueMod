# -*- coding: utf-8 -*-
"""Generate card background frames (512 and 1024 sizes)."""
import os, math
from PIL import Image, ImageDraw, ImageFont

BASE = r"C:\Users\lmy\Documents\惊悚乐园\FengBujueMod\src\main\resources\fengbujuemod\images"
SIZES = {"512": 512, "1024": 1024}

COLORS = {
    "attack": (180, 30, 25),  # Red
    "skill":  (30, 80, 180),  # Blue
    "power":  (160, 120, 30), # Gold
}

for folder, size in SIZES.items():
    for card_type, color in COLORS.items():
        img = Image.new('RGBA', (size, size), (0,0,0,0))
        draw = ImageDraw.Draw(img)
        
        # Outer shadow box
        margin = int(size * 0.04)
        draw.rounded_rectangle(
            [margin, margin, size-margin, size-margin],
            radius=int(size*0.04),
            fill=(15,12,18,240),
            outline=color+(120,),
            width=max(2, int(size*0.005))
        )
        
        # Inner decorative border
        margin2 = int(size * 0.08)
        draw.rounded_rectangle(
            [margin2, margin2, size-margin2, size-margin2],
            radius=int(size*0.03),
            outline=color+(60,),
            width=1
        )
        
        # Corner ornaments
        cm = int(size * 0.1)
        cl = int(size * 0.05)
        for cx, cy in [(margin2, margin2), (size-margin2, margin2), 
                        (margin2, size-margin2), (size-margin2, size-margin2)]:
            sx = 1 if cx < size/2 else -1
            sy = 1 if cy < size/2 else -1
            draw.line([cx, cy+cl*sy, cx, cy], fill=color+(150,), width=max(2, int(size*0.004)))
            draw.line([cx, cy, cx+cl*sx, cy], fill=color+(150,), width=max(2, int(size*0.004)))
        
        # Type icon at center (watermark)
        try:
            font = ImageFont.truetype(r"C:\Windows\Fonts\msyh.ttc", int(size*0.13))
        except:
            font = ImageFont.load_default()
        labels = {"attack": "攻", "skill": "技", "power": "能"}
        tx = int(size * 0.85)
        ty = int(size * 0.15)
        draw.text((tx, ty), labels[card_type], fill=color+(40,), font=font, anchor="mm")
        
        filename = f"bg_{card_type}" + ("_512.png" if folder == "512" else ".png")
        path = os.path.join(BASE, folder, filename)
        img.save(path, "PNG")
        print(f"  {folder}/{filename}")

print("Card backgrounds generated")