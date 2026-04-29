package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.data.AiLocalResource;
import com.chaoxing.aicore.data.AiResourceData;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.persistent.message.stream.C5829c;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.AiAnswerViewHolder;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemCommonAdapter;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemCommonDecoration;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.widget.AiMessageView;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import m30.InterfaceC37621c;
import p762m7.InterfaceC37685f;
import p777n5.C37876b;
import p978u5.AbstractC40454m;
import p978u5.C40459r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerResourceView extends RelativeLayout implements InterfaceC6036p, InterfaceC37621c, C5829c.a {

    /* renamed from: a */
    public TextView f17965a;

    /* renamed from: b */
    public TextView f17966b;

    /* renamed from: c */
    public SwipeRecyclerView f17967c;

    /* renamed from: d */
    public ItemCommonAdapter f17968d;

    /* renamed from: e */
    public C40459r f17969e;

    /* renamed from: f */
    public boolean f17970f;

    /* renamed from: g */
    public InterfaceC37685f f17971g;

    public AiAnswerResourceView(Context context) {
        this(context, null);
    }

    /* renamed from: k */
    private void m21010k() {
        this.f17970f = false;
        this.f17965a.setVisibility(8);
        this.f17966b.setVisibility(8);
        this.f17967c.setVisibility(8);
    }

    public AiAnswerResourceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: i */
    public static AiAnswerViewHolder m21008i(ViewParent viewParent) {
        if (!(viewParent instanceof AiMessageView)) {
            return null;
        }
        RecyclerView.ViewHolder viewHolder = ((AiMessageView) viewParent).getViewHolder();
        if (viewHolder instanceof AiAnswerViewHolder) {
            return (AiAnswerViewHolder) viewHolder;
        }
        return null;
    }

    private void setStreamContent(String str) {
        this.f17966b.setVisibility(0);
        C5829c c5829cM164495s = this.f17969e.m164495s();
        if (c5829cM164495s == null) {
            this.f17966b.setText(str);
            return;
        }
        if (c5829cM164495s.m19484f()) {
            c5829cM164495s.m19496r();
            this.f17966b.setText(str);
            return;
        }
        if (this.f17969e.m164497t() == MessageStreamState.start) {
            c5829cM164495s.m19497s(str, true, true);
            this.f17969e.m164483l0(MessageStreamState.appending);
        }
        this.f17970f = true;
        c5829cM164495s.m19481c(this);
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int i11) {
        Object item = this.f17968d.getItem(i11);
        if (item instanceof AiLocalResource) {
            C5993c.m20588a().mo4016h(getContext(), this.f17969e, ((AiLocalResource) item).getResource());
        }
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5829c.a
    /* renamed from: b */
    public void mo19498b(final String str) {
        this.f17966b.post(new Runnable() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f18052a.f17966b.setText(str);
            }
        });
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5829c.a
    /* renamed from: e */
    public void mo19500e(String str) {
        this.f17966b.setText(str);
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5829c.a
    /* renamed from: h */
    public void mo19501h() {
        this.f17969e.m164483l0(MessageStreamState.end);
        AiAnswerViewHolder aiAnswerViewHolderM21008i = m21008i(getParent());
        if (aiAnswerViewHolderM21008i != null) {
            aiAnswerViewHolderM21008i.m20868J(this.f17969e);
        }
        InterfaceC37685f interfaceC37685f = this.f17971g;
        if (interfaceC37685f != null) {
            interfaceC37685f.mo20684p6(this.f17969e);
        }
    }

    public AiAnswerResourceView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21009j();
    }

    /* renamed from: j */
    private void m21009j() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_chat_answer_resource, this);
        this.f17965a = (TextView) viewInflate.findViewById(C5947R.id.tv_resource_title);
        this.f17967c = (SwipeRecyclerView) viewInflate.findViewById(C5947R.id.rv_resource);
        this.f17966b = (TextView) viewInflate.findViewById(C5947R.id.tv_resource_content);
        this.f17967c.setOnItemClickListener(this);
        this.f17967c.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f17967c.addItemDecoration(new ItemCommonDecoration(getContext(), 6));
        ItemCommonAdapter itemCommonAdapter = new ItemCommonAdapter();
        this.f17968d = itemCommonAdapter;
        itemCommonAdapter.m21048p(ItemCommonAdapter.f18016d);
        this.f17967c.setAdapter(this.f17968d);
    }

    private void setContent(AiResourceData aiResourceData) {
        String answer;
        if (TextUtils.isEmpty(aiResourceData.getAnswer())) {
            answer = C37876b.m155858c();
        } else {
            answer = aiResourceData.getAnswer();
        }
        this.f17965a.setText(answer);
        this.f17965a.setVisibility(0);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        m21010k();
        C40459r c40459r = (C40459r) abstractC40454m;
        this.f17969e = c40459r;
        this.f17971g = interfaceC37685f;
        AiResourceData aiResourceDataM164527w0 = c40459r.m164527w0();
        if (aiResourceDataM164527w0 != null && aiResourceDataM164527w0.getDataList() != null) {
            List<AiLocalResource> dataList = aiResourceDataM164527w0.getDataList();
            if (dataList.size() > 5) {
                dataList = dataList.subList(0, 5);
            }
            this.f17968d.m21046n(new ArrayList(dataList));
            this.f17967c.setVisibility(0);
            String strM164529y0 = this.f17969e.m164529y0();
            if (TextUtils.isEmpty(strM164529y0)) {
                setContent(aiResourceDataM164527w0);
            } else {
                setStreamContent(strM164529y0);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        InterfaceC37685f interfaceC37685f = this.f17971g;
        if (interfaceC37685f != null && this.f17970f && i12 > 0) {
            interfaceC37685f.mo20651R2(i12 - i14);
        }
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5829c.a
    /* renamed from: d */
    public void mo19499d() {
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
    }
}
