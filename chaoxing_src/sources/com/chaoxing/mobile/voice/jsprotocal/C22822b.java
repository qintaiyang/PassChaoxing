package com.chaoxing.mobile.voice.jsprotocal;

import ae.C0133a;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.attachment.Attachment;
import com.fanzhou.util.C26117w;
import ne.C37913i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.voice.jsprotocal.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22822b extends AbstractC22821a {

    /* renamed from: g */
    public Fragment f84300g;

    public C22822b(Fragment fragment, WebView vWeb) {
        super(fragment.getActivity(), vWeb);
        this.f84300g = fragment;
        this.f84296b = "CLIENT_OPEN_ATTACHMENT";
    }

    @Override // com.chaoxing.mobile.voice.jsprotocal.AbstractC22821a, p1012v8.InterfaceC40697b
    public void execute(String value) {
        Attachment attachment;
        if (!C26117w.m106865q(value) && (attachment = (Attachment) C0133a.m637b(value, Attachment.class)) != null) {
            C37913i.m155997r(this.f84300g.getActivity(), attachment);
        }
    }
}
