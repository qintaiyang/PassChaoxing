package androidx.camera.core.imagecapture;

import android.util.Size;
import android.view.Surface;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.camera2.internal.RunnableC0583w2;
import androidx.camera.core.ForwardingImageProxy;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.MetadataImageReader;
import androidx.camera.core.SafeCloseImageReaderProxy;
import androidx.camera.core.impl.CameraCaptureCallback;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.ImageReaderProxy;
import androidx.camera.core.impl.ImmediateSurface;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.processing.Edge;
import androidx.camera.core.processing.Node;
import androidx.core.util.Consumer;
import androidx.core.util.Preconditions;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import p1001uw.InterfaceFutureC40583a;
import p950sw.InterfaceC40103c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class CaptureNode implements Node<AbstractC0651In, Out> {

    @VisibleForTesting
    static final int MAX_IMAGES = 4;

    @Nullable
    private AbstractC0651In mInputEdge;

    @Nullable
    private Out mOutputEdge;

    @Nullable
    SafeCloseImageReaderProxy mSafeCloseImageReaderProxy;

    @NonNull
    private final Set<Integer> mPendingStageIds = new HashSet();
    private final Set<ImageProxy> mPendingImages = new HashSet();
    private ProcessingRequest mCurrentRequest = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC40103c
    /* renamed from: androidx.camera.core.imagecapture.CaptureNode$In */
    public static abstract class AbstractC0651In {
        private CameraCaptureCallback mCameraCaptureCallback;
        private DeferrableSurface mSurface;

        public abstract int getFormat();

        @NonNull
        public abstract Edge<ProcessingRequest> getRequestEdge();

        public abstract Size getSize();

        @NonNull
        /* renamed from: of */
        public static AbstractC0651In m1244of(Size size, int i11) {
            return new AutoValue_CaptureNode_In(size, i11, new Edge());
        }

        public CameraCaptureCallback getCameraCaptureCallback() {
            return this.mCameraCaptureCallback;
        }

        @NonNull
        public DeferrableSurface getSurface() {
            return this.mSurface;
        }

        public void setCameraCaptureCallback(@NonNull CameraCaptureCallback cameraCaptureCallback) {
            this.mCameraCaptureCallback = cameraCaptureCallback;
        }

        public void setSurface(@NonNull Surface surface) {
            Preconditions.checkState(this.mSurface == null, "The surface is already set.");
            this.mSurface = new ImmediateSurface(surface);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC40103c
    public static abstract class Out {
        public abstract int getFormat();

        public abstract Edge<ImageProxy> getImageEdge();

        public abstract Edge<ProcessingRequest> getRequestEdge();

        /* renamed from: of */
        public static Out m1245of(int i11) {
            return new AutoValue_CaptureNode_Out(new Edge(), new Edge(), i11);
        }
    }

    @NonNull
    @VisibleForTesting
    public AbstractC0651In getInputEdge() {
        AbstractC0651In abstractC0651In = this.mInputEdge;
        Objects.requireNonNull(abstractC0651In);
        return abstractC0651In;
    }

    @Override // androidx.camera.core.processing.Node
    @NonNull
    public Out transform(@NonNull AbstractC0651In abstractC0651In) {
        Preconditions.checkState(this.mInputEdge == null && this.mSafeCloseImageReaderProxy == null, "CaptureNode does not support recreation yet.");
        this.mInputEdge = abstractC0651In;
        Size size = abstractC0651In.getSize();
        MetadataImageReader metadataImageReader = new MetadataImageReader(size.getWidth(), size.getHeight(), abstractC0651In.getFormat(), 4);
        this.mSafeCloseImageReaderProxy = new SafeCloseImageReaderProxy(metadataImageReader);
        abstractC0651In.setCameraCaptureCallback(metadataImageReader.getCameraCaptureCallback());
        Surface surface = metadataImageReader.getSurface();
        Objects.requireNonNull(surface);
        abstractC0651In.setSurface(surface);
        metadataImageReader.setOnImageAvailableListener(new ImageReaderProxy.OnImageAvailableListener() { // from class: androidx.camera.core.imagecapture.a
            @Override // androidx.camera.core.impl.ImageReaderProxy.OnImageAvailableListener
            public final void onImageAvailable(ImageReaderProxy imageReaderProxy) {
                CaptureNode.m1243a(this.f1063a, imageReaderProxy);
            }
        }, CameraXExecutors.mainThreadExecutor());
        abstractC0651In.getRequestEdge().setListener(new Consumer() { // from class: androidx.camera.core.imagecapture.b
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                this.f1064a.onRequestAvailable((ProcessingRequest) obj);
            }
        });
        Out outM1245of = Out.m1245of(abstractC0651In.getFormat());
        this.mOutputEdge = outM1245of;
        return outM1245of;
    }

    /* renamed from: a */
    public static /* synthetic */ void m1243a(CaptureNode captureNode, ImageReaderProxy imageReaderProxy) {
        captureNode.getClass();
        ImageProxy imageProxyAcquireNextImage = imageReaderProxy.acquireNextImage();
        Objects.requireNonNull(imageProxyAcquireNextImage);
        captureNode.onImageProxyAvailable(imageProxyAcquireNextImage);
    }

    private void matchAndPropagateImage(@NonNull ImageProxy imageProxy) {
        Object tag = imageProxy.getImageInfo().getTagBundle().getTag(this.mCurrentRequest.getTagBundleKey());
        Objects.requireNonNull(tag);
        Integer num = (Integer) tag;
        int iIntValue = num.intValue();
        Preconditions.checkState(this.mPendingStageIds.contains(num), "Received an unexpected stage id" + iIntValue);
        this.mPendingStageIds.remove(num);
        if (this.mPendingStageIds.isEmpty()) {
            this.mCurrentRequest.onImageCaptured();
            this.mCurrentRequest = null;
        }
        Out out = this.mOutputEdge;
        Objects.requireNonNull(out);
        out.getImageEdge().accept(imageProxy);
    }

    private void releaseInputResources(@NonNull AbstractC0651In abstractC0651In, @NonNull SafeCloseImageReaderProxy safeCloseImageReaderProxy) {
        abstractC0651In.getSurface().close();
        InterfaceFutureC40583a<Void> terminationFuture = abstractC0651In.getSurface().getTerminationFuture();
        Objects.requireNonNull(safeCloseImageReaderProxy);
        terminationFuture.addListener(new RunnableC0583w2(safeCloseImageReaderProxy), CameraXExecutors.mainThreadExecutor());
    }

    @MainThread
    public int getCapacity() {
        boolean z11;
        Threads.checkMainThread();
        if (this.mSafeCloseImageReaderProxy != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkState(z11, "The ImageReader is not initialized.");
        return this.mSafeCloseImageReaderProxy.getCapacity();
    }

    @MainThread
    @VisibleForTesting
    public void onImageProxyAvailable(@NonNull ImageProxy imageProxy) {
        Threads.checkMainThread();
        if (this.mCurrentRequest == null) {
            this.mPendingImages.add(imageProxy);
        } else {
            matchAndPropagateImage(imageProxy);
        }
    }

    @MainThread
    @VisibleForTesting
    public void onRequestAvailable(@NonNull ProcessingRequest processingRequest) {
        boolean z11;
        Threads.checkMainThread();
        boolean z12 = false;
        if (getCapacity() > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkState(z11, "Too many acquire images. Close image to be able to process next.");
        if (this.mCurrentRequest == null || this.mPendingStageIds.isEmpty()) {
            z12 = true;
        }
        Preconditions.checkState(z12, "The previous request is not complete");
        this.mCurrentRequest = processingRequest;
        this.mPendingStageIds.addAll(processingRequest.getStageIds());
        Out out = this.mOutputEdge;
        Objects.requireNonNull(out);
        out.getRequestEdge().accept(processingRequest);
        Iterator<ImageProxy> it = this.mPendingImages.iterator();
        while (it.hasNext()) {
            matchAndPropagateImage(it.next());
        }
        this.mPendingImages.clear();
    }

    @Override // androidx.camera.core.processing.Node
    @MainThread
    public void release() {
        Threads.checkMainThread();
        AbstractC0651In abstractC0651In = this.mInputEdge;
        Objects.requireNonNull(abstractC0651In);
        SafeCloseImageReaderProxy safeCloseImageReaderProxy = this.mSafeCloseImageReaderProxy;
        Objects.requireNonNull(safeCloseImageReaderProxy);
        releaseInputResources(abstractC0651In, safeCloseImageReaderProxy);
    }

    @MainThread
    public void setOnImageCloseListener(ForwardingImageProxy.OnImageCloseListener onImageCloseListener) {
        boolean z11;
        Threads.checkMainThread();
        if (this.mSafeCloseImageReaderProxy != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkState(z11, "The ImageReader is not initialized.");
        this.mSafeCloseImageReaderProxy.setOnImageCloseListener(onImageCloseListener);
    }
}
