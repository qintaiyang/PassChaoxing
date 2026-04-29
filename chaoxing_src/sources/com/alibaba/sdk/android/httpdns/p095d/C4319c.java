package com.alibaba.sdk.android.httpdns.p095d;

import com.alibaba.sdk.android.httpdns.p094c.C4314b;
import com.alibaba.sdk.android.httpdns.p107p.C4396a;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.d.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4319c {

    /* renamed from: a */
    private static final int[] f9082a = null;

    /* renamed from: b */
    private static final int[] f9084b = null;

    /* renamed from: a */
    private static final String[] f9083a = {"47.89.80.182", "47.246.146.77"};

    /* renamed from: b */
    private static final String[] f9085b = {"2404:2280:3000::176", "2404:2280:3000::188"};

    /* renamed from: c */
    private static final String[] f9086c = {"resolvers-de.httpdns.aliyuncs.com"};

    /* renamed from: d */
    private static final String[] f9087d = {"resolvers-de.httpdns.aliyuncs.com"};

    /* renamed from: a */
    public static C4314b m11388a() {
        return new C4314b(f9083a, f9082a, f9085b, f9084b, SocializeProtocolConstants.PROTOCOL_KEY_DE);
    }

    /* renamed from: b */
    public static C4314b m11389b() {
        String[] strArr = f9086c;
        int[] iArr = C4396a.f9421a;
        return new C4314b(strArr, iArr, f9087d, iArr, SocializeProtocolConstants.PROTOCOL_KEY_DE);
    }
}
