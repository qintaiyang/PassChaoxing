package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import android.view.View;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.webapp.InterfaceC23363v;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.mobile.webapp.p260ui.toolbar.WebActionView;
import com.chaoxing.mobile.webapp.p260ui.toolbar.WebToolbar;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CUSTOM_LEFTBTN")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23260o extends AbstractC22898a {

    /* renamed from: k */
    public WebAppViewerFragment f85775k;

    /* renamed from: l */
    public WebActionView f85776l;

    /* renamed from: m */
    public WebActionView f85777m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.o$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f85778a;

        public a(final String val$option) {
            this.f85778a = val$option;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C23260o.this.f84533d.m106535e(this.f85778a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public C23260o(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    public C23260o(Activity activity, View rootView, WebClient webClient, WebAppViewerFragment fragment) {
        super(activity, webClient);
        WebToolbar webToolbar = (WebToolbar) rootView.findViewById(C25727R.id.web_view_fragment_toolbar);
        this.f85776l = webToolbar.getLeftWebAction();
        this.f85777m = webToolbar.getLeftWebAction2();
        this.f85775k = fragment;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            if (jSONObject.optInt("show") == 1) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("icon");
                if (jSONObjectOptJSONObject != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("android");
                    String strOptString = jSONObjectOptJSONObject2.optString("icon");
                    String strOptString2 = jSONObjectOptJSONObject2.optString("iconHd");
                    if (C33960f.m137127c(strOptString2)) {
                        strOptString2 = strOptString;
                    }
                    if (C33960f.m137127c(strOptString)) {
                        strOptString = strOptString2;
                    }
                    if (this.f84530a.getResources().getDisplayMetrics().density > 2.0f) {
                        C26119y.m106955x(this.f84530a, strOptString2, this.f85777m.m93634a(), 0);
                    } else {
                        C26119y.m106955x(this.f84530a, strOptString, this.f85777m.m93634a(), 0);
                    }
                    this.f85777m.setOnClickListener(new a(jSONObject.optString("option")));
                    this.f85777m.m93634a().setVisibility(0);
                    this.f85777m.m93634a().setContentDescription(this.f84530a.getResources().getString(C8207R.string.accessibility_back_content_description));
                    this.f85777m.setVisibility(0);
                    this.f85776l.setVisibility(8);
                } else {
                    this.f85777m.setVisibility(8);
                    this.f85776l.setVisibility(8);
                }
            } else {
                this.f85777m.setVisibility(8);
                this.f85776l.setVisibility(0);
            }
            InterfaceC23363v interfaceC23363v = this.f84537h;
            if (interfaceC23363v != null) {
                interfaceC23363v.mo93552e7(true);
                return;
            }
            WebAppViewerFragment webAppViewerFragment = this.f85775k;
            if (webAppViewerFragment != null) {
                webAppViewerFragment.mo93552e7(true);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: y */
    public void mo91920y(View rootView) {
        super.mo91920y(rootView);
        WebToolbar webToolbar = (WebToolbar) rootView.findViewById(C25727R.id.web_view_fragment_toolbar);
        this.f85776l = webToolbar.getLeftWebAction();
        this.f85777m = webToolbar.getLeftWebAction2();
    }
}
