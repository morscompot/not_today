package ru.morse.game.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
import com.badlogic.gdx.utils.Disposable;
import ru.morse.game.audio.AudioManager;
import ru.morse.game.audio.Sfx;

public class UiFactory implements Disposable {
	private final AudioManager audio;
	private final BitmapFont buttonFont;
	private final BitmapFont titleFont;
	private final BitmapFont smallFont;
	private final Texture btnUpTex;
	private final Texture btnDownTex;
	private final TextButton.TextButtonStyle buttonStyle;
	private final Label.LabelStyle labelStyle;
	private final Label.LabelStyle titleStyle;
	private final Label.LabelStyle smallStyle;

	public UiFactory(AudioManager audio) {
		this.audio = audio;

		buttonFont = loadPixelFont(0.34f);
		titleFont = loadPixelFont(0.88f);
		smallFont = loadPixelFont(0.28f);

		// Чёткие пиксельные кнопки в палитре ресторана (тёмный контур, латунь, бордовый)
		btnUpTex = createPixelButtonTexture(
			new Color(0x0E0A12FF), // контур
			new Color(0xCE9E48FF), // светлая латунь
			new Color(0x8A5E26FF), // тёмная латунь
			new Color(0x2E121AE6)  // полупрозрачный тёмно-бордовый фон
		);
		btnDownTex = createPixelButtonTexture(
			new Color(0x0E0A12FF),
			new Color(0x6E491EFF),
			new Color(0xCE9E48FF),
			new Color(0x1C0A10F2)
		);

		NinePatchDrawable upDrawable = new NinePatchDrawable(new NinePatch(btnUpTex, 3, 3, 3, 3));
		NinePatchDrawable downDrawable = new NinePatchDrawable(new NinePatch(btnDownTex, 3, 3, 3, 3));

		buttonStyle = new TextButton.TextButtonStyle();
		buttonStyle.up = upDrawable;
		buttonStyle.over = upDrawable;
		buttonStyle.down = downDrawable;
		buttonStyle.font = buttonFont;
		buttonStyle.fontColor = new Color(0xF6F2E8FF);
		buttonStyle.downFontColor = new Color(0xCE9E48FF);
		buttonStyle.pressedOffsetY = -1f;

		labelStyle = new Label.LabelStyle(buttonFont, new Color(0xF6F2E8FF));
		titleStyle = new Label.LabelStyle(titleFont, new Color(0xF6E6B8FF));
		smallStyle = new Label.LabelStyle(smallFont, new Color(0xB8B0C4FF));
	}

	private BitmapFont loadPixelFont(float scale) {
		BitmapFont f = new BitmapFont(Gdx.files.internal("fonts/mono.fnt"));
		f.getRegion().getTexture().setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
		f.setUseIntegerPositions(true);
		f.getData().setScale(scale);
		return f;
	}

	private Texture createPixelButtonTexture(Color border, Color lightEdge, Color darkEdge, Color fill) {
		int size = 10;
		Pixmap pm = new Pixmap(size, size, Pixmap.Format.RGBA8888);

		pm.setColor(border);
		pm.fill();

		pm.setColor(darkEdge);
		pm.fillRectangle(1, 1, size - 2, size - 2);

		pm.setColor(lightEdge);
		pm.drawLine(1, 1, size - 2, 1);
		pm.drawLine(1, 1, 1, size - 2);

		pm.setColor(fill);
		pm.fillRectangle(2, 2, size - 4, size - 4);

		Texture tex = new Texture(pm);
		tex.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
		pm.dispose();
		return tex;
	}

	public TextButton createButton(String text, final Runnable onClick) {
		return createButton(text, Sfx.BUTTON_CLICK, onClick);
	}

	public TextButton createButton(String text, final Sfx clickSfx, final Runnable onClick) {
		TextButton button = new TextButton(text, buttonStyle);
		button.addListener(new ClickListener() {
			@Override
			public boolean touchDown(InputEvent event, float x, float y, int pointer, int buttonCode) {
				audio.playSound(clickSfx);
				return super.touchDown(event, x, y, pointer, buttonCode);
			}

			@Override
			public void clicked(InputEvent event, float x, float y) {
				if (onClick != null) {
					onClick.run();
				}
			}
		});
		return button;
	}

	public Label createLabel(String text) {
		return new Label(text, labelStyle);
	}

	public Label createTitle(String text) {
		return new Label(text, titleStyle);
	}

	public Label createSmallLabel(String text) {
		return new Label(text, smallStyle);
	}

	@Override
	public void dispose() {
		buttonFont.dispose();
		titleFont.dispose();
		smallFont.dispose();
		btnUpTex.dispose();
		btnDownTex.dispose();
	}
}
