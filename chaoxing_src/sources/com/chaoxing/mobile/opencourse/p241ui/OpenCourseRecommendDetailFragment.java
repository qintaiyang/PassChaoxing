package com.chaoxing.mobile.opencourse.p241ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.fragment.abstractFragment.ImageFromUrlFragment;
import com.chaoxing.mobile.opencourse.OpenCourseRecommendInfo;
import com.chaoxing.video.document.VideoSeriesInfo;
import com.chaoxing.video.player.SsvideoPlayerActivity;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class OpenCourseRecommendDetailFragment extends Fragment implements View.OnClickListener {

    /* renamed from: k */
    public static final String f74728k = "recommendInfo";

    /* renamed from: l */
    public static final String f74729l = "OpenCourseRecommendDetailFragment";

    /* renamed from: d */
    public TextView f74730d;

    /* renamed from: e */
    public TextView f74731e;

    /* renamed from: f */
    public TextView f74732f;

    /* renamed from: g */
    public TextView f74733g;

    /* renamed from: h */
    public OpenCourseRecommendInfo f74734h;

    /* renamed from: i */
    public TextView f74735i;

    /* renamed from: j */
    public Button f74736j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class MyImageFragment extends ImageFromUrlFragment {
        @Override // com.chaoxing.mobile.fragment.abstractFragment.ImageFromUrlFragment
        /* renamed from: k9 */
        public int mo51956k9() {
            return C8207R.layout.fragment_image;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            VideoSeriesInfo videoSeriesInfo = new VideoSeriesInfo();
            OpenCourseRecommendInfo openCourseRecommendInfo = (OpenCourseRecommendInfo) getArguments().getParcelable(OpenCourseRecommendDetailFragment.f74728k);
            int videoid = openCourseRecommendInfo.getVideoid();
            videoSeriesInfo.setSerid("" + videoid);
            videoSeriesInfo.setTitle(openCourseRecommendInfo.getVideoname());
            videoSeriesInfo.setAbstracts(openCourseRecommendInfo.getSummary());
            videoSeriesInfo.setSpeakerIntroduction(openCourseRecommendInfo.getInstructors());
            videoSeriesInfo.setKeySpeaker(openCourseRecommendInfo.getLecturer());
            videoSeriesInfo.setSpeakerPosition(openCourseRecommendInfo.getPosition());
            Intent intent = new Intent(getActivity(), (Class<?>) SsvideoPlayerActivity.class);
            Bundle bundle = new Bundle();
            bundle.putSerializable("SeriesInfo", videoSeriesInfo);
            bundle.putInt("videoType", 1);
            bundle.putBoolean("canTraceAfter", true);
            bundle.putInt("moduleId", 1);
            bundle.putString("from", "opencource");
            bundle.putString("videoListUrl", String.format(C8510b0.f27859A0, Integer.valueOf(videoid)));
            intent.putExtras(bundle);
            startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: i9 */
    public static Fragment m80246i9(OpenCourseRecommendInfo openCourseRecommendInfo) {
        OpenCourseRecommendDetailFragment openCourseRecommendDetailFragment = new OpenCourseRecommendDetailFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable(f74728k, openCourseRecommendInfo);
        openCourseRecommendDetailFragment.setArguments(bundle);
        return openCourseRecommendDetailFragment;
    }

    /* renamed from: j9 */
    public final void m80247j9() {
        VideoSeriesInfo videoSeriesInfo = new VideoSeriesInfo();
        videoSeriesInfo.setSerid("" + this.f74734h.getVideoid());
        videoSeriesInfo.setTitle(this.f74734h.getVideoname());
        Intent intent = new Intent(getActivity(), (Class<?>) SsvideoPlayerActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("SeriesInfo", videoSeriesInfo);
        bundle.putInt("videoType", 1);
        bundle.putBoolean("canTraceAfter", true);
        bundle.putInt("moduleId", 1);
        bundle.putString("from", "opencource");
        bundle.putString("videoListUrl", String.format(C8510b0.f27859A0, Integer.valueOf(this.f74734h.getVideoid())));
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: k9 */
    public final void m80248k9(final String iphCover) {
        if (!C6782k.m24737l(iphCover)) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            ImageFromUrlFragment imageFromUrlFragmentM51954l9 = ImageFromUrlFragment.m51954l9(new MyImageFragment(), iphCover);
            imageFromUrlFragmentM51954l9.getArguments().putParcelable(f74728k, this.f74734h);
            childFragmentManager.beginTransaction().add(C8207R.id.flPicture, imageFromUrlFragmentM51954l9, iphCover).commit();
            C6335d.m22919d().mo22905d(f74729l, "showPicture");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        OpenCourseRecommendInfo openCourseRecommendInfo = (OpenCourseRecommendInfo) getArguments().getParcelable(f74728k);
        this.f74734h = openCourseRecommendInfo;
        m80248k9(openCourseRecommendInfo.getVideobigcover());
        this.f74735i.setText(this.f74734h.getVideoname());
        this.f74730d.setText("学校：" + this.f74734h.getCollege());
        this.f74731e.setText("讲师：" + this.f74734h.getLecturer());
        this.f74732f.setText("讲时：" + this.f74734h.getPeriod());
        this.f74733g.setText("简介：" + this.f74734h.getSummary());
        this.f74736j.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        m80247j9();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.opencourse_recommend_detail, container, false);
        this.f74735i = (TextView) viewInflate.findViewById(C8207R.id.tvRecommendTitle);
        this.f74730d = (TextView) viewInflate.findViewById(C8207R.id.tvCollegeContent);
        this.f74731e = (TextView) viewInflate.findViewById(C8207R.id.tvLecturerContent);
        this.f74732f = (TextView) viewInflate.findViewById(C8207R.id.tvPeriodContent);
        this.f74733g = (TextView) viewInflate.findViewById(C8207R.id.tvSummaryContent);
        this.f74736j = (Button) viewInflate.findViewById(C8207R.id.btnPlay);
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
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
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
