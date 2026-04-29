package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.bumptech.glide.ComponentCallbacks2C4889k;
import com.chaoxing.aicore.persistent.notice.p175db.model.AiNoticeCache;
import com.chaoxing.aivoiceui.C5421R;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NotifyItemViewHolder extends ItemBaseViewHolder<AiNoticeCache> {

    /* renamed from: b */
    public final ImageView f16310b;

    /* renamed from: c */
    public final TextView f16311c;

    /* renamed from: d */
    public final TextView f16312d;

    /* renamed from: n */
    private String m17803n(long j9) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(j9));
    }

    /* renamed from: o */
    private void m17804o() {
        this.f16312d.setVisibility(8);
    }

    /* renamed from: p */
    private void m17805p(String str) {
        ComponentCallbacks2C4889k componentCallbacks2C4889kM14084E = ComponentCallbacks2C4877c.m14084E(this.f16310b.getContext());
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        componentCallbacks2C4889kM14084E.load(str).m15066x0(C5421R.drawable.cxai_ic_resource_default).m15067y(C5421R.drawable.cxai_ic_resource_default).m14277m1(this.f16310b);
    }

    public NotifyItemViewHolder(@NonNull View view) {
        super(view);
        this.f16310b = (ImageView) view.findViewById(C5421R.id.iv_logo);
        this.f16311c = (TextView) view.findViewById(C5421R.id.tv_title);
        this.f16312d = (TextView) view.findViewById(C5421R.id.tv_content);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo17779j(AiNoticeCache aiNoticeCache) {
        String str;
        String str2;
        m17804o();
        if (aiNoticeCache.getSourceType() == 2) {
            str = "https://mooc1.chaoxing.com/images/statistic/phone/ksNew.png";
        } else {
            str = "http://mooc1.chaoxing.com/images/statistic/phone/zyNew.png";
        }
        m17805p(str);
        StringBuilder sb = new StringBuilder();
        sb.append(aiNoticeCache.getCourseName());
        sb.append("-");
        sb.append(aiNoticeCache.getTitle());
        this.f16311c.setText(sb);
        StringBuilder sb2 = new StringBuilder();
        if (aiNoticeCache.getSourceType() == 2) {
            str2 = "考试时间：";
        } else {
            str2 = "作业时间：";
        }
        sb2.append(str2);
        sb2.append(m17803n(aiNoticeCache.getStartTime()));
        sb2.append(" 至 ");
        sb2.append(m17803n(aiNoticeCache.getEndTime()));
        if (!TextUtils.isEmpty(sb2)) {
            this.f16312d.setText(sb2);
            this.f16312d.setVisibility(0);
        }
    }
}
