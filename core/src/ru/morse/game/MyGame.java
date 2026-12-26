package ru.morse.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import ru.morse.game.audio.AudioManager;
import ru.morse.game.screens.LobbyScreen;
import ru.morse.game.ui.UiFactory;

public class MyGame extends Game {
	// Базовая безопасная зона (16:9). Всё важное (кнопки, лого, UI) держим внутри 480x270.
	// Фон в Aseprite рисуй 600x270 — боковые края по 60 px заполнят вытянутые экраны телефонов.
	public static final float VIRTUAL_WIDTH = 480f;
	public static final float VIRTUAL_HEIGHT = 270f;

	public SpriteBatch batch;
	public AudioManager audio;
	public UiFactory ui;

	@Override
	public void create() {
		batch = new SpriteBatch();
		audio = new AudioManager();
		ui = new UiFactory(audio);

		setScreen(new LobbyScreen(this));
	}

	/**
	 * Безопасное переключение экрана с освобождением ресурсов предыдущего экрана.
	 */
	public void switchScreen(Screen nextScreen) {
		Screen previous = getScreen();
		setScreen(nextScreen);
		if (previous != null) {
			previous.dispose();
		}
	}

	@Override
	public void render() {
		audio.update(Gdx.graphics.getDeltaTime());
		super.render();
	}

	@Override
	public void pause() {
		super.pause();
		if (audio != null) audio.pause();
	}

	@Override
	public void resume() {
		super.resume();
		if (audio != null) audio.resume();
	}

	@Override
	public void dispose() {
		Screen current = getScreen();
		if (current != null) {
			current.dispose();
		}
		if (ui != null) ui.dispose();
		if (audio != null) audio.dispose();
		if (batch != null) batch.dispose();
	}
}
