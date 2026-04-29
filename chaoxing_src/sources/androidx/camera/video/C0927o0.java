package androidx.camera.video;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.ConstantObservable;
import androidx.camera.core.impl.Observable;
import androidx.camera.core.impl.Timebase;
import androidx.camera.video.VideoOutput;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.camera.video.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C0927o0 {
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public static Observable m1505a(VideoOutput videoOutput) {
        return ConstantObservable.withValue(null);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: b */
    public static Observable m1506b(VideoOutput videoOutput) {
        return StreamInfo.ALWAYS_ACTIVE_OBSERVABLE;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: d */
    public static void m1508d(VideoOutput videoOutput, @NonNull SurfaceRequest surfaceRequest, @NonNull Timebase timebase) {
        videoOutput.onSurfaceRequested(surfaceRequest);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: c */
    public static void m1507c(VideoOutput videoOutput, @NonNull VideoOutput.SourceState sourceState) {
    }
}
