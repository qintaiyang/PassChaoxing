package com.chaoxing.mobile.study.home.mainpage.adapter.viewholder;

import android.os.Parcelable;
import android.view.View;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder;
import com.chaoxing.mobile.study.home.mainpage.bean.ColumnData;
import com.chaoxing.mobile.study.home.mainpage.bean.ConfigInfo;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView;
import com.chaoxing.mobile.study.home.mainpage.view.banner.C22331e;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m70.C37690b;
import p992um.InterfaceC40548b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ColumnBannerViewHolder extends AbsHomeRecommendViewHolder implements InterfaceC40548b {

    /* renamed from: h */
    public static final float f81817h = 2.3f;

    /* renamed from: d */
    public BannerView f81818d;

    /* renamed from: e */
    public View f81819e;

    /* renamed from: f */
    public View f81820f;

    /* renamed from: g */
    public Parcelable f81821g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.ColumnBannerViewHolder$a */
    public class C22195a extends BannerView.C22325e {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f81822a;

        public C22195a(final RecommendData val$data) {
            this.f81822a = val$data;
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView.C22325e, com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView.InterfaceC22324d
        /* renamed from: a */
        public void mo53920a(int position) {
            RecommendData recommendData;
            if (ColumnBannerViewHolder.this.f81795a == null || (recommendData = this.f81822a) == null || recommendData.getData() == null || this.f81822a.getData().size() <= position) {
                return;
            }
            ColumnBannerViewHolder.this.f81795a.mo88672a(this.f81822a.getData().get(position));
        }
    }

    /* renamed from: r */
    private void m88358r() {
        this.f81820f = this.itemView.findViewById(C8207R.id.top_divider);
        this.f81819e = this.itemView.findViewById(C8207R.id.view_divider);
        BannerView bannerView = (BannerView) this.itemView.findViewById(C8207R.id.view_banner);
        this.f81818d = bannerView;
        bannerView.setAspectRatio(2.3f);
        this.f81818d.m88923w(8, 6);
        this.f81818d.setIndicatorNormalColor("#80FFFFFF");
        this.f81818d.setIndicatorSelectedColor("#FFFFFFFF");
        this.f81818d.setIndicatorSelectedWidth(8.0f);
        this.f81818d.setIndicatorWidth(5.0f);
        this.f81818d.setIndicatorHeight(5.0f);
        this.f81818d.setIndicatorMargin(5.0f);
        this.f81818d.setIntervalTime(C37690b.f138800r);
        this.f81818d.setImageLoader(new C22331e());
        this.f81818d.setAutoPlay(true);
        BannerView bannerView2 = this.f81818d;
        bannerView2.setCornerRadius((int) C6514d.m23592a(bannerView2.getContext(), 6.0f));
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder
    /* renamed from: k */
    public void mo88335k(Parcelable state) {
        this.f81821g = state;
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder
    /* renamed from: l */
    public Parcelable mo88336l() {
        return this.f81818d.m88921u();
    }

    /* renamed from: s */
    public final void m88359s(RecommendData data) {
        this.f81818d.setCallback(new C22195a(data));
    }

    /* renamed from: t */
    public final void m88360t(ConfigInfo config) {
        String position = (config == null || config.getPosition() == null) ? "RIGHT" : config.getPosition();
        if (C26117w.m106852d("CENTER", position)) {
            this.f81818d.m88924x(14, 0, 0, 6);
        } else if (C26117w.m106852d("LEFT", position)) {
            this.f81818d.m88924x(9, 8, 0, 6);
        } else {
            this.f81818d.m88924x(11, 0, 8, 6);
        }
    }

    public ColumnBannerViewHolder(View itemView) {
        super(itemView);
        m88358r();
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder
    /* renamed from: j */
    public void mo88334j(RecommendData data) {
        float ratio;
        Integer num;
        List<ColumnData> data2 = data.getData();
        if (data2 != null && !data2.isEmpty()) {
            m88359s(data);
            this.f81819e.setVisibility(0);
            this.f81820f.setVisibility(8);
            if (this.f81821g != null && (num = (Integer) this.f81818d.getTag()) != null && data.getData().hashCode() == num.intValue()) {
                this.f81818d.m88920t(this.f81821g);
                return;
            }
            ConfigInfo config = data.getConfig();
            if (config != null) {
                if (config.getRatio() > 0.0f) {
                    ratio = config.getRatio();
                } else {
                    ratio = 2.3f;
                }
                this.f81818d.setAspectRatio(ratio);
                this.f81818d.requestLayout();
                m88360t(config);
            }
            ArrayList arrayList = new ArrayList();
            Iterator<ColumnData> it = data2.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getInfo().getThumb());
            }
            this.f81818d.m88909A(arrayList);
            this.f81818d.setTag(Integer.valueOf(data2.hashCode()));
            return;
        }
        this.f81819e.setVisibility(8);
        this.f81820f.setVisibility(8);
        this.f81818d.m88915o();
    }
}
