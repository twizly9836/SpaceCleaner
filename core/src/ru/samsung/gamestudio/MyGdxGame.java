package ru.samsung.gamestudio;

import static ru.samsung.gamestudio.GameSettings.POSITION_ITERATIONS;
import static ru.samsung.gamestudio.GameSettings.VELOCITY_ITERATIONS;
import static ru.samsung.gamestudio.GameSettings.STEP_TIME;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.Box2D;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.Vector;

import ru.samsung.gamestudio.screens.GameScreen;

public class MyGdxGame extends Game {
	public World world;
	public SpriteBatch batch;

	public OrthographicCamera camera;
	public GameScreen gameScreen;
	float accumulator = 0;
	public Vector3 touch;
	
	@Override
	public void create () {
		batch = new SpriteBatch();
		camera = new OrthographicCamera();
		camera.setToOrtho(false, GameSettings.SCREEN_WIDTH,GameSettings.SCREEN_HEIGHT);

		Box2D.init();
		world = new World(new Vector2(0, 0), true);
		gameScreen = new GameScreen(this);
		setScreen(gameScreen);
	}

	public void stepWorld() {
		float delta = Gdx.graphics.getDeltaTime();
		accumulator += delta;

		if (accumulator >= STEP_TIME) {
			accumulator -= STEP_TIME;
			world.step(STEP_TIME, VELOCITY_ITERATIONS, POSITION_ITERATIONS);
		}
	}

	@Override
	public void dispose() {
		batch.dispose();

	}
}
