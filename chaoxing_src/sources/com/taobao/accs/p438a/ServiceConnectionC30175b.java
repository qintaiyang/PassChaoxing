package com.taobao.accs.p438a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.C30256k;
import com.taobao.accs.utl.UtilityImpl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class ServiceConnectionC30175b implements ServiceConnection {

    /* renamed from: a */
    final /* synthetic */ Intent f114792a;

    /* renamed from: b */
    final /* synthetic */ Context f114793b;

    /* renamed from: c */
    final /* synthetic */ Context f114794c;

    /* renamed from: d */
    final /* synthetic */ int f114795d;

    public ServiceConnectionC30175b(Intent intent, Context context, Context context2, int i11) {
        this.f114792a = intent;
        this.f114793b = context;
        this.f114794c = context2;
        this.f114795d = i11;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ALog.m122465d(C30174a.TAG, "bindService connected", "componentName", componentName.toString());
        try {
            Messenger messenger = new Messenger(iBinder);
            Message message = new Message();
            message.getData().putParcelable(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, this.f114792a);
            messenger.send(message);
            try {
                this.f114793b.unbindService(this);
            } catch (Throwable unused) {
            }
            if (!this.f114794c.getPackageName().equals(componentName.getPackageName())) {
                return;
            }
        } catch (Throwable th2) {
            try {
                ALog.m122466e(C30174a.TAG, "dispatch intent with exception", th2, new Object[0]);
                try {
                    this.f114793b.unbindService(this);
                } catch (Throwable unused2) {
                }
                if (!this.f114794c.getPackageName().equals(componentName.getPackageName())) {
                    return;
                }
            } finally {
            }
        }
        C30256k.m122536a("accs", BaseMonitor.ALARM_POINT_BIND, componentName.getClassName());
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        ALog.m122465d(C30174a.TAG, "bindService on disconnect", "componentName", componentName.toString());
        try {
            this.f114793b.unbindService(this);
        } catch (Throwable unused) {
        }
        if (this.f114794c.getPackageName().equals(componentName.getPackageName())) {
            C30256k.m122538a("accs", BaseMonitor.ALARM_POINT_BIND, componentName.getClassName(), UtilityImpl.m122479a(this.f114795d - 3), "onServiceDisconnected");
        }
    }
}
