package com.chaoxing.mobile.opencourse.p241ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.fragment.LoadSateCallback;
import com.chaoxing.mobile.fragment.LoadStateFragment;
import com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment;
import com.chaoxing.mobile.opencourse.OpenCourseRecommendInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import uk.C40544c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class OpenCourseRecommendFragment extends AbstractViewPagerAndRadioGroupFragment implements InterfaceC26057a, LoadStateFragment.InterfaceC13458a {

    /* renamed from: n */
    public static final String f74737n = "OpenCourseRecommendFragment";

    /* renamed from: j */
    public C20271a f74738j;

    /* renamed from: k */
    public C40544c f74739k;

    /* renamed from: l */
    public LoadSateCallback f74740l;

    /* renamed from: m */
    public FragmentActivity f74741m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseRecommendFragment$a */
    public class C20271a extends AbstractViewPagerAndRadioGroupFragment.AbstractPagerAdapter<OpenCourseRecommendInfo> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseRecommendFragment$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                View viewInflate = OpenCourseRecommendFragment.this.f74741m.getLayoutInflater().inflate(C8207R.layout.opencourse_recommend_bottom_radiobtn, (ViewGroup) OpenCourseRecommendFragment.this.f46334d, false);
                RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams((int) C6514d.m23592a(OpenCourseRecommendFragment.this.getActivity(), 7.0f), (int) C6514d.m23592a(OpenCourseRecommendFragment.this.getActivity(), 7.0f));
                layoutParams.rightMargin = (int) C6514d.m23592a(OpenCourseRecommendFragment.this.getActivity(), 4.0f);
                layoutParams.leftMargin = (int) C6514d.m23592a(OpenCourseRecommendFragment.this.getActivity(), 5.0f);
                OpenCourseRecommendFragment.this.f46334d.addView(viewInflate, layoutParams);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C20271a(FragmentManager fm2) {
            super(fm2);
        }

        @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment.AbstractPagerAdapter, androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f46339a.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int position) {
            return OpenCourseRecommendDetailFragment.m80246i9((OpenCourseRecommendInfo) this.f46339a.get(position));
        }

        @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment.AbstractPagerAdapter
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo51947c(OpenCourseRecommendInfo t11) {
            super.mo51947c(t11);
            OpenCourseRecommendFragment.this.f46334d.post(new a());
        }
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment
    /* renamed from: k9 */
    public int mo51940k9() {
        return 0;
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment
    /* renamed from: p9 */
    public int mo51945p9() {
        return 0;
    }

    /* renamed from: v9 */
    private void m80253v9() {
        C40544c c40544c = this.f74739k;
        if (c40544c != null) {
            c40544c.mo890t(null);
            if (this.f74739k.m106460k()) {
                return;
            }
            this.f74739k.m106455d(true);
            this.f74739k = null;
        }
    }

    /* renamed from: w9 */
    private void m80254w9() {
        C40544c c40544c = new C40544c();
        this.f74739k = c40544c;
        c40544c.mo890t(this);
        String str = String.format(C8510b0.f27955x0, 1, 20);
        C6335d.m22919d().mo22909i(f74737n, "" + str);
        this.f74739k.m106456f(str);
    }

    @Override // com.chaoxing.mobile.fragment.LoadStateFragment.InterfaceC13458a
    /* renamed from: l8 */
    public void mo51892l8() {
        this.f74740l.loading(null, 0);
        m80253v9();
        m80254w9();
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment
    /* renamed from: l9 */
    public int mo51941l9() {
        return C8207R.layout.fragment_opencourse_recommend;
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment
    /* renamed from: n9 */
    public AbstractViewPagerAndRadioGroupFragment.AbstractPagerAdapter<OpenCourseRecommendInfo> mo51943n9(Fragment fragment) {
        C20271a c20271a = new C20271a(fragment.getChildFragmentManager());
        this.f74738j = c20271a;
        return c20271a;
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onPostExecute(Object obj) {
        boolean z11 = this.f74738j.getCount() > 0;
        if (z11) {
            m51939j9(0);
            this.f46334d.invalidate();
        }
        if (z11) {
            this.f74740l.loadSuccess(getChildFragmentManager());
        } else {
            this.f74740l.loadFailed(getString(C8207R.string.retry_load), 0);
        }
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onPreExecute() {
        this.f46334d.removeAllViews();
        this.f74738j.m51948d();
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onUpdateProgress(Object obj) {
        this.f74738j.mo51947c((OpenCourseRecommendInfo) obj);
    }

    public OpenCourseRecommendFragment() {
        C6335d.m22919d().mo22910v(f74737n, "OpenCourseRecommendFragment");
    }

    /* renamed from: x9 */
    public static Fragment m80255x9() {
        C6335d.m22919d().mo22910v(f74737n, "newInstance");
        return new OpenCourseRecommendFragment();
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onActivityCreated(savedInstanceState);
        LoadSateCallback loadSateCallback = (LoadSateCallback) LoadStateFragment.m51889i9(this, getChildFragmentManager(), C8207R.id.loadStateContainer);
        this.f74740l = loadSateCallback;
        loadSateCallback.setLoadingText(getString(C8207R.string.loading_opencourse));
        this.f74741m = getActivity();
        m80254w9();
        AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
        String str = f74737n;
        abstractC6346oM22919d.mo22910v(str, "onActivityCreated");
        if (getActivity() == null) {
            C6335d.m22919d().mo22907e(str, "onActivityCreated is null");
        } else {
            C6335d.m22919d().mo22907e(str, "onActivityCreated is not null");
        }
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        m80253v9();
    }
}
