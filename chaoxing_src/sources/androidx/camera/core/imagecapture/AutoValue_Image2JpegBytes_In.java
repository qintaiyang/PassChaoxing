package androidx.camera.core.imagecapture;

import androidx.camera.core.ImageProxy;
import androidx.camera.core.imagecapture.Image2JpegBytes;
import androidx.camera.core.processing.Packet;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class AutoValue_Image2JpegBytes_In extends Image2JpegBytes.AbstractC0652In {
    private final int jpegQuality;
    private final Packet<ImageProxy> packet;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Image2JpegBytes.AbstractC0652In) {
            Image2JpegBytes.AbstractC0652In abstractC0652In = (Image2JpegBytes.AbstractC0652In) obj;
            if (this.packet.equals(abstractC0652In.getPacket()) && this.jpegQuality == abstractC0652In.getJpegQuality()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.imagecapture.Image2JpegBytes.AbstractC0652In
    public int getJpegQuality() {
        return this.jpegQuality;
    }

    @Override // androidx.camera.core.imagecapture.Image2JpegBytes.AbstractC0652In
    public Packet<ImageProxy> getPacket() {
        return this.packet;
    }

    public int hashCode() {
        return ((this.packet.hashCode() ^ 1000003) * 1000003) ^ this.jpegQuality;
    }

    public String toString() {
        return "In{packet=" + this.packet + ", jpegQuality=" + this.jpegQuality + C37850f.f139769d;
    }

    public AutoValue_Image2JpegBytes_In(Packet<ImageProxy> packet, int i11) {
        if (packet != null) {
            this.packet = packet;
            this.jpegQuality = i11;
            return;
        }
        throw new NullPointerException("Null packet");
    }
}
