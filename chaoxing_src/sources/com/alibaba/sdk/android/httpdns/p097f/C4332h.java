package com.alibaba.sdk.android.httpdns.p097f;

import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.f.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4332h {

    /* renamed from: a */
    private long f9160a = 0;

    /* renamed from: a */
    private String f9161a;

    /* renamed from: a */
    public HashMap<String, String> m11456a(String str) {
        if (this.f9161a == null) {
            return null;
        }
        String string = Long.toString((System.currentTimeMillis() / 1000) + 600 + this.f9160a);
        try {
            String mD5String = CommonUtil.getMD5String(str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.f9161a + Constants.ACCEPT_TIME_SEPARATOR_SERVER + string);
            HashMap<String, String> map = new HashMap<>();
            map.put("t", string);
            map.put("s", mD5String);
            return map;
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m11457a(long j11) {
        this.f9160a = j11 - (System.currentTimeMillis() / 1000);
    }

    public C4332h(String str) {
        this.f9161a = str;
    }

    /* renamed from: a */
    public void m11458a(String str) {
        this.f9161a = str;
    }

    /* renamed from: a */
    public boolean m11459a() {
        return this.f9161a != null;
    }
}
