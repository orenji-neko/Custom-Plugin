package plugin;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

public class Greeter implements Listener {
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        if (player.getName().equals("hoshizuku")) {
            player.sendMessage(
                    Component.text("(っ˘ω˘ ), ", NamedTextColor.LIGHT_PURPLE)
                            .append(Component.text("Welcome back, ", NamedTextColor.LIGHT_PURPLE))
                            .append(Component.text(player.getName(), NamedTextColor.AQUA))
                            .append(Component.text("-onii-chan!!!! ☆", NamedTextColor.LIGHT_PURPLE)));
            return;
        }

        player.sendMessage(
                Component.text("✧ Hello, ", NamedTextColor.GOLD)
                        .append(Component.text(player.getName(), NamedTextColor.YELLOW))
                        .append(Component.text("! Welcome to the server! ✧", NamedTextColor.GOLD)));
    }
}
