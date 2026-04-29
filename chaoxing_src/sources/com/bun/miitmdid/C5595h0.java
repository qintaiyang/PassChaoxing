package com.bun.miitmdid;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.bun.lib.MsaIdInterface;

/* renamed from: com.bun.miitmdid.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5595h0 {

    /* renamed from: a */
    public static String f16616a = "MsaClient";

    /* renamed from: b */
    public ServiceConnection f16617b;

    /* renamed from: c */
    public Context f16618c;

    /* renamed from: d */
    public MsaIdInterface f16619d;

    /* renamed from: com.bun.miitmdid.h0$a */
    public class a implements ServiceConnection {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC5597i0 f16620a;

        @Override // android.content.ServiceConnection
        public native synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder);

        @Override // android.content.ServiceConnection
        public native void onServiceDisconnected(ComponentName componentName);

        public a(InterfaceC5597i0 interfaceC5597i0) {
            this.f16620a = interfaceC5597i0;
        }
    }

    /* renamed from: a */
    public static native void m18429a(Context context, String str);

    /* renamed from: a */
    public native String m18430a();

    /* renamed from: a */
    public native void m18431a(String str);

    /* renamed from: b */
    public native String m18432b();

    /* renamed from: c */
    public native String m18433c();

    /* renamed from: d */
    public native boolean m18434d();

    /* renamed from: e */
    public native void m18435e();

    public C5595h0(Context context, InterfaceC5597i0 interfaceC5597i0) {
        if (context != null) {
            this.f16618c = context;
            this.f16617b = new a(interfaceC5597i0);
            return;
        }
        throw new NullPointerException("Context can not be null.");
    }
}
