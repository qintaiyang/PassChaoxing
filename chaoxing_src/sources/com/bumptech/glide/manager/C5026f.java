package com.bumptech.glide.manager;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.manager.InterfaceC5023c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.manager.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5026f implements InterfaceC5024d {

    /* renamed from: a */
    public static final String f14645a = "ConnectivityMonitor";

    /* renamed from: b */
    public static final String f14646b = "android.permission.ACCESS_NETWORK_STATE";

    @Override // com.bumptech.glide.manager.InterfaceC5024d
    @NonNull
    /* renamed from: a */
    public InterfaceC5023c mo14885a(@NonNull Context context, @NonNull InterfaceC5023c.a aVar) {
        boolean z9 = ContextCompat.checkSelfPermission(context, f14646b) == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z9 ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        return z9 ? new C5025e(context, aVar) : new C5035o();
    }
}
