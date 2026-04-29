package com.xiaomi.push.service;

import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C32062he;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.C32106r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32187g {

    /* renamed from: a */
    private static a f124129a;

    /* renamed from: a */
    private static b f124130a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.g$a */
    public interface a {
        /* renamed from: a */
        boolean m130984a(C32062he c32062he);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.g$b */
    public interface b {
    }

    /* renamed from: a */
    public static void m130982a(b bVar) {
        f124130a = bVar;
    }

    /* renamed from: a */
    public static boolean m130983a(C32062he c32062he) {
        if (f124129a == null || c32062he == null) {
            AbstractC31818b.m128227a("rc params is null, not cpra");
            return false;
        }
        if (C32097j.m130562a(C32106r.m130596a())) {
            return f124129a.m130984a(c32062he);
        }
        AbstractC31818b.m128227a("rc app not permission to cpra");
        return false;
    }
}
