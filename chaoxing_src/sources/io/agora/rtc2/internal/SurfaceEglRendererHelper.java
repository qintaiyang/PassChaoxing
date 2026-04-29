package io.agora.rtc2.internal;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.view.Display;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.VideoFrame;
import io.agora.base.internal.CalledByNative;
import io.agora.base.internal.ContextUtils;
import io.agora.base.internal.SurfaceEglRenderer;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.EglBase;
import io.agora.base.internal.video.GlRectDrawer;
import io.agora.base.internal.video.RendererCommon;
import io.agora.base.internal.video.VideoSink;
import java.util.Random;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class SurfaceEglRendererHelper implements VideoSink, RendererCommon.RendererEvents, View.OnLayoutChangeListener {
    private static final int DEFAULT_DISPLAY_REFRESH_RATE = 60;
    private static final long NANOS_PER_SECOND = 1000000000;
    private static final String TAG = "SurfaceEglRendererHelper";
    protected volatile boolean disposed;

    @NonNull
    protected SurfaceEglRenderer eglRenderer;
    protected volatile boolean enableAlphaMask;
    private final Handler handler;
    protected volatile boolean mirror;
    protected long nativeVideoRendererAndroid;
    protected volatile Rect rect;
    protected volatile int renderMode;
    protected final String resourceName;
    private EglBase.Context sharedContext;

    @NonNull
    protected final View view;
    private int viewHeight;
    private int viewWidth;
    protected final Object nativeLock = new Object();
    protected final Object eglRenderLock = new Object();
    private long vsyncDurationNs = 0;

    @Nullable
    private DefaultDisplayListener displayListener = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(17)
    public final class DefaultDisplayListener implements DisplayManager.DisplayListener {
        private final DisplayManager displayManager;

        public DefaultDisplayListener(DisplayManager displayManager) {
            this.displayManager = displayManager;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i11) {
            if (i11 == 0) {
                SurfaceEglRendererHelper.this.updateDefaultDisplayRefreshRateParams();
            }
        }

        public void register() {
            this.displayManager.registerDisplayListener(this, SurfaceEglRendererHelper.this.handler);
        }

        public void unregister() {
            this.displayManager.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i11) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public @interface RenderModeType {
        public static final int RENDER_MODE_ADAPTIVE = 3;
        public static final int RENDER_MODE_FIT = 2;
        public static final int RENDER_MODE_HIDDEN = 1;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SurfaceViewEglRenderHelper extends SurfaceEglRendererHelper implements SurfaceHolder.Callback {
        private final SurfaceHolder holder;

        @NonNull
        private final SurfaceView renderView;

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        public boolean initImpl(EglBase.Context context, boolean z11, int i11, boolean z12) {
            if (this.holder == null) {
                io.agora.base.internal.Logging.m137317e(SurfaceEglRendererHelper.TAG, "error! holder is null");
                return false;
            }
            if (!super.initImpl(context, z11, i11, z12)) {
                return false;
            }
            this.holder.addCallback(this);
            this.holder.addCallback(this.eglRenderer);
            return true;
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        public void reInit(EglBase.Context context) {
            logD("reInit()");
            synchronized (this.eglRenderLock) {
                try {
                    if (this.disposed) {
                        return;
                    }
                    this.holder.removeCallback(this.eglRenderer);
                    this.eglRenderer.release();
                    SurfaceEglRenderer surfaceEglRenderer = new SurfaceEglRenderer(this.resourceName);
                    this.eglRenderer = surfaceEglRenderer;
                    surfaceEglRenderer.isRenderOnSurfaceView(true);
                    initImpl(context, this.mirror, this.renderMode, this.enableAlphaMask);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i13) {
            logD("surfaceChanged():" + i12 + " height:" + i13 + " format:" + i11);
            synchronized (this.nativeLock) {
                try {
                    long j11 = this.nativeVideoRendererAndroid;
                    if (j11 != 0) {
                        nativeNotifySurfaceSizeChanged(j11, i12, i13);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public SurfaceViewEglRenderHelper(long j11, @NonNull SurfaceView surfaceView) {
            super(j11, surfaceView);
            this.renderView = surfaceView;
            this.holder = surfaceView.getHolder();
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        public void checkAndSetExistSurface() {
            ThreadUtils.checkIsOnMainThread();
            synchronized (this.eglRenderLock) {
                try {
                    if (this.disposed) {
                        return;
                    }
                    Surface surface = this.holder.getSurface();
                    if (surface != null && surface.isValid()) {
                        surfaceCreated(this.holder);
                        surfaceChanged(this.holder, 0, this.renderView.getWidth(), this.renderView.getHeight());
                        this.eglRenderer.surfaceCreated(this.holder);
                    }
                } finally {
                }
            }
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        public void dispose() {
            super.dispose();
            if (this.disposed) {
                return;
            }
            synchronized (this.eglRenderLock) {
                this.disposed = true;
                logD("dispose()");
                this.holder.removeCallback(this);
                this.holder.removeCallback(this.eglRenderer);
                this.eglRenderer.release();
            }
            synchronized (this.nativeLock) {
                this.nativeVideoRendererAndroid = 0L;
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            logD("surfaceCreated()");
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            logD("surfaceDestroyed()");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TextureViewEglRenderHelper extends SurfaceEglRendererHelper implements TextureView.SurfaceTextureListener {

        @NonNull
        private final TextureView renderView;

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
            logD("onSurfaceTextureAvailable = " + surfaceTexture);
            ThreadUtils.checkIsOnMainThread();
            this.eglRenderer.onSurfaceTextureAvailable(surfaceTexture, i11, i12);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            logD("onSurfaceTextureSizeChanged = " + surfaceTexture);
            this.eglRenderer.onSurfaceTextureDestroyed(surfaceTexture);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
            logD("onSurfaceTextureSizeChanged = " + surfaceTexture);
            this.eglRenderer.onSurfaceTextureSizeChanged(surfaceTexture, i11, i12);
            synchronized (this.nativeLock) {
                try {
                    long j11 = this.nativeVideoRendererAndroid;
                    if (j11 != 0) {
                        nativeNotifySurfaceSizeChanged(j11, i11, i12);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        public void reInit(EglBase.Context context) {
            logD("reInit()");
            synchronized (this.eglRenderLock) {
                try {
                    if (this.disposed) {
                        return;
                    }
                    this.renderView.setSurfaceTextureListener(null);
                    this.eglRenderer.release();
                    SurfaceEglRenderer surfaceEglRenderer = new SurfaceEglRenderer(this.resourceName);
                    this.eglRenderer = surfaceEglRenderer;
                    surfaceEglRenderer.isRenderOnSurfaceView(false);
                    initImpl(context, this.mirror, this.renderMode, this.enableAlphaMask);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public TextureViewEglRenderHelper(long j11, @NonNull TextureView textureView) {
            super(j11, textureView);
            this.renderView = textureView;
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        public void checkAndSetExistSurface() {
            ThreadUtils.checkIsOnMainThread();
            synchronized (this.eglRenderLock) {
                try {
                    if (this.disposed) {
                        return;
                    }
                    SurfaceTexture surfaceTexture = this.renderView.getSurfaceTexture();
                    if (surfaceTexture != null) {
                        onSurfaceTextureAvailable(surfaceTexture, 0, 0);
                        onSurfaceTextureSizeChanged(surfaceTexture, this.renderView.getWidth(), this.renderView.getHeight());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        public void dispose() {
            super.dispose();
            if (this.disposed) {
                return;
            }
            synchronized (this.eglRenderLock) {
                this.disposed = true;
                logD("dispose()");
                this.renderView.setSurfaceTextureListener(null);
                this.eglRenderer.release();
            }
            synchronized (this.nativeLock) {
                this.nativeVideoRendererAndroid = 0L;
            }
        }

        @Override // io.agora.rtc2.internal.SurfaceEglRendererHelper
        public boolean initImpl(EglBase.Context context, boolean z11, int i11, boolean z12) {
            if (!super.initImpl(context, z11, i11, z12)) {
                return false;
            }
            this.renderView.setSurfaceTextureListener(this);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    public abstract void checkAndSetExistSurface();

    public native void nativeNofityFrameDrawn(long j11, long j12);

    public native void nativeNofityFrameDropped(long j11);

    public native void nativeNotifyFirstVideoFrame(long j11, int i11, int i12, int i13);

    public native void nativeNotifySurfaceSizeChanged(long j11, int i11, int i12);

    public abstract void reInit(EglBase.Context context);

    private int getViewHeight() {
        if (this.viewHeight == 0) {
            this.viewHeight = this.view.getHeight();
        }
        return this.viewHeight;
    }

    private int getViewWidth() {
        if (this.viewWidth == 0) {
            this.viewWidth = this.view.getWidth();
        }
        return this.viewWidth;
    }

    @CalledByNative
    public static SurfaceEglRendererHelper newInstance(long j11, View view) {
        if (view instanceof SurfaceView) {
            return new SurfaceViewEglRenderHelper(j11, (SurfaceView) view);
        }
        if (view instanceof TextureView) {
            return new TextureViewEglRenderHelper(j11, (TextureView) view);
        }
        return null;
    }

    private static boolean objectsEquals(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    private void registerDisplayListener() {
        logD("registerDisplayListener");
        if ((ContextUtils.getApplicationContext() != null ? (WindowManager) ContextUtils.getApplicationContext().getSystemService("window") : null) == null || ContextUtils.getApplicationContext() == null) {
            this.displayListener = null;
        } else {
            this.displayListener = maybeBuildDefaultDisplayListenerV17(ContextUtils.getApplicationContext());
        }
        DefaultDisplayListener defaultDisplayListener = this.displayListener;
        if (defaultDisplayListener != null) {
            defaultDisplayListener.register();
        }
    }

    private void unregisterDisplayListener() {
        DefaultDisplayListener defaultDisplayListener = this.displayListener;
        if (defaultDisplayListener != null) {
            defaultDisplayListener.unregister();
        }
    }

    @CalledByNative
    public void dispose() {
        this.view.removeOnLayoutChangeListener(this);
        unregisterDisplayListener();
    }

    @CalledByNative
    public int getFrameDrawn() {
        return this.eglRenderer.getFrameDrawn();
    }

    public boolean initImpl(EglBase.Context context, boolean z11, int i11, boolean z12) {
        this.sharedContext = context;
        this.mirror = z11;
        this.enableAlphaMask = z12;
        logD("init() [mirror: " + z11 + ", renderMode: " + i11 + " , enableAlphaMask: " + z12 + "]");
        this.eglRenderer.enableAlphaMask(z12);
        this.eglRenderer.init(context, this, z12 ? EglBase.CONFIG_RGBA : EglBase.CONFIG_PLAIN, new GlRectDrawer());
        this.eglRenderer.setMirror(z11);
        if (this.rect != null) {
            this.eglRenderer.updateCropArea(this.rect);
        }
        setRenderMode(i11);
        postOrRun(new Runnable() { // from class: io.agora.rtc2.internal.SurfaceEglRendererHelper.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SurfaceEglRendererHelper.this.checkAndSetExistSurface();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        return true;
    }

    public void logD(String str) {
        io.agora.base.internal.Logging.m137316d(TAG, this.resourceName + ": " + str);
    }

    @Override // io.agora.base.internal.video.RendererCommon.RendererEvents
    public void onFirstFrameRendered(int i11, int i12, int i13) {
        logD("onFirstFrameRendered videoWidth:" + i11 + " videoHeight:" + i12 + " rotation:" + i13);
        synchronized (this.nativeLock) {
            try {
                long j11 = this.nativeVideoRendererAndroid;
                if (j11 != 0) {
                    nativeNotifyFirstVideoFrame(j11, i11, i12, i13);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.base.internal.video.VideoSink
    @CalledByNative
    public void onFrame(VideoFrame videoFrame) {
        if (this.disposed) {
            return;
        }
        VideoFrame.Buffer buffer = videoFrame.getBuffer();
        if (buffer instanceof VideoFrame.TextureBuffer) {
            EglBase.Context eglBaseContext = ((VideoFrame.TextureBuffer) buffer).getEglBaseContext();
            if (!objectsEquals(this.sharedContext, eglBaseContext)) {
                reInit(eglBaseContext);
            }
        }
        this.eglRenderer.onFrame(videoFrame);
    }

    @Override // io.agora.base.internal.video.RendererCommon.RendererEvents
    public void onFrameDrawn(long j11) {
        synchronized (this.nativeLock) {
            try {
                long j12 = this.nativeVideoRendererAndroid;
                if (j12 != 0) {
                    nativeNofityFrameDrawn(j12, j11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.agora.base.internal.video.RendererCommon.RendererEvents
    public void onFrameDropped() {
        synchronized (this.nativeLock) {
            try {
                long j11 = this.nativeVideoRendererAndroid;
                if (j11 != 0) {
                    nativeNofityFrameDropped(j11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        if (view != this.view) {
            return;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (this.viewWidth == width && this.viewHeight == height) {
            return;
        }
        logD("onLayoutChange()");
        this.viewWidth = width;
        this.viewHeight = height;
        updateRenderSettings();
    }

    @CalledByNative
    public void setMirror(boolean z11) {
        logD("setMirror() [mirror: " + z11 + "]");
        if (this.disposed) {
            return;
        }
        this.mirror = z11;
        this.eglRenderer.setMirror(z11);
    }

    @CalledByNative
    public void setRenderMode(int i11) {
        logD("setRenderMode() [renderMode: " + i11 + "]");
        if (this.disposed) {
            return;
        }
        this.renderMode = i11;
        updateRenderSettings();
    }

    @CalledByNative
    public void updateCropArea(int i11, int i12, int i13, int i14) {
        Rect rect = new Rect(i11, i12, i13, i14);
        logD("updateCropArea() [rect: " + rect.toString() + "]");
        if (this.disposed) {
            return;
        }
        this.rect = rect;
        this.eglRenderer.updateCropArea(rect);
    }

    public void updateRenderSettings() {
        synchronized (this.eglRenderLock) {
            try {
                if (this.disposed) {
                    return;
                }
                int viewWidth = getViewWidth();
                int viewHeight = getViewHeight();
                float f11 = (viewWidth == 0 || viewHeight == 0) ? 0.0f : viewWidth / viewHeight;
                logD("updateRenderSettings. Layout size: " + viewWidth + "x" + viewHeight);
                if (this.renderMode == 1) {
                    this.eglRenderer.setLayoutAspectRatio(f11);
                    this.eglRenderer.setLayoutScaledFit(false);
                } else if (this.renderMode == 2) {
                    this.eglRenderer.setLayoutAspectRatio(f11);
                    this.eglRenderer.setLayoutScaledFit(true);
                } else {
                    this.eglRenderer.setLayoutAspectRatio(0.0f);
                    this.eglRenderer.setLayoutScaledFit(false);
                }
                this.eglRenderer.triggerTextureCoordUpdate();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public SurfaceEglRendererHelper(long j11, @NonNull View view) {
        this.nativeVideoRendererAndroid = j11;
        this.view = view;
        String resourceName = getResourceName(view);
        this.resourceName = resourceName;
        this.eglRenderer = new SurfaceEglRenderer(resourceName);
        this.handler = new Handler(Looper.getMainLooper());
        this.disposed = false;
        this.viewWidth = view.getWidth();
        this.viewHeight = view.getHeight();
        view.addOnLayoutChangeListener(this);
        registerDisplayListener();
    }

    private String getResourceName(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "" + Math.abs(new Random().nextInt());
        }
    }

    @RequiresApi(17)
    private DefaultDisplayListener maybeBuildDefaultDisplayListenerV17(Context context) {
        DisplayManager displayManager;
        if (ContextUtils.getApplicationContext() == null || (displayManager = (DisplayManager) ContextUtils.getApplicationContext().getSystemService("display")) == null) {
            return null;
        }
        return new DefaultDisplayListener(displayManager);
    }

    private void postOrRun(Runnable runnable) {
        if (Thread.currentThread() == this.handler.getLooper().getThread()) {
            runnable.run();
        } else {
            this.handler.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDefaultDisplayRefreshRateParams() {
        if (ContextUtils.getApplicationContext() == null) {
            this.vsyncDurationNs = 0L;
            return;
        }
        WindowManager windowManager = (WindowManager) ContextUtils.getApplicationContext().getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            if (defaultDisplay != null) {
                double refreshRate = defaultDisplay.getRefreshRate();
                if (refreshRate == 0.0d) {
                    refreshRate = 60.0d;
                }
                this.vsyncDurationNs = (long) (1.0E9d / refreshRate);
            } else {
                logD("Unable to query display refresh rate, set to default 60 fps");
                this.vsyncDurationNs = 16666666L;
            }
            SurfaceEglRenderer surfaceEglRenderer = this.eglRenderer;
            if (surfaceEglRenderer != null) {
                surfaceEglRenderer.updateVsyncDuration(this.vsyncDurationNs);
            }
        }
    }

    @CalledByNative
    public final boolean init(EglBase.Context context, boolean z11, int i11, boolean z12) {
        try {
            return initImpl(context, z11, i11, z12);
        } catch (Throwable th2) {
            io.agora.base.internal.Logging.m137321w(TAG, " Failed to init eglRender", th2);
            return false;
        }
    }

    @Override // io.agora.base.internal.video.RendererCommon.RendererEvents
    public void onFrameResolutionChanged(int i11, int i12, int i13) {
    }
}
