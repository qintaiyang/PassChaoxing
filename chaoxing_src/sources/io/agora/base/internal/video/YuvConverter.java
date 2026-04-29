package io.agora.base.internal.video;

import android.graphics.Matrix;
import android.opengl.GLES20;
import androidx.annotation.Nullable;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.JavaI420Buffer;
import io.agora.base.VideoFrame;
import io.agora.base.internal.CalledByNative;
import io.agora.base.internal.JniCommon;
import io.agora.base.internal.Logging;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.GlGenericDrawer;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class YuvConverter {
    private static final boolean DEBUG = false;
    private static final String FRAGMENT_SHADER = "uniform vec2 xUnit;\nuniform vec4 coeffs;\n\nvoid main() {\n  gl_FragColor.r = coeffs.a + dot(coeffs.rgb,\n      sample(tc - 1.5 * xUnit).rgb);\n  gl_FragColor.g = coeffs.a + dot(coeffs.rgb,\n      sample(tc - 0.5 * xUnit).rgb);\n  gl_FragColor.b = coeffs.a + dot(coeffs.rgb,\n      sample(tc + 0.5 * xUnit).rgb);\n  gl_FragColor.a = coeffs.a + dot(coeffs.rgb,\n      sample(tc + 1.5 * xUnit).rgb);\n}\n";
    private static boolean enableConvertPerLog = false;
    private static boolean enablePboOpt = true;
    private long convertTimeCounter;
    private long convertTimeInNS;
    private final GlGenericDrawer drawer;
    private final GPUPBOUtil gpupboUtil;
    private final GlTextureFrameBuffer i420TextureFrameBuffer;
    private final ShaderCallbacks shaderCallbacks;
    private final ThreadUtils.ThreadChecker threadChecker;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ShaderCallbacks implements GlGenericDrawer.ShaderCallbacks {
        private float[] coeffs;
        private int coeffsLoc;
        private VideoFrame.ColorSpace colorSpace;
        private float stepSize;
        private int xUnitLoc;
        private static final float[] yCoeffs_bit601_limit = {0.256788f, 0.504129f, 0.0979059f, 0.0627451f};
        private static final float[] uCoeffs_bit601_limit = {-0.148223f, -0.290993f, 0.439216f, 0.501961f};
        private static final float[] vCoeffs_bit601_limit = {0.439216f, -0.367788f, -0.0714274f, 0.501961f};
        private static final float[] yCoeffs_bit601_full = {0.299f, 0.587f, 0.114f, 0.0f};
        private static final float[] uCoeffs_bit601_full = {-0.168736f, -0.331264f, 0.5f, 0.5f};
        private static final float[] vCoeffs_bit601_full = {0.5f, -0.418688f, -0.0813124f, 0.5f};
        private static final float[] yCoeffs_bit709_limit = {0.183f, 0.614f, 0.062f, 0.0627451f};
        private static final float[] uCoeffs_bit709_limit = {-0.101f, -0.339f, 0.439f, 0.5f};
        private static final float[] vCoeffs_bit709_limit = {0.439f, -0.399f, -0.04f, 0.5f};
        private static final float[] yCoeffs_bit709_full = {0.2126f, 0.7154f, 0.072f, 0.0f};
        private static final float[] uCoeffs_bit709_full = {-0.1145f, -0.3855f, 0.5f, 0.5f};
        private static final float[] vCoeffs_bit709_full = {0.5f, -0.4543f, -0.0457f, 0.5f};

        private ShaderCallbacks() {
            this.colorSpace = new WrappedNativeColorSpace(VideoFrame.ColorSpace.Range.Full.getRange(), VideoFrame.ColorSpace.Matrix.SMPTE170M.getMatrix(), VideoFrame.ColorSpace.Transfer.SMPTE170M.getTransfer(), VideoFrame.ColorSpace.Primary.kSMPTE170M.getPrimary());
        }

        @Override // io.agora.base.internal.video.GlGenericDrawer.ShaderCallbacks
        public void onPrepareShader(GlShader glShader, float[] fArr, int i11, int i12, int i13, int i14) {
            GLES20.glUniform4fv(this.coeffsLoc, 1, this.coeffs, 0);
            int i15 = this.xUnitLoc;
            float f11 = this.stepSize;
            float f12 = i11;
            GLES20.glUniform2f(i15, (fArr[0] * f11) / f12, (f11 * fArr[1]) / f12);
        }

        public void setColorSpace(VideoFrame.ColorSpace colorSpace) {
            if (colorSpace != null) {
                this.colorSpace = colorSpace;
            }
        }

        public void setPlaneU() {
            if (this.colorSpace.getRange() == VideoFrame.ColorSpace.Range.Full) {
                if (this.colorSpace.getMatrix() == VideoFrame.ColorSpace.Matrix.BT709) {
                    this.coeffs = uCoeffs_bit709_full;
                } else {
                    this.coeffs = uCoeffs_bit601_full;
                }
            } else if (this.colorSpace.getMatrix() == VideoFrame.ColorSpace.Matrix.BT709) {
                this.coeffs = uCoeffs_bit709_limit;
            } else {
                this.coeffs = uCoeffs_bit601_limit;
            }
            this.stepSize = 2.0f;
        }

        public void setPlaneV() {
            if (this.colorSpace.getRange() == VideoFrame.ColorSpace.Range.Full) {
                if (this.colorSpace.getMatrix() == VideoFrame.ColorSpace.Matrix.BT709) {
                    this.coeffs = vCoeffs_bit709_full;
                } else {
                    this.coeffs = vCoeffs_bit601_full;
                }
            } else if (this.colorSpace.getMatrix() == VideoFrame.ColorSpace.Matrix.BT709) {
                this.coeffs = vCoeffs_bit709_limit;
            } else {
                this.coeffs = vCoeffs_bit601_limit;
            }
            this.stepSize = 2.0f;
        }

        public void setPlaneY() {
            if (this.colorSpace.getRange() == VideoFrame.ColorSpace.Range.Full) {
                if (this.colorSpace.getMatrix() == VideoFrame.ColorSpace.Matrix.BT709) {
                    this.coeffs = yCoeffs_bit709_full;
                } else {
                    this.coeffs = yCoeffs_bit601_full;
                }
            } else if (this.colorSpace.getMatrix() == VideoFrame.ColorSpace.Matrix.BT709) {
                this.coeffs = yCoeffs_bit709_limit;
            } else {
                this.coeffs = yCoeffs_bit601_limit;
            }
            this.stepSize = 1.0f;
        }

        @Override // io.agora.base.internal.video.GlGenericDrawer.ShaderCallbacks
        public void onNewShader(GlShader glShader) {
            this.xUnitLoc = glShader.getUniformLocation("xUnit");
            this.coeffsLoc = glShader.getUniformLocation("coeffs");
        }
    }

    public VideoFrame.I420Buffer convert(VideoFrame.TextureBuffer textureBuffer) {
        return convert(textureBuffer, null);
    }

    @CalledByNative
    public static void setEnableConvertPerLog(boolean z11) {
        enableConvertPerLog = z11;
    }

    @CalledByNative
    public static void setEnablePboOpt(boolean z11) {
        enablePboOpt = z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public VideoFrame.I420Buffer convert(VideoFrame.TextureBuffer textureBuffer, @Nullable VideoFrame.ColorSpace colorSpace) {
        ByteBuffer byteBuffer;
        int i11;
        boolean z11;
        final ByteBuffer byteBuffer2;
        this.threadChecker.checkIsOnValidThread();
        int width = textureBuffer.getWidth();
        int height = textureBuffer.getHeight();
        int i12 = ((width + 7) / 8) * 8;
        int i13 = (height + 1) / 2;
        int i14 = height + i13;
        ByteBuffer byteBufferNativeAllocateByteBuffer = JniCommon.nativeAllocateByteBuffer(i12 * i14);
        int i15 = i12 / 4;
        Matrix matrix = new Matrix();
        matrix.preTranslate(0.5f, 0.5f);
        matrix.preScale(1.0f, -1.0f);
        matrix.preTranslate(-0.5f, -0.5f);
        this.i420TextureFrameBuffer.setSize(i15, i14);
        GLES20.glBindFramebuffer(36160, this.i420TextureFrameBuffer.getFrameBufferId());
        GlUtil.checkNoGLES2Error("glBindFramebuffer");
        this.shaderCallbacks.setColorSpace(colorSpace);
        this.shaderCallbacks.setPlaneY();
        VideoFrameDrawer.drawTexture(this.drawer, textureBuffer, 0, matrix, width, height, 0, 0, i15, height);
        this.shaderCallbacks.setPlaneU();
        int i16 = i15 / 2;
        VideoFrameDrawer.drawTexture(this.drawer, textureBuffer, 0, matrix, width, height, 0, height, i16, i13);
        this.shaderCallbacks.setPlaneV();
        VideoFrameDrawer.drawTexture(this.drawer, textureBuffer, 0, matrix, width, height, i16, height, i16, i13);
        long jNanoTime = enableConvertPerLog ? System.nanoTime() : 0L;
        if (enablePboOpt) {
            i11 = 36160;
            byteBuffer = byteBufferNativeAllocateByteBuffer;
            z11 = this.gpupboUtil.readFrame(0, 0, this.i420TextureFrameBuffer.getWidth(), this.i420TextureFrameBuffer.getHeight(), 6408, 5121, byteBuffer);
            if (z11) {
                ByteBuffer byteBuffer3 = byteBuffer;
                GLES20.glReadPixels(0, 0, this.i420TextureFrameBuffer.getWidth(), this.i420TextureFrameBuffer.getHeight(), 6408, 5121, byteBuffer3);
                byteBuffer2 = byteBuffer3;
            } else {
                byteBuffer2 = byteBuffer;
            }
            if (enableConvertPerLog) {
                long jNanoTime2 = System.nanoTime() - jNanoTime;
                if (this.convertTimeInNS == 0) {
                    this.convertTimeInNS = jNanoTime2;
                } else {
                    this.convertTimeInNS = (long) ((r8 + jNanoTime2) / 2.0d);
                }
                long j11 = this.convertTimeCounter + 1;
                this.convertTimeCounter = j11;
                if (j11 % 100 == 0) {
                    this.convertTimeCounter = 0L;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("pbo ");
                    sb2.append(z11 ? "YES" : "NO");
                    sb2.append(", avg timing for read pixel, ");
                    sb2.append(this.convertTimeInNS);
                    sb2.append(" ns");
                    Logging.m137320w("YuvConverter", sb2.toString());
                }
            }
            GlUtil.checkNoGLES2Error("YuvConverter.convert");
            GLES20.glBindFramebuffer(i11, 0);
            int i17 = i12 * height;
            int i18 = i12 / 2;
            int i19 = i17 + i18;
            byteBuffer2.position(0);
            byteBuffer2.limit(i17);
            ByteBuffer byteBufferSlice = byteBuffer2.slice();
            byteBuffer2.position(i17);
            int i21 = ((i13 - 1) * i12) + i18;
            byteBuffer2.limit(i17 + i21);
            ByteBuffer byteBufferSlice2 = byteBuffer2.slice();
            byteBuffer2.position(i19);
            byteBuffer2.limit(i19 + i21);
            return JavaI420Buffer.wrap(width, height, byteBufferSlice, i12, byteBufferSlice2, i12, byteBuffer2.slice(), i12, new Runnable() { // from class: io.agora.base.internal.video.YuvConverter.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    JniCommon.nativeFreeByteBuffer(byteBuffer2);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
        byteBuffer = byteBufferNativeAllocateByteBuffer;
        i11 = 36160;
        if (z11) {
        }
        if (enableConvertPerLog) {
        }
        GlUtil.checkNoGLES2Error("YuvConverter.convert");
        GLES20.glBindFramebuffer(i11, 0);
        int i172 = i12 * height;
        int i182 = i12 / 2;
        int i192 = i172 + i182;
        byteBuffer2.position(0);
        byteBuffer2.limit(i172);
        ByteBuffer byteBufferSlice3 = byteBuffer2.slice();
        byteBuffer2.position(i172);
        int i212 = ((i13 - 1) * i12) + i182;
        byteBuffer2.limit(i172 + i212);
        ByteBuffer byteBufferSlice22 = byteBuffer2.slice();
        byteBuffer2.position(i192);
        byteBuffer2.limit(i192 + i212);
        return JavaI420Buffer.wrap(width, height, byteBufferSlice3, i12, byteBufferSlice22, i12, byteBuffer2.slice(), i12, new Runnable() { // from class: io.agora.base.internal.video.YuvConverter.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                JniCommon.nativeFreeByteBuffer(byteBuffer2);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void release() {
        this.threadChecker.checkIsOnValidThread();
        this.drawer.release();
        this.i420TextureFrameBuffer.release();
        this.gpupboUtil.release();
        this.threadChecker.detachThread();
    }

    public YuvConverter() {
        ThreadUtils.ThreadChecker threadChecker = new ThreadUtils.ThreadChecker();
        this.threadChecker = threadChecker;
        this.i420TextureFrameBuffer = new GlTextureFrameBuffer(6408);
        ShaderCallbacks shaderCallbacks = new ShaderCallbacks();
        this.shaderCallbacks = shaderCallbacks;
        this.drawer = new GlGenericDrawer(FRAGMENT_SHADER, shaderCallbacks);
        this.gpupboUtil = new GPUPBOUtil();
        this.convertTimeInNS = 0L;
        this.convertTimeCounter = 0L;
        threadChecker.detachThread();
    }
}
