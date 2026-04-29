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
public final /* synthetic */ class C0697i {
    @NonNull
    /* renamed from: c */
    public static LinkedHashSet m1319c(CameraInternal cameraInternal) {
        return new LinkedHashSet(Collections.singleton(cameraInternal));
    }

    @NonNull
    /* renamed from: a */
    public static CameraControl m1317a(CameraInternal cameraInternal) {
        return cameraInternal.getCameraControlInternal();
    }

    @NonNull
    /* renamed from: b */
    public static CameraInfo m1318b(CameraInternal cameraInternal) {
        return cameraInternal.getCameraInfoInternal();
    }

    @NonNull
    /* renamed from: d */
    public static CameraConfig m1320d(CameraInternal cameraInternal) {
        return CameraConfigs.emptyConfig();
    }

    /* renamed from: e */
    public static void m1321e(CameraInternal cameraInternal, boolean z11) {
    }

    /* renamed from: f */
    public static void m1322f(CameraInternal cameraInternal, @Nullable CameraConfig cameraConfig) {
    }
}
