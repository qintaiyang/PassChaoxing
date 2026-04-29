package com.chaoxing.gallery.album;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.gallery.C7441R;
import com.chaoxing.gallery.album.bean.Album;
import com.chaoxing.gallery.album.widget.photoview.PhotoView;
import com.chaoxing.gallery.album.widget.photoview.ViewOnTouchListenerC7476b;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p1045wb.InterfaceC41183k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AlbumPreviewImageFragment extends BaseFragment implements ViewOnTouchListenerC7476b.g, ViewOnTouchListenerC7476b.f {

    /* renamed from: f */
    public static final String f23660f = "params";

    /* renamed from: e */
    public PhotoView f23661e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C7460a();
        public Album album;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.gallery.album.AlbumPreviewImageFragment$Params$a */
        public class C7460a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel parcel) {
                return new Params(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int i11) {
                return new Params[i11];
            }
        }

        private Params() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params(Parcel parcel) {
            this.album = (Album) parcel.readParcelable(Album.class.getClassLoader());
        }

        public static Params create(Album album) {
            Params params = new Params();
            params.album = album;
            return params;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeParcelable(this.album, i11);
        }
    }

    /* renamed from: k9 */
    public static AlbumPreviewImageFragment m27689k9(Params params) {
        AlbumPreviewImageFragment albumPreviewImageFragment = new AlbumPreviewImageFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("params", params);
        albumPreviewImageFragment.setArguments(bundle);
        return albumPreviewImageFragment;
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        PhotoView photoView = (PhotoView) view.findViewById(C7441R.id.iv_preview);
        this.f23661e = photoView;
        photoView.setOnViewTapListener(this);
        this.f23661e.setOnPhotoTapListener(this);
        m27688j9();
    }

    /* renamed from: j9 */
    private void m27688j9() {
        Params params;
        if (getArguments() != null) {
            params = (Params) getArguments().getParcelable("params");
        } else {
            params = null;
        }
        if (params != null && params.album != null) {
            ComponentCallbacks2C5403c.m17356G(this).mo17592t().mo17509k(params.album.getUri()).mo17535b(new C5576h().mo18336x0(C7441R.drawable.cx_gallery_ic_album_default_image).mo18261C()).m17547m1(this.f23661e);
        }
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.ViewOnTouchListenerC7476b.g
    /* renamed from: e */
    public void mo27690e(View view, float f11, float f12) {
        if (getActivity() instanceof InterfaceC41183k) {
            ((InterfaceC41183k) getActivity()).mo27677p4();
        }
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.ViewOnTouchListenerC7476b.f
    /* renamed from: j */
    public void mo27691j(View view, float f11, float f12) {
        if (getActivity() instanceof InterfaceC41183k) {
            ((InterfaceC41183k) getActivity()).mo27677p4();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C7441R.layout.cx_gallery_fragment_album_preview_image, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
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
