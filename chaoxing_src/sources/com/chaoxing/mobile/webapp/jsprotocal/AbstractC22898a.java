package com.chaoxing.mobile.webapp.jsprotocal;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.webapp.InterfaceC23363v;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.fanzhou.p295ui.WebClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p740le.C37442g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC22898a implements InterfaceC23018e {

    /* renamed from: j */
    public static final int f84529j = 256;

    /* renamed from: a */
    public Activity f84530a;

    /* renamed from: b */
    public WebAppViewerFragment f84531b;

    /* renamed from: c */
    public String f84532c;

    /* renamed from: d */
    public WebClient f84533d;

    /* renamed from: f */
    public WebViewerParams f84535f;

    /* renamed from: g */
    public View f84536g;

    /* renamed from: h */
    public InterfaceC23363v f84537h;

    /* renamed from: e */
    public ArrayList<String> f84534e = new ArrayList<>();

    /* renamed from: i */
    public List<Integer> f84538i = new ArrayList();

    @Override // com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        this.f84530a = null;
        this.f84533d = null;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public abstract void execute(String value);

    /* renamed from: h */
    public LiveData<Boolean> mo91907h() {
        return null;
    }

    /* renamed from: r */
    public void m91917r(String name, String jsonStr) {
        String str = String.format("jsBridge.trigger('%s', %s)", name, jsonStr);
        if (this.f84533d != null) {
            C6335d.m22919d().mo22952m(name);
            this.f84533d.m106535e(str);
        }
    }

    /* renamed from: A */
    public void mo91903A(WebViewerParams webViewerParams) {
        this.f84535f = webViewerParams;
    }

    /* renamed from: D */
    public void m91904D(Intent intent, int requestCode) {
        if (intent != null) {
            this.f84538i.add(Integer.valueOf(requestCode));
            m91910k().startActivityForResult(intent, requestCode);
        }
    }

    /* renamed from: E */
    public void m91905E(Intent intent) {
        C37442g.m153804b(this.f84530a, intent);
    }

    /* renamed from: F */
    public void m91906F(Intent intent, int requestCode) {
        if (intent != null) {
            this.f84538i.add(Integer.valueOf(requestCode));
            C37442g.m153805c(this.f84530a, intent, requestCode);
        }
    }

    /* renamed from: i */
    public int m91908i(String requestActivity) {
        Iterator<String> it = this.f84534e.iterator();
        while (it.hasNext()) {
            if (requestActivity.equals(it.next())) {
                return 257;
            }
        }
        this.f84534e.add(requestActivity);
        return this.f84534e.size();
    }

    /* renamed from: j */
    public Activity m91909j() {
        return this.f84530a;
    }

    /* renamed from: k */
    public WebAppViewerFragment m91910k() {
        return this.f84531b;
    }

    /* renamed from: l */
    public String m91911l() {
        return this.f84532c;
    }

    /* renamed from: m */
    public boolean m91912m(int requestCode, int resultCode, Intent data) {
        Iterator<Integer> it = this.f84538i.iterator();
        while (it.hasNext()) {
            if (it.next().intValue() == requestCode) {
                it.remove();
                mo88545a(requestCode, resultCode, data);
                return true;
            }
        }
        return false;
    }

    /* renamed from: n */
    public void m91913n() {
        C8162a.m31301a(this.f84530a.getCurrentFocus());
    }

    /* renamed from: s */
    public void mo91918s(WebAppViewerFragment fragment) {
        this.f84531b = fragment;
        if (fragment != null) {
            mo91920y(fragment.m93528T9());
        }
    }

    /* renamed from: u */
    public void m91919u(String mProtocalName) {
        this.f84532c = mProtocalName;
    }

    /* renamed from: y */
    public void mo91920y(View rootView) {
        this.f84536g = rootView;
    }

    /* renamed from: z */
    public void m91921z(InterfaceC23363v webAppListener) {
        this.f84537h = webAppListener;
    }

    public AbstractC22898a(Activity activity, WebClient webClient) {
        this.f84532c = "";
        this.f84530a = activity;
        this.f84533d = webClient;
        Protocol protocol = (Protocol) getClass().getAnnotation(Protocol.class);
        if (protocol != null) {
            this.f84532c = protocol.name();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: b */
    public boolean mo88546b(String protocalName) {
        if (!TextUtils.isEmpty(m91911l()) && !TextUtils.isEmpty(protocalName)) {
            return m91911l().equals(protocalName);
        }
        return false;
    }

    /* renamed from: q */
    public void m91916q(String message) {
        m91917r(m91911l(), message);
    }

    /* renamed from: o */
    public void mo91914o() {
    }

    /* renamed from: p */
    public void mo91915p() {
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
    }
}
