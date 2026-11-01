import os
import boto3
import requests
from botocore.exceptions import NoCredentialsError

# ==============================================================================
# CONFIGURATION
# ==============================================================================
# AWS S3 Configuration
S3_BUCKET_NAME = "YOUR_S3_BUCKET_NAME"
S3_REGION = "YOUR_S3_REGION"
AWS_ACCESS_KEY = "YOUR_AWS_ACCESS_KEY"
AWS_SECRET_KEY = "YOUR_AWS_SECRET_KEY"

# Supabase Database Connection Details (PostgreSQL REST Endpoint API via requests)
SUPABASE_URL = "YOUR_SUPABASE_PROJECT_URL"  # e.g., https://xyz.supabase.co
SUPABASE_KEY = "YOUR_SUPABASE_ANON_OR_SERVICE_KEY"

# Base Directory where local files are stored
BASE_DIR = r"D:\Native_Development\Music_App\app\src\main\java\com\example\music_app\Telegram Desktop"

# ==============================================================================
# SONGS METADATA SPECIFICATION
# ==============================================================================
SONGS_METADATA = [
    # Top-level directory files
    {
        "filename": "Pritam - Shayad.mp3",
        "subdir": "",
        "title": "Shayad",
        "artist": "Pritam",
        "album": "Love Aaj Kal",
        "movie": "Love Aaj Kal",
        "singers": ["Arijit Singh"],
        "composers": ["Pritam"],
        "image_url": "https://is1-ssl.mzstatic.com/image/thumb/Music114/v4/4e/7a/1f/4e7a1f28-6a56-42d4-9d10-8b1b22e70e9b/886448305741.jpg/600x600bf.png",
        "duration_text": "4:03"
    },
    {
        "filename": "Ae Dil Hai Mushkil.mp3",
        "subdir": "",
        "title": "Ae Dil Hai Mushkil",
        "artist": "Pritam",
        "album": "Ae Dil Hai Mushkil",
        "movie": "Ae Dil Hai Mushkil",
        "singers": ["Arijit Singh"],
        "composers": ["Pritam"],
        "image_url": "https://upload.wikimedia.org/wikipedia/en/5/5e/Ae_Dil_Hai_Mushkil_Soundtrack_Cover.jpg",
        "duration_text": "4:29"
    },
    {
        "filename": "Tame Impala - Loser.mp3",
        "subdir": "",
        "title": "Loser",
        "artist": "Tame Impala",
        "album": "Deadbeat",
        "movie": "Spider-Man: Brand New Day",
        "singers": ["Tame Impala", "Kevin Parker"],
        "composers": ["Kevin Parker"],
        "image_url": "https://upload.wikimedia.org/wikipedia/en/thumb/4/4e/Tame_Impala_-_Loser.png/220px-Tame_Impala_-_Loser.png",
        "duration_text": "3:45"
    },
    {
        "filename": "Arijit Singh - Saware.mp3",
        "subdir": "",
        "title": "Saware",
        "artist": "Arijit Singh",
        "album": "Phantom",
        "movie": "Phantom",
        "singers": ["Arijit Singh"],
        "composers": ["Pritam"],
        "image_url": "https://c.saavncdn.com/970/Phantom-Hindi-2015-500x500.jpg",
        "duration_text": "5:20"
    },
    {
        "filename": "Arijit Singh - Zaalima.mp3",
        "subdir": "",
        "title": "Zaalima",
        "artist": "Arijit Singh",
        "album": "Raees",
        "movie": "Raees",
        "singers": ["Arijit Singh", "Harshdeep Kaur"],
        "composers": ["JAM8", "Pritam"],
        "image_url": "https://upload.wikimedia.org/wikipedia/en/2/2b/Zaalima_Official_Song_Cover.jpg",
        "duration_text": "4:59"
    },

    # Dhurandhar Directory Files
    {
        "filename": "Dhurandhar TitleTrack.m4a",
        "subdir": "Dhurandhar",
        "title": "Dhurandhar Title Track",
        "artist": "Shashwat Sachdev",
        "album": "Dhurandhar",
        "movie": "Dhurandhar",
        "singers": ["Hanumankind", "Jasmine Sandlas", "Sudhir Yaduvanshi", "Shashwat Sachdev"],
        "composers": ["Shashwat Sachdev", "Charanjit Ahuja"],
        "image_url": "https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg",
        "duration_text": "3:15"
    },
    {
        "filename": "Ez-Ez.m4a",
        "subdir": "Dhurandhar",
        "title": "Ez-Ez",
        "artist": "Shashwat Sachdev",
        "album": "Dhurandhar",
        "movie": "Dhurandhar",
        "singers": ["Diljit Dosanjh", "Hanumankind", "Shashwat Sachdev"],
        "composers": ["Shashwat Sachdev", "Raj Ranjodh"],
        "image_url": "https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg",
        "duration_text": "2:50"
    },
    {
        "filename": "Ramba Ho.m4a",
        "subdir": "Dhurandhar",
        "title": "Ramba Ho",
        "artist": "Shashwat Sachdev",
        "album": "Dhurandhar",
        "movie": "Dhurandhar",
        "singers": ["Madhubanti Bagchi", "Shashwat Sachdev"],
        "composers": ["Shashwat Sachdev", "Bappi Lahiri"],
        "image_url": "https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg",
        "duration_text": "3:40"
    },
    {
        "filename": "Shararat.m4a",
        "subdir": "Dhurandhar",
        "title": "Shararat",
        "artist": "Shashwat Sachdev",
        "album": "Dhurandhar",
        "movie": "Dhurandhar",
        "singers": ["Shashwat Sachdev", "Madhubanti Bagchi", "Jasmine Sandlas"],
        "composers": ["Shashwat Sachdev"],
        "image_url": "https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg",
        "duration_text": "3:05"
    },
    {
        "filename": "Gehra Hua.m4a",
        "subdir": "Dhurandhar",
        "title": "Gehra Hua",
        "artist": "Shashwat Sachdev",
        "album": "Dhurandhar",
        "movie": "Dhurandhar",
        "singers": ["Arijit Singh", "Armaan Khan", "Shashwat Sachdev"],
        "composers": ["Shashwat Sachdev"],
        "image_url": "https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg",
        "duration_text": "4:12"
    },
    {
        "filename": "Naal Nachna.m4a",
        "subdir": "Dhurandhar",
        "title": "Naal Nachna",
        "artist": "Shashwat Sachdev",
        "album": "Dhurandhar",
        "movie": "Dhurandhar",
        "singers": ["Afsana Khan", "Reble", "Shashwat Sachdev"],
        "composers": ["Shashwat Sachdev"],
        "image_url": "https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg",
        "duration_text": "3:22"
    },
    {
        "filename": "Lutt Le Gaya.m4a",
        "subdir": "Dhurandhar",
        "title": "Lutt Le Gaya",
        "artist": "Shashwat Sachdev",
        "album": "Dhurandhar",
        "movie": "Dhurandhar",
        "singers": ["Simran Choudhary", "Shashwat Sachdev"],
        "composers": ["Shashwat Sachdev"],
        "image_url": "https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg",
        "duration_text": "2:58"
    },
    {
        "filename": "Move - Yeh Ishq Ishq.m4a",
        "subdir": "Dhurandhar",
        "title": "Move - Yeh Ishq Ishq",
        "artist": "Shashwat Sachdev",
        "album": "Dhurandhar",
        "movie": "Dhurandhar",
        "singers": ["Sonu Nigam", "Reble", "Shashwat Sachdev"],
        "composers": ["Shashwat Sachdev", "Roshan"],
        "image_url": "https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg",
        "duration_text": "3:55"
    },
    {
        "filename": "Ishq Jalakar - Karvaan.m4a",
        "subdir": "Dhurandhar",
        "title": "Ishq Jalakar - Karvaan",
        "artist": "Shashwat Sachdev",
        "album": "Dhurandhar",
        "movie": "Dhurandhar",
        "singers": ["Shahzad Ali", "Subhadeep Das Chowdhury", "Armaan Khan", "Shashwat Sachdev"],
        "composers": ["Shashwat Sachdev", "Roshan"],
        "image_url": "https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg",
        "duration_text": "4:30"
    },
    {
        "filename": "Run Down The City - Monica.m4a",
        "subdir": "Dhurandhar",
        "title": "Run Down The City - Monica",
        "artist": "Shashwat Sachdev",
        "album": "Dhurandhar",
        "movie": "Dhurandhar",
        "singers": ["Reble", "Shashwat Sachdev", "Asha Bhosle", "R.D. Burman"],
        "composers": ["Shashwat Sachdev", "R.D. Burman"],
        "image_url": "https://www.impawards.com/intl/india/2025/posters/dhurandhar_ver2_xlg.jpg",
        "duration_text": "3:02"
    },

    # Dhurandhar The Revenge Directory Files
    {
        "filename": "Vaari_Jaavan_From_Dhurandhar_The_Revenge_Feat_Reble_Sha.m4a",
        "subdir": "Dhurandhar The Revenge",
        "title": "Vaari Jaavan",
        "artist": "Shashwat Sachdev",
        "album": "Dhurandhar The Revenge",
        "movie": "Dhurandhar The Revenge",
        "singers": ["Reble", "Shashwat Sachdev"],
        "composers": ["Shashwat Sachdev"],
        "image_url": "https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg",
        "duration_text": "3:24"
    },
    {
        "filename": "Wild_Ride_From_Dhurandhar_The_Revenge_Feat_Ellisar_Shas.m4a",
        "subdir": "Dhurandhar The Revenge",
        "title": "Wild Ride",
        "artist": "Shashwat Sachdev",
        "album": "Dhurandhar The Revenge",
        "movie": "Dhurandhar The Revenge",
        "singers": ["Ellisar", "Shashwat Sachdev"],
        "composers": ["Shashwat Sachdev"],
        "image_url": "https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg",
        "duration_text": "2:48"
    },
    {
        "filename": "Rang_De_Lal_Oye_Oye_From_Dhurandhar_The_Revenge_Shashwat.m4a",
        "subdir": "Dhurandhar The Revenge",
        "title": "Rang De Lal Oye Oye",
        "artist": "Shashwat Sachdev",
        "album": "Dhurandhar The Revenge",
        "movie": "Dhurandhar The Revenge",
        "singers": ["Shashwat Sachdev"],
        "composers": ["Shashwat Sachdev"],
        "image_url": "https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg",
        "duration_text": "3:10"
    },
    {
        "filename": "Hum_Pyaar_Karne_Wale_From_Dhurandhar_The_Revenge_Shashwat.m4a",
        "subdir": "Dhurandhar The Revenge",
        "title": "Hum Pyaar Karne Wale",
        "artist": "Shashwat Sachdev",
        "album": "Dhurandhar The Revenge",
        "movie": "Dhurandhar The Revenge",
        "singers": ["Shashwat Sachdev"],
        "composers": ["Shashwat Sachdev"],
        "image_url": "https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg",
        "duration_text": "4:05"
    },
    {
        "filename": "Dhurandhar_The_Revenge_Aari_Shashwat_Sachdev_Bombay_Rockers.m4a",
        "subdir": "Dhurandhar The Revenge",
        "title": "Aari",
        "artist": "Shashwat Sachdev",
        "album": "Dhurandhar The Revenge",
        "movie": "Dhurandhar The Revenge",
        "singers": ["Bombay Rockers", "Shashwat Sachdev"],
        "composers": ["Shashwat Sachdev"],
        "image_url": "https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg",
        "duration_text": "3:01"
    },
    {
        "filename": "Destiny_Mann_Atkeya_Shashwat_Sachdev_Token_Vaibhav_Gupta_Sha.m4a",
        "subdir": "Dhurandhar The Revenge",
        "title": "Destiny Mann Atkeya",
        "artist": "Shashwat Sachdev",
        "album": "Dhurandhar The Revenge",
        "movie": "Dhurandhar The Revenge",
        "singers": ["Token", "Vaibhav Gupta", "Shashwat Sachdev"],
        "composers": ["Shashwat Sachdev"],
        "image_url": "https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg",
        "duration_text": "3:40"
    },
    {
        "filename": "Jaan_Se_Guzarte_Hain_Shashwat_Sachdev_Khan_Saab_Irshad_Kamil_N.m4a",
        "subdir": "Dhurandhar The Revenge",
        "title": "Jaan Se Guzarte Hain",
        "artist": "Shashwat Sachdev",
        "album": "Dhurandhar The Revenge",
        "movie": "Dhurandhar The Revenge",
        "singers": ["Khan Saab", "Shashwat Sachdev"],
        "composers": ["Shashwat Sachdev"],
        "image_url": "https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg",
        "duration_text": "4:15"
    },
    {
        "filename": "11376997_63da_4b83_8aff_1a1f6e471e27Phir_Se_From_Dhurandhar_The_.m4a",
        "subdir": "Dhurandhar The Revenge",
        "title": "Phir Se",
        "artist": "Shashwat Sachdev",
        "album": "Dhurandhar The Revenge",
        "movie": "Dhurandhar The Revenge",
        "singers": ["Shashwat Sachdev"],
        "composers": ["Shashwat Sachdev"],
        "image_url": "https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg",
        "duration_text": "3:32"
    },
    {
        "filename": "9c8dfe1d_47d0_4178_90c3_cefdd7c5d626Aakhri_Ishq_From_Dhurandhar_.m4a",
        "subdir": "Dhurandhar The Revenge",
        "title": "Aakhri Ishq",
        "artist": "Shashwat Sachdev",
        "album": "Dhurandhar The Revenge",
        "movie": "Dhurandhar The Revenge",
        "singers": ["Shashwat Sachdev"],
        "composers": ["Shashwat Sachdev"],
        "image_url": "https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg",
        "duration_text": "3:50"
    }
]

