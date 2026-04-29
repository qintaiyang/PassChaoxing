package com.chaoxing.core;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChildFragment extends DefaultFragment implements View.OnTouchListener {

    /* renamed from: g */
    public InterfaceC6755a f20927g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.ChildFragment$a */
    public interface InterfaceC6755a {
        /* renamed from: Q4 */
        void mo24542Q4(Fragment fragment, boolean addToBackStack);

        /* renamed from: i7 */
        void mo24543i7(Fragment fragment);
    }

    /* renamed from: w9 */
    public boolean m24538w9() {
        return true;
    }

    /* renamed from: A9 */
    public void m24533A9(Fragment fragment) {
        InterfaceC6755a interfaceC6755a = this.f20927g;
        if (interfaceC6755a != null) {
            interfaceC6755a.mo24543i7(fragment);
            if (fragment instanceof ChildFragment) {
                ((ChildFragment) fragment).m24541z9(this.f20927g);
            }
        }
    }

    /* renamed from: B9 */
    public void m24534B9(Fragment fragment, boolean addToBackStack) {
        InterfaceC6755a interfaceC6755a = this.f20927g;
        if (interfaceC6755a != null) {
            interfaceC6755a.mo24542Q4(fragment, addToBackStack);
            if (fragment instanceof ChildFragment) {
                ((ChildFragment) fragment).m24541z9(this.f20927g);
            }
        }
    }

    /* renamed from: x9 */
    public InterfaceC6755a m24539x9() {
        return this.f20927g;
    }

    /* renamed from: z9 */
    public void m24541z9(InterfaceC6755a onStartFragmentInChildListener) {
        this.f20927g = onStartFragmentInChildListener;
    }

    @Override // com.chaoxing.core.DefaultFragment
    /* renamed from: n9 */
    public void mo24536n9() {
        try {
            FragmentManager fragmentManager = getFragmentManager();
            if (fragmentManager != null) {
                if (fragmentManager.getBackStackEntryCount() > 0) {
                    fragmentManager.popBackStack();
                    List<Fragment> fragments = fragmentManager.getFragments();
                    if (fragments != null) {
                        for (Fragment fragment : fragments) {
                            if (fragment instanceof ChildFragment) {
                                ((ChildFragment) fragment).mo24540y9();
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            this.f20928d.finish();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
    }

    /* renamed from: v9 */
    public void m24537v9() {
        try {
            FragmentManager fragmentManager = getFragmentManager();
            if (fragmentManager != null && fragmentManager.getBackStackEntryCount() > 0) {
                fragmentManager.popBackStack();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: C9 */
    public void m24535C9() {
    }

    /* renamed from: y9 */
    public void mo24540y9() {
    }
}
