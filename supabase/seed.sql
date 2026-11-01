-- ==============================================================================
-- Supabase CLI Local Seed Data for songs & storage.objects
-- ==============================================================================

-- 1. Ensure the 'songs' storage bucket exists in the local emulator instance
INSERT INTO storage.buckets (id, name, public, allowed_mime_types, file_size_limit)
VALUES (
    'songs',
    'songs',
    true,
    ARRAY['audio/mpeg', 'audio/mp4', 'audio/x-m4a']::text[],
    52428800
)
ON CONFLICT (id) DO NOTHING;

-- 2. Populate the public.songs table with complete metadata and local emulator URLs
INSERT INTO public.songs (title, artist, album, movie, image_url, audio_url, singers, composers, duration_text)
VALUES
    -- Root tracks
    (
        'Shayad',
        'Pritam',
        'Love Aaj Kal',
        'Love Aaj Kal',
        'https://is1-ssl.mzstatic.com/image/thumb/Music114/v4/4e/7a/1f/4e7a1f28-6a56-42d4-9d10-8b1b22e70e9b/886448305741.jpg/600x600bf.png',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Pritam%20-%20Shayad.mp3',
        ARRAY['Arijit Singh'],
        ARRAY['Pritam'],
        '4:03'
    ),
    (
        'Ae Dil Hai Mushkil',
        'Pritam',
        'Ae Dil Hai Mushkil',
        'Ae Dil Hai Mushkil',
        'https://upload.wikimedia.org/wikipedia/en/5/5e/Ae_Dil_Hai_Mushkil_Soundtrack_Cover.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Ae%20Dil%20Hai%20Mushkil.mp3',
        ARRAY['Arijit Singh'],
        ARRAY['Pritam'],
        '4:29'
    ),
    (
        'Loser',
        'Tame Impala',
        'Deadbeat',
        'Spider-Man: Brand New Day',
        'https://upload.wikimedia.org/wikipedia/en/thumb/4/4e/Tame_Impala_-_Loser.png/220px-Tame_Impala_-_Loser.png',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Tame%20Impala%20-%20Loser.mp3',
        ARRAY['Tame Impala', 'Kevin Parker'],
        ARRAY['Kevin Parker'],
        '3:45'
    ),
    (
        'Saware',
        'Arijit Singh',
        'Phantom',
        'Phantom',
        'https://c.saavncdn.com/970/Phantom-Hindi-2015-500x500.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Arijit%20Singh%20-%20Saware.mp3',
        ARRAY['Arijit Singh'],
        ARRAY['Pritam'],
        '5:20'
    ),
    (
        'Zaalima',
        'Arijit Singh',
        'Raees',
        'Raees',
        'https://upload.wikimedia.org/wikipedia/en/2/2b/Zaalima_Official_Song_Cover.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Arijit%20Singh%20-%20Zaalima.mp3',
        ARRAY['Arijit Singh', 'Harshdeep Kaur'],
        ARRAY['JAM8', 'Pritam'],
        '4:59'
    ),

    -- Dhurandhar folder tracks
    (
        'Dhurandhar Title Track',
        'Shashwat Sachdev',
        'Dhurandhar',
        'Dhurandhar',
        'https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Dhurandhar/Dhurandhar%20TitleTrack.m4a',
        ARRAY['Hanumankind', 'Jasmine Sandlas', 'Sudhir Yaduvanshi', 'Shashwat Sachdev'],
        ARRAY['Shashwat Sachdev', 'Charanjit Ahuja'],
        '3:15'
    ),
    (
        'Ez-Ez',
        'Shashwat Sachdev',
        'Dhurandhar',
        'Dhurandhar',
        'https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Dhurandhar/Ez-Ez.m4a',
        ARRAY['Diljit Dosanjh', 'Hanumankind', 'Shashwat Sachdev'],
        ARRAY['Shashwat Sachdev', 'Raj Ranjodh'],
        '2:50'
    ),
    (
        'Ramba Ho',
        'Shashwat Sachdev',
        'Dhurandhar',
        'Dhurandhar',
        'https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Dhurandhar/Ramba%20Ho.m4a',
        ARRAY['Madhubanti Bagchi', 'Shashwat Sachdev'],
        ARRAY['Shashwat Sachdev', 'Bappi Lahiri'],
        '3:40'
    ),
    (
        'Shararat',
        'Shashwat Sachdev',
        'Dhurandhar',
        'Dhurandhar',
        'https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Dhurandhar/Shararat.m4a',
        ARRAY['Shashwat Sachdev', 'Madhubanti Bagchi', 'Jasmine Sandlas'],
        ARRAY['Shashwat Sachdev'],
        '3:05'
    ),
    (
        'Gehra Hua',
        'Shashwat Sachdev',
        'Dhurandhar',
        'Dhurandhar',
        'https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Dhurandhar/Gehra%20Hua.m4a',
        ARRAY['Arijit Singh', 'Armaan Khan', 'Shashwat Sachdev'],
        ARRAY['Shashwat Sachdev'],
        '4:12'
    ),
    (
        'Naal Nachna',
        'Shashwat Sachdev',
        'Dhurandhar',
        'Dhurandhar',
        'https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Dhurandhar/Naal%20Nachna.m4a',
        ARRAY['Afsana Khan', 'Reble', 'Shashwat Sachdev'],
        ARRAY['Shashwat Sachdev'],
        '3:22'
    ),
    (
        'Lutt Le Gaya',
        'Shashwat Sachdev',
        'Dhurandhar',
        'Dhurandhar',
        'https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Dhurandhar/Lutt%20Le%20Gaya.m4a',
        ARRAY['Simran Choudhary', 'Shashwat Sachdev'],
        ARRAY['Shashwat Sachdev'],
        '2:58'
    ),
    (
        'Move - Yeh Ishq Ishq',
        'Shashwat Sachdev',
        'Dhurandhar',
        'Dhurandhar',
        'https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Dhurandhar/Move%20-%20Yeh%20Ishq%20Ishq.m4a',
        ARRAY['Sonu Nigam', 'Reble', 'Shashwat Sachdev'],
        ARRAY['Shashwat Sachdev', 'Roshan'],
        '3:55'
    ),
    (
        'Ishq Jalakar - Karvaan',
        'Shashwat Sachdev',
        'Dhurandhar',
        'Dhurandhar',
        'https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Dhurandhar/Ishq%20Jalakar%20-%20Karvaan.m4a',
        ARRAY['Shahzad Ali', 'Subhadeep Das Chowdhury', 'Armaan Khan', 'Shashwat Sachdev'],
        ARRAY['Shashwat Sachdev', 'Roshan'],
        '4:30'
    ),
    (
        'Run Down The City - Monica',
        'Shashwat Sachdev',
        'Dhurandhar',
        'Dhurandhar',
        'https://www.impawards.com/intl/india/2025/posters/dhurandhar_ver2_xlg.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Dhurandhar/Run%20Down%20The%20City%20-%20Monica.m4a',
        ARRAY['Reble', 'Shashwat Sachdev', 'Asha Bhosle', 'R.D. Burman'],
        ARRAY['Shashwat Sachdev', 'R.D. Burman'],
        '3:02'
    ),

    -- Dhurandhar The Revenge tracks
    (
        'Vaari Jaavan',
        'Shashwat Sachdev',
        'Dhurandhar The Revenge',
        'Dhurandhar The Revenge',
        'https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Dhurandhar%20The%20Revenge/Vaari_Jaavan_From_Dhurandhar_The_Revenge_Feat_Reble_Sha.m4a',
        ARRAY['Reble', 'Shashwat Sachdev'],
        ARRAY['Shashwat Sachdev'],
        '3:24'
    ),
    (
        'Wild Ride',
        'Shashwat Sachdev',
        'Dhurandhar The Revenge',
        'Dhurandhar The Revenge',
        'https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Dhurandhar%20The%20Revenge/Wild_Ride_From_Dhurandhar_The_Revenge_Feat_Ellisar_Shas.m4a',
        ARRAY['Ellisar', 'Shashwat Sachdev'],
        ARRAY['Shashwat Sachdev'],
        '2:48'
    ),
    (
        'Rang De Lal Oye Oye',
        'Shashwat Sachdev',
        'Dhurandhar The Revenge',
        'Dhurandhar The Revenge',
        'https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Dhurandhar%20The%20Revenge/Rang_De_Lal_Oye_Oye_From_Dhurandhar_The_Revenge_Shashwat.m4a',
        ARRAY['Shashwat Sachdev'],
        ARRAY['Shashwat Sachdev'],
        '3:10'
    ),
    (
        'Hum Pyaar Karne Wale',
        'Shashwat Sachdev',
        'Dhurandhar The Revenge',
        'Dhurandhar The Revenge',
        'https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Dhurandhar%20The%20Revenge/Hum_Pyaar_Karne_Wale_From_Dhurandhar_The_Revenge_Shashwat.m4a',
        ARRAY['Shashwat Sachdev'],
        ARRAY['Shashwat Sachdev'],
        '4:05'
    ),
    (
        'Aari',
        'Shashwat Sachdev',
        'Dhurandhar The Revenge',
        'Dhurandhar The Revenge',
        'https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Dhurandhar%20The%20Revenge/Dhurandhar_The_Revenge_Aari_Shashwat_Sachdev_Bombay_Rockers.m4a',
        ARRAY['Bombay Rockers', 'Shashwat Sachdev'],
        ARRAY['Shashwat Sachdev'],
        '3:01'
    ),
    (
        'Destiny Mann Atkeya',
        'Shashwat Sachdev',
        'Dhurandhar The Revenge',
        'Dhurandhar The Revenge',
        'https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Dhurandhar%20The%20Revenge/Destiny_Mann_Atkeya_Shashwat_Sachdev_Token_Vaibhav_Gupta_Sha.m4a',
        ARRAY['Token', 'Vaibhav Gupta', 'Shashwat Sachdev'],
        ARRAY['Shashwat Sachdev'],
        '3:40'
    ),
    (
        'Jaan Se Guzarte Hain',
        'Shashwat Sachdev',
        'Dhurandhar The Revenge',
        'Dhurandhar The Revenge',
        'https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Dhurandhar%20The%20Revenge/Jaan_Se_Guzarte_Hain_Shashwat_Sachdev_Khan_Saab_Irshad_Kamil_N.m4a',
        ARRAY['Khan Saab', 'Shashwat Sachdev'],
        ARRAY['Shashwat Sachdev'],
        '4:15'
    ),
    (
        'Phir Se',
        'Shashwat Sachdev',
        'Dhurandhar The Revenge',
        'Dhurandhar The Revenge',
        'https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Dhurandhar%20The%20Revenge/11376997_63da_4b83_8aff_1a1f6e471e27Phir_Se_From_Dhurandhar_The_.m4a',
        ARRAY['Shashwat Sachdev'],
        ARRAY['Shashwat Sachdev'],
        '3:32'
    ),
    (
        'Aakhri Ishq',
        'Shashwat Sachdev',
        'Dhurandhar The Revenge',
        'Dhurandhar The Revenge',
        'https://i.ytimg.com/vi/bX7j-N1vX9M/maxresdefault.jpg',
        'http://127.0.0.1:54321/storage/v1/object/public/songs/Dhurandhar%20The%20Revenge/9c8dfe1d_47d0_4178_90c3_cefdd7c5d626Aakhri_Ishq_From_Dhurandhar_.m4a',
        ARRAY['Shashwat Sachdev'],
        ARRAY['Shashwat Sachdev'],
        '3:50'
    )
ON CONFLICT DO NOTHING;
