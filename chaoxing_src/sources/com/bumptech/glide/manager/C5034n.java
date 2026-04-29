package com.bumptech.glide.manager;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.bumptech.glide.ComponentCallbacks2C4889k;
import com.bumptech.glide.manager.C5038r;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p028c4.C2671n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.manager.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5034n {

    /* renamed from: a */
    public final Map<Lifecycle, ComponentCallbacks2C4889k> f14647a = new HashMap();

    /* renamed from: b */
    @NonNull
    public final C5038r.b f14648b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.manager.n$a */
    public class a implements InterfaceC5033m {

        /* renamed from: a */
        public final /* synthetic */ Lifecycle f14649a;

        public a(Lifecycle lifecycle) {
            this.f14649a = lifecycle;
        }

        @Override // com.bumptech.glide.manager.InterfaceC5033m
        public void onDestroy() {
            C5034n.this.f14647a.remove(this.f14649a);
        }

        @Override // com.bumptech.glide.manager.InterfaceC5033m
        public void onStart() {
        }

        @Override // com.bumptech.glide.manager.InterfaceC5033m
        public void onStop() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.manager.n$b */
    public final class b implements InterfaceC5039s {

        /* renamed from: a */
        public final FragmentManager f14651a;

        public b(FragmentManager fragmentManager) {
            this.f14651a = fragmentManager;
        }

        @Override // com.bumptech.glide.manager.InterfaceC5039s
        @NonNull
        /* renamed from: a */
        public Set<ComponentCallbacks2C4889k> mo14881a() {
            HashSet hashSet = new HashSet();
            m14891b(this.f14651a, hashSet);
            return hashSet;
        }

        /* renamed from: b */
        public final void m14891b(FragmentManager fragmentManager, Set<ComponentCallbacks2C4889k> set) {
            List<Fragment> fragments = fragmentManager.getFragments();
            int size = fragments.size();
            for (int i9 = 0; i9 < size; i9++) {
                Fragment fragment = fragments.get(i9);
                m14891b(fragment.getChildFragmentManager(), set);
                ComponentCallbacks2C4889k componentCallbacks2C4889kM14889a = C5034n.this.m14889a(fragment.getLifecycle());
                if (componentCallbacks2C4889kM14889a != null) {
                    set.add(componentCallbacks2C4889kM14889a);
                }
            }
        }
    }

    public C5034n(@NonNull C5038r.b bVar) {
        this.f14648b = bVar;
    }

    /* renamed from: a */
    public ComponentCallbacks2C4889k m14889a(Lifecycle lifecycle) {
        C2671n.m2154b();
        return this.f14647a.get(lifecycle);
    }

    /* renamed from: b */
    public ComponentCallbacks2C4889k m14890b(Context context, ComponentCallbacks2C4877c componentCallbacks2C4877c, Lifecycle lifecycle, FragmentManager fragmentManager, boolean z9) {
        C2671n.m2154b();
        ComponentCallbacks2C4889k componentCallbacks2C4889kM14889a = m14889a(lifecycle);
        if (componentCallbacks2C4889kM14889a == null) {
            LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(lifecycle);
            ComponentCallbacks2C4889k componentCallbacks2C4889kMo14077a = this.f14648b.mo14077a(componentCallbacks2C4877c, lifecycleLifecycle, new b(fragmentManager), context);
            this.f14647a.put(lifecycle, componentCallbacks2C4889kMo14077a);
            lifecycleLifecycle.mo14867b(new a(lifecycle));
            if (z9) {
                componentCallbacks2C4889kMo14077a.onStart();
            }
            return componentCallbacks2C4889kMo14077a;
        }
        return componentCallbacks2C4889kM14889a;
    }
}
