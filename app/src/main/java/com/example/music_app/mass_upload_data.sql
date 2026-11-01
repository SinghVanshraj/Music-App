-- ==============================================================================
-- SUPABASE MASS UPLOAD SQL SCRIPT
-- Project: ikanmqwdjvttowsxomkl
-- Bucket: media
-- Description: Inserts all Singers, Composers, Music, Media (Audio & Image URLs),
--              and Junction mappings (music_singers, music_composers).
-- ==============================================================================

BEGIN;

-- ------------------------------------------------------------------------------
-- 1. INSERT SINGERS
-- ------------------------------------------------------------------------------
INSERT INTO public.singers (id, name, about, image_url)
VALUES
    ('a0000001-0000-0000-0000-000000000001', 'Arijit Singh', 'Celebrated Indian playback singer and music programmer, recipient of two National Film Awards and seven Filmfare Awards.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/c/c5/Arijit_Singh_at_Filmfare_Awards.jpg/800px-Arijit_Singh_at_Filmfare_Awards.jpg'),
    ('a0000001-0000-0000-0000-000000000002', 'Harshdeep Kaur', 'Renowned Indian playback singer popular for soulful Sufi, devotional, and romantic Bollywood tracks.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/f/fa/Harshdeep_Kaur_at_the_57th_Idea_Filmfare_Awards.jpg/800px-Harshdeep_Kaur_at_the_57th_Idea_Filmfare_Awards.jpg'),
    ('a0000001-0000-0000-0000-000000000003', 'Tame Impala', 'Australian psychedelic music project led by multi-instrumentalist, singer, and songwriter Kevin Parker.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/9/91/Tame_Impala_-_Primavera_Sound_2019_01_%28cropped%29.jpg/800px-Tame_Impala_-_Primavera_Sound_2019_01_%28cropped%29.jpg'),
    ('a0000001-0000-0000-0000-000000000004', 'Hanumankind', 'Indian rapper and songwriter known for his explosive lyricism and international viral hit Big Dawgs.', 'https://i.scdn.co/image/ab6761610000e5eb4e410b0e5d0e2e21bca961c0'),
    ('a0000001-0000-0000-0000-000000000005', 'Jasmine Sandlas', 'Indian-American playback singer, television personality, and songwriter celebrated for high-energy Punjabi and Hindi hits.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/e/e0/Jasmine_Sandlas.jpg/800px-Jasmine_Sandlas.jpg'),
    ('a0000001-0000-0000-0000-000000000006', 'Sudhir Yaduvanshi', 'Dynamic Indian singer known for powerhouse folk-rock vocals and high-octane soundtrack tracks.', 'https://i.scdn.co/image/ab6761610000e5ebc1f01dc117ef6c13eb221160'),
    ('a0000001-0000-0000-0000-000000000007', 'Charanjit Ahuja', 'Legendary Punjabi music director and composer who revolutionized modern Punjabi folk and pop music.', 'https://i.scdn.co/image/ab6761610000e5ebff29e1c2d6174a72d169c9b5'),
    ('a0000001-0000-0000-0000-000000000008', 'Diljit Dosanjh', 'Global Punjabi icon, singer, actor, and producer known for energetic bhangra, contemporary pop, and historic arena tours.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/1/1a/Diljit_Dosanjh_in_2019.jpg/800px-Diljit_Dosanjh_in_2019.jpg'),
    ('a0000001-0000-0000-0000-000000000009', 'Armaan Khan', 'Indian classical and playback vocalist recognized for soulful melodic renditions in Hindi cinema.', 'https://i.scdn.co/image/ab6761610000e5eb98f8045610ec1f21dbfc7a3b'),
    ('a0000001-0000-0000-0000-000000000010', 'Shahzad Ali', 'Acclaimed Sufi and classical singer known for expressive vocal range and traditional qawwali mastery.', 'https://i.scdn.co/image/ab6761610000e5ebdf4ba7e44a7e28bc02a24d55'),
    ('a0000001-0000-0000-0000-000000000011', 'Subhadeep Das Chowdhury', 'Indian classical singer and playback vocalist praised for intricate classical taans and emotion.', 'https://i.scdn.co/image/ab6761610000e5eb56e873ecb8b3d68375e24cbe'),
    ('a0000001-0000-0000-0000-000000000012', 'Simran Chaudhary', 'Contemporary Indian singer and songwriter known for vibrant folk-fusion and indie pop tracks.', 'https://i.scdn.co/image/ab6761610000e5ebdf4a2e582e0e4b85c276f571'),
    ('a0000001-0000-0000-0000-000000000013', 'Sonu Nigam', 'Legendary Indian playback singer and music director with an illustrious career spanning thousands of iconic songs.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/c/cc/Sonu_Nigam_in_2016.jpg/800px-Sonu_Nigam_in_2016.jpg'),
    ('a0000001-0000-0000-0000-000000000014', 'Reble', 'Fierce Indian rapper and lyricist known for fast-flowing cadence, punchy rhymes, and cutting edge hip-hop style.', 'https://i.scdn.co/image/ab6761610000e5ebd74ef81c8b3506c1ec02a0a2'),
    ('a0000001-0000-0000-0000-000000000015', 'Afsana Khan', 'Powerhouse Punjabi singer known for chart-topping vocal anthems like Titliaan and Joda.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/2/22/Afsana_Khan.jpg/800px-Afsana_Khan.jpg'),
    ('a0000001-0000-0000-0000-000000000016', 'Madhubanti Bagchi', 'Indian classical and Bollywood playback vocalist acclaimed for deep resonant timbre and versatile range.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/3/3a/Madhubanti_Bagchi.jpg/800px-Madhubanti_Bagchi.jpg'),
    ('a0000001-0000-0000-0000-000000000017', 'Jubin Nautiyal', 'Leading Indian playback singer known for emotive romantic ballads, devotional tracks, and global hits.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/9/91/Jubin_Nautiyal_at_an_event_in_2019.jpg/800px-Jubin_Nautiyal_at_an_event_in_2019.jpg'),
    ('a0000001-0000-0000-0000-000000000018', 'Token', 'Fast-paced American rapper and lyricist acclaimed for intense technical flow and viral freestyle videos.', 'https://i.scdn.co/image/ab6761610000e5eb38fa5ce85f4ba6274b0f2095'),
    ('a0000001-0000-0000-0000-000000000019', 'Vaibhav Gupta', 'Indian playback singer and reality singing champion celebrated for energetic stage presence and vocal power.', 'https://i.scdn.co/image/ab6761610000e5ebfe984ec2cb8d0b2f56d01eb3'),
    ('a0000001-0000-0000-0000-000000000020', 'Bombay Rockers', 'Indo-Danish band blending bhangra, R&B, and rap, famous worldwide for their evergreen hit Ari Ari.', 'https://i.scdn.co/image/ab6761610000e5eb54a2a11b714b62db4aef5a1f'),
    ('a0000001-0000-0000-0000-000000000021', 'Anuradha Paudwal', 'Padma Shri awardee and iconic playback singer whose melodious voice shaped the golden 80s & 90s era of Bollywood.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/6/6f/Anuradha_Paudwal_in_2017.jpg/800px-Anuradha_Paudwal_in_2017.jpg'),
    ('a0000001-0000-0000-0000-000000000022', 'Udit Narayan', 'Legendary playback singer with four National Awards and hundreds of evergreen romantic Bollywood hits.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/d/d3/Udit_Narayan_at_the_54th_Filmfare_Awards.jpg/800px-Udit_Narayan_at_the_54th_Filmfare_Awards.jpg'),
    ('a0000001-0000-0000-0000-000000000023', 'Qveen Herby', 'American singer and rapper renowned for sharp rhymes, trap instrumentation, and energetic delivery.', 'https://i.scdn.co/image/ab6761610000e5eb1d2db4bc5bc4cb03e4ee4da5'),
    ('a0000001-0000-0000-0000-000000000024', 'Khan Saab', 'Soulful Punjabi and Sufi vocalist known for heart-touching classical romantic numbers and ghazals.', 'https://i.scdn.co/image/ab6761610000e5ebd12e7bb0efc8f381cbbfaea1'),
    ('a0000001-0000-0000-0000-000000000025', 'Nusrat Fateh Ali Khan', 'The Shahenshah-e-Qawwali, revered globally as one of the greatest vocalists and Sufi masters in music history.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/6/61/Nusrat_Fateh_Ali_Khan_in_1987.jpg/800px-Nusrat_Fateh_Ali_Khan_in_1987.jpg'),
    ('a0000001-0000-0000-0000-000000000026', 'Amit Kumar', 'Celebrated Indian playback singer and actor, son of legendary Kishore Kumar, famous for infectious energy.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/0/00/Amit_Kumar_in_2016.jpg/800px-Amit_Kumar_in_2016.jpg'),
    ('a0000001-0000-0000-0000-000000000027', 'Sapna Mukherjee', 'Bollywood playback singer winner of Filmfare Award, famed for iconic hits including Tirchi Topiwale.', 'https://i.scdn.co/image/ab6761610000e5ebd13a695e927c3ec1209b5550'),
    ('a0000001-0000-0000-0000-000000000028', 'Jyoti Nooran', 'High-energy Sufi and Bollywood playback singer of Nooran Sisters fame, acclaimed for Patakha Guddi and Tung Tung.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/9/90/Nooran_Sisters.jpg/800px-Nooran_Sisters.jpg'),
    ('a0000001-0000-0000-0000-000000000029', 'Ellisar', 'Contemporary indie artist and lyricist known for distinct vocals and alternative electronic collaborations.', 'https://images.unsplash.com/photo-1511671782779-c97d3d27a1d4?w=800')
