package in.sunilpaulmathew.ashell.utils;

import android.content.Context;

import in.sunilpaulmathew.ashell.R;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import in.sunilpaulmathew.ashell.serializables.CommandEntry;

/*
 * Created by sunilpaulmathew <sunil.kde@gmail.com> on November 05, 2022
 */
public class Commands {

    private static volatile List<CommandEntry> mCommandList = null;
    private static volatile String mLocale = null;

    /*
     * Built once and kept: the contents are constant, and this is called for every
     * keystroke to rebuild the suggestion list.
     */
    public static List<CommandEntry> commandList(Context context) {
        String locale = context.getResources().getConfiguration().getLocales().get(0).toString();
        if (mCommandList != null && locale.equals(mLocale)) {
            return mCommandList;
        }

        List<CommandEntry> mCommands = new ArrayList<>();
        mCommands.add(new CommandEntry("am force-stop <package>", context.getString(R.string.cmd_am_force_stop_package), "am force-stop com.android.package"));
        mCommands.add(new CommandEntry("am kill <package>", context.getString(R.string.cmd_am_kill_package), "am kill com.android.package"));
        mCommands.add(new CommandEntry("am kill-all", context.getString(R.string.cmd_am_kill_all)));
        mCommands.add(new CommandEntry("am start -n <package>/<activity>", context.getString(R.string.cmd_am_start_n_package_activity), "am start -n com.android.package/com.android.package.exampleActivity"));
        mCommands.add(new CommandEntry("appops get <package>", context.getString(R.string.cmd_appops_get_package), "appops get com.android.package"));
        mCommands.add(new CommandEntry("appops set <package> <Operation> <Mode>", context.getString(R.string.cmd_appops_set_package_operation_mode), "appops set com.android.package OPERATION_NAME deny"));
        mCommands.add(new CommandEntry("cat <file_path>", context.getString(R.string.cmd_cat_file_path), "cat /system/build.prop"));
        mCommands.add(new CommandEntry("cmd appops get <package>", context.getString(R.string.cmd_cmd_appops_get_package), "cmd appops get com.android.package"));
        mCommands.add(new CommandEntry("cmd appops set <package> <Operation> <Mode>", context.getString(R.string.cmd_cmd_appops_set_package_operation_mode), "cmd appops set com.android.package OPERATION_NAME deny"));
        mCommands.add(new CommandEntry("cmd package resolve-activity --brief <package>", context.getString(R.string.cmd_cmd_package_resolve_activity_brief_package), "cmd package resolve-activity --brief com.android.package"));
        mCommands.add(new CommandEntry("cmd package install-existing <package>", context.getString(R.string.cmd_cmd_package_install_existing_package), "cmd package install-existing com.android.package"));
        mCommands.add(new CommandEntry("cmd role add-role-holder android.app.role.SMS <package>", context.getString(R.string.cmd_cmd_role_add_role_holder_android_app_role_sms_package), "cmd role add-role-holder android.app.role.SMS com.android.package"));
        mCommands.add(new CommandEntry("clear", context.getString(R.string.cmd_clear)));
        mCommands.add(new CommandEntry("cp <from> <to>", context.getString(R.string.cmd_cp_from_to), "cp /system/build.prop /sdcard"));
        mCommands.add(new CommandEntry("cp -r <from> <to>", context.getString(R.string.cmd_cp_r_from_to), "cp -r /system/app /sdcard"));
        mCommands.add(new CommandEntry("dpm set-device-owner <package>/<receiver>", context.getString(R.string.cmd_dpm_set_device_owner_package_receiver), "dpm set-device-owner com.android.package/com.android.package.exampleDeviceAdminReceiver"));
        mCommands.add(new CommandEntry("dumpsys activity", context.getString(R.string.cmd_dumpsys_activity)));
        mCommands.add(new CommandEntry("dumpsys battery", context.getString(R.string.cmd_dumpsys_battery)));
        mCommands.add(new CommandEntry("dumpsys battery set level <n>", context.getString(R.string.cmd_dumpsys_battery_set_level_n), "dumpsys battery set level 95"));
        mCommands.add(new CommandEntry("dumpsys battery set status <n>", context.getString(R.string.cmd_dumpsys_battery_set_status_n), "dumpsys battery set status 0"));
        mCommands.add(new CommandEntry("dumpsys battery reset", context.getString(R.string.cmd_dumpsys_battery_reset)));
        mCommands.add(new CommandEntry("dumpsys display", context.getString(R.string.cmd_dumpsys_display)));
        mCommands.add(new CommandEntry("dumpsys iphonesybinfo", context.getString(R.string.cmd_dumpsys_iphonesybinfo)));
        mCommands.add(new CommandEntry("echo <message>", context.getString(R.string.cmd_echo_message), "echo Hallo World"));
        mCommands.add(new CommandEntry("exit", context.getString(R.string.cmd_exit)));
        mCommands.add(new CommandEntry("file <file_path>", context.getString(R.string.cmd_file_file_path), "file /system/build.prop"));
        mCommands.add(new CommandEntry("grep", context.getString(R.string.cmd_grep)));
        mCommands.add(new CommandEntry("kill <pid>", context.getString(R.string.cmd_kill_pid)));
        mCommands.add(new CommandEntry("logcat", context.getString(R.string.cmd_logcat)));
        mCommands.add(new CommandEntry("ls", context.getString(R.string.cmd_ls), "ls /system"));
        mCommands.add(new CommandEntry("ls -R", context.getString(R.string.cmd_ls_r), "ls -R /system"));
        mCommands.add(new CommandEntry("ls -s", context.getString(R.string.cmd_ls_s), "ls -s /system"));
        mCommands.add(new CommandEntry("mkdir <file_path>", context.getString(R.string.cmd_mkdir_file_path), "mkdir /sdcard/abc"));
        mCommands.add(new CommandEntry("mv <from> <to>", context.getString(R.string.cmd_mv_from_to), "mv /system/app /sdcard"));
        mCommands.add(new CommandEntry("netstat", context.getString(R.string.cmd_netstat)));
        mCommands.add(new CommandEntry("ping", context.getString(R.string.cmd_ping)));
        mCommands.add(new CommandEntry("pm clear <package>", context.getString(R.string.cmd_pm_clear_package), "pm clear com.android.package"));
        mCommands.add(new CommandEntry("pm clear --cache-only <package>", context.getString(R.string.cmd_pm_clear_cache_only_package), "pm clear --cache-only com.android.package"));
        mCommands.add(new CommandEntry("pm clear --user <user_id> <package>", context.getString(R.string.cmd_pm_clear_user_user_id_package), "pm clear --user 0 com.android.package"));
        mCommands.add(new CommandEntry("pm disable <package/component>", context.getString(R.string.cmd_pm_disable_package_component), "pm disable com.android.package/com.android.package.exampleActivity"));
        mCommands.add(new CommandEntry("pm dump <package>", context.getString(R.string.cmd_pm_dump_package), "pm dump com.android.package"));
        mCommands.add(new CommandEntry("pm dump package packages", context.getString(R.string.cmd_pm_dump_package_packages)));
        mCommands.add(new CommandEntry("pm enable <package/component>", context.getString(R.string.cmd_pm_enable_package_component), "pm enable com.android.package/com.android.package.exampleActivity"));
        mCommands.add(new CommandEntry("pm grant <package> <Permission>", context.getString(R.string.cmd_pm_grant_package_permission), "pm grant com.android.package android.permission.WRITE_EXTERNAL_STORAGE"));
        mCommands.add(new CommandEntry("pm install <apk_path>", context.getString(R.string.cmd_pm_install_apk_path), "pm install /data/local/tmp/aShell.apk"));
        mCommands.add(new CommandEntry("pm install -d <apk_path>", context.getString(R.string.cmd_pm_install_d_apk_path), "pm install -d /data/local/tmp/aShell.apk"));
        mCommands.add(new CommandEntry("pm install -f <apk_path>", context.getString(R.string.cmd_pm_install_f_apk_path), "pm install -f /data/local/tmp/aShell.apk"));
        mCommands.add(new CommandEntry("pm install -g <apk_path>", context.getString(R.string.cmd_pm_install_g_apk_path), "pm install -g /data/local/tmp/aShell.apk"));
        mCommands.add(new CommandEntry("pm install -i <installer> <apk_path>", context.getString(R.string.cmd_pm_install_i_installer_apk_path), "pm install -i com.google.android.packageinstaller /data/local/tmp/aShell.apk"));
        mCommands.add(new CommandEntry("pm install -p <split_apk_path>", context.getString(R.string.cmd_pm_install_p_split_apk_path), "pm install -p /data/local/tmp/base.apk"));
        mCommands.add(new CommandEntry("pm install -R <apk_path>", context.getString(R.string.cmd_pm_install_r_apk_path), "pm install -R /data/local/tmp/aShell.apk"));
        mCommands.add(new CommandEntry("pm install -t <apk_path>", context.getString(R.string.cmd_pm_install_t_apk_path), "pm install -t /data/local/tmp/aShell.apk"));
        mCommands.add(new CommandEntry("pm install --abi <apk_path>", context.getString(R.string.cmd_pm_install_abi_apk_path), "pm install --abi /data/local/tmp/aShell.apk"));
        mCommands.add(new CommandEntry("pm install --dont-kill <apk_path>", context.getString(R.string.cmd_pm_install_dont_kill_apk_path), "pm install --dont-kill /data/local/tmp/aShell.apk"));
        mCommands.add(new CommandEntry("pm install --full <apk_path>", context.getString(R.string.cmd_pm_install_full_apk_path), "pm install --full /data/local/tmp/aShell.apk"));
        mCommands.add(new CommandEntry("pm install --install-location <location> <apk_path>", context.getString(R.string.cmd_pm_install_install_location_location_apk_path), "pm install --install-location 1 /data/local/tmp/aShell.apk"));
        mCommands.add(new CommandEntry("pm install --install-reason <reason> <apk_path>", context.getString(R.string.cmd_pm_install_install_reason_reason_apk_path), "install --install-reason 2 /data/local/tmp/aShell.apk"));
        mCommands.add(new CommandEntry("pm install --instant <apk_path>", context.getString(R.string.cmd_pm_install_instant_apk_path), "pm install --instant /data/local/tmp/aShell.apk"));
        mCommands.add(new CommandEntry("pm install --restrict-permissions <apk_path>", context.getString(R.string.cmd_pm_install_restrict_permissions_apk_path), "pm install --restrict-permissions /data/local/tmp/aShell.apk"));
        mCommands.add(new CommandEntry("pm install --pkg <package> <apk_path>", context.getString(R.string.cmd_pm_install_pkg_package_apk_path), "pm install --pkg in.sunilpaulmathew.ashell /data/local/tmp/aShell.apk"));
        mCommands.add(new CommandEntry("pm install --user <user_id> <apk_path>", context.getString(R.string.cmd_pm_install_user_user_id_apk_path), "pm install --user0 /data/local/tmp/aShell.apk"));
        mCommands.add(new CommandEntry("pm install-abandon <session_id>", context.getString(R.string.cmd_pm_install_abandon_session_id), "pm install-abandon 01234567"));
        mCommands.add(new CommandEntry("pm install-commit <session_id>", context.getString(R.string.cmd_pm_install_commit_session_id), "pm install-commit 01234567"));
        mCommands.add(new CommandEntry("pm install-create", context.getString(R.string.cmd_pm_install_create)));
        mCommands.add(new CommandEntry("pm install-existing", context.getString(R.string.cmd_pm_install_existing), "pm install-existing com.android.package"));
        mCommands.add(new CommandEntry("pm install-existing --full <package>", context.getString(R.string.cmd_pm_install_existing_full_package), "pm install-existing --full com.android.package"));
        mCommands.add(new CommandEntry("pm install-existing --instant <package>", context.getString(R.string.cmd_pm_install_existing_instant_package), "pm install-existing --instant com.android.package"));
        mCommands.add(new CommandEntry("pm install-existing --restrict-permissions <package>", context.getString(R.string.cmd_pm_install_existing_restrict_permissions_package), "pm install-existing --restrict-permissions com.android.package"));
        mCommands.add(new CommandEntry("pm install-existing --user <user_id> <package>", context.getString(R.string.cmd_pm_install_existing_user_user_id_package), "pm install-existing --user 0 com.android.package"));
        mCommands.add(new CommandEntry("pm install-existing --wait <package>", context.getString(R.string.cmd_pm_install_existing_wait_package), "pm install-existing --wait com.android.package"));
        mCommands.add(new CommandEntry("pm install-remove <session_id> <split_name>", context.getString(R.string.cmd_pm_install_remove_session_id_split_name), "pm install-remove 01234567 /data/local/tmp/base.apk"));
        mCommands.add(new CommandEntry("pm install-write <size> <session_id> <split_name> <split_path>", context.getString(R.string.cmd_pm_install_write_size_session_id_split_name_split_path), "pm install-write 123 01234567 base.apk /data/local/tmp/base.apk"));
        mCommands.add(new CommandEntry("pm list features", context.getString(R.string.cmd_pm_list_features)));
        mCommands.add(new CommandEntry("pm list libraries", context.getString(R.string.cmd_pm_list_libraries)));
        mCommands.add(new CommandEntry("pm list packages", context.getString(R.string.cmd_pm_list_packages)));
        mCommands.add(new CommandEntry("pm list packages -3", context.getString(R.string.cmd_pm_list_packages_3)));
        mCommands.add(new CommandEntry("pm list packages -a", context.getString(R.string.cmd_pm_list_packages_a)));
        mCommands.add(new CommandEntry("pm list packages -d", context.getString(R.string.cmd_pm_list_packages_d)));
        mCommands.add(new CommandEntry("pm list packages -e", context.getString(R.string.cmd_pm_list_packages_e)));
        mCommands.add(new CommandEntry("pm list packages -f", context.getString(R.string.cmd_pm_list_packages_f)));
        mCommands.add(new CommandEntry("pm list packages -i", context.getString(R.string.cmd_pm_list_packages_i)));
        mCommands.add(new CommandEntry("pm list packages -s", context.getString(R.string.cmd_pm_list_packages_s)));
        mCommands.add(new CommandEntry("pm list packages --show-versioncode", context.getString(R.string.cmd_pm_list_packages_show_versioncode)));
        mCommands.add(new CommandEntry("pm list packages -u", context.getString(R.string.cmd_pm_list_packages_u)));
        mCommands.add(new CommandEntry("pm list packages -U", context.getString(R.string.cmd_pm_list_packages_uid)));
        mCommands.add(new CommandEntry("pm list permissions", context.getString(R.string.cmd_pm_list_permissions)));
        mCommands.add(new CommandEntry("pm list permissions -d", context.getString(R.string.cmd_pm_list_permissions_d)));
        mCommands.add(new CommandEntry("pm list permissions -f", context.getString(R.string.cmd_pm_list_permissions_f)));
        mCommands.add(new CommandEntry("pm list permissions -g", context.getString(R.string.cmd_pm_list_permissions_g)));
        mCommands.add(new CommandEntry("pm list permissions -s", context.getString(R.string.cmd_pm_list_permissions_s)));
        mCommands.add(new CommandEntry("pm list permissions -u", context.getString(R.string.cmd_pm_list_permissions_u)));
        mCommands.add(new CommandEntry("pm list users", context.getString(R.string.cmd_pm_list_users)));
        mCommands.add(new CommandEntry("pm path <package>", context.getString(R.string.cmd_pm_path_package), "pm path com.android.package"));
        mCommands.add(new CommandEntry("pm revoke <package> <Permission>", context.getString(R.string.cmd_pm_revoke_package_permission), "pm revoke com.android.package android.permission.WRITE_EXTERNAL_STORAGE"));
        mCommands.add(new CommandEntry("pm reset-permissions -p <package>", context.getString(R.string.cmd_pm_reset_permissions_p_package), "pm reset-permissions -p com.android.package"));
        mCommands.add(new CommandEntry("pm uninstall <package>", context.getString(R.string.cmd_pm_uninstall_package), "pm uninstall com.android.package"));
        mCommands.add(new CommandEntry("pm uninstall -k <package>", context.getString(R.string.cmd_pm_uninstall_k_package), "pm uninstall -k com.android.package"));
        mCommands.add(new CommandEntry("pm uninstall --user <user_id> <package>", context.getString(R.string.cmd_pm_uninstall_user_user_id_package), "pm uninstall --user 0 com.android.package"));
        mCommands.add(new CommandEntry("pm uninstall --versionCode <version_code> <package>", context.getString(R.string.cmd_pm_uninstall_versioncode_version_code_package), "pm uninstall --versionCode 123 com.android.package"));
        mCommands.add(new CommandEntry("pm uninstall-system-updates", context.getString(R.string.cmd_pm_uninstall_system_updates)));
        mCommands.add(new CommandEntry("pm uninstall-system-updates <package>", context.getString(R.string.cmd_pm_uninstall_system_updates_package), "pm uninstall-system-updates com.android.package"));
        mCommands.add(new CommandEntry("ps", context.getString(R.string.cmd_ps)));
        mCommands.add(new CommandEntry("pwd", context.getString(R.string.cmd_pwd)));
        mCommands.add(new CommandEntry("reboot", context.getString(R.string.cmd_reboot)));
        mCommands.add(new CommandEntry("reboot -p", context.getString(R.string.cmd_reboot_p)));
        mCommands.add(new CommandEntry("reboot recovery", context.getString(R.string.cmd_reboot_recovery)));
        mCommands.add(new CommandEntry("reboot fastboot", context.getString(R.string.cmd_reboot_fastboot)));
        mCommands.add(new CommandEntry("reboot bootloader", context.getString(R.string.cmd_reboot_bootloader)));
        mCommands.add(new CommandEntry("rm <file_path>", context.getString(R.string.cmd_rm_file_path), "rm /sdcard/example.txt"));
        mCommands.add(new CommandEntry("rm -r <file_path>", context.getString(R.string.cmd_rm_r_file_path), "rm -r /sdcard/abc"));
        mCommands.add(new CommandEntry("service list", context.getString(R.string.cmd_service_list)));
        mCommands.add(new CommandEntry("settings get secure default_input_method", context.getString(R.string.cmd_settings_get_secure_default_input_method)));
        mCommands.add(new CommandEntry("settings put secure enabled_accessibility_services <package>/<service>", context.getString(R.string.cmd_settings_put_secure_enabled_accessibility_services_package_service), "settings put secure enabled_accessibility_services com.android.package/com.android.package.exampleAccessibilityService"));
        mCommands.add(new CommandEntry("sleep <second>", context.getString(R.string.cmd_sleep_second), "sleep 5"));
        mCommands.add(new CommandEntry("sync", context.getString(R.string.cmd_sync)));
        mCommands.add(new CommandEntry("top", context.getString(R.string.cmd_top)));
        mCommands.add(new CommandEntry("top -n <number>", context.getString(R.string.cmd_top_n_number), "top -n1"));
        mCommands.add(new CommandEntry("whoami", context.getString(R.string.cmd_whoami)));
        mCommands.add(new CommandEntry("wm density", context.getString(R.string.cmd_wm_density)));
        mCommands.add(new CommandEntry("wm density reset", context.getString(R.string.cmd_wm_density_reset)));
        mCommands.add(new CommandEntry("wm size", context.getString(R.string.cmd_wm_size)));
        mCommands.add(new CommandEntry("wm size reset", context.getString(R.string.cmd_wm_size_reset)));

        mLocale = locale;
        mCommandList = Collections.unmodifiableList(mCommands);
        return mCommandList;
    }

    public static List<CommandEntry> getCommand(String command, Context context) {
        List<CommandEntry> mCommands = new ArrayList<>();
        for (CommandEntry commands: commandList(context)) {
            if (commands == null || commands.getTitle().startsWith(command)) {
                mCommands.add(commands);
            }
        }
        return mCommands;
    }

}