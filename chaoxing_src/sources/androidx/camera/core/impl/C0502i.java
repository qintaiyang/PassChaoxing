package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraInfo;
import java.util.Collections;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: androidx.camera.core.impl.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final /* synthetic */ class C0502i {
    @NonNull
    /* renamed from: c */
    public static LinkedHashSet m383c(CameraInternal cameraInternal) {
        return new LinkedHashSet(Collections.singleton(cameraInternal));
    }

    @NonNull
    /* renamed from: a */
    public static CameraControl m381a(CameraInternal cameraInternal) {
        return cameraInternal.getCameraControlInternal();
    }

    @NonNull
    /* renamed from: b */
    public static CameraInfo m382b(CameraInternal cameraInternal) {
        return cameraInternal.getCameraInfoInternal();
    }

    @NonNull
    /* renamed from: d */
    public static CameraConfig m384d(CameraInternal cameraInternal) {
        return CameraConfigs.emptyConfig();
    }

    /* renamed from: e */
    public static void m385e(CameraInternal cameraInternal, boolean z9) {
    }

    /* renamed from: f */
    public static void m386f(CameraInternal cameraInternal, @Nullable CameraConfig cameraConfig) {
    }
}
