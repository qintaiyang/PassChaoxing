package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.data.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC4897d<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.data.d$a */
    public interface a<T> {
        /* renamed from: d */
        void mo14370d(@Nullable T t9);

        /* renamed from: e */
        void mo14371e(@NonNull Exception exc);
    }

    @NonNull
    /* renamed from: a */
    Class<T> mo14358a();

    /* renamed from: b */
    void mo14363b();

    /* renamed from: c */
    void mo14364c(@NonNull Priority priority, @NonNull a<? super T> aVar);

    void cancel();

    @NonNull
    DataSource getDataSource();
}
