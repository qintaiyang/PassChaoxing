package com.chaoxing.mobile.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6515e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BaseFragment2 extends BaseFragment implements View.OnLayoutChangeListener {

    /* renamed from: e */
    public FragmentActivity f26984e;

    /* renamed from: f */
    public int f26985f = 0;

    /* renamed from: g */
    public boolean f26986g = false;

    /* renamed from: h */
    public int f26987h = 0;

    /* renamed from: j9 */
    public int m31660j9() {
        return this.f26987h;
    }

    /* renamed from: k9 */
    public boolean m31661k9() {
        return this.f26986g;
    }

    public void onLayoutChange(View v11, int left, int top2, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        int i11;
        if (oldBottom != 0 && bottom != 0 && (i11 = oldBottom - bottom) >= this.f26985f) {
            this.f26986g = true;
            this.f26987h = i11;
            mo29607m9();
        } else {
            if (oldBottom == 0 || bottom == 0 || bottom - oldBottom < this.f26985f) {
                return;
            }
            this.f26986g = false;
            mo29604l9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (getView() != null) {
            getView().addOnLayoutChangeListener(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        this.f26984e = activity;
        this.f26985f = C6515e.m23596a(activity).getHeight() / 5;
    }

    /* renamed from: l9 */
    public void mo29604l9() {
    }

    /* renamed from: m9 */
    public void mo29607m9() {
    }
}
