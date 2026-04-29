package io.agora.rtc2.internal;

import android.graphics.Matrix;
import android.opengl.GLES20;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.TextureBufferHelper;
import io.agora.base.VideoFrame;
import io.agora.base.internal.CalledByNative;
import io.agora.base.internal.video.EglBase;
import io.agora.base.internal.video.GlRectDrawer;
import io.agora.base.internal.video.GlTextureFrameBuffer;
import io.agora.base.internal.video.GlUtil;
import io.agora.base.internal.video.VideoFrameDrawer;
import java.util.concurrent.Callable;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TextureConverter {
    private static final String TAG = "TextureConverter";

    @Nullable
    private GlTextureFrameBuffer textureFrameBuffer;
    private EglBase.Context eglContext = null;
    private TextureBufferHelper textureBufferHelper = null;
    private final GlRectDrawer textureDrawer = new GlRectDrawer();
    private final VideoFrameDrawer frameDrawer = new VideoFrameDrawer();
    private final Matrix drawMatrix = new Matrix();

    @CalledByNative
    public VideoFrame convert(final VideoFrame inputFrame) {
        if (inputFrame == null || inputFrame.getBuffer() == null || !(inputFrame.getBuffer() instanceof VideoFrame.TextureBuffer)) {
            return null;
        }
        if (reconfigEglEnv(((VideoFrame.TextureBuffer) inputFrame.getBuffer()).getEglBaseContext())) {
            return (VideoFrame) this.textureBufferHelper.invoke(new Callable<VideoFrame>() { // from class: io.agora.rtc2.internal.TextureConverter.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public VideoFrame call() throws Exception {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (TextureConverter.this.textureBufferHelper.isTextureInUse()) {
                        io.agora.base.internal.Logging.m137317e(TextureConverter.TAG, "failed to convert, texture in use");
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return null;
                    }
                    if (TextureConverter.this.textureFrameBuffer == null) {
                        TextureConverter.this.textureFrameBuffer = new GlTextureFrameBuffer(6408);
                    }
                    int rotatedWidth = inputFrame.getRotatedWidth();
                    int rotatedHeight = inputFrame.getRotatedHeight();
                    TextureConverter.this.textureFrameBuffer.setSize(rotatedWidth, rotatedHeight);
                    GLES20.glBindFramebuffer(36160, TextureConverter.this.textureFrameBuffer.getFrameBufferId());
                    GlUtil.checkNoGLES2Error("VideoFrameRotator.glBindFramebuffer");
                    GLES20.glClear(16384);
                    TextureConverter.this.frameDrawer.drawFrame(inputFrame, TextureConverter.this.textureDrawer, TextureConverter.this.drawMatrix);
                    GlUtil.checkNoGLES2Error("VideoFrameRotator.drawFrame");
                    GLES20.glBindFramebuffer(36160, 0);
                    GLES20.glFlush();
                    VideoFrame videoFrame = new VideoFrame(TextureConverter.this.textureBufferHelper.wrapTextureBuffer(rotatedWidth, rotatedHeight, VideoFrame.TextureBuffer.Type.RGB, TextureConverter.this.textureFrameBuffer.getTextureId(), new Matrix()), 0, inputFrame.getTimestampNs());
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return videoFrame;
                }

                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ VideoFrame call() throws Exception {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    VideoFrame videoFrameCall = call();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return videoFrameCall;
                }
            });
        }
        io.agora.base.internal.Logging.m137317e(TAG, "failed to reconfig egl env");
        return null;
    }

    private boolean configEglEnv(@NonNull final EglBase.Context eglContext) {
        TextureBufferHelper textureBufferHelperCreate = TextureBufferHelper.create("AgConvertor", eglContext);
        this.textureBufferHelper = textureBufferHelperCreate;
        if (textureBufferHelperCreate == null) {
            io.agora.base.internal.Logging.m137317e(TAG, "Failed to create texture buffer helper.");
            return false;
        }
        this.eglContext = eglContext;
        return true;
    }

    private boolean reconfigEglEnv(final EglBase.Context eglContext) {
        if (eglContext == null) {
            return false;
        }
        if (eglContext.equals(this.eglContext)) {
            return true;
        }
        io.agora.base.internal.Logging.m137316d(TAG, "reconfigEglEnv(()");
        releaseEglEnv();
        return configEglEnv(eglContext);
    }

    private void releaseEglEnv() {
        TextureBufferHelper textureBufferHelper = this.textureBufferHelper;
        if (textureBufferHelper != null) {
            if (this.textureFrameBuffer != null) {
                textureBufferHelper.invoke(new Callable<Object>() { // from class: io.agora.rtc2.internal.TextureConverter.2
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.util.concurrent.Callable
                    public Object call() throws Exception {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        if (TextureConverter.this.textureFrameBuffer != null) {
                            TextureConverter.this.textureFrameBuffer.release();
                        }
                        TextureConverter.this.textureFrameBuffer = null;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return null;
                    }
                });
            }
            this.textureBufferHelper.dispose();
            this.textureBufferHelper = null;
        }
        this.eglContext = null;
    }

    @CalledByNative
    public void dispose() {
        io.agora.base.internal.Logging.m137316d(TAG, "dispose()");
        releaseEglEnv();
    }

    @CalledByNative
    public TextureConverter() {
        io.agora.base.internal.Logging.m137316d(TAG, "constructor()");
    }
}
