package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import android.graphics.Color;
import android.view.View;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.p260ui.toolbar.WebToolbar;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33958d;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_TOOLBAR_COLOR")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23267v extends AbstractC22898a {

    /* renamed from: k */
    public WebToolbar f85834k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.v$a */
    public class a implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ String f85835a;

        public a(final String val$value) {
            this.f85835a = val$value;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            JSONObject jSONObject = new JSONObject(this.f85835a);
            String strOptString = jSONObject.optString("barBgColor");
            String strOptString2 = jSONObject.optString("titleColor");
            if (C33960f.m137137m(strOptString2) && C33960f.m137137m(strOptString)) {
                int iIntValue = Integer.decode(strOptString).intValue();
                int iIntValue2 = Integer.decode(strOptString2).intValue();
                C23267v.this.m93224I(iIntValue);
                C23267v.this.m93225J(iIntValue2);
            }
        }
    }

    /* renamed from: I */
    public final void m93224I(int color) {
        int i11 = (-16777216) | ((int) (color % 4294967295L));
        WebToolbar webToolbar = this.f85834k;
        if (webToolbar != null) {
            webToolbar.setBackgroundColor(i11);
            if (this.f84531b.m93525R9() != 1) {
                this.f85834k.getBottomLine().setVisibility(8);
                return;
            }
            if (i11 == -1 || color == 16777215) {
                this.f85834k.getBottomLine().setBackgroundColor(Color.parseColor("#FFEBEBEB"));
            } else {
                this.f85834k.getBottomLine().setBackgroundColor(i11);
            }
            this.f85834k.getBottomLine().setVisibility(0);
        }
    }

    /* renamed from: J */
    public final void m93225J(int color) {
        int i11 = ((int) (color % 4294967295L)) | (-16777216);
        WebToolbar webToolbar = this.f85834k;
        if (webToolbar != null) {
            webToolbar.setTitleColor(i11);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        C33968n.m137221b(new a(value));
    }

    public C23267v(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: y */
    public void mo91920y(View rootView) {
        super.mo91920y(rootView);
        this.f85834k = (WebToolbar) rootView.findViewById(C25727R.id.web_view_fragment_toolbar);
    }
}
