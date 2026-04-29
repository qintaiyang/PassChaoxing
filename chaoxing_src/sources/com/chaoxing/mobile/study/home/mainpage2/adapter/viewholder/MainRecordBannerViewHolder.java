package com.chaoxing.mobile.study.home.mainpage2.adapter.viewholder;

import android.os.Parcelable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.config.bean.BannerBean;
import com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView;
import com.chaoxing.mobile.study.home.mainpage.view.banner.C22331e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p992um.InterfaceC40548b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainRecordBannerViewHolder extends RecyclerView.ViewHolder implements InterfaceC40548b {

    /* renamed from: a */
    public View f82700a;

    /* renamed from: b */
    public BannerView f82701b;

    /* renamed from: c */
    public Parcelable f82702c;

    /* renamed from: l */
    private void m89488l() {
        this.f82700a = this.itemView.findViewById(C8207R.id.view_divider);
        BannerView bannerView = (BannerView) this.itemView.findViewById(C8207R.id.view_banner);
        this.f82701b = bannerView;
        bannerView.setAspectRatio(3.4f);
        this.f82701b.setIndicatorShow(false);
        this.f82701b.setImageLoader(new C22331e());
        this.f82701b.setAutoPlay(true);
        this.f82701b.setCornerRadius((int) C6514d.m23592a(this.itemView.getContext(), 6.0f));
    }

    /* renamed from: j */
    public void m89489j(List<BannerBean> bannerList) {
        Integer num;
        if (bannerList == null || bannerList.isEmpty()) {
            this.f82700a.setVisibility(8);
            this.f82701b.m88915o();
            return;
        }
        this.f82700a.setVisibility(0);
        if (this.f82702c != null && (num = (Integer) this.f82701b.getTag()) != null && bannerList.hashCode() == num.intValue()) {
            this.f82701b.m88920t(this.f82702c);
        } else {
            this.f82701b.m88909A(m89490k(bannerList));
            this.f82701b.setTag(Integer.valueOf(bannerList.hashCode()));
        }
    }

    /* renamed from: k */
    public final List<String> m89490k(List<BannerBean> bannerList) {
        ArrayList arrayList = new ArrayList();
        Iterator<BannerBean> it = bannerList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getImgUrl());
        }
        return arrayList;
    }

    /* renamed from: m */
    public void m89491m(Parcelable state) {
        this.f82702c = state;
    }

    /* renamed from: n */
    public Parcelable m89492n() {
        return this.f82701b.m88921u();
    }

    public MainRecordBannerViewHolder(@NonNull View itemView) {
        super(itemView);
        m89488l();
    }
}
