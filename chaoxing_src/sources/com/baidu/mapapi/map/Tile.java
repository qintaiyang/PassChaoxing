package com.baidu.mapapi.map;

import android.os.Bundle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Tile {
    public final byte[] data;
    public final int height;
    public final int width;

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("image_width", this.width);
        bundle.putInt("image_height", this.height);
        bundle.putByteArray("image_data", this.data);
        return bundle;
    }

    public Tile(int i11, int i12, byte[] bArr) {
        this.width = i11;
        this.height = i12;
        this.data = bArr;
    }
}
