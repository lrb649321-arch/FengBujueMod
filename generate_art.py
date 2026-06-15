# -*- coding: utf-8 -*-
"""FengBujueMod Art Generator - Creates polished programmatic card/power/relic/character art."""
import os, sys, math, random
from PIL import Image, ImageDraw, ImageFont, ImageFilter, ImageOps

BASE = r"C:\Users\lmy\Documents\惊悚乐园\FengBujueMod\src\main\resources\fengbujuemod\images"
FONT_PATH = r"C:\Windows\Fonts\msyh.ttc"
FONT_BOLD = r"C:\Windows\Fonts\msyhbd.ttc"

# ── Color Palettes ──
C_DARK   = (18, 15, 22)       # deep dark purple-black
C_SHADOW = (30, 25, 40)       # shadow purple
C_MID    = (50, 40, 65)       # mid purple
C_ACCENT = (120, 80, 160)     # accent purple
C_FIERY  = (220, 80, 40)      # fiery orange-red
C_GOLD   = (200, 170, 80)     # gold
C_BLOOD  = (180, 30, 30)      # blood red
C_ICE    = (100, 160, 220)    # ice blue
C_MAD    = (200, 40, 120)     # madness magenta
C_GREEN  = (60, 160, 80)      # toxic green
C_WHITE  = (220, 210, 200)    # pale white
C_LIGHT  = (180, 170, 200)    # light purple

def get_font(size):
    try: return ImageFont.truetype(FONT_PATH, size)
    except: return ImageFont.load_default()

def get_font_bold(size):
    try: return ImageFont.truetype(FONT_BOLD, size)
    except: return get_font(size)

def dark_bg(img, alpha=False):
    """Fill background with dark purple gradient."""
    w, h = img.size
    for y in range(h):
        t = y / h
        r = int(18 + 12 * t)
        g = int(15 + 10 * t)
        b = int(22 + 18 * t)
        for x in range(w):
            img.putpixel((x, y), (r, g, b))

def draw_border(draw, w, h, color=C_ACCENT, width=3):
    draw.rectangle([1, 1, w-2, h-2], outline=color, width=width)

def draw_corner_ornaments(draw, w, h, color=C_GOLD, size=12):
    """Small corner brackets."""
    for cx, cy, sx, sy in [(0,0,1,1),(w,0,-1,1),(0,h,1,-1),(w,h,-1,-1)]:
        draw.line([cx, cy+size*sy, cx, cy], fill=color, width=2)
        draw.line([cx, cy, cx+size*sx, cy], fill=color, width=2)

def radial_glow(img, cx, cy, radius, color, intensity=0.3):
    """Add a soft radial glow."""
    overlay = Image.new('RGBA', img.size, (0,0,0,0))
    for r in range(radius, 0, -1):
        alpha = int(255 * intensity * (1 - r/radius))
        ImageDraw.Draw(overlay).ellipse([cx-r, cy-r, cx+r, cy+r], fill=color+(alpha,))
    return Image.alpha_composite(img.convert('RGBA'), overlay)

# ═══════════════════════════════════════════
# CHARACTER ART
# ═══════════════════════════════════════════

def generate_portrait():
    """500x800 character portrait - dark mysterious figure."""
    img = Image.new('RGB', (500, 800), C_DARK)
    dark_bg(img)
    draw = ImageDraw.Draw(img)
    
    # Ambiguous dark figure silhouette
    for y in range(150, 650):
        t = (y - 150) / 500.0
        # Body width varying to create silhouette
        if t < 0.12:  # head
            w = int(40 + 10 * math.sin(t * 10))
        elif t < 0.3:  # shoulders
            w = int(45 + 100 * min((t-0.12)/0.18, 1))
        elif t < 0.7:  # torso
            w = int(145 - 40 * (t-0.3)/0.4)
        else:  # legs
            w = int(105 - 50 * (t-0.7)/0.3)
        cx = 250
        for x in range(cx-w, cx+w):
            shade = int(30 + 15 * math.sin(x*0.02 + y*0.03))
            if 0 <= x < 500:
                r, g, b = shade, shade-5, shade+8
                img.putpixel((x, y), (max(0,min(255,r)), max(0,min(255,g)), max(0,min(255,b))))
    
    # Glowing eyes
    for eye_x in [230, 270]:
        for dy in range(-6, 7):
            for dx in range(-6, 7):
                dist = math.sqrt(dx*dx + dy*dy)
                if dist <= 6:
                    alpha = max(0, 1 - dist/6)
                    px, py = eye_x+dx, 230+dy
                    if 0 <= px < 500 and 0 <= py < 800:
                        r0, g0, b0 = img.getpixel((px, py))
                        r = min(255, int(r0 + 200*alpha))
                        g = min(255, int(g0 + 120*alpha))
                        b = min(255, int(b0 + 40*alpha))
                        img.putpixel((px, py), (r, g, b))
    
    # Aura rings
    draw = ImageDraw.Draw(img)
    for i in range(3):
        r = 180 + i * 60
        draw.ellipse([250-r, 350-r, 250+r, 350+r], outline=(80,50,100,40), width=1)
    
    # Chinese text
    font_large = get_font_bold(36)
    font_small = get_font(18)
    draw.text((250, 700), "封不觉", fill=C_GOLD, font=font_large, anchor="mm")
    draw.text((250, 745), "疯不觉 · 惊悚乐园", fill=C_LIGHT, font=font_small, anchor="mm")
    
    path = os.path.join(BASE, "character", "portrait.jpg")
    img.save(path, "JPEG", quality=90)
    print(f"  Portrait -> {path}")