# ==============================================================================
# MAIN CORE EXECUTOR SCRIPT
# ==============================================================================
def upload_to_s3(local_path, s3_key):
    s3 = boto3.client(
        's3',
        region_name=S3_REGION,
        aws_access_key_id=AWS_ACCESS_KEY,
        aws_secret_access_key=AWS_SECRET_KEY
    )
    try:
        print(f"Uploading {local_path} to S3 bucket {S3_BUCKET_NAME} as key '{s3_key}'...")
        s3.upload_file(local_path, S3_BUCKET_NAME, s3_key)
        # Construct public S3 URL
        s3_url = f"https://{S3_BUCKET_NAME}.s3.{S3_REGION}.amazonaws.com/{s3_key}"
        return s3_url
    except FileNotFoundError:
        print(f"Error: The local file {local_path} was not found.")
        return None
    except NoCredentialsError:
        print("Error: AWS credentials are missing or invalid.")
        return None
    except Exception as e:
        print(f"Error uploading to S3: {e}")
        return None

def insert_song_to_supabase(song_data):
    # Supabase Postgrest REST endpoint URL for tables
    url = f"{SUPABASE_URL}/rest/v1/songs"

    headers = {
        "apikey": SUPABASE_KEY,
        "Authorization": f"Bearer {SUPABASE_KEY}",
        "Content-Type": "application/json",
        "Prefer": "return=representation"
    }

    try:
        response = requests.post(url, headers=headers, json=song_data)
        if response.status_code in [200, 201]:
            print(f"Successfully inserted record into Supabase for: {song_data['title']}")
            return True
        else:
            print(f"Failed to insert record into Supabase: {response.status_code} - {response.text}")
            return False
    except Exception as e:
        print(f"Error connecting to Supabase: {e}")
        return False

