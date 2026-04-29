package com.chaoxing.mobile.chat.p217ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.ExpressionInfo;
import com.chaoxing.mobile.chat.manager.C8729i2;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.viewpagerindicator.CirclePageIndicator;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChaoXingSmileFragment extends BaseFragment {

    /* renamed from: e */
    public List<ExpressionInfo> f29688e;

    /* renamed from: f */
    public InterfaceC9915k3 f29689f;

    /* renamed from: g */
    public ViewPager f29690g;

    /* renamed from: h */
    public CirclePageIndicator f29691h;

    /* renamed from: i */
    public List<View> f29692i;

    /* renamed from: j */
    public C8729i2 f29693j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChaoXingSmileFragment$a */
    public class C8828a implements AdapterView.OnItemClickListener {
        public C8828a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ExpressionInfo expressionInfo = (ExpressionInfo) parent.getItemAtPosition(position);
            if (expressionInfo != null && ChaoXingSmileFragment.this.f29689f != null) {
                ChaoXingSmileFragment.this.f29689f.mo29784i3(expressionInfo);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChaoXingSmileFragment$b */
    public class C8829b extends PagerAdapter {
        public C8829b() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup container, int position, Object object) {
            container.removeView((View) ChaoXingSmileFragment.this.f29692i.get(position));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return ChaoXingSmileFragment.this.f29692i.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup container, int position) {
            View view = (View) ChaoXingSmileFragment.this.f29692i.get(position);
            container.addView(view);
            return view;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object object) {
            return view == object;
        }
    }

    /* renamed from: l9 */
    private void m34463l9() throws Resources.NotFoundException {
        this.f29692i = new ArrayList();
        int size = ((this.f29688e.size() - 1) / 10) + 1;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getActivity());
        int i11 = 0;
        while (i11 < size) {
            View viewInflate = layoutInflaterFrom.inflate(C8207R.layout.fra_chaoxing_smile_sub, (ViewGroup) null);
            GridView gridView = (GridView) C6783l.m24761k(viewInflate, C8207R.id.gv_smile);
            FragmentActivity activity = getActivity();
            List<ExpressionInfo> list = this.f29688e;
            int i12 = i11 * 10;
            i11++;
            gridView.setAdapter((ListAdapter) new C9863c(activity, 1, list.subList(i12, Math.min(list.size(), i11 * 10))));
            gridView.setOnItemClickListener(new C8828a());
            this.f29692i.add(viewInflate);
        }
        this.f29690g.setAdapter(new C8829b());
        this.f29691h.setViewPager(this.f29690g);
        if (size == 1) {
            this.f29691h.setVisibility(4);
        }
    }

    /* renamed from: m9 */
    public void m34464m9(InterfaceC9915k3 itemClickListener) {
        this.f29689f = itemClickListener;
    }

    public void setCurrentItem(int currentItem) throws Resources.NotFoundException {
        CirclePageIndicator circlePageIndicator = this.f29691h;
        if (circlePageIndicator != null) {
            circlePageIndicator.setCurrentItem(currentItem);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onActivityCreated(savedInstanceState);
        if (getActivity() instanceof InterfaceC9915k3) {
            this.f29689f = (InterfaceC9915k3) getActivity();
        }
        m34463l9();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fra_chaoxing_smile, (ViewGroup) null);
        this.f29690g = (ViewPager) C6783l.m24761k(viewInflate, C8207R.id.viewPager);
        this.f29691h = (CirclePageIndicator) C6783l.m24761k(viewInflate, C8207R.id.vIndicator);
        C8729i2 c8729i2M33467d = C8729i2.m33467d(getActivity());
        this.f29693j = c8729i2M33467d;
        this.f29688e = c8729i2M33467d.m33471e().get(0).m702d();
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