def generate_character_ui():
    """Button and shoulder images."""
    # Button (circular-ish for character select)
    btn = Image.new('RGBA', (256, 256), (0,0,0,0))
    draw = ImageDraw.Draw(btn)
    # Dark circle
    draw.ellipse([20, 20, 236, 236], fill=C_DARK+(240,))
    draw.ellipse([20, 20, 236, 236], outline=C_GOLD+(180,), width=3)
    # Inner glow
    for i in range(10):
        r = 108 - i*5
        alpha = 20 - i*2
        draw.ellipse([128-r, 128-r, 128+r, 128+r], outline=C_ACCENT+(alpha,), width=1)
    # Text
    font = get_font_bold(28)
    draw.text((128, 128), "封", fill=C_GOLD+(255,), font=font, anchor="mm")
    path = os.path.join(BASE, "character", "button.png")
    btn.save(path, "PNG")
    print(f"  Button -> {path}")
    
    # Shoulder images
    for i, name in enumerate(["shoulder1", "shoulder2"]):
        sh = Image.new('RGBA', (192, 192), (0,0,0,0))
        draw = ImageDraw.Draw(sh)
        draw.ellipse([16, 16, 176, 176], fill=C_DARK+(200,))
        draw.ellipse([16, 16, 176, 176], outline=C_ACCENT+(150,), width=2)
        font = get_font_bold(22)
        label = "疯" if i == 0 else "觉"
        draw.text((96, 96), label, fill=C_GOLD+(255,), font=font, anchor="mm")
        path = os.path.join(BASE, "character", name + ".png")
        sh.save(path, "PNG")
        print(f"  {name} -> {path}")

# ═══════════════════════════════════════════
# RELIC ART
# ═══════════════════════════════════════════

def generate_relics():
    """128x128 relic images."""
    relics = [
        ("DeathPoker", "死亡扑克", C_BLOOD, C_GOLD, "poker card with skull"),
    ]
    
    for name, label, color1, color2, _ in relics:
        # Main relic
        img = Image.new('RGBA', (128, 128), (0,0,0,0))
        draw = ImageDraw.Draw(img)
        
        # Outer frame
        draw.rounded_rectangle([4, 4, 124, 124], radius=12, fill=C_DARK+(230,))
        draw.rounded_rectangle([4, 4, 124, 124], radius=12, outline=color1+(200,), width=2)
        
        # Inner card shape
        draw.rounded_rectangle([24, 18, 104, 110], radius=6, fill=(40,25,25,220))
        draw.rounded_rectangle([24, 18, 104, 110], radius=6, outline=color2+(180,), width=2)
        
        # Card suit symbols
        cx, cy = 64, 64
        # Spade-like shape
        draw.polygon([cx, cy-25, cx-15, cy-5, cx-20, cy+15, cx, cy+5, cx+20, cy+15, cx+15, cy-5], 
                     fill=color1+(200,))
        
        # Small text
        font = get_font(11)
        draw.text((64, 96), label, fill=color2+(220,), font=font, anchor="mm")
        
        path = os.path.join(BASE, "relics", name + ".png")
        img.save(path, "PNG")
        print(f"  Relic {name} -> {path}")
        
        # Outline version
        outline = Image.new('RGBA', (128, 128), (0,0,0,0))
        odraw = ImageDraw.Draw(outline)
        odraw.rounded_rectangle([4, 4, 124, 124], radius=12, outline=C_WHITE+(180,), width=2)
        odraw.rounded_rectangle([24, 18, 104, 110], radius=6, outline=C_WHITE+(120,), width=1)
        path_out = os.path.join(BASE, "relics", name + "_outline.png")
        outline.save(path_out, "PNG")
        print(f"  Relic {name}_outline -> {path_out}")

