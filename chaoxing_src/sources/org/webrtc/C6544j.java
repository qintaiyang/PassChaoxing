package org.webrtc;

import javax.microedition.khronos.egl.EGLContext;
import org.webrtc.EglBase;
import org.webrtc.EglBase10;
import org.webrtc.EglBase14;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: org.webrtc.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final /* synthetic */ class C6544j {
    /* renamed from: k */
    public static int m21583k(int[] iArr) {
        for (int i9 = 0; i9 < iArr.length - 1; i9++) {
            if (iArr[i9] == 12352) {
                int i10 = iArr[i9 + 1];
                if (i10 != 4) {
                    return i10 != 64 ? 1 : 3;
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
    public static EglBase.ConfigBuilder m21573a() {
        return new EglBase.ConfigBuilder();
    }

    /* renamed from: b */
    public static EglBase m21574b() {
        return m21576d(null, EglBase.CONFIG_PLAIN);
    }

    /* renamed from: c */
    public static EglBase m21575c(EglBase.Context context) {
        return m21576d(context, EglBase.CONFIG_PLAIN);
    }

    /* renamed from: d */
    public static EglBase m21576d(EglBase.Context context, int[] iArr) {
        if (context == null) {
            return EglBase14Impl.isEGL14Supported() ? m21582j(iArr) : m21579g(iArr);
        }
        if (context instanceof EglBase14.Context) {
            return m21581i((EglBase14.Context) context, iArr);
        }
        if (context instanceof EglBase10.Context) {
            return m21578f((EglBase10.Context) context, iArr);
        }
        throw new IllegalArgumentException("Unrecognized Context");
    }

    /* renamed from: e */
    public static EglBase10 m21577e(EGLContext eGLContext, int[] iArr) {
        return new EglBase10Impl(eGLContext, iArr);
    }

    /* renamed from: f */
    public static EglBase10 m21578f(EglBase10.Context context, int[] iArr) {
        return new EglBase10Impl(context == null ? null : context.getRawContext(), iArr);
    }

    /* renamed from: g */
    public static EglBase10 m21579g(int[] iArr) {
        return new EglBase10Impl(null, iArr);
    }

    /* renamed from: h */
    public static EglBase14 m21580h(android.opengl.EGLContext eGLContext, int[] iArr) {
        return new EglBase14Impl(eGLContext, iArr);
    }

    /* renamed from: i */
    public static EglBase14 m21581i(EglBase14.Context context, int[] iArr) {
        return new EglBase14Impl(context == null ? null : context.getRawContext(), iArr);
    }

    /* renamed from: j */
    public static EglBase14 m21582j(int[] iArr) {
        return new EglBase14Impl(null, iArr);
    }
}
