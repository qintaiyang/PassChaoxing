package androidx.camera.core.processing;

import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.camera.core.processing.SurfaceProcessorNode;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class AutoValue_SurfaceProcessorNode_OutConfig extends SurfaceProcessorNode.OutConfig {
    private final Rect cropRect;
    private final Size size;
    private final int targets;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SurfaceProcessorNode.OutConfig) {
            SurfaceProcessorNode.OutConfig outConfig = (SurfaceProcessorNode.OutConfig) obj;
            if (this.targets == outConfig.getTargets() && this.cropRect.equals(outConfig.getCropRect()) && this.size.equals(outConfig.getSize())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.processing.SurfaceProcessorNode.OutConfig
    @NonNull
    public Rect getCropRect() {
        return this.cropRect;
    }

    @Override // androidx.camera.core.processing.SurfaceProcessorNode.OutConfig
    @NonNull
    public Size getSize() {
        return this.size;
    }

    @Override // androidx.camera.core.processing.SurfaceProcessorNode.OutConfig
    public int getTargets() {
        return this.targets;
    }

    public int hashCode() {
        return ((((this.targets ^ 1000003) * 1000003) ^ this.cropRect.hashCode()) * 1000003) ^ this.size.hashCode();
    }

    public String toString() {
        return "OutConfig{targets=" + this.targets + ", cropRect=" + this.cropRect + ", size=" + this.size + C37850f.f139769d;
    }

    public AutoValue_SurfaceProcessorNode_OutConfig(int i11, Rect rect, Size size) {
        this.targets = i11;
        if (rect != null) {
            this.cropRect = rect;
            if (size != null) {
                this.size = size;
                return;
            }
            throw new NullPointerException("Null size");
        }
        throw new NullPointerException("Null cropRect");
    }
}
