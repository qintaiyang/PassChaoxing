package io.agora.base.internal.video;

import android.opengl.GLES20;
import androidx.annotation.Nullable;
import io.agora.base.VideoFrame;
import io.agora.base.internal.video.RendererCommon;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class GlGenericDrawer implements RendererCommon.GlDrawer {
    private static final String ALPHA_VERTEX_SHADER_STRING = "varying vec2 tc;\nvarying vec2 channelCoordinates[4];\nattribute vec4 in_pos;\nattribute vec4 in_tc;\nuniform mat4 tex_mat;\nuniform float texelWidthOffset;\nvoid main() {\n  gl_Position = in_pos;\n  tc = (tex_mat * in_tc).xy;\n  vec2 singleStepOffset = vec2(texelWidthOffset, 0.0);\n  channelCoordinates[0] = tc - 1.5 * singleStepOffset;\n  channelCoordinates[1] = channelCoordinates[0] + singleStepOffset;\n  channelCoordinates[2] = channelCoordinates[1] + singleStepOffset;\n  channelCoordinates[3] = channelCoordinates[2] + singleStepOffset;\n}\n";
    private static final String DEFAULT_VERTEX_SHADER_STRING = "varying vec2 tc;\nattribute vec4 in_pos;\nattribute vec4 in_tc;\nuniform mat4 tex_mat;\nvoid main() {\n  gl_Position = in_pos;\n  tc = (tex_mat * in_tc).xy;\n}\n";
    private static final String INPUT_TEXTURE_COORDINATE_NAME = "in_tc";
    private static final String INPUT_VERTEX_COORDINATE_NAME = "in_pos";
    private static final String TEXTURE_MATRIX_NAME = "tex_mat";

    @Nullable
    private GlShader currentShader;

    @Nullable
    private ShaderType currentShaderType;
    private final String genericFragmentSource;
    private int inPosLocation;
    private int inTcLocation;
    private final ShaderCallbacks shaderCallbacks;
    private int texMatrixLocation;
    private FloatBuffer textureCropCoord;
    private String vertexShader;
    private static float[] g_color601_full = {1.0f, 1.0f, 1.0f, 0.0f, -0.344136f, 1.772f, 1.402f, -0.714136f, 0.0f};
    private static float[] g_color601_limit = {1.164384f, 1.164384f, 1.164384f, 0.0f, -0.391762f, 2.017232f, 1.596027f, -0.812968f, 0.0f};
    private static float[] g_color709_full = {1.0f, 1.0f, 1.0f, 0.0f, -0.187324f, 1.8556f, 1.5748f, -0.468124f, 0.0f};
    private static float[] g_color709_limit = {1.164384f, 1.164384f, 1.164384f, 0.0f, -0.213249f, 2.112402f, 1.792741f, -0.532909f, 0.0f};
    private static float[] g_color2020_full = {1.0f, 1.0f, 1.0f, 0.0f, -0.164553f, 1.8814f, 1.4746f, -0.571353f, 0.0f};
    private static float[] g_color2020_limit = {1.164384f, 1.164384f, 1.164384f, 0.0f, -0.187326f, 2.141772f, 1.678674f, -0.650424f, 0.0f};
    private static final FloatBuffer FULL_RECTANGLE_BUFFER = GlUtil.createFloatBuffer(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
    private static final FloatBuffer FULL_RECTANGLE_TEXTURE_BUFFER = GlUtil.createFloatBuffer(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ShaderCallbacks {
        void onNewShader(GlShader glShader);

        void onPrepareShader(GlShader glShader, float[] fArr, int i11, int i12, int i13, int i14);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ShaderType {
        OES,
        RGB,
        YUV,
        ALPHA,
        OESA,
        RGBA
    }

    public GlGenericDrawer(String str, ShaderCallbacks shaderCallbacks) {
        this(DEFAULT_VERTEX_SHADER_STRING, str, shaderCallbacks);
    }

    private void prepareShader(ShaderType shaderType, float[] fArr, int i11, int i12, int i13, int i14) {
        prepareShader(shaderType, fArr, i11, i12, i13, i14, null);
    }

    @Override // io.agora.base.internal.video.RendererCommon.GlDrawer
    public void drawYuv(int[] iArr, int i11, float[] fArr, int i12, int i13, int i14, int i15, int i16, int i17) {
        drawYuv(iArr, i11, fArr, i12, i13, i14, i15, i16, i17, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.agora.base.internal.video.GlGenericDrawer$1 */
    public static /* synthetic */ class C340321 {
        static final /* synthetic */ int[] $SwitchMap$io$agora$base$VideoFrame$ColorSpace$Matrix;

        static {
            int[] iArr = new int[VideoFrame.ColorSpace.Matrix.values().length];
            $SwitchMap$io$agora$base$VideoFrame$ColorSpace$Matrix = iArr;
            try {
                iArr[VideoFrame.ColorSpace.Matrix.SMPTE170M.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$agora$base$VideoFrame$ColorSpace$Matrix[VideoFrame.ColorSpace.Matrix.BT470BG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$agora$base$VideoFrame$ColorSpace$Matrix[VideoFrame.ColorSpace.Matrix.BT709.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$agora$base$VideoFrame$ColorSpace$Matrix[VideoFrame.ColorSpace.Matrix.BT2020_NCL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$agora$base$VideoFrame$ColorSpace$Matrix[VideoFrame.ColorSpace.Matrix.BT2020_CL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$agora$base$VideoFrame$ColorSpace$Matrix[VideoFrame.ColorSpace.Matrix.Unspecified.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public GlGenericDrawer(String str, String str2, ShaderCallbacks shaderCallbacks) {
        this.vertexShader = str;
        this.genericFragmentSource = str2;
        this.shaderCallbacks = shaderCallbacks;
    }

    public static String createFragmentShaderString(String str, ShaderType shaderType, VideoFrame.ColorSpace colorSpace) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        ShaderType shaderType2 = ShaderType.OES;
        if (shaderType == shaderType2 || shaderType == ShaderType.OESA) {
            sb2.append("#extension GL_OES_EGL_image_external : require\n");
        }
        sb2.append("precision mediump float;\n");
        sb2.append("varying vec2 tc;\n");
        if (shaderType == ShaderType.YUV) {
            sb2.append("uniform mat3 colorMatrix;\n");
            sb2.append("uniform sampler2D y_tex;\n");
            sb2.append("uniform sampler2D u_tex;\n");
            sb2.append("uniform sampler2D v_tex;\n");
            sb2.append("uniform sampler2D a_tex;\n");
            sb2.append("highp vec3 yuv,rgb;\n");
            sb2.append("vec4 sample(vec2 p) {\n");
            if (colorSpace == null || colorSpace.getRange() != VideoFrame.ColorSpace.Range.Full) {
                sb2.append("  yuv[0] = clamp(texture2D(y_tex, p).r, 0.0, 1.0) - 0.0627;\n");
            } else {
                sb2.append("  yuv[0] = clamp(texture2D(y_tex, p).r, 0.0, 1.0);\n");
            }
            sb2.append("  yuv[1] = clamp(texture2D(u_tex, p).r - 0.5, -0.5, 0.5);\n");
            sb2.append("  yuv[2] = clamp(texture2D(v_tex, p).r - 0.5, -0.5, 0.5);\n");
            sb2.append("  rgb = colorMatrix * yuv;\n");
            sb2.append("  return vec4(rgb, clamp(texture2D(a_tex, p).a, 0.0, 1.0));\n");
            sb2.append("}\n");
            sb2.append(str);
        } else if (shaderType == ShaderType.ALPHA) {
            sb2.append("varying vec2 channelCoordinates[4];\n");
            sb2.append("uniform sampler2D tex;\n");
            sb2.append("highp vec4 outData;\n");
            sb2.append("vec4 sample(vec2 p) {\n");
            sb2.append("  outData[0] = clamp(texture2D(tex, channelCoordinates[0]).a, 0.0, 1.0);\n");
            sb2.append("  outData[1] = clamp(texture2D(tex, channelCoordinates[1]).a, 0.0, 1.0);\n");
            sb2.append("  outData[2] = clamp(texture2D(tex, channelCoordinates[2]).a, 0.0, 1.0);\n");
            sb2.append("  outData[3] = clamp(texture2D(tex, channelCoordinates[3]).a, 0.0, 1.0);\n");
            sb2.append("  return outData;\n");
            sb2.append("}\n");
            sb2.append(str);
        } else {
            ShaderType shaderType3 = ShaderType.OESA;
            if (shaderType == shaderType3 || shaderType == ShaderType.RGBA) {
                str2 = shaderType == shaderType3 ? "samplerExternalOES" : "sampler2D";
                sb2.append("uniform ");
                sb2.append(str2);
                sb2.append(" tex;\n");
                sb2.append("uniform sampler2D a_tex;\n");
                sb2.append("highp vec4 outData;\n");
                sb2.append("vec4 sample(vec2 p) {\n");
                sb2.append("  outData = texture2D(tex, p);\n");
                sb2.append("  outData[3] = clamp(texture2D(a_tex, p).a, 0.0, 1.0);\n");
                sb2.append("  return outData;\n");
                sb2.append("}\n");
                sb2.append(str);
            } else {
                str2 = shaderType == shaderType2 ? "samplerExternalOES" : "sampler2D";
                sb2.append("uniform ");
                sb2.append(str2);
                sb2.append(" tex;\n");
                sb2.append(str.replace("sample(", "texture2D(tex, "));
            }
        }
        return sb2.toString();
    }

    private void prepareShader(ShaderType shaderType, float[] fArr, int i11, int i12, int i13, int i14, VideoFrame.ColorSpace colorSpace) {
        int i15;
        GlShader glShader;
        FloatBuffer floatBufferWrap;
        if (shaderType.equals(this.currentShaderType)) {
            i15 = i11;
            glShader = this.currentShader;
        } else {
            this.currentShaderType = shaderType;
            GlShader glShader2 = this.currentShader;
            if (glShader2 != null) {
                glShader2.release();
            }
            ShaderType shaderType2 = ShaderType.ALPHA;
            if (shaderType == shaderType2) {
                this.vertexShader = ALPHA_VERTEX_SHADER_STRING;
            } else {
                this.vertexShader = DEFAULT_VERTEX_SHADER_STRING;
            }
            GlShader glShaderCreateShader = createShader(shaderType, colorSpace);
            this.currentShader = glShaderCreateShader;
            glShaderCreateShader.useProgram();
            if (shaderType == ShaderType.YUV) {
                GLES20.glUniform1i(glShaderCreateShader.getUniformLocation("y_tex"), 0);
                GLES20.glUniform1i(glShaderCreateShader.getUniformLocation("u_tex"), 1);
                GLES20.glUniform1i(glShaderCreateShader.getUniformLocation("v_tex"), 2);
                GLES20.glUniform1i(glShaderCreateShader.getUniformLocation("a_tex"), 3);
                if (colorSpace != null) {
                    VideoFrame.ColorSpace.Range range = colorSpace.getRange();
                    switch (C340321.$SwitchMap$io$agora$base$VideoFrame$ColorSpace$Matrix[colorSpace.getMatrix().ordinal()]) {
                        case 1:
                        case 2:
                            if (range != VideoFrame.ColorSpace.Range.Full) {
                                floatBufferWrap = FloatBuffer.wrap(g_color601_limit);
                                break;
                            } else {
                                floatBufferWrap = FloatBuffer.wrap(g_color601_full);
                                break;
                            }
                        case 3:
                            if (range != VideoFrame.ColorSpace.Range.Full) {
                                floatBufferWrap = FloatBuffer.wrap(g_color709_limit);
                                break;
                            } else {
                                floatBufferWrap = FloatBuffer.wrap(g_color709_full);
                                break;
                            }
                        case 4:
                        case 5:
                            if (range != VideoFrame.ColorSpace.Range.Full) {
                                floatBufferWrap = FloatBuffer.wrap(g_color2020_limit);
                                break;
                            } else {
                                floatBufferWrap = FloatBuffer.wrap(g_color2020_full);
                                break;
                            }
                        case 6:
                            if (range != VideoFrame.ColorSpace.Range.Full) {
                                floatBufferWrap = FloatBuffer.wrap(g_color601_limit);
                                break;
                            } else {
                                floatBufferWrap = FloatBuffer.wrap(g_color601_full);
                                break;
                            }
                        default:
                            if (range != VideoFrame.ColorSpace.Range.Full) {
                                floatBufferWrap = FloatBuffer.wrap(g_color709_limit);
                                break;
                            } else {
                                floatBufferWrap = FloatBuffer.wrap(g_color709_full);
                                break;
                            }
                    }
                } else {
                    floatBufferWrap = FloatBuffer.wrap(g_color601_limit);
                }
                GLES20.glUniformMatrix3fv(glShaderCreateShader.getUniformLocation("colorMatrix"), 1, false, floatBufferWrap);
                i15 = i11;
            } else if (shaderType == shaderType2) {
                GLES20.glUniform1i(glShaderCreateShader.getUniformLocation("tex"), 0);
                i15 = i11;
                GLES20.glUniform1f(glShaderCreateShader.getUniformLocation("texelWidthOffset"), 1.0f / i15);
            } else {
                i15 = i11;
                if (shaderType == ShaderType.OESA || shaderType == ShaderType.RGBA) {
                    GLES20.glUniform1i(glShaderCreateShader.getUniformLocation("tex"), 0);
                    GLES20.glUniform1i(glShaderCreateShader.getUniformLocation("a_tex"), 3);
                } else {
                    GLES20.glUniform1i(glShaderCreateShader.getUniformLocation("tex"), 0);
                }
            }
            GlUtil.checkNoGLES2Error("Create shader");
            this.shaderCallbacks.onNewShader(glShaderCreateShader);
            this.texMatrixLocation = glShaderCreateShader.getUniformLocation(TEXTURE_MATRIX_NAME);
            this.inPosLocation = glShaderCreateShader.getAttribLocation(INPUT_VERTEX_COORDINATE_NAME);
            this.inTcLocation = glShaderCreateShader.getAttribLocation(INPUT_TEXTURE_COORDINATE_NAME);
            glShader = glShaderCreateShader;
        }
        glShader.useProgram();
        GLES20.glEnableVertexAttribArray(this.inPosLocation);
        GLES20.glVertexAttribPointer(this.inPosLocation, 2, 5126, false, 0, (Buffer) FULL_RECTANGLE_BUFFER);
        GLES20.glEnableVertexAttribArray(this.inTcLocation);
        FloatBuffer floatBuffer = this.textureCropCoord;
        if (floatBuffer != null) {
            GLES20.glVertexAttribPointer(this.inTcLocation, 2, 5126, false, 0, (Buffer) floatBuffer);
        } else {
            GLES20.glVertexAttribPointer(this.inTcLocation, 2, 5126, false, 0, (Buffer) FULL_RECTANGLE_TEXTURE_BUFFER);
        }
        GLES20.glUniformMatrix4fv(this.texMatrixLocation, 1, false, fArr, 0);
        this.shaderCallbacks.onPrepareShader(glShader, fArr, i15, i12, i13, i14);
        GlUtil.checkNoGLES2Error("Prepare shader");
    }

    public GlShader createShader(ShaderType shaderType, VideoFrame.ColorSpace colorSpace) {
        return new GlShader(this.vertexShader, createFragmentShaderString(this.genericFragmentSource, shaderType, colorSpace));
    }

    @Override // io.agora.base.internal.video.RendererCommon.GlDrawer
    public void drawAlpha(int i11, float[] fArr, int i12, int i13, int i14, int i15, int i16, int i17) {
        prepareShader(ShaderType.ALPHA, fArr, i12, i13, i16, i17);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i11);
        GLES20.glViewport(i14, i15, i16, i17);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindTexture(3553, 0);
    }

    @Override // io.agora.base.internal.video.RendererCommon.GlDrawer
    public void drawOes(int i11, int i12, float[] fArr, int i13, int i14, int i15, int i16, int i17, int i18) {
        prepareShader(i12 > 0 ? ShaderType.OESA : ShaderType.OES, fArr, i13, i14, i17, i18);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i11);
        if (i12 > 0) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, i12);
        }
        GLES20.glViewport(i15, i16, i17, i18);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindTexture(36197, 0);
        if (i12 > 0) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, 0);
        }
    }

    @Override // io.agora.base.internal.video.RendererCommon.GlDrawer
    public void drawRgb(int i11, int i12, float[] fArr, int i13, int i14, int i15, int i16, int i17, int i18) {
        prepareShader(i12 > 0 ? ShaderType.RGBA : ShaderType.RGB, fArr, i13, i14, i17, i18);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i11);
        if (i12 > 0) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, i12);
        }
        GLES20.glViewport(i15, i16, i17, i18);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindTexture(3553, 0);
        if (i12 > 0) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, 0);
        }
    }

    @Override // io.agora.base.internal.video.RendererCommon.GlDrawer
    public void drawYuv(int[] iArr, int i11, float[] fArr, int i12, int i13, int i14, int i15, int i16, int i17, VideoFrame.ColorSpace colorSpace) {
        prepareShader(ShaderType.YUV, fArr, i12, i13, i16, i17, colorSpace);
        for (int i18 = 0; i18 < 3; i18++) {
            GLES20.glActiveTexture(33984 + i18);
            GLES20.glBindTexture(3553, iArr[i18]);
        }
        if (i11 > 0) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, i11);
        }
        GLES20.glViewport(i14, i15, i16, i17);
        GLES20.glDrawArrays(5, 0, 4);
        for (int i19 = 0; i19 < 3; i19++) {
            GLES20.glActiveTexture(i19 + 33984);
            GLES20.glBindTexture(3553, 0);
        }
        if (i11 > 0) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, 0);
        }
    }

    @Override // io.agora.base.internal.video.RendererCommon.GlDrawer
    public void release() {
        GlShader glShader = this.currentShader;
        if (glShader != null) {
            glShader.release();
            this.currentShader = null;
            this.currentShaderType = null;
        }
    }

    @Override // io.agora.base.internal.video.RendererCommon.GlDrawer
    public void setTextureCropCoord(FloatBuffer floatBuffer) {
        if (floatBuffer != null) {
            this.textureCropCoord = floatBuffer;
        }
    }

    public GlGenericDrawer(String str, String str2, FloatBuffer floatBuffer, ShaderCallbacks shaderCallbacks) {
        this.vertexShader = str;
        this.genericFragmentSource = str2;
        this.textureCropCoord = floatBuffer;
        this.shaderCallbacks = shaderCallbacks;
    }
}
