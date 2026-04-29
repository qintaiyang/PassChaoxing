package com.bun.miitmdid;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.coolpad.deviceidsupport.IDeviceIdManager;

/* renamed from: com.bun.miitmdid.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ServiceConnectionC5072j extends AbstractC5078m implements ServiceConnection {

    /* renamed from: a */
    public static IDeviceIdManager f14897a;

    /* renamed from: b */
    public Context f14898b;

    /* renamed from: c */
    public String f14899c;

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void doStart();

    @Override // android.content.ServiceConnection
    public native void onServiceConnected(ComponentName componentName, IBinder iBinder);

    @Override // android.content.ServiceConnection
    public native void onServiceDisconnected(ComponentName componentName);

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void shutDown();

    public ServiceConnectionC5072j(Context context) {
        this.f14898b = context;
    }
}
