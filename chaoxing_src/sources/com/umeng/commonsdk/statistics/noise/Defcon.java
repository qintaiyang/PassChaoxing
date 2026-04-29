package com.umeng.commonsdk.statistics.noise;

import android.content.Context;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.InterfaceC30950d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Defcon implements InterfaceC30950d {
    private static final int LEVEL_0 = 0;
    private static final int LEVEL_1 = 1;
    private static final int LEVEL_2 = 2;
    private static final int LEVEL_3 = 3;
    private static final long MILLIS_24_HOURS = 86400000;
    private static final long MILLIS_4_HOURS = 14400000;
    private static final long MILLIS_8_HOURS = 28800000;
    private static Defcon instanse;
    private int mLevel = 0;

    @Override // com.umeng.commonsdk.statistics.internal.InterfaceC30950d
    public void onImprintChanged(ImprintHandler.C30933a c30933a) {
        setLevel(Integer.valueOf(c30933a.m126240a("defcon", String.valueOf(0))).intValue());
    }

    public static synchronized Defcon getService(Context context) {
        try {
            if (instanse == null) {
                instanse = new Defcon();
                instanse.setLevel(Integer.valueOf(UMEnvelopeBuild.imprintProperty(context, "defcon", "0")).intValue());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return instanse;
    }

    public int getLevel() {
        return this.mLevel;
    }

    public long getReqInterval() {
        int i11 = this.mLevel;
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? 0L : 86400000L : MILLIS_8_HOURS : MILLIS_4_HOURS;
    }

    public long getRetryInterval() {
        return this.mLevel == 0 ? 0L : 300000L;
    }

    public boolean isOpen() {
        return this.mLevel != 0;
    }

    public void setLevel(int i11) {
        if (i11 < 0 || i11 > 3) {
            return;
        }
        this.mLevel = i11;
    }

    private Defcon() {
    }
}
