package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer;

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
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemCommonAdapter;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemCommonDecoration;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import m30.InterfaceC37621c;
import p044b8.C2904a;
import p1147z6.C41879b;
import p762m7.InterfaceC37685f;
import p777n5.C37876b;
import p978u5.AbstractC40454m;
import p978u5.C40450i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerIntentView extends RelativeLayout implements InterfaceC6036p, InterfaceC37621c {

    /* renamed from: a */
    public TextView f17905a;

    /* renamed from: b */
    public SwipeRecyclerView f17906b;

    /* renamed from: c */
    public RelativeLayout f17907c;

    /* renamed from: d */
    public TextView f17908d;

    /* renamed from: e */
    public LinearLayout f17909e;

    /* renamed from: f */
    public TextView f17910f;

    /* renamed from: g */
    public TextView f17911g;

    /* renamed from: h */
    public TextView f17912h;

    /* renamed from: i */
    public ItemCommonAdapter f17913i;

    /* renamed from: j */
    public C40450i f17914j;

    public AiAnswerIntentView(Context context) {
        this(context, null);
    }

    /* renamed from: g */
    public final SpannableString m20953g(int i11) {
        if (i11 != 1) {
            return i11 == 2 ? new SpannableString(getContext().getString(C5947R.string.cxai_message_cancel_send)) : new SpannableString("");
        }
        SpannableString spannableString = new SpannableString(" " + getContext().getString(C5947R.string.cxai_message_has_send));
        spannableString.setSpan(new C2904a(getContext(), C5947R.drawable.cxai_ic_intent_message_send_success), 0, 1, 33);
        return spannableString;
    }

    public AiAnswerIntentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        C40450i c40450i = (C40450i) abstractC40454m;
        this.f17914j = c40450i;
        m20954i();
        if (c40450i.m164423w0() == null) {
            return;
        }
        this.f17906b.setVisibility(0);
        String answer = c40450i.m164423w0().getAnswer();
        if (!TextUtils.isEmpty(answer)) {
            this.f17905a.setText(answer);
        }
        AiIntentListData aiIntentListDataM164423w0 = c40450i.m164423w0();
        this.f17913i.m21046n(new ArrayList(aiIntentListDataM164423w0.getData()));
        m20956k(c40450i, aiIntentListDataM164423w0.getExtra());
    }

    /* renamed from: i */
    public final void m20954i() {
        this.f17905a.setText(C37876b.m155858c());
        this.f17906b.setVisibility(8);
    }

    public AiAnswerIntentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m20951h();
    }

    /* renamed from: h */
    private void m20951h() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_chat_answer_intent, this);
        this.f17905a = (TextView) viewInflate.findViewById(C5947R.id.tv_title);
        this.f17906b = (SwipeRecyclerView) viewInflate.findViewById(C5947R.id.rv_intent);
        this.f17907c = (RelativeLayout) viewInflate.findViewById(C5947R.id.rl_send_container);
        this.f17908d = (TextView) viewInflate.findViewById(C5947R.id.tv_send_content);
        this.f17909e = (LinearLayout) viewInflate.findViewById(C5947R.id.ll_send_control);
        this.f17910f = (TextView) viewInflate.findViewById(C5947R.id.tv_send);
        this.f17911g = (TextView) viewInflate.findViewById(C5947R.id.tv_cancel_send);
        this.f17912h = (TextView) viewInflate.findViewById(C5947R.id.tv_send_result);
        this.f17910f.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f17992a.m20955j(view);
            }
        });
        this.f17911g.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f17993a.m20952e(view);
            }
        });
        this.f17906b.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f17906b.addItemDecoration(new ItemCommonDecoration(getContext(), 6));
        this.f17906b.setOnItemClickListener(this);
        ItemCommonAdapter itemCommonAdapter = new ItemCommonAdapter();
        this.f17913i = itemCommonAdapter;
        this.f17906b.setAdapter(itemCommonAdapter);
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int i11) {
        C5993c.m20588a().mo4010b(getContext(), this.f17914j, (AiIntentData) this.f17913i.getItem(i11));
    }

    /* renamed from: e */
    public final void m20952e(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        C40450i c40450i = this.f17914j;
        if (c40450i == null) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        AiIntentListData aiIntentListDataM164423w0 = c40450i.m164423w0();
        if ("100001".equals(aiIntentListDataM164423w0.getData().get(0).getType())) {
            aiIntentListDataM164423w0.getExtra().setState(2);
            MessageCenter.m19324q().m19329E(this.f17914j, new MessageSetting(true));
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: j */
    public final void m20955j(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        C40450i c40450i = this.f17914j;
        if (c40450i == null) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        AiIntentListData aiIntentListDataM164423w0 = c40450i.m164423w0();
        if ("100001".equals(aiIntentListDataM164423w0.getData().get(0).getType())) {
            aiIntentListDataM164423w0.getExtra().setState(1);
            MessageCenter.m19324q().m19329E(this.f17914j, new MessageSetting(true));
            C41879b.m169325b().mo91653y(getContext().getApplicationContext(), this.f17914j);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: k */
    public final void m20956k(C40450i c40450i, AiIntentExtra aiIntentExtra) {
        int i11;
        int i12;
        int i13 = 8;
        if (c40450i.m164423w0().getData().size() == 1 && aiIntentExtra != null) {
            this.f17907c.setVisibility(0);
            this.f17908d.setText(aiIntentExtra.getContent());
            TextView textView = this.f17908d;
            if (aiIntentExtra.getState() == 0) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            textView.setVisibility(i11);
            LinearLayout linearLayout = this.f17909e;
            if (aiIntentExtra.getState() == 0) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            linearLayout.setVisibility(i12);
            this.f17912h.setText(m20953g(aiIntentExtra.getState()));
            TextView textView2 = this.f17912h;
            if (aiIntentExtra.getState() != 0) {
                i13 = 0;
            }
            textView2.setVisibility(i13);
            return;
        }
        this.f17907c.setVisibility(8);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
    }
}