# ═══════════════════════════════════════════
# POWER ICONS
# ═══════════════════════════════════════════

POWER_DEFS = {
    "madnessstance":    (C_MAD,    "狂"),
    "pokercounter":     (C_GOLD,   "牌"),
    "bravefearless":    (C_FIERY,  "勇"),
    "coldbloodmaniac":  (C_ICE,    "冷"),
    "maddemon":         (C_BLOOD,  "魔"),
    "spiritbodyart":    (C_ACCENT, "灵"),
    "derivatorcontract":(C_GREEN,  "契"),
    "overload":         (C_FIERY,  "载"),
    "plantheworld":     (C_GOLD,   "计"),
    "ordercollapse":    (C_BLOOD,  "崩"),
}

def generate_power_icons():
    """84x84 power icons."""
    for name, (color, char) in POWER_DEFS.items():
        img = Image.new('RGBA', (84, 84), (0,0,0,0))
        draw = ImageDraw.Draw(img)
        
        # Circular background
        draw.ellipse([6, 6, 78, 78], fill=C_DARK+(220,))
        draw.ellipse([6, 6, 78, 78], outline=color+(200,), width=2)
        
        # Inner ring
        draw.ellipse([14, 14, 70, 70], outline=color+(100,), width=1)
        
        # Chinese character
        font = get_font_bold(32)
        draw.text((42, 44), char, fill=color+(255,), font=font, anchor="mm")
        
        path = os.path.join(BASE, "powers", name + ".png")
        img.save(path, "PNG")
        print(f"  Power {name} -> {path}")

# ═══════════════════════════════════════════
# CARD ART
# ═══════════════════════════════════════════

CARD_DEFS = {
    # Attack cards
    "SpiritPunch":      ("灵识拳",   "atk", "spirit",   "灵魂能量凝聚于拳"),
    "M1911Shot":        ("M1911射击","atk", "gun",      "银白手枪喷吐火舌"),
    "ColdBloodHeadshot":("冷血爆头", "atk", "sniper",   "冷静扣下扳机"),
    "PokerScatter":     ("扑克散射", "atk", "cards",    "扑克如飞刀散开"),
    "MadRush":          ("疯狂冲锋", "atk", "mad",      "狂乱冲入敌阵"),
    "CorpseStrike":     ("尸体打击", "atk", "dark",     "自残换取致命一击"),
    "MarkIIToss":       ("马克II投掷","atk","throw",    "手雷划出抛物线"),
    "BratLowKick":      ("熊孩子的下段踢","atk","kick", "狡猾的低踢"),
    "BlueCatKick":      ("蓝猫踢",   "atk", "kick",     "灵活的武术踢击"),
    "MechanismBreak":   ("机制破坏", "atk", "tech",     "拆解敌人防御机制"),
    "Catharsis":        ("宣泄",     "atk", "mad",      "疯狂中的力量宣泄"),
    "MonsterScythe":    ("怪物镰刀", "atk", "dark",     "收割垂死敌人"),
    "GazingAtTheSea":   ("望海",     "atk", "calm",     "心如止海的一击"),
    "ScriptRewrite":    ("剧本改写", "atk", "script",   "改变命运的笔触"),
    "RoyalFlush":       ("同花顺",   "atk", "cards",    "终极扑克牌型"),
    "DemonDescent":     ("恶魔降临", "atk", "dark",     "召唤恶魔之力"),
    "EntropyJudgment":  ("熵裁决",   "atk", "dark",     "审判的终焉之光"),
    
    # Skill cards
    "SpiritAwakening":  ("灵识觉醒", "skl", "spirit",   "灵识扩张感知四周"),
    "SpiritGuard":      ("灵识守护", "skl", "spirit",   "灵识屏障护身"),
    "ForcedDeduction":  ("强制推理", "skl", "mind",     "推演未来可能"),
    "PuzzleTime":       ("谜题时间", "skl", "mind",     "解谜间隙积蓄能量"),
    "ScriptDeduction":  ("剧本推演", "skl", "mind",     "推演剧本中的可能性"),
    "BetterRepair":     ("精密修复", "skl", "tech",     "修复装备护甲"),
    "CarelessRepair":   ("粗心修复", "skl", "tech",     "快速但不完美的修复"),
    "DragonShield":     ("龙之盾",   "skl", "def",      "龙鳞般坚硬的护盾"),
    "LikeRain":         ("如雨",     "skl", "calm",     "如雨般倾泻的攻势"),
    "SpiderSilk":       ("蛛丝",     "skl", "dark",     "蛛丝缠绕束缚敌人"),
    "GoblinGas":        ("哥布林瓦斯","skl","toxic",    "释放剧毒气体"),
    "HatredEye":        ("憎恨之眼", "skl", "dark",     "以恶意削弱敌人"),
    "PeakPerformance":  ("巅峰状态", "skl", "body",     "激发身体极限"),
    "SCP500":           ("SCP-500",  "skl", "heal",     "万能灵药治愈一切"),
    "WangFirstAid":     ("王急救",   "skl", "heal",     "紧急医疗处理"),
    "WoodyDeal":        ("伍迪交易", "skl", "dark",     "与恶魔做交易"),
    "FearRatingGift":   ("恐惧评级礼物","skl","dark",  "恐怖评分带来的赠礼"),
    "EndlessGrenadeBox":("无尽手雷箱","skl","tech",     "取之不尽的手雷"),
    "PokerCashSpeed":   ("扑克兑现·速","skl","cards",  "兑现牌型获取速度"),
    "PokerCashSuppress":("扑克兑现·压制","skl","cards","兑现牌型压制敌人"),
    
    # Power cards
    "ColdBloodManiac":  ("冷血狂人", "pow", "mad",      "疯狂中保持冷静"),
    "MadDemon":         ("狂魔",     "pow", "mad",      "疯狂即是武器"),
    "SpiritBodyArt":    ("灵识体术", "pow", "spirit",   "灵识融入战斗本能"),
    "DerivatorContract":("衍生物契约","pow","dark",     "召唤扑克衍生物"),
    "Overload":         ("超载",     "pow", "tech",     "扑克牌超载输出"),
    "PlanTheWorld":     ("计划世界", "pow", "mind",     "预见未来的可能"),
    "OrderCollapse":    ("秩序崩坏", "pow", "dark",     "瓦解敌人秩序"),
    "BraveFearless":    ("无畏无惧", "pow", "body",     "受伤激发战意"),
    
    # Special
    "PokerCard":        ("扑克牌",   "atk", "cards",    "死亡扑克的基础牌"),
}

