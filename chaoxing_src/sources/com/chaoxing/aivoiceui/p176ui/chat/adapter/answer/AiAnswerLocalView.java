package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.data.AiLocalDataNew;
import com.chaoxing.aicore.data.AiLocalResource;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.C5467c;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemCommonAdapter;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemCommonDecoration;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import m30.c;
import p279m7.InterfaceC6246f;
import p287n5.C6291b;
import p363u5.AbstractC7384m;
import p363u5.C7382k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerLocalView extends RelativeLayout implements InterfaceC5510p, c {

    /* renamed from: a */
    public TextView f16188a;

    /* renamed from: b */
    public TextView f16189b;

    /* renamed from: c */
    public LinearLayout f16190c;

    /* renamed from: d */
    public SwipeRecyclerView f16191d;

    /* renamed from: e */
    public SwipeRecyclerView f16192e;

    /* renamed from: f */
    public ItemCommonAdapter f16193f;

    /* renamed from: g */
    public ItemCommonAdapter f16194g;

    /* renamed from: h */
    public C7382k f16195h;

    public AiAnswerLocalView(Context context) {
        this(context, null);
    }

    public AiAnswerLocalView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: e */
    private void m17701e() {
        this.f16188a.setText(C6291b.m20996c());
        this.f16191d.setVisibility(8);
        this.f16190c.setVisibility(8);
    }

    /* renamed from: a */
    public void m17702a(View view, int i9) {
        AiLocalDataNew aiLocalDataNewM24655w0 = this.f16195h.m24655w0();
        if (i9 < Math.min(aiLocalDataNewM24655w0.getDataList() == null ? 0 : aiLocalDataNewM24655w0.getDataList().size(), 2)) {
            C5467c.m17329a().mo1979h(getContext(), this.f16195h, ((AiLocalResource) this.f16193f.getItem(i9)).getResource());
        } else {
            C5467c.m17329a().mo1975d(getContext(), this.f16195h, (AiData.MenuItem) this.f16194g.getItem(i9));
        }
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        final C7382k c7382k = (C7382k) abstractC7384m;
        this.f16195h = c7382k;
        m17701e();
        if (c7382k.m24655w0() == null || c7382k.m24655w0().getDataList() == null) {
            return;
        }
        this.f16191d.setVisibility(0);
        this.f16188a.setText(TextUtils.isEmpty(c7382k.m24655w0().getAnswer()) ? C6291b.m20996c() : c7382k.m24655w0().getAnswer());
        AiLocalDataNew aiLocalDataNewM24655w0 = c7382k.m24655w0();
        int size = aiLocalDataNewM24655w0.getDataList() == null ? 0 : aiLocalDataNewM24655w0.getDataList().size();
        int size2 = aiLocalDataNewM24655w0.getOnLineDataList() == null ? 0 : aiLocalDataNewM24655w0.getOnLineDataList().size();
        int iMin = Math.min(size, 2);
        int iMin2 = Math.min(size2, 5 - iMin);
        this.f16193f.m17795n(new ArrayList((aiLocalDataNewM24655w0.getDataList() == null || aiLocalDataNewM24655w0.getDataList().isEmpty()) ? new ArrayList<>() : aiLocalDataNewM24655w0.getDataList().subList(0, iMin)));
        if (iMin2 <= 0) {
            this.f16189b.setVisibility(8);
            this.f16190c.setVisibility(8);
        } else if (c7382k.m24656x0()) {
            this.f16189b.setVisibility(8);
            this.f16190c.setVisibility(0);
        } else {
            this.f16189b.setVisibility(0);
            this.f16189b.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AiAnswerLocalView.m17699b(this.f16267a, c7382k, view);
                }
            });
        }
        this.f16194g.m17795n(new ArrayList((aiLocalDataNewM24655w0.getOnLineDataList() == null || aiLocalDataNewM24655w0.getOnLineDataList().isEmpty()) ? new ArrayList<>() : aiLocalDataNewM24655w0.getOnLineDataList().subList(0, iMin2)));
    }

    public AiAnswerLocalView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17700d();
    }

    /* renamed from: b */
    public static /* synthetic */ void m17699b(AiAnswerLocalView aiAnswerLocalView, C7382k c7382k, View view) {
        aiAnswerLocalView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        aiAnswerLocalView.f16190c.setVisibility(0);
        aiAnswerLocalView.f16189b.setVisibility(8);
        c7382k.m24658z0(true);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: d */
    private void m17700d() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_chat_answer_local, this);
        this.f16188a = (TextView) viewInflate.findViewById(C5421R.id.tv_title);
        this.f16189b = (TextView) viewInflate.findViewById(C5421R.id.tv_expand);
        this.f16191d = viewInflate.findViewById(C5421R.id.rv_local);
        this.f16192e = viewInflate.findViewById(C5421R.id.rv_online);
        this.f16190c = (LinearLayout) viewInflate.findViewById(C5421R.id.ll_online);
        this.f16191d.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f16191d.addItemDecoration(new ItemCommonDecoration(getContext(), 6));
        this.f16191d.setOnItemClickListener(this);
        ItemCommonAdapter itemCommonAdapter = new ItemCommonAdapter();
        this.f16193f = itemCommonAdapter;
        this.f16191d.setAdapter(itemCommonAdapter);
        this.f16192e.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f16192e.addItemDecoration(new ItemCommonDecoration(getContext(), 6));
        this.f16192e.setOnItemClickListener(this);
        ItemCommonAdapter itemCommonAdapter2 = new ItemCommonAdapter();
        this.f16194g = itemCommonAdapter2;
        this.f16192e.setAdapter(itemCommonAdapter2);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
    }
}
