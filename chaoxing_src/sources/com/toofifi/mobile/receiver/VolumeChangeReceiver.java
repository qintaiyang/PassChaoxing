package com.toofifi.mobile.receiver;

import a30.ApplicationC0064a;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.util.Log;
import u20.C40428h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class VolumeChangeReceiver extends BroadcastReceiver {

    /* renamed from: c */
    public static final String f116780c = "VolumeChangeReceiver";

    /* renamed from: a */
    public IntentFilter f116781a = new IntentFilter();

    /* renamed from: b */
    public int f116782b = 0;

    /* renamed from: a */
    public void m124157a(Context context) {
        this.f116781a.addAction("android.media.VOLUME_CHANGED_ACTION");
        context.registerReceiver(this, this.f116781a);
        this.f116782b = ((AudioManager) context.getSystemService("audio")).getStreamVolume(3);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean z11;
        int i11;
        String action = intent.getAction();
        if ("android.media.VOLUME_CHANGED_ACTION".equals(action)) {
            int intExtra = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1);
            if (3 == intExtra) {
                int streamVolume = ((AudioManager) context.getSystemService("audio")).getStreamVolume(3);
                int i12 = this.f116782b;
                if (i12 > streamVolume || (i12 >= streamVolume && streamVolume == 0)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                this.f116782b = streamVolume;
                if (z11) {
                    i11 = 16;
                } else {
                    i11 = 15;
                }
                ApplicationC0064a.m247b().f216a.m123750H(C40428h.f147602n, i11, 0, 0);
                Log.i(f116780c, "receiver action=" + action + ", streamType=" + intExtra + ", curVolume=" + streamVolume + ", vol_down=" + z11);
                return;
            }
            Log.d(f116780c, "receiver action=" + action + ", streamType=" + intExtra + ", curVolume=0");
        }
    }
}
