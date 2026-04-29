package com.chaoxing.mobile.study.home.mainpage.adapter.viewholder;

import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import ax.C2815a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8784t2;
import com.chaoxing.mobile.live.InterfaceC16603a3;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.live.LiveStatus;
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
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendLiveViewHolder extends AbsHomeRecommendViewHolder implements InterfaceC16603a3 {

    /* renamed from: d */
    public ImageView f81904d;

    /* renamed from: e */
    public AppCompatTextView f81905e;

    /* renamed from: f */
    public AppCompatTextView f81906f;

    /* renamed from: g */
    public AppCompatTextView f81907g;

    /* renamed from: h */
    public RoundedImageView f81908h;

    /* renamed from: i */
    public AppCompatTextView f81909i;

    /* renamed from: j */
    public ImageView f81910j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommendLiveViewHolder$a */
    public class ViewOnClickListenerC22209a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f81911a;

        public ViewOnClickListenerC22209a(final RecommendData val$data) {
            this.f81911a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (RecommendLiveViewHolder.this.f81796b != null) {
                RecommendLiveViewHolder.this.f81796b.mo88683g(view, this.f81911a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommendLiveViewHolder$b */
    public class C22210b extends C2815a<LiveParams> {
        public C22210b() {
        }
    }

    /* renamed from: r */
    private void m88436r(View itemView) {
        this.f81904d = (ImageView) itemView.findViewById(C8207R.id.iv_status_bg);
        this.f81905e = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_status);
        this.f81906f = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_title);
        this.f81907g = (AppCompatTextView) itemView.findViewById(C8207R.id.iv_time);
        this.f81908h = (RoundedImageView) itemView.findViewById(C8207R.id.iv_avatar);
        this.f81909i = (AppCompatTextView) itemView.findViewById(C8207R.id.tv_speaker);
        this.f81910j = (ImageView) itemView.findViewById(C8207R.id.iv_del);
    }

    /* renamed from: u */
    private void m88437u(View view, RecommendData data) {
        view.setOnClickListener(new ViewOnClickListenerC22209a(data));
    }

    @Override // com.chaoxing.mobile.live.InterfaceC16603a3
    /* renamed from: f */
    public void mo29278f(LiveStatus liveStatus) {
        if (liveStatus == null) {
            liveStatus = new LiveStatus();
            liveStatus.setLivestatus(-1);
        }
        int livestatus = liveStatus.getLivestatus();
        if (livestatus == 0) {
            this.f81905e.setText(C8207R.string.string_home_live_notstart);
            this.f81904d.setImageResource(C8207R.drawable.ic_home_live_notstart);
            return;
        }
        if (livestatus == 1) {
            this.f81905e.setText(C8207R.string.string_home_live_doing);
            this.f81905e.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_home_live_doing_tip, 0);
            this.f81904d.setImageResource(C8207R.drawable.ic_home_live_doing);
        } else if (livestatus == 3) {
            this.f81905e.setText(C8207R.string.string_home_live_break);
            this.f81904d.setImageResource(C8207R.drawable.ic_home_live_end);
        } else if (livestatus == 4) {
            if (liveStatus.getIfreview() == 0) {
                this.f81905e.setText(C8207R.string.string_home_live_end_back);
                this.f81904d.setImageResource(C8207R.drawable.ic_home_live_end);
            } else {
                this.f81905e.setText(C8207R.string.string_home_live_end);
                this.f81904d.setImageResource(C8207R.drawable.ic_home_live_end);
            }
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder
    /* renamed from: j */
    public void mo88334j(RecommendData data) {
        if (data == null) {
            return;
        }
        m88438s(data);
        m88439t(this.f81906f, data);
        this.f81906f.setText(data.getTitle());
        ResourceInfo info = data.getInfo();
        if (info != null) {
            this.f81907g.setText(((Object) this.f81907g.getContext().getText(C8207R.string.string_home_live_play_time)) + info.getLiveTime());
            this.f81909i.setText(info.getAuthor());
        }
        OtherInfo other = data.getOther();
        if (other != null && other.getAvatar() != null) {
            C26119y.m106942q(this.f81908h.getContext(), ImageUrlBuilder.m98169l(other.getAvatar()).m98180k(120).m98171b(), this.f81908h, C8207R.drawable.bg_img_default);
        }
        m88437u(this.f81910j, data);
    }

    /* renamed from: s */
    public final void m88438s(RecommendData data) {
        try {
            C8784t2.m34122d(this.itemView.getContext()).m34130j((LiveParams) C41243d.m166798a().m107936s(new JSONObject(data.getSourceData()).getString("content"), new C22210b().m2969g()), this);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: t */
    public final void m88439t(TextView tv2, RecommendData data) {
        MainPageListAdapter.InterfaceC22192b interfaceC22192b = this.f81797c;
        if (interfaceC22192b != null) {
            tv2.setTextColor(Color.parseColor(interfaceC22192b.mo88348a(data) ? "#B1B2B3" : "#262626"));
        }
    }

    public RecommendLiveViewHolder(View itemView) {
        super(itemView);
        m88436r(itemView);
    }
}