ON CONFLICT (id) DO UPDATE SET
    name = EXCLUDED.name,
    about = EXCLUDED.about,
    image_url = EXCLUDED.image_url;


-- ------------------------------------------------------------------------------
-- 2. INSERT COMPOSERS
-- ------------------------------------------------------------------------------
INSERT INTO public.composers (id, name, about, image_url)
VALUES
    ('c0000001-0000-0000-0000-000000000001', 'Pritam', 'Pritam Chakraborty is one of Bollywoods most versatile and acclaimed music composers and record producers.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/9/9c/Pritam_Chakraborty_at_the_54th_Filmfare_Awards.jpg/800px-Pritam_Chakraborty_at_the_54th_Filmfare_Awards.jpg'),
    ('c0000001-0000-0000-0000-000000000002', 'Ram Sampath', 'Innovative Indian composer and music producer known for eclectic, genre-blending film soundtracks and commercials.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/3/3f/Ram_Sampath_in_2013.jpg/800px-Ram_Sampath_in_2013.jpg'),
    ('c0000001-0000-0000-0000-000000000003', 'Kevin Parker', 'Multi-instrumentalist, record producer, and sonic visionary behind psych-rock powerhouse Tame Impala.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/9/91/Tame_Impala_-_Primavera_Sound_2019_01_%28cropped%29.jpg/800px-Tame_Impala_-_Primavera_Sound_2019_01_%28cropped%29.jpg'),
    ('c0000001-0000-0000-0000-000000000004', 'Shashwat Sachdev', 'National Film Award-winning music director and producer acclaimed for Uri: The Surgical Strike, Dhurandhar, and cutting-edge fusion scores.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/0/0a/Shashwat_Sachdev.jpg/800px-Shashwat_Sachdev.jpg'),
    ('c0000001-0000-0000-0000-000000000005', 'Roshan', 'Legendary golden-era composer whose timeless qawwalis and classical melodies remain musical milestones in Indian cinema.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/1/1a/Roshan_%28music_director%29.jpg/800px-Roshan_%28music_director%29.jpg'),
    ('c0000001-0000-0000-0000-000000000006', 'Bappi Lahiri', 'The Disco King of India who revolutionized Indian cinema soundtracks with electronic synthesizers and disco beats.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/6/6d/Bappi_Lahiri_in_2014.jpg/800px-Bappi_Lahiri_in_2014.jpg'),
    ('c0000001-0000-0000-0000-000000000007', 'Anand-Milind', 'Iconic composer duo brothers who ruled the 1990s Bollywood music landscape with countless superhit romantic albums.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/8/8e/Anand-Milind.jpg/800px-Anand-Milind.jpg'),
    ('c0000001-0000-0000-0000-000000000008', 'Kalyanji-Anandji', 'Revered music director duo whose orchestral innovation and folk melodies created immortal Bollywood classics.', 'https://upload.wikimedia.org/wikipedia/commons/thumb/a/ad/Kalyanji-Anandji.jpg/800px-Kalyanji-Anandji.jpg'),
    ('c0000001-0000-0000-0000-000000000009', 'JAM8', 'Music platform and composer collective founded by Pritam, nurturing fresh composing and songwriting talents across Indian cinema.', 'https://i.scdn.co/image/ab6761610000e5ebb72db15ad0aa8e38d7bb957b')
