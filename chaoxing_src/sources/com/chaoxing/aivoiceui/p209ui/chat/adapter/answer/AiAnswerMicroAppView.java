package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemCommonAdapter;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemCommonDecoration;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import m30.InterfaceC37621c;
import p762m7.InterfaceC37685f;
import p777n5.C37876b;
import p978u5.AbstractC40454m;
import p978u5.C40455n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerMicroAppView extends RelativeLayout implements InterfaceC6036p, InterfaceC37621c {

    /* renamed from: a */
    public TextView f17927a;

    /* renamed from: b */
    public SwipeRecyclerView f17928b;

    /* renamed from: c */
    public ItemCommonAdapter f17929c;

    /* renamed from: d */
    public C40455n f17930d;

    public AiAnswerMicroAppView(Context context) {
        this(context, null);
    }

    public AiAnswerMicroAppView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    private void m20963d() {
        this.f17927a.setText(C37876b.m155858c());
        this.f17928b.setVisibility(8);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        C40455n c40455n = (C40455n) abstractC40454m;
        this.f17930d = c40455n;
        m20963d();
        if (c40455n.m164505w0() == null || c40455n.m164505w0().getMicroApps() == null) {
            return;
        }
        this.f17928b.setVisibility(0);
        String answer = c40455n.m164505w0().getAnswer();
        if (!TextUtils.isEmpty(answer)) {
            this.f17927a.setText(answer);
        }
        this.f17929c.m21046n(new ArrayList(c40455n.m164505w0().getMicroApps()));
    }

    public AiAnswerMicroAppView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m20962b();
    }

    /* renamed from: b */
    private void m20962b() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_chat_answer_micro_app, this);
        this.f17927a = (TextView) viewInflate.findViewById(C5947R.id.tv_title);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) viewInflate.findViewById(C5947R.id.rv_micro_app);
        this.f17928b = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f17928b.addItemDecoration(new ItemCommonDecoration(getContext(), 6));
        this.f17928b.setOnItemClickListener(this);
        ItemCommonAdapter itemCommonAdapter = new ItemCommonAdapter();
        this.f17929c = itemCommonAdapter;
        this.f17928b.setAdapter(itemCommonAdapter);
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int i11) {
        C5993c.m20588a().mo4011c(view.getContext(), this.f17930d, (AiData.MicroApp) this.f17929c.getItem(i11));
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
    }
}
