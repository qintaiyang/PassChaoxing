package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.ComponentCallbacks2C5415k;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SupportRequestManagerFragment extends Fragment {

    /* renamed from: j */
    public static final String f16359j = "SupportRMFragment";

    /* renamed from: d */
    public final C5547a f16360d;

    /* renamed from: e */
    public final InterfaceC5565s f16361e;

    /* renamed from: f */
    public final Set<SupportRequestManagerFragment> f16362f;

    /* renamed from: g */
    @Nullable
    public SupportRequestManagerFragment f16363g;

    /* renamed from: h */
    @Nullable
    public ComponentCallbacks2C5415k f16364h;

    /* renamed from: i */
    @Nullable
    public Fragment f16365i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.manager.SupportRequestManagerFragment$a */
    public class C5546a implements InterfaceC5565s {
        public C5546a() {
        }

        @Override // com.bumptech.glide.manager.InterfaceC5565s
        @NonNull
        /* renamed from: a */
        public Set<ComponentCallbacks2C5415k> mo18151a() {
            Set<SupportRequestManagerFragment> setM18140j9 = SupportRequestManagerFragment.this.m18140j9();
            HashSet hashSet = new HashSet(setM18140j9.size());
            for (SupportRequestManagerFragment supportRequestManagerFragment : setM18140j9) {
                if (supportRequestManagerFragment.m18143m9() != null) {
                    hashSet.add(supportRequestManagerFragment.m18143m9());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + SupportRequestManagerFragment.this + C37850f.f139769d;
        }
    }

    public SupportRequestManagerFragment() {
        this(new C5547a());
    }

    @SuppressLint({"ValidFragment"})
    @VisibleForTesting
    public SupportRequestManagerFragment(@NonNull C5547a c5547a) {
        this.f16361e = new C5546a();
        this.f16362f = new HashSet();
        this.f16360d = c5547a;
    }

    /* renamed from: i9 */
    public final void m18139i9(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.f16362f.add(supportRequestManagerFragment);
    }

    @NonNull
    /* renamed from: j9 */
    public Set<SupportRequestManagerFragment> m18140j9() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f16363g;
        if (supportRequestManagerFragment == null) {
            return Collections.EMPTY_SET;
        }
        if (equals(supportRequestManagerFragment)) {
            return Collections.unmodifiableSet(this.f16362f);
        }
        HashSet hashSet = new HashSet();
        for (SupportRequestManagerFragment supportRequestManagerFragment2 : this.f16363g.m18140j9()) {
            if (m18145p9(supportRequestManagerFragment2.m18142l9())) {
                hashSet.add(supportRequestManagerFragment2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @NonNull
    /* renamed from: k9 */
    public C5547a m18141k9() {
        return this.f16360d;
    }

    @Nullable
    /* renamed from: m9 */
    public ComponentCallbacks2C5415k m18143m9() {
        return this.f16364h;
    }

    @NonNull
    /* renamed from: n9 */
    public InterfaceC5565s m18144n9() {
        return this.f16361e;
    }

    /* renamed from: r9 */
    public final void m18147r9(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.f16362f.remove(supportRequestManagerFragment);
    }

    /* renamed from: s9 */
    public void m18148s9(@Nullable Fragment fragment) {
        FragmentManager fragmentManagerM18138o9;
        this.f16365i = fragment;
        if (fragment == null || fragment.getContext() == null || (fragmentManagerM18138o9 = m18138o9(fragment)) == null) {
            return;
        }
        m18146q9(fragment.getContext(), fragmentManagerM18138o9);
    }

    /* renamed from: t9 */
    public void m18149t9(@Nullable ComponentCallbacks2C5415k componentCallbacks2C5415k) {
        this.f16364h = componentCallbacks2C5415k;
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + m18142l9() + C37850f.f139769d;
    }

    /* renamed from: u9 */
    public final void m18150u9() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f16363g;
        if (supportRequestManagerFragment != null) {
            supportRequestManagerFragment.m18147r9(this);
            this.f16363g = null;
        }
    }

    @Nullable
    /* renamed from: o9 */
    public static FragmentManager m18138o9(@NonNull Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    @Nullable
    /* renamed from: l9 */
    public final Fragment m18142l9() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        return this.f16365i;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentManager fragmentManagerM18138o9 = m18138o9(this);
        if (fragmentManagerM18138o9 == null) {
            if (Log.isLoggable(f16359j, 5)) {
                Log.w(f16359j, "Unable to register fragment with root, ancestor detached");
            }
        } else {
            try {
                m18146q9(getContext(), fragmentManagerM18138o9);
            } catch (IllegalStateException e11) {
                if (Log.isLoggable(f16359j, 5)) {
                    Log.w(f16359j, "Unable to register fragment with root", e11);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f16360d.m18152c();
        m18150u9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f16365i = null;
        m18150u9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f16360d.m18153d();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f16360d.m18154e();
    }

    /* renamed from: p9 */
    public final boolean m18145p9(@NonNull Fragment fragment) {
        Fragment fragmentM18142l9 = m18142l9();
        while (true) {
            Fragment parentFragment = fragment.getParentFragment();
            if (parentFragment != null) {
                if (parentFragment.equals(fragmentM18142l9)) {
                    return true;
                }
                fragment = fragment.getParentFragment();
            } else {
                return false;
            }
        }
    }

    /* renamed from: q9 */
    public final void m18146q9(@NonNull Context context, @NonNull FragmentManager fragmentManager) {
        m18150u9();
        SupportRequestManagerFragment supportRequestManagerFragmentM18194s = ComponentCallbacks2C5403c.m17360e(context).m17381o().m18194s(fragmentManager);
        this.f16363g = supportRequestManagerFragmentM18194s;
        if (!equals(supportRequestManagerFragmentM18194s)) {
            this.f16363g.m18139i9(this);
        }
    }
}
