package top.szzz666.AutoMiao.form;

import cn.nukkit.Player;
import cn.nukkit.form.element.ElementToggle;
import top.szzz666.AutoMiao.form.easy_form.Custom;
import top.szzz666.AutoMiao.form.easy_form.Simple;

import static top.szzz666.AutoMiao.AutoMiaoMain.ec;
import static top.szzz666.AutoMiao.AutoMiaoMain.miaoPlayers;
import static top.szzz666.AutoMiao.form.easy_form.Modal.tipsModal;


public class MyForm {
    public static void mainForm(Player player) {
        Simple form = new Simple("MyForm", "This is a simple form.", true);
        form.add("Button1", () -> player.sendMessage("Button1 clicked!"));
        form.add("Button2", () -> player.sendMessage("Button2 clicked!"));
        form.add("Button3", "textures/items/wood_axe.png", () -> player.sendMessage("Button3 clicked!"));
        form.add("Button4", "https://avatars.githubusercontent.com/u/60167194?v=4", () -> player.sendMessage("Button4 clicked!"));
        form.show(player);
    }

    public static void Form(Player player) {
        Custom form = new Custom("设置喵", true);
        form.add("miao", new ElementToggle("自动喵喵", isMiaoPlayer(player)));
        form.setSubmit(() -> {
            boolean m = form.getToggleRes("miao");
            if (m != isMiaoPlayer(player)) {
                if (!miaoPlayers.contains(player.getName())) {
                    miaoPlayers.add(player.getName());
                } else {
                    miaoPlayers.remove(player.getName());
                }
                ec.set("miaoPlayers", miaoPlayers);
                ec.save();
            }
            player.sendMessage("设置修改成功喵");
        });
        form.show(player);
    }

    public static boolean isMiaoPlayer(Player player) {
        if (ec.getBoolean("默认喵")) {
            return !miaoPlayers.contains(player.getName());
        } else {
            return miaoPlayers.contains(player.getName());
        }
    }

}
