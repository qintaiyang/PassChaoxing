package com.chaoxing.mobile.opencourse.p241ui;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment;
import com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndSelectBarFragment;
import com.chaoxing.mobile.opencourse.p241ui.C20275c;
import com.chaoxing.mobile.opencourse.p241ui.OpenCourseDownloadDetailFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class OpenCourseDownloadFragment extends AbstractViewPagerAndSelectBarFragment {

    /* renamed from: o */
    public static final String f74709o = "OpenCourseDownloadFragment";

    /* renamed from: m */
    public C20270a f74710m;

    /* renamed from: n */
    public List<OpenCourseDownloadDetailFragment> f74711n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseDownloadFragment$a */
    public class C20270a extends AbstractViewPagerAndRadioGroupFragment.AbstractPagerAdapter<Object> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseDownloadFragment$a$a */
        public class a implements OpenCourseDownloadDetailFragment.InterfaceC20268e {
            public a() {
            }

            @Override // com.chaoxing.mobile.opencourse.p241ui.OpenCourseDownloadDetailFragment.InterfaceC20268e
            public void onDataChanged() {
                Iterator it = OpenCourseDownloadFragment.this.f74711n.iterator();
                while (it.hasNext()) {
                    ((OpenCourseDownloadDetailFragment) it.next()).m80209E9();
                }
            }
        }

        public C20270a(FragmentManager fm2) {
            super(fm2);
            OpenCourseDownloadFragment.this.f74711n = new ArrayList();
        }

        /* renamed from: f */
        public List<OpenCourseDownloadDetailFragment> m80232f() {
            return OpenCourseDownloadFragment.this.f74711n;
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int position) {
            OpenCourseDownloadDetailFragment openCourseDownloadDetailFragment = position == 0 ? (OpenCourseDownloadDetailFragment) OpenCourseDownloadDetailFragment.m80204z9(1, OpenCourseDownloadFragment.this.m80230x9()) : (OpenCourseDownloadDetailFragment) OpenCourseDownloadDetailFragment.m80204z9(0, OpenCourseDownloadFragment.this.m80230x9());
            openCourseDownloadDetailFragment.m80207C9(new a());
            OpenCourseDownloadFragment.this.f74711n.add(openCourseDownloadDetailFragment);
            return openCourseDownloadDetailFragment;
        }
    }

    /* renamed from: y9 */
    public static Fragment m80226y9(int module) {
        OpenCourseDownloadFragment openCourseDownloadFragment = new OpenCourseDownloadFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("module", module);
        openCourseDownloadFragment.setArguments(bundle);
        return openCourseDownloadFragment;
    }

    /* renamed from: A9 */
    public void m80227A9(C20275c.c selectedCallBack) {
        this.f74710m.m80232f().get(this.f46335e.getCurrentItem()).m80208D9(selectedCallBack);
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment
    /* renamed from: k9 */
    public int mo51940k9() {
        return C8207R.color.white;
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment
    /* renamed from: l9 */
    public int mo51941l9() {
        return C8207R.layout.fragment_opencourse_download;
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment
    /* renamed from: n9 */
    public AbstractViewPagerAndRadioGroupFragment.AbstractPagerAdapter<?> mo51943n9(Fragment fragment) {
        C20270a c20270a = new C20270a(fragment.getChildFragmentManager());
        this.f74710m = c20270a;
        return c20270a;
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment
    /* renamed from: p9 */
    public int mo51945p9() {
        return C8207R.color.normal_blue;
    }

    /* renamed from: v9 */
    public boolean m80228v9() {
        return this.f74710m.m80232f().get(this.f46335e.getCurrentItem()).m80214t9();
    }

    /* renamed from: w9 */
    public void m80229w9() {
        this.f74710m.m80232f().get(this.f46335e.getCurrentItem()).m80215u9();
    }

    /* renamed from: z9 */
    public void m80231z9(boolean editMode) {
        this.f74710m.m80232f().get(this.f46335e.getCurrentItem()).m80206B9(editMode);
        this.f46343j.setVisibility(editMode ? 8 : 0);
        this.f46335e.setForbidenScroll(editMode);
    }

    /* renamed from: x9 */
    public final int m80230x9() {
        return getArguments().getInt("module");
    }
}
