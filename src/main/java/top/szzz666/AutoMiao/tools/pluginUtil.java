package top.szzz666.AutoMiao.tools;

import cn.nukkit.command.CommandSender;
import cn.nukkit.utils.TextFormat;
import io.leego.banana.BananaUtils;
import io.leego.banana.Font;
import lombok.SneakyThrows;
import top.szzz666.AutoMiao.panel.esay_chest_menu.lib.AbstractFakeInventory;

import java.util.HashMap;
import java.util.Map;

import static top.szzz666.AutoMiao.AutoMiaoMain.*;

public class pluginUtil {
    public static String addMeow(String text) {
        return transformToMeow(Process(text));
    }
    public static String Process(String input) {
        if (input == null) {
            return null;
        }

        String result = input;
        HashMap<String, String> replaceMap = ec.get("其他正则");
        for (Map.Entry<String, String> entry : replaceMap.entrySet()) {
            String pattern = entry.getKey();
            String replacement = entry.getValue();
            // 使用正则表达式进行替换
            result = result.replaceAll(pattern, replacement);
        }

        return result;
    }
    public static String transformToMeow(String text) {
        if (text == null || text.trim().isEmpty()) {
            return "";
        }

        text = text.trim();
        String endPunctuation = "。？！.!?";
        char lastChar = text.charAt(text.length() - 1);

        if (endPunctuation.indexOf(lastChar) != -1) {
            if (text.length() >= 2 && text.charAt(text.length() - 2) == '喵') {
                return text;
            }
            return text.substring(0, text.length() - 1) + "喵" + lastChar;
        }
        else {
            if (text.endsWith("喵")) {
                return text;
            }
            return text + "喵";
        }
    }

    public static void multCmd(CommandSender sender, String command) {
        nkServer.getCommandMap().dispatch(sender, command);
    }
    public static void checkServer(){
        boolean ver = false;
        //双核心兼容
        try {
            Class<?> c = Class.forName("cn.nukkit.Nukkit");
            c.getField("NUKKIT_PM1E");
            ver = true;

        } catch (ClassNotFoundException | NoSuchFieldException ignore) { }
        try {
            Class<?> c = Class.forName("cn.nukkit.Nukkit");
            "Nukkit PetteriM1 Edition".equalsIgnoreCase(c.getField("NUKKIT").get(c).toString());
            ver = true;
        } catch (ClassNotFoundException | NoSuchFieldException | IllegalAccessException ignore) {
        }

        AbstractFakeInventory.IS_PM1E = ver;
        if(ver){
            nkConsole("当前插件运行在: Nukkit PM1E 核心上");
        }else{
            nkConsole("当前插件运行在: Nukkit 核心上");
        }
    }
    //Banana
    @SneakyThrows
    public static void pluginNameLineConsole() {
        lineConsole(BananaUtils.bananaify(plugin.getName(), Font.SMALL));
    }

    //将输入的字符串按行打印到控制台。
    public static void lineConsole(String s) {
        String[] lines = s.split("\n");
        for (String line : lines) {
            nkConsole(line);
        }
    }

    //使用nk插件的控制台输出
    public static void nkConsole(String msg) {
        plugin.getLogger().info(TextFormat.colorize('&', msg));
    }

    public static void nkConsole(String msg, int typeNum) {
        if (typeNum == 1) {
            plugin.getLogger().warning(TextFormat.colorize('&', msg));
        } else if (typeNum == 2) {
            plugin.getLogger().error(TextFormat.colorize('&', msg));
        } else {
            plugin.getLogger().info(TextFormat.colorize('&', msg));
        }
    }
}
