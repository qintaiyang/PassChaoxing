package com.chaoxing.mobile.chat.p217ui;

import ae.C0133a;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import ax.C2815a;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.chat.widget.SmilesView;
import com.chaoxing.mobile.chat.widget.SmilesViewGroup;
import com.chaoxing.mobile.util.C22775j0;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p514df.C32547e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SmileFragment extends BaseFragment {

    /* renamed from: k */
    public static final String f32877k = "noDel";

    /* renamed from: l */
    public static final String f32878l = "key_recent_smile_data";

    /* renamed from: e */
    public SmilesViewGroup f32879e;

    /* renamed from: g */
    public InterfaceC9915k3 f32881g;

    /* renamed from: j */
    public int f32884j;

    /* renamed from: f */
    public List<SmileUtils.C10002a> f32880f = new ArrayList();

    /* renamed from: h */
    public List<SmileUtils.C10002a> f32882h = new ArrayList();

    /* renamed from: i */
    public List<SmileUtils.C10002a> f32883i = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.SmileFragment$a */
    public class C9838a extends C2815a<ArrayList<String>> {
        public C9838a() {
        }
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m37889j9(SmileFragment smileFragment, SmileUtils.C10002a c10002a) {
        InterfaceC9915k3 interfaceC9915k3 = smileFragment.f32881g;
        if (interfaceC9915k3 != null) {
            interfaceC9915k3.mo29768N3(c10002a);
            smileFragment.m37895p9(c10002a);
        }
    }

    /* renamed from: n9 */
    public static SmileFragment m37890n9(Bundle data) {
        SmileFragment smileFragment = new SmileFragment();
        smileFragment.setArguments(data);
        return smileFragment;
    }

    /* renamed from: l9 */
    public final void m37892l9() {
        SmilesView.InterfaceC10169a interfaceC10169a = new SmilesView.InterfaceC10169a() { // from class: com.chaoxing.mobile.chat.ui.i4
            @Override // com.chaoxing.mobile.chat.widget.SmilesView.InterfaceC10169a
            /* renamed from: a */
            public final void mo37985a(SmileUtils.C10002a c10002a) {
                SmileFragment.m37889j9(this.f33114a, c10002a);
            }
        };
        this.f32879e.setShowDelStatus(this.f32884j == 1 ? 0 : 2);
        this.f32879e.getSmilesView().m38846i(this.f32882h, this.f32880f);
        this.f32879e.getSmilesView().setOnItemClickListener(interfaceC10169a);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        if (hidden) {
            return;
        }
        m37894o9();
    }

    /* renamed from: p9 */
    public final void m37895p9(SmileUtils.C10002a data) {
        if (C26117w.m106852d("[del]", data.f33455a)) {
            return;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= this.f32883i.size()) {
                i11 = -1;
                break;
            } else if (C26117w.m106852d(this.f32883i.get(i11).f33455a, data.f33455a)) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 == -1) {
            this.f32883i.add(0, data);
            if (this.f32883i.size() > 7) {
                this.f32883i.remove(r6.size() - 1);
            }
            ArrayList arrayList = new ArrayList();
            Iterator<SmileUtils.C10002a> it = this.f32883i.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().f33455a);
            }
            C22775j0.m91371j(getContext(), f32878l, C0133a.m642g(arrayList));
            return;
        }
        if (i11 != 0) {
            this.f32883i.add(0, this.f32883i.remove(i11));
            ArrayList arrayList2 = new ArrayList();
            Iterator<SmileUtils.C10002a> it2 = this.f32883i.iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next().f33455a);
            }
            C22775j0.m91371j(getContext(), f32878l, C0133a.m642g(arrayList2));
        }
    }

    /* renamed from: q9 */
    public void m37896q9(InterfaceC9915k3 itemClickListener) {
        this.f32881g = itemClickListener;
    }

    /* renamed from: r9 */
    public void m37897r9() {
        ViewGroup.LayoutParams layoutParams = this.f32879e.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = (int) C6514d.m23592a(getContext(), 216.0f);
    }

    /* renamed from: k9 */
    public final void m37891k9() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f32884j = arguments.getInt(f32877k, 0);
        }
    }

    /* renamed from: m9 */
    public final void m37893m9() {
        ArrayList arrayList;
        String strM91367f = C22775j0.m91367f(getContext(), f32878l, "");
        if (!C26117w.m106867s(strM91367f) && (arrayList = (ArrayList) C0133a.m638c(strM91367f, new C9838a().m2969g())) != null && !arrayList.isEmpty()) {
            this.f32882h.clear();
            this.f32883i.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Iterator<SmileUtils.C10002a> it2 = this.f32880f.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        SmileUtils.C10002a next = it2.next();
                        if (C26117w.m106852d(str, next.f33455a)) {
                            this.f32882h.add(next);
                            this.f32883i.add(next);
                            break;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: o9 */
    public final void m37894o9() {
        m37893m9();
        m37892l9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (getActivity() instanceof InterfaceC9915k3) {
            this.f32881g = (InterfaceC9915k3) getActivity();
        }
        m37897r9();
        this.f32880f.clear();
        this.f32880f.addAll(SmileUtils.listPanelSmile);
        m37893m9();
        m37891k9();
        m37892l9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        SmilesViewGroup smilesViewGroup = new SmilesViewGroup(getContext());
        this.f32879e = smilesViewGroup;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return smilesViewGroup;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe
    public void onRefreshRecentSmile(C32547e0 event) {
        m37894o9();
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
