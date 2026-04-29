package com.bun.miitmdid;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;

/* renamed from: com.bun.miitmdid.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ServiceConnectionC5621y extends AbstractC5604m implements ServiceConnection {

    /* renamed from: a */
    public static String f16681a = "com.qiku.id";

    /* renamed from: b */
    public static String f16682b = "qiku.service.action.id";

    /* renamed from: c */
    public Context f16683c;

    /* renamed from: d */
    public boolean f16684d = false;

    /* renamed from: e */
    public C5620x f16685e;

    /* renamed from: f */
    public InterfaceC5619w f16686f;

    /* renamed from: a */
    public final native boolean m18477a(Intent intent);

    /* renamed from: a */
    public native boolean m18478a(String str);

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void doStart();

    @Override // android.content.ServiceConnection
    public native void onServiceConnected(ComponentName componentName, IBinder iBinder);

    @Override // android.content.ServiceConnection
    public native void onServiceDisconnected(ComponentName componentName);

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void shutDown();

    public ServiceConnectionC5621y(Context context) {
        C5605m0.m18444a("QikuIdmanager", "QikuProvider");
        this.f16683c = checkContext(context);
    }
}