# Color schemes per card type
TYPE_COLORS = {
    "atk": (C_FIERY, C_BLOOD),   # (primary, secondary)
    "skl": (C_ICE, C_ACCENT),
    "pow": (C_GOLD, C_ACCENT),
}

# Theme backgrounds
THEME_BG = {
    "spirit":  lambda i,d,w,h: spirit_theme(i,d,w,h),
    "gun":     lambda i,d,w,h: gun_theme(i,d,w,h),
    "sniper":  lambda i,d,w,h: sniper_theme(i,d,w,h),
    "cards":   lambda i,d,w,h: card_theme(i,d,w,h),
    "mad":     lambda i,d,w,h: madness_theme(i,d,w,h),
    "dark":    lambda i,d,w,h: dark_theme(i,d,w,h),
    "throw":   lambda i,d,w,h: throw_theme(i,d,w,h),
    "kick":    lambda i,d,w,h: kick_theme(i,d,w,h),
    "tech":    lambda i,d,w,h: tech_theme(i,d,w,h),
    "calm":    lambda i,d,w,h: calm_theme(i,d,w,h),
    "script":  lambda i,d,w,h: script_theme(i,d,w,h),
    "mind":    lambda i,d,w,h: mind_theme(i,d,w,h),
    "def":     lambda i,d,w,h: defense_theme(i,d,w,h),
    "toxic":   lambda i,d,w,h: toxic_theme(i,d,w,h),
    "body":    lambda i,d,w,h: body_theme(i,d,w,h),
    "heal":    lambda i,d,w,h: heal_theme(i,d,w,h),
}

# ── Theme Functions (250x190) ──

