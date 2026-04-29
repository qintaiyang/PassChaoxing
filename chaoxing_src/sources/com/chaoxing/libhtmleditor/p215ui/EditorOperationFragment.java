package com.chaoxing.libhtmleditor.p215ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.libhtmleditor.manager.C7688e;
import com.chaoxing.libhtmleditor.widget.GridPagerAdapter;
import com.chaoxing.mobile.chat.C8623i;
import com.chaoxing.mobile.chat.p217ui.C9868c4;
import com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.viewpagerindicator.CirclePageIndicator;
import java.util.ArrayList;
import java.util.List;
import p571fa.HandlerC33023b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class EditorOperationFragment extends BaseFragment {

    /* renamed from: e */
    public List<C8623i> f25510e;

    /* renamed from: f */
    public InterfaceC9915k3 f25511f;

    /* renamed from: g */
    public ViewPager f25512g;

    /* renamed from: h */
    public CirclePageIndicator f25513h;

    /* renamed from: j */
    public int[] f25515j;

    /* renamed from: i */
    public Handler f25514i = new HandlerC33023b(this);

    /* renamed from: k */
    public boolean f25516k = true;

    /* renamed from: l */
    public boolean f25517l = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorOperationFragment$a */
    public class C7831a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ C9868c4 f25518a;

        public C7831a(C9868c4 c9868c4) {
            this.f25518a = c9868c4;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            C8623i c8623i = (C8623i) this.f25518a.getItem(i11);
            if (EditorOperationFragment.this.f25511f != null) {
                EditorOperationFragment.this.f25511f.mo29754F1(c8623i.m32543b());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorOperationFragment$b */
    public class RunnableC7832b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$height;

        public RunnableC7832b(int i11) {
            this.val$height = i11;
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            NBSRunnableInstrumentation.preRunMethod(this);
            EditorOperationFragment.this.m29816o9((int) (this.val$height - C6514d.m23592a(C6759c.m24570a(), 20.0f)));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: n9 */
    public final void m29815n9() throws Resources.NotFoundException {
        m29816o9(0);
    }

    /* renamed from: l9 */
    public int m29813l9() {
        ViewPager viewPager = this.f25512g;
        if (viewPager != null) {
            return viewPager.getCurrentItem();
        }
        return 0;
    }

    /* renamed from: p9 */
    public void m29817p9(InterfaceC9915k3 interfaceC9915k3) {
        this.f25511f = interfaceC9915k3;
    }

    /* renamed from: q9 */
    public void m29818q9(int[] iArr) throws Resources.NotFoundException {
        this.f25515j = iArr;
        this.f25510e = m29814m9();
        if (isAdded()) {
            m29815n9();
        }
    }

    /* renamed from: r9 */
    public void m29819r9(int i11) {
        this.f25514i.postDelayed(new RunnableC7832b(i11), 100L);
    }

    public void setCurrentItem(int i11) throws Resources.NotFoundException {
        CirclePageIndicator circlePageIndicator = this.f25513h;
        if (circlePageIndicator != null) {
            circlePageIndicator.setCurrentItem(i11);
        }
    }

    /* renamed from: m9 */
    public List<C8623i> m29814m9() {
        List<C8623i> listM29179b = C7688e.m29178a().m29179b(this.f25515j, this.f25517l);
        this.f25510e = listM29179b;
        return listM29179b;
    }

    /* renamed from: o9 */
    public final void m29816o9(int i11) throws Resources.NotFoundException {
        int i12;
        int iM23592a;
        if (!C26119y.m106919e0(getActivity())) {
            ArrayList arrayList = new ArrayList();
            int size = ((this.f25510e.size() - 1) / 8) + 1;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getActivity());
            int i13 = 0;
            if (i11 > 0) {
                int iM23592a2 = (int) C6514d.m23592a(getContext(), 77.0f);
                iM23592a = (int) C6514d.m23592a(getContext(), 7.0f);
                i12 = (i11 - ((iM23592a2 + (iM23592a * 2)) * 2)) / 6;
            } else {
                i12 = 0;
                iM23592a = 0;
            }
            while (i13 < size) {
                View viewInflate = layoutInflaterFrom.inflate(C25727R.layout.fra_operation_sub, (ViewGroup) null);
                GridView gridView = (GridView) C6783l.m24761k(viewInflate, C25727R.id.gv_operation);
                if (i12 > 0) {
                    gridView.setVerticalSpacing((iM23592a * 2) + i12);
                    gridView.setPadding(gridView.getLeft(), (i12 * 2) + iM23592a, gridView.getRight(), (i12 * 3) + iM23592a);
                }
                FragmentActivity activity = getActivity();
                List<C8623i> list = this.f25510e;
                int i14 = i13 * 8;
                i13++;
                C9868c4 c9868c4 = new C9868c4(activity, 1, list.subList(i14, Math.min(list.size(), i13 * 8)));
                gridView.setAdapter((ListAdapter) c9868c4);
                gridView.setOnItemClickListener(new C7831a(c9868c4));
                arrayList.add(viewInflate);
            }
            int iM29813l9 = m29813l9();
            GridPagerAdapter gridPagerAdapter = new GridPagerAdapter(arrayList);
            this.f25512g.setOffscreenPageLimit(10);
            this.f25512g.setAdapter(gridPagerAdapter);
            this.f25513h.setViewPager(this.f25512g);
            setCurrentItem(iM29813l9);
            if (size == 1) {
                this.f25513h.setVisibility(4);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        super.onActivityCreated(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f25515j = arguments.getIntArray("list_tools");
            this.f25516k = arguments.getBoolean("canRecord", true);
            this.f25517l = arguments.getBoolean(CommonHtmlEditorFragment.f25131l3, true);
        }
        this.f25510e = m29814m9();
        m29815n9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C25727R.layout.fra_editor_operation, (ViewGroup) null);
        this.f25512g = (ViewPager) C6783l.m24761k(viewInflate, C25727R.id.viewPager);
        this.f25513h = (CirclePageIndicator) C6783l.m24761k(viewInflate, C25727R.id.vIndicator);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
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
