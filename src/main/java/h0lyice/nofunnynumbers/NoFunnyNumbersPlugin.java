package h0lyice.nofunnynumbers;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;

public final class NoFunnyNumbersPlugin extends JavaPlugin implements Listener {
	private String triggerMsg;
	private String muteTime;
	private String cmdTemplate;
	private boolean cancelChat;

	@Override
	public void onEnable() {
		saveDefaultConfig();
		loadConfig();

		if (!validateConfig()) {
			getLogger().warning("Plugin listener will not be registered");
			return;
		}

		getServer().getPluginManager().registerEvents(this, this);
	}

	@Override
	public void reloadConfig() {
		super.reloadConfig();
		loadConfig();
	}

	private void loadConfig() {
		FileConfiguration cfg = getConfig();
		triggerMsg = cfg.getString("trigger-message", "");
		muteTime = cfg.getString("mute-time", "");
		cmdTemplate = cfg.getString("command-template", "");
		cancelChat = cfg.getBoolean("cancel-chat", false);
	}

	private boolean validateConfig() {
		boolean isValid = true;

		if (triggerMsg.isBlank()) {
			getLogger().severe("'trigger-message' is not set or invalid");
			isValid = false;
		}
		if (muteTime.isBlank()) {
			getLogger().severe("'mute-time' is not set or invalid");
			isValid = false;
		}
		if (cmdTemplate.isBlank()) {
			getLogger().severe("'command-template' is not set or invalid");
			isValid = false;
		}

		return isValid;
	}

	@EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
	public void onChat(AsyncChatEvent evt) {
		String msg = PlainTextComponentSerializer.plainText().serialize(evt.message());
		if (!msg.equals(triggerMsg)) {
			return;
		}

		if (cancelChat) {
			evt.setCancelled(true);
		}

		String cmd = cmdTemplate
			.replace("%player%", evt.getPlayer().getName())
			.replace("%time%", muteTime);

		Bukkit.getScheduler().runTask(this,
			() -> Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd));
	}
}
