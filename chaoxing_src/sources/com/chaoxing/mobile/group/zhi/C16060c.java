package com.chaoxing.mobile.group.zhi;

import android.os.Parcelable;
import android.view.LayoutInflater;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.zhi.bean.ReplyCountHeader;
import p1099xu.AbstractC41484a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.zhi.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16060c extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: c */
    public LayoutInflater f57480c;

    /* renamed from: d */
    public int f57481d;

    /* renamed from: e */
    public int f57482e;

    /* renamed from: f */
    public int f57483f;

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return 0;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.view_topic_reward_new;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) {
        m62189h((ReplyCountHeader) parcelable, baseViewHolder);
    }

    /* renamed from: g */
    public void m62188g(int count) {
        this.f57483f = count;
    }

    /* renamed from: h */
    public void m62189h(final ReplyCountHeader topicBody, BaseViewHolder baseViewHolder) {
        if (topicBody == null) {
            return;
        }
        m62192k(baseViewHolder);
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvReplyDes_count);
        topicBody.getReplyCount();
        textView.setText("回复 " + this.f57483f);
    }

    /* renamed from: i */
    public void m62190i(int from) {
        this.f57481d = from;
    }

    /* renamed from: j */
    public void m62191j(int order) {
        this.f57482e = order;
    }

    /* renamed from: k */
    public void m62192k(BaseViewHolder baseViewHolder) {
    }
}
