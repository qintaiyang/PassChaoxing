package com.chaoxing.aivoiceui.p176ui.chat.adapter.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.persistent.message.C5284o;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.ImageGalleryMessage;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerCmdView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerCozeView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerErrorView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerIframeView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerImageGalleryView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerIntentView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerLocalView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerMenuView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerMicroAppView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerNotifyView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerPPTStructureView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerProcessWaitView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerPrologueView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerResourceView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerTextView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.AiAnswerWaitView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.InterfaceC5512r;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.ask.AiAskFileView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.ask.AiAskImageView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.ask.AiAskTextView;
import p279m7.InterfaceC6246f;
import p299o7.InterfaceC6340a;
import p363u5.AbstractC7384m;
import p363u5.C7373b;
import p363u5.C7374c;
import p363u5.C7376e;
import p363u5.C7377f;
import p363u5.C7379h;
import p363u5.C7380i;
import p363u5.C7382k;
import p363u5.C7383l;
import p363u5.C7385n;
import p363u5.C7386o;
import p363u5.C7387p;
import p363u5.C7388q;
import p363u5.C7389r;
import p363u5.C7391t;
import p363u5.C7393v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiMessageView extends RelativeLayout implements InterfaceC5512r {

    /* renamed from: a */
    public RecyclerView.ViewHolder f16344a;

    public AiMessageView(@NonNull Context context) {
        this(context, null);
    }

    public AiMessageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: e */
    public static Class<? extends InterfaceC6340a> m17824e(AbstractC7384m abstractC7384m) {
        if (abstractC7384m instanceof C7376e) {
            return AiAskTextView.class;
        }
        if (abstractC7384m instanceof C7373b) {
            return AiAskFileView.class;
        }
        if (abstractC7384m instanceof C7374c) {
            return AiAskImageView.class;
        }
        if (abstractC7384m instanceof C7377f) {
            return AiAnswerCmdView.class;
        }
        if (abstractC7384m instanceof C7383l) {
            return C5284o.m16195c((C7383l) abstractC7384m) ? AiAnswerIframeView.class : AiAnswerMenuView.class;
        }
        if (abstractC7384m instanceof C7391t) {
            return C5284o.m16196d((C7391t) abstractC7384m) ? AiAnswerIframeView.class : AiAnswerTextView.class;
        }
        if (abstractC7384m instanceof C7385n) {
            return AiAnswerMicroAppView.class;
        }
        if (abstractC7384m instanceof C7380i) {
            return AiAnswerIntentView.class;
        }
        if (abstractC7384m instanceof C7382k) {
            return AiAnswerLocalView.class;
        }
        if (abstractC7384m instanceof C7389r) {
            return AiAnswerResourceView.class;
        }
        if (abstractC7384m instanceof C7388q) {
            return AiAnswerProcessWaitView.class;
        }
        if (abstractC7384m instanceof AiErrorMessage) {
            return AiAnswerErrorView.class;
        }
        if (abstractC7384m instanceof C7379h) {
            return AiAnswerPrologueView.class;
        }
        if (abstractC7384m instanceof C7393v) {
            return AiAnswerCozeView.class;
        }
        if (abstractC7384m instanceof ImageGalleryMessage) {
            return AiAnswerImageGalleryView.class;
        }
        if (abstractC7384m instanceof C7387p) {
            return AiAnswerPPTStructureView.class;
        }
        if (abstractC7384m instanceof C7386o) {
            return AiAnswerNotifyView.class;
        }
        if (abstractC7384m instanceof AiAnswerWaitMessage) {
            return AiAnswerWaitView.class;
        }
        return null;
    }

    public RecyclerView.ViewHolder getViewHolder() {
        return this.f16344a;
    }

    public void setViewHolder(RecyclerView.ViewHolder viewHolder) {
        this.f16344a = viewHolder;
    }

    public AiMessageView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17823c();
    }

    /* renamed from: c */
    private void m17823c() {
        View.inflate(getContext(), C5421R.layout.cxai_view_chat_message, this);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.InterfaceC5512r
    /* renamed from: a */
    public void mo17670a() {
        InterfaceC6340a visibleChild = getVisibleChild();
        if (visibleChild instanceof InterfaceC5512r) {
            ((InterfaceC5512r) visibleChild).mo17670a();
        }
    }

    /* renamed from: b */
    public void m17825b(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        InterfaceC6340a interfaceC6340aM17828g = m17828g(m17824e(abstractC7384m));
        if (interfaceC6340aM17828g != null) {
            interfaceC6340aM17828g.mo17661c(abstractC7384m, interfaceC6246f);
        }
    }

    /* renamed from: d */
    public boolean m17826d() {
        InterfaceC6340a visibleChild = getVisibleChild();
        if (!(visibleChild instanceof AiAnswerTextView) && !(visibleChild instanceof AiAnswerCozeView) && !(visibleChild instanceof AiAnswerPPTStructureView) && !(visibleChild instanceof AiAskTextView) && !(visibleChild instanceof AiAskFileView)) {
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public void m17827f() {
        InterfaceC6340a visibleChild = getVisibleChild();
        if (visibleChild != null) {
            visibleChild.mo17662f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public final InterfaceC6340a m17828g(Class<? extends InterfaceC6340a> cls) {
        int childCount = getChildCount();
        InterfaceC6340a interfaceC6340a = null;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getClass().isAssignableFrom(cls)) {
                interfaceC6340a = (InterfaceC6340a) childAt;
                childAt.setVisibility(0);
            } else if (InterfaceC6340a.class.isAssignableFrom(childAt.getClass())) {
                childAt.setVisibility(8);
            }
        }
        return interfaceC6340a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InterfaceC6340a getVisibleChild() {
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() == 0 && (childAt instanceof InterfaceC6340a)) {
                return (InterfaceC6340a) childAt;
            }
        }
        return null;
    }
}
