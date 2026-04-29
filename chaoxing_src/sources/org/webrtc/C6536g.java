package org.webrtc;

import android.content.Context;
import android.graphics.Matrix;
import android.view.WindowManager;
import com.chaoxing.aivoiceui.image.camera.InterfaceC5441d;
import org.webrtc.VideoFrame;
import p179d1.InterfaceC5687r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: org.webrtc.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final /* synthetic */ class C6536g {
    /* renamed from: a */
    public static VideoFrame.TextureBuffer m21569a(TextureBufferImpl textureBufferImpl, boolean z9, int i9) {
        Matrix matrix = new Matrix();
        matrix.preTranslate(0.5f, 0.5f);
        if (z9) {
            matrix.preScale(-1.0f, 1.0f);
        }
        matrix.preRotate(i9);
        matrix.preTranslate(-0.5f, -0.5f);
        return textureBufferImpl.applyTransformMatrix(matrix, textureBufferImpl.getWidth(), textureBufferImpl.getHeight());
    }

    /* renamed from: b */
    public static int m21570b(Context context) {
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation == 2) {
            return InterfaceC5687r.f17547g1;
        }
        if (rotation != 3) {
            return 0;
        }
        return InterfaceC5441d.f15850j;
    }
}
