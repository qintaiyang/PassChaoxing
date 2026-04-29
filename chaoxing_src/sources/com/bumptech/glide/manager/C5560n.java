package com.bumptech.glide.manager;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.ComponentCallbacks2C5415k;
import com.bumptech.glide.manager.C5564r;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p058c4.C3116n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.manager.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5560n {

    /* renamed from: a */
    public final Map<Lifecycle, ComponentCallbacks2C5415k> f16374a = new HashMap();

    /* renamed from: b */
    @NonNull
    public final C5564r.b f16375b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.manager.n$a */
    public class a implements InterfaceC5559m {

        /* renamed from: a */
        public final /* synthetic */ Lifecycle f16376a;

        public a(Lifecycle lifecycle) {
            this.f16376a = lifecycle;
        }

        @Override // com.bumptech.glide.manager.InterfaceC5559m
        public void onDestroy() {
            C5560n.this.f16374a.remove(this.f16376a);
        }

        @Override // com.bumptech.glide.manager.InterfaceC5559m
        public void onStart() {
        }

        @Override // com.bumptech.glide.manager.InterfaceC5559m
        public void onStop() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.manager.n$b */
    public final class b implements InterfaceC5565s {

        /* renamed from: a */
        public final FragmentManager f16378a;

        public b(FragmentManager fragmentManager) {
            this.f16378a = fragmentManager;
        }

        @Override // com.bumptech.glide.manager.InterfaceC5565s
        @NonNull
        /* renamed from: a */
        public Set<ComponentCallbacks2C5415k> mo18151a() {
            HashSet hashSet = new HashSet();
            m18161b(this.f16378a, hashSet);
            return hashSet;
        }

        /* renamed from: b */
        public final void m18161b(FragmentManager fragmentManager, Set<ComponentCallbacks2C5415k> set) {
            List<Fragment> fragments = fragmentManager.getFragments();
            int size = fragments.size();
            for (int i11 = 0; i11 < size; i11++) {
                Fragment fragment = fragments.get(i11);
                m18161b(fragment.getChildFragmentManager(), set);
                ComponentCallbacks2C5415k componentCallbacks2C5415kM18159a = C5560n.this.m18159a(fragment.getLifecycle());
                if (componentCallbacks2C5415kM18159a != null) {
                    set.add(componentCallbacks2C5415kM18159a);
                }
            }
        }
    }

    public C5560n(@NonNull C5564r.b bVar) {
        this.f16375b = bVar;
    }

    /* renamed from: a */
    public ComponentCallbacks2C5415k m18159a(Lifecycle lifecycle) {
        C3116n.m5085b();
        return this.f16374a.get(lifecycle);
    }

    /* renamed from: b */
    public ComponentCallbacks2C5415k m18160b(Context context, ComponentCallbacks2C5403c componentCallbacks2C5403c, Lifecycle lifecycle, FragmentManager fragmentManager, boolean z11) {
        C3116n.m5085b();
        ComponentCallbacks2C5415k componentCallbacks2C5415kM18159a = m18159a(lifecycle);
        if (componentCallbacks2C5415kM18159a == null) {
            LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(lifecycle);
            ComponentCallbacks2C5415k componentCallbacks2C5415kMo17347a = this.f16375b.mo17347a(componentCallbacks2C5403c, lifecycleLifecycle, new b(fragmentManager), context);
            this.f16374a.put(lifecycle, componentCallbacks2C5415kMo17347a);
            lifecycleLifecycle.mo18137b(new a(lifecycle));
            if (z11) {
                componentCallbacks2C5415kMo17347a.onStart();
            }
            return componentCallbacks2C5415kMo17347a;
        }
        return componentCallbacks2C5415kM18159a;
    }
}
