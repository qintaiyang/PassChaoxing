package com.bumptech.glide.load.engine;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC5423d;
import p758m3.InterfaceC37612b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC5462e {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.e$a */
    public interface a {
        void onDataFetcherFailed(InterfaceC37612b interfaceC37612b, Exception exc, InterfaceC5423d<?> interfaceC5423d, DataSource dataSource);

        void onDataFetcherReady(InterfaceC37612b interfaceC37612b, @Nullable Object obj, InterfaceC5423d<?> interfaceC5423d, DataSource dataSource, InterfaceC37612b interfaceC37612b2);

        void reschedule();
    }

    /* renamed from: a */
    boolean mo17689a();

    void cancel();
}
