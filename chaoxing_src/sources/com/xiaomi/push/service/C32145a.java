package com.xiaomi.push.service;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C32030g;
import com.xiaomi.push.C32106r;
import com.xiaomi.push.service.C32153ag;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32145a {

    /* renamed from: a */
    private static final SparseArray<C32153ag.a<String, String, String>> f123917a = new SparseArray<C32153ag.a<String, String, String>>(6) { // from class: com.xiaomi.push.service.a.1
        {
            put(1, C32153ag.f123949g);
            put(2, C32153ag.f123948f);
            put(4, C32153ag.f123947e);
            put(8, C32153ag.f123944b);
            put(16, C32153ag.f123945c);
            put(32, C32153ag.f123950h);
        }
    };

    /* renamed from: a */
    private static int m130701a(String str, int i11) {
        return C32153ag.m130783a(C32106r.m130596a(), str, null, f123917a.get(i11));
    }

    /* renamed from: a */
    private static Bundle m130702a(String str) {
        return C32153ag.m130784a(C32106r.m130596a(), str, (String) null);
    }

    /* renamed from: a */
    public static int m130700a(Context context, String str) {
        int i11 = 0;
        if (context != null && !TextUtils.isEmpty(str)) {
            C32030g.b bVarM129810a = C32030g.m129810a(context, str, true);
            if (bVarM129810a == C32030g.b.ALLOWED) {
                i11 = 1;
            } else if (bVarM129810a == C32030g.b.NOT_ALLOWED) {
                i11 = 2;
            }
            if (C32153ag.m130796a()) {
                Bundle bundleM130702a = m130702a(str);
                C32153ag.a<String, String, String> aVar = C32153ag.f123949g;
                if (bundleM130702a.containsKey(aVar.f123953c)) {
                    i11 |= bundleM130702a.getBoolean(aVar.f123953c) ? 4 : 8;
                }
                C32153ag.a<String, String, String> aVar2 = C32153ag.f123947e;
                if (bundleM130702a.containsKey(aVar2.f123953c)) {
                    i11 |= bundleM130702a.getBoolean(aVar2.f123953c) ? 16 : 32;
                }
                C32153ag.a<String, String, String> aVar3 = C32153ag.f123948f;
                if (bundleM130702a.containsKey(aVar3.f123953c)) {
                    i11 |= bundleM130702a.getBoolean(aVar3.f123953c) ? 64 : 128;
                }
                C32153ag.a<String, String, String> aVar4 = C32153ag.f123944b;
                if (bundleM130702a.containsKey(aVar4.f123953c)) {
                    i11 |= bundleM130702a.getBoolean(aVar4.f123953c) ? 256 : 512;
                }
                C32153ag.a<String, String, String> aVar5 = C32153ag.f123945c;
                if (bundleM130702a.containsKey(aVar5.f123953c)) {
                    i11 |= bundleM130702a.getBoolean(aVar5.f123953c) ? 1024 : 2048;
                }
                C32153ag.a<String, String, String> aVar6 = C32153ag.f123950h;
                if (bundleM130702a.containsKey(aVar6.f123953c)) {
                    return i11 | (bundleM130702a.getBoolean(aVar6.f123953c) ? 4096 : 8192);
                }
                return i11;
            }
            int iM130701a = m130701a(str, 1);
            if (iM130701a == 1) {
                i11 |= 4;
            } else if (iM130701a == 0) {
                i11 |= 8;
            }
            int iM130701a2 = m130701a(str, 4);
            if (iM130701a2 == 1) {
                i11 |= 16;
            } else if (iM130701a2 == 0) {
                i11 |= 32;
            }
            int iM130701a3 = m130701a(str, 2);
            if (iM130701a3 == 1) {
                i11 |= 64;
            } else if (iM130701a3 == 0) {
                i11 |= 128;
            }
            int iM130701a4 = m130701a(str, 8);
            if (iM130701a4 == 1) {
                i11 |= 256;
            } else if (iM130701a4 == 0) {
                i11 |= 512;
            }
            int iM130701a5 = m130701a(str, 16);
            if (iM130701a5 == 1) {
                i11 |= 1024;
            } else if (iM130701a5 == 0) {
                i11 |= 2048;
            }
            int iM130701a6 = m130701a(str, 32);
            return iM130701a6 == 1 ? i11 | 4096 : iM130701a6 == 0 ? i11 | 8192 : i11;
        }
        AbstractC31818b.m128227a("context | packageName must not be null");
        return 0;
    }
}
