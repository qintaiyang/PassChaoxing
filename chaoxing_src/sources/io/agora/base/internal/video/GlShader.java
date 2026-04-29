package io.agora.base.internal.video;

import android.opengl.GLES20;
import io.agora.base.internal.Logging;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class GlShader {
    private static final String TAG = "GlShader";
    private int program;

    public void setVertexAttribArray(String str, int i11, FloatBuffer floatBuffer) {
        setVertexAttribArray(str, i11, 0, floatBuffer);
    }

    public int getAttribLocation(String str) {
        int i11 = this.program;
        if (i11 == -1) {
            throw new RuntimeException("The program has been released");
        }
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(i11, str);
        if (iGlGetAttribLocation >= 0) {
            return iGlGetAttribLocation;
        }
        throw new RuntimeException("Could not locate '" + str + "' in program");
    }

    public int getUniformLocation(String str) {
        int i11 = this.program;
        if (i11 == -1) {
            throw new RuntimeException("The program has been released");
        }
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(i11, str);
        if (iGlGetUniformLocation >= 0) {
            return iGlGetUniformLocation;
        }
        throw new RuntimeException("Could not locate uniform '" + str + "' in program");
    }

    public void release() {
        Logging.m137316d(TAG, "Deleting shader.");
        int i11 = this.program;
        if (i11 != -1) {
            GLES20.glDeleteProgram(i11);
            this.program = -1;
        }
    }

    public void setVertexAttribArray(String str, int i11, int i12, FloatBuffer floatBuffer) {
        if (this.program == -1) {
            throw new RuntimeException("The program has been released");
        }
        int attribLocation = getAttribLocation(str);
        GLES20.glEnableVertexAttribArray(attribLocation);
        GLES20.glVertexAttribPointer(attribLocation, i11, 5126, false, i12, (Buffer) floatBuffer);
        GlUtil.checkNoGLES2Error("setVertexAttribArray");
    }

    public void useProgram() {
        if (this.program == -1) {
            throw new RuntimeException("The program has been released");
        }
        synchronized (EglBase.lock) {
            GLES20.glUseProgram(this.program);
        }
        GlUtil.checkNoGLES2Error("glUseProgram");
    }

    public GlShader(String str, String str2) {
        int iCompileShader = compileShader(35633, str);
        int iCompileShader2 = compileShader(35632, str2);
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.program = iGlCreateProgram;
        if (iGlCreateProgram != 0) {
            Logging.m137316d(TAG, "program created.");
            GLES20.glAttachShader(this.program, iCompileShader);
            GLES20.glAttachShader(this.program, iCompileShader2);
            GLES20.glLinkProgram(this.program);
            int[] iArr = {0};
            GLES20.glGetProgramiv(this.program, 35714, iArr, 0);
            if (iArr[0] == 1) {
                GLES20.glDeleteShader(iCompileShader);
                GLES20.glDeleteShader(iCompileShader2);
                GlUtil.checkNoGLES2Error("Creating GlShader");
                return;
            } else {
                Logging.m137317e(TAG, "Could not link program: " + GLES20.glGetProgramInfoLog(this.program));
                GLES20.glDeleteProgram(this.program);
                throw new RuntimeException(GLES20.glGetProgramInfoLog(this.program));
            }
        }
        GLES20.glDeleteShader(iCompileShader);
        GLES20.glDeleteShader(iCompileShader2);
        throw new RuntimeException("glCreateProgram() failed. GLES20 error: " + GLES20.glGetError());
    }

    private static int compileShader(int i11, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i11);
        if (iGlCreateShader != 0) {
            GLES20.glShaderSource(iGlCreateShader, str);
            GLES20.glCompileShader(iGlCreateShader);
            int[] iArr = {0};
            GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
            if (iArr[0] == 1) {
                GlUtil.checkNoGLES2Error("compileShader");
                return iGlCreateShader;
            }
            Logging.m137317e(TAG, "Compile error " + GLES20.glGetShaderInfoLog(iGlCreateShader) + " in shader:\n" + str);
            GLES20.glDeleteShader(iGlCreateShader);
            throw new RuntimeException(GLES20.glGetShaderInfoLog(iGlCreateShader));
        }
        throw new RuntimeException("glCreateShader() failed. GLES20 error: " + GLES20.glGetError());
    }
}
