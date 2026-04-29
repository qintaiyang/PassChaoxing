package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.bean.Banner;
import com.chaoxing.mobile.util.C22799v0;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p1099xu.AbstractC41484a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18533l0 extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.l0$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Banner f66975a;

        public a(final Banner val$banner) {
            this.f66975a = val$banner;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Banner banner = this.f66975a;
            if (banner != null && !C26117w.m106867s(banner.getImgLink())) {
                C22799v0.m91519a(C18533l0.this.f150820a, this.f66975a.getImgLink());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.item_note_banner;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return 800;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) {
        m72786g((Banner) parcelable, baseViewHolder, i11);
    }

    /* renamed from: g */
    public void m72786g(Banner banner, BaseViewHolder baseViewHolder, int position) {
        ImageView imageView = (ImageView) baseViewHolder.m18688t(C8207R.id.ivBanner);
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvBanner);
        if (banner == null || TextUtils.isEmpty(banner.getImgUrl())) {
            imageView.setVisibility(8);
            textView.setVisibility(0);
            textView.setText(C8207R.string.note_detail_recommend_tip);
        } else {
            imageView.setVisibility(0);
            textView.setVisibility(8);
            Context context = this.f150820a;
            String imgUrl = banner.getImgUrl();
            int i11 = C8207R.drawable.bg_img_default;
            C26119y.m106944r(context, imgUrl, imageView, i11, i11);
        }
        imageView.setOnClickListener(new a(banner));
    }
}
