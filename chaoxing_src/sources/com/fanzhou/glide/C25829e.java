package com.fanzhou.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.ComponentCallbacks2C5415k;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.manager.InterfaceC5558l;
import com.bumptech.glide.manager.InterfaceC5565s;
import com.bumptech.glide.request.C5576h;
import com.bumptech.glide.request.InterfaceC5575g;
import java.io.File;
import java.net.URL;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.glide.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25829e extends ComponentCallbacks2C5415k {
    @Override // com.bumptech.glide.ComponentCallbacks2C5415k
    @NonNull
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    public synchronized C25829e mo17590r(@NonNull C5576h options) {
        return (C25829e) super.mo17590r(options);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C5415k
    @NonNull
    /* renamed from: t0, reason: merged with bridge method [inline-methods] */
    public synchronized C25829e mo17582U(@NonNull C5576h options) {
        return (C25829e) super.mo17582U(options);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C5415k
    /* renamed from: W */
    public void mo17584W(@NonNull C5576h toSet) {
        if (toSet instanceof C25827c) {
            super.mo17584W(toSet);
        } else {
            super.mo17584W(new C25827c().mo17535b(toSet));
        }
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C5415k
    @NonNull
    @CheckResult
    /* renamed from: d0, reason: merged with bridge method [inline-methods] */
    public <ResourceType> C25828d<ResourceType> mo17591s(@NonNull Class<ResourceType> resourceClass) {
        return new C25828d<>(this.f15775a, this, resourceClass, this.f15776b);
    }

    public C25829e(@NonNull ComponentCallbacks2C5403c glide, @NonNull InterfaceC5558l lifecycle, @NonNull InterfaceC5565s treeNode, @NonNull Context context) {
        super(glide, lifecycle, treeNode, context);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C5415k
    @NonNull
    /* renamed from: b0, reason: merged with bridge method [inline-methods] */
    public C25829e mo17589q(InterfaceC5575g<Object> listener) {
        return (C25829e) super.mo17589q(listener);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C5415k
    @NonNull
    @CheckResult
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public C25828d<Bitmap> mo17592t() {
        return (C25828d) super.mo17592t();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C5415k
    @NonNull
    @CheckResult
    /* renamed from: f0, reason: merged with bridge method [inline-methods] */
    public C25828d<Drawable> mo17593u() {
        return (C25828d) super.mo17593u();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C5415k
    @NonNull
    @CheckResult
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public C25828d<File> mo17594v() {
        return (C25828d) super.mo17594v();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C5415k
    @NonNull
    @CheckResult
    /* renamed from: h0, reason: merged with bridge method [inline-methods] */
    public C25828d<GifDrawable> mo17595w() {
        return (C25828d) super.mo17595w();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C5415k
    @NonNull
    @CheckResult
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public C25828d<File> mo17598z(@Nullable Object o11) {
        return (C25828d) super.mo17598z(o11);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C5415k
    @NonNull
    @CheckResult
    /* renamed from: j0, reason: merged with bridge method [inline-methods] */
    public C25828d<File> mo17562A() {
        return (C25828d) super.mo17562A();
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C5415k, com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: k0, reason: merged with bridge method [inline-methods] */
    public C25828d<Drawable> mo17511m(@Nullable Bitmap bitmap) {
        return (C25828d) super.mo17511m(bitmap);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C5415k, com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public C25828d<Drawable> mo17507d(@Nullable Drawable drawable) {
        return (C25828d) super.mo17507d(drawable);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C5415k, com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public C25828d<Drawable> mo17509k(@Nullable Uri uri) {
        return (C25828d) super.mo17509k(uri);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C5415k, com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public C25828d<Drawable> mo17506c(@Nullable File file) {
        return (C25828d) super.mo17506c(file);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C5415k, com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public C25828d<Drawable> mo17512p(@Nullable @DrawableRes @RawRes Integer id2) {
        return (C25828d) super.mo17512p(id2);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C5415k, com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public C25828d<Drawable> mo17508j(@Nullable Object o11) {
        return (C25828d) super.mo17508j(o11);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C5415k, com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public C25828d<Drawable> load(@Nullable String string) {
        return (C25828d) super.load(string);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C5415k, com.bumptech.glide.InterfaceC5412h
    @CheckResult
    @Deprecated
    /* renamed from: r0, reason: merged with bridge method [inline-methods] */
    public C25828d<Drawable> mo17505a(@Nullable URL url) {
        return (C25828d) super.mo17505a(url);
    }

    @Override // com.bumptech.glide.ComponentCallbacks2C5415k, com.bumptech.glide.InterfaceC5412h
    @NonNull
    @CheckResult
    /* renamed from: s0, reason: merged with bridge method [inline-methods] */
    public C25828d<Drawable> mo17510l(@Nullable byte[] bytes) {
        return (C25828d) super.mo17510l(bytes);
    }
}
