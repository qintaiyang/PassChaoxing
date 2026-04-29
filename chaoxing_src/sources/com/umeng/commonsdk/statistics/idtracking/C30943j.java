package com.umeng.commonsdk.statistics.idtracking;

import android.annotation.TargetApi;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.statistics.idtracking.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30943j extends AbstractC30934a {

    /* renamed from: a */
    private static final String f119253a = "serial";

    public C30943j() {
        super(f119253a);
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC30934a
    @TargetApi(9)
    /* renamed from: f */
    public String mo126253f() {
        return DeviceConfig.getSerial();
    }
}
