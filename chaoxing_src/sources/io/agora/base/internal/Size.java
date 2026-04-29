package io.agora.base.internal;

import com.ksyun.media.player.KSYMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Size {
    public int height;
    public int width;

    public boolean equals(Object obj) {
        if (!(obj instanceof Size)) {
            return false;
        }
        Size size = (Size) obj;
        return this.width == size.width && this.height == size.height;
    }

    public String toString() {
        return this.width + "x" + this.height;
    }

    public Size(int i11, int i12) {
        this.width = i11;
        this.height = i12;
    }

    public int hashCode() {
        return (this.width * KSYMediaPlayer.InterfaceC28223f.f106290b) + 1 + this.height;
    }
}
