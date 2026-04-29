package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.aicore.data.AiCmdData;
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
import p363u5.C7377f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerCmdView extends RelativeLayout implements InterfaceC5510p, c {

    /* renamed from: a */
    public TextView f16155a;

    /* renamed from: b */
    public SwipeRecyclerView f16156b;

    /* renamed from: c */
    public ItemCommonAdapter f16157c;

    /* renamed from: d */
    public C7377f f16158d;

    public AiAnswerCmdView(Context context) {
        this(context, null);
    }

    public AiAnswerCmdView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    private void m17659d() {
        this.f16155a.setText(C6291b.m20996c());
        this.f16155a.setVisibility(0);
        this.f16156b.setVisibility(8);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        C7377f c7377f = (C7377f) abstractC7384m;
        this.f16158d = c7377f;
        m17659d();
        AiCmdData aiCmdDataM24620w0 = c7377f.m24620w0();
        if (aiCmdDataM24620w0 == null) {
            return;
        }
        this.f16155a.setText(C5421R.string.cxai_find_following_for_you);
        if (aiCmdDataM24620w0.getAiResource() != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(aiCmdDataM24620w0);
            this.f16157c.m17795n(arrayList);
            this.f16156b.setVisibility(0);
        }
    }

    public AiAnswerCmdView(Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17658b();
    }

    /* renamed from: b */
    private void m17658b() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_chat_answer_cmd, this);
        this.f16155a = (TextView) viewInflate.findViewById(C5421R.id.tv_title);
        SwipeRecyclerView swipeRecyclerViewFindViewById = viewInflate.findViewById(C5421R.id.rv_cmd);
        this.f16156b = swipeRecyclerViewFindViewById;
        swipeRecyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f16156b.addItemDecoration(new ItemCommonDecoration(getContext(), 6));
        this.f16156b.setOnItemClickListener(this);
        ItemCommonAdapter itemCommonAdapter = new ItemCommonAdapter();
        this.f16157c = itemCommonAdapter;
        this.f16156b.setAdapter(itemCommonAdapter);
    }

    /* renamed from: a */
    public void m17660a(View view, int i9) {
        C5467c.m17329a().mo1976e(getContext(), this.f16158d);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
    }
}
