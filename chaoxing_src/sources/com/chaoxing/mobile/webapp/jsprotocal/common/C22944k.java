package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputConnection;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.input.C7616e;
import com.chaoxing.input.CInput;
import com.chaoxing.input.InterfaceC7613b;
import com.chaoxing.input.InterfaceC7614c;
import com.chaoxing.input.InterfaceC7618g;
import com.chaoxing.input.ime.widget.RimeInputLayout;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.exam.collect.FaceCollectManager;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.fanzhou.p295ui.InputWebView;
import com.fanzhou.p295ui.WebClient;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_LIMIT_KEYBOARD")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22944k extends AbstractC22898a {

    /* renamed from: k */
    public RimeInputLayout f84745k;

    /* renamed from: l */
    public InterfaceC7613b f84746l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.k$a */
    public class a implements InterfaceC7618g {
        public a() {
        }

        @Override // com.chaoxing.input.InterfaceC7618g
        public void onInitSuccess() {
            C22944k.this.m92159L();
        }

        @Override // com.chaoxing.input.InterfaceC7618g
        /* renamed from: a */
        public void mo28655a() {
            CInput.m28643p();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.k$b */
    public class b implements InterfaceC7614c {
        public b() {
        }

        @Override // com.chaoxing.input.InterfaceC7614c
        /* renamed from: a */
        public void mo28645a(Context context) {
            if (C22944k.this.f84745k != null) {
                CInput.m28631c(context, C22944k.this.f84745k);
            }
        }

        @Override // com.chaoxing.input.InterfaceC7614c
        public InputConnection getInputConnection() {
            if (C22944k.this.f84533d.m106541k() != null) {
                return ((InputWebView) C22944k.this.f84533d.m106541k()).getInputConnection();
            }
            return null;
        }
    }

    @Subscribe
    private void onReceiveInputEvent(C7616e event) {
        m92160N(event.f24575a);
    }

    /* renamed from: K */
    public final void m92158K() {
        this.f84745k.setEnableCustomKeyboard(false);
        this.f84745k.m28732a();
        InterfaceC7613b interfaceC7613b = this.f84746l;
        if (interfaceC7613b != null) {
            interfaceC7613b.mo28648b();
        }
        FaceCollectManager.m46881Z().m46954z0(false);
    }

    /* renamed from: L */
    public final void m92159L() {
        this.f84745k.setEnableCustomKeyboard(true);
        FaceCollectManager.m46881Z().m46954z0(true);
        if (this.f84746l == null) {
            this.f84746l = CInput.m28632d((AppCompatActivity) m91909j(), new b());
        }
    }

    /* renamed from: N */
    public final void m92160N(boolean enable) {
        this.f84745k.setEnableCustomKeyboard(enable && CInput.m28638k());
    }

    public C22944k(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: M */
    private void m92157M() {
        WebAppViewerFragment webAppViewerFragmentM91910k = m91910k();
        if (webAppViewerFragmentM91910k == null) {
            return;
        }
        if (CInput.m28638k()) {
            m92159L();
            return;
        }
        if (CInput.m28634g()) {
            CInput.m28643p();
        }
        CInput.m28630b(webAppViewerFragmentM91910k, new a());
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (TextUtils.isEmpty(value)) {
            return;
        }
        try {
            if (new JSONObject(value).optInt("enable") == 1) {
                m92157M();
            } else {
                m92158K();
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: y */
    public void mo91920y(View rootView) {
        super.mo91920y(rootView);
        this.f84745k = (RimeInputLayout) rootView.findViewById(C8207R.id.input_layout);
    }
}