ON CONFLICT (id) DO UPDATE SET
    name = EXCLUDED.name,
    about = EXCLUDED.about,
    image_url = EXCLUDED.image_url;


-- ------------------------------------------------------------------------------
-- 3. INSERT MUSIC (SONGS)
-- ------------------------------------------------------------------------------
INSERT INTO public.music (id, name, movie, genre)
VALUES
    ('b0000001-0000-0000-0000-000000000001', 'Ae Dil Hai Mushkil (Title Track)', 'Ae Dil Hai Mushkil', 'Bollywood Romantic'),
    ('b0000001-0000-0000-0000-000000000002', 'Saware', 'Phantom', 'Bollywood Soul'),
    ('b0000001-0000-0000-0000-000000000003', 'Zaalima', 'Raees', 'Romantic Duet'),
    ('b0000001-0000-0000-0000-000000000004', 'Shayad', 'Love Aaj Kal', 'Bollywood Romantic'),
    ('b0000001-0000-0000-0000-000000000005', 'Loser', 'Loser', 'Psychedelic Indie'),
    ('b0000001-0000-0000-0000-000000000006', 'Dhurandhar (Title Track)', 'Dhurandhar', 'Hip-Hop Soundtrack'),
    ('b0000001-0000-0000-0000-000000000007', 'Ez-Ez', 'Dhurandhar', 'Punjabi Hip-Hop'),
    ('b0000001-0000-0000-0000-000000000008', 'Gehra Hua', 'Dhurandhar', 'Emotional Melody'),
    ('b0000001-0000-0000-0000-000000000009', 'Ishq Jalakar - Karvaan', 'Dhurandhar', 'Sufi Fusion'),
    ('b0000001-0000-0000-0000-000000000010', 'Lutt Le Gaya', 'Dhurandhar', 'Folk Fusion'),
    ('b0000001-0000-0000-0000-000000000011', 'Move - Yeh Ishq Ishq', 'Dhurandhar', 'Qawwali Hip-Hop'),
    ('b0000001-0000-0000-0000-000000000012', 'Naal Nachna', 'Dhurandhar', 'Punjabi Dance'),
    ('b0000001-0000-0000-0000-000000000013', 'Ramba Ho', 'Dhurandhar', 'Retro Disco Dance'),
    ('b0000001-0000-0000-0000-000000000014', 'Run Down The City - Monica', 'Dhurandhar', 'Rap Urban'),
    ('b0000001-0000-0000-0000-000000000015', 'Shararat', 'Dhurandhar', 'Bollywood Dance'),
    ('b0000001-0000-0000-0000-000000000016', 'Phir Se', 'Dhurandhar The Revenge', 'Romantic Ballad'),
    ('b0000001-0000-0000-0000-000000000017', 'Aakhri Ishq', 'Dhurandhar The Revenge', 'Emotional Soul'),
    ('b0000001-0000-0000-0000-000000000018', 'Destiny - Mann Atkeya', 'Dhurandhar The Revenge', 'Classical Hip-Hop Fusion'),
    ('b0000001-0000-0000-0000-000000000019', 'Dhurandhar The Revenge - Aari Aari', 'Dhurandhar The Revenge', 'Bhangra Rap'),
    ('b0000001-0000-0000-0000-000000000020', 'Hum Pyaar Karne Wale', 'Dhurandhar The Revenge', '90s Romantic Duet'),
    ('b0000001-0000-0000-0000-000000000021', 'Jaan Se Guzarte Hain', 'Dhurandhar The Revenge', 'Sufi Classical'),
    ('b0000001-0000-0000-0000-000000000022', 'Rang De Lal (Oye Oye)', 'Dhurandhar The Revenge', 'Retro Dance Remix'),
    ('b0000001-0000-0000-0000-000000000023', 'Vaari Jaavan', 'Dhurandhar The Revenge', 'Punjabi Folk Rap'),
    ('b0000001-0000-0000-0000-000000000024', 'Wild Ride', 'Dhurandhar The Revenge', 'Electronic Soundtrack')
