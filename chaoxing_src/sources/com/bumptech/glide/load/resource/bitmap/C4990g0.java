package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import p275m3.C6226e;
import p275m3.InterfaceC6227f;
import p351t3.C7252l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4990g0 implements InterfaceC6227f<Uri, Bitmap> {

    /* renamed from: a */
    public final C7252l f14529a;

    /* renamed from: b */
    public final InterfaceC4921e f14530b;

    @Override // p275m3.InterfaceC6227f
    @Nullable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC4956s<Bitmap> mo14685b(@NonNull Uri uri, int i9, int i10, @NonNull C6226e c6226e) {
        InterfaceC4956s<Drawable> interfaceC4956sMo14685b = this.f14529a.mo14685b(uri, i9, i10, c6226e);
        if (interfaceC4956sMo14685b == null) {
            return null;
        }
        return C5014w.m14816a(this.f14530b, interfaceC4956sMo14685b.get(), i9, i10);
    }

    @Override // p275m3.InterfaceC6227f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo14684a(@NonNull Uri uri, @NonNull C6226e c6226e) {
        return "android.resource".equals(uri.getScheme());
    }

    public C4990g0(C7252l c7252l, InterfaceC4921e interfaceC4921e) {
        this.f14529a = c7252l;
        this.f14530b = interfaceC4921e;
    }
}
