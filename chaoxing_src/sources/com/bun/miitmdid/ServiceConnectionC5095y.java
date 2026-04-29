package com.bun.miitmdid;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;

/* renamed from: com.bun.miitmdid.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ServiceConnectionC5095y extends AbstractC5078m implements ServiceConnection {

    /* renamed from: a */
    public static String f14954a = "com.qiku.id";

    /* renamed from: b */
    public static String f14955b = "qiku.service.action.id";

    /* renamed from: c */
    public Context f14956c;

    /* renamed from: d */
    public boolean f14957d = false;

    /* renamed from: e */
    public C5094x f14958e;

    /* renamed from: f */
    public InterfaceC5093w f14959f;

    /* renamed from: a */
    public final native boolean m15207a(Intent intent);

    /* renamed from: a */
    public native boolean m15208a(String str);

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void doStart();

    @Override // android.content.ServiceConnection
    public native void onServiceConnected(ComponentName componentName, IBinder iBinder);

    @Override // android.content.ServiceConnection
    public native void onServiceDisconnected(ComponentName componentName);

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void shutDown();

    public ServiceConnectionC5095y(Context context) {
        C5079m0.m15174a("QikuIdmanager", "QikuProvider");
        this.f14956c = checkContext(context);
    }
}