def spirit_theme(img, draw, w, h):
    """Ethereal blue-white energy."""
    for y in range(h):
        for x in range(w):
            dist = math.sqrt((x-125)**2 + (y-95)**2)
            val = max(0, 1 - dist/180)
            r = int(20 + 40*val*math.sin(x*0.05+y*0.04))
            g = int(20 + 60*val)
            b = int(30 + 120*val)
            img.putpixel((x,y), (min(255,r), min(255,g), min(255,b)))
    # Energy tendrils
    for _ in range(30):
        sx, sy = random.randint(30,220), random.randint(30,160)
        for t in range(15):
            px = int(sx + t*3*math.cos(sy*0.1+t*0.3))
            py = int(sy + t*3*math.sin(sx*0.1+t*0.3))
            if 0<=px<w and 0<=py<h:
                draw.point((px,py), fill=C_ACCENT+(150-t*8,))

def gun_theme(img, draw, w, h):
    """Smoke and muzzle flash."""
    dark_bg(img)
    # Muzzle flash
    for y in range(40, 130):
        for x in range(140, 220):
            dist = math.sqrt((x-180)**2 + (y-85)**2)
            if dist < 35:
                a = max(0, 1-dist/35)
                r0,g0,b0 = img.getpixel((x,y))
                r = min(255, int(r0 + 200*a))
                g = min(255, int(g0 + 150*a))
                b = min(255, int(b0 + 50*a))
                img.putpixel((x,y),(r,g,b))
    # Gun silhouette
    for y in range(60, 130):
        for x in range(50, 140):
            if 70 < y < 120 and 60 < x < 130:
                r0,g0,b0 = img.getpixel((x,y))
                shade = max(0, r0-40)
                img.putpixel((x,y),(shade,shade,shade))

def sniper_theme(img, draw, w, h):
    """Cold blue sniper scope."""
    for y in range(h):
        for x in range(w):
            val = int(30 + 15*math.sin(x*0.03+y*0.05))
            img.putpixel((x,y),(val, val+10, val+25))
    # Scope crosshair
    draw.line([125, 30, 125, 160], fill=C_ICE+(80,), width=1)
    draw.line([30, 95, 220, 95], fill=C_ICE+(80,), width=1)
    draw.ellipse([85, 55, 165, 135], outline=C_ICE+(120,), width=2)
    draw.ellipse([105, 75, 145, 115], outline=C_WHITE+(80,), width=1)

