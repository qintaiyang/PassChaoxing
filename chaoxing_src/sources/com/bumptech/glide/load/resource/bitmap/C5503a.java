package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import java.io.IOException;
import p058c4.C3114l;
import p758m3.C37615e;
import p758m3.InterfaceC37616f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5503a<DataType> implements InterfaceC37616f<DataType, BitmapDrawable> {

    /* renamed from: a */
    public final InterfaceC37616f<DataType, Bitmap> f16200a;

    /* renamed from: b */
    public final Resources f16201b;

    public C5503a(Context context, InterfaceC37616f<DataType, Bitmap> interfaceC37616f) {
        this(context.getResources(), interfaceC37616f);
    }

    @Deprecated
    public C5503a(Resources resources, InterfaceC5447e interfaceC5447e, InterfaceC37616f<DataType, Bitmap> interfaceC37616f) {
        this(resources, interfaceC37616f);
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: a */
    public boolean mo17954a(@NonNull DataType datatype, @NonNull C37615e c37615e) throws IOException {
        return this.f16200a.mo17954a(datatype, c37615e);
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: b */
    public InterfaceC5482s<BitmapDrawable> mo17955b(@NonNull DataType datatype, int i11, int i12, @NonNull C37615e c37615e) throws IOException {
        return C5512e0.m17992c(this.f16201b, this.f16200a.mo17955b(datatype, i11, i12, c37615e));
    }

    public C5503a(@NonNull Resources resources, @NonNull InterfaceC37616f<DataType, Bitmap> interfaceC37616f) {
        this.f16201b = (Resources) C3114l.m5082d(resources);
        this.f16200a = (InterfaceC37616f) C3114l.m5082d(interfaceC37616f);
    }
}
