package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.cache.CacheWebView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.AiAnswerViewHolder;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.widget.AiMessageView;
import java.util.Objects;
import p259k7.C6107c;
import p279m7.InterfaceC6246f;
import p363u5.AbstractC7384m;
import p363u5.C7383l;
import p363u5.C7390s;
import p363u5.C7391t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerIframeView extends RelativeLayout implements InterfaceC5510p, CacheWebView.InterfaceC5471d {

    /* renamed from: a */
    public TextView f16168a;

    /* renamed from: b */
    public View f16169b;

    /* renamed from: c */
    public CacheWebView f16170c;

    /* renamed from: d */
    public String f16171d;

    /* renamed from: e */
    public InterfaceC6246f f16172e;

    public AiAnswerIframeView(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    private void m17677e(boolean z9) {
        setVisibility(4);
        this.f16170c.setVisibility(4);
        this.f16170c.m17353m(z9);
        this.f16168a.setText("");
    }

    public AiAnswerIframeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public static AiAnswerViewHolder m17675b(ViewParent viewParent) {
        if (!(viewParent instanceof AiMessageView)) {
            return null;
        }
        RecyclerView.ViewHolder viewHolder = ((AiMessageView) viewParent).getViewHolder();
        if (viewHolder instanceof AiAnswerViewHolder) {
            return (AiAnswerViewHolder) viewHolder;
        }
        return null;
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
        CacheWebView cacheWebView = this.f16170c;
        if (cacheWebView != null) {
            cacheWebView.setCallback(null);
            C6107c.m20485d().m20486a(this.f16171d, this.f16170c);
        }
    }

    /* renamed from: g */
    public void m17678g(String str, CacheWebView cacheWebView) {
        this.f16170c = cacheWebView;
        m17677e(!Objects.equals(str, cacheWebView.getMsgId()));
        this.f16170c.setWebView(str);
        for (int i9 = 0; i9 < ((RelativeLayout) this.f16169b).getChildCount(); i9++) {
            View childAt = ((RelativeLayout) this.f16169b).getChildAt(i9);
            if (childAt instanceof CacheWebView) {
                ((RelativeLayout) this.f16169b).removeView(childAt);
            }
        }
        if (this.f16170c.getParent() != null) {
            ((ViewGroup) this.f16170c.getParent()).removeView(this.f16170c);
        }
        ((RelativeLayout) this.f16169b).addView(this.f16170c);
        ViewGroup.LayoutParams layoutParams = this.f16170c.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        layoutParams.height = this.f16170c.getHeight();
        this.f16170c.setLayoutParams(layoutParams);
    }

    public AiAnswerIframeView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17676d();
    }

    /* renamed from: d */
    private void m17676d() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_chat_answer_iframe, this);
        this.f16168a = (TextView) viewInflate.findViewById(C5421R.id.tv_title);
        this.f16169b = viewInflate.findViewById(C5421R.id.iframe_container);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.cache.CacheWebView.InterfaceC5471d
    /* renamed from: a */
    public void mo17355a() {
        AiAnswerViewHolder aiAnswerViewHolderM17675b = m17675b(getParent());
        if (aiAnswerViewHolderM17675b != null) {
            int adapterPosition = aiAnswerViewHolderM17675b.getAdapterPosition();
            InterfaceC6246f interfaceC6246f = this.f16172e;
            if (interfaceC6246f != null) {
                interfaceC6246f.mo17379G5(true, adapterPosition);
            }
        }
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        String mobileIframeUrl;
        String answer;
        this.f16171d = abstractC7384m.m24700j();
        this.f16172e = interfaceC6246f;
        if (abstractC7384m instanceof C7383l) {
            C7383l c7383l = (C7383l) abstractC7384m;
            mobileIframeUrl = c7383l.m24659w0().getMobileIframeUrl();
            answer = c7383l.m24659w0().getAnswer();
        } else if (abstractC7384m instanceof C7391t) {
            if (abstractC7384m instanceof C7390s) {
                C7391t c7391t = (C7391t) abstractC7384m;
                mobileIframeUrl = c7391t.m24753w0().getUrl();
                answer = c7391t.m24753w0().getTitle();
            } else {
                C7391t c7391t2 = (C7391t) abstractC7384m;
                mobileIframeUrl = c7391t2.m24753w0().getMobileIframeUrl();
                answer = c7391t2.m24753w0().getAnswer();
            }
        } else {
            mobileIframeUrl = "";
            answer = "";
        }
        if (TextUtils.isEmpty(mobileIframeUrl)) {
            this.f16169b.setVisibility(8);
            return;
        }
        CacheWebView cacheWebViewM20489e = C6107c.m20485d().m20489e(abstractC7384m.m24700j(), mobileIframeUrl, getContext());
        if (cacheWebViewM20489e == null) {
            this.f16169b.setVisibility(8);
            return;
        }
        this.f16169b.setVisibility(0);
        InterfaceC6246f interfaceC6246f2 = this.f16172e;
        if (interfaceC6246f2 != null) {
            cacheWebViewM20489e.setJsProtocolController(interfaceC6246f2.mo17410g5(cacheWebViewM20489e.getWebView()));
        }
        cacheWebViewM20489e.setCallback(this);
        m17678g(abstractC7384m.m24700j(), cacheWebViewM20489e);
        if (!TextUtils.isEmpty(answer)) {
            this.f16168a.setText(answer);
            this.f16168a.setVisibility(0);
        } else {
            this.f16168a.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = this.f16170c.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        layoutParams.height = -2;
        this.f16170c.setLayoutParams(layoutParams);
        setVisibility(0);
        this.f16170c.setVisibility(0);
    }
}
