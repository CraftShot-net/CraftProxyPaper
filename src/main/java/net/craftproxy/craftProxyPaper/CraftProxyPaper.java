package net.craftproxy.craftProxyPaper;

import net.craftproxy.craftProxyPaper.utils.TunnelClient;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class CraftProxyPaper extends JavaPlugin {

    private TunnelClient tunnelClient;

    @Override
    public void onEnable() {
        int localPort = getServer().getPort();
        tunnelClient = new TunnelClient(this, localPort);

        Bukkit.getScheduler().runTaskAsynchronously(this, () -> {
            tunnelClient.connect(hostname -> {
                getLogger().info("Tunnel successfully established! Hostname: " + hostname);
            });
        });
    }

    @Override
    public void onDisable() {
        if (tunnelClient != null && tunnelClient.isConnected()) {
            tunnelClient.disconnect();
        }
    }
}
