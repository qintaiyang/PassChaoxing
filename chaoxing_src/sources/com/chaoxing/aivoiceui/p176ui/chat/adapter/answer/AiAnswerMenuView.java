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
import java.util.List;
import m30.c;
import p279m7.InterfaceC6246f;
import p287n5.C6291b;
import p363u5.AbstractC7384m;
import p363u5.C7383l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerMenuView extends RelativeLayout implements InterfaceC5510p, c {

    /* renamed from: a */
    public TextView f16196a;

    /* renamed from: b */
    public SwipeRecyclerView f16197b;

    /* renamed from: c */
    public ItemCommonAdapter f16198c;

    /* renamed from: d */
    public C7383l f16199d;

    public AiAnswerMenuView(Context context) {
        this(context, null);
    }

    public AiAnswerMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    private void m17704d() {
        this.f16196a.setText(C6291b.m20996c());
        this.f16197b.setVisibility(8);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        C7383l c7383l = (C7383l) abstractC7384m;
        this.f16199d = c7383l;
        m17704d();
        if (c7383l.m24659w0() == null || c7383l.m24659w0().getItems() == null) {
            return;
        }
        this.f16197b.setVisibility(0);
        String answer = c7383l.m24659w0().getAnswer();
        if (!TextUtils.isEmpty(answer)) {
            this.f16196a.setText(answer);
        }
        List<AiData.MenuItem> items = c7383l.m24659w0().getItems();
        ArrayList arrayList = new ArrayList();
        if (items.size() > 5) {
            arrayList.addAll(items.subList(0, 5));
            this.f16198c.m17795n(arrayList);
        } else {
            arrayList.addAll(items);
            this.f16198c.m17795n(arrayList);
        }
    }

    public AiAnswerMenuView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17703b();
    }

    /* renamed from: b */
    private void m17703b() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_chat_answer_menu, this);
        this.f16196a = (TextView) viewInflate.findViewById(C5421R.id.tv_title);
        SwipeRecyclerView swipeRecyclerViewFindViewById = viewInflate.findViewById(C5421R.id.rv_menu);
        this.f16197b = swipeRecyclerViewFindViewById;
        swipeRecyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f16197b.addItemDecoration(new ItemCommonDecoration(getContext(), 6));
        this.f16197b.setOnItemClickListener(this);
        ItemCommonAdapter itemCommonAdapter = new ItemCommonAdapter();
        this.f16198c = itemCommonAdapter;
        this.f16197b.setAdapter(itemCommonAdapter);
    }

    /* renamed from: a */
    public void m17705a(View view, int i9) {
        C5467c.m17329a().mo1975d(getContext(), this.f16199d, (AiData.MenuItem) this.f16198c.getItem(i9));
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
    }
}
