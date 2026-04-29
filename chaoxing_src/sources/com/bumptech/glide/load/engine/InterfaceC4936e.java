package com.bumptech.glide.load.engine;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC4897d;
import p275m3.InterfaceC6223b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC4936e {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.e$a */
    public interface a {
        void onDataFetcherFailed(InterfaceC6223b interfaceC6223b, Exception exc, InterfaceC4897d<?> interfaceC4897d, DataSource dataSource);

        void onDataFetcherReady(InterfaceC6223b interfaceC6223b, @Nullable Object obj, InterfaceC4897d<?> interfaceC4897d, DataSource dataSource, InterfaceC6223b interfaceC6223b2);

        void reschedule();
    }

    /* renamed from: a */
    boolean mo14419a();

    void cancel();
}
