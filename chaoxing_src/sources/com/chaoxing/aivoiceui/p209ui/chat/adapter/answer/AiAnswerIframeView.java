package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.cache.CacheWebView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.AiAnswerViewHolder;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.widget.AiMessageView;
import java.util.Objects;
import p709k7.C35281c;
import p762m7.InterfaceC37685f;
import p978u5.AbstractC40454m;
import p978u5.C40453l;
import p978u5.C40460s;
import p978u5.C40461t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerIframeView extends RelativeLayout implements InterfaceC6036p, CacheWebView.InterfaceC5997d {

    /* renamed from: a */
    public TextView f17895a;

    /* renamed from: b */
    public View f17896b;

    /* renamed from: c */
    public CacheWebView f17897c;

    /* renamed from: d */
    public String f17898d;

    /* renamed from: e */
    public InterfaceC37685f f17899e;

    public AiAnswerIframeView(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    private void m20936e(boolean z11) {
        setVisibility(4);
        this.f17897c.setVisibility(4);
        this.f17897c.m20612m(z11);
        this.f17895a.setText("");
    }

    public AiAnswerIframeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public static AiAnswerViewHolder m20934b(ViewParent viewParent) {
        if (!(viewParent instanceof AiMessageView)) {
            return null;
        }
        RecyclerView.ViewHolder viewHolder = ((AiMessageView) viewParent).getViewHolder();
        if (viewHolder instanceof AiAnswerViewHolder) {
            return (AiAnswerViewHolder) viewHolder;
        }
        return null;
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
        CacheWebView cacheWebView = this.f17897c;
        if (cacheWebView != null) {
            cacheWebView.setCallback(null);
            C35281c.m140425d().m140426a(this.f17898d, this.f17897c);
        }
    }

    /* renamed from: g */
    public void m20937g(String str, CacheWebView cacheWebView) {
        this.f17897c = cacheWebView;
        m20936e(!Objects.equals(str, cacheWebView.getMsgId()));
        this.f17897c.setWebView(str);
        for (int i11 = 0; i11 < ((RelativeLayout) this.f17896b).getChildCount(); i11++) {
            View childAt = ((RelativeLayout) this.f17896b).getChildAt(i11);
            if (childAt instanceof CacheWebView) {
                ((RelativeLayout) this.f17896b).removeView(childAt);
            }
        }
        if (this.f17897c.getParent() != null) {
            ((ViewGroup) this.f17897c.getParent()).removeView(this.f17897c);
        }
        ((RelativeLayout) this.f17896b).addView(this.f17897c);
        ViewGroup.LayoutParams layoutParams = this.f17897c.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        layoutParams.height = this.f17897c.getHeight();
        this.f17897c.setLayoutParams(layoutParams);
    }

    public AiAnswerIframeView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m20935d();
    }

    /* renamed from: d */
    private void m20935d() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_chat_answer_iframe, this);
        this.f17895a = (TextView) viewInflate.findViewById(C5947R.id.tv_title);
        this.f17896b = viewInflate.findViewById(C5947R.id.iframe_container);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.cache.CacheWebView.InterfaceC5997d
    /* renamed from: a */
    public void mo20614a() {
        AiAnswerViewHolder aiAnswerViewHolderM20934b = m20934b(getParent());
        if (aiAnswerViewHolderM20934b != null) {
            int adapterPosition = aiAnswerViewHolderM20934b.getAdapterPosition();
            InterfaceC37685f interfaceC37685f = this.f17899e;
            if (interfaceC37685f != null) {
                interfaceC37685f.mo20638G5(true, adapterPosition);
            }
        }
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        String mobileIframeUrl;
        String answer;
        this.f17898d = abstractC40454m.m164478j();
        this.f17899e = interfaceC37685f;
        if (abstractC40454m instanceof C40453l) {
            C40453l c40453l = (C40453l) abstractC40454m;
            mobileIframeUrl = c40453l.m164437w0().getMobileIframeUrl();
            answer = c40453l.m164437w0().getAnswer();
        } else if (abstractC40454m instanceof C40461t) {
            if (abstractC40454m instanceof C40460s) {
                C40461t c40461t = (C40461t) abstractC40454m;
                mobileIframeUrl = c40461t.m164531w0().getUrl();
                answer = c40461t.m164531w0().getTitle();
            } else {
                C40461t c40461t2 = (C40461t) abstractC40454m;
                mobileIframeUrl = c40461t2.m164531w0().getMobileIframeUrl();
                answer = c40461t2.m164531w0().getAnswer();
            }
        } else {
            mobileIframeUrl = "";
            answer = "";
        }
        if (TextUtils.isEmpty(mobileIframeUrl)) {
            this.f17896b.setVisibility(8);
            return;
        }
        CacheWebView cacheWebViewM140429e = C35281c.m140425d().m140429e(abstractC40454m.m164478j(), mobileIframeUrl, getContext());
        if (cacheWebViewM140429e == null) {
            this.f17896b.setVisibility(8);
            return;
        }
        this.f17896b.setVisibility(0);
        InterfaceC37685f interfaceC37685f2 = this.f17899e;
        if (interfaceC37685f2 != null) {
            cacheWebViewM140429e.setJsProtocolController(interfaceC37685f2.mo20669g5(cacheWebViewM140429e.getWebView()));
        }
        cacheWebViewM140429e.setCallback(this);
        m20937g(abstractC40454m.m164478j(), cacheWebViewM140429e);
        if (!TextUtils.isEmpty(answer)) {
            this.f17895a.setText(answer);
            this.f17895a.setVisibility(0);
        } else {
            this.f17895a.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = this.f17897c.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        layoutParams.height = -2;
        this.f17897c.setLayoutParams(layoutParams);
        setVisibility(0);
        this.f17897c.setVisibility(0);
    }
}
