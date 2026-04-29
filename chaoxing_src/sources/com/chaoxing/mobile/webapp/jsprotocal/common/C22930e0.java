package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;
import p011aa.C0117a;
import p1114y8.C41611d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_XIAOXING_DISPLAY")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22930e0 extends AbstractC22898a {

    /* renamed from: k */
    public C41611d f84654k;

    /* renamed from: l */
    public boolean f84655l;

    /* renamed from: G */
    public final void m92056G(int hide) {
        if (hide == 1) {
            C41611d c41611d = this.f84654k;
            if (c41611d != null) {
                c41611d.m168494f();
                return;
            }
            return;
        }
        C41611d c41611d2 = this.f84654k;
        if (c41611d2 != null) {
            c41611d2.m168499k(false);
            return;
        }
        WebAppViewerFragment webAppViewerFragmentM91910k = m91910k();
        if (webAppViewerFragmentM91910k == null || !webAppViewerFragmentM91910k.isAdded()) {
            return;
        }
        if (this.f84654k == null) {
            this.f84654k = new C41611d(webAppViewerFragmentM91910k);
        }
        this.f84654k.m168499k(false);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        C41611d c41611d = this.f84654k;
        if (c41611d != null) {
            c41611d.m168491c();
        }
        super.destory();
    }

    public C22930e0(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84655l = true;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C0117a.m582d(value) || AccountManager.m97946E().m98012c0()) {
            return;
        }
        try {
            boolean z11 = true;
            int iOptInt = new JSONObject(value).optInt("hide", 1);
            if (iOptInt != 1) {
                z11 = false;
            }
            this.f84655l = z11;
            m92056G(iOptInt);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: o */
    public void mo91914o() {
        super.mo91914o();
        C41611d c41611d = this.f84654k;
        if (c41611d != null) {
            c41611d.m168494f();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: p */
    public void mo91915p() {
        C41611d c41611d;
        super.mo91915p();
        try {
            if (!this.f84655l && (c41611d = this.f84654k) != null) {
                c41611d.m168499k(true);
            }
        } catch (Exception unused) {
        }
    }
}
