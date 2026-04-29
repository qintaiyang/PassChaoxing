package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.DynamicGroup;
import com.chaoxing.mobile.group.DynamicPersonInfo;
import com.chaoxing.mobile.group.DynamicRecommend;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareDynamicRecommendItemView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public View f69148a;

    /* renamed from: b */
    public TextView f69149b;

    /* renamed from: c */
    public Context f69150c;

    /* renamed from: d */
    public CircleImageView f69151d;

    /* renamed from: e */
    public TextView f69152e;

    /* renamed from: f */
    public TextView f69153f;

    /* renamed from: g */
    public DynamicRecommend f69154g;

    /* renamed from: h */
    public C24207u f69155h;

    /* renamed from: i */
    public InterfaceC18916a f69156i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicRecommendItemView$a */
    public interface InterfaceC18916a {
        /* renamed from: H8 */
        void mo67940H8(DynamicPersonInfo dynamicPersonInfo);

        /* renamed from: R6 */
        void mo67947R6(DynamicGroup dynamicGroup);

        /* renamed from: T3 */
        void mo67950T3(DynamicPersonInfo dynamicPersonInfo);

        /* renamed from: h2 */
        void mo67963h2(DynamicGroup dynamicGroup);
    }

    public ShareDynamicRecommendItemView(Context context) {
        super(context);
        m74508a(context);
    }

    /* renamed from: a */
    public final void m74508a(Context context) {
        this.f69150c = context;
        this.f69155h = C24207u.m98746M(context);
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_share_dynamic_recommendlist_item, this);
        this.f69148a = findViewById(C8207R.id.container);
        this.f69151d = (CircleImageView) findViewById(C8207R.id.ivAvatar);
        this.f69149b = (TextView) findViewById(C8207R.id.tv_name);
        this.f69152e = (TextView) findViewById(C8207R.id.tv_introduction);
        TextView textView = (TextView) findViewById(C8207R.id.tv_attention);
        this.f69153f = textView;
        textView.setOnClickListener(this);
        this.f69148a.setOnClickListener(this);
    }

    /* renamed from: b */
    public final boolean m74509b(DynamicPersonInfo dynamicPersonInfo) {
        String str = dynamicPersonInfo.getPuid() + "";
        if (!C26117w.m106867s(str) && this.f69155h.m98820h0(str) >= 1) {
            return true;
        }
        String str2 = dynamicPersonInfo.getUid() + "";
        return !C26117w.m106867s(str2) && this.f69155h.m98819g0(str2) >= 1;
    }

    public void setDynamicRecommendInfo(final DynamicRecommend recommendInfo) {
        this.f69154g = recommendInfo;
        int type = recommendInfo.getType();
        String logo = "";
        if (type == 200000001) {
            DynamicPersonInfo dynamicPersonInfo = recommendInfo.getDynamicPersonInfo();
            if (dynamicPersonInfo != null) {
                logo = dynamicPersonInfo.getPic();
                this.f69149b.setText(dynamicPersonInfo.getName());
                this.f69152e.setText(recommendInfo.getContent());
            }
            if (m74509b(dynamicPersonInfo)) {
                this.f69153f.setText("已关注");
                this.f69153f.setClickable(false);
                this.f69153f.setTextColor(-10066330);
                this.f69153f.setBackgroundResource(C8207R.drawable.bg_circle_border_ffcccccc_4);
            } else {
                this.f69153f.setText("关注");
                this.f69153f.setClickable(true);
                this.f69153f.setTextColor(-1);
                this.f69153f.setBackgroundResource(C8207R.drawable.bg_circular_bead_ff0099ff);
            }
            m74510c(logo);
            return;
        }
        if (type == 5) {
            DynamicGroup dynamicGroup = recommendInfo.getDynamicGroup();
            if (dynamicGroup != null) {
                logo = dynamicGroup.getLogo();
                this.f69149b.setText(recommendInfo.getTitle());
                this.f69152e.setText(recommendInfo.getContent());
            }
            if (dynamicGroup.isJoin()) {
                this.f69153f.setText(this.f69150c.getString(C8207R.string.grouplist_joined));
                this.f69153f.setClickable(false);
                this.f69153f.setTextColor(-10066330);
                this.f69153f.setBackgroundResource(C8207R.drawable.bg_circle_border_ffcccccc_4);
            } else {
                this.f69153f.setText(this.f69150c.getString(C8207R.string.grouplist_join));
                this.f69153f.setClickable(true);
                this.f69153f.setTextColor(-1);
                this.f69153f.setBackgroundResource(C8207R.drawable.bg_circular_bead_ff0099ff);
            }
            m74510c(logo);
        }
    }

    public void setJoinGroupListener(InterfaceC18916a joinGroupListener) {
        this.f69156i = joinGroupListener;
    }

    public ShareDynamicRecommendItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m74508a(context);
    }

    /* renamed from: c */
    public final void m74510c(String imageUrl) {
        C26119y.m106942q(getContext(), imageUrl, this.f69151d, C25727R.drawable.icon_user_head_portrait);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC18916a interfaceC18916a;
        InterfaceC18916a interfaceC18916a2;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f69153f) {
            int type = this.f69154g.getType();
            if (type == 200000001) {
                InterfaceC18916a interfaceC18916a3 = this.f69156i;
                if (interfaceC18916a3 != null) {
                    interfaceC18916a3.mo67950T3(this.f69154g.getDynamicPersonInfo());
                }
            } else if (type == 5 && (interfaceC18916a2 = this.f69156i) != null) {
                interfaceC18916a2.mo67947R6(this.f69154g.getDynamicGroup());
            }
        } else if (v11 == this.f69148a) {
            int type2 = this.f69154g.getType();
            if (type2 == 200000001) {
                InterfaceC18916a interfaceC18916a4 = this.f69156i;
                if (interfaceC18916a4 != null) {
                    interfaceC18916a4.mo67940H8(this.f69154g.getDynamicPersonInfo());
                }
            } else if (type2 == 5 && (interfaceC18916a = this.f69156i) != null) {
                interfaceC18916a.mo67963h2(this.f69154g.getDynamicGroup());
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
