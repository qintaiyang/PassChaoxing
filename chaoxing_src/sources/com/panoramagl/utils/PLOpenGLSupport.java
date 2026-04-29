package com.panoramagl.utils;

import com.panoramagl.enumerations.PLOpenGLVersion;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLOpenGLSupport {
    private static PLOpenGLVersion sGLVersion = null;
    private static boolean sIsHigherThanOpenGL1 = false;
    private static boolean sIsHigherThanOpenGL1FirstTime = true;

    public static boolean checkIfSupportsExtension(GL10 gl10, String str) {
        String str2 = " " + gl10.glGetString(7939) + " ";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" ");
        sb2.append(str);
        sb2.append(" ");
        return str2.indexOf(sb2.toString()) >= 0;
    }

    public static boolean checkIfSupportsFrameBufferObject(GL10 gl10) {
        return checkIfSupportsExtension(gl10, "GL_OES_framebuffer_object");
    }

    public static PLOpenGLVersion getOpenGLVersion(GL10 gl10) {
        if (sGLVersion == null) {
            if (PLUtils.isEmulator()) {
                sGLVersion = PLUtils.getAndroidVersion() < 3.0f ? PLOpenGLVersion.PLOpenGLVersion1_0 : PLOpenGLVersion.PLOpenGLVersion1_1;
            } else {
                String strGlGetString = gl10.glGetString(7938);
                if (strGlGetString.indexOf("1.0") != -1) {
                    sGLVersion = PLOpenGLVersion.PLOpenGLVersion1_0;
                } else if (strGlGetString.indexOf("1.1") != -1) {
                    sGLVersion = PLOpenGLVersion.PLOpenGLVersion1_1;
                } else {
                    sGLVersion = PLOpenGLVersion.PLOpenGLVersion2_0;
                }
            }
        }
        return sGLVersion;
    }

    public static boolean isHigherThanOpenGL1(GL10 gl10) {
        if (sIsHigherThanOpenGL1FirstTime) {
            sIsHigherThanOpenGL1FirstTime = false;
            sIsHigherThanOpenGL1 = getOpenGLVersion(gl10).ordinal() > PLOpenGLVersion.PLOpenGLVersion1_0.ordinal();
        }
        return sIsHigherThanOpenGL1;
    }
}
