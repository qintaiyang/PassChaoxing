package com.huawei.hms.scankit;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ProviderRemoteView extends LinearLayout {
    public ProviderRemoteView(Context context, boolean z11, boolean z12) {
        super(context);
        m110840a(z11, z12);
    }

    /* renamed from: a */
    private void m110840a(boolean z11, boolean z12) {
        if (z11) {
            LayoutInflater.from(getContext()).inflate(C27555R.layout.scankit_zxl_capture_customed, this);
        } else if (z12) {
            LayoutInflater.from(getContext()).inflate(C27555R.layout.scankit_zxl_capture, this);
        } else {
            LayoutInflater.from(getContext()).inflate(C27555R.layout.scankit_zxl_capture_new, this);
        }
    }

    public ProviderRemoteView(Context context, boolean z11) {
        this(context, z11, true);
    }
}
