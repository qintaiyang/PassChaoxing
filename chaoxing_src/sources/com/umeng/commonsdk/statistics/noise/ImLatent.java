package com.umeng.commonsdk.statistics.noise;

import android.content.Context;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.commonsdk.statistics.C30926a;
import com.umeng.commonsdk.statistics.common.C30932d;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.idtracking.Envelope;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.InterfaceC30950d;
import com.umeng.commonsdk.statistics.internal.StatTracer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ImLatent implements InterfaceC30950d {
    private static ImLatent instanse;
    private Context context;
    private StatTracer statTracer;
    private C30932d storeHelper;
    private final int _DEFAULT_HOURS = 360;
    private final int _DEFAULT_MIN_HOURS = 36;
    private final int _DEFAULT_MIN_LATENT = 1;
    private final int _DEFAULT_MAX_LATENT = 1800;
    private final long _ONE_HOURS_IN_MS = 3600000;
    private final long _360HOURS_IN_MS = 1296000000;
    private final long _36HOURS_IN_MS = 129600000;
    private final int LATENT_MAX = 1800000;
    private final int LATENT_WINDOW = 10;
    private long latentHour = 1296000000;
    private int latentWindow = 10;
    private long mDelay = 0;
    private long mElapsed = 0;
    private boolean mLatentActivite = false;
    private Object mLatentLock = new Object();

    public static synchronized ImLatent getService(Context context, StatTracer statTracer) {
        try {
            if (instanse == null) {
                ImLatent imLatent = new ImLatent(context, statTracer);
                instanse = imLatent;
                imLatent.onImprintChanged(ImprintHandler.getImprintService(context).m126237c());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return instanse;
    }

    public long getDelayTime() {
        long j11;
        synchronized (this.mLatentLock) {
            j11 = this.mDelay;
        }
        return j11;
    }

    public long getElapsedTime() {
        return this.mElapsed;
    }

    public boolean isLatentActivite() {
        boolean z11;
        synchronized (this.mLatentLock) {
            z11 = this.mLatentActivite;
        }
        return z11;
    }

    public void latentDeactivite() {
        synchronized (this.mLatentLock) {
            this.mLatentActivite = false;
        }
    }

    @Override // com.umeng.commonsdk.statistics.internal.InterfaceC30950d
    public void onImprintChanged(ImprintHandler.C30933a c30933a) {
        this.latentHour = (Integer.valueOf(c30933a.m126240a("latent_hours", String.valueOf(360))).intValue() > 36 ? r1 : 360) * 3600000;
        int iIntValue = Integer.valueOf(c30933a.m126240a(C30777bt.f117975aY, "0")).intValue();
        if (iIntValue < 1 || iIntValue > 1800) {
            iIntValue = 0;
        }
        if (iIntValue != 0) {
            this.latentWindow = iIntValue;
            return;
        }
        int i11 = C30926a.f119158c;
        if (i11 <= 0 || i11 > 1800000) {
            this.latentWindow = 10;
        } else {
            this.latentWindow = i11;
        }
    }

    public boolean shouldStartLatency() {
        if (this.storeHelper.m126218c() || this.statTracer.isFirstRequest()) {
            return false;
        }
        synchronized (this.mLatentLock) {
            try {
                if (this.mLatentActivite) {
                    return false;
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - this.statTracer.getLastReqTime();
                if (jCurrentTimeMillis > this.latentHour) {
                    String signature = Envelope.getSignature(this.context);
                    synchronized (this.mLatentLock) {
                        this.mDelay = DataHelper.random(this.latentWindow, signature);
                        this.mElapsed = jCurrentTimeMillis;
                        this.mLatentActivite = true;
                    }
                    return true;
                }
                if (jCurrentTimeMillis <= 129600000) {
                    return false;
                }
                synchronized (this.mLatentLock) {
                    this.mDelay = 0L;
                    this.mElapsed = jCurrentTimeMillis;
                    this.mLatentActivite = true;
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private ImLatent(Context context, StatTracer statTracer) {
        this.context = context;
        this.storeHelper = C30932d.m126211a(context);
        this.statTracer = statTracer;
    }
}
