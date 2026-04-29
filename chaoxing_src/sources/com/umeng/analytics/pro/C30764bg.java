package com.umeng.analytics.pro;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.umeng.analytics.pro.InterfaceC30730a;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.bg */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30764bg implements InterfaceC30762be {

    /* renamed from: a */
    private static final String f117892a = "Coolpad";

    /* renamed from: b */
    private static final String f117893b = "com.coolpad.deviceidsupport";

    /* renamed from: c */
    private static final String f117894c = "com.coolpad.deviceidsupport.DeviceIdService";

    /* renamed from: d */
    private static InterfaceC30730a f117895d;

    /* renamed from: f */
    private CountDownLatch f117897f;

    /* renamed from: g */
    private Context f117898g;

    /* renamed from: e */
    private String f117896e = "";

    /* renamed from: h */
    private final ServiceConnection f117899h = new ServiceConnection() { // from class: com.umeng.analytics.pro.bg.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                InterfaceC30730a unused = C30764bg.f117895d = InterfaceC30730a.b.m125084a(iBinder);
                C30764bg.this.f117896e = C30764bg.f117895d.mo125080b(C30764bg.this.f117898g.getPackageName());
                Log.d(C30764bg.f117892a, "onServiceConnected: oaid = " + C30764bg.this.f117896e);
            } catch (RemoteException | NullPointerException e11) {
                Log.e(C30764bg.f117892a, "onServiceConnected failed e=" + e11.getMessage());
            }
            C30764bg.this.f117897f.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d(C30764bg.f117892a, "onServiceDisconnected");
            InterfaceC30730a unused = C30764bg.f117895d = null;
        }
    };

    /* renamed from: b */
    private void m125259b(Context context) {
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(f117893b, f117894c));
            if (context.bindService(intent, this.f117899h, 1)) {
                return;
            }
            Log.e(f117892a, "bindService return false");
        } catch (Throwable th2) {
            Log.e(f117892a, "bindService failed. e=" + th2.getMessage());
            this.f117897f.countDown();
        }
    }

    /* renamed from: c */
    private void m125261c(Context context) {
        try {
            Log.d(f117892a, "call unbindService.");
            context.unbindService(this.f117899h);
        } catch (Throwable th2) {
            Log.e(f117892a, "unbindService failed. e=" + th2.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC30762be
    /* renamed from: a */
    public String mo125249a(Context context) {
        if (context == null) {
            return null;
        }
        this.f117898g = context.getApplicationContext();
        this.f117897f = new CountDownLatch(1);
        try {
            try {
                m125259b(context);
                if (!this.f117897f.await(500L, TimeUnit.MILLISECONDS)) {
                    Log.e(f117892a, "getOAID time-out");
                }
                String str = this.f117896e;
                m125261c(context);
                return str;
            } catch (InterruptedException e11) {
                Log.e(f117892a, "getOAID interrupted. e=" + e11.getMessage());
                m125261c(context);
                return null;
            }
        } catch (Throwable th2) {
            m125261c(context);
            throw th2;
        }
    }
}
