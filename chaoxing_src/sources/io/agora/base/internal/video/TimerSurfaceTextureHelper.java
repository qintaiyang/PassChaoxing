package io.agora.base.internal.video;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.TextureBuffer;
import io.agora.base.VideoFrame;
import io.agora.base.internal.Logging;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.EglBase;
import java.util.Stack;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TimerSurfaceTextureHelper implements ISurfaceTextureHelper {
    private static final int ANDROID_API_TEXTURE_IN_USE = 10;
    private static final int DEFAULT_MAX_BUFFER_COUNT = 4;
    private static final int SURFACE_UPDATE_TEXIMAGE_MAX_COUNT = 16;
    private static final String TAG = "TSurfaceTextureHelper";
    private final VideoDecimator auxiliaryDecimator;

    @Nullable
    private DisplayInvalidListerner displayInvalidListerner;
    private final EglBase eglBase;
    private int frameRate;
    private int frameRotation;
    private final Handler handler;
    private boolean hasFrameRate;
    private boolean hasPendingTexture;
    private volatile boolean isOesTextureInUse;
    private boolean isQuitting;

    @Nullable
    private VideoSink listener;
    private int notifyIntervalInMS;
    private final int oesTextureId;

    @Nullable
    private VideoSink pendingListener;
    private volatile long prevTimeMillis;
    private final Handler proxyHandler;
    final Runnable scheduledExecutorRunnable;

    @Nullable
    private ScheduledExecutorService scheduledService;
    final Runnable setListenerRunnable;

    @NonNull
    private final EglBase.Context sharedContext;
    private final boolean smoothCapture;
    private final Stack<Long> stackOfTimestampNs;
    final Runnable supplementRunnable;
    private final SurfaceTexture surfaceTexture;
    private long surfaceTimestampNs;
    final Runnable systemGenerateRunnable;
    private final TextureBufferPool textureBufferPool;
    private int textureHeight;
    private int textureWidth;
    final Runnable timerNotifyRunnable;
    final Runnable timerRunnable;
    private long updateTexImageTimeNs;
    private final VideoDecimator videoDecimator;
    private final YuvConverter yuvConverter;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.agora.base.internal.video.TimerSurfaceTextureHelper$9 */
    public class CallableC340789 implements Callable<VideoFrame.TextureBuffer> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ VideoFrame.TextureBuffer val$textureBuffer;

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ VideoFrame.TextureBuffer call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            VideoFrame.TextureBuffer textureBufferCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return textureBufferCall;
        }

        public CallableC340789(VideoFrame.TextureBuffer textureBuffer) {
            this.val$textureBuffer = textureBuffer;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public VideoFrame.TextureBuffer call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            VideoFrame.TextureBuffer textureBufferTextureCopy = TimerSurfaceTextureHelper.this.textureBufferPool.textureCopy(this.val$textureBuffer, new Runnable() { // from class: io.agora.base.internal.video.TimerSurfaceTextureHelper.9.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    TimerSurfaceTextureHelper.this.handler.post(new Runnable() { // from class: io.agora.base.internal.video.TimerSurfaceTextureHelper.9.1.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            if (TimerSurfaceTextureHelper.this.isQuitting && !TimerSurfaceTextureHelper.this.isOesTextureInUse && !TimerSurfaceTextureHelper.this.textureBufferPool.anyTextureInUse()) {
                                TimerSurfaceTextureHelper.this.release();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            NBSRunnableInstrumentation.sufRunMethod(this);
            return textureBufferTextureCopy;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface DisplayInvalidListerner {
        void onDisplayInvalid();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface IVideoCapture extends VideoSink {
        void onFrameDropped(int i11);
    }

    public static TimerSurfaceTextureHelper create(String str, EglBase.Context context) {
        return create(str, false, context, 4);
    }

    private TimerSurfaceTextureHelper(String str, boolean z11, EglBase.Context context, Handler handler, int i11) {
        this.notifyIntervalInMS = 67;
        this.prevTimeMillis = 0L;
        this.stackOfTimestampNs = new Stack<>();
        YuvConverter yuvConverter = new YuvConverter();
        this.yuvConverter = yuvConverter;
        this.hasPendingTexture = false;
        this.isOesTextureInUse = false;
        this.isQuitting = false;
        this.setListenerRunnable = new Runnable() { // from class: io.agora.base.internal.video.TimerSurfaceTextureHelper.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Logging.m137316d(TimerSurfaceTextureHelper.TAG, "Setting listener to " + TimerSurfaceTextureHelper.this.pendingListener);
                TimerSurfaceTextureHelper timerSurfaceTextureHelper = TimerSurfaceTextureHelper.this;
                timerSurfaceTextureHelper.listener = timerSurfaceTextureHelper.pendingListener;
                TimerSurfaceTextureHelper.this.pendingListener = null;
                if (TimerSurfaceTextureHelper.this.hasPendingTexture) {
                    TimerSurfaceTextureHelper.this.updateTexImage();
                    TimerSurfaceTextureHelper.this.hasPendingTexture = false;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        this.timerNotifyRunnable = new Runnable() { // from class: io.agora.base.internal.video.TimerSurfaceTextureHelper.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TimerSurfaceTextureHelper.this.tryDeliverTextureFrame();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        this.systemGenerateRunnable = new Runnable() { // from class: io.agora.base.internal.video.TimerSurfaceTextureHelper.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!TimerSurfaceTextureHelper.this.isOesTextureInUse && !TimerSurfaceTextureHelper.this.isQuitting && TimerSurfaceTextureHelper.this.listener != null) {
                    TimerSurfaceTextureHelper.this.videoDecimator.updateIncomingFramerate();
                    if (TimerSurfaceTextureHelper.this.videoDecimator.dropFrame()) {
                        Logging.m137316d(TimerSurfaceTextureHelper.TAG, "systemGenerate dropFrame.");
                    } else {
                        TimerSurfaceTextureHelper.this.handler.post(TimerSurfaceTextureHelper.this.timerNotifyRunnable);
                        TimerSurfaceTextureHelper.this.prevTimeMillis = System.currentTimeMillis();
                    }
                    TimerSurfaceTextureHelper.this.proxyHandler.removeCallbacks(TimerSurfaceTextureHelper.this.supplementRunnable);
                    float fInputFramerate = TimerSurfaceTextureHelper.this.videoDecimator.inputFramerate() - TimerSurfaceTextureHelper.this.auxiliaryDecimator.getTargetFrameRate();
                    if ((fInputFramerate < 0.0f && Math.abs(fInputFramerate) > 3.0f && Math.abs(fInputFramerate) > TimerSurfaceTextureHelper.this.auxiliaryDecimator.getTargetFrameRate() * 0.1d) || System.currentTimeMillis() - TimerSurfaceTextureHelper.this.prevTimeMillis > TimerSurfaceTextureHelper.this.notifyIntervalInMS * 2) {
                        TimerSurfaceTextureHelper.this.proxyHandler.postDelayed(TimerSurfaceTextureHelper.this.supplementRunnable, r1.notifyIntervalInMS);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        this.supplementRunnable = new Runnable() { // from class: io.agora.base.internal.video.TimerSurfaceTextureHelper.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!TimerSurfaceTextureHelper.this.isOesTextureInUse && !TimerSurfaceTextureHelper.this.isQuitting && TimerSurfaceTextureHelper.this.listener != null) {
                    TimerSurfaceTextureHelper.this.videoDecimator.updateIncomingFramerate();
                    if (TimerSurfaceTextureHelper.this.videoDecimator.dropFrame()) {
                        Logging.m137316d(TimerSurfaceTextureHelper.TAG, "supplement dropFrame.");
                    } else {
                        TimerSurfaceTextureHelper.this.prevTimeMillis = System.currentTimeMillis();
                        TimerSurfaceTextureHelper.this.handler.post(TimerSurfaceTextureHelper.this.timerNotifyRunnable);
                    }
                    TimerSurfaceTextureHelper.this.proxyHandler.removeCallbacks(TimerSurfaceTextureHelper.this.supplementRunnable);
                    float fInputFramerate = TimerSurfaceTextureHelper.this.videoDecimator.inputFramerate() - TimerSurfaceTextureHelper.this.auxiliaryDecimator.getTargetFrameRate();
                    if ((fInputFramerate < 0.0f && Math.abs(fInputFramerate) > 3.0f && Math.abs(fInputFramerate) > TimerSurfaceTextureHelper.this.auxiliaryDecimator.getTargetFrameRate() * 0.1d) || System.currentTimeMillis() - TimerSurfaceTextureHelper.this.prevTimeMillis > TimerSurfaceTextureHelper.this.notifyIntervalInMS * 2) {
                        TimerSurfaceTextureHelper.this.proxyHandler.postDelayed(TimerSurfaceTextureHelper.this.supplementRunnable, r1.notifyIntervalInMS);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        this.timerRunnable = new Runnable() { // from class: io.agora.base.internal.video.TimerSurfaceTextureHelper.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                float fInputFramerate = TimerSurfaceTextureHelper.this.videoDecimator.inputFramerate() - TimerSurfaceTextureHelper.this.auxiliaryDecimator.getTargetFrameRate();
                if ((fInputFramerate < 0.0f && Math.abs(fInputFramerate) > 3.0f && Math.abs(fInputFramerate) > TimerSurfaceTextureHelper.this.auxiliaryDecimator.getTargetFrameRate() * 0.1d) || System.currentTimeMillis() - TimerSurfaceTextureHelper.this.prevTimeMillis > TimerSurfaceTextureHelper.this.notifyIntervalInMS * 2) {
                    TimerSurfaceTextureHelper.this.proxyHandler.postDelayed(TimerSurfaceTextureHelper.this.supplementRunnable, r1.notifyIntervalInMS);
                }
                TimerSurfaceTextureHelper.this.proxyHandler.postDelayed(TimerSurfaceTextureHelper.this.timerRunnable, r1.notifyIntervalInMS);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        this.scheduledExecutorRunnable = new Runnable() { // from class: io.agora.base.internal.video.TimerSurfaceTextureHelper.7
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!TimerSurfaceTextureHelper.this.isOesTextureInUse && !TimerSurfaceTextureHelper.this.isQuitting && TimerSurfaceTextureHelper.this.listener != null) {
                    TimerSurfaceTextureHelper.this.videoDecimator.updateIncomingFramerate();
                    if (TimerSurfaceTextureHelper.this.videoDecimator.dropFrame()) {
                        Logging.m137316d(TimerSurfaceTextureHelper.TAG, "smoothDecimator dropFrame.");
                    } else {
                        TimerSurfaceTextureHelper.this.handler.post(TimerSurfaceTextureHelper.this.timerNotifyRunnable);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        if (handler.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("SurfaceTextureHelper must be created on the handler thread");
        }
        this.handler = handler;
        this.smoothCapture = z11;
        HandlerThread handlerThread = new HandlerThread("delayThread");
        handlerThread.start();
        this.proxyHandler = new Handler(handlerThread.getLooper());
        EglBase eglBaseCreate = EglBaseFactory.create(context, EglBase.CONFIG_PIXEL_BUFFER);
        this.eglBase = eglBaseCreate;
        try {
            eglBaseCreate.createDummyPbufferSurface();
            eglBaseCreate.makeCurrent();
            this.videoDecimator = new VideoDecimator();
            this.auxiliaryDecimator = new VideoDecimator();
            this.sharedContext = context == null ? eglBaseCreate.getEglBaseContext() : context;
            int iGenerateTexture = GlUtil.generateTexture(36197);
            this.oesTextureId = iGenerateTexture;
            SurfaceTexture surfaceTexture = new SurfaceTexture(iGenerateTexture);
            this.surfaceTexture = surfaceTexture;
            this.textureBufferPool = TextureBufferPool.createWithinGlThread(str, i11, 6407, handler, eglBaseCreate.getEglBaseContext(), yuvConverter);
            setOnFrameAvailableListener(surfaceTexture, new SurfaceTexture.OnFrameAvailableListener() { // from class: io.agora.base.internal.video.TimerSurfaceTextureHelper.8
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                    TimerSurfaceTextureHelper.this.hasPendingTexture = true;
                    if (!TimerSurfaceTextureHelper.this.hasFrameRate || TimerSurfaceTextureHelper.this.isSmoothCapture()) {
                        return;
                    }
                    TimerSurfaceTextureHelper.this.proxyHandler.post(TimerSurfaceTextureHelper.this.systemGenerateRunnable);
                }
            }, handler);
        } catch (RuntimeException e11) {
            this.eglBase.release();
            handler.getLooper().quit();
            this.proxyHandler.getLooper().quit();
            throw e11;
        }
    }

    public static TimerSurfaceTextureHelper create(String str, boolean z11, EglBase.Context context) {
        return create(str, z11, context, 4);
    }

    private boolean detectSameFrame(long j11) {
        if (Build.VERSION.SDK_INT >= 34 || System.currentTimeMillis() - this.updateTexImageTimeNs > 3000) {
            return false;
        }
        if (j11 == 0) {
            Logging.m137316d(TAG, "checkSameFrame surfaceTimestampNs queals 0." + j11);
            return false;
        }
        if (this.stackOfTimestampNs.size() < 16) {
            this.stackOfTimestampNs.push(Long.valueOf(j11));
            return false;
        }
        Long lPop = this.stackOfTimestampNs.pop();
        boolean z11 = true;
        while (!this.stackOfTimestampNs.isEmpty() && !lPop.equals(this.stackOfTimestampNs.pop())) {
            z11 = false;
        }
        this.stackOfTimestampNs.clear();
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isSmoothCapture() {
        return this.smoothCapture || this.frameRate <= 15;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void release() {
        if (this.handler.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Wrong thread.");
        }
        if (this.isOesTextureInUse || this.textureBufferPool.anyTextureInUse() || !this.isQuitting) {
            throw new IllegalStateException("Unexpected release.");
        }
        this.yuvConverter.release();
        this.textureBufferPool.dispose();
        GLES20.glDeleteTextures(1, new int[]{this.oesTextureId}, 0);
        this.surfaceTexture.release();
        this.eglBase.release();
        this.proxyHandler.getLooper().quit();
        this.handler.getLooper().quit();
        this.hasFrameRate = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void returnTextureFrame() {
        this.handler.post(new Runnable() { // from class: io.agora.base.internal.video.TimerSurfaceTextureHelper.13
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TimerSurfaceTextureHelper.this.isOesTextureInUse = false;
                if (TimerSurfaceTextureHelper.this.isQuitting && !TimerSurfaceTextureHelper.this.textureBufferPool.anyTextureInUse()) {
                    TimerSurfaceTextureHelper.this.release();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean tryDeliverTextureFrame() {
        int i11;
        if (this.handler.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Wrong thread.");
        }
        if (this.isQuitting || this.listener == null) {
            return false;
        }
        if (detectSameFrame(this.surfaceTimestampNs)) {
            Logging.m137316d(TAG, "frame Dropped texture by same frame, surfaceTimestampNs: " + this.surfaceTimestampNs);
            clearTexImageTimeNs();
            DisplayInvalidListerner displayInvalidListerner = this.displayInvalidListerner;
            if (displayInvalidListerner != null) {
                displayInvalidListerner.onDisplayInvalid();
            }
            return true;
        }
        if (this.isOesTextureInUse) {
            VideoSink videoSink = this.listener;
            if (videoSink instanceof IVideoCapture) {
                ((IVideoCapture) videoSink).onFrameDropped(10);
            }
            Logging.m137316d(TAG, "frame Dropped texture in use. ");
            return true;
        }
        this.isOesTextureInUse = true;
        this.hasPendingTexture = false;
        updateTexImage();
        this.surfaceTimestampNs = this.surfaceTexture.getTimestamp();
        float[] fArr = new float[16];
        this.surfaceTexture.getTransformMatrix(fArr);
        long jNanoTime = System.nanoTime();
        int i12 = this.textureWidth;
        if (i12 == 0 || (i11 = this.textureHeight) == 0) {
            throw new RuntimeException("Texture size has not been set.");
        }
        VideoFrame videoFrame = new VideoFrame(new TextureBuffer(this.sharedContext, i12, i11, VideoFrame.TextureBuffer.Type.OES, this.oesTextureId, RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr), this.handler, this.yuvConverter, new Runnable() { // from class: io.agora.base.internal.video.TimerSurfaceTextureHelper.15
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TimerSurfaceTextureHelper.this.returnTextureFrame();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }), this.frameRotation, jNanoTime);
        this.listener.onFrame(videoFrame);
        videoFrame.release();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTexImage() {
        try {
            synchronized (EglBase.lock) {
                this.surfaceTexture.updateTexImage();
            }
        } catch (Exception e11) {
            Logging.m137317e(TAG, "failed to updateTexImage. " + e11.getMessage());
        }
    }

    public void clearTexImageTimeNs() {
        this.updateTexImageTimeNs = 0L;
    }

    @Override // io.agora.base.internal.video.ISurfaceTextureHelper
    public void dispose() {
        Logging.m137316d(TAG, "dispose()");
        ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Runnable() { // from class: io.agora.base.internal.video.TimerSurfaceTextureHelper.14
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TimerSurfaceTextureHelper.this.isQuitting = true;
                if (!TimerSurfaceTextureHelper.this.isOesTextureInUse && !TimerSurfaceTextureHelper.this.textureBufferPool.anyTextureInUse()) {
                    TimerSurfaceTextureHelper.this.release();
                } else {
                    Logging.m137316d(TimerSurfaceTextureHelper.TAG, " not release yet, this: " + this + " isOesTextureInUse: " + TimerSurfaceTextureHelper.this.isOesTextureInUse);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Override // io.agora.base.internal.video.ISurfaceTextureHelper
    public Handler getHandler() {
        return this.handler;
    }

    @Override // io.agora.base.internal.video.ISurfaceTextureHelper
    public SurfaceTexture getSurfaceTexture() {
        return this.surfaceTexture;
    }

    @Override // io.agora.base.internal.video.ISurfaceTextureHelper
    public boolean isOesTextureInUse() {
        return this.isOesTextureInUse;
    }

    public void setDisplayInvalidListerner(DisplayInvalidListerner displayInvalidListerner) {
        if (this.displayInvalidListerner != null) {
            throw new IllegalStateException("SurfaceTextureHelper DisplayInvalidListerner has already been set.");
        }
        this.displayInvalidListerner = displayInvalidListerner;
    }

    public void setFrameRate(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("invalid frame rate");
        }
        this.frameRate = i11;
        this.hasFrameRate = true;
        Logging.m137316d(TAG, "setFrameRate frameRate:" + i11 + " smoothCapture: " + this.smoothCapture);
        if (isSmoothCapture()) {
            this.notifyIntervalInMS = (int) (1000.0f / ((float) Math.min(i11 + 3, i11 * 1.067d)));
            VideoDecimator videoDecimator = this.videoDecimator;
            if (videoDecimator != null) {
                videoDecimator.setTargetFramerate(i11);
            }
            VideoDecimator videoDecimator2 = this.auxiliaryDecimator;
            if (videoDecimator2 != null) {
                videoDecimator2.setTargetFramerate(i11);
            }
            Logging.m137316d(TAG, "scheduledRunnable notifyIntervalInMS:" + this.notifyIntervalInMS);
            executeSmoothCapture(this.notifyIntervalInMS);
            return;
        }
        int i12 = i11 + 3;
        int i13 = i12 < 5 ? i12 : 5;
        if (i12 >= 15) {
            i13 = 15;
        }
        if (i12 >= 30) {
            i13 = 30;
        }
        float f11 = i13;
        this.notifyIntervalInMS = (int) (1000.0f / f11);
        VideoDecimator videoDecimator3 = this.videoDecimator;
        if (videoDecimator3 != null) {
            videoDecimator3.setTargetFramerate(i12);
        }
        VideoDecimator videoDecimator4 = this.auxiliaryDecimator;
        if (videoDecimator4 != null) {
            videoDecimator4.setTargetFramerate(f11);
        }
        this.proxyHandler.postDelayed(this.timerRunnable, this.notifyIntervalInMS);
    }

    @Override // io.agora.base.internal.video.ISurfaceTextureHelper
    public void setFrameRotation(final int i11) {
        this.handler.post(new Runnable() { // from class: io.agora.base.internal.video.TimerSurfaceTextureHelper.12
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TimerSurfaceTextureHelper.this.frameRotation = i11;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Override // io.agora.base.internal.video.ISurfaceTextureHelper
    public void setTextureSize(final int i11, final int i12) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("Texture width must be positive, but was " + i11);
        }
        if (i12 <= 0) {
            throw new IllegalArgumentException("Texture height must be positive, but was " + i12);
        }
        Logging.m137316d(TAG, "setTextureSize textureWidth: " + i11 + " textureHeight: " + i12);
        this.surfaceTexture.setDefaultBufferSize(i11, i12);
        this.handler.post(new Runnable() { // from class: io.agora.base.internal.video.TimerSurfaceTextureHelper.11
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TimerSurfaceTextureHelper.this.textureWidth = i11;
                TimerSurfaceTextureHelper.this.textureHeight = i12;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Override // io.agora.base.internal.video.ISurfaceTextureHelper
    public void startListening(VideoSink videoSink) {
        if (this.listener != null || this.pendingListener != null) {
            throw new IllegalStateException("SurfaceTextureHelper listener has already been set.");
        }
        if (this.notifyIntervalInMS == 0) {
            throw new IllegalStateException("frame rate not set");
        }
        this.pendingListener = videoSink;
        this.handler.post(this.setListenerRunnable);
    }

    @Override // io.agora.base.internal.video.ISurfaceTextureHelper
    public void stopListening() {
        Logging.m137316d(TAG, "stopListening()");
        stopScheduledService();
        this.proxyHandler.removeCallbacks(this.systemGenerateRunnable);
        this.proxyHandler.removeCallbacks(this.supplementRunnable);
        this.proxyHandler.removeCallbacks(this.timerRunnable);
        this.handler.removeCallbacks(this.setListenerRunnable);
        this.videoDecimator.reset();
        this.auxiliaryDecimator.reset();
        ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Runnable() { // from class: io.agora.base.internal.video.TimerSurfaceTextureHelper.10
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TimerSurfaceTextureHelper.this.listener = null;
                TimerSurfaceTextureHelper.this.pendingListener = null;
                TimerSurfaceTextureHelper.this.displayInvalidListerner = null;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void stopScheduledService() {
        ScheduledExecutorService scheduledExecutorService = this.scheduledService;
        if (scheduledExecutorService == null) {
            return;
        }
        try {
            scheduledExecutorService.shutdownNow();
            this.scheduledService = null;
        } catch (Throwable unused) {
            this.scheduledService = null;
            Logging.m137316d(TAG, "shutdownNow error.");
        }
    }

    public static TimerSurfaceTextureHelper create(final String str, final boolean z11, final EglBase.Context context, final int i11) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        final Handler handler = new Handler(handlerThread.getLooper());
        return (TimerSurfaceTextureHelper) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<TimerSurfaceTextureHelper>() { // from class: io.agora.base.internal.video.TimerSurfaceTextureHelper.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.util.concurrent.Callable
            @Nullable
            public /* bridge */ /* synthetic */ TimerSurfaceTextureHelper call() throws Exception {
                NBSRunnableInstrumentation.preRunMethod(this);
                TimerSurfaceTextureHelper timerSurfaceTextureHelperCall = call();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return timerSurfaceTextureHelperCall;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            @Nullable
            public TimerSurfaceTextureHelper call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    TimerSurfaceTextureHelper timerSurfaceTextureHelper = new TimerSurfaceTextureHelper(str, z11, context, handler, i11);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return timerSurfaceTextureHelper;
                } catch (RuntimeException e11) {
                    Logging.m137318e(TimerSurfaceTextureHelper.TAG, str + " create failure", e11);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
            }
        });
    }

    @TargetApi(21)
    private static void setOnFrameAvailableListener(SurfaceTexture surfaceTexture, SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener, Handler handler) {
        surfaceTexture.setOnFrameAvailableListener(onFrameAvailableListener, handler);
    }

    public void executeSmoothCapture(int i11) {
        stopScheduledService();
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(4);
        this.scheduledService = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(this.scheduledExecutorRunnable, 0L, i11, TimeUnit.MILLISECONDS);
    }

    public VideoFrame.TextureBuffer textureCopy(VideoFrame.TextureBuffer textureBuffer) {
        if (textureBuffer.getTextureId() == this.oesTextureId) {
            return (VideoFrame.TextureBuffer) ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new CallableC340789(textureBuffer));
        }
        throw new IllegalStateException("textureCopy called with unexpected textureId");
    }

    @Deprecated
    public VideoFrame.I420Buffer textureToYuv(VideoFrame.TextureBuffer textureBuffer) {
        return textureBuffer.toI420();
    }

    public void updateTexImageTimeNs() {
        this.updateTexImageTimeNs = System.currentTimeMillis();
    }
}
