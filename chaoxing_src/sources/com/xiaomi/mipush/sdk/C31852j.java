package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C32059hb;
import com.xiaomi.push.C32062he;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.EnumC32036gf;
import com.xiaomi.push.EnumC32046gp;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.mipush.sdk.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31852j {

    /* renamed from: a */
    private static volatile C31852j f121838a;

    /* renamed from: a */
    private final Context f121839a;

    /* renamed from: a */
    private static C31852j m128446a(Context context) {
        if (f121838a == null) {
            synchronized (C31852j.class) {
                try {
                    if (f121838a == null) {
                        f121838a = new C31852j(context);
                    }
                } finally {
                }
            }
        }
        return f121838a;
    }

    private C31852j(Context context) {
        this.f121839a = context.getApplicationContext();
    }

    /* renamed from: b */
    public static void m128450b(Context context, C32059hb c32059hb, boolean z11) {
        m128446a(context).m128449a(c32059hb, 2, z11);
    }

    /* renamed from: c */
    public static void m128451c(Context context, C32059hb c32059hb, boolean z11) {
        m128446a(context).m128449a(c32059hb, 3, z11);
    }

    /* renamed from: d */
    public static void m128452d(Context context, C32059hb c32059hb, boolean z11) {
        m128446a(context).m128449a(c32059hb, 4, z11);
    }

    /* renamed from: e */
    public static void m128453e(Context context, C32059hb c32059hb, boolean z11) {
        C31844b c31844bM128356a = C31844b.m128356a(context);
        if (!TextUtils.isEmpty(c31844bM128356a.m128375c()) && !TextUtils.isEmpty(c31844bM128356a.m128377d())) {
            if (c31844bM128356a.m128382f()) {
                m128446a(context).m128449a(c32059hb, 7, z11);
                return;
            } else {
                m128446a(context).m128449a(c32059hb, 5, z11);
                return;
            }
        }
        m128446a(context).m128449a(c32059hb, 6, z11);
    }

    /* renamed from: a */
    public static void m128448a(Context context, C32059hb c32059hb, boolean z11) {
        m128446a(context).m128449a(c32059hb, 1, z11);
    }

    /* renamed from: a */
    public static void m128447a(Context context, C32059hb c32059hb) {
        m128446a(context).m128449a(c32059hb, 0, true);
    }

    /* renamed from: a */
    private void m128449a(C32059hb c32059hb, int i11, boolean z11) {
        if (C32097j.m130562a(this.f121839a) || !C32097j.m130561a() || c32059hb == null || c32059hb.f123421a != EnumC32036gf.SendMessage || c32059hb.m130145a() == null || !z11) {
            return;
        }
        AbstractC31818b.m128227a("click to start activity result:" + String.valueOf(i11));
        C32062he c32062he = new C32062he(c32059hb.m130145a().m129977a(), false);
        c32062he.m130199c(EnumC32046gp.SDK_START_ACTIVITY.f123192a);
        c32062he.m130195b(c32059hb.m130152a());
        c32062he.m130203d(c32059hb.f123428b);
        HashMap map = new HashMap();
        c32062he.f123457a = map;
        map.put("result", String.valueOf(i11));
        C31863u.m128507a(this.f121839a).m128546a(c32062he, EnumC32036gf.Notification, false, false, null, true, c32059hb.f123428b, c32059hb.f123424a, true, false);
    }
}
