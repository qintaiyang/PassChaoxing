package com.hihonor.push.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ServiceConnectionC27158g0 implements ServiceConnection {

    /* renamed from: a */
    public Messenger f102266a;

    /* renamed from: b */
    public Bundle f102267b;

    /* renamed from: c */
    public Context f102268c;

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
        Log.i("MessengerSrvConnection", "onServiceConnected");
        this.f102266a = new Messenger(iBinder);
        Message messageObtain = Message.obtain();
        messageObtain.setData(this.f102267b);
        try {
            this.f102266a.send(messageObtain);
        } catch (Exception e11) {
            e11.getMessage();
        }
        Log.i("MessengerSrvConnection", "start unbind service.");
        try {
            this.f102268c.unbindService(this);
            Log.i("MessengerSrvConnection", "unbind service end.");
        } catch (Exception unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Log.i("MessengerSrvConnection", "onServiceDisconnected");
        this.f102266a = null;
        this.f102267b = null;
        this.f102268c = null;
    }
}
