package top.szzz666.AutoMiao.event;

import cn.nukkit.event.EventHandler;
import cn.nukkit.event.Listener;
import cn.nukkit.event.player.*;

import static top.szzz666.AutoMiao.AutoMiaoMain.ec;
import static top.szzz666.AutoMiao.form.MyForm.isMiaoPlayer;
import static top.szzz666.AutoMiao.tools.pluginUtil.addMeow;


public class Listeners implements Listener {
    @EventHandler
    public void onPlayerChat(PlayerChatEvent event) {
        if (ec.getBoolean("强制所有玩家") || isMiaoPlayer(event.getPlayer())) {
            String message = event.getMessage();
            event.setMessage(addMeow(message));
        }
    }


}
