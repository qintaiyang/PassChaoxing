package com.chaoxing.gallery;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbsEditHandler {

    /* renamed from: a */
    public InterfaceC7435a f23586a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.AbsEditHandler$a */
    public interface InterfaceC7435a {
        /* renamed from: a */
        void mo27588a(Uri uri);
    }

    /* renamed from: c */
    public abstract boolean mo27585c(int i11, int i12, Intent intent);

    /* renamed from: e */
    public abstract void mo27587e(Activity activity, Uri uri);

    /* renamed from: b */
    public void m27584b(Uri uri) {
        InterfaceC7435a interfaceC7435a = this.f23586a;
        if (interfaceC7435a != null) {
            interfaceC7435a.mo27588a(uri);
        }
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: d */
    public void m27586d(LifecycleOwner lifecycleOwner, InterfaceC7435a interfaceC7435a) {
        if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        lifecycleOwner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.gallery.AbsEditHandler.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    lifecycleOwner2.getLifecycle().removeObserver(this);
                    AbsEditHandler.this.f23586a = null;
                }
            }
        });
        this.f23586a = interfaceC7435a;
    }
}
