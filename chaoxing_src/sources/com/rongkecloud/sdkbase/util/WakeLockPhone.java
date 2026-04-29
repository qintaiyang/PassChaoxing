package com.rongkecloud.sdkbase.util;

import android.content.Context;
import android.os.PowerManager;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class WakeLockPhone {
    private static final AtomicInteger mCount = new AtomicInteger(1);
    private String TAG;
    private Context mContext;
    private int mLeve;
    private PowerManager.WakeLock sWakeLock;

    public WakeLockPhone(Context context) {
        this.TAG = WakeLockPhone.class.getSimpleName();
        this.mLeve = 1;
        this.mContext = context;
    }

    public void release() {
        synchronized (this) {
            try {
                PowerManager.WakeLock wakeLock = this.sWakeLock;
                if (wakeLock != null && wakeLock.isHeld()) {
                    this.sWakeLock.release();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void wake() {
        synchronized (this) {
            try {
                if (this.sWakeLock == null) {
                    this.sWakeLock = ((PowerManager) this.mContext.getSystemService("power")).newWakeLock(this.mLeve, this.TAG + mCount.getAndIncrement());
                }
                if (this.sWakeLock.isHeld()) {
                    Log.w(this.TAG, "WakeLock was locked, so wake do nothing.");
                } else {
                    this.sWakeLock.acquire();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public WakeLockPhone(int i11) {
        this.TAG = WakeLockPhone.class.getSimpleName();
        this.mLeve = i11;
    }
}
