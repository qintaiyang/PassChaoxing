package androidx.camera.core.imagecapture;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.camera.core.imagecapture.CaptureNode;
import androidx.camera.core.processing.Edge;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class AutoValue_CaptureNode_In extends CaptureNode.AbstractC0651In {
    private final int format;
    private final Edge<ProcessingRequest> requestEdge;
    private final Size size;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CaptureNode.AbstractC0651In) {
            CaptureNode.AbstractC0651In abstractC0651In = (CaptureNode.AbstractC0651In) obj;
            if (this.size.equals(abstractC0651In.getSize()) && this.format == abstractC0651In.getFormat() && this.requestEdge.equals(abstractC0651In.getRequestEdge())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.imagecapture.CaptureNode.AbstractC0651In
    public int getFormat() {
        return this.format;
    }

    @Override // androidx.camera.core.imagecapture.CaptureNode.AbstractC0651In
    @NonNull
    public Edge<ProcessingRequest> getRequestEdge() {
        return this.requestEdge;
    }

    @Override // androidx.camera.core.imagecapture.CaptureNode.AbstractC0651In
    public Size getSize() {
        return this.size;
    }

    public int hashCode() {
        return ((((this.size.hashCode() ^ 1000003) * 1000003) ^ this.format) * 1000003) ^ this.requestEdge.hashCode();
    }

    public String toString() {
        return "In{size=" + this.size + ", format=" + this.format + ", requestEdge=" + this.requestEdge + C37850f.f139769d;
    }

    public AutoValue_CaptureNode_In(Size size, int i11, Edge<ProcessingRequest> edge) {
        if (size != null) {
            this.size = size;
            this.format = i11;
            if (edge != null) {
                this.requestEdge = edge;
                return;
            }
            throw new NullPointerException("Null requestEdge");
        }
        throw new NullPointerException("Null size");
    }
}
