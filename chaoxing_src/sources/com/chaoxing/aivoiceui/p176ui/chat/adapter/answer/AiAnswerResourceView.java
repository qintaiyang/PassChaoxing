package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer;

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
import com.chaoxing.aicore.persistent.message.stream.C5303c;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.C5467c;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.AiAnswerViewHolder;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemCommonAdapter;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemCommonDecoration;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.widget.AiMessageView;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import m30.c;
import p279m7.InterfaceC6246f;
import p287n5.C6291b;
import p363u5.AbstractC7384m;
import p363u5.C7389r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerResourceView extends RelativeLayout implements InterfaceC5510p, c, C5303c.a {

    /* renamed from: a */
    public TextView f16238a;

    /* renamed from: b */
    public TextView f16239b;

    /* renamed from: c */
    public SwipeRecyclerView f16240c;

    /* renamed from: d */
    public ItemCommonAdapter f16241d;

    /* renamed from: e */
    public C7389r f16242e;

    /* renamed from: f */
    public boolean f16243f;

    /* renamed from: g */
    public InterfaceC6246f f16244g;

    public AiAnswerResourceView(Context context) {
        this(context, null);
    }

    /* renamed from: k */
    private void m17757k() {
        this.f16243f = false;
        this.f16238a.setVisibility(8);
        this.f16239b.setVisibility(8);
        this.f16240c.setVisibility(8);
    }

    public AiAnswerResourceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: i */
    public static AiAnswerViewHolder m17755i(ViewParent viewParent) {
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
        this.f16239b.setVisibility(0);
        C5303c c5303cM24717s = this.f16242e.m24717s();
        if (c5303cM24717s == null) {
            this.f16239b.setText(str);
            return;
        }
        if (c5303cM24717s.m16224f()) {
            c5303cM24717s.m16236r();
            this.f16239b.setText(str);
            return;
        }
        if (this.f16242e.m24719t() == MessageStreamState.start) {
            c5303cM24717s.m16237s(str, true, true);
            this.f16242e.m24705l0(MessageStreamState.appending);
        }
        this.f16243f = true;
        c5303cM24717s.m16221c(this);
    }

    /* renamed from: a */
    public void m17758a(View view, int i9) {
        Object item = this.f16241d.getItem(i9);
        if (item instanceof AiLocalResource) {
            C5467c.m17329a().mo1979h(getContext(), this.f16242e, ((AiLocalResource) item).getResource());
        }
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5303c.a
    /* renamed from: b */
    public void mo16238b(final String str) {
        this.f16239b.post(new Runnable() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f16325a.f16239b.setText(str);
            }
        });
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5303c.a
    /* renamed from: e */
    public void mo16240e(String str) {
        this.f16239b.setText(str);
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5303c.a
    /* renamed from: h */
    public void mo16241h() {
        this.f16242e.m24705l0(MessageStreamState.end);
        AiAnswerViewHolder aiAnswerViewHolderM17755i = m17755i(getParent());
        if (aiAnswerViewHolderM17755i != null) {
            aiAnswerViewHolderM17755i.m17609J(this.f16242e);
        }
        InterfaceC6246f interfaceC6246f = this.f16244g;
        if (interfaceC6246f != null) {
            interfaceC6246f.mo17425p6(this.f16242e);
        }
    }

    public AiAnswerResourceView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17756j();
    }

    /* renamed from: j */
    private void m17756j() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_chat_answer_resource, this);
        this.f16238a = (TextView) viewInflate.findViewById(C5421R.id.tv_resource_title);
        this.f16240c = viewInflate.findViewById(C5421R.id.rv_resource);
        this.f16239b = (TextView) viewInflate.findViewById(C5421R.id.tv_resource_content);
        this.f16240c.setOnItemClickListener(this);
        this.f16240c.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f16240c.addItemDecoration(new ItemCommonDecoration(getContext(), 6));
        ItemCommonAdapter itemCommonAdapter = new ItemCommonAdapter();
        this.f16241d = itemCommonAdapter;
        itemCommonAdapter.m17797p(ItemCommonAdapter.f16289d);
        this.f16240c.setAdapter(this.f16241d);
    }

    private void setContent(AiResourceData aiResourceData) {
        String answer;
        if (TextUtils.isEmpty(aiResourceData.getAnswer())) {
            answer = C6291b.m20996c();
        } else {
            answer = aiResourceData.getAnswer();
        }
        this.f16238a.setText(answer);
        this.f16238a.setVisibility(0);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        m17757k();
        C7389r c7389r = (C7389r) abstractC7384m;
        this.f16242e = c7389r;
        this.f16244g = interfaceC6246f;
        AiResourceData aiResourceDataM24749w0 = c7389r.m24749w0();
        if (aiResourceDataM24749w0 != null && aiResourceDataM24749w0.getDataList() != null) {
            List<AiLocalResource> dataList = aiResourceDataM24749w0.getDataList();
            if (dataList.size() > 5) {
                dataList = dataList.subList(0, 5);
            }
            this.f16241d.m17795n(new ArrayList(dataList));
            this.f16240c.setVisibility(0);
            String strM24751y0 = this.f16242e.m24751y0();
            if (TextUtils.isEmpty(strM24751y0)) {
                setContent(aiResourceDataM24749w0);
            } else {
                setStreamContent(strM24751y0);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        InterfaceC6246f interfaceC6246f = this.f16244g;
        if (interfaceC6246f != null && this.f16243f && i10 > 0) {
            interfaceC6246f.mo17392R2(i10 - i12);
        }
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5303c.a
    /* renamed from: d */
    public void mo16239d() {
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
    }
}
