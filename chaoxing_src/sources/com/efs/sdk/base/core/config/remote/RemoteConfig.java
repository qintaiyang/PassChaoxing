package com.efs.sdk.base.core.config.remote;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.secure.C25546a;
import com.efs.sdk.base.core.util.secure.EncodeUtil;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RemoteConfig {
    public static final double FULL_RATE = 100.0d;

    /* renamed from: a */
    String f97183a;
    public int mConfigVersion = -1;

    /* renamed from: b */
    String f97184b = "https://";

    /* renamed from: c */
    String f97185c = "errnewlog.umeng.com";

    /* renamed from: d */
    long f97186d = 480;

    /* renamed from: e */
    private Boolean f97187e = null;
    public Map<String, Double> mUploadSampleRateMap = new HashMap();
    public Map<String, String> mSDKConfigMap = new HashMap();
    public Map<String, Object> mStrategyMap = new HashMap();

    /* renamed from: a */
    public final void m104302a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.f97183a = str;
            String str2 = new String(C25546a.m104403a(EncodeUtil.base64Decode(str.getBytes()), ControllerCenter.getGlobalEnvStruct().getSecret().getBytes()));
            String[] strArrSplit = str2.split("\\|");
            if (strArrSplit.length <= 1) {
                return;
            }
            String str3 = strArrSplit[1];
            try {
                JSONArray jSONArray = new JSONArray(str2.substring(strArrSplit[0].length() + strArrSplit[1].length() + 2));
                this.mStrategyMap.put("rate", Integer.valueOf(Integer.parseInt(str3)));
                this.mStrategyMap.put("stra", jSONArray);
            } catch (JSONException e11) {
                throw new RuntimeException(e11);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private RemoteConfig() {
    }

    /* renamed from: a */
    public static RemoteConfig m104301a() {
        RemoteConfig remoteConfig = new RemoteConfig();
        if (ControllerCenter.getGlobalEnvStruct().isIntl()) {
            remoteConfig.f97185c = "errnewlogos.umeng.com";
            return remoteConfig;
        }
        remoteConfig.f97185c = "errnewlog.umeng.com";
        return remoteConfig;
    }

    /* renamed from: a */
    public final void m104303a(@NonNull Map<String, String> map) {
        double d11;
        if (map.containsKey("gate_way")) {
            String str = map.get("gate_way");
            if (!TextUtils.isEmpty(str)) {
                this.f97185c = str;
            }
        }
        if (map.containsKey("gate_way_https")) {
            String str2 = map.get("gate_way_https");
            if (!TextUtils.isEmpty(str2)) {
                this.f97184b = Boolean.parseBoolean(str2) ? "https://" : "http://";
            }
        }
        try {
            if (map.containsKey("updateInteval")) {
                String str3 = map.get("updateInteval");
                if (!TextUtils.isEmpty(str3)) {
                    this.f97186d = Long.parseLong(str3);
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key.startsWith("data_sampling_rate_") || key.startsWith("file_sampling_rate_")) {
                String strReplace = key.replace("data_sampling_rate_", "").replace("file_sampling_rate_", "");
                try {
                    d11 = Double.parseDouble(entry.getValue());
                } catch (Throwable unused) {
                    d11 = 100.0d;
                }
                map2.put(strReplace, Double.valueOf(d11));
            }
        }
        this.mUploadSampleRateMap = map2;
        this.mSDKConfigMap = map;
    }
}
