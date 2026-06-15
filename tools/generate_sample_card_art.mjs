import { mkdir, writeFile } from "node:fs/promises";
import path from "node:path";

const apiKey = process.env.OPENAI_API_KEY;
if (!apiKey) {
  throw new Error("OPENAI_API_KEY is not set.");
}

const outputPath = path.resolve(
  "output",
  "card_art_samples",
  "PokerCard_sample_source.png",
);

const prompt = `Use case: stylized-concept
Asset type: Slay the Spire custom card art, source artwork for 250x190 crop
Primary request: 扑克牌*，黑色扑克牌从指尖飞出，牌面映出冷静眼神与红色轨迹
Style/medium: dark sci-fi mystery illustration, Thriller Paradise game-card mood
Composition/framing: close-up action composition, flying black-red playing cards, strong silhouette, subject readable at small card size
Lighting/mood: high contrast, cold blue shadows with red energy trails, tense and uncanny
Constraints: no text, no watermark, no card frame, no UI, no logo, no letters or numbers on cards`;

const body = {
  model: "gpt-image-2",
  prompt,
  size: "1024x1024",
  quality: "low",
  output_format: "png",
};

const retryableStatuses = new Set([408, 409, 429, 500, 502, 503, 504]);
let lastError = null;

for (let attempt = 1; attempt <= 12; attempt += 1) {
  console.log(`Attempt ${attempt} / 12`);
  const controller = new AbortController();
  const timeout = setTimeout(() => controller.abort(), 120000);
  try {
    const response = await fetch("https://api.openai.com/v1/images/generations", {
      method: "POST",
      headers: {
        Authorization: `Bearer ${apiKey}`,
        "Content-Type": "application/json",
      },
      body: JSON.stringify(body),
      signal: controller.signal,
    });

    const text = await response.text();
    if (!response.ok) {
      const message = `HTTP ${response.status}: ${text.slice(0, 500)}`;
      if (!retryableStatuses.has(response.status)) {
        throw new Error(message);
      }
      lastError = new Error(message);
    } else {
      const payload = JSON.parse(text);
      const image = payload.data?.[0]?.b64_json;
      if (!image) {
        throw new Error("Image response did not contain data[0].b64_json.");
      }
      await mkdir(path.dirname(outputPath), { recursive: true });
      await writeFile(outputPath, Buffer.from(image, "base64"));
      console.log(outputPath);
      process.exit(0);
    }
  } catch (error) {
    lastError = error;
    if (
      error.message.includes("HTTP 400") ||
      error.message.includes("HTTP 401") ||
      error.message.includes("HTTP 403")
    ) {
      throw error;
    }
  } finally {
    clearTimeout(timeout);
  }

  const delayMs = Math.min(30000, 2500 * attempt);
  await new Promise((resolve) => setTimeout(resolve, delayMs));
}

throw lastError ?? new Error("Image generation failed.");
