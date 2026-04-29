package com.alibaba.sdk.android.httpdns.p064f;

import anet.channel.strategy.dispatch.DispatchConstants;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.f.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3806h {

    /* renamed from: a */
    private long f7433a = 0;

    /* renamed from: a */
    private String f7434a;

    /* renamed from: a */
    public HashMap<String, String> m8174a(String str) {
        if (this.f7434a == null) {
            return null;
        }
        String string = Long.toString((System.currentTimeMillis() / 1000) + 600 + this.f7433a);
        try {
            String mD5String = CommonUtil.getMD5String(str + "-" + this.f7434a + "-" + string);
            HashMap<String, String> map = new HashMap<>();
            map.put(DispatchConstants.TIMESTAMP, string);
            map.put("s", mD5String);
            return map;
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m8175a(long j9) {
        this.f7433a = j9 - (System.currentTimeMillis() / 1000);
    }

    public C3806h(String str) {
        this.f7434a = str;
    }

    /* renamed from: a */
    public void m8176a(String str) {
        this.f7434a = str;
    }

    /* renamed from: a */
    public boolean m8177a() {
        return this.f7434a != null;
    }
}
