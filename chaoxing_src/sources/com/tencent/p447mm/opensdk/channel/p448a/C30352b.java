package com.tencent.p447mm.opensdk.channel.p448a;

import com.tencent.p447mm.opensdk.utils.C30371b;

/* renamed from: com.tencent.mm.opensdk.channel.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30352b {
    /* renamed from: a */
    public static byte[] m122964a(String str, int i11, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        if (str != null) {
            stringBuffer.append(str);
        }
        stringBuffer.append(i11);
        stringBuffer.append(str2);
        stringBuffer.append("mMcShCsTr");
        return C30371b.m122985c(stringBuffer.toString().substring(1, 9).getBytes()).getBytes();
    }
}
