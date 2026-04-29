package com.chaoxing.android.util;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.Collection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6513c {
    /* renamed from: a */
    public static /* synthetic */ void m23590a(Collection collection, Object obj, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            collection.remove(obj);
        }
    }

    /* renamed from: b */
    public static <T> void m23591b(@NonNull LifecycleOwner owner, @NonNull final Collection<T> collection, @NonNull final T item) {
        if (owner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.INITIALIZED)) {
            collection.add(item);
            owner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.chaoxing.android.util.b
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    C6513c.m23590a(collection, item, lifecycleOwner, event);
                }
            });
        }
    }
}
