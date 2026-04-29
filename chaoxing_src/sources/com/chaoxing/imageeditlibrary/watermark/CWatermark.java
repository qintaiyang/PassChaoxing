package com.chaoxing.imageeditlibrary.watermark;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkParams;
import com.chaoxing.imageeditlibrary.watermark.p214ui.WatermarkSelectActivity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CWatermark {

    /* renamed from: c */
    public static volatile CWatermark f24376c;

    /* renamed from: a */
    public InterfaceC7576a f24377a;

    /* renamed from: b */
    public InterfaceC7577b f24378b;

    /* renamed from: b */
    public static CWatermark m28403b() {
        if (f24376c == null) {
            synchronized (CWatermark.class) {
                try {
                    if (f24376c == null) {
                        f24376c = new CWatermark();
                    }
                } finally {
                }
            }
        }
        return f24376c;
    }

    /* renamed from: c */
    public InterfaceC7576a m28404c() {
        return this.f24377a;
    }

    /* renamed from: d */
    public void m28405d() {
        InterfaceC7577b interfaceC7577b = this.f24378b;
        if (interfaceC7577b != null) {
            interfaceC7577b.mo28413a();
        }
    }

    /* renamed from: e */
    public void m28406e(InterfaceC7576a interfaceC7576a) {
        this.f24377a = interfaceC7576a;
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: f */
    public void m28407f(Activity activity, LifecycleOwner lifecycleOwner, WatermarkParams watermarkParams, InterfaceC7577b interfaceC7577b) {
        if (activity == null || activity.isFinishing() || lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        lifecycleOwner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.imageeditlibrary.watermark.CWatermark.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    lifecycleOwner2.getLifecycle().removeObserver(this);
                    CWatermark.this.f24378b = null;
                }
            }
        });
        this.f24378b = interfaceC7577b;
        Intent intent = new Intent(activity, (Class<?>) WatermarkSelectActivity.class);
        intent.putExtra("params", watermarkParams);
        activity.startActivity(intent);
    }
}
