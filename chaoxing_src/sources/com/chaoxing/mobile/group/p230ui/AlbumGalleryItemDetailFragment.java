package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.widget.PhotoView;
import com.chaoxing.mobile.group.widget.ViewOnTouchListenerC16009g;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p1135yv.C41774a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AlbumGalleryItemDetailFragment extends Fragment {

    /* renamed from: d */
    public String f50378d;

    /* renamed from: e */
    public PhotoView f50379e;

    /* renamed from: f */
    public ProgressBar f50380f;

    /* renamed from: g */
    public C41774a f50381g;

    /* renamed from: h */
    public InterfaceC14564c f50382h;

    /* renamed from: i */
    public Activity f50383i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumGalleryItemDetailFragment$a */
    public class C14562a implements ViewOnTouchListenerC16009g.f {
        public C14562a() {
        }

        @Override // com.chaoxing.mobile.group.widget.ViewOnTouchListenerC16009g.f
        /* renamed from: j */
        public void mo56196j(View view, float x11, float y11) {
            if (AlbumGalleryItemDetailFragment.this.f50382h != null) {
                AlbumGalleryItemDetailFragment.this.f50382h.mo56198a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumGalleryItemDetailFragment$b */
    public class C14563b implements ViewOnTouchListenerC16009g.g {
        public C14563b() {
        }

        @Override // com.chaoxing.mobile.group.widget.ViewOnTouchListenerC16009g.g
        /* renamed from: e */
        public void mo56197e(View view, float x11, float y11) {
            if (AlbumGalleryItemDetailFragment.this.f50382h != null) {
                AlbumGalleryItemDetailFragment.this.f50382h.mo56199b();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AlbumGalleryItemDetailFragment$c */
    public interface InterfaceC14564c {
        /* renamed from: a */
        void mo56198a();

        /* renamed from: b */
        void mo56199b();
    }

    /* renamed from: k9 */
    public static AlbumGalleryItemDetailFragment m56193k9(String imageUrl) {
        AlbumGalleryItemDetailFragment albumGalleryItemDetailFragment = new AlbumGalleryItemDetailFragment();
        Bundle bundle = new Bundle();
        bundle.putString("url", imageUrl);
        albumGalleryItemDetailFragment.setArguments(bundle);
        return albumGalleryItemDetailFragment;
    }

    /* renamed from: j9 */
    public void m56194j9(final String url) {
        if (url.startsWith("file://")) {
            ComponentCallbacks2C5403c.m17352C(this.f50383i).load(url).m17547m1(this.f50379e);
        } else {
            C26119y.m106942q(this.f50383i, url, this.f50379e, C8207R.drawable.bg_img_default);
        }
    }

    /* renamed from: l9 */
    public void m56195l9(InterfaceC14564c listener) {
        this.f50382h = listener;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m56194j9(this.f50378d);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String string;
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            string = getArguments().getString("url");
        } else {
            string = null;
        }
        this.f50378d = string;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.preview_photo_item, container, false);
        this.f50383i = getActivity();
        this.f50379e = (PhotoView) viewInflate.findViewById(C8207R.id.mPhotoView);
        this.f50380f = (ProgressBar) viewInflate.findViewById(C8207R.id.pbLoading);
        this.f50379e.setOnPhotoTapListener(new C14562a());
        this.f50379e.setOnViewTapListener(new C14563b());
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
