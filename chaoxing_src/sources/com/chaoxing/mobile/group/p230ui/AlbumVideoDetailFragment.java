package com.chaoxing.mobile.group.p230ui;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.LazyFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.player.StandardVideoPlayer;
import com.fanzhou.util.C26117w;
import java.io.File;
import tt.C40351b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AlbumVideoDetailFragment extends LazyFragment {

    /* renamed from: i */
    public StandardVideoPlayer f50466i;

    private void initView(View rootView) {
        this.f50466i = (StandardVideoPlayer) rootView.findViewById(C8207R.id.player);
        new C40351b().m163909p(false).m163912s(false).m163868L(true).m163878V(false).m163867K(false).m163889d(this.f50466i, CacheConfig.noCache());
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.LazyFragment
    /* renamed from: k9 */
    public View mo25923k9(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewInflate = inflater.inflate(C8207R.layout.preview_video_item, (ViewGroup) null);
        initView(viewInflate);
        return viewInflate;
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.LazyFragment
    /* renamed from: o9 */
    public void mo25932o9() {
        StandardVideoPlayer standardVideoPlayer = this.f50466i;
        if (standardVideoPlayer != null) {
            standardVideoPlayer.mo81229a();
        }
    }

    /* renamed from: r9 */
    public final void m56255r9(String videoPath) {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        ImageView imageView = new ImageView(getContext());
        ComponentCallbacks2C5403c.m17356G(this).mo17592t().mo17509k(Uri.fromFile(new File(videoPath))).m17547m1(imageView);
        relativeLayout.addView(imageView, layoutParams);
        this.f50466i.setThumbImageView(relativeLayout);
        this.f50466i.getThumbImageViewLayout().setVisibility(0);
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.LazyFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f50466i.mo81228Z();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f50466i.mo81229a();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("videoUrl");
            if (C26117w.m106865q(string)) {
                return;
            }
            m56255r9(string);
            this.f50466i.mo102275h0("file://" + string, CacheConfig.noCache(), "");
        }
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.LazyFragment
    /* renamed from: j9 */
    public void mo25922j9() {
    }
}
