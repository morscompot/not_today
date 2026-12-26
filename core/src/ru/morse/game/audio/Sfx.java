package ru.morse.game.audio;

public enum Sfx {
	// Положи звуки в assets/audio/sfx/ в любом формате: .wav, .ogg или .mp3
	BUTTON_CLICK("audio/sfx/click"),
	BUTTON_BACK("audio/sfx/back"),
	STAMP("audio/sfx/stamp"),
	PAPER("audio/sfx/paper"),
	ERROR("audio/sfx/error");

	private final String basePath;

	Sfx(String basePath) {
		this.basePath = basePath;
	}

	public String getBasePath() {
		return basePath;
	}
}
