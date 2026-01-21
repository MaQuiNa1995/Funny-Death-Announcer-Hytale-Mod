package maquina1995.github.maqui.funny.death.announcer;

import javax.annotation.Nonnull;

import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;

import maquina1995.github.maqui.funny.death.announcer.service.DeathSystemService;

public class Main extends JavaPlugin {

	public Main(@Nonnull JavaPluginInit init) {
		super(init);
	}

	@Override
	protected void start() {
		super.start();
		this.getEntityStoreRegistry().registerSystem(new DeathSystemService());
	}

}