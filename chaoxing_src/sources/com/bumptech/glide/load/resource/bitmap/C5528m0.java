package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: com.bumptech.glide.load.resource.bitmap.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5528m0 extends VideoDecoder<ParcelFileDescriptor> {
    public C5528m0(Context context) {
        this(ComponentCallbacks2C5403c.m17360e(context).m17376h());
    }

    public C5528m0(InterfaceC5447e interfaceC5447e) {
        super(interfaceC5447e, new VideoDecoder.C5502g());
    }
}
