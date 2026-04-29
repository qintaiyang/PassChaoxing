package com.chaoxing.mobile.study.home.mainpage.adapter.viewholder;

import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder;
import com.chaoxing.mobile.study.home.mainpage.adapter.MainPageListAdapter;
import com.chaoxing.mobile.study.home.mainpage.bean.OtherInfo;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import com.chaoxing.mobile.study.home.mainpage.bean.ResourceInfo;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendBookViewHolder extends AbsHomeRecommendViewHolder {

    /* renamed from: d */
    public View f81889d;

    /* renamed from: e */
    public AppCompatTextView f81890e;

    /* renamed from: f */
    public AppCompatTextView f81891f;

    /* renamed from: g */
    public ImageView f81892g;

    /* renamed from: h */
    public AppCompatTextView f81893h;

    /* renamed from: i */
    public AppCompatTextView f81894i;

    /* renamed from: j */
    public ImageView f81895j;

    /* renamed from: k */
    public View f81896k;

    /* renamed from: l */
    public RoundedImageView f81897l;

    /* renamed from: m */
    public AppCompatTextView f81898m;

    /* renamed from: n */
    public AppCompatTextView f81899n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommendBookViewHolder$a */
    public class ViewOnClickListenerC22207a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f81900a;

        public ViewOnClickListenerC22207a(final RecommendData val$data) {
            this.f81900a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (RecommendBookViewHolder.this.f81796b != null) {
                RecommendBookViewHolder.this.f81796b.mo88683g(view, this.f81900a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommendBookViewHolder$b */
    public class ViewOnClickListenerC22208b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f81902a;

        public ViewOnClickListenerC22208b(final RecommendData val$data) {
            this.f81902a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (RecommendBookViewHolder.this.f81796b != null) {
                RecommendBookViewHolder.this.f81796b.mo88677a(this.f81902a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder
    /* renamed from: j */
    public void mo88334j(RecommendData data) {
        this.f81889d.setVisibility(8);
        this.f81892g.setVisibility(8);
        this.f81896k.setVisibility(8);
        if (data == null) {
            return;
        }
        this.f81889d.setVisibility(0);
        this.f81896k.setClickable(false);
        m88428t(data);
        m88430v(data);
        this.f81890e.setText(data.getTitle());
        this.f81891f.setText(data.getSummary());
        int iM23592a = (int) C6514d.m23592a(this.itemView.getContext(), 75.0f);
        int iM23592a2 = (int) C6514d.m23592a(this.itemView.getContext(), 110.0f);
        List<String> thumb = data.getThumb();
        if (thumb != null && thumb.size() > 0) {
            C26119y.m106942q(this.itemView.getContext(), ImageUrlBuilder.m98169l(data.getThumb().get(0)).m98180k(iM23592a).m98174e(iM23592a2).m98171b(), this.f81892g, C8207R.drawable.bg_img_default);
            this.f81892g.setVisibility(0);
        }
        m88432x(this.f81895j, data);
    }

    /* renamed from: t */
    public final void m88428t(RecommendData data) {
        this.f81894i.setText("");
        if (!"AUDIO".equals(data.getResourceType())) {
            m88429u(C8207R.string.string_home_book, C8207R.drawable.bg_home_book_tag);
            this.f81894i.setText(data.getInfo2());
        } else {
            m88433y(data);
            m88429u(C8207R.string.string_home_listen, C8207R.drawable.bg_home_listen_tag);
            m88431w(this.f81896k, data);
        }
    }

    /* renamed from: u */
    public final void m88429u(int textId, int background) {
        this.f81893h.setText(textId);
        this.f81893h.setBackgroundResource(background);
    }

    /* renamed from: v */
    public final void m88430v(RecommendData data) {
        MainPageListAdapter.InterfaceC22192b interfaceC22192b = this.f81797c;
        if (interfaceC22192b != null) {
            boolean zMo88348a = interfaceC22192b.mo88348a(data);
            this.f81890e.setTextColor(Color.parseColor(zMo88348a ? "#B1B2B3" : "#262626"));
            this.f81891f.setTextColor(Color.parseColor(zMo88348a ? "#B1B2B3" : "#7D7E80"));
        }
    }

    /* renamed from: w */
    public final void m88431w(View view, RecommendData data) {
        view.setOnClickListener(new ViewOnClickListenerC22208b(data));
    }

    /* renamed from: x */
    public final void m88432x(View view, RecommendData data) {
        view.setOnClickListener(new ViewOnClickListenerC22207a(data));
    }

    /* renamed from: y */
    public final void m88433y(RecommendData data) {
        this.f81896k.setVisibility(0);
        OtherInfo other = data.getOther();
        C26119y.m106942q(this.f81896k.getContext(), ImageUrlBuilder.m98169l(other == null ? "" : other.getAvatar()).m98180k(120).m98171b(), this.f81897l, C8207R.drawable.bg_img_default);
        ResourceInfo info = data.getInfo();
        String field1 = info == null ? "" : info.getField1();
        String field2 = info != null ? info.getField2() : "";
        this.f81898m.setText(field1);
        this.f81899n.setText(field2);
    }

    public RecommendBookViewHolder(View itemView) {
        super(itemView);
        this.f81889d = itemView.findViewById(C8207R.id.ll_container);
        this.f81890e = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_title);
        this.f81891f = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_introduce);
        this.f81892g = (ImageView) itemView.findViewById(C8207R.id.iv_img);
        this.f81893h = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_tag);
        this.f81894i = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_other);
        this.f81895j = (ImageView) itemView.findViewById(C8207R.id.iv_del);
        this.f81896k = itemView.findViewById(C8207R.id.rl_top);
        this.f81897l = (RoundedImageView) itemView.findViewById(C8207R.id.iv_avatar);
        this.f81898m = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_speaker);
        this.f81899n = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_speaker_info);
    }
}
