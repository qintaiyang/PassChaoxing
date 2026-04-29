package com.alibaba.sdk.android.httpdns.p104m;

import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.m.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4384c {

    /* renamed from: a */
    private int f9380a = 300000;

    /* renamed from: a */
    private final HashMap<String, C4383b> f9381a = new HashMap<>();

    /* renamed from: a */
    public void m11678a(String str, String[] strArr, int[] iArr, String[] strArr2, int[] iArr2) {
        String strFixRegion = CommonUtil.fixRegion(str);
        this.f9381a.put(strFixRegion, new C4383b(strFixRegion, strArr, iArr, strArr2, iArr2));
    }

    /* renamed from: b */
    public int[] m11681b(String str) {
        C4383b c4383b = this.f9381a.get(CommonUtil.fixRegion(str));
        if (c4383b == null || c4383b.m11673a() + this.f9380a < System.currentTimeMillis()) {
            return null;
        }
        return c4383b.m11676b();
    }

    /* renamed from: a */
    public int[] m11679a(String str) {
        C4383b c4383b = this.f9381a.get(CommonUtil.fixRegion(str));
        if (c4383b == null || c4383b.m11673a() + this.f9380a < System.currentTimeMillis()) {
            return null;
        }
        return c4383b.m11674a();
    }

    /* renamed from: b */
    public String[] m11682b(String str) {
        C4383b c4383b = this.f9381a.get(CommonUtil.fixRegion(str));
        if (c4383b == null || c4383b.m11673a() + this.f9380a < System.currentTimeMillis()) {
            return null;
        }
        return c4383b.m11677b();
    }

    /* renamed from: a */
    public String[] m11680a(String str) {
        C4383b c4383b = this.f9381a.get(CommonUtil.fixRegion(str));
        if (c4383b == null || c4383b.m11673a() + this.f9380a < System.currentTimeMillis()) {
            return null;
        }
        return c4383b.m11675a();
    }
}
