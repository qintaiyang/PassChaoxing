package gp;

import android.app.Activity;
import com.chaoxing.mobile.chat.manager.C8683a;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.p295ui.WebClient;
import cu.C32300a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_AICHAT_APP")
/* renamed from: gp.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33378b extends AbstractC22898a {
    public C33378b(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public final void m135236G(String value) {
        C32300a.m131644a().m131646b().mo4595a(this.f84530a, new WebLink().setTitle("").setToolbarType(2).setUrl(C8683a.f28434g));
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m135236G(value);
    }
}
