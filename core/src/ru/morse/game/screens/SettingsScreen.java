package ru.morse.game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import ru.morse.game.MyGame;
import ru.morse.game.audio.MusicTrack;
import ru.morse.game.audio.Sfx;

public class SettingsScreen extends BaseScreen {
	private Texture bgTexture;
	private Label musicValueLabel;
	private Label sfxValueLabel;

	public SettingsScreen(MyGame game) {
		super(game);
		if (Gdx.files.internal("start_bg.png").exists()) {
			bgTexture = new Texture("start_bg.png");
			bgTexture.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
		}
		buildUi();
	}

	private void buildUi() {
		Table root = new Table();
		root.setFillParent(true);
		stage.addActor(root);

		root.add(game.ui.createTitle("НАСТРОЙКИ")).colspan(4).padBottom(14f).row();

		musicValueLabel = game.ui.createLabel(formatPercent(game.audio.getMusicVolume()));
		root.add(game.ui.createLabel("МУЗЫКА")).left().padRight(10f);
		root.add(game.ui.createButton("-", new Runnable() {
			@Override
			public void run() {
				changeMusicVolume(-0.1f);
			}
		})).size(22f, 20f).padRight(6f);
		root.add(musicValueLabel).width(38f).padRight(6f);
		root.add(game.ui.createButton("+", new Runnable() {
			@Override
			public void run() {
				changeMusicVolume(0.1f);
			}
		})).size(22f, 20f).row();

		sfxValueLabel = game.ui.createLabel(formatPercent(game.audio.getSfxVolume()));
		root.add(game.ui.createLabel("ЗВУКИ")).left().padTop(8f).padRight(10f);
		root.add(game.ui.createButton("-", new Runnable() {
			@Override
			public void run() {
				changeSfxVolume(-0.1f);
			}
		})).size(22f, 20f).padTop(8f).padRight(6f);
		root.add(sfxValueLabel).width(38f).padTop(8f).padRight(6f);
		root.add(game.ui.createButton("+", new Runnable() {
			@Override
			public void run() {
				changeSfxVolume(0.1f);
			}
		})).size(22f, 20f).padTop(8f).row();

		root.add(game.ui.createButton("НАЗАД", Sfx.BUTTON_BACK, new Runnable() {
			@Override
			public void run() {
				game.switchScreen(new LobbyScreen(game));
			}
		})).colspan(4).size(100f, 22f).padTop(16f);
	}

	private void changeMusicVolume(float delta) {
		float next = Math.round((game.audio.getMusicVolume() + delta) * 10f) / 10f;
		game.audio.setMusicVolume(next);
		musicValueLabel.setText(formatPercent(game.audio.getMusicVolume()));
	}

	private void changeSfxVolume(float delta) {
		float next = Math.round((game.audio.getSfxVolume() + delta) * 10f) / 10f;
		game.audio.setSfxVolume(next);
		sfxValueLabel.setText(formatPercent(game.audio.getSfxVolume()));
	}

	private String formatPercent(float value) {
		return Math.round(value * 100f) + "%";
	}

	@Override
	public void show() {
		super.show();
		game.audio.playMusic(MusicTrack.LOBBY);
	}

	@Override
	protected void drawBackground(float delta) {
		drawCenteredTexture(bgTexture);
	}

	@Override
	public void dispose() {
		super.dispose();
		if (bgTexture != null) bgTexture.dispose();
	}
}
