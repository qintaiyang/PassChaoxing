package com.umeng.analytics.pro;

import android.content.Context;
import org.repackage.com.zui.opendeviceidlibrary.OpenDeviceId;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.bk */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30768bk implements InterfaceC30762be {

    /* renamed from: a */
    private static final int f117912a = 1;

    /* renamed from: b */
    private OpenDeviceId f117913b;

    /* renamed from: c */
    private boolean f117914c = false;

    /* renamed from: d */
    private boolean f117915d = false;

    @Override // com.umeng.analytics.pro.InterfaceC30762be
    /* renamed from: a */
    public String mo125249a(Context context) {
        if (context == null) {
            return null;
        }
        if (!this.f117914c) {
            OpenDeviceId openDeviceId = new OpenDeviceId();
            this.f117913b = openDeviceId;
            this.f117915d = openDeviceId.m158311a(context, (OpenDeviceId.CallBack<String>) null) == 1;
            this.f117914c = true;
        }
        C30776bs.m125280a("getOAID", "isSupported", Boolean.valueOf(this.f117915d));
        if (this.f117915d && this.f117913b.m158315c()) {
            return this.f117913b.m158312a();
        }
        return null;
    }
}
