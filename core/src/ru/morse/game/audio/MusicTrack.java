package ru.morse.game.audio;

public enum MusicTrack {
	// Положи треки в assets/audio/music/ в любом формате: .ogg, .mp3 или .wav
	LOBBY("audio/music/lobby"),
	GAME("audio/music/game");

	private final String basePath;

	MusicTrack(String basePath) {
		this.basePath = basePath;
	}

	public String getBasePath() {
		return basePath;
	}
}
