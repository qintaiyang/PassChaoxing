package com.alibaba.sdk.android.utils;

import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AlicloudTracker {

    /* renamed from: a */
    private C4417a f9460a;

    /* renamed from: a */
    private String f9461a;

    /* renamed from: a */
    private Map<String, String> f9462a = new HashMap();

    /* renamed from: b */
    private String f9463b;

    public void sendCustomHit(String str, long j11, Map<String, String> map) {
        try {
            if (this.f9460a == null) {
                Log.e("AlicloudTracker", "dataTracker is null, can not sendCustomHit");
                return;
            }
            if (map == null) {
                map = new HashMap<>();
            }
            map.putAll(this.f9462a);
            map.put("sdkId", this.f9461a);
            map.put("sdkVersion", this.f9463b);
            this.f9460a.sendCustomHit(this.f9461a + "_" + str, j11, map);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public AlicloudTracker(C4417a c4417a, String str, String str2) {
        this.f9460a = c4417a;
        this.f9461a = str;
        this.f9463b = str2;
    }

    public void removeGlobalProperty(String str) {
        if (!TextUtils.isEmpty(str) && this.f9462a.containsKey(str)) {
            this.f9462a.remove(str);
        } else {
            Log.e("AlicloudTracker", "key is null or key is empty,please check it!");
        }
    }

    public void setGlobalProperty(String str, String str2) {
        if (!TextUtils.isEmpty(str) && str2 != null) {
            if (this.f9462a.containsKey(str)) {
                this.f9462a.remove(str);
            }
            this.f9462a.put(str, str2);
            return;
        }
        Log.e("AlicloudTracker", "key is null or key is empty or value is null,please check it!");
    }

    public void sendCustomHit(String str, Map<String, String> map) {
        sendCustomHit(str, 0L, map);
    }
}
