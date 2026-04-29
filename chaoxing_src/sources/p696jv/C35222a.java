package p696jv;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLException;
import android.opengl.GLUtils;
import android.util.Log;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.chaoxing.mobile.fanya.p229ui.TeacherCourseMangeActivity;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jv.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C35222a {

    /* renamed from: a */
    public static final int f133062a = -1;

    /* renamed from: b */
    public static final int f133063b = 4;

    /* renamed from: a */
    public static int m140150a(FloatBuffer floatBuffer) {
        int[] iArr = new int[1];
        GLES20.glGenBuffers(1, iArr, 0);
        m140157h(iArr[0], floatBuffer);
        return iArr[0];
    }

    /* renamed from: d */
    public static int m140153d(String str, int i11) {
        int[] iArr = new int[1];
        int iGlCreateShader = GLES20.glCreateShader(i11);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        Log.d("Load Shader Failed", "Compilation\n" + GLES20.glGetShaderInfoLog(iGlCreateShader));
        return 0;
    }

    /* renamed from: e */
    public static int m140154e(Bitmap bitmap, int i11, boolean z11) {
        int[] iArr = new int[1];
        if (i11 == -1) {
            GLES20.glGenTextures(1, iArr, 0);
            GLES20.glBindTexture(3553, iArr[0]);
            GLES20.glTexParameterf(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729.0f);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
        } else {
            GLES20.glBindTexture(3553, i11);
            GLUtils.texSubImage2D(3553, 0, 0, 0, bitmap);
            iArr[0] = i11;
        }
        if (z11) {
            bitmap.recycle();
        }
        return iArr[0];
    }

    /* renamed from: g */
    public static FloatBuffer m140156g(float[] fArr) {
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr).position(0);
        return floatBufferAsFloatBuffer;
    }

    /* renamed from: f */
    public static void m140155f(int i11, int i12, int i13) {
        GLES20.glTexParameterf(i11, BmLocated.HALF_RIGHT_BOTTOM, i12);
        GLES20.glTexParameterf(i11, 10241, i13);
        GLES20.glTexParameteri(i11, 10242, 33071);
        GLES20.glTexParameteri(i11, 10243, 33071);
    }

    /* renamed from: b */
    public static int m140151b(float[] fArr) {
        return m140150a(m140156g(fArr));
    }

    /* renamed from: c */
    public static int m140152c(int i11, int i12) throws GLException {
        int iGlCreateProgram = GLES20.glCreateProgram();
        if (iGlCreateProgram != 0) {
            GLES20.glAttachShader(iGlCreateProgram, i11);
            GLES20.glAttachShader(iGlCreateProgram, i12);
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] == 1) {
                return iGlCreateProgram;
            }
            GLES20.glDeleteProgram(iGlCreateProgram);
            throw new RuntimeException("Could not link program");
        }
        throw new RuntimeException("Could not create program");
    }

    /* renamed from: h */
    public static void m140157h(int i11, FloatBuffer floatBuffer) {
        GLES20.glBindBuffer(TeacherCourseMangeActivity.f44979D, i11);
        GLES20.glBufferData(TeacherCourseMangeActivity.f44979D, floatBuffer.capacity() * 4, floatBuffer, 35044);
        GLES20.glBindBuffer(TeacherCourseMangeActivity.f44979D, 0);
    }
}
