package com.alibaba.sdk.android.httpdns.p071m;

import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.m.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3858c {

    /* renamed from: a */
    private int f7653a = 300000;

    /* renamed from: a */
    private final HashMap<String, C3857b> f7654a = new HashMap<>();

    /* renamed from: a */
    public void m8396a(String str, String[] strArr, int[] iArr, String[] strArr2, int[] iArr2) {
        String strFixRegion = CommonUtil.fixRegion(str);
        this.f7654a.put(strFixRegion, new C3857b(strFixRegion, strArr, iArr, strArr2, iArr2));
    }

    /* renamed from: b */
    public int[] m8399b(String str) {
        C3857b c3857b = this.f7654a.get(CommonUtil.fixRegion(str));
        if (c3857b == null || c3857b.m8391a() + this.f7653a < System.currentTimeMillis()) {
            return null;
        }
        return c3857b.m8394b();
    }

    /* renamed from: a */
    public int[] m8397a(String str) {
        C3857b c3857b = this.f7654a.get(CommonUtil.fixRegion(str));
        if (c3857b == null || c3857b.m8391a() + this.f7653a < System.currentTimeMillis()) {
            return null;
        }
        return c3857b.m8392a();
    }

    /* renamed from: b */
    public String[] m8400b(String str) {
        C3857b c3857b = this.f7654a.get(CommonUtil.fixRegion(str));
        if (c3857b == null || c3857b.m8391a() + this.f7653a < System.currentTimeMillis()) {
            return null;
        }
        return c3857b.m8395b();
    }

    /* renamed from: a */
    public String[] m8398a(String str) {
        C3857b c3857b = this.f7654a.get(CommonUtil.fixRegion(str));
        if (c3857b == null || c3857b.m8391a() + this.f7653a < System.currentTimeMillis()) {
            return null;
        }
        return c3857b.m8393a();
    }
}
