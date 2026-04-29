package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C32059hb;
import com.xiaomi.push.C32062he;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32209v {

    /* renamed from: a */
    private static a f124219a;

    /* renamed from: a */
    private static b f124220a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.v$a */
    public interface a {
        /* renamed from: a */
        Map<String, String> m131159a(Context context, C32059hb c32059hb);

        /* renamed from: a */
        void m131160a(Context context, C32059hb c32059hb);

        /* renamed from: a */
        void m131161a(Context context, C32059hb c32059hb, C32062he c32062he);

        /* renamed from: a */
        boolean m131162a(Context context, C32059hb c32059hb, boolean z11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.v$b */
    public interface b {
        /* renamed from: a */
        void m131163a(C32059hb c32059hb);

        /* renamed from: a */
        void m131164a(String str);

        /* renamed from: a */
        boolean m131165a(C32059hb c32059hb);
    }

    /* renamed from: a */
    public static void m131154a(Context context, C32059hb c32059hb, C32062he c32062he) {
        a aVar = f124219a;
        if (aVar == null) {
            AbstractC31818b.m128241d("The Listener of EventProcessor must be set. Please check extension plugin initialization.");
        } else {
            aVar.m131161a(context, c32059hb, c32062he);
        }
    }

    /* renamed from: a */
    public static boolean m131157a(Context context, C32059hb c32059hb, boolean z11) {
        a aVar = f124219a;
        if (aVar != null && c32059hb != null) {
            return aVar.m131162a(context, c32059hb, z11);
        }
        AbstractC31818b.m128227a("pepa judement listener or container is null");
        return false;
    }

    /* renamed from: a */
    public static void m131153a(Context context, C32059hb c32059hb) {
        a aVar = f124219a;
        if (aVar != null && c32059hb != null) {
            aVar.m131160a(context, c32059hb);
        } else {
            AbstractC31818b.m128227a("handle msg wrong");
        }
    }

    /* renamed from: a */
    public static Map<String, String> m131152a(Context context, C32059hb c32059hb) {
        a aVar = f124219a;
        if (aVar != null && c32059hb != null) {
            return aVar.m131159a(context, c32059hb);
        }
        AbstractC31818b.m128227a("pepa listener or container is null");
        return null;
    }

    /* renamed from: a */
    public static boolean m131158a(C32059hb c32059hb) {
        b bVar = f124220a;
        if (bVar != null && c32059hb != null) {
            return bVar.m131165a(c32059hb);
        }
        AbstractC31818b.m128227a("pepa handleReceiveMessage is null");
        return false;
    }

    /* renamed from: a */
    public static void m131155a(C32059hb c32059hb) {
        b bVar = f124220a;
        if (bVar != null && c32059hb != null) {
            bVar.m131163a(c32059hb);
        } else {
            AbstractC31818b.m128227a("pepa clearMessage is null");
        }
    }

    /* renamed from: a */
    public static void m131156a(String str) {
        b bVar = f124220a;
        if (bVar != null && str != null) {
            bVar.m131164a(str);
        } else {
            AbstractC31818b.m128227a("pepa clearMessage is null");
        }
    }
}