def card_theme(img, draw, w, h):
    """Floating poker cards."""
    dark_bg(img)
    for _ in range(12):
        cx = random.randint(30, 220)
        cy = random.randint(20, 170)
        angle = random.uniform(-0.3, 0.3)
        cw, ch = 24, 34
        # Rotated card rect
        pts = []
        for dx, dy in [(-cw//2,-ch//2),(cw//2,-ch//2),(cw//2,ch//2),(-cw//2,ch//2)]:
            rx = cx + dx*math.cos(angle) - dy*math.sin(angle)
            ry = cy + dx*math.sin(angle) + dy*math.cos(angle)
            pts.append((rx, ry))
        color = random.choice([C_BLOOD, C_SHADOW, C_GOLD])
        draw.polygon(pts, fill=color+(150,))
        draw.polygon(pts, outline=C_WHITE+(100,), width=1)

def madness_theme(img, draw, w, h):
    """Chaotic swirls of magenta and black."""
    for y in range(h):
        for x in range(w):
            noise = math.sin(x*0.08) * math.cos(y*0.06) * math.sin((x+y)*0.03)
            val = int(40 + 80*(noise+1)/2)
            r = min(255, int(val*0.8 + 60*abs(math.sin(x*0.02))))
            g = int(val*0.2)
            b = min(255, int(val + 40))
            img.putpixel((x,y),(r,g,b))
    # Jagged lines
    for _ in range(8):
        sx = random.randint(0,w)
        sy = random.randint(0,h)
        for t in range(40):
            px = int(sx + t*2*math.cos(t*0.5))
            py = int(sy + t*2*math.sin(t*0.5))
            if 0<=px<w and 0<=py<h:
                draw.point((px,py), fill=C_MAD+(100,))

def dark_theme(img, draw, w, h):
    """Deep darkness with subtle red undertones."""
    for y in range(h):
        for x in range(w):
            r = int(25 + 10*math.sin(x*0.02+y*0.04))
            g = int(15)
            b = int(18 + 5*math.cos(x*0.03-y*0.05))
            img.putpixel((x,y),(r,g,b))
    # Red tendrils at edges
    for _ in range(20):
        sx = random.randint(0,w)
        sy = h-1 if random.random()>0.5 else 0
        for t in range(25):
            px = int(sx + t*math.cos(t*0.2))
            py = int(sy + (t*(1 if sy==0 else -1))*0.7)
            if 0<=px<w and 0<=py<h:
                draw.point((px,py), fill=C_BLOOD+(80-t*2,))

def throw_theme(img, draw, w, h):
    """Grenade arc."""
    dark_bg(img)
    # Arc trail
    for t in range(30):
        x = int(40 + t*6)
        y = int(140 - 100*math.sin(t*0.15))
        if 0<=x<w and 0<=y<h:
            draw.ellipse([x-3, y-3, x+3, y+3], fill=C_FIERY+(200-t*5,))
    # Impact burst
    for _ in range(30):
        angle = random.uniform(0, 2*math.pi)
        dist = random.uniform(5, 25)
        px = int(130 + dist*math.cos(angle))
        py = int(95 + dist*math.sin(angle))
        if 0<=px<w and 0<=py<h:
            draw.point((px,py), fill=C_FIERY+(180,))

def kick_theme(img, draw, w, h):
    """Dynamic motion lines."""
    dark_bg(img)
    # Motion streaks
    for i in range(15):
        sy = 40 + i*8
        for x in range(60, 180):
            alpha = int(100 * (1 - abs(x-120)/60))
            if alpha > 0:
                draw.point((x, sy), fill=C_WHITE+(alpha,))
    # Impact star at right
    cx, cy = 170, 90
    for angle in range(0, 360, 30):
        rad = math.radians(angle)
        for d in range(15):
            px = int(cx + d*math.cos(rad))
            py = int(cy + d*math.sin(rad))
            if 0<=px<w and 0<=py<h:
                draw.point((px,py), fill=C_FIERY+(200-d*8,))

def tech_theme(img, draw, w, h):
    """Circuit board patterns."""
    dark_bg(img)
    # Grid lines
    for i in range(0, w, 20):
        draw.line([i, 0, i, h], fill=C_ACCENT+(30,), width=1)
    for j in range(0, h, 20):
        draw.line([0, j, w, j], fill=C_ACCENT+(30,), width=1)
    # Glowing nodes
    for _ in range(10):
        nx, ny = random.randint(30,220), random.randint(30,160)
        for r in range(8, 0, -1):
            draw.ellipse([nx-r, ny-r, nx+r, ny+r], fill=C_GREEN+(15,))

def calm_theme(img, draw, w, h):
    """Serene blue-grey gradient with water-like ripples."""
    for y in range(h):
        for x in range(w):
            r = int(40 + 15*math.sin(x*0.02+y*0.03))
            g = int(50 + 20*math.sin(x*0.03+y*0.02))
            b = int(70 + 30*math.cos(x*0.01-y*0.04))
            img.putpixel((x,y),(r,g,b))
    # Horizontal ripple lines
    for i in range(6):
        dy = 30 + i*28
        alpha = 100 - i*10
        for x in range(20, 230):
            offset = int(8*math.sin(x*0.05 + i))
            py = dy + offset
            if 0 <= py < h:
                draw.point((x, py), fill=C_WHITE+(alpha,))

def script_theme(img, draw, w, h):
    """Ancient scroll/parchment feel."""
    for y in range(h):
        for x in range(w):
            r = int(50 + 20*math.sin(x*0.01+y*0.02))
            g = int(40 + 15*math.cos(x*0.02))
            b = int(25 + 10*math.sin(y*0.03))
            img.putpixel((x,y),(r,g,b))
    # Ink strokes
    for _ in range(8):
        sx = random.randint(20,230)
        for t in range(30):
            px = int(sx + t*0.5*math.cos(t*0.3))
            py = int(40 + t*3)
            if 0<=px<w and 0<=py<h:
                draw.point((px,py), fill=C_MID+(120,))
    # Quill pen silhouette
    for y in range(40, 120):
        for x in range(80, 100):
            if 0<=x<w and 0<=y<h:
                r0,g0,b0 = img.getpixel((x,y))
                img.putpixel((x,y),(max(0,r0-60),max(0,g0-60),max(0,b0-60)))

def mind_theme(img, draw, w, h):
    """Geometric brain-like patterns."""
    for y in range(h):
        for x in range(w):
            val = int(35 + 20*math.sin(x*0.05)*math.cos(y*0.04))
            img.putpixel((x,y),(val, val+5, val+20))
    # Neuron connections
    nodes = [(60,60),(120,40),(180,70),(90,120),(150,130)]
    for a in nodes:
        for b in nodes:
            if a < b:
                draw.line([a[0],a[1],b[0],b[1]], fill=C_ACCENT+(40,), width=1)
    for nx, ny in nodes:
        draw.ellipse([nx-4, ny-4, nx+4, ny+4], fill=C_GOLD+(180,))

def defense_theme(img, draw, w, h):
    """Hexagonal shield pattern."""
    dark_bg(img)
    cx, cy = 125, 95
    # Hexagonal layers
    for layer in range(5):
        r = 30 + layer*15
        pts = []
        for angle in range(0, 360, 60):
            rad = math.radians(angle)
            pts.append((cx + r*math.cos(rad), cy + r*math.sin(rad)))
        alpha = 200 - layer*30
        draw.polygon(pts, outline=C_ICE+(alpha,), width=2)

def toxic_theme(img, draw, w, h):
    """Green noxious gas clouds."""
    for y in range(h):
        for x in range(w):
            noise = math.sin(x*0.04)*math.cos(y*0.05)
            val = int(30 + 60*(noise+1)/2)
            img.putpixel((x,y),(int(val*0.3), val, int(val*0.3)))
    # Bubble clusters
    for _ in range(20):
        bx = random.randint(20,230)
        by = random.randint(20,170)
        for r in range(random.randint(3,10), 0, -1):
            draw.ellipse([bx-r,by-r,bx+r,by+r], fill=C_GREEN+(40,))

def body_theme(img, draw, w, h):
    """Warm orange-red body heat."""
    for y in range(h):
        for x in range(w):
            dist = math.sqrt((x-125)**2 + (y-95)**2)
            val = max(0, 1 - dist/150)
            r = int(30 + 100*val)
            g = int(15 + 40*val)
            b = int(10)
            img.putpixel((x,y),(r,g,b))
    # Muscle fiber lines
    for _ in range(10):
        sy = random.randint(30,160)
        for x in range(20, 230):
            offset = int(4*math.sin(x*0.08))
            py = sy + offset
            if 0<=py<h:
                draw.point((x,py), fill=C_FIERY+(60,))

def heal_theme(img, draw, w, h):
    """Soft green-white healing glow."""
    for y in range(h):
        for x in range(w):
            dist = math.sqrt((x-125)**2 + (y-95)**2)
            val = max(0, 1 - dist/140)
            r = int(25 + 60*val)
            g = int(30 + 120*val)
            b = int(30 + 60*val)
            img.putpixel((x,y),(r,g,b))
    # Cross symbol
    draw.rectangle([110, 60, 140, 130], fill=C_WHITE+(100,))
    draw.rectangle([85, 85, 165, 105], fill=C_WHITE+(100,))
    draw.rectangle([110, 60, 140, 130], outline=C_WHITE+(180,), width=1)
    draw.rectangle([85, 85, 165, 105], outline=C_WHITE+(180,), width=1)

def default_theme(img, draw, w, h):
    """Generic dark theme."""
    dark_bg(img)
    draw_corner_ornaments(draw, w, h, C_MID, 15)

def generate_card_art():
    """250x190 card illustrations."""
    for card_name, (label, card_type, theme, desc) in CARD_DEFS.items():
        img = Image.new('RGB', (250, 190))
        draw = ImageDraw.Draw(img)
        
        # Apply theme background
        theme_func = THEME_BG.get(theme, default_theme)
        theme_func(img, draw, 250, 190)
        
        # Card type indicator bar at bottom
        colors = TYPE_COLORS.get(card_type, (C_ACCENT, C_MID))
        for y in range(170, 190):
            t = (y - 170) / 20.0
            r = int(colors[0][0]*t + colors[1][0]*(1-t))
            g = int(colors[0][1]*t + colors[1][1]*(1-t))
            b = int(colors[0][2]*t + colors[1][2]*(1-t))
            draw.line([0, y, 250, y], fill=(r, g, b))
        
        draw_border(draw, 250, 190, colors[0], 3)
        
        # Card name
        font_name = get_font_bold(14)
        draw.text((125, 178), label, fill=C_WHITE+(220,), font=font_name, anchor="mm")
        
        # Description ghost text
        if len(desc) > 0:
            font_desc = get_font(9)
            draw.text((125, 165), desc, fill=C_WHITE+(90,), font=font_desc, anchor="mm")
        
        path = os.path.join(BASE, "cards", card_name + ".png")
        img.save(path, "PNG")
    print(f"  Generated {len(CARD_DEFS)} card images")

# ═══════════════════════════════════════════
# UI ELEMENTS
# ═══════════════════════════════════════════

def generate_ui():
    """Energy orb and card orb images."""
    ui_dir = os.path.join(BASE, "ui")
    
    # Card orb (small round icon)
    orb = Image.new('RGBA', (64, 64), (0,0,0,0))
    draw = ImageDraw.Draw(orb)
    draw.ellipse([4, 4, 60, 60], fill=C_DARK+(220,))
    draw.ellipse([4, 4, 60, 60], outline=C_ACCENT+(200,), width=2)
    font = get_font_bold(18)
    draw.text((32, 33), "封", fill=C_GOLD+(255,), font=font, anchor="mm")
    orb.save(os.path.join(ui_dir, "card_orb.png"), "PNG")
    print("  UI card_orb -> " + os.path.join(ui_dir, "card_orb.png"))
    
    # Small orb
    sorb = Image.new('RGBA', (32, 32), (0,0,0,0))
    sdraw = ImageDraw.Draw(sorb)
    sdraw.ellipse([2, 2, 30, 30], fill=C_DARK+(220,))
    sdraw.ellipse([2, 2, 30, 30], outline=C_ACCENT+(200,), width=1)
    sorb.save(os.path.join(ui_dir, "small_orb.png"), "PNG")
    print("  UI small_orb -> " + os.path.join(ui_dir, "small_orb.png"))
    
    # Energy orb layers
    for layer in range(0, 8):
        name = f"energy_orb_layer{layer}.png" if layer > 0 else "energy_orb.png"
        eorb = Image.new('RGBA', (128, 128), (0,0,0,0))
        edraw = ImageDraw.Draw(eorb)
        
        if layer == 0:
            # Main orb
            edraw.ellipse([8, 8, 120, 120], fill=C_DARK+(220,))
            edraw.ellipse([8, 8, 120, 120], outline=C_ACCENT+(200,), width=2)
        elif layer <= 4:
            # Energy fill rings
            r = 56 - (layer-1)*12
            edraw.ellipse([64-r, 64-r, 64+r, 64+r], outline=C_ACCENT+(180-layer*30,), width=3)
        elif layer <= 6:
            # Glow layers
            r = 20 + (layer-5)*15
            edraw.ellipse([64-r, 64-r, 64+r, 64+r], outline=C_GOLD+(40,), width=2)
        else:
            # Outer glow
            edraw.ellipse([4, 4, 124, 124], outline=C_ACCENT+(20,), width=4)
        
        eorb.save(os.path.join(ui_dir, name), "PNG")
        print(f"  UI {name} -> {os.path.join(ui_dir, name)}")
    
    # VFX
    vfx = Image.new('RGBA', (128, 128), (0,0,0,0))
    vdraw = ImageDraw.Draw(vfx)
    for i in range(8):
        angle = i * math.pi/4
        ex = int(64 + 40*math.cos(angle))
        ey = int(64 + 40*math.sin(angle))
        vdraw.ellipse([ex-4, ey-4, ex+4, ey+4], fill=C_GOLD+(150,))
    os.makedirs(ui_dir, exist_ok=True)
    vfx.save(os.path.join(ui_dir, "energy_orb_vfx.png"), "PNG")
    print(f"  UI energy_orb_vfx -> {os.path.join(ui_dir, 'energy_orb_vfx.png')}")
    
    # Character orb vfx
    cvfx = Image.new('RGBA', (128, 128), (0,0,0,0))
    cvdraw = ImageDraw.Draw(cvfx)
    for i in range(6):
        angle = i * math.pi/3
        ex = int(96 + 30*math.cos(angle))
        ey = int(96 + 30*math.sin(angle))
        cvdraw.ellipse([ex-3, ey-3, ex+3, ey+3], fill=C_ACCENT+(120,))
    cvfx.save(os.path.join(BASE, "character", "energy_orb_vfx.png"), "PNG")
    print(f"  Character orb vfx -> {os.path.join(BASE, 'character', 'energy_orb_vfx.png')}")

# ═══════════════════════════════════════════
# MAIN
# ═══════════════════════════════════════════

if __name__ == "__main__":
    print("=" * 50)
    print("  FengBujueMod Art Generator")
    print("=" * 50)
    
    print("\n[1/5] Character Portrait and UI...")
    generate_portrait()
    generate_character_ui()
    
    print("\n[2/5] Relic Art...")
    generate_relics()
    
    print("\n[3/5] Power Icons...")
    generate_power_icons()
    
    print("\n[4/5] Card Art...")
    generate_card_art()
    
    print("\n[5/5] UI Elements...")
    generate_ui()
    
    print("\n" + "=" * 50)
    print("  All art assets generated successfully!")
    print("=" * 50)