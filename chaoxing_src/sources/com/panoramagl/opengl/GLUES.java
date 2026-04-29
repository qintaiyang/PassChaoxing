package com.panoramagl.opengl;

import android.opengl.Matrix;
import java.lang.reflect.Method;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class GLUES extends GLUconstants {
    private static final float PI_OVER_180 = 0.017453292f;
    private static final float[] gluUnProjectData;
    private static final int offsetA = 16;
    private static final int offsetIn = 32;
    private static final int offsetModel = 0;
    private static final int offsetOut = 36;

    private static native void glu3DArcAndroid(GL10 gl10, GLUquadric gLUquadric, float f11, float f12, boolean z11, float f13, int i11, int i12, int i13, int i14, int i15, int i16, boolean z12);

    private static native void gluCylinderAndroid(GL10 gl10, GLUquadric gLUquadric, float f11, float f12, float f13, int i11, int i12, int i13, int i14, int i15, int i16, boolean z11);

    private static native void gluDiskAndroid(GL10 gl10, GLUquadric gLUquadric, float f11, float f12, int i11, int i12, int i13, int i14, int i15, int i16, boolean z11);

    private static native void gluHemisphereAndroid(GL10 gl10, GLUquadric gLUquadric, boolean z11, float f11, int i11, int i12, int i13, int i14, int i15, int i16, boolean z12);

    private static native void gluPartialDiskAndroid(GL10 gl10, GLUquadric gLUquadric, float f11, float f12, int i11, int i12, float f13, float f14, int i13, int i14, int i15, int i16, boolean z11);

    public static void gluQuadricTexture(GLUquadric gLUquadric, boolean z11) {
        gLUquadric.textureCoords = z11 ? 1 : 0;
    }

    private static native void gluSphereAndroid(GL10 gl10, GLUquadric gLUquadric, float f11, int i11, int i12, int i13, int i14, int i15, int i16, boolean z11);

    public static int gluUnProject(float f11, float f12, float f13, float[] fArr, int i11, float[] fArr2, int i12, int[] iArr, int i13, float[] fArr3, int i14) {
        float[] fArr4 = gluUnProjectData;
        fArr4[32] = (((f11 - iArr[i13]) * 2.0f) / iArr[i13 + 2]) - 1.0f;
        fArr4[33] = (((f12 - iArr[i13 + 1]) * 2.0f) / iArr[i13 + 3]) - 1.0f;
        fArr4[34] = (f13 * 2.0f) - 1.0f;
        fArr4[35] = 1.0f;
        Matrix.multiplyMM(fArr4, 16, fArr2, i12, fArr, i11);
        com.panoramagl.opengl.matrix.Matrix.invertM(fArr4, 0, fArr4, 16);
        Matrix.multiplyMV(fArr4, 36, fArr4, 0, fArr4, 32);
        float f14 = fArr4[39];
        if (f14 == 0.0d) {
            return 0;
        }
        fArr3[i14] = fArr4[36] / f14;
        fArr3[i14 + 1] = fArr4[37] / fArr4[39];
        fArr3[i14 + 2] = fArr4[38] / fArr4[39];
        return 1;
    }

    static {
        System.loadLibrary("glues");
        gluUnProjectData = new float[40];
    }

    public static void glu3DArc(GL10 gl10, GLUquadric gLUquadric, float f11, float f12, boolean z11, float f13, int i11, int i12) {
        glu3DArcAndroid(gl10, gLUquadric, f11, f12, z11, f13, i11, i12, gLUquadric.normals, gLUquadric.textureCoords, gLUquadric.orientation, gLUquadric.drawStyle, gLUquadric.errorCallback != null);
    }

    public static void gluCylinder(GL10 gl10, GLUquadric gLUquadric, float f11, float f12, float f13, int i11, int i12) {
        gluCylinderAndroid(gl10, gLUquadric, f11, f12, f13, i11, i12, gLUquadric.normals, gLUquadric.textureCoords, gLUquadric.orientation, gLUquadric.drawStyle, gLUquadric.errorCallback != null);
    }

    public static void gluDisk(GL10 gl10, GLUquadric gLUquadric, float f11, float f12, int i11, int i12) {
        gluDiskAndroid(gl10, gLUquadric, f11, f12, i11, i12, gLUquadric.normals, gLUquadric.textureCoords, gLUquadric.orientation, gLUquadric.drawStyle, gLUquadric.errorCallback != null);
    }

    public static void gluHemisphere(GL10 gl10, GLUquadric gLUquadric, boolean z11, float f11, int i11, int i12) {
        gluHemisphereAndroid(gl10, gLUquadric, z11, f11, i11, i12, gLUquadric.normals, gLUquadric.textureCoords, gLUquadric.orientation, gLUquadric.drawStyle, gLUquadric.errorCallback != null);
    }

    public static GLUquadric gluNewQuadric() {
        return new GLUquadric(100000, 0, GLUconstants.GLU_OUTSIDE, GLUconstants.GLU_FILL, null);
    }

    public static void gluPartialDisk(GL10 gl10, GLUquadric gLUquadric, float f11, float f12, int i11, int i12, float f13, float f14) {
        gluPartialDiskAndroid(gl10, gLUquadric, f11, f12, i11, i12, f13, f14, gLUquadric.normals, gLUquadric.textureCoords, gLUquadric.orientation, gLUquadric.drawStyle, gLUquadric.errorCallback != null);
    }

    public static void gluPerspective(GL10 gl10, float f11, float f12, float f13, float f14) {
        float fTan = f13 * ((float) Math.tan(f11 * 0.5f * 0.017453292f));
        float f15 = fTan * f12;
        gl10.glFrustumf(-f15, f15, -fTan, fTan, f13, f14);
    }

    public static void gluQuadricError(GLUquadric gLUquadric, int i11) {
        Method method;
        if (gLUquadric == null || (method = gLUquadric.errorCallback) == null) {
            return;
        }
        try {
            method.invoke(gLUquadric, Integer.valueOf(i11));
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void gluQuadricTexture(GLUquadric gLUquadric, int i11) {
        gLUquadric.textureCoords = i11;
    }

    public static void gluSphere(GL10 gl10, GLUquadric gLUquadric, float f11, int i11, int i12) {
        gluSphereAndroid(gl10, gLUquadric, f11, i11, i12, gLUquadric.normals, gLUquadric.textureCoords, gLUquadric.orientation, gLUquadric.drawStyle, gLUquadric.errorCallback != null);
    }

    public static void gluQuadricCallback(GLUquadric gLUquadric, int i11, Method method) {
        if (i11 != 100103) {
            gluQuadricError(gLUquadric, GLUconstants.GLU_INVALID_ENUM);
        } else {
            gLUquadric.errorCallback = method;
        }
    }

    public static void gluQuadricDrawStyle(GLUquadric gLUquadric, int i11) {
        switch (i11) {
            case GLUconstants.GLU_POINT /* 100010 */:
            case GLUconstants.GLU_LINE /* 100011 */:
            case GLUconstants.GLU_FILL /* 100012 */:
            case GLUconstants.GLU_SILHOUETTE /* 100013 */:
                gLUquadric.drawStyle = i11;
                break;
            default:
                gluQuadricError(gLUquadric, GLUconstants.GLU_INVALID_ENUM);
                break;
        }
    }

    public static void gluQuadricNormals(GLUquadric gLUquadric, int i11) {
        switch (i11) {
            case 100000:
            case GLUconstants.GLU_FLAT /* 100001 */:
            case GLUconstants.GLU_NONE /* 100002 */:
                gLUquadric.normals = i11;
                break;
            default:
                gluQuadricError(gLUquadric, GLUconstants.GLU_INVALID_ENUM);
                break;
        }
    }

    public static void gluQuadricOrientation(GLUquadric gLUquadric, int i11) {
        switch (i11) {
            case GLUconstants.GLU_OUTSIDE /* 100020 */:
            case GLUconstants.GLU_INSIDE /* 100021 */:
                gLUquadric.orientation = i11;
                break;
            default:
                gluQuadricError(gLUquadric, GLUconstants.GLU_INVALID_ENUM);
                break;
        }
    }

    public static void gluDeleteQuadric(GLUquadric gLUquadric) {
    }
}
