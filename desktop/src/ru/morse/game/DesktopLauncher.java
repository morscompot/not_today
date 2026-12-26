package ru.morse.game;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import ru.morse.game.MyGame;


public class DesktopLauncher {
	public static void main (String[] arg) {
		Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
		config.setForegroundFPS(60);
		config.setTitle("Not today!");
		config.setWindowedMode(960, 540);
		config.setWindowIcon("logo.png");
		new Lwjgl3Application(new MyGame(), config);
	}
}
