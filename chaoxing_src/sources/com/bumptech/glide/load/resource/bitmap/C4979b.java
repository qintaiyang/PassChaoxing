package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import java.io.File;
import p275m3.C6226e;
import p275m3.InterfaceC6228g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4979b implements InterfaceC6228g<BitmapDrawable> {

    /* renamed from: a */
    public final InterfaceC4921e f14481a;

    /* renamed from: b */
    public final InterfaceC6228g<Bitmap> f14482b;

    @Override // p275m3.InterfaceC6228g
    @NonNull
    /* renamed from: b */
    public EncodeStrategy mo14696b(@NonNull C6226e c6226e) {
        return this.f14482b.mo14696b(c6226e);
    }

    @Override // p275m3.InterfaceC6222a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo14695a(@NonNull InterfaceC4956s<BitmapDrawable> interfaceC4956s, @NonNull File file, @NonNull C6226e c6226e) {
        return this.f14482b.mo14695a(new C4991h(interfaceC4956s.get().getBitmap(), this.f14481a), file, c6226e);
    }

    public C4979b(InterfaceC4921e interfaceC4921e, InterfaceC6228g<Bitmap> interfaceC6228g) {
        this.f14481a = interfaceC4921e;
        this.f14482b = interfaceC6228g;
    }
}
