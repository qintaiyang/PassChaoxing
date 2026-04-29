package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.ComponentCallbacks2C5415k;
import com.chaoxing.aicore.persistent.notice.p208db.model.AiNoticeCache;
import com.chaoxing.aivoiceui.C5947R;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NotifyItemViewHolder extends ItemBaseViewHolder<AiNoticeCache> {

    /* renamed from: b */
    public final ImageView f18037b;

    /* renamed from: c */
    public final TextView f18038c;

    /* renamed from: d */
    public final TextView f18039d;

    /* renamed from: n */
    private String m21054n(long j11) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(j11));
    }

    /* renamed from: o */
    private void m21055o() {
        this.f18039d.setVisibility(8);
    }

    /* renamed from: p */
    private void m21056p(String str) {
        ComponentCallbacks2C5415k componentCallbacks2C5415kM17354E = ComponentCallbacks2C5403c.m17354E(this.f18037b.getContext());
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        componentCallbacks2C5415kM17354E.load(str).mo18336x0(C5947R.drawable.cxai_ic_resource_default).mo18337y(C5947R.drawable.cxai_ic_resource_default).m17547m1(this.f18037b);
    }

    public NotifyItemViewHolder(@NonNull View view) {
        super(view);
        this.f18037b = (ImageView) view.findViewById(C5947R.id.iv_logo);
        this.f18038c = (TextView) view.findViewById(C5947R.id.tv_title);
        this.f18039d = (TextView) view.findViewById(C5947R.id.tv_content);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo21030j(AiNoticeCache aiNoticeCache) {
        String str;
        String str2;
        m21055o();
        if (aiNoticeCache.getSourceType() == 2) {
            str = "https://mooc1.chaoxing.com/images/statistic/phone/ksNew.png";
        } else {
            str = "http://mooc1.chaoxing.com/images/statistic/phone/zyNew.png";
        }
        m21056p(str);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(aiNoticeCache.getCourseName());
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb2.append(aiNoticeCache.getTitle());
        this.f18038c.setText(sb2);
        StringBuilder sb3 = new StringBuilder();
        if (aiNoticeCache.getSourceType() == 2) {
            str2 = "考试时间：";
        } else {
            str2 = "作业时间：";
        }
        sb3.append(str2);
        sb3.append(m21054n(aiNoticeCache.getStartTime()));
        sb3.append(" 至 ");
        sb3.append(m21054n(aiNoticeCache.getEndTime()));
        if (!TextUtils.isEmpty(sb3)) {
            this.f18039d.setText(sb3);
            this.f18039d.setVisibility(0);
        }
    }
}
