package io.agora.base;

import android.graphics.Matrix;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.VideoFrame;
import io.agora.base.internal.Logging;
import io.agora.base.internal.RefCountDelegate;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.EglBase;
import io.agora.base.internal.video.EglBaseFactory;
import io.agora.base.internal.video.IHandlerReplaceable;
import io.agora.base.internal.video.RendererCommon;
import io.agora.base.internal.video.YuvConverter;
import javax.microedition.khronos.egl.EGLContext;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TextureBuffer implements VideoFrame.TextureBuffer, IHandlerReplaceable {
    private static final long DEFAULT_FENCE_VALUE = 0;
    private static final String TAG = "TextureBuffer";
    private static final boolean VERBOSE = false;

    @NonNull
    private final EglBase.Context eglContext;
    private long fenceObject;
    private final int height;

    /* renamed from: id */
    private final int f129519id;
    private final RefCountDelegate refCountDelegate;
    private int sequence;

    @Nullable
    private final Handler toI420Handler;
    private final Matrix transformMatrix;
    private final VideoFrame.TextureBuffer.Type type;
    private final int width;

    @Nullable
    private final YuvConverter yuvConverter;

    public TextureBuffer(@NonNull EGLContext eGLContext, int i11, int i12, VideoFrame.TextureBuffer.Type type, int i13, Matrix matrix, @Nullable Handler handler, @Nullable YuvConverter yuvConverter, @Nullable Runnable runnable) {
        this(EglBaseFactory.createEgl10Context(eGLContext), i11, i12, type, i13, matrix, handler, yuvConverter, runnable, 0L, -1);
    }

    public TextureBuffer(@NonNull android.opengl.EGLContext eGLContext, int i11, int i12, VideoFrame.TextureBuffer.Type type, int i13, Matrix matrix, @Nullable Handler handler, @Nullable YuvConverter yuvConverter, @Nullable Runnable runnable) {
        this(EglBaseFactory.createEgl14Context(eGLContext), i11, i12, type, i13, matrix, handler, yuvConverter, runnable, 0L, -1);
    }

    public TextureBuffer applyTransformMatrix(Matrix matrix, int i11, int i12) {
        Matrix matrix2 = new Matrix(this.transformMatrix);
        matrix2.preConcat(matrix);
        retain();
        return new TextureBuffer(this.eglContext, i11, i12, this.type, this.f129519id, matrix2, this.toI420Handler, this.yuvConverter, new Runnable() { // from class: io.agora.base.TextureBuffer.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TextureBuffer.this.release();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, this.fenceObject, this.sequence);
    }

    @Override // io.agora.base.VideoFrame.Buffer
    public VideoFrame.Buffer cropAndScale(int i11, int i12, int i13, int i14, int i15, int i16) {
        Matrix matrix = new Matrix();
        matrix.preTranslate(i11 / this.width, (r1 - (i12 + i14)) / this.height);
        matrix.preScale(i13 / this.width, i14 / this.height);
        return applyTransformMatrix(matrix, i15, i16);
    }

    @Override // io.agora.base.VideoFrame.TextureBuffer
    @NonNull
    public EglBase.Context getEglBaseContext() {
        return this.eglContext;
    }

    @Override // io.agora.base.VideoFrame.TextureBuffer
    public int getEglContextType() {
        return EglBaseFactory.isEglBase14(this.eglContext) ? VideoFrame.TextureBuffer.ContextType.EGL_CONTEXT_14.ordinal() : VideoFrame.TextureBuffer.ContextType.EGL_CONTEXT_10.ordinal();
    }

    @Override // io.agora.base.VideoFrame.TextureBuffer
    public long getFenceObject() {
        return this.fenceObject;
    }

    @Override // io.agora.base.VideoFrame.Buffer
    public int getHeight() {
        return this.height;
    }

    @Override // io.agora.base.VideoFrame.TextureBuffer
    public long getNativeEglContext() {
        return this.eglContext.getNativeEglContext();
    }

    @Override // io.agora.base.VideoFrame.TextureBuffer
    public int getSequence() {
        return this.sequence;
    }

    @Override // io.agora.base.VideoFrame.TextureBuffer
    public int getTextureId() {
        return this.f129519id;
    }

    @Override // io.agora.base.internal.video.IHandlerReplaceable
    @Nullable
    public Handler getToI420Handler() {
        return this.toI420Handler;
    }

    @Override // io.agora.base.VideoFrame.TextureBuffer
    public Matrix getTransformMatrix() {
        return this.transformMatrix;
    }

    @Override // io.agora.base.VideoFrame.TextureBuffer
    public float[] getTransformMatrixArray() {
        return RendererCommon.convertMatrixFromAndroidGraphicsMatrix(this.transformMatrix);
    }

    @Override // io.agora.base.VideoFrame.TextureBuffer
    public VideoFrame.TextureBuffer.Type getType() {
        return this.type;
    }

    @Override // io.agora.base.VideoFrame.Buffer
    public int getWidth() {
        return this.width;
    }

    @Override // io.agora.base.internal.video.IHandlerReplaceable
    @Nullable
    public YuvConverter getYuvConverter() {
        return this.yuvConverter;
    }

    @Override // io.agora.base.VideoFrame.Buffer
    public VideoFrame.Buffer mirror(int i11) {
        Matrix matrix = new Matrix();
        matrix.preTranslate(0.5f, 0.5f);
        if (i11 == 90 || i11 == 270) {
            matrix.preScale(1.0f, -1.0f);
        } else {
            matrix.preScale(-1.0f, 1.0f);
        }
        matrix.preTranslate(-0.5f, -0.5f);
        return applyTransformMatrix(matrix, getWidth(), getHeight());
    }

    @Override // io.agora.base.VideoFrame.Buffer, io.agora.base.internal.RefCounted
    public void release() {
        this.refCountDelegate.release();
    }

    @Override // io.agora.base.VideoFrame.Buffer, io.agora.base.internal.RefCounted
    public void retain() {
        this.refCountDelegate.retain();
    }

    @Override // io.agora.base.VideoFrame.Buffer
    public VideoFrame.Buffer rotate(int i11) {
        Matrix matrix = new Matrix();
        int height = (i11 == 90 || i11 == 270) ? getHeight() : getWidth();
        int width = (i11 == 90 || i11 == 270) ? getWidth() : getHeight();
        matrix.preTranslate(0.5f, 0.5f);
        matrix.preRotate(i11);
        matrix.preTranslate(-0.5f, -0.5f);
        return applyTransformMatrix(matrix, height, width);
    }

    @Override // io.agora.base.VideoFrame.Buffer
    public VideoFrame.I420Buffer toI420() {
        Handler handler = this.toI420Handler;
        if (handler == null || this.yuvConverter == null) {
            throw new IllegalStateException("toI420Handler or yuvConverter is null");
        }
        final VideoFrame.I420Buffer[] i420BufferArr = {null};
        try {
            ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: io.agora.base.TextureBuffer.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    i420BufferArr[0] = TextureBuffer.this.yuvConverter.convert(TextureBuffer.this);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            return i420BufferArr[0];
        } catch (Exception e11) {
            Logging.m137317e(TAG, "toI420 failure:" + e11.toString());
            return null;
        }
    }

    @Override // io.agora.base.VideoFrame.Buffer
    @Nullable
    public VideoFrame.Buffer transform(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        Matrix matrix = new Matrix();
        matrix.preTranslate(i11 / this.width, (r1 - (i12 + i14)) / this.height);
        matrix.preScale(i13 / this.width, i14 / this.height);
        if (i15 > 0 && i16 > 0 && i17 == 0) {
            return applyTransformMatrix(matrix, i15, i16);
        }
        matrix.preTranslate(0.5f, 0.5f);
        if (i15 < 0) {
            matrix.preScale(-1.0f, 1.0f);
            i15 = -i15;
        }
        if (i16 < 0) {
            matrix.preScale(1.0f, -1.0f);
            i16 = -i16;
        }
        if (i17 == 90 || i17 == 270) {
            int i18 = i16;
            i16 = i15;
            i15 = i18;
        }
        if (i17 != 0) {
            matrix.preRotate(i17);
        }
        matrix.preTranslate(-0.5f, -0.5f);
        return applyTransformMatrix(matrix, i15, i16);
    }

    public TextureBuffer withSequence(int i11) {
        this.sequence = i11;
        return this;
    }

    public TextureBuffer(@NonNull android.opengl.EGLContext eGLContext, int i11, int i12, VideoFrame.TextureBuffer.Type type, int i13, long j11, Matrix matrix, @Nullable Handler handler, @Nullable YuvConverter yuvConverter, @Nullable Runnable runnable) {
        this(EglBaseFactory.createEgl14Context(eGLContext), i11, i12, type, i13, matrix, handler, yuvConverter, runnable, j11, -1);
    }

    @Override // io.agora.base.internal.video.IHandlerReplaceable
    public VideoFrame.Buffer applyNewI420Handler(@NonNull Handler handler, @NonNull YuvConverter yuvConverter) {
        retain();
        return new TextureBuffer(this.eglContext, this.width, this.height, this.type, this.f129519id, this.transformMatrix, handler, yuvConverter, new Runnable() { // from class: io.agora.base.TextureBuffer.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TextureBuffer.this.release();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, this.fenceObject, this.sequence);
    }

    public TextureBuffer applyNewTextureInfo(VideoFrame.TextureBuffer.Type type, int i11, long j11, Matrix matrix, int i12, int i13) {
        retain();
        return new TextureBuffer(this.eglContext, i12, i13, type, i11, matrix, this.toI420Handler, this.yuvConverter, new Runnable() { // from class: io.agora.base.TextureBuffer.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TextureBuffer.this.release();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, j11, this.sequence);
    }

    public TextureBuffer(@NonNull EglBase.Context context, int i11, int i12, VideoFrame.TextureBuffer.Type type, int i13, long j11, Matrix matrix, @NonNull Handler handler, @NonNull YuvConverter yuvConverter, @Nullable Runnable runnable) {
        this(context, i11, i12, type, i13, matrix, handler, yuvConverter, runnable, j11, -1);
    }

    public TextureBuffer(@NonNull EglBase.Context context, int i11, int i12, VideoFrame.TextureBuffer.Type type, int i13, Matrix matrix, @NonNull Handler handler, @NonNull YuvConverter yuvConverter, @Nullable Runnable runnable) {
        this(context, i11, i12, type, i13, matrix, handler, yuvConverter, runnable, 0L, -1);
    }

    public TextureBuffer(@NonNull EglBase.Context context, int i11, int i12, VideoFrame.TextureBuffer.Type type, int i13, Matrix matrix, @Nullable Handler handler, @Nullable YuvConverter yuvConverter, @Nullable Runnable runnable, long j11, int i14) {
        this.sequence = -1;
        this.fenceObject = 0L;
        this.eglContext = context;
        this.width = i11;
        this.height = i12;
        this.type = type;
        this.f129519id = i13;
        this.transformMatrix = matrix;
        this.toI420Handler = handler;
        this.yuvConverter = yuvConverter;
        this.refCountDelegate = new RefCountDelegate(runnable);
        this.sequence = i14;
        this.fenceObject = j11;
    }
}
