package com.chaoxing.aivoiceui.p209ui.chat.adapter.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.persistent.message.C5810o;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.ImageGalleryMessage;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerCmdView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerCozeView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerErrorView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerIframeView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerImageGalleryView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerIntentView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerLocalView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerMenuView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerMicroAppView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerNotifyView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerPPTStructureView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerProcessWaitView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerPrologueView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerResourceView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerTextView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.AiAnswerWaitView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.InterfaceC6038r;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.ask.AiAskFileView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.ask.AiAskImageView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.ask.AiAskTextView;
import p762m7.InterfaceC37685f;
import p804o7.InterfaceC38109a;
import p978u5.AbstractC40454m;
import p978u5.C40443b;
import p978u5.C40444c;
import p978u5.C40446e;
import p978u5.C40447f;
import p978u5.C40449h;
import p978u5.C40450i;
import p978u5.C40452k;
import p978u5.C40453l;
import p978u5.C40455n;
import p978u5.C40456o;
import p978u5.C40457p;
import p978u5.C40458q;
import p978u5.C40459r;
import p978u5.C40461t;
import p978u5.C40463v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiMessageView extends RelativeLayout implements InterfaceC6038r {

    /* renamed from: a */
    public RecyclerView.ViewHolder f18071a;

    public AiMessageView(@NonNull Context context) {
        this(context, null);
    }

    public AiMessageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: e */
    public static Class<? extends InterfaceC38109a> m21075e(AbstractC40454m abstractC40454m) {
        if (abstractC40454m instanceof C40446e) {
            return AiAskTextView.class;
        }
        if (abstractC40454m instanceof C40443b) {
            return AiAskFileView.class;
        }
        if (abstractC40454m instanceof C40444c) {
            return AiAskImageView.class;
        }
        if (abstractC40454m instanceof C40447f) {
            return AiAnswerCmdView.class;
        }
        if (abstractC40454m instanceof C40453l) {
            return C5810o.m19455c((C40453l) abstractC40454m) ? AiAnswerIframeView.class : AiAnswerMenuView.class;
        }
        if (abstractC40454m instanceof C40461t) {
            return C5810o.m19456d((C40461t) abstractC40454m) ? AiAnswerIframeView.class : AiAnswerTextView.class;
        }
        if (abstractC40454m instanceof C40455n) {
            return AiAnswerMicroAppView.class;
        }
        if (abstractC40454m instanceof C40450i) {
            return AiAnswerIntentView.class;
        }
        if (abstractC40454m instanceof C40452k) {
            return AiAnswerLocalView.class;
        }
        if (abstractC40454m instanceof C40459r) {
            return AiAnswerResourceView.class;
        }
        if (abstractC40454m instanceof C40458q) {
            return AiAnswerProcessWaitView.class;
        }
        if (abstractC40454m instanceof AiErrorMessage) {
            return AiAnswerErrorView.class;
        }
        if (abstractC40454m instanceof C40449h) {
            return AiAnswerPrologueView.class;
        }
        if (abstractC40454m instanceof C40463v) {
            return AiAnswerCozeView.class;
        }
        if (abstractC40454m instanceof ImageGalleryMessage) {
            return AiAnswerImageGalleryView.class;
        }
        if (abstractC40454m instanceof C40457p) {
            return AiAnswerPPTStructureView.class;
        }
        if (abstractC40454m instanceof C40456o) {
            return AiAnswerNotifyView.class;
        }
        if (abstractC40454m instanceof AiAnswerWaitMessage) {
            return AiAnswerWaitView.class;
        }
        return null;
    }

    public RecyclerView.ViewHolder getViewHolder() {
        return this.f18071a;
    }

    public void setViewHolder(RecyclerView.ViewHolder viewHolder) {
        this.f18071a = viewHolder;
    }

    public AiMessageView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21074c();
    }

    /* renamed from: c */
    private void m21074c() {
        View.inflate(getContext(), C5947R.layout.cxai_view_chat_message, this);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.InterfaceC6038r
    /* renamed from: a */
    public void mo20929a() {
        InterfaceC38109a visibleChild = getVisibleChild();
        if (visibleChild instanceof InterfaceC6038r) {
            ((InterfaceC6038r) visibleChild).mo20929a();
        }
    }

    /* renamed from: b */
    public void m21076b(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        InterfaceC38109a interfaceC38109aM21079g = m21079g(m21075e(abstractC40454m));
        if (interfaceC38109aM21079g != null) {
            interfaceC38109aM21079g.mo20920c(abstractC40454m, interfaceC37685f);
        }
    }

    /* renamed from: d */
    public boolean m21077d() {
        InterfaceC38109a visibleChild = getVisibleChild();
        if (!(visibleChild instanceof AiAnswerTextView) && !(visibleChild instanceof AiAnswerCozeView) && !(visibleChild instanceof AiAnswerPPTStructureView) && !(visibleChild instanceof AiAskTextView) && !(visibleChild instanceof AiAskFileView)) {
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public void m21078f() {
        InterfaceC38109a visibleChild = getVisibleChild();
        if (visibleChild != null) {
            visibleChild.mo20921f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public final InterfaceC38109a m21079g(Class<? extends InterfaceC38109a> cls) {
        int childCount = getChildCount();
        InterfaceC38109a interfaceC38109a = null;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getClass().isAssignableFrom(cls)) {
                interfaceC38109a = (InterfaceC38109a) childAt;
                childAt.setVisibility(0);
            } else if (InterfaceC38109a.class.isAssignableFrom(childAt.getClass())) {
                childAt.setVisibility(8);
            }
        }
        return interfaceC38109a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InterfaceC38109a getVisibleChild() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (childAt instanceof InterfaceC38109a)) {
                return (InterfaceC38109a) childAt;
            }
        }
        return null;
    }
}
