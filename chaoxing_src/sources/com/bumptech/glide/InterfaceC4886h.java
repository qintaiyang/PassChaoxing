package com.bumptech.glide;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import java.io.File;
import java.net.URL;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC4886h<T> {
    @CheckResult
    @Deprecated
    /* renamed from: a */
    T mo14235a(@Nullable URL url);

    @NonNull
    @CheckResult
    /* renamed from: c */
    T mo14236c(@Nullable File file);

    @NonNull
    @CheckResult
    /* renamed from: d */
    T mo14237d(@Nullable Drawable drawable);

    @NonNull
    @CheckResult
    /* renamed from: j */
    T mo14238j(@Nullable Object obj);

    @NonNull
    @CheckResult
    /* renamed from: k */
    T mo14239k(@Nullable Uri uri);

    @NonNull
    @CheckResult
    /* renamed from: l */
    T mo14240l(@Nullable byte[] bArr);

    @NonNull
    @CheckResult
    T load(@Nullable String str);

    @NonNull
    @CheckResult
    /* renamed from: m */
    T mo14241m(@Nullable Bitmap bitmap);

    @NonNull
    @CheckResult
    /* renamed from: p */
    T mo14242p(@Nullable @DrawableRes @RawRes Integer num);
}
