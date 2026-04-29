package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import p758m3.C37615e;
import p758m3.InterfaceC37616f;
import p955t3.C40154l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5516g0 implements InterfaceC37616f<Uri, Bitmap> {

    /* renamed from: a */
    public final C40154l f16256a;

    /* renamed from: b */
    public final InterfaceC5447e f16257b;

    @Override // p758m3.InterfaceC37616f
    @Nullable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC5482s<Bitmap> mo17955b(@NonNull Uri uri, int i11, int i12, @NonNull C37615e c37615e) {
        InterfaceC5482s<Drawable> interfaceC5482sMo17955b = this.f16256a.mo17955b(uri, i11, i12, c37615e);
        if (interfaceC5482sMo17955b == null) {
            return null;
        }
        return C5540w.m18086a(this.f16257b, interfaceC5482sMo17955b.get(), i11, i12);
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo17954a(@NonNull Uri uri, @NonNull C37615e c37615e) {
        return "android.resource".equals(uri.getScheme());
    }

    public C5516g0(C40154l c40154l, InterfaceC5447e interfaceC5447e) {
        this.f16256a = c40154l;
        this.f16257b = interfaceC5447e;
    }
}
