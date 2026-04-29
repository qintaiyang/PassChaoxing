package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer;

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
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemCommonAdapter;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemCommonDecoration;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import m30.InterfaceC37621c;
import p762m7.InterfaceC37685f;
import p777n5.C37876b;
import p978u5.AbstractC40454m;
import p978u5.C40452k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerLocalView extends RelativeLayout implements InterfaceC6036p, InterfaceC37621c {

    /* renamed from: a */
    public TextView f17915a;

    /* renamed from: b */
    public TextView f17916b;

    /* renamed from: c */
    public LinearLayout f17917c;

    /* renamed from: d */
    public SwipeRecyclerView f17918d;

    /* renamed from: e */
    public SwipeRecyclerView f17919e;

    /* renamed from: f */
    public ItemCommonAdapter f17920f;

    /* renamed from: g */
    public ItemCommonAdapter f17921g;

    /* renamed from: h */
    public C40452k f17922h;

    public AiAnswerLocalView(Context context) {
        this(context, null);
    }

    public AiAnswerLocalView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: e */
    private void m20959e() {
        this.f17915a.setText(C37876b.m155858c());
        this.f17918d.setVisibility(8);
        this.f17917c.setVisibility(8);
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int i11) {
        AiLocalDataNew aiLocalDataNewM164433w0 = this.f17922h.m164433w0();
        if (i11 < Math.min(aiLocalDataNewM164433w0.getDataList() == null ? 0 : aiLocalDataNewM164433w0.getDataList().size(), 2)) {
            C5993c.m20588a().mo4016h(getContext(), this.f17922h, ((AiLocalResource) this.f17920f.getItem(i11)).getResource());
        } else {
            C5993c.m20588a().mo4012d(getContext(), this.f17922h, (AiData.MenuItem) this.f17921g.getItem(i11));
        }
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        final C40452k c40452k = (C40452k) abstractC40454m;
        this.f17922h = c40452k;
        m20959e();
        if (c40452k.m164433w0() == null || c40452k.m164433w0().getDataList() == null) {
            return;
        }
        this.f17918d.setVisibility(0);
        this.f17915a.setText(TextUtils.isEmpty(c40452k.m164433w0().getAnswer()) ? C37876b.m155858c() : c40452k.m164433w0().getAnswer());
        AiLocalDataNew aiLocalDataNewM164433w0 = c40452k.m164433w0();
        int size = aiLocalDataNewM164433w0.getDataList() == null ? 0 : aiLocalDataNewM164433w0.getDataList().size();
        int size2 = aiLocalDataNewM164433w0.getOnLineDataList() == null ? 0 : aiLocalDataNewM164433w0.getOnLineDataList().size();
        int iMin = Math.min(size, 2);
        int iMin2 = Math.min(size2, 5 - iMin);
        this.f17920f.m21046n(new ArrayList((aiLocalDataNewM164433w0.getDataList() == null || aiLocalDataNewM164433w0.getDataList().isEmpty()) ? new ArrayList<>() : aiLocalDataNewM164433w0.getDataList().subList(0, iMin)));
        if (iMin2 <= 0) {
            this.f17916b.setVisibility(8);
            this.f17917c.setVisibility(8);
        } else if (c40452k.m164434x0()) {
            this.f17916b.setVisibility(8);
            this.f17917c.setVisibility(0);
        } else {
            this.f17916b.setVisibility(0);
            this.f17916b.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.aivoiceui.ui.chat.adapter.answer.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AiAnswerLocalView.m20957b(this.f17994a, c40452k, view);
                }
            });
        }
        this.f17921g.m21046n(new ArrayList((aiLocalDataNewM164433w0.getOnLineDataList() == null || aiLocalDataNewM164433w0.getOnLineDataList().isEmpty()) ? new ArrayList<>() : aiLocalDataNewM164433w0.getOnLineDataList().subList(0, iMin2)));
    }

    public AiAnswerLocalView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m20958d();
    }

    /* renamed from: b */
    public static /* synthetic */ void m20957b(AiAnswerLocalView aiAnswerLocalView, C40452k c40452k, View view) {
        aiAnswerLocalView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        aiAnswerLocalView.f17917c.setVisibility(0);
        aiAnswerLocalView.f17916b.setVisibility(8);
        c40452k.m164436z0(true);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: d */
    private void m20958d() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_chat_answer_local, this);
        this.f17915a = (TextView) viewInflate.findViewById(C5947R.id.tv_title);
        this.f17916b = (TextView) viewInflate.findViewById(C5947R.id.tv_expand);
        this.f17918d = (SwipeRecyclerView) viewInflate.findViewById(C5947R.id.rv_local);
        this.f17919e = (SwipeRecyclerView) viewInflate.findViewById(C5947R.id.rv_online);
        this.f17917c = (LinearLayout) viewInflate.findViewById(C5947R.id.ll_online);
        this.f17918d.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f17918d.addItemDecoration(new ItemCommonDecoration(getContext(), 6));
        this.f17918d.setOnItemClickListener(this);
        ItemCommonAdapter itemCommonAdapter = new ItemCommonAdapter();
        this.f17920f = itemCommonAdapter;
        this.f17918d.setAdapter(itemCommonAdapter);
        this.f17919e.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f17919e.addItemDecoration(new ItemCommonDecoration(getContext(), 6));
        this.f17919e.setOnItemClickListener(this);
        ItemCommonAdapter itemCommonAdapter2 = new ItemCommonAdapter();
        this.f17921g = itemCommonAdapter2;
        this.f17919e.setAdapter(itemCommonAdapter2);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
    }
}
