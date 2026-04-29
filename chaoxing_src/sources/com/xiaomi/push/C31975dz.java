package com.xiaomi.push;

import android.content.Context;
import android.content.pm.ServiceInfo;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.service.XMJobService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.dz */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31975dz {

    /* renamed from: a */
    private static a f122485a;

    /* renamed from: a */
    private static final String f122486a = XMJobService.class.getCanonicalName();

    /* renamed from: a */
    private static int f122484a = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.dz$a */
    public interface a {
        /* renamed from: a */
        void mo129464a();

        /* renamed from: a */
        void mo129465a(boolean z11);

        /* renamed from: a */
        boolean mo129466a();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0061 A[EDGE_INSN: B:48:0x0061->B:22:0x0061 BREAK  A[LOOP:0: B:11:0x0030->B:30:0x007a], SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m129460a(Context context) {
        Context applicationContext = context.getApplicationContext();
        if ("com.xiaomi.xmsf".equals(applicationContext.getPackageName())) {
            f122485a = new C31977ea(applicationContext);
            return;
        }
        int i11 = 0;
        try {
            ServiceInfo[] serviceInfoArr = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 4).services;
            if (serviceInfoArr != null) {
                int length = serviceInfoArr.length;
                int i12 = 0;
                while (i11 < length) {
                    try {
                        ServiceInfo serviceInfo = serviceInfoArr[i11];
                        if ("android.permission.BIND_JOB_SERVICE".equals(serviceInfo.permission)) {
                            String str = f122486a;
                            if (str.equals(serviceInfo.name)) {
                                i12 = 1;
                                if (i12 == 1) {
                                    break;
                                }
                            } else {
                                try {
                                    if (str.equals(C32106r.m130597a(applicationContext, serviceInfo.name).getSuperclass().getCanonicalName())) {
                                    }
                                } catch (Exception unused) {
                                }
                                if (i12 == 1) {
                                }
                            }
                        }
                        if (f122486a.equals(serviceInfo.name) && "android.permission.BIND_JOB_SERVICE".equals(serviceInfo.permission)) {
                            i11 = 1;
                            break;
                        }
                        i11++;
                    } catch (Exception e11) {
                        e = e11;
                        i11 = i12;
                        AbstractC31818b.m128227a("check service err : " + e.getMessage());
                        if (i11 == 0) {
                        }
                        f122485a = new C31977ea(applicationContext);
                        return;
                    }
                }
                i11 = i12;
            }
        } catch (Exception e12) {
            e = e12;
        }
        if (i11 == 0 || !C32106r.m130601a(applicationContext)) {
            f122485a = new C31977ea(applicationContext);
            return;
        }
        throw new RuntimeException("Should export service: " + f122486a + " with permission android.permission.BIND_JOB_SERVICE in AndroidManifest.xml file");
    }

    /* renamed from: a */
    public static synchronized void m129461a(Context context, int i11) {
        try {
            int i12 = f122484a;
            if (!"com.xiaomi.xmsf".equals(context.getPackageName())) {
                if (i11 == 2) {
                    f122484a = 2;
                } else {
                    f122484a = 0;
                }
            }
            int i13 = f122484a;
            if (i12 != i13 && i13 == 2) {
                m129459a();
                f122485a = new C31979ec(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public static synchronized void m129462a(boolean z11) {
        if (f122485a == null) {
            AbstractC31818b.m128227a("timer is not initialized");
            return;
        }
        AbstractC31818b.m128227a("[Alarm] register alarm. (" + z11 + ")");
        f122485a.mo129465a(z11);
    }

    /* renamed from: a */
    public static synchronized void m129459a() {
        if (f122485a == null) {
            return;
        }
        AbstractC31818b.m128227a("[Alarm] stop alarm.");
        f122485a.mo129464a();
    }

    /* renamed from: a */
    public static synchronized boolean m129463a() {
        a aVar = f122485a;
        if (aVar == null) {
            return false;
        }
        return aVar.mo129466a();
    }
}
