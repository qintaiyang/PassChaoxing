package kp;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.ocrnew.C19761d;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OCR_ERASURE_EXPORT")
/* renamed from: kp.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37245a extends AbstractC22898a {

    /* renamed from: k */
    public static final int f137576k = 0;

    public C37245a(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        Attachment attachment;
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 0 && data != null && resultCode == -1 && (attachment = (Attachment) data.getParcelableExtra("noteAttachment")) != null) {
            C19761d.m77809y(m91909j()).m77827R(attachment);
            C19761d.m77809y(m91909j()).m77817H();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
        C19761d.m77809y(m91909j()).m77837s();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        C19761d.m77809y(m91909j()).m77830U(this.f84536g, m91909j(), m91910k());
        C19761d.m77809y(m91909j()).m77842x(value);
    }
}
