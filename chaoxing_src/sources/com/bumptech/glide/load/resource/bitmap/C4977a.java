package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import java.io.IOException;
import p028c4.C2669l;
import p275m3.C6226e;
import p275m3.InterfaceC6227f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4977a<DataType> implements InterfaceC6227f<DataType, BitmapDrawable> {

    /* renamed from: a */
    public final InterfaceC6227f<DataType, Bitmap> f14473a;

    /* renamed from: b */
    public final Resources f14474b;

    public C4977a(Context context, InterfaceC6227f<DataType, Bitmap> interfaceC6227f) {
        this(context.getResources(), interfaceC6227f);
    }

    @Deprecated
    public C4977a(Resources resources, InterfaceC4921e interfaceC4921e, InterfaceC6227f<DataType, Bitmap> interfaceC6227f) {
        this(resources, interfaceC6227f);
    }

    @Override // p275m3.InterfaceC6227f
    /* renamed from: a */
    public boolean mo14684a(@NonNull DataType datatype, @NonNull C6226e c6226e) throws IOException {
        return this.f14473a.mo14684a(datatype, c6226e);
    }

    @Override // p275m3.InterfaceC6227f
    /* renamed from: b */
    public InterfaceC4956s<BitmapDrawable> mo14685b(@NonNull DataType datatype, int i9, int i10, @NonNull C6226e c6226e) throws IOException {
        return C4986e0.m14722c(this.f14474b, this.f14473a.mo14685b(datatype, i9, i10, c6226e));
    }

    public C4977a(@NonNull Resources resources, @NonNull InterfaceC6227f<DataType, Bitmap> interfaceC6227f) {
        this.f14474b = (Resources) C2669l.m2151d(resources);
        this.f14473a = (InterfaceC6227f) C2669l.m2151d(interfaceC6227f);
    }
}
