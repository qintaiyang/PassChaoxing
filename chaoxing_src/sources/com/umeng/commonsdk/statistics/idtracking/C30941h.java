package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.statistics.idtracking.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30941h extends AbstractC30934a {

    /* renamed from: a */
    private static final String f119246a = "mac";

    /* renamed from: b */
    private Context f119247b;

    public C30941h(Context context) {
        super("mac");
        this.f119247b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC30934a
    /* renamed from: f */
    public String mo126253f() {
        try {
            return DeviceConfig.getMac(this.f119247b);
        } catch (Exception e11) {
            if (AnalyticsConstants.UM_DEBUG) {
                e11.printStackTrace();
            }
            UMCrashManager.reportCrash(this.f119247b, e11);
            return null;
        }
    }
}
