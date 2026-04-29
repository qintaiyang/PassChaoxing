package org.easydarwin.easyscreenlive.screen_live;

import android.content.Context;
import android.content.Intent;
import org.easydarwin.easyscreenlive.config.Config;
import org.easydarwin.easyscreenlive.screen_live.utils.Util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class LiveRtspConfig {
    public static final int DISABLE_AUDIO = 0;
    public static final int ENABLE_AUDIO = 1;
    public int pushdev = 0;
    public boolean isRunning = false;
    public String localIp = "";
    public String strName = "";
    public int port = 0;
    public String URL = "";
    public int enableAudio = 0;
    public String multicastIP = "";
    public int multicastPort = 0;
    public int multicastTTL = 7;
    public int enableMulticast = 0;
    public int bitRate = 1024;
    public int enableArq = 0;
    public int enableFec = 0;
    public int fecGroudSize = 10;
    public int fecParam = 40;
    public int frameRate = 0;
    public Intent capScreenIntent = null;
    public int capScreenCode = 0;

    public void intConfig(LiveRtspConfig config) {
        this.pushdev = config.pushdev;
        this.isRunning = config.isRunning;
        this.localIp = config.localIp;
        this.strName = config.strName;
        this.port = config.port;
        this.URL = config.URL;
        this.enableAudio = config.enableAudio;
        this.multicastIP = config.multicastIP;
        this.multicastPort = config.multicastPort;
        this.multicastTTL = config.multicastTTL;
        this.enableMulticast = config.enableMulticast;
        this.bitRate = config.bitRate;
        this.enableArq = config.enableArq;
        this.enableFec = config.enableFec;
        this.fecGroudSize = config.fecGroudSize;
        this.fecParam = config.fecParam;
        this.frameRate = config.frameRate;
        this.capScreenIntent = config.capScreenIntent;
        this.capScreenCode = config.capScreenCode;
    }

    public void initLiveRtspConfig(Context context) {
        this.port = Integer.parseInt(Config.getRtspPort(context));
        this.URL = Config.getRtspUrl(context);
        this.strName = Config.getStreamName(context);
        this.localIp = Util.getLocalIpAddress(context);
        this.enableAudio = Integer.parseInt(Config.getEnableAudio(context));
        this.enableMulticast = Integer.parseInt(Config.getLiveType(context));
        this.multicastIP = "239.255.42.42";
        this.multicastPort = Integer.parseInt(Config.getMulPort(context));
        this.multicastTTL = 7;
        this.bitRate = Config.getBitRate(context) * 1024;
        this.enableArq = Integer.parseInt(Config.getEnableArq(context));
        this.enableFec = Integer.parseInt(Config.getEnablefec(context));
        this.fecGroudSize = Config.getFecGroudSize(context);
        this.fecParam = Config.getFecParam(context);
        this.frameRate = Config.getEnableFrame(context);
    }
}
