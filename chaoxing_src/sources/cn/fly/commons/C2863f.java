package cn.fly.commons;

import android.content.Context;
import android.text.TextUtils;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.p053b.C2933c;
import cn.fly.tools.utils.AbstractC3003d;
import cn.fly.tools.utils.AbstractRunnableC3008i;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: cn.fly.commons.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C2863f {

    /* renamed from: a */
    static volatile String f3338a;

    /* renamed from: b */
    private static volatile Boolean f3339b;

    /* renamed from: c */
    private static volatile String f3340c;

    /* renamed from: d */
    private static volatile boolean f3341d;

    /* renamed from: e */
    private static HashSet<String> f3342e = new HashSet<>();

    /* renamed from: f */
    private static final C2785a f3343f = new C2785a();

    /* renamed from: b */
    public static String m3523b() {
        if (m3521a()) {
            return null;
        }
        if (TextUtils.isEmpty(f3338a)) {
            String strM2943a = m3526d().m2943a();
            if (!TextUtils.isEmpty(strM2943a) && TextUtils.isEmpty(f3338a)) {
                f3338a = strM2943a;
            }
        }
        return f3338a;
    }

    /* renamed from: a */
    public static boolean m3521a() {
        return !C2811c.m3262b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static C2785a m3526d() {
        return f3343f;
    }

    /* renamed from: a */
    public static String m3519a(Context context) {
        return C2933c.m4413a(context).m4418d().mo4251ap();
    }

    /* renamed from: a */
    public static synchronized String m3520a(FlyProduct flyProduct) {
        HashMap<String, Object> mapM3524b = m3524b(flyProduct);
        if (mapM3524b == null) {
            return null;
        }
        return (String) mapM3524b.get(NetCommunicator.KEY_DUID);
    }

    /* renamed from: b */
    public static synchronized HashMap<String, Object> m3524b(final FlyProduct flyProduct) {
        boolean z9;
        HashMap<String, Object> map;
        if (flyProduct != null) {
            try {
                C2805ad.m3129a(flyProduct);
                boolean zContains = f3342e.contains(flyProduct.getProductTag());
                z9 = !zContains;
                if (!zContains) {
                    f3342e.add(flyProduct.getProductTag());
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z9 = false;
        }
        if (TextUtils.isEmpty(f3338a)) {
            f3338a = m3526d().m2945b();
            z9 = true;
        }
        FlyLog.getInstance().m4628d("aut pro: " + flyProduct + ", ndReg: " + z9 + ", hsReged: " + f3341d, new Object[0]);
        if (z9 || !f3341d) {
            C2804ac.f3080a.execute(new AbstractRunnableC3008i() { // from class: cn.fly.commons.f.1
                @Override // cn.fly.tools.utils.AbstractRunnableC3008i
                /* renamed from: a */
                public void mo2871a() {
                    if (C2811c.m3254a(C2870m.m3590a("002Vfefk"))) {
                        boolean unused = C2863f.f3341d = true;
                        if (!C2811c.m3274e()) {
                            int i9 = 0;
                            while (i9 < 5) {
                                i9++;
                                try {
                                    Thread.sleep(5000L);
                                    if (C2811c.m3274e()) {
                                        break;
                                    }
                                } catch (Throwable unused2) {
                                }
                            }
                        }
                        if (C2811c.m3274e()) {
                            C2863f.m3526d().m2944a(flyProduct, new AbstractC3003d<Void>() { // from class: cn.fly.commons.f.1.1
                                @Override // cn.fly.tools.utils.AbstractC3003d
                                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                public void mo3001a(Void r12) {
                                }
                            });
                        }
                    }
                }
            });
        }
        if (f3339b == null) {
            String strM3160b = C2806ae.m3141b().m3160b("key_curr_passed_duid", (String) null);
            f3340c = strM3160b;
            if (!TextUtils.isEmpty(strM3160b) && !strM3160b.equals(f3338a)) {
                f3339b = Boolean.TRUE;
            } else {
                f3339b = Boolean.FALSE;
            }
        }
        C2806ae.m3141b().m3153a("key_curr_passed_duid", f3338a);
        map = new HashMap<>();
        map.put(NetCommunicator.KEY_DUID, f3338a);
        Boolean bool = f3339b;
        bool.booleanValue();
        map.put(NetCommunicator.KEY_IS_MODIFIED, bool);
        map.put(NetCommunicator.KEY_DUID_PREVIOUS, f3340c);
        return map;
    }
}
