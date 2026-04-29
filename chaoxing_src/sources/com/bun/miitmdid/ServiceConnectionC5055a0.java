package com.bun.miitmdid;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.samsung.android.deviceidservice.IDeviceIdService;

/* renamed from: com.bun.miitmdid.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ServiceConnectionC5055a0 extends AbstractC5078m implements ServiceConnection {

    /* renamed from: a */
    public Context f14822a;

    /* renamed from: b */
    public String f14823b;

    /* renamed from: c */
    public ServiceConnection f14824c;

    /* renamed from: d */
    public IDeviceIdService f14825d;

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void doStart();

    @Override // com.bun.miitmdid.AbstractC5078m, com.bun.miitmdid.interfaces.IIdProvider
    public native boolean isSync();

    @Override // android.content.ServiceConnection
    public native void onServiceConnected(ComponentName componentName, IBinder iBinder);

    @Override // android.content.ServiceConnection
    public native void onServiceDisconnected(ComponentName componentName);

    @Override // com.bun.miitmdid.interfaces.IIdProvider
    public native void shutDown();

    public ServiceConnectionC5055a0(Context context) {
        String packageName;
        this.f14822a = context;
        Context contextCheckContext = checkContext(context);
        this.f14822a = contextCheckContext;
        if (contextCheckContext != null) {
            packageName = contextCheckContext.getPackageName();
        } else {
            packageName = "";
        }
        this.f14823b = packageName;
    }
}
