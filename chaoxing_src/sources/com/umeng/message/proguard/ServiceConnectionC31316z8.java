package com.umeng.message.proguard;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.umeng.message.common.UPLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.z8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ServiceConnectionC31316z8 implements ServiceConnection {

    /* renamed from: a */
    public final /* synthetic */ Intent f120401a;

    /* renamed from: b */
    public final /* synthetic */ Context f120402b;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        UPLog.m126627i("SvrHelper", "bindService on connected", componentName);
        try {
            try {
                Messenger messenger = new Messenger(iBinder);
                Message message = new Message();
                message.getData().putParcelable(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, this.f120401a);
                messenger.send(message);
                this.f120402b.unbindService(this);
            } catch (Throwable th2) {
                try {
                    UPLog.m126628w("SvrHelper", th2);
                    this.f120402b.unbindService(this);
                } catch (Throwable th3) {
                    try {
                        this.f120402b.unbindService(this);
                    } catch (Throwable th4) {
                        UPLog.m126628w("SvrHelper", th4);
                    }
                    throw th3;
                }
            }
        } catch (Throwable th5) {
            UPLog.m126628w("SvrHelper", th5);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        UPLog.m126627i("SvrHelper", "bindService on disconnect", componentName);
        try {
            this.f120402b.unbindService(this);
        } catch (Throwable th2) {
            UPLog.m126628w("SvrHelper", th2);
        }
    }

    public ServiceConnectionC31316z8(Intent intent, Application application) {
        this.f120401a = intent;
        this.f120402b = application;
    }
}
