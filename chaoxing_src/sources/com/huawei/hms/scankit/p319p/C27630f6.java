package com.huawei.hms.scankit.p319p;

import android.hardware.Camera;
import com.huawei.hms.scankit.p319p.C27664j0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.f6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27630f6 implements Camera.PreviewCallback {

    /* renamed from: a */
    private C27664j0.e f104157a;

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        this.f104157a.mo110992a(bArr);
    }

    public C27630f6(C27664j0.e eVar) {
        this.f104157a = eVar;
    }
}
