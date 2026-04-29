package com.chaoxing.gallery.album.widget;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.BaseFragment;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AlbumLazyFragment extends BaseFragment {

    /* renamed from: e */
    public boolean f23708e;

    /* renamed from: f */
    public boolean f23709f;

    /* renamed from: g */
    public boolean f23710g;

    /* renamed from: h */
    public boolean f23711h;

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        this.f23710g = true;
        super.onStart();
        m27774j9(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        this.f23710g = false;
        super.onStop();
        m27774j9(false);
    }

    /* renamed from: j9 */
    public final void m27774j9(boolean z11) {
        boolean z12 = z11 && this.f23708e && this.f23710g && getUserVisibleHint();
        if (this.f23711h != z12) {
            this.f23711h = z12;
            mo27778n9(z12);
        }
    }

    /* renamed from: k9 */
    public boolean m27775k9() {
        return this.f23709f;
    }

    /* renamed from: l9 */
    public boolean m27776l9() {
        return this.f23711h;
    }

    /* renamed from: p9 */
    public void m27780p9(boolean z11) {
        this.f23709f = z11;
    }

    /* renamed from: o9 */
    public void m27779o9() {
        if (getUserVisibleHint() && this.f23708e && !this.f23709f) {
            mo27777m9();
            this.f23709f = true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f23708e = true;
        m27779o9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f23708e = false;
        this.f23709f = false;
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        m27774j9(z11);
        m27779o9();
    }

    /* renamed from: n9 */
    public void mo27778n9(boolean z11) {
    }

    /* renamed from: m9 */
    public void mo27777m9() {
    }
}
