package io.agora.base.internal.video;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.TextureBuffer;
import io.agora.base.VideoFrame;
import io.agora.base.internal.CalledByNative;
import io.agora.base.internal.Logging;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.EglBase;
import io.agora.base.internal.video.EglBase10;
import io.agora.base.internal.video.EglBase14;
import javax.microedition.khronos.egl.EGLContext;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class VideoFrameSenderExImpl {
    private static final String TAG = "VideoFrameSenderEx";

    @Nullable
    private EglBase.Context eglContext = null;

    @Nullable
    private SurfaceTextureHelper surfaceTextureHelper = null;

    @Nullable
    private Handler toI420Handler = null;

    @Nullable
    private YuvConverter yuvConverter = null;
    private boolean enableTextureCopy = false;
    private final Object surfaceTextureHelperLock = new Object();
    private int textureBufferCount = 4;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public @interface VIDEO_PIXEL_FORMAT {
        public static final int VIDEO_TEXTURE_2D = 10;
        public static final int VIDEO_TEXTURE_OES = 11;
    }

    @Nullable
    private VideoFrame.Buffer copyToNewTextureBuffer(VideoFrame.Buffer buffer) {
        if (!(buffer instanceof IHandlerReplaceable) && !(buffer instanceof VideoFrame.TextureBuffer)) {
            return buffer;
        }
        VideoFrame.TextureBuffer textureBuffer = (VideoFrame.TextureBuffer) buffer;
        IHandlerReplaceable iHandlerReplaceable = (IHandlerReplaceable) buffer;
        if (getSurfaceTextureHelper(textureBuffer.getEglBaseContext())) {
            VideoFrame.Buffer bufferApplyNewI420Handler = iHandlerReplaceable.applyNewI420Handler(this.toI420Handler, this.yuvConverter);
            return this.enableTextureCopy ? this.surfaceTextureHelper.textureCopy((VideoFrame.TextureBuffer) bufferApplyNewI420Handler) : bufferApplyNewI420Handler;
        }
        Logging.m137317e(TAG, "Failed to create surfaceTextureHelper in copyToNewTextureBuffer");
        return null;
    }

    public static EglBase.Context createEglBaseContext(Object obj) {
        if (obj instanceof EglBase.Context) {
            return (EglBase.Context) obj;
        }
        if (obj instanceof EGLContext) {
            return new EglBase10.Context((EGLContext) obj);
        }
        if (obj instanceof android.opengl.EGLContext) {
            return new EglBase14.Context((android.opengl.EGLContext) obj);
        }
        throw new IllegalArgumentException("illegal egl context");
    }

    @CalledByNative
    private void enableTextureCopy(boolean z11) {
        Logging.m137316d(TAG, "enableTextureCopy new:" + z11 + ", old:" + this.enableTextureCopy);
        this.enableTextureCopy = z11;
    }

    private boolean getSurfaceTextureHelper(@NonNull EglBase.Context context) {
        synchronized (this.surfaceTextureHelperLock) {
            try {
                if (this.surfaceTextureHelper != null) {
                    return true;
                }
                SurfaceTextureHelper surfaceTextureHelperCreate = SurfaceTextureHelper.create("VideoFrameSender", context, this.textureBufferCount);
                this.surfaceTextureHelper = surfaceTextureHelperCreate;
                if (surfaceTextureHelperCreate == null) {
                    Logging.m137317e(TAG, "Failed to create surfaceTextureHelper");
                    return false;
                }
                this.toI420Handler = surfaceTextureHelperCreate.getHandler();
                this.yuvConverter = new YuvConverter();
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private boolean reInitSurfaceTextureHelper(@NonNull EglBase.Context context) {
        Logging.m137316d(TAG, "reInitI420Converter()");
        if (this.surfaceTextureHelper != null) {
            dispose();
        }
        if (getSurfaceTextureHelper(context)) {
            this.eglContext = context;
            return true;
        }
        Logging.m137317e(TAG, "Failed to create surfaceTextureHelper in reInitI420Converter");
        return false;
    }

    private boolean reInitSurfaceTextureHelperIfNeed(EglBase.Context context) {
        EglBase.Context context2 = this.eglContext;
        return (context2 != null && context2.equals(context)) || reInitSurfaceTextureHelper(context);
    }

    @CalledByNative
    private void setTextureBufferCount(int i11) {
        Logging.m137316d(TAG, "setTextureBufferCount bufferCount:" + i11);
        this.textureBufferCount = i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[Catch: all -> 0x0019, TryCatch #1 {, blocks: (B:4:0x000c, B:6:0x0010, B:12:0x0038, B:14:0x003c, B:15:0x0042, B:11:0x001c), top: B:21:0x000c, inners: #0 }] */
    @CalledByNative
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dispose() {
        SurfaceTextureHelper surfaceTextureHelper;
        Logging.m137316d(TAG, "dispose()");
        synchronized (this.surfaceTextureHelperLock) {
            Handler handler = this.toI420Handler;
            if (handler != null) {
                try {
                    ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: io.agora.base.internal.video.VideoFrameSenderExImpl.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            VideoFrameSenderExImpl.this.yuvConverter.release();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                } catch (Exception e11) {
                    Logging.m137317e(TAG, "yuvConverter release failed:" + e11.toString());
                }
                surfaceTextureHelper = this.surfaceTextureHelper;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.dispose();
                    this.surfaceTextureHelper = null;
                }
            } else {
                surfaceTextureHelper = this.surfaceTextureHelper;
                if (surfaceTextureHelper != null) {
                }
            }
        }
    }

    @Nullable
    @CalledByNative
    public VideoFrame.Buffer newTextureBuffer(Object obj, int i11, int i12, int i13, int i14, long j11, float[] fArr) {
        VideoFrame.TextureBuffer.Type type;
        EglBase.Context contextCreateEglBaseContext = createEglBaseContext(obj);
        if (i13 == 10) {
            type = VideoFrame.TextureBuffer.Type.RGB;
        } else {
            if (i13 != 11) {
                throw new IllegalArgumentException("illegal pixel format");
            }
            type = VideoFrame.TextureBuffer.Type.OES;
        }
        VideoFrame.TextureBuffer.Type type2 = type;
        if (fArr.length != 16) {
            throw new IllegalArgumentException("unsupported matrix");
        }
        TextureBuffer textureBuffer = new TextureBuffer(contextCreateEglBaseContext, i11, i12, type2, i14, j11, RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr), (Handler) null, (YuvConverter) null, (Runnable) null);
        VideoFrame.Buffer bufferReconstructTextureBuffer = reconstructTextureBuffer(textureBuffer);
        textureBuffer.release();
        return bufferReconstructTextureBuffer;
    }

    @Nullable
    @CalledByNative
    public VideoFrame.Buffer reconstructTextureBuffer(VideoFrame.Buffer buffer) {
        YuvConverter yuvConverter;
        if ((buffer instanceof IHandlerReplaceable) || (buffer instanceof VideoFrame.TextureBuffer)) {
            if (this.enableTextureCopy) {
                if (reInitSurfaceTextureHelperIfNeed(((VideoFrame.TextureBuffer) buffer).getEglBaseContext())) {
                    return copyToNewTextureBuffer(buffer);
                }
                return null;
            }
            IHandlerReplaceable iHandlerReplaceable = (IHandlerReplaceable) buffer;
            if (iHandlerReplaceable.getToI420Handler() == null || iHandlerReplaceable.getYuvConverter() == null) {
                if (!reInitSurfaceTextureHelperIfNeed(((VideoFrame.TextureBuffer) buffer).getEglBaseContext())) {
                    return null;
                }
                Handler handler = this.toI420Handler;
                if (handler != null && (yuvConverter = this.yuvConverter) != null) {
                    return iHandlerReplaceable.applyNewI420Handler(handler, yuvConverter);
                }
                Logging.m137317e(TAG, "converter null");
                return null;
            }
        }
        return buffer;
    }

    @CalledByNative
    public VideoFrameSenderExImpl() {
        Logging.m137316d(TAG, "constructor() enableTextureCopy:" + this.enableTextureCopy);
    }
}
