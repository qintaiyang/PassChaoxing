package com.umeng.analytics.pro;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import com.umeng.analytics.pro.InterfaceC30757b;
import com.umeng.analytics.pro.InterfaceC30784c;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import p1096xr.C41468i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.bi */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C30766bi implements InterfaceC30762be {

    /* renamed from: a */
    private static String f117901a = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.bi$a */
    public static final class a implements ServiceConnection {

        /* renamed from: a */
        boolean f117902a;

        /* renamed from: b */
        private final LinkedBlockingQueue<IBinder> f117903b;

        private a() {
            this.f117902a = false;
            this.f117903b = new LinkedBlockingQueue<>();
        }

        /* renamed from: a */
        public IBinder m125266a() throws InterruptedException {
            if (this.f117902a) {
                throw new IllegalStateException();
            }
            this.f117902a = true;
            return this.f117903b.poll(5L, TimeUnit.SECONDS);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws InterruptedException {
            try {
                this.f117903b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.bi$b */
    public static final class b extends InterfaceC30757b.b {
        @Override // com.umeng.analytics.pro.InterfaceC30757b
        /* renamed from: a */
        public void mo125210a(int i11, long j11, boolean z11, float f11, double d11, String str) throws RemoteException {
        }

        private b() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC30757b
        /* renamed from: a */
        public void mo125211a(int i11, Bundle bundle) throws RemoteException {
            if (i11 != 0 || bundle == null) {
                return;
            }
            String string = bundle.getString(c.f117905b);
            if (C30766bi.m125265c(string)) {
                String unused = C30766bi.f117901a = string;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.bi$c */
    public interface c {

        /* renamed from: a */
        public static final int f117904a = 0;

        /* renamed from: b */
        public static final String f117905b = "oa_id_flag";
    }

    @Override // com.umeng.analytics.pro.InterfaceC30762be
    /* renamed from: a */
    public String mo125249a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            if (!Boolean.parseBoolean(Settings.Secure.getString(context.getContentResolver(), "oaid_limit_state"))) {
                String string = Settings.Global.getString(context.getContentResolver(), C41468i.f150785a);
                if (m125265c(string)) {
                    f117901a = string;
                    return string;
                }
            }
        } catch (Throwable unused) {
        }
        a aVar = new a();
        Intent intent = new Intent();
        intent.setAction("com.hihonor.id.HnOaIdService");
        intent.setPackage("com.hihonor.id");
        if (context.bindService(intent, aVar, 1)) {
            try {
                InterfaceC30784c.b.m125394a(aVar.m125266a()).mo125391a(new b());
                return f117901a;
            } catch (Exception unused2) {
            } finally {
                context.unbindService(aVar);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static boolean m125265c(String str) {
        if (!TextUtils.isEmpty(str) && !str.equalsIgnoreCase("00000000-0000-0000-0000-000000000000")) {
            return true;
        }
        return false;
    }
}
