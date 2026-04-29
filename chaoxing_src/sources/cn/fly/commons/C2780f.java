package cn.fly.commons;

import android.content.Context;
import android.text.TextUtils;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: cn.fly.commons.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C2780f {

    /* renamed from: a */
    static volatile String f3096a;

    /* renamed from: b */
    private static volatile Boolean f3097b;

    /* renamed from: c */
    private static volatile String f3098c;

    /* renamed from: d */
    private static volatile boolean f3099d;

    /* renamed from: e */
    private static HashSet<String> f3100e = new HashSet<>();

    /* renamed from: f */
    private static final C2702a f3101f = new C2702a();

    /* renamed from: b */
    public static String m3244b() {
        if (m3242a()) {
            return null;
        }
        if (TextUtils.isEmpty(f3096a)) {
            String strM2638a = m3247d().m2638a();
            if (!TextUtils.isEmpty(strM2638a) && TextUtils.isEmpty(f3096a)) {
                f3096a = strM2638a;
            }
        }
        return f3096a;
    }

    /* renamed from: a */
    public static boolean m3242a() {
        return !C2728c.m2974b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static C2702a m3247d() {
        return f3101f;
    }

    /* renamed from: a */
    public static String m3240a(Context context) {
        return cn.fly.tools.b.c.a(context).d().ap();
    }

    /* renamed from: a */
    public static synchronized String m3241a(FlyProduct flyProduct) {
        HashMap<String, Object> mapM3245b = m3245b(flyProduct);
        if (mapM3245b == null) {
            return null;
        }
        return (String) mapM3245b.get(NetCommunicator.KEY_DUID);
    }

    /* renamed from: b */
    public static synchronized HashMap<String, Object> m3245b(final FlyProduct flyProduct) {
        boolean z;
        HashMap<String, Object> map;
        if (flyProduct != null) {
            try {
                C2722ad.m2834a(flyProduct);
                boolean zContains = f3100e.contains(flyProduct.getProductTag());
                z = !zContains;
                if (!zContains) {
                    f3100e.add(flyProduct.getProductTag());
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z = false;
        }
        if (TextUtils.isEmpty(f3096a)) {
            f3096a = m3247d().m2640b();
            z = true;
        }
        FlyLog.getInstance().d("aut pro: " + flyProduct + ", ndReg: " + z + ", hsReged: " + f3099d, new Object[0]);
        if (z || !f3099d) {
            C2721ac.f2838a.execute(new cn.fly.tools.utils.i() { // from class: cn.fly.commons.f.1
                /* renamed from: a */
                public void m3248a() {
                    if (C2728c.m2966a(C2787m.m3318a("002Vfefk"))) {
                        boolean unused = C2780f.f3099d = true;
                        if (!C2728c.m2986e()) {
                            int i2 = 0;
                            while (i2 < 5) {
                                i2++;
                                try {
                                    Thread.sleep(5000L);
                                    if (C2728c.m2986e()) {
                                        break;
                                    }
                                } catch (Throwable unused2) {
                                }
                            }
                        }
                        if (C2728c.m2986e()) {
                            C2780f.m3247d().m2639a(flyProduct, new cn.fly.tools.utils.d<Void>() { // from class: cn.fly.commons.f.1.1
                                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                                public void m3249a(Void r1) {
                                }
                            });
                        }
                    }
                }
            });
        }
        if (f3097b == null) {
            String strM2866b = C2723ae.m2847b().m2866b("key_curr_passed_duid", (String) null);
            f3098c = strM2866b;
            if (!TextUtils.isEmpty(strM2866b) && !strM2866b.equals(f3096a)) {
                f3097b = Boolean.TRUE;
            } else {
                f3097b = Boolean.FALSE;
            }
        }
        C2723ae.m2847b().m2859a("key_curr_passed_duid", f3096a);
        map = new HashMap<>();
        map.put(NetCommunicator.KEY_DUID, f3096a);
        Boolean bool = f3097b;
        bool.booleanValue();
        map.put("isModified", bool);
        map.put("duidPrevious", f3098c);
        return map;
    }
}
