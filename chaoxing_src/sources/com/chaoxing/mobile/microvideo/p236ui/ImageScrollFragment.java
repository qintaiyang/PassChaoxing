package com.chaoxing.mobile.microvideo.p236ui;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.fragment.LoadStateFragment;
import com.chaoxing.mobile.fragment.abstractFragment.AbstractImageScrollFragment;
import com.chaoxing.mobile.fragment.abstractFragment.ImageFromUrlFragment;
import com.chaoxing.mobile.microvideo.MicroVideoInfo;
import com.fanzhou.task.InterfaceC26057a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p015ak.C0156a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ImageScrollFragment extends AbstractImageScrollFragment<MicroVideoInfo> implements InterfaceC26057a, ViewPager.OnPageChangeListener, View.OnTouchListener, LoadStateFragment.InterfaceC13458a {

    /* renamed from: t */
    public static final String f61406t = "ImageScrollFragment";

    /* renamed from: s */
    public C0156a f61407s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class MyImageUrlFragment extends ImageFromUrlFragment {
        /* renamed from: o9 */
        public static Fragment m66652o9(MicroVideoInfo info, String imageDownloadUrl) {
            MyImageUrlFragment myImageUrlFragment = new MyImageUrlFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("videoInfo", info);
            bundle.putString(ImageFromUrlFragment.f46349f, imageDownloadUrl);
            myImageUrlFragment.setArguments(bundle);
            return myImageUrlFragment;
        }

        @Override // com.chaoxing.mobile.fragment.abstractFragment.ImageFromUrlFragment
        /* renamed from: k9 */
        public int mo51956k9() {
            return C8207R.layout.fragment_image;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewOnClickListenerC17180a.m66664e(getActivity(), (MicroVideoInfo) getArguments().getParcelable("videoInfo"));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: w9 */
    private void m66647w9() {
        C0156a c0156a = this.f61407s;
        if (c0156a != null) {
            if (!c0156a.m106460k()) {
                this.f61407s.m106455d(true);
            }
            this.f61407s.mo890t(null);
            this.f61407s = null;
        }
    }

    /* renamed from: y9 */
    public static Fragment m66648y9(FragmentManager fm2, int containerId) {
        String str = f61406t;
        Fragment fragmentFindFragmentByTag = fm2.findFragmentByTag(str);
        if (fragmentFindFragmentByTag != null) {
            C6335d.m22919d().mo22909i(str, "getInstanceAndCommit replace");
            fm2.beginTransaction().replace(containerId, fragmentFindFragmentByTag, str).commit();
            return fragmentFindFragmentByTag;
        }
        ImageScrollFragment imageScrollFragment = new ImageScrollFragment();
        C6335d.m22919d().mo22909i(str, "getInstanceAndCommit add");
        fm2.beginTransaction().add(containerId, imageScrollFragment, str).commit();
        return imageScrollFragment;
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractImageScrollFragment
    /* renamed from: r9 */
    public int mo51903r9() {
        return C8207R.layout.image_show;
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractImageScrollFragment
    /* renamed from: A9, reason: merged with bridge method [inline-methods] */
    public String mo51904s9(MicroVideoInfo pictureNewsInfo) {
        return pictureNewsInfo.getVideoName();
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractImageScrollFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        m66647w9();
        super.onDestroyView();
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractImageScrollFragment
    /* renamed from: u9 */
    public void mo51905u9() {
        m66647w9();
        C0156a c0156a = new C0156a();
        this.f61407s = c0156a;
        c0156a.mo890t(this);
        this.f61407s.m106456f(String.format(C8510b0.f27863C0, 1, 6));
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractImageScrollFragment
    /* renamed from: x9, reason: merged with bridge method [inline-methods] */
    public String mo51901p9(MicroVideoInfo recommendInfo) {
        return recommendInfo.getCover();
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractImageScrollFragment
    /* renamed from: z9, reason: merged with bridge method [inline-methods] */
    public Fragment mo51902q9(final MicroVideoInfo info, int position) {
        return MyImageUrlFragment.m66652o9(info, info.getCover());
    }
}
