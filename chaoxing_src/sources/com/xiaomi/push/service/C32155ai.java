package com.xiaomi.push.service;

import android.util.Pair;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C32045go;
import com.xiaomi.push.C32047gq;
import com.xiaomi.push.C32060hc;
import com.xiaomi.push.C32061hd;
import com.xiaomi.push.C32220z;
import com.xiaomi.push.EnumC32042gl;
import com.xiaomi.push.EnumC32043gm;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.ai */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32155ai {
    /* renamed from: a */
    public static void m130822a(C32154ah c32154ah, C32061hd c32061hd) {
        AbstractC31818b.m128238b("OnlineConfigHelper", "-->updateNormalConfigs(): onlineConfig=", c32154ah, ", configMessage=", c32061hd);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C32045go c32045go : c32061hd.m130176a()) {
            arrayList.add(new Pair<>(c32045go.m129912a(), Integer.valueOf(c32045go.m129910a())));
            List<Pair<Integer, Object>> listM130820a = m130820a(c32045go.f123129a, false);
            if (!C32220z.m131263a(listM130820a)) {
                arrayList2.addAll(listM130820a);
            }
        }
        c32154ah.m130816a(arrayList, arrayList2);
        c32154ah.m130818b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.ai$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f123958a;

        /* renamed from: b */
        static final /* synthetic */ int[] f123959b;

        static {
            int[] iArr = new int[EnumC32043gm.values().length];
            f123959b = iArr;
            try {
                iArr[EnumC32043gm.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f123959b[EnumC32043gm.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f123959b[EnumC32043gm.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f123959b[EnumC32043gm.BOOLEAN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[EnumC32042gl.values().length];
            f123958a = iArr2;
            try {
                iArr2[EnumC32042gl.MISC_CONFIG.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f123958a[EnumC32042gl.PLUGIN_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: a */
    public static void m130821a(C32154ah c32154ah, C32060hc c32060hc) {
        AbstractC31818b.m128238b("OnlineConfigHelper", "-->updateCustomConfigs(): onlineConfig=", c32154ah, ", configMessage=", c32060hc);
        c32154ah.m130815a(m130820a(c32060hc.m130171a(), true));
        c32154ah.m130818b();
    }

    /* renamed from: a */
    public static int m130819a(C32154ah c32154ah, EnumC32042gl enumC32042gl) {
        return c32154ah.m130810a(enumC32042gl, AnonymousClass1.f123958a[enumC32042gl.ordinal()] != 1 ? 0 : 1);
    }

    /* renamed from: a */
    private static List<Pair<Integer, Object>> m130820a(List<C32047gq> list, boolean z11) {
        Pair pair;
        if (C32220z.m131263a(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (C32047gq c32047gq : list) {
            int iM129919a = c32047gq.m129919a();
            EnumC32043gm enumC32043gmM129898a = EnumC32043gm.m129898a(c32047gq.m129927b());
            if (enumC32043gmM129898a != null) {
                if (z11 && c32047gq.f123205a) {
                    arrayList.add(new Pair(Integer.valueOf(iM129919a), null));
                } else {
                    int i11 = AnonymousClass1.f123959b[enumC32043gmM129898a.ordinal()];
                    if (i11 == 1) {
                        pair = new Pair(Integer.valueOf(iM129919a), Integer.valueOf(c32047gq.m129930c()));
                    } else if (i11 == 2) {
                        pair = new Pair(Integer.valueOf(iM129919a), Long.valueOf(c32047gq.m129921a()));
                    } else if (i11 != 3) {
                        pair = i11 != 4 ? null : new Pair(Integer.valueOf(iM129919a), Boolean.valueOf(c32047gq.m129939g()));
                    } else {
                        pair = new Pair(Integer.valueOf(iM129919a), c32047gq.m129922a());
                    }
                    arrayList.add(pair);
                }
            }
        }
        return arrayList;
    }
}
