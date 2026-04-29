package com.chaoxing.gallery.internal;

import android.annotation.SuppressLint;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import ie.C33960f;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TransferData implements LifecycleObserver {

    /* renamed from: e */
    public static Map<String, TransferData> f23785e = new HashMap();

    /* renamed from: a */
    public LifecycleOwner f23786a;

    /* renamed from: b */
    public String f23787b;

    /* renamed from: c */
    public Object f23788c;

    /* renamed from: d */
    @SuppressLint({"RestrictedApi"})
    public final GenericLifecycleObserver f23789d;

    /* renamed from: c */
    public static TransferData m27837c(LifecycleOwner lifecycleOwner, Object obj) {
        TransferData transferData = new TransferData(lifecycleOwner, obj);
        f23785e.put(transferData.m27841g(), transferData);
        return transferData;
    }

    /* renamed from: e */
    public final void m27839e() {
        LifecycleOwner lifecycleOwner = this.f23786a;
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().removeObserver(this.f23789d);
        }
        this.f23786a = null;
    }

    /* renamed from: f */
    public Object m27840f() {
        return this.f23788c;
    }

    /* renamed from: g */
    public String m27841g() {
        return this.f23787b;
    }

    public TransferData(LifecycleOwner lifecycleOwner, Object obj) {
        GenericLifecycleObserver genericLifecycleObserver = new GenericLifecycleObserver() { // from class: com.chaoxing.gallery.internal.TransferData.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    lifecycleOwner2.getLifecycle().removeObserver(this);
                    TransferData.f23785e.remove(TransferData.this.f23787b);
                }
            }
        };
        this.f23789d = genericLifecycleObserver;
        this.f23787b = UUID.randomUUID().toString();
        if (lifecycleOwner != null && lifecycleOwner.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            this.f23786a = lifecycleOwner;
            this.f23788c = obj;
            lifecycleOwner.getLifecycle().addObserver(genericLifecycleObserver);
        }
    }

    /* renamed from: d */
    public static Object m27838d(String str) {
        TransferData transferDataRemove;
        if (C33960f.m137127c(str) || (transferDataRemove = f23785e.remove(str)) == null) {
            return null;
        }
        transferDataRemove.m27839e();
        return transferDataRemove.m27840f();
    }
}
