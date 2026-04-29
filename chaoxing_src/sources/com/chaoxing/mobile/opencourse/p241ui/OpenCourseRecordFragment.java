package com.chaoxing.mobile.opencourse.p241ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.opencourse.p241ui.C20275c;
import com.chaoxing.video.document.VideoPlayRecordInfo;
import com.chaoxing.video.document.VideoSeriesInfo;
import com.chaoxing.video.player.SsvideoPlayerActivity;
import com.fanzhou.task.C26058b;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import uk.C40545d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class OpenCourseRecordFragment extends Fragment implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public ListView f74743d;

    /* renamed from: e */
    public C20275c f74744e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseRecordFragment$a */
    public class C20272a extends C26058b {
        public C20272a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            OpenCourseRecordFragment.this.f74744e.notifyDataSetChanged();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            OpenCourseRecordFragment.this.f74744e.m80282d().clear();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            OpenCourseRecordFragment.this.f74744e.m80279a((VideoPlayRecordInfo) obj);
            if (OpenCourseRecordFragment.this.f74744e.getCount() == 0) {
                C6518a.m23605j(OpenCourseRecordFragment.this.getActivity(), C8207R.string.no_play_record).m23623s();
            }
        }
    }

    /* renamed from: j9 */
    public void m80258j9() {
        this.f74744e.m80288j(false);
    }

    /* renamed from: k9 */
    public void m80259k9() {
        this.f74744e.m80288j(true);
    }

    /* renamed from: l9 */
    public boolean m80260l9() {
        return this.f74744e.m80283e();
    }

    /* renamed from: m9 */
    public final void m80261m9() {
        C40545d c40545d = new C40545d(getActivity().getApplicationContext());
        c40545d.m164952x(1);
        c40545d.mo890t(new C20272a());
        c40545d.m106456f(new String[0]);
    }

    /* renamed from: n9 */
    public void m80262n9(boolean editMode) {
        this.f74744e.m80284f(editMode);
    }

    /* renamed from: o9 */
    public void m80263o9(C20275c.c selectedCallBack) {
        this.f74744e.m80286h(selectedCallBack);
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
        this.f74744e.m80284f(true);
        this.f74744e.m80285g(position);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        C20275c c20275c = new C20275c(getActivity());
        this.f74744e = c20275c;
        this.f74743d.setAdapter((ListAdapter) c20275c);
        this.f74743d.setOnItemClickListener(this);
        this.f74743d.setOnItemLongClickListener(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_nomal_list_opencourse, (ViewGroup) null);
        this.f74743d = (ListView) viewInflate.findViewById(C8207R.id.lvRecord);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (this.f74744e.m80283e()) {
            this.f74744e.m80285g(position);
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        VideoPlayRecordInfo videoPlayRecordInfo = this.f74744e.m80282d().get(position);
        VideoSeriesInfo videoSeriesInfo = new VideoSeriesInfo();
        videoSeriesInfo.setSerid(videoPlayRecordInfo.getSeriesId());
        videoSeriesInfo.setTitle(videoPlayRecordInfo.getVideoName());
        Intent intent = new Intent(getActivity(), (Class<?>) SsvideoPlayerActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("SeriesInfo", videoSeriesInfo);
        bundle.putInt("videoType", 1);
        bundle.putBoolean("canTraceAfter", true);
        bundle.putString("from", "opencource");
        bundle.putInt("moduleId", 1);
        bundle.putString("videoListUrl", String.format(C8510b0.f27859A0, videoPlayRecordInfo.getSeriesId()));
        intent.putExtras(bundle);
        startActivity(intent);
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        m80261m9();
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
