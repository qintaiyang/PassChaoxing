package androidx.camera.core.imagecapture;

import androidx.camera.core.imagecapture.ProcessingNode;
import androidx.camera.core.processing.Edge;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class AutoValue_ProcessingNode_In extends ProcessingNode.AbstractC0654In {
    private final Edge<ProcessingNode.InputPacket> edge;
    private final int format;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ProcessingNode.AbstractC0654In) {
            ProcessingNode.AbstractC0654In abstractC0654In = (ProcessingNode.AbstractC0654In) obj;
            if (this.edge.equals(abstractC0654In.getEdge()) && this.format == abstractC0654In.getFormat()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.imagecapture.ProcessingNode.AbstractC0654In
    public Edge<ProcessingNode.InputPacket> getEdge() {
        return this.edge;
    }

    @Override // androidx.camera.core.imagecapture.ProcessingNode.AbstractC0654In
    public int getFormat() {
        return this.format;
    }

    public int hashCode() {
        return ((this.edge.hashCode() ^ 1000003) * 1000003) ^ this.format;
    }

    public String toString() {
        return "In{edge=" + this.edge + ", format=" + this.format + C37850f.f139769d;
    }

    public AutoValue_ProcessingNode_In(Edge<ProcessingNode.InputPacket> edge, int i11) {
        if (edge != null) {
            this.edge = edge;
            this.format = i11;
            return;
        }
        throw new NullPointerException("Null edge");
    }
}
