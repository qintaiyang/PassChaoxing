package p664iw;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.InterfaceC26087c;
import com.fanzhou.p295ui.ScrollWebView;
import com.fanzhou.p295ui.WebClient;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import e20.InterfaceC32703g;
import i20.InterfaceC33815h;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0112b;
import p664iw.AbstractC34985u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: iw.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ViewOnTouchListenerC34983s extends AbstractC34985u implements View.OnTouchListener {

    /* renamed from: o */
    public static final int f132377o = 44;

    /* renamed from: b */
    public WebClient f132378b;

    /* renamed from: c */
    public View f132379c;

    /* renamed from: d */
    public SmartRefreshLayout f132380d;

    /* renamed from: e */
    public WebView f132381e;

    /* renamed from: f */
    public View f132382f;

    /* renamed from: g */
    public TextView f132383g;

    /* renamed from: h */
    public View f132384h;

    /* renamed from: i */
    public TextView f132385i;

    /* renamed from: j */
    public GestureDetector f132386j;

    /* renamed from: k */
    public boolean f132387k;

    /* renamed from: l */
    public float f132388l;

    /* renamed from: m */
    public float f132389m;

    /* renamed from: n */
    public GestureDetector.SimpleOnGestureListener f132390n = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: iw.s$a */
    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            ViewOnTouchListenerC34983s.this.f132388l = e11.getRawY();
            ViewOnTouchListenerC34983s.this.f132387k = false;
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            if (!ViewOnTouchListenerC34983s.this.f132387k) {
                try {
                    float y11 = e22.getY() - e12.getY();
                    if (Math.abs(y11) <= 44.0f) {
                        return false;
                    }
                    ViewOnTouchListenerC34983s.this.f132389m = y11;
                    ViewOnTouchListenerC34983s.this.f132387k = true;
                    AbstractC34985u.a aVar = ViewOnTouchListenerC34983s.this.f132393a;
                    if (aVar != null) {
                        aVar.onScrollToolbar(y11);
                    }
                } catch (Exception unused) {
                }
            }
            ViewOnTouchListenerC34983s viewOnTouchListenerC34983s = ViewOnTouchListenerC34983s.this;
            AbstractC34985u.a aVar2 = viewOnTouchListenerC34983s.f132393a;
            if (aVar2 != null) {
                aVar2.onWebViewScroll(viewOnTouchListenerC34983s.f132381e);
            }
            return false;
        }
    }

    /* renamed from: m */
    public static /* synthetic */ void m138922m(ViewOnTouchListenerC34983s viewOnTouchListenerC34983s, InterfaceC32703g interfaceC32703g) {
        if (viewOnTouchListenerC34983s.f132378b != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("eventCode", 1);
                viewOnTouchListenerC34983s.f132378b.m106555y("CLIENT_TRIGGER_EVENT", jSONObject.toString());
                interfaceC32703g.mo121836I(100);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: n */
    public static /* synthetic */ void m138923n(ViewOnTouchListenerC34983s viewOnTouchListenerC34983s, String str) {
        WebClient webClient = viewOnTouchListenerC34983s.f132378b;
        if (webClient != null) {
            webClient.m106536f(str);
        }
    }

    @Override // p664iw.AbstractC34985u
    /* renamed from: a */
    public View mo138929a() {
        return this.f132379c;
    }

    @Override // p664iw.AbstractC34985u
    /* renamed from: b */
    public WebView mo138930b() {
        return this.f132381e;
    }

    @Override // p664iw.AbstractC34985u
    /* renamed from: c */
    public float mo138931c() {
        return this.f132388l;
    }

    @Override // p664iw.AbstractC34985u
    /* renamed from: d */
    public float mo138932d() {
        return this.f132389m;
    }

    @Override // p664iw.AbstractC34985u
    /* renamed from: e */
    public void mo138933e() {
        View view = this.f132382f;
        if (view != null) {
            view.setVisibility(8);
        }
        TextView textView = this.f132383g;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    @Override // p664iw.AbstractC34985u
    /* renamed from: f */
    public void mo138934f() {
        View view = this.f132384h;
        if (view != null) {
            view.setVisibility(8);
        }
        TextView textView = this.f132385i;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    @Override // p664iw.AbstractC34985u
    /* renamed from: g */
    public boolean mo138935g() {
        return this.f132387k;
    }

    @Override // p664iw.AbstractC34985u
    /* renamed from: h */
    public void mo138936h(boolean enable) {
        SmartRefreshLayout smartRefreshLayout = this.f132380d;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.mo121881n0(enable);
        }
    }

    @Override // p664iw.AbstractC34985u
    /* renamed from: k */
    public void mo138938k(String msg) {
        View view = this.f132384h;
        if (view != null) {
            view.setVisibility(0);
        }
        if (C0112b.m563d()) {
            this.f132385i.setText(msg);
            CharSequence text = this.f132385i.getText();
            this.f132385i.setVisibility(text != null && text.length() > 0 ? 0 : 8);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v11, MotionEvent event) {
        return this.f132386j.onTouchEvent(event);
    }

    /* renamed from: t */
    public final void m138939t() {
        if (this.f132381e != null) {
            this.f132386j = new GestureDetector(this.f132390n);
            this.f132381e.setOnTouchListener(this);
            this.f132381e.setLongClickable(true);
        }
        WebView webView = this.f132381e;
        if (webView instanceof ScrollWebView) {
            ((ScrollWebView) webView).setExtractTextListener(new InterfaceC26087c() { // from class: iw.p
                @Override // com.fanzhou.p295ui.InterfaceC26087c
                /* renamed from: a */
                public final void mo106558a(String str) {
                    ViewOnTouchListenerC34983s.m138923n(this.f132374a, str);
                }
            });
        }
        SmartRefreshLayout smartRefreshLayout = this.f132380d;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.mo121848U(new InterfaceC33815h() { // from class: iw.q
                @Override // i20.InterfaceC33815h
                /* renamed from: Q7 */
                public final void mo26508Q7(InterfaceC32703g interfaceC32703g) {
                    ViewOnTouchListenerC34983s.m138922m(this.f132375a, interfaceC32703g);
                }
            });
        }
        if (this.f132384h != null) {
            mo138934f();
            this.f132384h.setOnClickListener(new View.OnClickListener() { // from class: iw.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewOnTouchListenerC34983s.m138921l(this.f132376a, view);
                }
            });
        }
    }

    /* renamed from: u */
    public final void m138940u(View rootView) {
        this.f132379c = rootView.findViewById(C25727R.id.web_view_fragment_toolbar);
        this.f132380d = (SmartRefreshLayout) rootView.findViewById(C25727R.id.web_view_fragment_refresh_layout);
        this.f132381e = (WebView) rootView.findViewById(C25727R.id.web_view_fragment_web_view);
        View viewFindViewById = rootView.findViewById(C25727R.id.web_view_fragment_loading_view);
        this.f132382f = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        TextView textView = (TextView) rootView.findViewById(C25727R.id.web_view_fragment_loading_message_view);
        this.f132383g = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View viewFindViewById2 = rootView.findViewById(C25727R.id.web_view_fragment_reload_view);
        this.f132384h = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        TextView textView2 = (TextView) rootView.findViewById(C25727R.id.tvDebug);
        this.f132385i = textView2;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    public ViewOnTouchListenerC34983s(View rootView, WebClient webClient) {
        this.f132378b = webClient;
        m138940u(rootView);
        m138939t();
    }

    /* renamed from: l */
    public static /* synthetic */ void m138921l(ViewOnTouchListenerC34983s viewOnTouchListenerC34983s, View view) {
        viewOnTouchListenerC34983s.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        WebClient webClient = viewOnTouchListenerC34983s.f132378b;
        if (webClient != null) {
            webClient.m106556z();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // p664iw.AbstractC34985u
    /* renamed from: j */
    public void mo138937j(String msg, boolean clickable) {
        boolean z11;
        mo138934f();
        View view = this.f132382f;
        int i11 = 0;
        if (view != null) {
            view.setClickable(clickable);
            this.f132382f.setFocusable(clickable);
            this.f132382f.setVisibility(0);
        }
        TextView textView = this.f132383g;
        if (textView != null) {
            textView.setText(msg);
            CharSequence text = this.f132383g.getText();
            if (text != null && text.length() > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            TextView textView2 = this.f132383g;
            if (!z11) {
                i11 = 8;
            }
            textView2.setVisibility(i11);
        }
    }
}