def main():
    print("Starting Bulk Song Mass Upload Script...")

    success_count = 0
    for item in SONGS_METADATA:
        # Construct exact path to local audio file
        if item["subdir"]:
            local_file_path = os.path.join(BASE_DIR, item["subdir"], item["filename"])
            s3_key_name = f"songs/{item['subdir']}/{item['filename']}"
        else:
            local_file_path = os.path.join(BASE_DIR, item["filename"])
            s3_key_name = f"songs/{item['filename']}"

        if not os.path.exists(local_file_path):
            print(f"Warning: Skipping file because it doesn't exist locally: {local_file_path}")
            continue

        # 1. Upload the audio file to AWS S3 Bucket
        audio_url = upload_to_s3(local_file_path, s3_key_name)

        if not audio_url:
            print(f"Failed to upload audio file to S3. Skipping entry: {item['title']}")
            continue

        # 2. Prepare exact record mapping matching your Supabase Schema definitions
        payload = {
            "title": item["title"],
            "artist": item["artist"],
            "album": item["album"],
            "movie": item["movie"],
            "image_url": item["image_url"],
            "audio_url": audio_url,
            "singers": item["singers"],
            "composers": item["composers"],
            "duration_text": item["duration_text"]
        }

        # 3. Post data to public.songs table in Supabase via REST API
        if insert_song_to_supabase(payload):
            success_count += 1

    print(f"\nMass Upload Completed! Successfully processed and inserted {success_count} songs.")

if __name__ == "__main__":
    # Make sure to run 'pip install boto3 requests' before executing this script
    main()
