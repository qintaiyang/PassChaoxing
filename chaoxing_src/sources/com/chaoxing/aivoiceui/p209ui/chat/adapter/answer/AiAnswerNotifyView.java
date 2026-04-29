package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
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
import p978u5.C40456o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerNotifyView extends RelativeLayout implements InterfaceC6036p, InterfaceC37621c {

    /* renamed from: a */
    public TextView f17931a;

    /* renamed from: b */
    public SwipeRecyclerView f17932b;

    /* renamed from: c */
    public ItemCommonAdapter f17933c;

    /* renamed from: d */
    public C40456o f17934d;

    public AiAnswerNotifyView(Context context) {
        this(context, null);
    }

    public AiAnswerNotifyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    private void m20965d() {
        this.f17931a.setText(C37876b.m155858c());
        this.f17932b.setVisibility(8);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        C40456o c40456o = (C40456o) abstractC40454m;
        this.f17934d = c40456o;
        m20965d();
        if (c40456o == null || c40456o.m164507w0() == null) {
            return;
        }
        this.f17932b.setVisibility(0);
        this.f17931a.setText("为您找到以下内容：");
        this.f17933c.m21046n(new ArrayList(c40456o.m164507w0()));
    }

    public AiAnswerNotifyView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m20964b();
    }

    /* renamed from: b */
    private void m20964b() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_chat_answer_notify, this);
        this.f17931a = (TextView) viewInflate.findViewById(C5947R.id.tv_title);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) viewInflate.findViewById(C5947R.id.rv_notify);
        this.f17932b = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f17932b.addItemDecoration(new ItemCommonDecoration(getContext(), 6));
        this.f17932b.setOnItemClickListener(this);
        ItemCommonAdapter itemCommonAdapter = new ItemCommonAdapter();
        this.f17933c = itemCommonAdapter;
        this.f17932b.setAdapter(itemCommonAdapter);
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int i11) {
        C5993c.m20588a().mo4009a(getContext(), this.f17934d.m164507w0().get(i11));
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
    }
}
