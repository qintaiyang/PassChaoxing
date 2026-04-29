package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.aicore.data.AiCmdData;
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
import p978u5.C40447f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerCmdView extends RelativeLayout implements InterfaceC6036p, InterfaceC37621c {

    /* renamed from: a */
    public TextView f17882a;

    /* renamed from: b */
    public SwipeRecyclerView f17883b;

    /* renamed from: c */
    public ItemCommonAdapter f17884c;

    /* renamed from: d */
    public C40447f f17885d;

    public AiAnswerCmdView(Context context) {
        this(context, null);
    }

    public AiAnswerCmdView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    private void m20918d() {
        this.f17882a.setText(C37876b.m155858c());
        this.f17882a.setVisibility(0);
        this.f17883b.setVisibility(8);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        C40447f c40447f = (C40447f) abstractC40454m;
        this.f17885d = c40447f;
        m20918d();
        AiCmdData aiCmdDataM164398w0 = c40447f.m164398w0();
        if (aiCmdDataM164398w0 == null) {
            return;
        }
        this.f17882a.setText(C5947R.string.cxai_find_following_for_you);
        if (aiCmdDataM164398w0.getAiResource() != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(aiCmdDataM164398w0);
            this.f17884c.m21046n(arrayList);
            this.f17883b.setVisibility(0);
        }
    }

    public AiAnswerCmdView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m20917b();
    }

    /* renamed from: b */
    private void m20917b() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_chat_answer_cmd, this);
        this.f17882a = (TextView) viewInflate.findViewById(C5947R.id.tv_title);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) viewInflate.findViewById(C5947R.id.rv_cmd);
        this.f17883b = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f17883b.addItemDecoration(new ItemCommonDecoration(getContext(), 6));
        this.f17883b.setOnItemClickListener(this);
        ItemCommonAdapter itemCommonAdapter = new ItemCommonAdapter();
        this.f17884c = itemCommonAdapter;
        this.f17883b.setAdapter(itemCommonAdapter);
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int i11) {
        C5993c.m20588a().mo4013e(getContext(), this.f17885d);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
    }
}
