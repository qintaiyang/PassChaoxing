package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.bumptech.glide.ComponentCallbacks2C4889k;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: com.bumptech.glide.manager.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FragmentC5036p extends Fragment {

    /* renamed from: g */
    public static final String f14653g = "RMFragment";

    /* renamed from: a */
    public final C5021a f14654a;

    /* renamed from: b */
    public final InterfaceC5039s f14655b;

    /* renamed from: c */
    public final Set<FragmentC5036p> f14656c;

    /* renamed from: d */
    @Nullable
    public ComponentCallbacks2C4889k f14657d;

    /* renamed from: e */
    @Nullable
    public FragmentC5036p f14658e;

    /* renamed from: f */
    @Nullable
    public Fragment f14659f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.manager.p$a */
    public class a implements InterfaceC5039s {
        public a() {
        }

        @Override // com.bumptech.glide.manager.InterfaceC5039s
        @NonNull
        /* renamed from: a */
        public Set<ComponentCallbacks2C4889k> mo14881a() {
            Set<FragmentC5036p> setM14893b = FragmentC5036p.this.m14893b();
            HashSet hashSet = new HashSet(setM14893b.size());
            for (FragmentC5036p fragmentC5036p : setM14893b) {
                if (fragmentC5036p.m14896e() != null) {
                    hashSet.add(fragmentC5036p.m14896e());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + FragmentC5036p.this + C6273f.f19310d;
        }
    }

    public FragmentC5036p() {
        this(new C5021a());
    }

    @SuppressLint({"ValidFragment"})
    @VisibleForTesting
    public FragmentC5036p(@NonNull C5021a c5021a) {
        this.f14655b = new a();
        this.f14656c = new HashSet();
        this.f14654a = c5021a;
    }

    /* renamed from: a */
    public final void m14892a(FragmentC5036p fragmentC5036p) {
        this.f14656c.add(fragmentC5036p);
    }

    @NonNull
    @TargetApi(17)
    /* renamed from: b */
    public Set<FragmentC5036p> m14893b() {
        if (equals(this.f14658e)) {
            return Collections.unmodifiableSet(this.f14656c);
        }
        if (this.f14658e == null) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet();
        for (FragmentC5036p fragmentC5036p : this.f14658e.m14893b()) {
            if (m14898g(fragmentC5036p.getParentFragment())) {
                hashSet.add(fragmentC5036p);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @NonNull
    /* renamed from: c */
    public C5021a m14894c() {
        return this.f14654a;
    }

    @Nullable
    /* renamed from: e */
    public ComponentCallbacks2C4889k m14896e() {
        return this.f14657d;
    }

    @NonNull
    /* renamed from: f */
    public InterfaceC5039s m14897f() {
        return this.f14655b;
    }

    /* renamed from: i */
    public final void m14900i(FragmentC5036p fragmentC5036p) {
        this.f14656c.remove(fragmentC5036p);
    }

    /* renamed from: j */
    public void m14901j(@Nullable Fragment fragment) {
        this.f14659f = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        m14899h(fragment.getActivity());
    }

    /* renamed from: k */
    public void m14902k(@Nullable ComponentCallbacks2C4889k componentCallbacks2C4889k) {
        this.f14657d = componentCallbacks2C4889k;
    }

    /* renamed from: l */
    public final void m14903l() {
        FragmentC5036p fragmentC5036p = this.f14658e;
        if (fragmentC5036p != null) {
            fragmentC5036p.m14900i(this);
            this.f14658e = null;
        }
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m14895d() + C6273f.f19310d;
    }

    @Nullable
    @TargetApi(17)
    /* renamed from: d */
    public final Fragment m14895d() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        return this.f14659f;
    }

    @TargetApi(17)
    /* renamed from: g */
    public final boolean m14898g(@NonNull Fragment fragment) {
        Fragment parentFragment = getParentFragment();
        while (true) {
            Fragment parentFragment2 = fragment.getParentFragment();
            if (parentFragment2 != null) {
                if (parentFragment2.equals(parentFragment)) {
                    return true;
                }
                fragment = fragment.getParentFragment();
            } else {
                return false;
            }
        }
    }

    /* renamed from: h */
    public final void m14899h(@NonNull Activity activity) {
        m14903l();
        FragmentC5036p fragmentC5036pM14922q = ComponentCallbacks2C4877c.m14090e(activity).m14111o().m14922q(activity);
        this.f14658e = fragmentC5036pM14922q;
        if (!equals(fragmentC5036pM14922q)) {
            this.f14658e.m14892a(this);
        }
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            m14899h(activity);
        } catch (IllegalStateException e10) {
            if (Log.isLoggable(f14653g, 5)) {
                Log.w(f14653g, "Unable to register fragment with root", e10);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f14654a.m14882c();
        m14903l();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        m14903l();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f14654a.m14883d();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f14654a.m14884e();
    }
}
