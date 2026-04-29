package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.aicore.data.AiIntentData;
import com.chaoxing.aicore.data.AiIntentExtra;
import com.chaoxing.aicore.data.AiIntentListData;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.C5467c;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemCommonAdapter;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemCommonDecoration;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import m30.c;
import p021b8.C2617a;
import p279m7.InterfaceC6246f;
import p287n5.C6291b;
import p322q5.C6693a;
import p363u5.AbstractC7384m;
import p363u5.C7380i;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerIntentView extends RelativeLayout implements InterfaceC5510p, c {

    /* renamed from: a */
    public TextView f16178a;

    /* renamed from: b */
    public SwipeRecyclerView f16179b;

    /* renamed from: c */
    public RelativeLayout f16180c;

    /* renamed from: d */
    public TextView f16181d;

    /* renamed from: e */
    public LinearLayout f16182e;

    /* renamed from: f */
    public TextView f16183f;

    /* renamed from: g */
    public TextView f16184g;

    /* renamed from: h */
    public TextView f16185h;

    /* renamed from: i */
    public ItemCommonAdapter f16186i;

    /* renamed from: j */
    public C7380i f16187j;

    public AiAnswerIntentView(Context context) {
        this(context, null);
    }

    /* renamed from: g */
    public final SpannableString m17695g(int i9) {
        if (i9 != 1) {
            return i9 == 2 ? new SpannableString(getContext().getString(C5421R.string.cxai_message_cancel_send)) : new SpannableString("");
        }
        SpannableString spannableString = new SpannableString(" " + getContext().getString(C5421R.string.cxai_message_has_send));
        spannableString.setSpan(new C2617a(getContext(), C5421R.drawable.cxai_ic_intent_message_send_success), 0, 1, 33);
        return spannableString;
    }

    public AiAnswerIntentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        C7380i c7380i = (C7380i) abstractC7384m;
        this.f16187j = c7380i;
        m17696i();
        if (c7380i.m24645w0() == null) {
            return;
        }
        this.f16179b.setVisibility(0);
        String answer = c7380i.m24645w0().getAnswer();
        if (!TextUtils.isEmpty(answer)) {
            this.f16178a.setText(answer);
        }
        AiIntentListData aiIntentListDataM24645w0 = c7380i.m24645w0();
        this.f16186i.m17795n(new ArrayList(aiIntentListDataM24645w0.getData()));
        m17698k(c7380i, aiIntentListDataM24645w0.getExtra());
    }

    /* renamed from: i */
    public final void m17696i() {
        this.f16178a.setText(C6291b.m20996c());
        this.f16179b.setVisibility(8);
    }

    public AiAnswerIntentView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17692h();
    }

    /* renamed from: h */
    private void m17692h() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_chat_answer_intent, this);
        this.f16178a = (TextView) viewInflate.findViewById(C5421R.id.tv_title);
        this.f16179b = viewInflate.findViewById(C5421R.id.rv_intent);
        this.f16180c = (RelativeLayout) viewInflate.findViewById(C5421R.id.rl_send_container);
        this.f16181d = (TextView) viewInflate.findViewById(C5421R.id.tv_send_content);
        this.f16182e = (LinearLayout) viewInflate.findViewById(C5421R.id.ll_send_control);
        this.f16183f = (TextView) viewInflate.findViewById(C5421R.id.tv_send);
        this.f16184g = (TextView) viewInflate.findViewById(C5421R.id.tv_cancel_send);
        this.f16185h = (TextView) viewInflate.findViewById(C5421R.id.tv_send_result);
        this.f16183f.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f16265a.m17697j(view);
            }
        });
        this.f16184g.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f16266a.m17694e(view);
            }
        });
        this.f16179b.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f16179b.addItemDecoration(new ItemCommonDecoration(getContext(), 6));
        this.f16179b.setOnItemClickListener(this);
        ItemCommonAdapter itemCommonAdapter = new ItemCommonAdapter();
        this.f16186i = itemCommonAdapter;
        this.f16179b.setAdapter(itemCommonAdapter);
    }

    /* renamed from: a */
    public void m17693a(View view, int i9) {
        C5467c.m17329a().mo1973b(getContext(), this.f16187j, (AiIntentData) this.f16186i.getItem(i9));
    }

    /* renamed from: e */
    public final void m17694e(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        C7380i c7380i = this.f16187j;
        if (c7380i == null) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        AiIntentListData aiIntentListDataM24645w0 = c7380i.m24645w0();
        if (C6693a.f20182b.equals(aiIntentListDataM24645w0.getData().get(0).getType())) {
            aiIntentListDataM24645w0.getExtra().setState(2);
            MessageCenter.m16064q().m16069E(this.f16187j, new MessageSetting(true));
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: j */
    public final void m17697j(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        C7380i c7380i = this.f16187j;
        if (c7380i == null) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        AiIntentListData aiIntentListDataM24645w0 = c7380i.m24645w0();
        if (C6693a.f20182b.equals(aiIntentListDataM24645w0.getData().get(0).getType())) {
            aiIntentListDataM24645w0.getExtra().setState(1);
            MessageCenter.m16064q().m16069E(this.f16187j, new MessageSetting(true));
            C7910b.m26178b().mo26175y(getContext().getApplicationContext(), this.f16187j);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: k */
    public final void m17698k(C7380i c7380i, AiIntentExtra aiIntentExtra) {
        int i9;
        int i10;
        int i11 = 8;
        if (c7380i.m24645w0().getData().size() == 1 && aiIntentExtra != null) {
            this.f16180c.setVisibility(0);
            this.f16181d.setText(aiIntentExtra.getContent());
            TextView textView = this.f16181d;
            if (aiIntentExtra.getState() == 0) {
                i9 = 0;
            } else {
                i9 = 8;
            }
            textView.setVisibility(i9);
            LinearLayout linearLayout = this.f16182e;
            if (aiIntentExtra.getState() == 0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            linearLayout.setVisibility(i10);
            this.f16185h.setText(m17695g(aiIntentExtra.getState()));
            TextView textView2 = this.f16185h;
            if (aiIntentExtra.getState() != 0) {
                i11 = 0;
            }
            textView2.setVisibility(i11);
            return;
        }
        this.f16180c.setVisibility(8);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
    }
}
