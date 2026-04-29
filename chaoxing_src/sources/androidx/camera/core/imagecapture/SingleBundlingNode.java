package androidx.camera.core.imagecapture;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.imagecapture.CaptureNode;
import androidx.camera.core.imagecapture.ProcessingNode;
import androidx.camera.core.impl.utils.Threads;
import androidx.core.util.Consumer;
import androidx.core.util.Preconditions;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class SingleBundlingNode implements BundlingNode {
    private ProcessingNode.AbstractC0654In mOutputEdge;
    private ProcessingRequest mPendingRequest;

    @Override // androidx.camera.core.processing.Node
    @NonNull
    public ProcessingNode.AbstractC0654In transform(@NonNull CaptureNode.Out out) {
        out.getImageEdge().setListener(new Consumer() { // from class: androidx.camera.core.imagecapture.j
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                this.f1076a.matchImageWithRequest((ImageProxy) obj);
            }
        });
        out.getRequestEdge().setListener(new Consumer() { // from class: androidx.camera.core.imagecapture.k
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                this.f1077a.trackIncomingRequest((ProcessingRequest) obj);
            }
        });
        ProcessingNode.AbstractC0654In abstractC0654InM1253of = ProcessingNode.AbstractC0654In.m1253of(out.getFormat());
        this.mOutputEdge = abstractC0654InM1253of;
        return abstractC0654InM1253of;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public void matchImageWithRequest(@NonNull ImageProxy imageProxy) {
        boolean z11;
        Threads.checkMainThread();
        boolean z12 = true;
        if (this.mPendingRequest != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkState(z11);
        Object tag = imageProxy.getImageInfo().getTagBundle().getTag(this.mPendingRequest.getTagBundleKey());
        Objects.requireNonNull(tag);
        if (((Integer) tag).intValue() != this.mPendingRequest.getStageIds().get(0).intValue()) {
            z12 = false;
        }
        Preconditions.checkState(z12);
        this.mOutputEdge.getEdge().accept(ProcessingNode.InputPacket.m1254of(this.mPendingRequest, imageProxy));
        this.mPendingRequest = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public void trackIncomingRequest(@NonNull ProcessingRequest processingRequest) {
        boolean z11;
        Threads.checkMainThread();
        boolean z12 = false;
        if (processingRequest.getStageIds().size() == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkState(z11, "Cannot handle multi-image capture.");
        if (this.mPendingRequest == null) {
            z12 = true;
        }
        Preconditions.checkState(z12, "Already has an existing request.");
        this.mPendingRequest = processingRequest;
    }

    @Override // androidx.camera.core.processing.Node
    public void release() {
    }
}
