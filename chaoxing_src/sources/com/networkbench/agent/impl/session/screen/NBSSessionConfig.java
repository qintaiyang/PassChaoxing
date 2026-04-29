package com.networkbench.agent.impl.session.screen;

import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.util.C29677ab;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSSessionConfig {
    private static final String TAG = "NBSAgent.NBSSessionConfig";
    private static NBSSessionConfig instance;
    public boolean maskImageEnabled;
    public boolean maskInputEnabled;
    public String maskPageBlacklist;
    public boolean maskTextEnabled;
    public String maskViewIdBlacklist;
    public int replayCacheSize;
    public int replayQuality;
    public int replayThreshold;
    public int replayUploadType;

    private NBSSessionConfig(int i11, int i12, int i13, int i14, Boolean bool, Boolean bool2, Boolean bool3, String str, String str2) {
        this.maskInputEnabled = false;
        this.maskTextEnabled = false;
        this.maskImageEnabled = false;
        this.maskPageBlacklist = "";
        this.maskViewIdBlacklist = "";
        this.replayThreshold = i11;
        this.replayQuality = i12;
        this.replayUploadType = i13;
        this.replayCacheSize = i14;
        this.maskInputEnabled = bool.booleanValue();
        this.maskTextEnabled = bool2.booleanValue();
        this.maskImageEnabled = bool3.booleanValue();
        this.maskPageBlacklist = str;
        this.maskViewIdBlacklist = str2;
        addMaskInfo();
        Logger.debug(TAG, "sessionConfig init in NBSSessionConfig private, info is:" + this);
    }

    private int check(int i11, int i12, int i13) {
        return (i11 <= 0 || i11 > i13) ? i12 : i11;
    }

    public static NBSSessionConfig getInstance() throws NullPointerException {
        if (instance == null) {
            synchronized (NBSSessionConfig.class) {
                try {
                    if (instance == null) {
                        new C29677ab(C29705p.m119822v().m119833K()).m119469a();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public static void initInstance(int i11, int i12, int i13, int i14, Boolean bool, Boolean bool2, Boolean bool3, String str, String str2) {
        if (instance == null) {
            instance = new NBSSessionConfig(i11, i12, i13, i14, bool, bool2, bool3, str, str2);
        }
    }

    public int getReplayCacheSize() {
        return this.replayCacheSize;
    }

    public int getReplayQuality() {
        int i11 = this.replayQuality;
        if (i11 == 0) {
            return 180;
        }
        return i11;
    }

    public int getReplayThreshold() {
        return this.replayThreshold;
    }

    public int getReplayUploadType() {
        return this.replayUploadType;
    }

    public String toString() {
        return "NBSSessionConfig{replayThreshold=" + this.replayThreshold + ", replayQuality=" + this.replayQuality + ", replayUploadType=" + this.replayUploadType + ", replayCacheSize=" + this.replayCacheSize + ", maskInputEnabled=" + this.maskInputEnabled + ", maskTextEnabled=" + this.maskTextEnabled + ", maskImageEnabled=" + this.maskImageEnabled + ", maskPageBlacklist=" + this.maskPageBlacklist + ", maskViewIdBlacklist=" + this.maskViewIdBlacklist + '}';
    }

    private void addMaskInfo() {
        NBSScreenRecordControl.getInstance().maskConfiguredView(this.maskInputEnabled, this.maskTextEnabled, this.maskImageEnabled);
        NBSScreenRecordControl.getInstance().maskConfigurePageName(this.maskPageBlacklist);
        NBSScreenRecordControl.getInstance().maskConfigureViewIdList(this.maskViewIdBlacklist);
    }

    public NBSSessionConfig() {
        this.replayThreshold = 5;
        this.replayQuality = 0;
        this.replayUploadType = 0;
        this.replayCacheSize = 10;
        this.maskInputEnabled = false;
        this.maskTextEnabled = false;
        this.maskImageEnabled = false;
        this.maskPageBlacklist = "";
        this.maskViewIdBlacklist = "";
    }

    public NBSSessionConfig(JSONObject jSONObject) {
        this.replayThreshold = 5;
        this.replayQuality = 0;
        this.replayUploadType = 0;
        this.replayCacheSize = 10;
        this.maskInputEnabled = false;
        this.maskTextEnabled = false;
        this.maskImageEnabled = false;
        this.maskPageBlacklist = "";
        this.maskViewIdBlacklist = "";
        try {
            this.replayUploadType = check(jSONObject.getInt(ConfigurationName.REPLAYUPLOADTYPE), this.replayUploadType, 1);
            this.replayCacheSize = check(jSONObject.getInt(ConfigurationName.REPLAYCACHESIZE), this.replayCacheSize, 1024);
            int iCheck = check(jSONObject.getInt(ConfigurationName.REPLAYQUALITY), this.replayQuality, 2);
            if (iCheck == 0) {
                this.replayQuality = 180;
            } else if (iCheck == 1) {
                this.replayQuality = 240;
            } else if (iCheck == 2) {
                this.replayQuality = 360;
            } else {
                this.replayQuality = 180;
            }
            this.maskInputEnabled = jSONObject.optBoolean(ConfigurationName.MASK_INPUT_ENABLED, this.maskInputEnabled);
            this.maskImageEnabled = jSONObject.optBoolean(ConfigurationName.MASK_IMAGE_ENABLED, this.maskImageEnabled);
            this.maskTextEnabled = jSONObject.optBoolean(ConfigurationName.MASK_TEXT_ENABLED, this.maskTextEnabled);
            this.maskViewIdBlacklist = jSONObject.optString(ConfigurationName.MASK_VIEWID_BLACKLIST, "");
            this.maskPageBlacklist = jSONObject.optString(ConfigurationName.MASK_PAGE_BLACKLIST, "");
            addMaskInfo();
            Logger.debug(TAG, "sessionConfig init in NBSSessionConfig public, info is:" + this);
        } catch (Throwable unused) {
        }
    }
}
