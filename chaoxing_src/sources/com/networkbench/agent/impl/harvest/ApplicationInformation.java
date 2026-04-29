package com.networkbench.agent.impl.harvest;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.PrivacyDataType;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p400f.C29330b;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ApplicationInformation extends HarvestableArray {
    public static final String CHANNEL_ID_NAME = "NBS_CHANNEL";
    private PackageManager packageManager;
    private static final InterfaceC29242e log = C29243f.m117462a();
    public static final String CHANNEL_ID_DEFAULT_NAME = "TINGYUN_UNKNOWN";
    public static String customSetChannelId = CHANNEL_ID_DEFAULT_NAME;
    private String packageId = "";
    private String sdkBuildId = NBSAgent.getBuildId();
    private String appName = "";
    private String appVersion = "";
    private String channelId = customSetChannelId;

    private void configureJsonArrayWithAppInfo(JsonArray jsonArray) {
        jsonArray.add(new JsonPrimitive(this.packageId));
        jsonArray.add(new JsonPrimitive(this.appName));
        jsonArray.add(new JsonPrimitive(this.appVersion));
    }

    private void generateAppName() {
        this.appName = C29330b.m118055a(PrivacyDataType.PrivacyDataAppName);
    }

    private void generateAppVersion() {
        this.packageId = C29330b.m118055a(PrivacyDataType.PrivacyDataBundleId);
        String strM118055a = C29330b.m118055a(PrivacyDataType.PrivacyDataAppVersion);
        if (!TextUtils.isEmpty(strM118055a)) {
            strM118055a = C29705p.m119822v().f112310j;
        }
        this.appVersion = strM118055a;
    }

    private String getChannelIdFromManifest() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            applicationInfo = this.packageManager.getApplicationInfo(C29705p.m119822v().m119833K().getPackageName(), 128);
            bundle = applicationInfo.metaData;
        } catch (Throwable th2) {
            log.mo117461e(th2.toString());
        }
        if (bundle != null) {
            return bundle.getString(CHANNEL_ID_NAME) == null ? "" : applicationInfo.metaData.getString(CHANNEL_ID_NAME);
        }
        log.mo117454a(" not configure the channelID  in the AndroidManifest");
        return "";
    }

    private String getChannelIdStr() {
        return this.channelId.equalsIgnoreCase(CHANNEL_ID_DEFAULT_NAME) ? getChannelIdFromManifest() : this.channelId;
    }

    private boolean isValidChannelId(String str) {
        if (!str.matches("[0-9]+") && str.length() <= 256 && !CHANNEL_ID_DEFAULT_NAME.equalsIgnoreCase(str)) {
            return true;
        }
        log.mo117461e("channelId is invalid:" + str);
        return false;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        configureJsonArrayWithAppInfo(jsonArray);
        jsonArray.add(new JsonPrimitive(this.sdkBuildId));
        optional(this.channelId);
        jsonArray.add(new JsonPrimitive(this.channelId));
        return jsonArray;
    }

    public JsonArray asSocketJsonArray() {
        JsonArray jsonArray = new JsonArray();
        configureJsonArrayWithAppInfo(jsonArray);
        jsonArray.add(new JsonPrimitive("agent-android"));
        jsonArray.add(new JsonPrimitive(NBSAgent.getVersion()));
        jsonArray.add(new JsonPrimitive(this.sdkBuildId));
        optional(this.channelId);
        jsonArray.add(new JsonPrimitive(this.channelId));
        return jsonArray;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public String getPackageId() {
        return this.packageId;
    }

    public ApplicationInformation(Context context) {
        this.packageManager = context.getPackageManager();
    }

    private void generateChannel() {
        String strTrim = getChannelIdStr().trim();
        this.channelId = strTrim;
        if (!isValidChannelId(strTrim)) {
            this.channelId = "";
        }
    }

    public void generateAppInfo() {
        generateAppVersion();
        generateAppName();
        generateChannel();
    }

    public void generateData() {
        generateAppVersion();
        generateAppName();
    }
}
