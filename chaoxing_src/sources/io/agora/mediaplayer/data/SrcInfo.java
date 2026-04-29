package io.agora.mediaplayer.data;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SrcInfo {
    private int bitrateInKbps;
    private String name;

    public SrcInfo() {
    }

    @CalledByNative
    public SrcInfo(int bitrateInKbps, String name) {
        this.bitrateInKbps = bitrateInKbps;
        this.name = name;
    }

    @CalledByNative
    public int getBitrateInKbps() {
        return this.bitrateInKbps;
    }

    @CalledByNative
    public String getName() {
        return this.name;
    }

    public void setBitrateInKbps(int bitrateInKbps) {
        this.bitrateInKbps = bitrateInKbps;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String toString() {
        return "SrcInfo{bitrateInKbps=" + this.bitrateInKbps + ", name=" + this.name + '}';
    }
}
