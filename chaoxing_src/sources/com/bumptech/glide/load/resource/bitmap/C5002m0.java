package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: com.bumptech.glide.load.resource.bitmap.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5002m0 extends VideoDecoder<ParcelFileDescriptor> {
    public C5002m0(Context context) {
        this(ComponentCallbacks2C4877c.m14090e(context).m14106h());
    }

    public C5002m0(InterfaceC4921e interfaceC4921e) {
        super(interfaceC4921e, new VideoDecoder.C4976g());
    }
}
