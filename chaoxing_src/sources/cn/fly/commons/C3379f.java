package cn.fly.commons;

import android.content.Context;
import android.text.TextUtils;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.p086b.C3449c;
import cn.fly.tools.utils.AbstractC3519d;
import cn.fly.tools.utils.AbstractRunnableC3524i;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: cn.fly.commons.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C3379f {

    /* renamed from: a */
    static volatile String f5045a;

    /* renamed from: b */
    private static volatile Boolean f5046b;

    /* renamed from: c */
    private static volatile String f5047c;

    /* renamed from: d */
    private static volatile boolean f5048d;

    /* renamed from: e */
    private static HashSet<String> f5049e = new HashSet<>();

    /* renamed from: f */
    private static final C3301a f5050f = new C3301a();

    /* renamed from: b */
    public static String m6814b() {
        if (m6812a()) {
            return null;
        }
        if (TextUtils.isEmpty(f5045a)) {
            String strM6234a = m6817d().m6234a();
            if (!TextUtils.isEmpty(strM6234a) && TextUtils.isEmpty(f5045a)) {
                f5045a = strM6234a;
            }
        }
        return f5045a;
    }

    /* renamed from: a */
    public static boolean m6812a() {
        return !C3327c.m6553b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static C3301a m6817d() {
        return f5050f;
    }

    /* renamed from: a */
    public static String m6810a(Context context) {
        return C3449c.m7704a(context).m7709d().mo7542ap();
    }

    /* renamed from: a */
    public static synchronized String m6811a(FlyProduct flyProduct) {
        HashMap<String, Object> mapM6815b = m6815b(flyProduct);
        if (mapM6815b == null) {
            return null;
        }
        return (String) mapM6815b.get(NetCommunicator.KEY_DUID);
    }

    /* renamed from: b */
    public static synchronized HashMap<String, Object> m6815b(final FlyProduct flyProduct) {
        boolean z11;
        HashMap<String, Object> map;
        if (flyProduct != null) {
            try {
                C3321ad.m6420a(flyProduct);
                boolean zContains = f5049e.contains(flyProduct.getProductTag());
                z11 = !zContains;
                if (!zContains) {
                    f5049e.add(flyProduct.getProductTag());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            z11 = false;
        }
        if (TextUtils.isEmpty(f5045a)) {
            f5045a = m6817d().m6236b();
            z11 = true;
        }
        FlyLog.getInstance().m7919d("aut pro: " + flyProduct + ", ndReg: " + z11 + ", hsReged: " + f5048d, new Object[0]);
        if (z11 || !f5048d) {
            C3320ac.f4787a.execute(new AbstractRunnableC3524i() { // from class: cn.fly.commons.f.1
                @Override // cn.fly.tools.utils.AbstractRunnableC3524i
                /* renamed from: a */
                public void mo6162a() {
                    if (C3327c.m6545a(C3386m.m6881a("002Vfefk"))) {
                        boolean unused = C3379f.f5048d = true;
                        if (!C3327c.m6565e()) {
                            int i11 = 0;
                            while (i11 < 5) {
                                i11++;
                                try {
                                    Thread.sleep(5000L);
                                    if (C3327c.m6565e()) {
                                        break;
                                    }
                                } catch (Throwable unused2) {
                                }
                            }
                        }
                        if (C3327c.m6565e()) {
                            C3379f.m6817d().m6235a(flyProduct, new AbstractC3519d<Void>() { // from class: cn.fly.commons.f.1.1
                                @Override // cn.fly.tools.utils.AbstractC3519d
                                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                public void mo6292a(Void r12) {
                                }
                            });
                        }
                    }
                }
            });
        }
        if (f5046b == null) {
            String strM6451b = C3322ae.m6432b().m6451b("key_curr_passed_duid", (String) null);
            f5047c = strM6451b;
            if (!TextUtils.isEmpty(strM6451b) && !strM6451b.equals(f5045a)) {
                f5046b = Boolean.TRUE;
            } else {
                f5046b = Boolean.FALSE;
            }
        }
        C3322ae.m6432b().m6444a("key_curr_passed_duid", f5045a);
        map = new HashMap<>();
        map.put(NetCommunicator.KEY_DUID, f5045a);
        Boolean bool = f5046b;
        bool.booleanValue();
        map.put(NetCommunicator.KEY_IS_MODIFIED, bool);
        map.put(NetCommunicator.KEY_DUID_PREVIOUS, f5047c);
        return map;
    }
}
