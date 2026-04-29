package com.chaoxing.mobile.voice.jsprotocal;

import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;
import p1040w6.AbstractC41137a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.voice.jsprotocal.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22825e extends AbstractC41137a {

    /* renamed from: c */
    public final List<AbstractC22821a> f84312c;

    @Override // p1040w6.AbstractC41137a
    /* renamed from: a */
    public void mo91686a(String name, String value) {
        try {
            for (AbstractC22821a abstractC22821a : this.f84312c) {
                if (abstractC22821a.mo91656b(name)) {
                    abstractC22821a.execute(value);
                    return;
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public C22825e(Fragment fragment, WebView webView) {
        super(fragment, webView);
        ArrayList arrayList = new ArrayList();
        this.f84312c = arrayList;
        arrayList.add(new C22823c(fragment, webView));
        arrayList.add(new C22824d(fragment, webView));
        arrayList.add(new C22822b(fragment, webView));
    }
}
