package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31897bb;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.aj */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32156aj {

    /* renamed from: a */
    private static long f123960a = 0;

    /* renamed from: a */
    private static String f123961a = "";

    /* renamed from: a */
    public static String m130823a() {
        if (TextUtils.isEmpty(f123961a)) {
            f123961a = C31897bb.m128759a(4);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f123961a);
        long j11 = f123960a;
        f123960a = 1 + j11;
        sb2.append(j11);
        return sb2.toString();
    }

    /* renamed from: b */
    public static String m130825b() {
        return C31897bb.m128759a(32);
    }

    /* renamed from: a */
    public static String m130824a(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 32) {
            return str;
        }
        try {
            return "BlockId_" + str.substring(8);
        } catch (Exception e11) {
            AbstractC31818b.m128241d("Exception occurred when filtering registration packet id for log. " + e11);
            return "UnexpectedId";
        }
    }
}
