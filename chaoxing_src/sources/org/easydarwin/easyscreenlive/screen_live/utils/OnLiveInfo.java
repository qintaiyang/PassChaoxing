package org.easydarwin.easyscreenlive.screen_live.utils;

import android.os.Build;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class OnLiveInfo {
    public static final int INFO_CMD_ONLIVE = 1;
    public static final int INFO_CMD_SHARED_SCREEN = 2;
    public static final int PUSH_TYPE_MULTICAST = 1;
    public static final int PUSH_TYPE_UNMULTICAST = 0;
    private long delTime;
    private int cmd = 0;
    private String msg = "";
    private String devName = Build.MODEL;
    private int pushType = 0;
    private String URL = "";
    private String devType = "Android";
    private String srcIP = "";

    public int getCmd() {
        return this.cmd;
    }

    public long getDelTime() {
        return this.delTime;
    }

    public String getDevName() {
        return this.devName;
    }

    public String getDevType() {
        return this.devType;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getPushType() {
        return this.pushType;
    }

    public String getSrcIP() {
        return this.srcIP;
    }

    public String getURL() {
        return this.URL;
    }

    public void setCmd(int cmd) {
        this.cmd = cmd;
        if (cmd == 1) {
            this.msg = "设备在线";
        } else {
            if (cmd != 2) {
                return;
            }
            this.msg = "设备共享屏幕";
        }
    }

    public void setDelTime(long delTime) {
        this.delTime = delTime;
    }

    public void setDevName(String devName) {
        this.devName = devName;
    }

    public void setDevType(String devType) {
        this.devType = devType;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setPushType(int pushType) {
        this.pushType = pushType;
    }

    public void setSrcIP(String srcIP) {
        this.srcIP = srcIP;
    }

    public void setURL(String URL) {
        this.URL = URL;
    }
}
