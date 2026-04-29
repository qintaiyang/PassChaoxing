package androidx.camera.video;

import androidx.camera.core.SurfaceRequest;
import androidx.core.util.Consumer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.camera.video.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C0831a implements Consumer {

    /* renamed from: a */
    public final /* synthetic */ Recorder f1260a;

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        this.f1260a.onSurfaceRequestComplete((SurfaceRequest.Result) obj);
    }

    public /* synthetic */ C0831a(Recorder recorder) {
        this.f1260a = recorder;
    }
}