ON CONFLICT (id) DO UPDATE SET
    name = EXCLUDED.name,
    movie = EXCLUDED.movie,
    genre = EXCLUDED.genre;


-- ------------------------------------------------------------------------------
-- 4. INSERT MEDIA (AUDIO & HIGH-RES COVER IMAGE URLS)
-- ------------------------------------------------------------------------------
INSERT INTO public.media (id, music_id, audio_url, image_url)
VALUES
    ('e0000001-0000-0000-0000-000000000001', 'b0000001-0000-0000-0000-000000000001', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Ae%20Dil%20Hai%20Mushkil.mp3', 'https://is1-ssl.mzstatic.com/image/thumb/Music221/v4/bc/6e/4d/bc6e4d0c-adec-b431-7b60-16f5689f9664/886446201597.jpg/1000x1000bb.jpg'),
    ('e0000001-0000-0000-0000-000000000002', 'b0000001-0000-0000-0000-000000000002', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Arijit%20Singh%20-%20Saware.mp3', 'https://is1-ssl.mzstatic.com/image/thumb/Music114/v4/37/25/cb/3725cb72-772e-a30b-129e-78248d277295/8902894357265_cover.jpg/1000x1000bb.jpg'),
    ('e0000001-0000-0000-0000-000000000003', 'b0000001-0000-0000-0000-000000000003', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Arijit%20Singh%20-%20Zaalima.mp3', 'https://is1-ssl.mzstatic.com/image/thumb/Music221/v4/1c/f2/3f/1cf23fe8-700b-f3ee-a6f5-5db99c40beb5/840780181069.png/1000x1000bb.jpg'),
    ('e0000001-0000-0000-0000-000000000004', 'b0000001-0000-0000-0000-000000000004', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Pritam%20-%20Shayad.mp3', 'https://is1-ssl.mzstatic.com/image/thumb/Music221/v4/4d/7c/9e/4d7c9e55-4ed7-ee60-83c8-49bc452227b3/886448257929.jpg/1000x1000bb.jpg'),
    ('e0000001-0000-0000-0000-000000000005', 'b0000001-0000-0000-0000-000000000005', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Tame%20Impala%20-%20Loser.mp3', 'https://is1-ssl.mzstatic.com/image/thumb/Music221/v4/57/6f/a2/576fa272-91c5-658d-9d05-88d9787c0f1d/196873662978.jpg/1000x1000bb.jpg'),
    ('e0000001-0000-0000-0000-000000000006', 'b0000001-0000-0000-0000-000000000006', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Dhurandhar/Dhurandhar%20TitleTrack.m4a', 'https://img.youtube.com/vi/pRzS9QLvgZk/maxresdefault.jpg'),
    ('e0000001-0000-0000-0000-000000000007', 'b0000001-0000-0000-0000-000000000007', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Dhurandhar/Ez-Ez.m4a', 'https://img.youtube.com/vi/Ftj9aWLZmpw/maxresdefault.jpg'),
    ('e0000001-0000-0000-0000-000000000008', 'b0000001-0000-0000-0000-000000000008', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Dhurandhar/Gehra%20Hua.m4a', 'https://is1-ssl.mzstatic.com/image/thumb/Music221/v4/74/b6/95/74b69546-42ce-b146-de43-2e66807234ec/199806576946.jpg/1000x1000bb.jpg'),
    ('e0000001-0000-0000-0000-000000000009', 'b0000001-0000-0000-0000-000000000009', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Dhurandhar/Ishq%20Jalakar%20-%20Karvaan.m4a', 'https://img.youtube.com/vi/plqIksy6HEg/maxresdefault.jpg'),
    ('e0000001-0000-0000-0000-000000000010', 'b0000001-0000-0000-0000-000000000010', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Dhurandhar/Lutt%20Le%20Gaya.m4a', 'https://img.youtube.com/vi/84Lc9SYzGSM/maxresdefault.jpg'),
    ('e0000001-0000-0000-0000-000000000011', 'b0000001-0000-0000-0000-000000000011', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Dhurandhar/Move%20-%20Yeh%20Ishq%20Ishq.m4a', 'https://img.youtube.com/vi/1YFDhbSScNk/maxresdefault.jpg'),
    ('e0000001-0000-0000-0000-000000000012', 'b0000001-0000-0000-0000-000000000012', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Dhurandhar/Naal%20Nachna.m4a', 'https://img.youtube.com/vi/P4UnrmPFPA4/maxresdefault.jpg'),
    ('e0000001-0000-0000-0000-000000000013', 'b0000001-0000-0000-0000-000000000013', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Dhurandhar/Ramba%20Ho.m4a', 'https://img.youtube.com/vi/IfJel-as0cg/maxresdefault.jpg'),
    ('e0000001-0000-0000-0000-000000000014', 'b0000001-0000-0000-0000-000000000014', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Dhurandhar/Run%20Down%20The%20City%20-%20Monica.m4a', 'https://img.youtube.com/vi/IGtIUhNprbk/maxresdefault.jpg'),
    ('e0000001-0000-0000-0000-000000000015', 'b0000001-0000-0000-0000-000000000015', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Dhurandhar/Shararat.m4a', 'https://img.youtube.com/vi/Gayw5AQvWcQ/maxresdefault.jpg'),
    ('e0000001-0000-0000-0000-000000000016', 'b0000001-0000-0000-0000-000000000016', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Dhurandhar%20The%20Revenge/11376997_63da_4b83_8aff_1a1f6e471e27Phir_Se_From_Dhurandhar_The_.m4a', 'https://img.youtube.com/vi/K7oVZub2KmM/maxresdefault.jpg'),
    ('e0000001-0000-0000-0000-000000000017', 'b0000001-0000-0000-0000-000000000017', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Dhurandhar%20The%20Revenge/9c8dfe1d_47d0_4178_90c3_cefdd7c5d626Aakhri_Ishq_From_Dhurandhar_.m4a', 'https://img.youtube.com/vi/BS8il9QTp6c/maxresdefault.jpg'),
    ('e0000001-0000-0000-0000-000000000018', 'b0000001-0000-0000-0000-000000000018', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Dhurandhar%20The%20Revenge/Destiny_Mann_Atkeya_Shashwat_Sachdev_Token_Vaibhav_Gupta_Sha.m4a', 'https://img.youtube.com/vi/qoVARB96kuM/maxresdefault.jpg'),
    ('e0000001-0000-0000-0000-000000000019', 'b0000001-0000-0000-0000-000000000019', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Dhurandhar%20The%20Revenge/Dhurandhar_The_Revenge_Aari_Shashwat_Sachdev_Bombay_Rockers.m4a', 'https://img.youtube.com/vi/f0i95p5l67Y/maxresdefault.jpg'),
    ('e0000001-0000-0000-0000-000000000020', 'b0000001-0000-0000-0000-000000000020', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Dhurandhar%20The%20Revenge/Hum_Pyaar_Karne_Wale_From_Dhurandhar_The_Revenge_Shashwat.m4a', 'https://img.youtube.com/vi/WOrvX3cZj4I/maxresdefault.jpg'),
    ('e0000001-0000-0000-0000-000000000021', 'b0000001-0000-0000-0000-000000000021', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Dhurandhar%20The%20Revenge/Jaan_Se_Guzarte_Hain_Shashwat_Sachdev_Khan_Saab_Irshad_Kamil_N.m4a', 'https://img.youtube.com/vi/iICM37_na2U/maxresdefault.jpg'),
    ('e0000001-0000-0000-0000-000000000022', 'b0000001-0000-0000-0000-000000000022', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Dhurandhar%20The%20Revenge/Rang_De_Lal_Oye_Oye_From_Dhurandhar_The_Revenge_Shashwat.m4a', 'https://img.youtube.com/vi/gw1z1d4QpWs/maxresdefault.jpg'),
    ('e0000001-0000-0000-0000-000000000023', 'b0000001-0000-0000-0000-000000000023', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Dhurandhar%20The%20Revenge/Vaari_Jaavan_From_Dhurandhar_The_Revenge_Feat_Reble_Sha.m4a', 'https://img.youtube.com/vi/BuQgRwVJglY/maxresdefault.jpg'),
    ('e0000001-0000-0000-0000-000000000024', 'b0000001-0000-0000-0000-000000000024', 'https://ikanmqwdjvttowsxomkl.supabase.co/storage/v1/object/public/media/Dhurandhar%20The%20Revenge/Wild_Ride_From_Dhurandhar_The_Revenge_Feat_Ellisar_Shas.m4a', 'https://img.youtube.com/vi/N0CsVUst5Ug/maxresdefault.jpg')
ON CONFLICT (id) DO UPDATE SET
    music_id = EXCLUDED.music_id,
    audio_url = EXCLUDED.audio_url,
    image_url = EXCLUDED.image_url;


-- ------------------------------------------------------------------------------
-- 5. INSERT MUSIC_SINGERS (JUNCTION MAPPINGS)
-- ------------------------------------------------------------------------------
INSERT INTO public.music_singers (music_id, singer_id)
VALUES
    -- Ae Dil Hai Mushkil -> Arijit Singh
    ('b0000001-0000-0000-0000-000000000001', 'a0000001-0000-0000-0000-000000000001'),
    -- Saware -> Arijit Singh
    ('b0000001-0000-0000-0000-000000000002', 'a0000001-0000-0000-0000-000000000001'),
    -- Zaalima -> Arijit Singh, Harshdeep Kaur
    ('b0000001-0000-0000-0000-000000000003', 'a0000001-0000-0000-0000-000000000001'),
    ('b0000001-0000-0000-0000-000000000003', 'a0000001-0000-0000-0000-000000000002'),
    -- Shayad -> Arijit Singh
    ('b0000001-0000-0000-0000-000000000004', 'a0000001-0000-0000-0000-000000000001'),
    -- Loser -> Tame Impala
    ('b0000001-0000-0000-0000-000000000005', 'a0000001-0000-0000-0000-000000000003'),
    -- Dhurandhar Title Track -> Hanumankind, Jasmine Sandlas, Sudhir Yaduvanshi, Charanjit Ahuja
    ('b0000001-0000-0000-0000-000000000006', 'a0000001-0000-0000-0000-000000000004'),
    ('b0000001-0000-0000-0000-000000000006', 'a0000001-0000-0000-0000-000000000005'),
    ('b0000001-0000-0000-0000-000000000006', 'a0000001-0000-0000-0000-000000000006'),
    ('b0000001-0000-0000-0000-000000000006', 'a0000001-0000-0000-0000-000000000007'),
    -- Ez-Ez -> Diljit Dosanjh, Hanumankind
    ('b0000001-0000-0000-0000-000000000007', 'a0000001-0000-0000-0000-000000000008'),
    ('b0000001-0000-0000-0000-000000000007', 'a0000001-0000-0000-0000-000000000004'),
    -- Gehra Hua -> Arijit Singh, Armaan Khan
    ('b0000001-0000-0000-0000-000000000008', 'a0000001-0000-0000-0000-000000000001'),
    ('b0000001-0000-0000-0000-000000000008', 'a0000001-0000-0000-0000-000000000009'),
    -- Ishq Jalakar - Karvaan -> Shahzad Ali, Subhadeep Das Chowdhury, Armaan Khan
    ('b0000001-0000-0000-0000-000000000009', 'a0000001-0000-0000-0000-000000000010'),
    ('b0000001-0000-0000-0000-000000000009', 'a0000001-0000-0000-0000-000000000011'),
    ('b0000001-0000-0000-0000-000000000009', 'a0000001-0000-0000-0000-000000000009'),
    -- Lutt Le Gaya -> Simran Chaudhary
    ('b0000001-0000-0000-0000-000000000010', 'a0000001-0000-0000-0000-000000000012'),
    -- Move - Yeh Ishq Ishq -> Sonu Nigam, Reble
    ('b0000001-0000-0000-0000-000000000011', 'a0000001-0000-0000-0000-000000000013'),
    ('b0000001-0000-0000-0000-000000000011', 'a0000001-0000-0000-0000-000000000014'),
    -- Naal Nachna -> Afsana Khan, Reble
    ('b0000001-0000-0000-0000-000000000012', 'a0000001-0000-0000-0000-000000000015'),
    ('b0000001-0000-0000-0000-000000000012', 'a0000001-0000-0000-0000-000000000014'),
    -- Ramba Ho -> Madhubanti Bagchi
    ('b0000001-0000-0000-0000-000000000013', 'a0000001-0000-0000-0000-000000000016'),
    -- Run Down The City - Monica -> Reble
    ('b0000001-0000-0000-0000-000000000014', 'a0000001-0000-0000-0000-000000000014'),
    -- Shararat -> Madhubanti Bagchi, Jasmine Sandlas
    ('b0000001-0000-0000-0000-000000000015', 'a0000001-0000-0000-0000-000000000016'),
    ('b0000001-0000-0000-0000-000000000015', 'a0000001-0000-0000-0000-000000000005'),
    -- Phir Se -> Arijit Singh
    ('b0000001-0000-0000-0000-000000000016', 'a0000001-0000-0000-0000-000000000001'),
    -- Aakhri Ishq -> Jubin Nautiyal
    ('b0000001-0000-0000-0000-000000000017', 'a0000001-0000-0000-0000-000000000017'),
    -- Destiny - Mann Atkeya -> Token, Vaibhav Gupta, Shahzad Ali
    ('b0000001-0000-0000-0000-000000000018', 'a0000001-0000-0000-0000-000000000018'),
    ('b0000001-0000-0000-0000-000000000018', 'a0000001-0000-0000-0000-000000000019'),
    ('b0000001-0000-0000-0000-000000000018', 'a0000001-0000-0000-0000-000000000010'),
    -- Dhurandhar The Revenge - Aari Aari -> Bombay Rockers
    ('b0000001-0000-0000-0000-000000000019', 'a0000001-0000-0000-0000-000000000020'),
    -- Hum Pyaar Karne Wale -> Anuradha Paudwal, Udit Narayan, Qveen Herby
    ('b0000001-0000-0000-0000-000000000020', 'a0000001-0000-0000-0000-000000000021'),
    ('b0000001-0000-0000-0000-000000000020', 'a0000001-0000-0000-0000-000000000022'),
    ('b0000001-0000-0000-0000-000000000020', 'a0000001-0000-0000-0000-000000000023'),
    -- Jaan Se Guzarte Hain -> Khan Saab, Nusrat Fateh Ali Khan
    ('b0000001-0000-0000-0000-000000000021', 'a0000001-0000-0000-0000-000000000024'),
    ('b0000001-0000-0000-0000-000000000021', 'a0000001-0000-0000-0000-000000000025'),
    -- Rang De Lal (Oye Oye) -> Jasmine Sandlas, Afsana Khan, Amit Kumar, Sapna Mukherjee
    ('b0000001-0000-0000-0000-000000000022', 'a0000001-0000-0000-0000-000000000005'),
    ('b0000001-0000-0000-0000-000000000022', 'a0000001-0000-0000-0000-000000000015'),
    ('b0000001-0000-0000-0000-000000000022', 'a0000001-0000-0000-0000-000000000026'),
    ('b0000001-0000-0000-0000-000000000022', 'a0000001-0000-0000-0000-000000000027'),
    -- Vaari Jaavan -> Jyoti Nooran, Jasmine Sandlas, Reble
    ('b0000001-0000-0000-0000-000000000023', 'a0000001-0000-0000-0000-000000000028'),
    ('b0000001-0000-0000-0000-000000000023', 'a0000001-0000-0000-0000-000000000005'),
    ('b0000001-0000-0000-0000-000000000023', 'a0000001-0000-0000-0000-000000000014'),
    -- Wild Ride -> Ellisar
    ('b0000001-0000-0000-0000-000000000024', 'a0000001-0000-0000-0000-000000000029')
ON CONFLICT DO NOTHING;


-- ------------------------------------------------------------------------------
-- 6. INSERT MUSIC_COMPOSERS (JUNCTION MAPPINGS)
-- ------------------------------------------------------------------------------
INSERT INTO public.music_composers (music_id, composer_id)
VALUES
    -- Ae Dil Hai Mushkil -> Pritam
    ('b0000001-0000-0000-0000-000000000001', 'c0000001-0000-0000-0000-000000000001'),
    -- Saware -> Pritam
    ('b0000001-0000-0000-0000-000000000002', 'c0000001-0000-0000-0000-000000000001'),
    -- Zaalima -> JAM8, Ram Sampath
    ('b0000001-0000-0000-0000-000000000003', 'c0000001-0000-0000-0000-000000000009'),
    ('b0000001-0000-0000-0000-000000000003', 'c0000001-0000-0000-0000-000000000002'),
    -- Shayad -> Pritam
    ('b0000001-0000-0000-0000-000000000004', 'c0000001-0000-0000-0000-000000000001'),
    -- Loser -> Kevin Parker
    ('b0000001-0000-0000-0000-000000000005', 'c0000001-0000-0000-0000-000000000003'),
    -- Dhurandhar Tracks -> Shashwat Sachdev, Roshan, Bappi Lahiri, Anand-Milind, Kalyanji-Anandji
    ('b0000001-0000-0000-0000-000000000006', 'c0000001-0000-0000-0000-000000000004'),
    ('b0000001-0000-0000-0000-000000000007', 'c0000001-0000-0000-0000-000000000004'),
    ('b0000001-0000-0000-0000-000000000008', 'c0000001-0000-0000-0000-000000000004'),
    ('b0000001-0000-0000-0000-000000000009', 'c0000001-0000-0000-0000-000000000004'),
    ('b0000001-0000-0000-0000-000000000009', 'c0000001-0000-0000-0000-000000000005'),
    ('b0000001-0000-0000-0000-000000000010', 'c0000001-0000-0000-0000-000000000004'),
    ('b0000001-0000-0000-0000-000000000011', 'c0000001-0000-0000-0000-000000000004'),
    ('b0000001-0000-0000-0000-000000000011', 'c0000001-0000-0000-0000-000000000005'),
    ('b0000001-0000-0000-0000-000000000012', 'c0000001-0000-0000-0000-000000000004'),
    ('b0000001-0000-0000-0000-000000000013', 'c0000001-0000-0000-0000-000000000004'),
    ('b0000001-0000-0000-0000-000000000013', 'c0000001-0000-0000-0000-000000000006'),
    ('b0000001-0000-0000-0000-000000000014', 'c0000001-0000-0000-0000-000000000004'),
    ('b0000001-0000-0000-0000-000000000015', 'c0000001-0000-0000-0000-000000000004'),
    -- Dhurandhar The Revenge Tracks
    ('b0000001-0000-0000-0000-000000000016', 'c0000001-0000-0000-0000-000000000004'),
    ('b0000001-0000-0000-0000-000000000017', 'c0000001-0000-0000-0000-000000000004'),
    ('b0000001-0000-0000-0000-000000000018', 'c0000001-0000-0000-0000-000000000004'),
    ('b0000001-0000-0000-0000-000000000019', 'c0000001-0000-0000-0000-000000000004'),
    ('b0000001-0000-0000-0000-000000000020', 'c0000001-0000-0000-0000-000000000004'),
    ('b0000001-0000-0000-0000-000000000020', 'c0000001-0000-0000-0000-000000000007'),
    ('b0000001-0000-0000-0000-000000000021', 'c0000001-0000-0000-0000-000000000004'),
    ('b0000001-0000-0000-0000-000000000022', 'c0000001-0000-0000-0000-000000000004'),
    ('b0000001-0000-0000-0000-000000000022', 'c0000001-0000-0000-0000-000000000008'),
    ('b0000001-0000-0000-0000-000000000023', 'c0000001-0000-0000-0000-000000000004'),
    ('b0000001-0000-0000-0000-000000000024', 'c0000001-0000-0000-0000-000000000004')
ON CONFLICT DO NOTHING;

COMMIT;
