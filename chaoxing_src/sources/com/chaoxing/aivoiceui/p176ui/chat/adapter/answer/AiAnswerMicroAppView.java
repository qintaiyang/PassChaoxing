package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.C5467c;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemCommonAdapter;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemCommonDecoration;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import m30.c;
import p279m7.InterfaceC6246f;
import p287n5.C6291b;
import p363u5.AbstractC7384m;
import p363u5.C7385n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerMicroAppView extends RelativeLayout implements InterfaceC5510p, c {

    /* renamed from: a */
    public TextView f16200a;

    /* renamed from: b */
    public SwipeRecyclerView f16201b;

    /* renamed from: c */
    public ItemCommonAdapter f16202c;

    /* renamed from: d */
    public C7385n f16203d;

    public AiAnswerMicroAppView(Context context) {
        this(context, null);
    }

    public AiAnswerMicroAppView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    private void m17707d() {
        this.f16200a.setText(C6291b.m20996c());
        this.f16201b.setVisibility(8);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        C7385n c7385n = (C7385n) abstractC7384m;
        this.f16203d = c7385n;
        m17707d();
        if (c7385n.m24727w0() == null || c7385n.m24727w0().getMicroApps() == null) {
            return;
        }
        this.f16201b.setVisibility(0);
        String answer = c7385n.m24727w0().getAnswer();
        if (!TextUtils.isEmpty(answer)) {
            this.f16200a.setText(answer);
        }
        this.f16202c.m17795n(new ArrayList(c7385n.m24727w0().getMicroApps()));
    }

    public AiAnswerMicroAppView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17706b();
    }

    /* renamed from: b */
    private void m17706b() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_chat_answer_micro_app, this);
        this.f16200a = (TextView) viewInflate.findViewById(C5421R.id.tv_title);
        SwipeRecyclerView swipeRecyclerViewFindViewById = viewInflate.findViewById(C5421R.id.rv_micro_app);
        this.f16201b = swipeRecyclerViewFindViewById;
        swipeRecyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f16201b.addItemDecoration(new ItemCommonDecoration(getContext(), 6));
        this.f16201b.setOnItemClickListener(this);
        ItemCommonAdapter itemCommonAdapter = new ItemCommonAdapter();
        this.f16202c = itemCommonAdapter;
        this.f16201b.setAdapter(itemCommonAdapter);
    }

    /* renamed from: a */
    public void m17708a(View view, int i9) {
        C5467c.m17329a().mo1974c(view.getContext(), this.f16203d, (AiData.MicroApp) this.f16202c.getItem(i9));
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
    }
}
