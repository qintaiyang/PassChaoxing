package com.chaoxing.mobile.clouddisk.p219ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudListHubFragment extends HubFragment {

    /* renamed from: f */
    public CloudFragment f36023f;

    /* renamed from: g */
    public List<CloudDiskFile1> f36024g = new ArrayList();

    /* renamed from: h */
    public Set<InterfaceC10678a> f36025h = new HashSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudListHubFragment$a */
    public interface InterfaceC10678a {
        void onChanged();
    }

    /* renamed from: s9 */
    public static CloudListHubFragment m40739s9(Bundle args) {
        CloudListHubFragment cloudListHubFragment = new CloudListHubFragment();
        cloudListHubFragment.setArguments(args);
        return cloudListHubFragment;
    }

    /* renamed from: N8 */
    public void m40740N8(String keyword) {
        this.f36023f.m40557N8(keyword);
    }

    /* renamed from: n9 */
    public void m40741n9(CloudDiskFile1 item) {
        if (!this.f36024g.contains(item)) {
            this.f36024g.add(item);
        }
        m40746t9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f36025h.clear();
        super.onDestroy();
    }

    /* renamed from: p9 */
    public void m40743p9(InterfaceC10678a listener) {
        this.f36025h.add(listener);
    }

    /* renamed from: r9 */
    public List<CloudDiskFile1> m40745r9() {
        return this.f36024g;
    }

    /* renamed from: t9 */
    public final void m40746t9() {
        Iterator<InterfaceC10678a> it = this.f36025h.iterator();
        while (it.hasNext()) {
            it.next().onChanged();
        }
    }

    /* renamed from: u9 */
    public void m40747u9(CloudDiskFile1 item) {
        this.f36024g.remove(item);
        m40746t9();
    }

    /* renamed from: v9 */
    public void m40748v9(InterfaceC10678a listener) {
        this.f36025h.remove(listener);
    }

    /* renamed from: o9 */
    public void m40742o9(List<CloudDiskFile1> list) {
        this.f36024g.addAll(m40744q9(list));
        m40746t9();
    }

    @Override // com.chaoxing.android.app.HubFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        List<CloudDiskFile1> parcelableArrayList;
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        if (getArguments() != null && (parcelableArrayList = getArguments().getParcelableArrayList("selectList")) != null) {
            m40742o9(parcelableArrayList);
        }
        CloudFragment cloudFragmentM40536yc = CloudFragment.m40536yc(getArguments());
        this.f36023f = cloudFragmentM40536yc;
        m22180k9(cloudFragmentM40536yc, false, true);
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

    /* renamed from: q9 */
    public final List<CloudDiskFile1> m40744q9(List<CloudDiskFile1> list) {
        Iterator<CloudDiskFile1> it = list.iterator();
        while (it.hasNext()) {
            CloudDiskFile1 next = it.next();
            Iterator<CloudDiskFile1> it2 = this.f36024g.iterator();
            while (it2.hasNext()) {
                if (C26117w.m106852d(it2.next().getResid(), next.getResid())) {
                    it.remove();
                }
            }
        }
        return list;
    }
}
