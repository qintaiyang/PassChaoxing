package org.webrtc;

import javax.microedition.khronos.egl.EGLContext;
import org.webrtc.EglBase;
import org.webrtc.EglBase10;
import org.webrtc.EglBase14;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: org.webrtc.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final /* synthetic */ class C38796j {
    /* renamed from: k */
    public static int m158571k(int[] iArr) {
        for (int i11 = 0; i11 < iArr.length - 1; i11++) {
            if (iArr[i11] == 12352) {
                int i12 = iArr[i11 + 1];
                if (i12 != 4) {
                    return i12 != 64 ? 1 : 3;
                }
                return 2;
            }
        }
        return 1;
    }

    static {
        Object obj = EglBase.lock;
    }

    /* renamed from: a */
    public static EglBase.ConfigBuilder m158561a() {
        return new EglBase.ConfigBuilder();
    }

    /* renamed from: b */
    public static EglBase m158562b() {
        return m158564d(null, EglBase.CONFIG_PLAIN);
    }

    /* renamed from: c */
    public static EglBase m158563c(EglBase.Context context) {
        return m158564d(context, EglBase.CONFIG_PLAIN);
    }

    /* renamed from: d */
    public static EglBase m158564d(EglBase.Context context, int[] iArr) {
        if (context == null) {
            return EglBase14Impl.isEGL14Supported() ? m158570j(iArr) : m158567g(iArr);
        }
        if (context instanceof EglBase14.Context) {
            return m158569i((EglBase14.Context) context, iArr);
        }
        if (context instanceof EglBase10.Context) {
            return m158566f((EglBase10.Context) context, iArr);
        }
        throw new IllegalArgumentException("Unrecognized Context");
    }

    /* renamed from: e */
    public static EglBase10 m158565e(EGLContext eGLContext, int[] iArr) {
        return new EglBase10Impl(eGLContext, iArr);
    }

    /* renamed from: f */
    public static EglBase10 m158566f(EglBase10.Context context, int[] iArr) {
        return new EglBase10Impl(context == null ? null : context.getRawContext(), iArr);
    }

    /* renamed from: g */
    public static EglBase10 m158567g(int[] iArr) {
        return new EglBase10Impl(null, iArr);
    }

    /* renamed from: h */
    public static EglBase14 m158568h(android.opengl.EGLContext eGLContext, int[] iArr) {
        return new EglBase14Impl(eGLContext, iArr);
    }

    /* renamed from: i */
    public static EglBase14 m158569i(EglBase14.Context context, int[] iArr) {
        return new EglBase14Impl(context == null ? null : context.getRawContext(), iArr);
    }

    /* renamed from: j */
    public static EglBase14 m158570j(int[] iArr) {
        return new EglBase14Impl(null, iArr);
    }
}
