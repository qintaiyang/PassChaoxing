package com.bun.miitmdid;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.bun.lib.MsaIdInterface;

/* renamed from: com.bun.miitmdid.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5069h0 {

    /* renamed from: a */
    public static String f14889a = "MsaClient";

    /* renamed from: b */
    public ServiceConnection f14890b;

    /* renamed from: c */
    public Context f14891c;

    /* renamed from: d */
    public MsaIdInterface f14892d;

    /* renamed from: com.bun.miitmdid.h0$a */
    public class a implements ServiceConnection {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC5071i0 f14893a;

        @Override // android.content.ServiceConnection
        public native synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder);

        @Override // android.content.ServiceConnection
        public native void onServiceDisconnected(ComponentName componentName);

        public a(InterfaceC5071i0 interfaceC5071i0) {
            this.f14893a = interfaceC5071i0;
        }
    }

    /* renamed from: a */
    public static native void m15159a(Context context, String str);

    /* renamed from: a */
    public native String m15160a();

    /* renamed from: a */
    public native void m15161a(String str);

    /* renamed from: b */
    public native String m15162b();

    /* renamed from: c */
    public native String m15163c();

    /* renamed from: d */
    public native boolean m15164d();

    /* renamed from: e */
    public native void m15165e();

    public C5069h0(Context context, InterfaceC5071i0 interfaceC5071i0) {
        if (context != null) {
            this.f14891c = context;
            this.f14890b = new a(interfaceC5071i0);
            return;
        }
        throw new NullPointerException("Context can not be null.");
    }
}
