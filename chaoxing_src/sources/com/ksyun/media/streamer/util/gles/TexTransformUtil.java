package com.ksyun.media.streamer.util.gles;

import android.graphics.PointF;
import android.opengl.Matrix;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TexTransformUtil {
    public static final int COORDS_COUNT = 4;
    public static final int COORDS_PER_VERTEX = 2;
    public static final int COORDS_STRIDE = 8;
    public static final float[] TEX_COORDS;
    public static final FloatBuffer TEX_COORDS_BUF;
    public static final float[] TEX_MIRROR_COORDS;
    public static final FloatBuffer TEX_MIRROR_COORDS_BUF;
    public static final float[] VERTEX_COORDS;
    public static final FloatBuffer VERTEX_COORDS_BUF;
    public static final float[] VERTEX_MIRROR_COORDS;
    public static final FloatBuffer VERTEX_MIRROR_COORDS_BUF;

    /* renamed from: a */
    protected static final int f108190a = 4;

    /* renamed from: a */
    private static float m114596a(float f11) {
        return 1.0f - f11;
    }

    public static int getCoordsPerVertex() {
        return 2;
    }

    public static FloatBuffer getCropTexCoordsBuf(float f11, float f12) {
        return getTexCoordsBuf(f11, f12, 0, false, false);
    }

    public static FloatBuffer getHFlipTexCoordsBuf() {
        return getTexCoordsBuf(0.0f, 0.0f, 0, true, false);
    }

    public static FloatBuffer getRotateTexCoordsBuf(int i11) {
        return getTexCoordsBuf(0.0f, 0.0f, i11, false, false);
    }

    public static FloatBuffer getTexCoordsBuf() {
        return TEX_COORDS_BUF;
    }

    public static FloatBuffer getVFlipTexCoordsBuf() {
        return getTexCoordsBuf(0.0f, 0.0f, 0, false, true);
    }

    public static int getVertexCount() {
        return 4;
    }

    static {
        float[] fArr = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        TEX_COORDS = fArr;
        TEX_COORDS_BUF = GlUtil.createFloatBuffer(fArr);
        float[] fArr2 = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f};
        TEX_MIRROR_COORDS = fArr2;
        TEX_MIRROR_COORDS_BUF = GlUtil.createFloatBuffer(fArr2);
        float[] fArr3 = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        VERTEX_COORDS = fArr3;
        VERTEX_COORDS_BUF = GlUtil.createFloatBuffer(fArr3);
        float[] fArr4 = {1.0f, -1.0f, -1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f};
        VERTEX_MIRROR_COORDS = fArr4;
        VERTEX_MIRROR_COORDS_BUF = GlUtil.createFloatBuffer(fArr4);
    }

    /* renamed from: a */
    private static float m114597a(float f11, float f12) {
        return f11 == 0.0f ? f12 : 1.0f - f12;
    }

    public static PointF calCrop(float f11, float f12) {
        PointF pointF = new PointF();
        if (f11 > f12) {
            pointF.x = 1.0f - (f12 / f11);
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = 1.0f - (f11 / f12);
        }
        pointF.x /= 2.0f;
        pointF.y /= 2.0f;
        return pointF;
    }

    public static void calTransformMatrix(float[] fArr, float f11, float f12, int i11) {
        int i12 = i11 % 360;
        if (i12 % 90 != 0) {
            return;
        }
        Matrix.setIdentityM(fArr, 0);
        Matrix.translateM(fArr, 0, 0.0f, f12, 0.0f);
        Matrix.scaleM(fArr, 0, f11, -f12, 1.0f);
        if (i12 == 0) {
            Matrix.translateM(fArr, 0, 0.0f, 0.0f, 0.0f);
        } else if (i12 == 90) {
            Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
        } else if (i12 == 180) {
            Matrix.translateM(fArr, 0, 1.0f, 1.0f, 0.0f);
        } else if (i12 == 270) {
            Matrix.translateM(fArr, 0, 0.0f, 1.0f, 0.0f);
        }
        Matrix.rotateM(fArr, 0, i12, 0.0f, 0.0f, 1.0f);
    }

    public static FloatBuffer getTexCoordsBuf(float f11, float f12, float f13, float f14, int i11, boolean z11, boolean z12) {
        float f15;
        float f16;
        float f17;
        float f18;
        boolean z13;
        boolean z14;
        float[] fArr = TEX_COORDS;
        int length = fArr.length;
        float[] fArr2 = new float[length];
        float[] fArr3 = new float[fArr.length];
        System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        if (i11 % 180 != 0) {
            f18 = f11;
            f17 = f12;
            f16 = f13;
            f15 = f14;
            z14 = z11;
            z13 = z12;
        } else {
            f15 = f11;
            f16 = f12;
            f17 = f13;
            f18 = f14;
            z13 = z11;
            z14 = z12;
        }
        if (f11 != 0.0f || f12 != 0.0f || f13 != 0.0f || f14 != 0.0f) {
            fArr2[0] = f15;
            float f19 = 1.0f - f17;
            fArr2[2] = f19;
            fArr2[4] = f15;
            fArr2[6] = f19;
            fArr2[1] = f18;
            fArr2[3] = f18;
            float f21 = 1.0f - f16;
            fArr2[5] = f21;
            fArr2[7] = f21;
        }
        if (z13) {
            for (int i12 = 0; i12 < length; i12 += 2) {
                fArr2[i12] = m114596a(fArr2[i12]);
            }
        }
        if (z14) {
            for (int i13 = 0; i13 < length; i13 += 2) {
                int i14 = i13 + 1;
                fArr2[i14] = m114596a(fArr2[i14]);
            }
        }
        if (i11 == 90) {
            System.arraycopy(fArr2, 4, fArr3, 0, 2);
            System.arraycopy(fArr2, 0, fArr3, 2, 2);
            System.arraycopy(fArr2, 6, fArr3, 4, 2);
            System.arraycopy(fArr2, 2, fArr3, 6, 2);
        } else if (i11 == 180) {
            System.arraycopy(fArr2, 6, fArr3, 0, 2);
            System.arraycopy(fArr2, 4, fArr3, 2, 2);
            System.arraycopy(fArr2, 2, fArr3, 4, 2);
            System.arraycopy(fArr2, 0, fArr3, 6, 2);
        } else if (i11 != 270) {
            System.arraycopy(fArr2, 0, fArr3, 0, length);
        } else {
            System.arraycopy(fArr2, 2, fArr3, 0, 2);
            System.arraycopy(fArr2, 6, fArr3, 2, 2);
            System.arraycopy(fArr2, 0, fArr3, 4, 2);
            System.arraycopy(fArr2, 4, fArr3, 6, 2);
        }
        return GlUtil.createFloatBuffer(fArr3);
    }

    public static FloatBuffer getTexMirrorCoordsBuf() {
        return TEX_MIRROR_COORDS_BUF;
    }

    public static FloatBuffer getVertexArray() {
        return VERTEX_COORDS_BUF;
    }

    public static FloatBuffer getVertexCoordsBuf() {
        return VERTEX_COORDS_BUF;
    }

    public static FloatBuffer getVertexMirrorCoordsBuf() {
        return VERTEX_MIRROR_COORDS_BUF;
    }

    public static int getVertexStride() {
        return 8;
    }

    private TexTransformUtil() {
    }

    public static FloatBuffer getTexCoordsBuf(float f11, float f12, int i11, boolean z11, boolean z12) {
        float[] fArr = TEX_COORDS;
        int length = fArr.length;
        float[] fArr2 = new float[length];
        float[] fArr3 = new float[fArr.length];
        System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        if (i11 % 180 != 0) {
            f12 = f11;
            f11 = f12;
            z12 = z11;
            z11 = z12;
        }
        if (f11 != 0.0f || f12 != 0.0f) {
            for (int i12 = 0; i12 < length; i12 += 2) {
                fArr2[i12] = m114597a(fArr2[i12], f11);
                int i13 = i12 + 1;
                fArr2[i13] = m114597a(fArr2[i13], f12);
            }
        }
        if (z11) {
            for (int i14 = 0; i14 < length; i14 += 2) {
                fArr2[i14] = m114596a(fArr2[i14]);
            }
        }
        if (z12) {
            for (int i15 = 0; i15 < length; i15 += 2) {
                int i16 = i15 + 1;
                fArr2[i16] = m114596a(fArr2[i16]);
            }
        }
        if (i11 == 90) {
            System.arraycopy(fArr2, 4, fArr3, 0, 2);
            System.arraycopy(fArr2, 0, fArr3, 2, 2);
            System.arraycopy(fArr2, 6, fArr3, 4, 2);
            System.arraycopy(fArr2, 2, fArr3, 6, 2);
        } else if (i11 == 180) {
            System.arraycopy(fArr2, 6, fArr3, 0, 2);
            System.arraycopy(fArr2, 4, fArr3, 2, 2);
            System.arraycopy(fArr2, 2, fArr3, 4, 2);
            System.arraycopy(fArr2, 0, fArr3, 6, 2);
        } else if (i11 != 270) {
            System.arraycopy(fArr2, 0, fArr3, 0, length);
        } else {
            System.arraycopy(fArr2, 2, fArr3, 0, 2);
            System.arraycopy(fArr2, 6, fArr3, 2, 2);
            System.arraycopy(fArr2, 0, fArr3, 4, 2);
            System.arraycopy(fArr2, 4, fArr3, 6, 2);
        }
        return GlUtil.createFloatBuffer(fArr3);
    }
}
