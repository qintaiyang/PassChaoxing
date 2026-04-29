package com.chaoxing.aivoiceui.p209ui.chat.panel.writing;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.data.AiWritingRequire;
import com.chaoxing.aicore.data.AiWritingType;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.panel.writing.AiWritingRequireAdapter;
import com.chaoxing.aivoiceui.p209ui.chat.panel.writing.AiWritingTypeAdapter;
import com.chaoxing.aivoiceui.p209ui.chat.panel.writing.ViewOnTouchListenerC6066a;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p006a5.C0092b;
import p912r7.C39480c;
import p912r7.InterfaceC39478a;
import p912r7.InterfaceC39479b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiWritingPanel extends RelativeLayout implements InterfaceC39478a, View.OnClickListener {

    /* renamed from: a */
    public ImageView f18270a;

    /* renamed from: b */
    public AiWritingTypeAdapter f18271b;

    /* renamed from: c */
    public AiWritingRequireAdapter f18272c;

    /* renamed from: d */
    public ViewOnTouchListenerC6066a f18273d;

    /* renamed from: e */
    public InterfaceC39479b f18274e;

    public AiWritingPanel(Context context) {
        this(context, null);
    }

    public AiWritingPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: e */
    public static String m21349e(String str, List<AiWritingRequire> list) {
        StringBuilder sb2 = new StringBuilder(str);
        for (int i11 = 0; i11 < list.size(); i11++) {
            AiWritingRequire aiWritingRequire = list.get(i11);
            String strM21351g = m21351g(aiWritingRequire);
            if (!TextUtils.isEmpty(strM21351g)) {
                sb2.append(aiWritingRequire.getName());
                sb2.append("：");
                sb2.append(strM21351g);
                sb2.append("\n");
            }
        }
        String string = sb2.toString();
        return string.endsWith("\n") ? string.substring(0, string.length() - 1) : string;
    }

    /* renamed from: h */
    public static List<AiWritingType> m21352h(AiChannelData aiChannelData) {
        List<AiWritingType> writingTypes = (aiChannelData == null || aiChannelData.getType() != AiChannelData.Type.writing) ? null : aiChannelData.getWritingTypes();
        return writingTypes != null ? new ArrayList(writingTypes) : new ArrayList();
    }

    /* renamed from: j */
    private void m21354j() {
        AiWritingType aiWritingTypeM21371q;
        if (this.f18274e == null || getVisibility() != 0 || (aiWritingTypeM21371q = this.f18271b.m21371q()) == null) {
            return;
        }
        this.f18274e.mo20632C6(aiWritingTypeM21371q.getHint());
    }

    @Override // p912r7.InterfaceC39478a
    /* renamed from: a */
    public String mo21151a(String str, int i11) {
        try {
            AiWritingType aiWritingTypeM21371q = this.f18271b.m21371q();
            m21361q(aiWritingTypeM21371q);
            return m21350f(C0092b.m378f().m385g(), str, aiWritingTypeM21371q);
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // p912r7.InterfaceC39478a
    public String getChannelId() {
        return "6";
    }

    /* renamed from: k */
    public final void m21357k(AiWritingRequire aiWritingRequire, String str) {
        this.f18272c.notifyDataSetChanged();
        this.f18273d.m21377c();
    }

    /* renamed from: l */
    public final void m21358l(View view, AiWritingRequire aiWritingRequire) {
        if (this.f18273d.m21380f()) {
            this.f18273d.m21377c();
        } else {
            this.f18273d.m21384j(view, aiWritingRequire);
        }
    }

    /* renamed from: m */
    public final void m21359m(AiWritingType aiWritingType) {
        m21360p(this.f18271b.m21370p(), aiWritingType);
        this.f18271b.notifyDataSetChanged();
        this.f18272c.m21365q(aiWritingType.getRequires());
        m21354j();
    }

    /* renamed from: q */
    public final void m21361q(AiWritingType aiWritingType) {
        if (aiWritingType == null || TextUtils.isEmpty(aiWritingType.getType()) || aiWritingType.getRequires() == null) {
            return;
        }
        WritingHistory writingHistory = new WritingHistory();
        writingHistory.setType(aiWritingType.getType());
        writingHistory.setOptions(new HashMap<>());
        for (AiWritingRequire aiWritingRequire : aiWritingType.getRequires()) {
            String strM21351g = m21351g(aiWritingRequire);
            if (!TextUtils.isEmpty(aiWritingRequire.getName()) && !TextUtils.isEmpty(strM21351g)) {
                writingHistory.getOptions().put(aiWritingRequire.getName(), strM21351g);
            }
        }
        C39480c.m160271e(writingHistory);
    }

    @Override // p912r7.InterfaceC39478a
    public void setCallback(InterfaceC39479b interfaceC39479b) {
        this.f18274e = interfaceC39479b;
    }

    public AiWritingPanel(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21353i();
    }

    /* renamed from: f */
    public static String m21350f(Context context, String str, AiWritingType aiWritingType) throws Exception {
        String id2 = aiWritingType.getId();
        if (TextUtils.equals(id2, "1")) {
            return m21349e(String.format(context.getString(C5947R.string.cxai_help_me_write_composition), str), aiWritingType.getRequires());
        }
        if (TextUtils.equals(id2, "2")) {
            return m21349e(String.format(context.getString(C5947R.string.cxai_help_me_write_thesis), str), aiWritingType.getRequires());
        }
        if (TextUtils.equals(id2, "3")) {
            return m21349e(String.format(context.getString(C5947R.string.cxai_help_me_write_speeches), str), aiWritingType.getRequires());
        }
        if (TextUtils.equals(id2, "4")) {
            return m21349e(String.format(context.getString(C5947R.string.cxai_help_me_write_poetry), str), aiWritingType.getRequires());
        }
        if (TextUtils.equals(id2, "5")) {
            return m21349e(String.format(context.getString(C5947R.string.cxai_help_me_rewrite_content), str), aiWritingType.getRequires());
        }
        return "";
    }

    /* renamed from: g */
    public static String m21351g(AiWritingRequire aiWritingRequire) {
        int selectedPos = aiWritingRequire.getSelectedPos();
        if (selectedPos >= 0 && selectedPos < aiWritingRequire.getOptions().size()) {
            return aiWritingRequire.getOptions().get(selectedPos);
        }
        return "";
    }

    /* renamed from: i */
    private void m21353i() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_panel_writing, this);
        this.f18270a = (ImageView) viewInflate.findViewById(C5947R.id.iv_writing_close);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C5947R.id.rv_writing_type);
        RecyclerView recyclerView2 = (RecyclerView) viewInflate.findViewById(C5947R.id.rv_writing_require);
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(getContext(), 0);
        flexboxLayoutManager.setFlexWrap(1);
        flexboxLayoutManager.setJustifyContent(0);
        recyclerView.setLayoutManager(flexboxLayoutManager);
        recyclerView.addItemDecoration(new AiWritingDecoration(getContext()));
        AiWritingTypeAdapter aiWritingTypeAdapter = new AiWritingTypeAdapter();
        this.f18271b = aiWritingTypeAdapter;
        recyclerView.setAdapter(aiWritingTypeAdapter);
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        AiWritingRequireAdapter aiWritingRequireAdapter = new AiWritingRequireAdapter();
        this.f18272c = aiWritingRequireAdapter;
        recyclerView2.setAdapter(aiWritingRequireAdapter);
        this.f18273d = new ViewOnTouchListenerC6066a(getContext());
        this.f18270a.setOnClickListener(this);
        this.f18271b.m21373s(new AiWritingTypeAdapter.InterfaceC6065b() { // from class: y7.b
            @Override // com.chaoxing.aivoiceui.p209ui.chat.panel.writing.AiWritingTypeAdapter.InterfaceC6065b
            /* renamed from: a */
            public final void mo21374a(AiWritingType aiWritingType) {
                this.f151025a.m21359m(aiWritingType);
            }
        });
        this.f18272c.m21366r(new AiWritingRequireAdapter.InterfaceC6063b() { // from class: y7.c
            @Override // com.chaoxing.aivoiceui.p209ui.chat.panel.writing.AiWritingRequireAdapter.InterfaceC6063b
            /* renamed from: a */
            public final void mo21367a(View view, AiWritingRequire aiWritingRequire) {
                this.f151026a.m21358l(view, aiWritingRequire);
            }
        });
        this.f18273d.m21383i(new ViewOnTouchListenerC6066a.d() { // from class: y7.d
            @Override // com.chaoxing.aivoiceui.p209ui.chat.panel.writing.ViewOnTouchListenerC6066a.d
            /* renamed from: a */
            public final void mo21389a(AiWritingRequire aiWritingRequire, String str) {
                this.f151027a.m21357k(aiWritingRequire, str);
            }
        });
    }

    /* renamed from: n */
    public static void m21355n(@NonNull AiWritingType aiWritingType, WritingHistory writingHistory) {
        List<AiWritingRequire> requires = aiWritingType.getRequires();
        if (requires != null && !requires.isEmpty()) {
            if (writingHistory != null && writingHistory.getOptions() != null) {
                for (AiWritingRequire aiWritingRequire : requires) {
                    String str = writingHistory.getOptions().get(aiWritingRequire.getName());
                    if (str != null && aiWritingRequire.getOptions() != null) {
                        int iIndexOf = aiWritingRequire.getOptions().indexOf(str);
                        if (iIndexOf < 0) {
                            iIndexOf = aiWritingRequire.getDef_checked();
                        }
                        aiWritingRequire.setSelectedPos(iIndexOf);
                    } else {
                        aiWritingRequire.setSelectedPos(aiWritingRequire.getDef_checked());
                    }
                }
                return;
            }
            for (AiWritingRequire aiWritingRequire2 : requires) {
                aiWritingRequire2.setSelectedPos(aiWritingRequire2.getDef_checked());
            }
        }
    }

    /* renamed from: o */
    public static AiWritingType m21356o(List<AiWritingType> list, WritingHistory writingHistory) {
        String type;
        AiWritingType aiWritingType = null;
        if (list.isEmpty()) {
            return null;
        }
        if (writingHistory != null) {
            type = writingHistory.getType();
        } else {
            type = null;
        }
        for (AiWritingType aiWritingType2 : list) {
            if (TextUtils.equals(aiWritingType2.getType(), type)) {
                aiWritingType2.setSelected(true);
                aiWritingType = aiWritingType2;
            } else {
                aiWritingType2.setSelected(false);
            }
        }
        if (aiWritingType == null) {
            AiWritingType aiWritingType3 = list.get(0);
            aiWritingType3.setSelected(true);
            return aiWritingType3;
        }
        m21355n(aiWritingType, writingHistory);
        return aiWritingType;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC39479b interfaceC39479b;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18270a && (interfaceC39479b = this.f18274e) != null) {
            interfaceC39479b.mo20627A8();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: p */
    public final void m21360p(List<AiWritingType> list, AiWritingType aiWritingType) {
        boolean z11;
        for (AiWritingType aiWritingType2 : list) {
            if (aiWritingType2.getRequires() != null) {
                for (AiWritingRequire aiWritingRequire : aiWritingType2.getRequires()) {
                    aiWritingRequire.setSelectedPos(aiWritingRequire.getDef_checked());
                }
            }
            if (aiWritingType2 == aiWritingType) {
                z11 = true;
            } else {
                z11 = false;
            }
            aiWritingType2.setSelected(z11);
        }
    }

    @Override // p912r7.InterfaceC39478a
    public void setData(AiChannelData aiChannelData) {
        List<AiWritingRequire> requires;
        List<AiWritingType> listM21352h = m21352h(aiChannelData);
        AiWritingType aiWritingTypeM21356o = m21356o(listM21352h, C39480c.m160269c());
        AiWritingRequireAdapter aiWritingRequireAdapter = this.f18272c;
        if (aiWritingTypeM21356o != null) {
            requires = aiWritingTypeM21356o.getRequires();
        } else {
            requires = null;
        }
        aiWritingRequireAdapter.m21365q(requires);
        this.f18271b.m21372r(listM21352h);
        m21354j();
    }
}
