package com.bumptech.glide.manager;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.manager.InterfaceC5549c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.manager.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5552f implements InterfaceC5550d {

    /* renamed from: a */
    public static final String f16372a = "ConnectivityMonitor";

    /* renamed from: b */
    public static final String f16373b = "android.permission.ACCESS_NETWORK_STATE";

    @Override // com.bumptech.glide.manager.InterfaceC5550d
    @NonNull
    /* renamed from: a */
    public InterfaceC5549c mo18155a(@NonNull Context context, @NonNull InterfaceC5549c.a aVar) {
        boolean z11 = ContextCompat.checkSelfPermission(context, f16373b) == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z11 ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        return z11 ? new C5551e(context, aVar) : new C5561o();
    }
}
