package ru.morse.game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import ru.morse.game.MyGame;

public abstract class BaseScreen extends ScreenAdapter {
	protected final MyGame game;
	protected final OrthographicCamera camera;
	protected final Viewport viewport;
	protected final Stage stage;

	protected BaseScreen(MyGame game) {
		this.game = game;
		this.camera = new OrthographicCamera();
		this.viewport = new ExtendViewport(MyGame.VIRTUAL_WIDTH, MyGame.VIRTUAL_HEIGHT, camera);
		this.stage = new Stage(viewport, game.batch);
	}

	@Override
	public void show() {
		Gdx.input.setInputProcessor(stage);
	}

	@Override
	public void resize(int width, int height) {
		viewport.update(width, height, true);
	}

	@Override
	public void render(float delta) {
		ScreenUtils.clear(0.07f, 0.055f, 0.086f, 1f);
		viewport.apply();
		game.batch.setProjectionMatrix(camera.combined);

		drawBackground(delta);

		stage.act(delta);
		stage.draw();
	}

	protected void drawBackground(float delta) {
		// Переопределяется на экранах, где есть свой фон 600x270
	}

	/**
	 * Рисует фоновую текстуру (например, 600x270) строго по центру экрана.
	 */
	protected void drawCenteredTexture(Texture texture) {
		if (texture == null) return;
		float x = (viewport.getWorldWidth() - texture.getWidth()) / 2f;
		float y = (viewport.getWorldHeight() - texture.getHeight()) / 2f;
		game.batch.begin();
		game.batch.draw(texture, x, y);
		game.batch.end();
	}

	@Override
	public void dispose() {
		stage.dispose();
	}
}
