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
public class PptFolderHubFragment extends HubFragment {

    /* renamed from: f */
    public PptFolderFragment f44467f;

    /* renamed from: g */
    public List<ClassPPT> f44468g = new ArrayList();

    /* renamed from: h */
    public Set<InterfaceC12958a> f44469h = new HashSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PptFolderHubFragment$a */
    public interface InterfaceC12958a {
        void onChanged();
    }

    /* renamed from: s9 */
    public static PptFolderHubFragment m50039s9(Bundle args) {
        PptFolderHubFragment pptFolderHubFragment = new PptFolderHubFragment();
        pptFolderHubFragment.setArguments(args);
        return pptFolderHubFragment;
    }

    /* renamed from: t9 */
    private void m50040t9() {
        Iterator<InterfaceC12958a> it = this.f44469h.iterator();
        while (it.hasNext()) {
            it.next().onChanged();
        }
    }

    /* renamed from: n9 */
    public void m50041n9(ClassPPT item) {
        if (!this.f44468g.contains(item)) {
            this.f44468g.add(item);
        }
        m50040t9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f44469h.clear();
        super.onDestroy();
    }

    /* renamed from: p9 */
    public void m50043p9(InterfaceC12958a listener) {
        this.f44469h.add(listener);
    }

    /* renamed from: r9 */
    public List<ClassPPT> m50044r9() {
        return this.f44468g;
    }

    /* renamed from: u9 */
    public void m50045u9(ClassPPT item) {
        this.f44468g.remove(item);
        m50040t9();
    }

    /* renamed from: v9 */
    public void m50046v9(InterfaceC12958a listener) {
        this.f44469h.remove(listener);
    }

    /* renamed from: q9 */
    private List<ClassPPT> m50038q9(List<ClassPPT> list) {
        Iterator<ClassPPT> it = list.iterator();
        while (it.hasNext()) {
            ClassPPT next = it.next();
            Iterator<ClassPPT> it2 = this.f44468g.iterator();
            while (it2.hasNext()) {
                if (it2.next().getAid() == next.getAid()) {
                    it.remove();
                }
            }
        }
        return list;
    }

    /* renamed from: o9 */
    public void m50042o9(List<ClassPPT> list) {
        this.f44468g.addAll(m50038q9(list));
        m50040t9();
    }

    @Override // com.chaoxing.android.app.HubFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        PptFolderFragment pptFolderFragmentM50009C9 = PptFolderFragment.m50009C9(getArguments());
        this.f44467f = pptFolderFragmentM50009C9;
        m22180k9(pptFolderFragmentM50009C9, false, true);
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
