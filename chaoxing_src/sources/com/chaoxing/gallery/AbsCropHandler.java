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
public abstract class AbsCropHandler {

    /* renamed from: a */
    public InterfaceC7433a f23584a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.AbsCropHandler$a */
    public interface InterfaceC7433a {
        /* renamed from: a */
        void mo27582a(Uri uri);
    }

    /* renamed from: c */
    public abstract boolean mo27579c(int i11, int i12, Intent intent);

    /* renamed from: e */
    public abstract void mo27581e(Activity activity, Uri uri, CropConfig cropConfig);

    /* renamed from: b */
    public void m27578b(Uri uri) {
        InterfaceC7433a interfaceC7433a = this.f23584a;
        if (interfaceC7433a != null) {
            interfaceC7433a.mo27582a(uri);
        }
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: d */
    public void m27580d(LifecycleOwner lifecycleOwner, InterfaceC7433a interfaceC7433a) {
        if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        lifecycleOwner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.gallery.AbsCropHandler.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    lifecycleOwner2.getLifecycle().removeObserver(this);
                    AbsCropHandler.this.f23584a = null;
                }
            }
        });
        this.f23584a = interfaceC7433a;
    }
}
