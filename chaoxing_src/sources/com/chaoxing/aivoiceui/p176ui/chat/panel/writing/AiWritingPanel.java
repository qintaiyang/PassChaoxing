package com.chaoxing.aivoiceui.p176ui.chat.panel.writing;

import a5.b;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.geofence.GeoFence;
import com.chaoxing.aicore.data.AiWritingRequire;
import com.chaoxing.aicore.data.AiWritingType;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.panel.writing.AiWritingRequireAdapter;
import com.chaoxing.aivoiceui.p176ui.chat.panel.writing.AiWritingTypeAdapter;
import com.chaoxing.aivoiceui.p176ui.chat.panel.writing.ViewOnTouchListenerC5540a;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p334r7.C6775c;
import p334r7.InterfaceC6773a;
import p334r7.InterfaceC6774b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiWritingPanel extends RelativeLayout implements InterfaceC6773a, View.OnClickListener {

    /* renamed from: a */
    public ImageView f16543a;

    /* renamed from: b */
    public AiWritingTypeAdapter f16544b;

    /* renamed from: c */
    public AiWritingRequireAdapter f16545c;

    /* renamed from: d */
    public ViewOnTouchListenerC5540a f16546d;

    /* renamed from: e */
    public InterfaceC6774b f16547e;

    public AiWritingPanel(Context context) {
        this(context, null);
    }

    public AiWritingPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: e */
    public static String m18099e(String str, List<AiWritingRequire> list) {
        StringBuilder sb = new StringBuilder(str);
        for (int i9 = 0; i9 < list.size(); i9++) {
            AiWritingRequire aiWritingRequire = list.get(i9);
            String strM18101g = m18101g(aiWritingRequire);
            if (!TextUtils.isEmpty(strM18101g)) {
                sb.append(aiWritingRequire.getName());
                sb.append("：");
                sb.append(strM18101g);
                sb.append("\n");
            }
        }
        String string = sb.toString();
        return string.endsWith("\n") ? string.substring(0, string.length() - 1) : string;
    }

    /* renamed from: h */
    public static List<AiWritingType> m18102h(AiChannelData aiChannelData) {
        List<AiWritingType> writingTypes = (aiChannelData == null || aiChannelData.getType() != AiChannelData.Type.writing) ? null : aiChannelData.getWritingTypes();
        return writingTypes != null ? new ArrayList(writingTypes) : new ArrayList();
    }

    /* renamed from: j */
    private void m18104j() {
        AiWritingType aiWritingTypeM18121q;
        if (this.f16547e == null || getVisibility() != 0 || (aiWritingTypeM18121q = this.f16544b.m18121q()) == null) {
            return;
        }
        this.f16547e.mo17373C6(aiWritingTypeM18121q.getHint());
    }

    @Override // p334r7.InterfaceC6773a
    /* renamed from: a */
    public String mo17900a(String str, int i9) {
        try {
            AiWritingType aiWritingTypeM18121q = this.f16544b.m18121q();
            m18111q(aiWritingTypeM18121q);
            return m18100f(b.f().g(), str, aiWritingTypeM18121q);
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // p334r7.InterfaceC6773a
    public String getChannelId() {
        return AiChannelData.channel_writing;
    }

    /* renamed from: k */
    public final void m18107k(AiWritingRequire aiWritingRequire, String str) {
        this.f16545c.notifyDataSetChanged();
        this.f16546d.m18127c();
    }

    /* renamed from: l */
    public final void m18108l(View view, AiWritingRequire aiWritingRequire) {
        if (this.f16546d.m18130f()) {
            this.f16546d.m18127c();
        } else {
            this.f16546d.m18134j(view, aiWritingRequire);
        }
    }

    /* renamed from: m */
    public final void m18109m(AiWritingType aiWritingType) {
        m18110p(this.f16544b.m18120p(), aiWritingType);
        this.f16544b.notifyDataSetChanged();
        this.f16545c.m18115q(aiWritingType.getRequires());
        m18104j();
    }

    /* renamed from: q */
    public final void m18111q(AiWritingType aiWritingType) {
        if (aiWritingType == null || TextUtils.isEmpty(aiWritingType.getType()) || aiWritingType.getRequires() == null) {
            return;
        }
        WritingHistory writingHistory = new WritingHistory();
        writingHistory.setType(aiWritingType.getType());
        writingHistory.setOptions(new HashMap<>());
        for (AiWritingRequire aiWritingRequire : aiWritingType.getRequires()) {
            String strM18101g = m18101g(aiWritingRequire);
            if (!TextUtils.isEmpty(aiWritingRequire.getName()) && !TextUtils.isEmpty(strM18101g)) {
                writingHistory.getOptions().put(aiWritingRequire.getName(), strM18101g);
            }
        }
        C6775c.m22208e(writingHistory);
    }

    @Override // p334r7.InterfaceC6773a
    public void setCallback(InterfaceC6774b interfaceC6774b) {
        this.f16547e = interfaceC6774b;
    }

    public AiWritingPanel(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m18103i();
    }

    /* renamed from: f */
    public static String m18100f(Context context, String str, AiWritingType aiWritingType) throws Exception {
        String id = aiWritingType.getId();
        if (TextUtils.equals(id, "1")) {
            return m18099e(String.format(context.getString(C5421R.string.cxai_help_me_write_composition), str), aiWritingType.getRequires());
        }
        if (TextUtils.equals(id, "2")) {
            return m18099e(String.format(context.getString(C5421R.string.cxai_help_me_write_thesis), str), aiWritingType.getRequires());
        }
        if (TextUtils.equals(id, "3")) {
            return m18099e(String.format(context.getString(C5421R.string.cxai_help_me_write_speeches), str), aiWritingType.getRequires());
        }
        if (TextUtils.equals(id, GeoFence.BUNDLE_KEY_LOCERRORCODE)) {
            return m18099e(String.format(context.getString(C5421R.string.cxai_help_me_write_poetry), str), aiWritingType.getRequires());
        }
        if (TextUtils.equals(id, GeoFence.BUNDLE_KEY_FENCE)) {
            return m18099e(String.format(context.getString(C5421R.string.cxai_help_me_rewrite_content), str), aiWritingType.getRequires());
        }
        return "";
    }

    /* renamed from: g */
    public static String m18101g(AiWritingRequire aiWritingRequire) {
        int selectedPos = aiWritingRequire.getSelectedPos();
        if (selectedPos >= 0 && selectedPos < aiWritingRequire.getOptions().size()) {
            return aiWritingRequire.getOptions().get(selectedPos);
        }
        return "";
    }

    /* renamed from: i */
    private void m18103i() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_panel_writing, this);
        this.f16543a = (ImageView) viewInflate.findViewById(C5421R.id.iv_writing_close);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C5421R.id.rv_writing_type);
        RecyclerView recyclerView2 = (RecyclerView) viewInflate.findViewById(C5421R.id.rv_writing_require);
        RecyclerView.LayoutManager flexboxLayoutManager = new FlexboxLayoutManager(getContext(), 0);
        flexboxLayoutManager.setFlexWrap(1);
        flexboxLayoutManager.setJustifyContent(0);
        recyclerView.setLayoutManager(flexboxLayoutManager);
        recyclerView.addItemDecoration(new AiWritingDecoration(getContext()));
        AiWritingTypeAdapter aiWritingTypeAdapter = new AiWritingTypeAdapter();
        this.f16544b = aiWritingTypeAdapter;
        recyclerView.setAdapter(aiWritingTypeAdapter);
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        AiWritingRequireAdapter aiWritingRequireAdapter = new AiWritingRequireAdapter();
        this.f16545c = aiWritingRequireAdapter;
        recyclerView2.setAdapter(aiWritingRequireAdapter);
        this.f16546d = new ViewOnTouchListenerC5540a(getContext());
        this.f16543a.setOnClickListener(this);
        this.f16544b.m18123s(new AiWritingTypeAdapter.InterfaceC5539b() { // from class: y7.b
            @Override // com.chaoxing.aivoiceui.p176ui.chat.panel.writing.AiWritingTypeAdapter.InterfaceC5539b
            /* renamed from: a */
            public final void mo18124a(AiWritingType aiWritingType) {
                this.f24280a.m18109m(aiWritingType);
            }
        });
        this.f16545c.m18116r(new AiWritingRequireAdapter.InterfaceC5537b() { // from class: y7.c
            @Override // com.chaoxing.aivoiceui.p176ui.chat.panel.writing.AiWritingRequireAdapter.InterfaceC5537b
            /* renamed from: a */
            public final void mo18117a(View view, AiWritingRequire aiWritingRequire) {
                this.f24281a.m18108l(view, aiWritingRequire);
            }
        });
        this.f16546d.m18133i(new ViewOnTouchListenerC5540a.d() { // from class: y7.d
            @Override // com.chaoxing.aivoiceui.p176ui.chat.panel.writing.ViewOnTouchListenerC5540a.d
            /* renamed from: a */
            public final void mo18139a(AiWritingRequire aiWritingRequire, String str) {
                this.f24282a.m18107k(aiWritingRequire, str);
            }
        });
    }

    /* renamed from: n */
    public static void m18105n(@NonNull AiWritingType aiWritingType, WritingHistory writingHistory) {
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
    public static AiWritingType m18106o(List<AiWritingType> list, WritingHistory writingHistory) {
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
        m18105n(aiWritingType, writingHistory);
        return aiWritingType;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC6774b interfaceC6774b;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16543a && (interfaceC6774b = this.f16547e) != null) {
            interfaceC6774b.mo17368A8();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: p */
    public final void m18110p(List<AiWritingType> list, AiWritingType aiWritingType) {
        boolean z9;
        for (AiWritingType aiWritingType2 : list) {
            if (aiWritingType2.getRequires() != null) {
                for (AiWritingRequire aiWritingRequire : aiWritingType2.getRequires()) {
                    aiWritingRequire.setSelectedPos(aiWritingRequire.getDef_checked());
                }
            }
            if (aiWritingType2 == aiWritingType) {
                z9 = true;
            } else {
                z9 = false;
            }
            aiWritingType2.setSelected(z9);
        }
    }

    @Override // p334r7.InterfaceC6773a
    public void setData(AiChannelData aiChannelData) {
        List<AiWritingRequire> requires;
        List<AiWritingType> listM18102h = m18102h(aiChannelData);
        AiWritingType aiWritingTypeM18106o = m18106o(listM18102h, C6775c.m22206c());
        AiWritingRequireAdapter aiWritingRequireAdapter = this.f16545c;
        if (aiWritingTypeM18106o != null) {
            requires = aiWritingTypeM18106o.getRequires();
        } else {
            requires = null;
        }
        aiWritingRequireAdapter.m18115q(requires);
        this.f16544b.m18122r(listM18102h);
        m18104j();
    }
}
