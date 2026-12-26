package ru.morse.game.screens;

import com.badlogic.gdx.scenes.scene2d.ui.Table;
import ru.morse.game.MyGame;
import ru.morse.game.audio.MusicTrack;
import ru.morse.game.audio.Sfx;

public class GameScreen extends BaseScreen {
	public GameScreen(MyGame game) {
		super(game);
		buildUi();
	}

	private void buildUi() {
		Table root = new Table();
		root.setFillParent(true);
		stage.addActor(root);

		root.add(game.ui.createTitle("ДЕНЬ 1")).padBottom(8f).row();
		root.add(game.ui.createLabel("ПОСТ ОХРАНЫ")).padBottom(16f).row();

		root.add(game.ui.createButton("В МЕНЮ", Sfx.BUTTON_BACK, new Runnable() {
			@Override
			public void run() {
				game.switchScreen(new LobbyScreen(game));
			}
		})).size(100f, 22f);
	}

	@Override
	public void show() {
		super.show();
		game.audio.playMusic(MusicTrack.GAME);
	}
}
