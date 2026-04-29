package com.chaoxing.ocr.p261ui.camera;

import android.graphics.Rect;
import android.view.View;
import com.chaoxing.ocr.p261ui.camera.CameraView;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.ocr.ui.camera.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC23471d {

    /* renamed from: a */
    public static final int f86896a = 0;

    /* renamed from: b */
    public static final int f86897b = 1;

    /* renamed from: c */
    public static final int f86898c = 2;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.d$a */
    public @interface a {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.d$b */
    public interface b {
        /* renamed from: a */
        int mo94137a(byte[] bArr, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.ui.camera.d$c */
    public interface c {
        /* renamed from: b */
        void mo94142b(byte[] bArr);
    }

    /* renamed from: a */
    View mo94173a();

    /* renamed from: b */
    void mo94174b(@CameraView.InterfaceC23467f int i11);

    /* renamed from: c */
    Rect mo94175c();

    /* renamed from: d */
    void mo94176d();

    /* renamed from: e */
    void mo94177e(InterfaceC23472e interfaceC23472e);

    /* renamed from: f */
    void mo94178f(c cVar);

    /* renamed from: g */
    AtomicBoolean mo94179g();

    @a
    int getFlashMode();

    /* renamed from: h */
    void mo94180h(b bVar);

    void pause();

    void resume();

    void setFlashMode(@a int i11);

    void start();

    void stop();
}
