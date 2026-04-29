package anetwork.channel.aidl.adapter;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import anet.channel.util.ALog;
import anetwork.channel.aidl.InterfaceC2734b;
import anetwork.channel.aidl.NetworkService;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p796o.C38032b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2731i {

    /* renamed from: a */
    public static volatile InterfaceC2734b f2520a;

    /* renamed from: b */
    public static volatile boolean f2521b;

    /* renamed from: c */
    public static volatile boolean f2522c;

    /* renamed from: d */
    public static volatile CountDownLatch f2523d;

    /* renamed from: e */
    public static Handler f2524e = new Handler(Looper.getMainLooper());

    /* renamed from: f */
    public static ServiceConnection f2525f = new ServiceConnectionC2732j();

    /* renamed from: b */
    public static void m2703b(Context context) {
        if (ALog.isPrintLog(2)) {
            ALog.m2655i("anet.RemoteGetter", "[asyncBindService] mContext:" + context + " bBindFailed:" + f2521b + " bBinding:" + f2522c, null, new Object[0]);
        }
        if (context == null || f2521b || f2522c) {
            return;
        }
        f2522c = true;
        Intent intent = new Intent(context, (Class<?>) NetworkService.class);
        intent.setAction(InterfaceC2734b.class.getName());
        intent.addCategory("android.intent.category.DEFAULT");
        f2521b = !context.bindService(intent, f2525f, 1);
        if (f2521b) {
            f2522c = false;
            ALog.m2654e("anet.RemoteGetter", "[asyncBindService]ANet_Service start not success. ANet run with local mode!", null, new Object[0]);
        }
        f2524e.postDelayed(new RunnableC2733k(), 10000L);
    }

    /* renamed from: a */
    public static InterfaceC2734b m2702a() {
        return f2520a;
    }

    /* renamed from: c */
    public static void m2704c(Context context, boolean z11) {
        if (f2520a == null && !f2521b) {
            m2703b(context);
            if (f2521b || !z11) {
                return;
            }
            try {
                synchronized (C2731i.class) {
                    try {
                        if (f2520a != null) {
                            return;
                        }
                        if (f2523d == null) {
                            f2523d = new CountDownLatch(1);
                        }
                        ALog.m2655i("anet.RemoteGetter", "[initRemoteGetterAndWait]begin to wait", null, new Object[0]);
                        if (f2523d.await(C38032b.m156677d(), TimeUnit.SECONDS)) {
                            ALog.m2655i("anet.RemoteGetter", "mServiceBindLock count down to 0", null, new Object[0]);
                        } else {
                            ALog.m2655i("anet.RemoteGetter", "mServiceBindLock wait timeout", null, new Object[0]);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (InterruptedException unused) {
                ALog.m2654e("anet.RemoteGetter", "mServiceBindLock wait interrupt", null, new Object[0]);
            }
        }
    }
}
