package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShowNoteHeJiParentFragment extends BaseFragment {

    /* renamed from: e */
    public ShowNoteHeJiPageFragment f66410e;

    /* renamed from: o9 */
    public boolean m72400o9() {
        return false;
    }

    /* renamed from: p9 */
    public boolean m72401p9() {
        return false;
    }

    /* renamed from: t9 */
    public static ShowNoteHeJiParentFragment m72394t9(Bundle args) {
        ShowNoteHeJiParentFragment showNoteHeJiParentFragment = new ShowNoteHeJiParentFragment();
        showNoteHeJiParentFragment.setArguments(args);
        return showNoteHeJiParentFragment;
    }

    /* renamed from: j9 */
    public int m72395j9() {
        ShowNoteHeJiPageFragment showNoteHeJiPageFragment = this.f66410e;
        if (showNoteHeJiPageFragment != null) {
            return showNoteHeJiPageFragment.m72356D9();
        }
        return 0;
    }

    /* renamed from: k9 */
    public Intent m72396k9() {
        ShowNoteHeJiPageFragment showNoteHeJiPageFragment = this.f66410e;
        if (showNoteHeJiPageFragment != null) {
            return showNoteHeJiPageFragment.m72358F9();
        }
        return null;
    }

    /* renamed from: l9 */
    public int m72397l9() {
        ShowNoteHeJiPageFragment showNoteHeJiPageFragment = this.f66410e;
        if (showNoteHeJiPageFragment != null) {
            return showNoteHeJiPageFragment.m72360H9();
        }
        return -1;
    }

    /* renamed from: m9 */
    public void m72398m9() {
        ShowNoteHeJiPageFragment showNoteHeJiPageFragment = this.f66410e;
        if (showNoteHeJiPageFragment != null) {
            showNoteHeJiPageFragment.m72364P9();
        }
    }

    /* renamed from: n9 */
    public boolean m72399n9() {
        ShowNoteHeJiPageFragment showNoteHeJiPageFragment = this.f66410e;
        if (showNoteHeJiPageFragment != null) {
            return showNoteHeJiPageFragment.m72365T9();
        }
        return false;
    }

    public boolean onBackPressed() {
        ShowNoteHeJiPageFragment showNoteHeJiPageFragment = this.f66410e;
        if (showNoteHeJiPageFragment != null) {
            return showNoteHeJiPageFragment.onBackPressed();
        }
        return true;
    }

    /* renamed from: q9 */
    public boolean m72402q9() {
        ShowNoteHeJiPageFragment showNoteHeJiPageFragment = this.f66410e;
        if (showNoteHeJiPageFragment != null) {
            return showNoteHeJiPageFragment.m72366U9();
        }
        return false;
    }

    /* renamed from: r9 */
    public boolean m72403r9() {
        ShowNoteHeJiPageFragment showNoteHeJiPageFragment = this.f66410e;
        if (showNoteHeJiPageFragment != null) {
            return showNoteHeJiPageFragment.m72367V9();
        }
        return false;
    }

    /* renamed from: s9 */
    public boolean m72404s9() {
        ShowNoteHeJiPageFragment showNoteHeJiPageFragment = this.f66410e;
        if (showNoteHeJiPageFragment != null) {
            return showNoteHeJiPageFragment.m72368W9();
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f66410e = ShowNoteHeJiPageFragment.m72332X9(getArguments());
        getChildFragmentManager().beginTransaction().replace(C8207R.id.flContainer, this.f66410e).commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C25727R.layout.activity_common_fragment, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
