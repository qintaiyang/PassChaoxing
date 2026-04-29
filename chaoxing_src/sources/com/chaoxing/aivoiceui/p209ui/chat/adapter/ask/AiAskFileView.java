package com.chaoxing.aivoiceui.p209ui.chat.adapter.ask;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p1149z8.C41894a;
import p762m7.InterfaceC37685f;
import p779n7.InterfaceC37884b;
import p941s4.C39982d;
import p978u5.AbstractC40454m;
import p978u5.C40443b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAskFileView extends FrameLayout implements InterfaceC37884b, View.OnClickListener {

    /* renamed from: a */
    public ImageView f18058a;

    /* renamed from: b */
    public TextView f18059b;

    /* renamed from: c */
    public TextView f18060c;

    /* renamed from: d */
    public C40443b f18061d;

    public AiAskFileView(Context context) {
        this(context, null);
    }

    public AiAskFileView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        C40443b c40443b = (C40443b) abstractC40454m;
        this.f18061d = c40443b;
        AiAgentFile aiAgentFileM164384C0 = c40443b.m164384C0();
        this.f18058a.setImageResource(C41894a.m169420b(C39982d.m162594c(aiAgentFileM164384C0.getName())));
        this.f18059b.setText(aiAgentFileM164384C0.getName());
        this.f18060c.setText(C41894a.m169419a(aiAgentFileM164384C0.getLength()));
    }

    public AiAskFileView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21065a();
    }

    /* renamed from: a */
    private void m21065a() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_chat_ask_file, this);
        this.f18058a = (ImageView) viewInflate.findViewById(C5947R.id.iv_ask_file);
        this.f18059b = (TextView) viewInflate.findViewById(C5947R.id.tv_ask_file_name);
        this.f18060c = (TextView) viewInflate.findViewById(C5947R.id.tv_ask_file_desc);
        setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        C40443b c40443b = this.f18061d;
        if (c40443b != null && c40443b.m164384C0() != null) {
            C5993c.m20588a().mo4014f(view.getContext(), this.f18061d.m164384C0());
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
    }
}
