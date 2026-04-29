package com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseLazyWebFragment extends LazyFragment {

    /* renamed from: i */
    public Fragment f22069i;

    /* renamed from: j */
    public WebViewerParams f22070j;

    /* renamed from: s9 */
    public static CourseLazyWebFragment m25926s9(WebViewerParams webViewerParams) {
        CourseLazyWebFragment courseLazyWebFragment = new CourseLazyWebFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", webViewerParams);
        courseLazyWebFragment.setArguments(bundle);
        return courseLazyWebFragment;
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.LazyFragment
    /* renamed from: j9 */
    public void mo25922j9() {
        try {
            this.f22069i = WebAppViewerFragment.m93488qa(this.f22070j);
            getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_container, this.f22069i).commitAllowingStateLoss();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.LazyFragment
    /* renamed from: k9 */
    public View mo25923k9(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(C8207R.layout.fragment_course_lazy_web, container, false);
    }

    /* renamed from: r9 */
    public Fragment m25927r9() {
        return this.f22069i;
    }

    /* renamed from: t9 */
    public void m25928t9() {
        try {
            Fragment fragment = this.f22069i;
            if (fragment == null || !fragment.isAdded()) {
                return;
            }
            getChildFragmentManager().beginTransaction().remove(this.f22069i).commitAllowingStateLoss();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.LazyFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f22070j = (WebViewerParams) arguments.getParcelable("webViewerParams");
        }
    }
}
