package ru.morse.game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import ru.morse.game.MyGame;
import ru.morse.game.audio.MusicTrack;
import ru.morse.game.audio.Sfx;

public class LobbyScreen extends BaseScreen {
	private Texture bgTexture;

	public LobbyScreen(MyGame game) {
		super(game);

		if (Gdx.files.internal("start_bg.png").exists()) {
			bgTexture = new Texture("start_bg.png");
			bgTexture.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
		}

		buildUi();
	}

	private void buildUi() {
		// Основной макет по наброску: сверху NOT TODAY, по центру 3 кнопки, внизу справа v.1
		Table root = new Table();
		root.setFillParent(true);
		root.pad(10f, 12f, 6f, 12f);
		stage.addActor(root);

		Label title = game.ui.createTitle("NOT TODAY");
		root.add(title).padTop(4f).padBottom(16f).row();

		Table buttons = new Table();
		buttons.add(game.ui.createButton("ИГРАТЬ", new Runnable() {
			@Override
			public void run() {
				game.switchScreen(new GameScreen(game));
			}
		})).size(112f, 22f).padBottom(6f).row();

		buttons.add(game.ui.createButton("НАСТРОЙКИ", new Runnable() {
			@Override
			public void run() {
				game.switchScreen(new SettingsScreen(game));
			}
		})).size(112f, 22f).padBottom(6f).row();

		buttons.add(game.ui.createButton("ВЫЙТИ", Sfx.BUTTON_BACK, new Runnable() {
			@Override
			public void run() {
				Gdx.app.exit();
			}
		})).size(112f, 22f);

		root.add(buttons).expandY().center().row();

		Label version = game.ui.createSmallLabel("v.1");
		root.add(version).expandX().right().bottom();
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
