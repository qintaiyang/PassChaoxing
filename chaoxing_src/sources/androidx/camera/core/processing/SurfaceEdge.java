package androidx.camera.core.processing;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.SurfaceOutput;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.AsyncFunction;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.core.processing.SurfaceEdge;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;
import java.util.Objects;
import p1001uw.InterfaceFutureC40583a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class SurfaceEdge {

    @Nullable
    private SurfaceOutputImpl mConsumerToNotify;
    private final Rect mCropRect;
    private final int mFormat;
    private final boolean mHasEmbeddedTransform;
    private final boolean mMirroring;

    @NonNull
    private final Runnable mOnInvalidated;

    @Nullable
    private SurfaceRequest mProviderSurfaceRequest;
    private int mRotationDegrees;
    private final Matrix mSensorToBufferTransform;
    private final Size mSize;
    private final int mTargets;
    private boolean mHasConsumer = false;

    @NonNull
    private final SettableSurface mSettableSurface = new SettableSurface();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SettableSurface extends DeferrableSurface {
        CallbackToFutureAdapter.Completer<Surface> mCompleter;
        final InterfaceFutureC40583a<Surface> mSurfaceFuture = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.processing.p
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                return SurfaceEdge.SettableSurface.m1396c(this.f1195a, completer);
            }
        });
        private boolean mHasProvider = false;

        /* renamed from: c */
        public static /* synthetic */ Object m1396c(SettableSurface settableSurface, CallbackToFutureAdapter.Completer completer) {
            settableSurface.mCompleter = completer;
            return "SettableFuture hashCode: " + settableSurface.hashCode();
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        @NonNull
        public InterfaceFutureC40583a<Surface> provideSurface() {
            return this.mSurfaceFuture;
        }

        /* renamed from: d */
        public static /* synthetic */ void m1397d(DeferrableSurface deferrableSurface) {
            deferrableSurface.decrementUseCount();
            deferrableSurface.close();
        }

        @MainThread
        public void setProvider(@NonNull final DeferrableSurface deferrableSurface) throws DeferrableSurface.SurfaceClosedException {
            Threads.checkMainThread();
            Preconditions.checkState(!this.mHasProvider, "Provider can only be set once.");
            this.mHasProvider = true;
            Futures.propagate(deferrableSurface.getSurface(), this.mCompleter);
            deferrableSurface.incrementUseCount();
            getTerminationFuture().addListener(new Runnable() { // from class: androidx.camera.core.processing.o
                @Override // java.lang.Runnable
                public final void run() {
                    SurfaceEdge.SettableSurface.m1397d(deferrableSurface);
                }
            }, CameraXExecutors.directExecutor());
        }
    }

    @NonNull
    @MainThread
    public SurfaceRequest createSurfaceRequest(@NonNull CameraInternal cameraInternal) {
        return createSurfaceRequest(cameraInternal, null);
    }

    /* renamed from: a */
    public static /* synthetic */ void m1394a(SurfaceEdge surfaceEdge) {
        SurfaceOutputImpl surfaceOutputImpl = surfaceEdge.mConsumerToNotify;
        if (surfaceOutputImpl != null) {
            surfaceOutputImpl.requestClose();
            surfaceEdge.mConsumerToNotify = null;
        }
    }

    @MainThread
    private void notifyTransformationInfoUpdate() {
        SurfaceRequest surfaceRequest = this.mProviderSurfaceRequest;
        if (surfaceRequest != null) {
            surfaceRequest.updateTransformationInfo(SurfaceRequest.TransformationInfo.m1235of(this.mCropRect, this.mRotationDegrees, -1, hasEmbeddedTransform()));
        }
    }

    public final void close() {
        this.mSettableSurface.close();
        CameraXExecutors.mainThreadExecutor().execute(new Runnable() { // from class: androidx.camera.core.processing.m
            @Override // java.lang.Runnable
            public final void run() {
                SurfaceEdge.m1394a(this.f1192a);
            }
        });
    }

    @NonNull
    @MainThread
    public SurfaceRequest createSurfaceRequest(@NonNull CameraInternal cameraInternal, @Nullable Range<Integer> range) {
        Threads.checkMainThread();
        SurfaceRequest surfaceRequest = new SurfaceRequest(getSize(), cameraInternal, range, new RunnableC0775l(this));
        try {
            setProvider(surfaceRequest.getDeferrableSurface());
            this.mProviderSurfaceRequest = surfaceRequest;
            notifyTransformationInfoUpdate();
            return surfaceRequest;
        } catch (DeferrableSurface.SurfaceClosedException e11) {
            throw new AssertionError("Surface is somehow already closed", e11);
        }
    }

    @NonNull
    public Rect getCropRect() {
        return this.mCropRect;
    }

    @NonNull
    public DeferrableSurface getDeferrableSurface() {
        return this.mSettableSurface;
    }

    public int getFormat() {
        return this.mFormat;
    }

    public boolean getMirroring() {
        return this.mMirroring;
    }

    public int getRotationDegrees() {
        return this.mRotationDegrees;
    }

    @NonNull
    public Matrix getSensorToBufferTransform() {
        return this.mSensorToBufferTransform;
    }

    @NonNull
    public Size getSize() {
        return this.mSize;
    }

    public int getTargets() {
        return this.mTargets;
    }

    public boolean hasEmbeddedTransform() {
        return this.mHasEmbeddedTransform;
    }

    public SurfaceEdge(int i11, @NonNull Size size, int i12, @NonNull Matrix matrix, boolean z11, @NonNull Rect rect, int i13, boolean z12, @NonNull Runnable runnable) {
        this.mTargets = i11;
        this.mSize = size;
        this.mFormat = i12;
        this.mSensorToBufferTransform = matrix;
        this.mHasEmbeddedTransform = z11;
        this.mCropRect = rect;
        this.mRotationDegrees = i13;
        this.mMirroring = z12;
        this.mOnInvalidated = runnable;
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceFutureC40583a m1395b(SurfaceEdge surfaceEdge, Size size, Rect rect, int i11, boolean z11, Surface surface) {
        surfaceEdge.getClass();
        Preconditions.checkNotNull(surface);
        try {
            surfaceEdge.mSettableSurface.incrementUseCount();
            SurfaceOutputImpl surfaceOutputImpl = new SurfaceOutputImpl(surface, surfaceEdge.getTargets(), surfaceEdge.mFormat, surfaceEdge.getSize(), size, rect, i11, z11);
            InterfaceFutureC40583a<Void> closeFuture = surfaceOutputImpl.getCloseFuture();
            final SettableSurface settableSurface = surfaceEdge.mSettableSurface;
            Objects.requireNonNull(settableSurface);
            closeFuture.addListener(new Runnable() { // from class: androidx.camera.core.processing.n
                @Override // java.lang.Runnable
                public final void run() {
                    settableSurface.decrementUseCount();
                }
            }, CameraXExecutors.directExecutor());
            surfaceEdge.mConsumerToNotify = surfaceOutputImpl;
            return Futures.immediateFuture(surfaceOutputImpl);
        } catch (DeferrableSurface.SurfaceClosedException e11) {
            return Futures.immediateFailedFuture(e11);
        }
    }

    @NonNull
    @MainThread
    public InterfaceFutureC40583a<SurfaceOutput> createSurfaceOutputFuture(@NonNull final Size size, @NonNull final Rect rect, final int i11, final boolean z11) {
        Threads.checkMainThread();
        Preconditions.checkState(!this.mHasConsumer, "Consumer can only be linked once.");
        this.mHasConsumer = true;
        return Futures.transformAsync(this.mSettableSurface.getSurface(), new AsyncFunction() { // from class: androidx.camera.core.processing.k
            @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
            public final InterfaceFutureC40583a apply(Object obj) {
                return SurfaceEdge.m1395b(this.f1186a, size, rect, i11, z11, (Surface) obj);
            }
        }, CameraXExecutors.mainThreadExecutor());
    }

    public void invalidate() {
        close();
        this.mOnInvalidated.run();
    }

    @MainThread
    public void setProvider(@NonNull DeferrableSurface deferrableSurface) throws DeferrableSurface.SurfaceClosedException {
        Threads.checkMainThread();
        this.mSettableSurface.setProvider(deferrableSurface);
    }

    @MainThread
    public void setRotationDegrees(int i11) {
        Threads.checkMainThread();
        if (this.mRotationDegrees == i11) {
            return;
        }
        this.mRotationDegrees = i11;
        notifyTransformationInfoUpdate();
    }
}
