package com.bun.miitmdid;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.coolpad.deviceidsupport.IDeviceIdManager;

/* renamed from: com.bun.miitmdid.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ServiceConnectionC5598j extends AbstractC5604m implements ServiceConnection {

    /* renamed from: a */
    public static IDeviceIdManager f16624a;

    /* renamed from: b */
    public Context f16625b;

    /* renamed from: c */
    public String f16626c;

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void doStart();

    @Override // android.content.ServiceConnection
    public native void onServiceConnected(ComponentName componentName, IBinder iBinder);

    @Override // android.content.ServiceConnection
    public native void onServiceDisconnected(ComponentName componentName);

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void shutDown();

    public ServiceConnectionC5598j(Context context) {
        this.f16625b = context;
    }
}
