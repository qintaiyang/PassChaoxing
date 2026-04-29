package com.baidu.platform.comapi.util;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class EglConfigUtils {
    public static boolean isSupport24DepthSize() {
        try {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
            EGLConfig[] eGLConfigArr = new EGLConfig[100];
            egl10.eglGetConfigs(eGLDisplayEglGetDisplay, eGLConfigArr, 100, new int[100]);
            for (int i11 = 0; i11 < 100; i11++) {
                int[] iArr = new int[1];
                EGLConfig eGLConfig = eGLConfigArr[i11];
                if (eGLConfig == null) {
                    break;
                }
                egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfig, 12324, iArr);
                int i12 = iArr[0];
                egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i11], 12323, iArr);
                int i13 = iArr[0];
                egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i11], 12322, iArr);
                int i14 = iArr[0];
                egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i11], 12325, iArr);
                int[] iArr2 = {i12, i13, i14, iArr[0]};
                int i15 = iArr2[0];
                if ((i15 == 5 && iArr2[1] == 6 && iArr2[2] == 5 && iArr2[3] == 24) || (i15 == 8 && iArr2[1] == 8 && iArr2[2] == 8 && iArr2[3] == 24)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static boolean isSupportConfig(int i11, int i12, int i13, int i14, int i15, int i16) {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
        int[] iArr = new int[1];
        if (egl10.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12324, i11, 12323, i12, 12322, i13, 12321, i14, 12325, i15, 12326, i16, 12344}, new EGLConfig[100], 100, iArr) && iArr[0] > 0) {
            return true;
        }
        return false;
    }
}
