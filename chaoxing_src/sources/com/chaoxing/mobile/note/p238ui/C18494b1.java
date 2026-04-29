package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendNote;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import p1099xu.AbstractC41484a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.b1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18494b1 extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: c */
    public C17328d f66569c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.b1$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecommendNote f66570a;

        public a(final RecommendNote val$recommendNote) {
            this.f66570a = val$recommendNote;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33960f.m137134j(1000L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (C18494b1.this.f66569c != null) {
                C18494b1.this.f66569c.mo67093l(this.f66570a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.item_note_recommend;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return 700;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) {
        m72536i((RecommendNote) parcelable, baseViewHolder, i11);
    }

    /* renamed from: h */
    public void m72535h(C17328d contentItemListener) {
        this.f66569c = contentItemListener;
    }

    /* renamed from: i */
    public void m72536i(RecommendNote recommendNote, BaseViewHolder baseViewHolder, int position) {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tv_note_title);
        textView.setVisibility(0);
        textView.setText(recommendNote.getTitle().trim());
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.m18688t(C8207R.id.ll_buttom_rlayout);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams();
        if (recommendNote.isEnd()) {
            baseViewHolder.m18688t(C8207R.id.viewline1).setVisibility(8);
            marginLayoutParams.bottomMargin = (int) C6514d.m23592a(this.f150820a, 50.0f);
            linearLayout.setBackgroundResource(C8207R.drawable.note_recommend_container_bottom_bg);
        } else {
            baseViewHolder.m18688t(C8207R.id.viewline1).setVisibility(0);
            marginLayoutParams.bottomMargin = (int) C6514d.m23592a(this.f150820a, 0.0f);
            linearLayout.setBackgroundColor(-526345);
        }
        RoundedImageView roundedImageView = (RoundedImageView) baseViewHolder.m18688t(C8207R.id.ivConver);
        if (recommendNote.getThumb() == null || recommendNote.getThumb().isEmpty()) {
            roundedImageView.setVisibility(8);
        } else {
            roundedImageView.setVisibility(0);
            Context context = this.f150820a;
            String str = recommendNote.getThumb().get(0);
            int i11 = C8207R.drawable.bg_img_default;
            C26119y.m106944r(context, str, roundedImageView, i11, i11);
        }
        baseViewHolder.m18688t(C8207R.id.ll_buttom_rlayout).setOnClickListener(new a(recommendNote));
    }
}
