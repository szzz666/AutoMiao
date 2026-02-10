package top.szzz666.AutoMiao.command;

import cn.nukkit.Player;
import cn.nukkit.command.Command;
import cn.nukkit.command.CommandSender;
import cn.nukkit.command.ConsoleCommandSender;

import static top.szzz666.AutoMiao.AutoMiaoMain.ec;
import static top.szzz666.AutoMiao.AutoMiaoMain.plugin;
import static top.szzz666.AutoMiao.config.MyConfig.initConfig;
import static top.szzz666.AutoMiao.form.MyForm.Form;


public class MyCommand extends Command {

    public MyCommand() {
        super(ec.getString("command"), plugin.getName() + "命令");
    }

    @Override
    public boolean execute(CommandSender sender, String label, String[] args) {
        if (sender.isOp() || sender instanceof ConsoleCommandSender) {
            if (args.length == 1 && "reload".equals(args[0])) {
                initConfig();
                sender.sendMessage(plugin.getName() + "插件配置已重新加载");
            }
        }
        if (sender instanceof Player player) {
            if (args.length == 0){
                Form(player);
            }
        }
        return false;
    }

}
