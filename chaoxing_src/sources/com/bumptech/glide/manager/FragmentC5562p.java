package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.ComponentCallbacks2C5415k;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: com.bumptech.glide.manager.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FragmentC5562p extends Fragment {

    /* renamed from: g */
    public static final String f16380g = "RMFragment";

    /* renamed from: a */
    public final C5547a f16381a;

    /* renamed from: b */
    public final InterfaceC5565s f16382b;

    /* renamed from: c */
    public final Set<FragmentC5562p> f16383c;

    /* renamed from: d */
    @Nullable
    public ComponentCallbacks2C5415k f16384d;

    /* renamed from: e */
    @Nullable
    public FragmentC5562p f16385e;

    /* renamed from: f */
    @Nullable
    public Fragment f16386f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.manager.p$a */
    public class a implements InterfaceC5565s {
        public a() {
        }

        @Override // com.bumptech.glide.manager.InterfaceC5565s
        @NonNull
        /* renamed from: a */
        public Set<ComponentCallbacks2C5415k> mo18151a() {
            Set<FragmentC5562p> setM18163b = FragmentC5562p.this.m18163b();
            HashSet hashSet = new HashSet(setM18163b.size());
            for (FragmentC5562p fragmentC5562p : setM18163b) {
                if (fragmentC5562p.m18166e() != null) {
                    hashSet.add(fragmentC5562p.m18166e());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + FragmentC5562p.this + C37850f.f139769d;
        }
    }

    public FragmentC5562p() {
        this(new C5547a());
    }

    @SuppressLint({"ValidFragment"})
    @VisibleForTesting
    public FragmentC5562p(@NonNull C5547a c5547a) {
        this.f16382b = new a();
        this.f16383c = new HashSet();
        this.f16381a = c5547a;
    }

    /* renamed from: a */
    public final void m18162a(FragmentC5562p fragmentC5562p) {
        this.f16383c.add(fragmentC5562p);
    }

    @NonNull
    @TargetApi(17)
    /* renamed from: b */
    public Set<FragmentC5562p> m18163b() {
        if (equals(this.f16385e)) {
            return Collections.unmodifiableSet(this.f16383c);
        }
        if (this.f16385e == null) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet();
        for (FragmentC5562p fragmentC5562p : this.f16385e.m18163b()) {
            if (m18168g(fragmentC5562p.getParentFragment())) {
                hashSet.add(fragmentC5562p);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @NonNull
    /* renamed from: c */
    public C5547a m18164c() {
        return this.f16381a;
    }

    @Nullable
    /* renamed from: e */
    public ComponentCallbacks2C5415k m18166e() {
        return this.f16384d;
    }

    @NonNull
    /* renamed from: f */
    public InterfaceC5565s m18167f() {
        return this.f16382b;
    }

    /* renamed from: i */
    public final void m18170i(FragmentC5562p fragmentC5562p) {
        this.f16383c.remove(fragmentC5562p);
    }

    /* renamed from: j */
    public void m18171j(@Nullable Fragment fragment) {
        this.f16386f = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        m18169h(fragment.getActivity());
    }

    /* renamed from: k */
    public void m18172k(@Nullable ComponentCallbacks2C5415k componentCallbacks2C5415k) {
        this.f16384d = componentCallbacks2C5415k;
    }

    /* renamed from: l */
    public final void m18173l() {
        FragmentC5562p fragmentC5562p = this.f16385e;
        if (fragmentC5562p != null) {
            fragmentC5562p.m18170i(this);
            this.f16385e = null;
        }
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m18165d() + C37850f.f139769d;
    }

    @Nullable
    @TargetApi(17)
    /* renamed from: d */
    public final Fragment m18165d() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        return this.f16386f;
    }

    @TargetApi(17)
    /* renamed from: g */
    public final boolean m18168g(@NonNull Fragment fragment) {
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
    public final void m18169h(@NonNull Activity activity) {
        m18173l();
        FragmentC5562p fragmentC5562pM18192q = ComponentCallbacks2C5403c.m17360e(activity).m17381o().m18192q(activity);
        this.f16385e = fragmentC5562pM18192q;
        if (!equals(fragmentC5562pM18192q)) {
            this.f16385e.m18162a(this);
        }
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            m18169h(activity);
        } catch (IllegalStateException e11) {
            if (Log.isLoggable(f16380g, 5)) {
                Log.w(f16380g, "Unable to register fragment with root", e11);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f16381a.m18152c();
        m18173l();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        m18173l();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f16381a.m18153d();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f16381a.m18154e();
    }
}
