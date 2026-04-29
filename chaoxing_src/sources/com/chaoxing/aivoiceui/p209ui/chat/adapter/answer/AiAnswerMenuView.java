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
import java.util.List;
import m30.InterfaceC37621c;
import p762m7.InterfaceC37685f;
import p777n5.C37876b;
import p978u5.AbstractC40454m;
import p978u5.C40453l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerMenuView extends RelativeLayout implements InterfaceC6036p, InterfaceC37621c {

    /* renamed from: a */
    public TextView f17923a;

    /* renamed from: b */
    public SwipeRecyclerView f17924b;

    /* renamed from: c */
    public ItemCommonAdapter f17925c;

    /* renamed from: d */
    public C40453l f17926d;

    public AiAnswerMenuView(Context context) {
        this(context, null);
    }

    public AiAnswerMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    private void m20961d() {
        this.f17923a.setText(C37876b.m155858c());
        this.f17924b.setVisibility(8);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        C40453l c40453l = (C40453l) abstractC40454m;
        this.f17926d = c40453l;
        m20961d();
        if (c40453l.m164437w0() == null || c40453l.m164437w0().getItems() == null) {
            return;
        }
        this.f17924b.setVisibility(0);
        String answer = c40453l.m164437w0().getAnswer();
        if (!TextUtils.isEmpty(answer)) {
            this.f17923a.setText(answer);
        }
        List<AiData.MenuItem> items = c40453l.m164437w0().getItems();
        ArrayList arrayList = new ArrayList();
        if (items.size() > 5) {
            arrayList.addAll(items.subList(0, 5));
            this.f17925c.m21046n(arrayList);
        } else {
            arrayList.addAll(items);
            this.f17925c.m21046n(arrayList);
        }
    }

    public AiAnswerMenuView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m20960b();
    }

    /* renamed from: b */
    private void m20960b() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_chat_answer_menu, this);
        this.f17923a = (TextView) viewInflate.findViewById(C5947R.id.tv_title);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) viewInflate.findViewById(C5947R.id.rv_menu);
        this.f17924b = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f17924b.addItemDecoration(new ItemCommonDecoration(getContext(), 6));
        this.f17924b.setOnItemClickListener(this);
        ItemCommonAdapter itemCommonAdapter = new ItemCommonAdapter();
        this.f17925c = itemCommonAdapter;
        this.f17924b.setAdapter(itemCommonAdapter);
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int i11) {
        C5993c.m20588a().mo4012d(getContext(), this.f17926d, (AiData.MenuItem) this.f17925c.getItem(i11));
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
    }
}
