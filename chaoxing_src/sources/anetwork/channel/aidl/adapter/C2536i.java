package anetwork.channel.aidl.adapter;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import anet.channel.util.ALog;
import anetwork.channel.aidl.InterfaceC2539b;
import anetwork.channel.aidl.NetworkService;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p291o.C6301b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.aidl.adapter.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2536i {

    /* renamed from: a */
    public static volatile InterfaceC2539b f1790a;

    /* renamed from: b */
    public static volatile boolean f1791b;

    /* renamed from: c */
    public static volatile boolean f1792c;

    /* renamed from: d */
    public static volatile CountDownLatch f1793d;

    /* renamed from: e */
    public static Handler f1794e = new Handler(Looper.getMainLooper());

    /* renamed from: f */
    public static ServiceConnection f1795f = new ServiceConnectionC2537j();

    /* renamed from: b */
    public static void m1767b(Context context) {
        if (ALog.isPrintLog(2)) {
            ALog.m1719i("anet.RemoteGetter", "[asyncBindService] mContext:" + context + " bBindFailed:" + f1791b + " bBinding:" + f1792c, null, new Object[0]);
        }
        if (context == null || f1791b || f1792c) {
            return;
        }
        f1792c = true;
        Intent intent = new Intent(context, (Class<?>) NetworkService.class);
        intent.setAction(InterfaceC2539b.class.getName());
        intent.addCategory("android.intent.category.DEFAULT");
        f1791b = !context.bindService(intent, f1795f, 1);
        if (f1791b) {
            f1792c = false;
            ALog.m1718e("anet.RemoteGetter", "[asyncBindService]ANet_Service start not success. ANet run with local mode!", null, new Object[0]);
        }
        f1794e.postDelayed(new RunnableC2538k(), 10000L);
    }

    /* renamed from: a */
    public static InterfaceC2539b m1766a() {
        return f1790a;
    }

    /* renamed from: c */
    public static void m1768c(Context context, boolean z9) {
        if (f1790a == null && !f1791b) {
            m1767b(context);
            if (f1791b || !z9) {
                return;
            }
            try {
                synchronized (C2536i.class) {
                    try {
                        if (f1790a != null) {
                            return;
                        }
                        if (f1793d == null) {
                            f1793d = new CountDownLatch(1);
                        }
                        ALog.m1719i("anet.RemoteGetter", "[initRemoteGetterAndWait]begin to wait", null, new Object[0]);
                        if (f1793d.await(C6301b.m21028d(), TimeUnit.SECONDS)) {
                            ALog.m1719i("anet.RemoteGetter", "mServiceBindLock count down to 0", null, new Object[0]);
                        } else {
                            ALog.m1719i("anet.RemoteGetter", "mServiceBindLock wait timeout", null, new Object[0]);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (InterruptedException unused) {
                ALog.m1718e("anet.RemoteGetter", "mServiceBindLock wait interrupt", null, new Object[0]);
            }
        }
    }
}
