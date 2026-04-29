package com.chaoxing.mobile.components.gallery;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.gallery.album.widget.AlbumLazyFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.player.StandardVideoPlayer;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import tt.C40351b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AlbumPreviewVideoFragment extends AlbumLazyFragment {

    /* renamed from: k */
    public static final String f36923k = "params";

    /* renamed from: i */
    public StandardVideoPlayer f36924i;

    /* renamed from: j */
    public Params f36925j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C10898a();
        public Uri uri;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.components.gallery.AlbumPreviewVideoFragment$Params$a */
        public class C10898a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel in2) {
                return new Params(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        private Params() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params(Parcel in2) {
            this.uri = (Uri) in2.readParcelable(Uri.class.getClassLoader());
        }

        public static Params create(Uri uri) {
            Params params = new Params();
            params.uri = uri;
            return params;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.uri, flags);
        }
    }

    /* renamed from: r9 */
    public static AlbumPreviewVideoFragment m41521r9(Params params) {
        AlbumPreviewVideoFragment albumPreviewVideoFragment = new AlbumPreviewVideoFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("params", params);
        albumPreviewVideoFragment.setArguments(bundle);
        return albumPreviewVideoFragment;
    }

    @Override // com.chaoxing.gallery.album.widget.AlbumLazyFragment
    /* renamed from: m9 */
    public void mo27777m9() {
        if (this.f36925j != null) {
            new C40351b().m163909p(false).m163912s(false).m163868L(true).m163878V(false).m163867K(false).m163889d(this.f36924i, CacheConfig.noCache());
            this.f36924i.mo102275h0(this.f36925j.uri.toString(), CacheConfig.noCache(), "");
        }
    }

    @Override // com.chaoxing.gallery.album.widget.AlbumLazyFragment
    /* renamed from: n9 */
    public void mo27778n9(boolean isVisible) {
        if (isVisible) {
            return;
        }
        this.f36924i.mo81229a();
    }

    @Override // com.chaoxing.gallery.album.widget.AlbumLazyFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f36924i.mo81228Z();
        super.onDestroyView();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        this.f36924i = (StandardVideoPlayer) view.findViewById(C8207R.id.player);
        m41520q9();
    }

    /* renamed from: s9 */
    public final void m41522s9(Uri videoUri) {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        ImageView imageView = new ImageView(getContext());
        ComponentCallbacks2C5403c.m17356G(this).mo17592t().mo17509k(videoUri).m17547m1(imageView);
        relativeLayout.addView(imageView, layoutParams);
        this.f36924i.setThumbImageView(relativeLayout);
        this.f36924i.getThumbImageViewLayout().setVisibility(0);
    }

    /* renamed from: q9 */
    private void m41520q9() {
        Uri uri;
        if (getArguments() != null) {
            Params params = (Params) getArguments().getParcelable("params");
            this.f36925j = params;
            if (params != null && (uri = params.uri) != null) {
                m41522s9(uri);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.cx_gallery_fragment_album_preview_video, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.gallery.album.widget.AlbumLazyFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
