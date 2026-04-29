package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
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
import p363u5.C7386o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerNotifyView extends RelativeLayout implements InterfaceC5510p, c {

    /* renamed from: a */
    public TextView f16204a;

    /* renamed from: b */
    public SwipeRecyclerView f16205b;

    /* renamed from: c */
    public ItemCommonAdapter f16206c;

    /* renamed from: d */
    public C7386o f16207d;

    public AiAnswerNotifyView(Context context) {
        this(context, null);
    }

    public AiAnswerNotifyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    private void m17710d() {
        this.f16204a.setText(C6291b.m20996c());
        this.f16205b.setVisibility(8);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        C7386o c7386o = (C7386o) abstractC7384m;
        this.f16207d = c7386o;
        m17710d();
        if (c7386o == null || c7386o.m24729w0() == null) {
            return;
        }
        this.f16205b.setVisibility(0);
        this.f16204a.setText("为您找到以下内容：");
        this.f16206c.m17795n(new ArrayList(c7386o.m24729w0()));
    }

    public AiAnswerNotifyView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17709b();
    }

    /* renamed from: b */
    private void m17709b() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_chat_answer_notify, this);
        this.f16204a = (TextView) viewInflate.findViewById(C5421R.id.tv_title);
        SwipeRecyclerView swipeRecyclerViewFindViewById = viewInflate.findViewById(C5421R.id.rv_notify);
        this.f16205b = swipeRecyclerViewFindViewById;
        swipeRecyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f16205b.addItemDecoration(new ItemCommonDecoration(getContext(), 6));
        this.f16205b.setOnItemClickListener(this);
        ItemCommonAdapter itemCommonAdapter = new ItemCommonAdapter();
        this.f16206c = itemCommonAdapter;
        this.f16205b.setAdapter(itemCommonAdapter);
    }

    /* renamed from: a */
    public void m17711a(View view, int i9) {
        C5467c.m17329a().mo1972a(getContext(), this.f16207d.m24729w0().get(i9));
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
    }
}
