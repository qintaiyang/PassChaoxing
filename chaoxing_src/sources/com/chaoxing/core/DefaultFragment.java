package com.chaoxing.core;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.core.util.C6783l;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DefaultFragment extends Fragment implements View.OnTouchListener, View.OnLayoutChangeListener {

    /* renamed from: d */
    public FragmentActivity f20928d;

    /* renamed from: e */
    public int f20929e = 0;

    /* renamed from: f */
    public boolean f20930f = false;

    /* renamed from: i9 */
    public boolean mo24544i9() {
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v11, MotionEvent event) {
        return true;
    }

    /* renamed from: r9 */
    public void m24552r9(Intent intent) {
        m24553s9(intent, 0);
    }

    @Override // androidx.fragment.app.Fragment
    public void startActivity(Intent intent) {
        super.startActivityForResult(intent, 0);
    }

    /* renamed from: k9 */
    public void m24546k9() {
        if (this.f20928d.getCurrentFocus() != null) {
            ((InputMethodManager) this.f20928d.getApplicationContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f20928d.getCurrentFocus().getWindowToken(), 0);
        }
    }

    /* renamed from: m9 */
    public boolean m24548m9() {
        return this.f20930f;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View v11, int left, int top2, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        if (oldBottom != 0 && bottom != 0 && oldBottom - bottom > this.f20929e) {
            this.f20930f = true;
            m24550p9();
        } else {
            if (oldBottom == 0 || bottom == 0 || bottom - oldBottom <= this.f20929e) {
                return;
            }
            this.f20930f = false;
            m24549o9();
        }
    }

    /* renamed from: q9 */
    public void m24551q9(View view) {
        if (view == null) {
            return;
        }
        ((InputMethodManager) this.f20928d.getApplicationContext().getSystemService("input_method")).showSoftInput(view, 2);
    }

    /* renamed from: j9 */
    public <T extends View> T m24545j9(int i11) {
        return (T) m24554t9(i11);
    }

    /* renamed from: l9 */
    public boolean m24547l9() {
        if (getActivity() != null && !getActivity().isFinishing() && !isDetached() && isAdded()) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (getView() != null) {
            getView().addOnLayoutChangeListener(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f20928d = getActivity();
        this.f20929e = C6515e.m23596a(activity).getHeight() / 5;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        view.setOnTouchListener(this);
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    /* renamed from: s9 */
    public void m24553s9(Intent intent, int requestCode) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            intent.setClassName(component.getPackageName(), FragmentContainerActivity.class.getName());
            intent.putExtra(com.chaoxing.library.app.FragmentContainerActivity.f26332b, component.getClassName());
            if (getActivity() != null) {
                if (requestCode != 0) {
                    getActivity().startActivityForResult(intent, requestCode);
                    return;
                } else {
                    getActivity().startActivity(intent);
                    return;
                }
            }
            return;
        }
        throw new IllegalArgumentException("intent must has a ComponentName with class is instance of Fragment");
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }

    /* renamed from: t9 */
    public <T extends View> T m24554t9(int i11) {
        return (T) C6783l.m24760j(getActivity(), i11);
    }

    /* renamed from: u9 */
    public <T extends View> T m24555u9(View view, int i11) {
        return (T) C6783l.m24761k(view, i11);
    }

    /* renamed from: n9 */
    public void mo24536n9() {
    }

    /* renamed from: o9 */
    public void m24549o9() {
    }

    /* renamed from: p9 */
    public void m24550p9() {
    }
}
