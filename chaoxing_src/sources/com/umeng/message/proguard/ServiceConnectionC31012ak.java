package com.umeng.message.proguard;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.umeng.message.common.UPLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.ak */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ServiceConnectionC31012ak implements ServiceConnection {

    /* renamed from: a */
    public final /* synthetic */ AbstractServiceC31016ao f119737a;

    public ServiceConnectionC31012ak(AbstractServiceC31016ao abstractServiceC31016ao) {
        this.f119737a = abstractServiceC31016ao;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        UPLog.m126627i("BaseSvc", this.f119737a.mSimpleName, "onConnected");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        UPLog.m126627i("BaseSvc", this.f119737a.mSimpleName, "onDisconnected");
        this.f119737a.hasBind = false;
    }
}
