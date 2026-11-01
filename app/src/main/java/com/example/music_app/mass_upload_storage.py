"""
=============================================================================
SUPABASE STORAGE MASS UPLOAD SCRIPT
Project: ikanmqwdjvttowsxomkl
Bucket:  media
Folder:  Telegram Desktop
=============================================================================
Requirements:
    pip install requests

To run:
    python mass_upload_storage.py
=============================================================================
"""

import os
import sys
import mimetypes
import urllib.parse
import requests

# ---------------------------------------------------------------------------
# SUPABASE CONFIGURATION
# ---------------------------------------------------------------------------
SUPABASE_URL = "https://ikanmqwdjvttowsxomkl.supabase.co"
SUPABASE_KEY = "sb_publishable_ckP26LgD2Dq41YD8wpYyFQ_IpagtCOo"
SUPABASE_BUCKET = "media"

# Local folder containing audio files
SCRIPT_DIR = os.path.dirname(os.path.abspath(__file__))
BASE_AUDIO_DIR = os.path.join(SCRIPT_DIR, "Telegram Desktop")


def get_mime_type(file_path: str) -> str:
    """Determine MIME type for audio files."""
    ext = os.path.splitext(file_path)[1].lower()
    if ext == ".mp3":
        return "audio/mpeg"
    elif ext in [".m4a", ".mp4", ".aac"]:
        return "audio/mp4"
    elif ext == ".wav":
        return "audio/wav"
    elif ext == ".flac":
        return "audio/flac"
    elif ext == ".ogg":
        return "audio/ogg"
    mime, _ = mimetypes.guess_type(file_path)
    return mime or "application/octet-stream"


def upload_to_supabase(file_path: str, remote_path: str) -> str:
    """Uploads a single audio file to Supabase Storage bucket 'media'."""
    mime_type = get_mime_type(file_path)
    
    # URL-encode path for REST endpoint if needed
    encoded_remote_path = urllib.parse.quote(remote_path.replace("\\", "/"))
    endpoint_url = f"{SUPABASE_URL}/storage/v1/object/{SUPABASE_BUCKET}/{encoded_remote_path}"
    
    headers = {
        "apikey": SUPABASE_KEY,
        "Authorization": f"Bearer {SUPABASE_KEY}",
        "Content-Type": mime_type,
        "x-upsert": "true"  # Overwrite if file already exists
    }

    with open(file_path, "rb") as f:
        file_bytes = f.read()

    response = requests.post(endpoint_url, headers=headers, data=file_bytes)

    if response.status_code in [200, 201]:
        # Formulate public download URL
        public_url = f"{SUPABASE_URL}/storage/v1/object/public/{SUPABASE_BUCKET}/{encoded_remote_path}"
        return public_url
    else:
        raise RuntimeError(f"HTTP {response.status_code}: {response.text}")


def main():
    if not os.path.exists(BASE_AUDIO_DIR):
        print(f"[!] Directory not found: {BASE_AUDIO_DIR}")
        sys.exit(1)

    # Collect all audio files in Telegram Desktop & subfolders
    audio_files = []
    for root, _, files in os.walk(BASE_AUDIO_DIR):
        for f in files:
            if f.lower().endswith((".mp3", ".m4a", ".wav", ".flac", ".ogg", ".aac")):
                full_path = os.path.join(root, f)
                rel_path = os.path.relpath(full_path, BASE_AUDIO_DIR).replace("\\", "/")
                audio_files.append((full_path, rel_path))

    total = len(audio_files)
    print(f"============================================================")
    print(f" SUPABASE STORAGE BULK UPLOAD")
    print(f" Target Bucket: {SUPABASE_BUCKET}")
    print(f" Files Found  : {total}")
    print(f"============================================================\n")

    results = []
    for idx, (local_path, remote_path) in enumerate(audio_files, 1):
        file_size_mb = os.path.getsize(local_path) / (1024 * 1024)
        print(f"[{idx}/{total}] Uploading: {remote_path} ({file_size_mb:.2f} MB)...", end=" ", flush=True)
        
        try:
            public_url = upload_to_supabase(local_path, remote_path)
            print("OK")
            print(f"    -> {public_url}")
            results.append({"file": remote_path, "url": public_url, "status": "SUCCESS"})
        except Exception as e:
            print("FAILED")
            print(f"    Error: {e}")
            results.append({"file": remote_path, "error": str(e), "status": "FAILED"})

    # Summary
    success_count = sum(1 for r in results if r["status"] == "SUCCESS")
    print(f"\n============================================================")
    print(f" UPLOAD COMPLETED: {success_count}/{total} files uploaded.")
    print(f"============================================================")


if __name__ == "__main__":
    main()
