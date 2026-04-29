package com.chaoxing.mobile.fanya.p229ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.mobile.fanya.ClassPPT;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassPptHubFragment extends HubFragment {

    /* renamed from: f */
    public ClassPPTFragment f43046f;

    /* renamed from: g */
    public List<ClassPPT> f43047g = new ArrayList();

    /* renamed from: h */
    public Set<InterfaceC12531a> f43048h = new HashSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassPptHubFragment$a */
    public interface InterfaceC12531a {
        void onChanged();
    }

    /* renamed from: s9 */
    public static ClassPptHubFragment m48465s9(Bundle args) {
        ClassPptHubFragment classPptHubFragment = new ClassPptHubFragment();
        classPptHubFragment.setArguments(args);
        return classPptHubFragment;
    }

    /* renamed from: t9 */
    private void m48466t9() {
        Iterator<InterfaceC12531a> it = this.f43048h.iterator();
        while (it.hasNext()) {
            it.next().onChanged();
        }
    }

    /* renamed from: n9 */
    public void m48467n9(ClassPPT item) {
        if (!this.f43047g.contains(item)) {
            this.f43047g.add(item);
        }
        m48466t9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f43048h.clear();
        super.onDestroy();
    }

    /* renamed from: p9 */
    public void m48469p9(InterfaceC12531a listener) {
        this.f43048h.add(listener);
    }

    /* renamed from: r9 */
    public List<ClassPPT> m48470r9() {
        return this.f43047g;
    }

    /* renamed from: u9 */
    public void m48471u9(ClassPPT item) {
        this.f43047g.remove(item);
        m48466t9();
    }

    /* renamed from: v9 */
    public void m48472v9(InterfaceC12531a listener) {
        this.f43048h.remove(listener);
    }

    /* renamed from: q9 */
    private List<ClassPPT> m48464q9(List<ClassPPT> list) {
        Iterator<ClassPPT> it = list.iterator();
        while (it.hasNext()) {
            ClassPPT next = it.next();
            Iterator<ClassPPT> it2 = this.f43047g.iterator();
            while (it2.hasNext()) {
                if (it2.next().getAid() == next.getAid()) {
                    it.remove();
                }
            }
        }
        return list;
    }

    /* renamed from: o9 */
    public void m48468o9(List<ClassPPT> list) {
        this.f43047g.addAll(m48464q9(list));
        m48466t9();
    }

    @Override // com.chaoxing.android.app.HubFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        ClassPPTFragment classPPTFragmentM48389ra = ClassPPTFragment.m48389ra(getArguments());
        this.f43046f = classPPTFragmentM48389ra;
        m22180k9(classPPTFragmentM48389ra, false, true);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Override // com.chaoxing.android.app.HubFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.android.app.HubFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
