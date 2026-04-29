package io.agora.mediaplayer.p659gl;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.TextureBuffer;
import io.agora.base.VideoFrame;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.EglBase;
import io.agora.base.internal.video.EglBase14;
import io.agora.base.internal.video.GlUtil;
import io.agora.base.internal.video.RendererCommon;
import io.agora.base.internal.video.TextureBufferPool;
import io.agora.base.internal.video.YuvConverter;
import io.agora.mediaplayer.IPlayerTextureHelper;
import io.agora.rtc2.internal.Logging;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Callable;

@TargetApi(18)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PlayerTextureHelper implements IPlayerTextureHelper, SurfaceTexture.OnFrameAvailableListener {
    public static final float[] IDENTITY_MATRIX;
    protected static final int MAX_BUFFER_CNT = 12;
    private static final String TAG = "PlayerTextureHelper";
    private final Queue<VideoFrame> decodedTextureBuffers;
    private final EglBase eglBase;
    private final Handler handler;
    private boolean hasPendingTexture;
    private boolean isQuitting;
    private final Object newFrameLock;
    private final int oesTextureId;
    private Surface renderSurface;
    final Runnable setListenerRunnable;
    private final EglBase.Context sharedContext;
    private final SurfaceTexture surfaceTexture;
    private final TextureBufferPool textureBufferPool;
    private int textureHeight;
    private int textureWidth;
    private final YuvConverter yuvConverter;

    private PlayerTextureHelper(EglBase.Context sharedContext, Handler handler) {
        this.renderSurface = null;
        YuvConverter yuvConverter = new YuvConverter();
        this.yuvConverter = yuvConverter;
        this.hasPendingTexture = false;
        this.isQuitting = false;
        this.newFrameLock = new Object();
        this.decodedTextureBuffers = new LinkedList();
        this.setListenerRunnable = new Runnable() { // from class: io.agora.mediaplayer.gl.PlayerTextureHelper.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (PlayerTextureHelper.this.hasPendingTexture) {
                    PlayerTextureHelper.this.updateTexImage();
                    PlayerTextureHelper.this.hasPendingTexture = false;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        if (handler.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("SurfaceTextureHelperTest must be created on the handler thread");
        }
        Logging.m137360i(TAG, "PlayerTextureHelper new " + this);
        this.handler = handler;
        EglBase14 eglBase14 = new EglBase14((EglBase14.Context) sharedContext, EglBase.CONFIG_PIXEL_BUFFER);
        this.eglBase = eglBase14;
        try {
            eglBase14.createDummyPbufferSurface();
            eglBase14.makeCurrent();
            this.textureBufferPool = TextureBufferPool.createWithinGlThread("PlayerTextureBufferPool", 12, 6407, handler, eglBase14.getEglBaseContext(), yuvConverter);
            this.sharedContext = sharedContext == null ? eglBase14.getEglBaseContext() : sharedContext;
            int iGenerateTexture = GlUtil.generateTexture(36197);
            this.oesTextureId = iGenerateTexture;
            SurfaceTexture surfaceTexture = new SurfaceTexture(iGenerateTexture);
            this.surfaceTexture = surfaceTexture;
            setOnFrameAvailableListener(surfaceTexture, this, handler);
            setDefaultTextureSize(640, 360);
            startListening();
        } catch (RuntimeException e11) {
            this.eglBase.release();
            handler.getLooper().quit();
            throw e11;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.hasPendingTexture = true;
        tryDeliverTextureFrame();
    }

    static {
        float[] fArr = new float[16];
        IDENTITY_MATRIX = fArr;
        Matrix.setIdentityM(fArr, 0);
    }

    private SurfaceTexture getSurfaceTexture() {
        return this.surfaceTexture;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void release() {
        if (this.handler.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Wrong thread.");
        }
        if (!this.isQuitting) {
            throw new IllegalStateException("Unexpected release.");
        }
        this.yuvConverter.release();
        GLES20.glDeleteTextures(1, new int[]{this.oesTextureId}, 0);
        this.textureBufferPool.dispose();
        this.surfaceTexture.release();
        this.eglBase.release();
        resetTextureBufferQueue();
        this.handler.getLooper().quit();
        Logging.m137360i(TAG, "release player texture helper " + this);
    }

    private void setDefaultTextureSize(final int width, final int height) {
        if (width <= 0) {
            throw new IllegalArgumentException("Texture width must be positive, but was " + width);
        }
        if (height > 0) {
            this.surfaceTexture.setDefaultBufferSize(width, height);
            this.handler.post(new Runnable() { // from class: io.agora.mediaplayer.gl.PlayerTextureHelper.4
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    PlayerTextureHelper.this.textureWidth = width;
                    PlayerTextureHelper.this.textureHeight = height;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        } else {
            throw new IllegalArgumentException("Texture height must be positive, but was " + height);
        }
    }

    private void startListening() {
        this.handler.post(this.setListenerRunnable);
    }

    private void stopListening() {
        Logging.m137354d(TAG, "stopListening()");
        this.handler.removeCallbacks(this.setListenerRunnable);
    }

    private void tryDeliverTextureFrame() {
        String str;
        if (this.handler.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Wrong thread.");
        }
        if (this.isQuitting || !this.hasPendingTexture) {
            return;
        }
        this.hasPendingTexture = false;
        updateTexImage();
        if (this.textureWidth == 0 || this.textureHeight == 0) {
            str = "Texture size has not been set.";
        } else {
            float[] fArr = new float[16];
            this.surfaceTexture.getTransformMatrix(fArr);
            TextureBuffer textureBuffer = new TextureBuffer(this.sharedContext, this.textureWidth, this.textureHeight, VideoFrame.TextureBuffer.Type.OES, this.oesTextureId, RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr), this.handler, this.yuvConverter, (Runnable) null);
            VideoFrame.TextureBuffer textureBufferTextureCopy = textureCopy(textureBuffer);
            textureBuffer.release();
            if (textureBufferTextureCopy != null) {
                VideoFrame videoFrame = new VideoFrame(textureBufferTextureCopy, 0, this.surfaceTexture.getTimestamp());
                synchronized (this.newFrameLock) {
                    this.decodedTextureBuffers.offer(videoFrame);
                    this.newFrameLock.notifyAll();
                }
                return;
            }
            str = "java oesTextureId:" + this.oesTextureId + " context:" + this.sharedContext.getNativeEglContext() + " java pts:" + this.surfaceTexture.getTimestamp();
        }
        Logging.m137356e(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTexImage() {
        try {
            synchronized (EglBase.lock) {
                this.surfaceTexture.updateTexImage();
            }
        } catch (Exception e11) {
            Logging.m137357e(TAG, "failed to updateTexImage. " + e11.getMessage());
        }
    }

    @Override // io.agora.mediaplayer.IPlayerTextureHelper
    public VideoFrame getAvailableTextureInfo(int waitTime) {
        VideoFrame videoFramePoll;
        synchronized (this.newFrameLock) {
            while (this.decodedTextureBuffers.isEmpty()) {
                try {
                    this.newFrameLock.wait(waitTime);
                    break;
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
            videoFramePoll = this.decodedTextureBuffers.poll();
        }
        return videoFramePoll;
    }

    @Override // io.agora.mediaplayer.IPlayerTextureHelper
    public long getEglContextHandler() {
        return this.sharedContext.getNativeEglContext();
    }

    @Override // io.agora.mediaplayer.IPlayerTextureHelper
    public VideoFrame getFakeTextureInfo() {
        Logging.m137359i("getFakeTextureInfo");
        return new VideoFrame(new TextureBuffer(this.sharedContext, 640, 360, VideoFrame.TextureBuffer.Type.RGB, 0, RendererCommon.convertMatrixToAndroidGraphicsMatrix(IDENTITY_MATRIX), this.handler, this.yuvConverter, (Runnable) null), 0, 0L);
    }

    @Override // io.agora.mediaplayer.IPlayerTextureHelper
    public Surface getRenderGlSurface() {
        if (this.renderSurface == null) {
            this.renderSurface = new Surface(getSurfaceTexture());
        }
        Logging.m137360i(TAG, "getRenderGlSurface " + this + " renderSurface:" + this.renderSurface);
        return this.renderSurface;
    }

    @Override // io.agora.mediaplayer.IPlayerTextureHelper
    public void releaseRenderedTextureInfo(VideoFrame info) {
        if (info != null) {
            info.release();
        }
    }

    @Override // io.agora.mediaplayer.IPlayerTextureHelper
    public void resetTextureBufferQueue() {
        synchronized (this.newFrameLock) {
            try {
                Logging.m137360i(TAG, "resetTextureBufferQueue " + this.decodedTextureBuffers.size());
                Iterator<VideoFrame> it = this.decodedTextureBuffers.iterator();
                while (it.hasNext()) {
                    it.next().release();
                }
                this.decodedTextureBuffers.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.mediaplayer.IPlayerTextureHelper
    public void setTextureSize(final int width, final int height) {
        Handler handler = this.handler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: io.agora.mediaplayer.gl.PlayerTextureHelper.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    PlayerTextureHelper.this.textureWidth = width;
                    PlayerTextureHelper.this.textureHeight = height;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    public static PlayerTextureHelper create() {
        final EglBase.Context context = null;
        if (!isEgl14Supported()) {
            Logging.m137360i(TAG, "device not support Egl14");
            return null;
        }
        final String str = "player-texture-thread" + System.currentTimeMillis();
        Logging.m137360i(TAG, "PlayerTextureHelper create " + str);
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        final Handler handler = new Handler(handlerThread.getLooper());
        return (PlayerTextureHelper) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<PlayerTextureHelper>() { // from class: io.agora.mediaplayer.gl.PlayerTextureHelper.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            @Nullable
            public PlayerTextureHelper call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    PlayerTextureHelper playerTextureHelper = new PlayerTextureHelper(context, handler);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return playerTextureHelper;
                } catch (RuntimeException e11) {
                    Logging.m137358e(PlayerTextureHelper.TAG, str + " create failure", e11);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
            }

            @Override // java.util.concurrent.Callable
            @Nullable
            public /* bridge */ /* synthetic */ PlayerTextureHelper call() throws Exception {
                NBSRunnableInstrumentation.preRunMethod(this);
                PlayerTextureHelper playerTextureHelperCall = call();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return playerTextureHelperCall;
            }
        });
    }

    private static boolean isEgl14Supported() {
        return EglBase14.isEGL14SupportedImpl();
    }

    @TargetApi(21)
    private static void setOnFrameAvailableListener(SurfaceTexture surfaceTexture, SurfaceTexture.OnFrameAvailableListener listener, Handler handler) {
        surfaceTexture.setOnFrameAvailableListener(listener, handler);
    }

    @Override // io.agora.mediaplayer.IPlayerTextureHelper
    public void dispose() {
        stopListening();
        ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Runnable() { // from class: io.agora.mediaplayer.gl.PlayerTextureHelper.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                PlayerTextureHelper.this.isQuitting = true;
                PlayerTextureHelper.this.release();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public VideoFrame.TextureBuffer textureCopy(final VideoFrame.TextureBuffer textureBuffer) {
        if (textureBuffer.getTextureId() == this.oesTextureId) {
            return (VideoFrame.TextureBuffer) ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Callable<VideoFrame.TextureBuffer>() { // from class: io.agora.mediaplayer.gl.PlayerTextureHelper.6
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public VideoFrame.TextureBuffer call() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    VideoFrame.TextureBuffer textureBufferTextureCopy = PlayerTextureHelper.this.textureBufferPool.textureCopy(textureBuffer, new Runnable() { // from class: io.agora.mediaplayer.gl.PlayerTextureHelper.6.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            Logging.m137360i(PlayerTextureHelper.TAG, "textureBufferPool release");
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return textureBufferTextureCopy;
                }

                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ VideoFrame.TextureBuffer call() throws Exception {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    VideoFrame.TextureBuffer textureBufferCall = call();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return textureBufferCall;
                }
            });
        }
        throw new IllegalStateException("textureCopy called with unexpected textureId");
    }
}
