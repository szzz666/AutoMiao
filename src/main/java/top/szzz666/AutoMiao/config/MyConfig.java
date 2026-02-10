package top.szzz666.AutoMiao.config;


import java.util.ArrayList;
import java.util.HashMap;

import static top.szzz666.AutoMiao.AutoMiaoMain.ConfigPath;
import static top.szzz666.AutoMiao.AutoMiaoMain.ec;

public class MyConfig {
    public static void initConfig() {
        ec = new EasyConfig(ConfigPath + "/config.yml");
        ec.add("command", "miao");
        HashMap<String, String> replaceMap = new HashMap<>();
        replaceMap.put("吗", "");
        replaceMap.put("呢", "");
        replaceMap.put("呀", "");
        replaceMap.put("吧", "");
        ec.add("结束标点", "。？！.!?");
        ec.add("其他正则", replaceMap);
        ec.add("强制所有玩家", false);
        ArrayList<String> miaoPlayers = new ArrayList<>();
        ec.add("miaoPlayers", miaoPlayers);
        ec.add("默认喵", true);
        ec.load();
    }

}
