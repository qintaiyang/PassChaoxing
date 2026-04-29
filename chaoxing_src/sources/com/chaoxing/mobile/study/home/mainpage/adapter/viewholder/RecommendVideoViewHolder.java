package com.chaoxing.mobile.study.home.mainpage.adapter.viewholder;

import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.RecommendType;
import com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder;
import com.chaoxing.mobile.study.home.mainpage.adapter.MainPageListAdapter;
import com.chaoxing.mobile.study.home.mainpage.bean.OtherInfo;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendVideo;
import com.chaoxing.mobile.study.home.mainpage.bean.ResourceInfo;
import com.chaoxing.mobile.study.home.mainpage.view.HomeVideoImageView;
import com.chaoxing.mobile.study.home.mainpage.view.RecommendVideoLayout;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendVideoViewHolder extends AbsHomeRecommendViewHolder {

    /* renamed from: d */
    public LinearLayout f81914d;

    /* renamed from: e */
    public AppCompatTextView f81915e;

    /* renamed from: f */
    public ImageView f81916f;

    /* renamed from: g */
    public RecommendVideoLayout f81917g;

    /* renamed from: h */
    public HomeVideoImageView f81918h;

    /* renamed from: i */
    public View f81919i;

    /* renamed from: j */
    public RelativeLayout f81920j;

    /* renamed from: k */
    public RoundedImageView f81921k;

    /* renamed from: l */
    public AppCompatTextView f81922l;

    /* renamed from: m */
    public AppCompatTextView f81923m;

    /* renamed from: n */
    public RelativeLayout f81924n;

    /* renamed from: o */
    public AppCompatTextView f81925o;

    /* renamed from: p */
    public HomeVideoImageView f81926p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommendVideoViewHolder$a */
    public class ViewOnClickListenerC22211a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f81927a;

        public ViewOnClickListenerC22211a(final RecommendData val$data) {
            this.f81927a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (RecommendVideoViewHolder.this.f81796b != null) {
                RecommendVideoViewHolder.this.f81796b.mo88683g(view, this.f81927a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommendVideoViewHolder$b */
    public class ViewOnClickListenerC22212b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f81929a;

        public ViewOnClickListenerC22212b(final RecommendData val$data) {
            this.f81929a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (RecommendVideoViewHolder.this.f81796b != null) {
                RecommendVideoViewHolder.this.f81796b.mo88677a(this.f81929a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: t */
    private void m88444t() {
        this.f81914d = (LinearLayout) this.itemView.findViewById(C8207R.id.ll_recommend_container);
        this.f81915e = (AppCompatTextView) this.itemView.findViewById(C8207R.id.tv_video_title);
        this.f81917g = (RecommendVideoLayout) this.itemView.findViewById(C8207R.id.rl_video2);
        this.f81918h = (HomeVideoImageView) this.itemView.findViewById(C8207R.id.v_top_video);
        this.f81916f = (ImageView) this.itemView.findViewById(C8207R.id.iv_del);
        this.f81919i = this.itemView.findViewById(C8207R.id.view_divider);
        this.f81920j = (RelativeLayout) this.itemView.findViewById(C8207R.id.rl_top);
        this.f81921k = (RoundedImageView) this.itemView.findViewById(C8207R.id.iv_avatar);
        this.f81922l = (AppCompatTextView) this.itemView.findViewById(C8207R.id.tv_speaker);
        this.f81923m = (AppCompatTextView) this.itemView.findViewById(C8207R.id.tv_speaker_info);
        this.f81924n = (RelativeLayout) this.itemView.findViewById(C8207R.id.rl_summary);
        this.f81925o = (AppCompatTextView) this.itemView.findViewById(C8207R.id.tv_summary);
        this.f81926p = (HomeVideoImageView) this.itemView.findViewById(C8207R.id.v_right_img);
    }

    /* renamed from: u */
    private void m88445u(RecommendData data) {
        MainPageListAdapter.InterfaceC22192b interfaceC22192b = this.f81797c;
        if (interfaceC22192b != null) {
            boolean zMo88348a = interfaceC22192b.mo88348a(data);
            this.f81915e.setTextColor(Color.parseColor(zMo88348a ? "#B1B2B3" : "#262626"));
            this.f81925o.setTextColor(Color.parseColor(zMo88348a ? "#B1B2B3" : "#7D7E80"));
        }
    }

    /* renamed from: v */
    private void m88446v(View view, RecommendData data) {
        view.setOnClickListener(new ViewOnClickListenerC22212b(data));
    }

    /* renamed from: w */
    private void m88447w(View view, RecommendData data) {
        view.setOnClickListener(new ViewOnClickListenerC22211a(data));
    }

    /* renamed from: z */
    private void m88448z(RecommendData data) {
        this.f81920j.setVisibility(0);
        C26119y.m106942q(this.f81921k.getContext(), ImageUrlBuilder.m98169l(data.getCover() == null ? "" : data.getCover().trim()).m98180k(120).m98171b(), this.f81921k, C8207R.drawable.bg_img_default);
        ResourceInfo info = data.getInfo();
        if (info != null) {
            String field1 = info.getField1() == null ? "" : info.getField1();
            String field2 = info.getField2() != null ? info.getField2() : "";
            this.f81922l.setText(field1);
            this.f81923m.setText(field2);
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder
    /* renamed from: j */
    public void mo88334j(RecommendData homeRecommend) {
        this.f81914d.setVisibility(8);
        this.f81918h.setVisibility(8);
        this.f81917g.setVisibility(8);
        this.f81920j.setVisibility(8);
        this.f81926p.setVisibility(8);
        if (homeRecommend == null) {
            return;
        }
        this.f81914d.setVisibility(0);
        this.f81920j.setClickable(false);
        m88449x(homeRecommend);
        m88447w(this.f81916f, homeRecommend);
        m88446v(this.f81920j, homeRecommend);
    }

    public RecommendVideoViewHolder(View itemView) {
        super(itemView);
        m88444t();
    }

    /* renamed from: x */
    public final void m88449x(RecommendData data) {
        m88448z(data);
        m88445u(data);
        this.f81915e.setText(data.getTitle());
        this.f81925o.setText(data.getSummary());
        if (data.getThumb() != null && !data.getThumb().isEmpty()) {
            List<String> thumb = data.getThumb();
            if (RecommendType.InterfaceC22188f.f81780d.equals(data.getStyleType())) {
                this.f81918h.setVisibility(0);
                m88450y(data, this.f81918h, (int) (C6515e.m23597b(C6515e.m23600e(this.f81918h.getContext())).getWidth() - C6514d.m23592a(this.f81918h.getContext(), 30.0f)), (int) this.f81918h.getContext().getResources().getDimension(C8207R.dimen.home_image_max_height));
            } else if (RecommendType.InterfaceC22188f.f81781e.equals(data.getStyleType())) {
                this.f81926p.setVisibility(0);
                m88450y(data, this.f81926p, (int) this.f81926p.getContext().getResources().getDimension(C8207R.dimen.home_image_one_min_width), (int) this.f81926p.getContext().getResources().getDimension(C8207R.dimen.home_image_one_min_height));
            } else {
                ArrayList arrayList = new ArrayList();
                for (String str : thumb) {
                    RecommendVideo recommendVideo = new RecommendVideo();
                    recommendVideo.setImageUrl(str);
                    OtherInfo other = data.getOther();
                    if (other != null) {
                        recommendVideo.setDuration(other.getDuration());
                    }
                    arrayList.add(recommendVideo);
                }
                this.f81917g.setImages(arrayList);
            }
        } else {
            this.f81918h.setVisibility(8);
            this.f81917g.setVisibility(8);
        }
        if (C33960f.m137127c(data.getSummary()) && this.f81926p.getVisibility() == 8) {
            this.f81924n.setVisibility(8);
        }
    }

    /* renamed from: y */
    public final void m88450y(RecommendData data, HomeVideoImageView videoView, int imageWidth, int imageHeight) {
        String duration;
        List<String> thumb = data.getThumb();
        if (thumb != null && !thumb.isEmpty()) {
            OtherInfo other = data.getOther();
            if (other.getDuration() == null) {
                duration = "";
            } else {
                duration = other.getDuration();
            }
            RecommendVideo recommendVideo = new RecommendVideo();
            recommendVideo.setImageUrl(ImageUrlBuilder.m98169l(thumb.get(0)).m98180k(imageWidth).m98174e(imageHeight).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b());
            recommendVideo.setDuration(duration);
            videoView.m88824b(recommendVideo);
        }
    }
}
