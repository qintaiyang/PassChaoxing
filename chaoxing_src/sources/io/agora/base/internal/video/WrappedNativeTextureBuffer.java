package io.agora.base.internal.video;

import android.graphics.Matrix;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.VideoFrame;
import io.agora.base.internal.CalledByNative;
import io.agora.base.internal.JniCommon;
import io.agora.base.internal.ThreadUtils;
import io.agora.base.internal.video.EglBase;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class WrappedNativeTextureBuffer implements VideoFrame.TextureBuffer, IHandlerReplaceable {

    @Nullable
    private final VideoFrame.ColorSpace colorSpace;

    @NonNull
    private final EglBase.Context eglContext;
    private long fenceObject;
    private final int height;

    /* renamed from: id */
    private final int f129526id;
    private long nativeRefCountedPointer;
    private final Object nativeRefLock;

    @Nullable
    private final Handler toI420Handler;
    private final Matrix transformMatrix;
    private final VideoFrame.TextureBuffer.Type type;
    private final int width;

    @Nullable
    private final YuvConverter yuvConverter;

    @CalledByNative
    public WrappedNativeTextureBuffer(@NonNull EglBase.Context context, int i11, int i12, boolean z11, int i13, float[] fArr, @Nullable Handler handler, @Nullable YuvConverter yuvConverter, long j11, long j12, int i14, int i15, int i16, int i17) {
        this(context, i11, i12, z11 ? VideoFrame.TextureBuffer.Type.OES : VideoFrame.TextureBuffer.Type.RGB, i13, RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr), handler, yuvConverter, j11, j12, new WrappedNativeColorSpace(i14, i15, i16, i17));
    }

    @Override // io.agora.base.VideoFrame.TextureBuffer
    public int getSequence() {
        return 0;
    }

    @Override // io.agora.base.internal.video.IHandlerReplaceable
    public VideoFrame.Buffer applyNewI420Handler(@NonNull Handler handler, @NonNull YuvConverter yuvConverter) {
        WrappedNativeTextureBuffer wrappedNativeTextureBuffer;
        synchronized (this.nativeRefLock) {
            wrappedNativeTextureBuffer = new WrappedNativeTextureBuffer(this.eglContext, this.width, this.height, this.type, this.f129526id, this.transformMatrix, handler, yuvConverter, this.nativeRefCountedPointer, this.fenceObject, this.colorSpace);
        }
        return wrappedNativeTextureBuffer;
    }

    @CalledByNative
    public void applyNewRefCountedPointer(long j11) {
        synchronized (this.nativeRefLock) {
            release();
            this.nativeRefCountedPointer = j11;
            retain();
        }
    }

    public WrappedNativeTextureBuffer applyTransformMatrix(Matrix matrix, int i11, int i12) throws Throwable {
        Object obj;
        WrappedNativeTextureBuffer wrappedNativeTextureBuffer;
        Matrix matrix2 = new Matrix(this.transformMatrix);
        matrix2.preConcat(matrix);
        Object obj2 = this.nativeRefLock;
        synchronized (obj2) {
            try {
                try {
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    wrappedNativeTextureBuffer = new WrappedNativeTextureBuffer(this.eglContext, i11, i12, this.type, this.f129526id, matrix2, this.toI420Handler, this.yuvConverter, this.nativeRefCountedPointer, this.fenceObject, this.colorSpace);
                } catch (Throwable th3) {
                    th = th3;
                    obj = obj2;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                obj = obj2;
            }
        }
        return wrappedNativeTextureBuffer;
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
    public int getTextureId() {
        return this.f129526id;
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
        JniCommon.nativeReleaseRef(this.nativeRefCountedPointer);
    }

    @Override // io.agora.base.VideoFrame.Buffer, io.agora.base.internal.RefCounted
    public void retain() {
        JniCommon.nativeAddRef(this.nativeRefCountedPointer);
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
        return (VideoFrame.I420Buffer) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<VideoFrame.I420Buffer>() { // from class: io.agora.base.internal.video.WrappedNativeTextureBuffer.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ VideoFrame.I420Buffer call() throws Exception {
                NBSRunnableInstrumentation.preRunMethod(this);
                VideoFrame.I420Buffer i420BufferCall = call();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return i420BufferCall;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public VideoFrame.I420Buffer call() throws Exception {
                NBSRunnableInstrumentation.preRunMethod(this);
                YuvConverter yuvConverter = WrappedNativeTextureBuffer.this.yuvConverter;
                WrappedNativeTextureBuffer wrappedNativeTextureBuffer = WrappedNativeTextureBuffer.this;
                VideoFrame.I420Buffer i420BufferConvert = yuvConverter.convert(wrappedNativeTextureBuffer, wrappedNativeTextureBuffer.colorSpace);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return i420BufferConvert;
            }
        });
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

    public WrappedNativeTextureBuffer(@NonNull EglBase.Context context, int i11, int i12, VideoFrame.TextureBuffer.Type type, int i13, Matrix matrix, @Nullable Handler handler, @Nullable YuvConverter yuvConverter, long j11, long j12, @Nullable VideoFrame.ColorSpace colorSpace) {
        Object obj = new Object();
        this.nativeRefLock = obj;
        this.eglContext = context;
        this.width = i11;
        this.height = i12;
        this.type = type;
        this.f129526id = i13;
        this.transformMatrix = matrix;
        this.toI420Handler = handler;
        this.yuvConverter = yuvConverter;
        this.colorSpace = colorSpace;
        this.fenceObject = j12;
        synchronized (obj) {
            this.nativeRefCountedPointer = j11;
            retain();
        }
    }
}
