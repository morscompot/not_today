package ru.morse.game.audio;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Disposable;

import java.util.EnumMap;
import java.util.Map;

public class AudioManager implements Disposable {
	private static final String PREFS_NAME = "not_today_audio";
	private static final String KEY_MUSIC_VOLUME = "music_volume";
	private static final String KEY_SFX_VOLUME = "sfx_volume";
	private static final float FADE_DURATION = 0.35f;

	private static final String[] MUSIC_EXTS = { ".ogg", ".mp3", ".wav" };
	private static final String[] SFX_EXTS = { ".wav", ".ogg", ".mp3" };

	private final Preferences prefs;
	private final Map<Sfx, Sound> sounds = new EnumMap<Sfx, Sound>(Sfx.class);

	private float musicVolume;
	private float sfxVolume;

	private MusicTrack currentTrack;
	private Music currentMusic;

	private MusicTrack nextTrack;
	private float fadeAlpha = 1f;
	private boolean fadingOut = false;
	private boolean fadingIn = false;

	public AudioManager() {
		prefs = Gdx.app.getPreferences(PREFS_NAME);
		musicVolume = MathUtils.clamp(prefs.getFloat(KEY_MUSIC_VOLUME, 0.7f), 0f, 1f);
		sfxVolume = MathUtils.clamp(prefs.getFloat(KEY_SFX_VOLUME, 0.85f), 0f, 1f);
		preloadSounds();
	}

	private void preloadSounds() {
		for (Sfx sfx : Sfx.values()) {
			FileHandle file = resolveFile(sfx.getBasePath(), SFX_EXTS);
			if (file != null) {
				sounds.put(sfx, Gdx.audio.newSound(file));
			}
		}
	}

	private FileHandle resolveFile(String basePath, String[] extensions) {
		for (String ext : extensions) {
			FileHandle fh = Gdx.files.internal(basePath + ext);
			if (fh.exists()) {
				return fh;
			}
		}
		return null;
	}


	public void playMusic(MusicTrack track) {
		if (track == null) return;

		if (track == currentTrack && currentMusic != null && !fadingOut) {
			if (!currentMusic.isPlaying()) {
				currentMusic.setVolume(musicVolume);
				currentMusic.play();
			}
			return;
		}

		if (fadingOut && track == nextTrack) {
			return;
		}

		if (currentMusic != null && currentMusic.isPlaying()) {
			nextTrack = track;
			fadingOut = true;
			fadingIn = false;
		} else {
			startTrackImmediate(track, true);
		}
	}

	private void startTrackImmediate(MusicTrack track, boolean withFadeIn) {
		disposeCurrentMusic();
		currentTrack = track;
		nextTrack = null;

		FileHandle file = resolveFile(track.getBasePath(), MUSIC_EXTS);
		if (file == null) {
			Gdx.app.log("AudioManager", "Music file not found yet: " + track.getBasePath() + " (.ogg/.mp3/.wav)");
			fadingOut = false;
			fadingIn = false;
			fadeAlpha = 1f;
			return;
		}

		currentMusic = Gdx.audio.newMusic(file);
		currentMusic.setLooping(true);
		if (withFadeIn) {
			fadeAlpha = 0f;
			fadingIn = true;
			fadingOut = false;
			currentMusic.setVolume(0f);
		} else {
			fadeAlpha = 1f;
			fadingIn = false;
			fadingOut = false;
			currentMusic.setVolume(musicVolume);
		}
		currentMusic.play();
	}

	public void update(float delta) {
		if (currentMusic == null) return;

		if (fadingOut) {
			fadeAlpha -= delta / FADE_DURATION;
			if (fadeAlpha <= 0f) {
				fadeAlpha = 0f;
				fadingOut = false;
				if (nextTrack != null) {
					startTrackImmediate(nextTrack, true);
				} else {
					disposeCurrentMusic();
				}
			} else {
				currentMusic.setVolume(musicVolume * fadeAlpha);
			}
		} else if (fadingIn) {
			fadeAlpha += delta / FADE_DURATION;
			if (fadeAlpha >= 1f) {
				fadeAlpha = 1f;
				fadingIn = false;
			}
			currentMusic.setVolume(musicVolume * fadeAlpha);
		}
	}

	public void playSound(Sfx sfx) {
		playSound(sfx, 0.04f);
	}

	public void playSound(Sfx sfx, float pitchVariance) {
		if (sfx == null || sfxVolume <= 0f) return;
		Sound sound = sounds.get(sfx);
		if (sound == null) return;

		float pitch = pitchVariance > 0f
			? 1f + MathUtils.random(-pitchVariance, pitchVariance)
			: 1f;
		sound.play(sfxVolume, pitch, 0f);
	}

	public float getMusicVolume() {
		return musicVolume;
	}

	public void setMusicVolume(float volume) {
		musicVolume = MathUtils.clamp(volume, 0f, 1f);
		if (currentMusic != null) {
			currentMusic.setVolume(musicVolume * fadeAlpha);
		}
		prefs.putFloat(KEY_MUSIC_VOLUME, musicVolume);
		prefs.flush();
	}

	public float getSfxVolume() {
		return sfxVolume;
	}

	public void setSfxVolume(float volume) {
		sfxVolume = MathUtils.clamp(volume, 0f, 1f);
		prefs.putFloat(KEY_SFX_VOLUME, sfxVolume);
		prefs.flush();
	}

	public void pause() {
		if (currentMusic != null && currentMusic.isPlaying()) {
			currentMusic.pause();
		}
	}

	public void resume() {
		if (currentMusic != null && !currentMusic.isPlaying()) {
			currentMusic.setVolume(musicVolume * fadeAlpha);
			currentMusic.play();
		}
	}

	private void disposeCurrentMusic() {
		if (currentMusic != null) {
			currentMusic.stop();
			currentMusic.dispose();
			currentMusic = null;
		}
	}

	@Override
	public void dispose() {
		disposeCurrentMusic();
		for (Sound sound : sounds.values()) {
			sound.dispose();
		}
		sounds.clear();
	}
}
