package com.chaoxing.mobile.opencourse.p241ui;

import android.R;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.ListFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.fragment.LoadSateCallback;
import com.chaoxing.mobile.fragment.LoadStateFragment;
import com.chaoxing.mobile.opencourse.OpenCourseRecommendInfo;
import com.fanzhou.C25727R;
import com.fanzhou.task.InterfaceC26057a;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import p694jt.C35200b;
import uk.C40544c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class OpenCourseListFragment extends ListFragment implements View.OnClickListener, AbsListView.OnScrollListener, InterfaceC26057a, LoadStateFragment.InterfaceC13458a {

    /* renamed from: m */
    public static final String f74714m = "OpenCourseListFragment";

    /* renamed from: n */
    public static final int f74715n = 1;

    /* renamed from: o */
    public static final int f74716o = 0;

    /* renamed from: p */
    public static final String f74717p = "data";

    /* renamed from: q */
    public static final String f74718q = "mode";

    /* renamed from: d */
    public ViewOnClickListenerC20274b f74719d;

    /* renamed from: g */
    public View f74722g;

    /* renamed from: j */
    public boolean f74725j;

    /* renamed from: k */
    public C40544c f74726k;

    /* renamed from: l */
    public LoadSateCallback f74727l;

    /* renamed from: e */
    public int f74720e = 0;

    /* renamed from: f */
    public int f74721f = 1;

    /* renamed from: h */
    public final int f74723h = 20;

    /* renamed from: i */
    public boolean f74724i = false;

    /* renamed from: s9 */
    private void m80235s9() {
        this.f74721f = 1;
        this.f74725j = true;
        this.f74724i = false;
        if (getListView().getFooterViewsCount() == 0) {
            getListView().addFooterView(this.f74722g);
        }
        LoadSateCallback loadSateCallback = (LoadSateCallback) LoadStateFragment.m51889i9(this, getChildFragmentManager(), C8207R.id.loadStateContainer);
        this.f74727l = loadSateCallback;
        loadSateCallback.setLoadingText(getString(C8207R.string.loading_opencourse));
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onPreExecute() {
        this.f74725j = true;
        if (this.f74724i) {
            C6335d.m22919d().mo22909i(f74714m, "onPreExecute is loading more");
        } else {
            this.f74719d.m80272i();
            C6335d.m22919d().mo22909i(f74714m, "onPreExecute clear");
        }
    }

    /* renamed from: q9 */
    public static Fragment m80234q9(String data, int mode) {
        OpenCourseListFragment openCourseListFragment = new OpenCourseListFragment();
        Bundle arguments = openCourseListFragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString("data", data);
        arguments.putInt("mode", mode);
        openCourseListFragment.setArguments(arguments);
        return openCourseListFragment;
    }

    /* renamed from: i9 */
    public final void m80236i9() {
        C40544c c40544c = this.f74726k;
        if (c40544c != null) {
            c40544c.mo890t(null);
            if (!this.f74726k.m106460k()) {
                this.f74726k.m106455d(true);
            }
            this.f74726k = null;
        }
    }

    @Override // com.chaoxing.mobile.fragment.LoadStateFragment.InterfaceC13458a
    /* renamed from: l8 */
    public void mo51892l8() {
        this.f74727l.loading(null, 0);
        m80243r9(m80238k9(), m80239l9());
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onPostExecute(Object obj) {
        C35200b c35200b = (C35200b) obj;
        if (c35200b == null || c35200b.m139992d() < this.f74721f) {
            this.f74727l.loadFailed(null, 0);
            C6335d.m22919d().mo22909i(f74714m, "onPostExecute failed" + this.f74719d.getCount());
        } else {
            C6335d.m22919d().mo22909i(f74714m, "onPostExecute success");
            this.f74720e = c35200b.m139989a();
            if (c35200b.m139992d() > this.f74721f) {
                this.f74724i = false;
            } else {
                getListView().removeFooterView(this.f74722g);
            }
            if (c35200b.m139989a() == 0) {
                C6518a.m23605j(getActivity(), C8207R.string.message_no_data).m23623s();
                this.f74727l.loadFailed("获取数据为空，点击重试", 0);
            } else {
                this.f74727l.loadSuccess(getChildFragmentManager());
            }
        }
        this.f74725j = false;
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onUpdateProgress(Object obj) {
        this.f74719d.m80269f((OpenCourseRecommendInfo) obj);
    }

    /* renamed from: o9 */
    private void m80233o9() throws UnsupportedEncodingException {
        if (m80239l9() == 1) {
            m80242p9();
        } else if (m80239l9() == 0) {
            m80241n9();
        }
    }

    /* renamed from: j9 */
    public String m80237j9() {
        return m80238k9();
    }

    /* renamed from: k9 */
    public String m80238k9() {
        return getArguments().getString("data");
    }

    /* renamed from: l9 */
    public int m80239l9() {
        return getArguments().getInt("mode");
    }

    /* renamed from: m9 */
    public String m80240m9() {
        return m80238k9();
    }

    /* renamed from: n9 */
    public final void m80241n9() {
        m80236i9();
        C40544c c40544c = new C40544c();
        this.f74726k = c40544c;
        c40544c.mo890t(this);
        String str = String.format(C8510b0.f27959z0, m80237j9(), Integer.valueOf(this.f74721f), 20);
        C6335d.m22919d().mo22909i(f74714m, "loadCataListData " + str);
        this.f74726k.m106456f(str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f74719d = new ViewOnClickListenerC20274b(getActivity(), getListView());
        getListView().setAdapter((ListAdapter) this.f74719d);
        getListView().setOnScrollListener(this);
        m80243r9(m80238k9(), m80239l9());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnBack) {
            getActivity().finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.ListFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_list_opencourse, container, false);
        this.f74722g = inflater.inflate(C25727R.layout.listview_footer_more, (ViewGroup) null);
        ListView listView = (ListView) viewInflate.findViewById(R.id.list);
        listView.addFooterView(this.f74722g);
        listView.setFooterDividersEnabled(true);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        m80236i9();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) throws UnsupportedEncodingException {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        if ((totalItemCount - getListView().getFooterViewsCount()) - getListView().getHeaderViewsCount() < this.f74720e) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (totalItemCount > 1) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (visibleItemCount + firstVisibleItem == totalItemCount) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (firstVisibleItem > 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        if ((visibleItemCount - getListView().getFooterViewsCount()) - getListView().getHeaderViewsCount() == this.f74719d.getCount()) {
            z15 = true;
        } else {
            z15 = false;
        }
        if (!z14 && !z15) {
            z16 = false;
        } else {
            z16 = true;
        }
        if (z12 && z13 && !this.f74724i && !this.f74725j && z11 && z16) {
            if (C33960f.m137136l(getActivity())) {
                this.f74722g.setVisibility(0);
                this.f74724i = true;
                this.f74721f++;
                C6335d.m22919d().mo22909i(f74714m, "onScroll loading more");
                m80233o9();
                return;
            }
            C6518a.m23605j(getActivity(), C25727R.string.message_no_network).m23623s();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.ListFragment, androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    /* renamed from: p9 */
    public final void m80242p9() throws UnsupportedEncodingException {
        String strM80240m9;
        m80236i9();
        C40544c c40544c = new C40544c();
        this.f74726k = c40544c;
        c40544c.mo890t(this);
        try {
            strM80240m9 = URLEncoder.encode(m80240m9(), "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            strM80240m9 = m80240m9();
        }
        String str = String.format(C8510b0.f27861B0, strM80240m9, Integer.valueOf(this.f74721f), 20);
        C6335d.m22919d().mo22909i(f74714m, "loadSearchData " + str);
        this.f74726k.m106456f(str);
        this.f74725j = true;
    }

    /* renamed from: r9 */
    public void m80243r9(String data, int mode) {
        m80235s9();
        m80245u9(mode);
        m80244t9(data);
        m80233o9();
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }

    /* renamed from: t9 */
    public void m80244t9(String curData) {
        getArguments().putString("data", curData);
    }

    /* renamed from: u9 */
    public void m80245u9(int curMode) {
        getArguments().putInt("mode", curMode);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
    }
}
