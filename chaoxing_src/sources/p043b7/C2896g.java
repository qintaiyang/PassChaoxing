package p043b7;

import android.content.Context;
import android.net.Uri;
import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.data.AiIntentData;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.notice.p208db.model.AiNoticeCache;
import com.chaoxing.aicore.tencent.tts.TencentFlowingTTS;
import com.chaoxing.aicore.tencent.tts.TencentTimbre;
import com.chaoxing.aivoiceui.image.AiImagePreviewActivity;
import p006a5.C0094d;
import p1074x5.C41309b;
import p1147z6.C41879b;
import p978u5.AbstractC40454m;
import p978u5.C40447f;
import p978u5.C40448g;
import p978u5.C40450i;
import p978u5.C40455n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b7.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2896g implements InterfaceC2895f {
    @Override // p043b7.InterfaceC2895f
    /* renamed from: l */
    public void mo4020l(int i11, boolean z11) {
        if (i11 != 1) {
            C0094d.m406i().m410d();
        } else {
            mo4015g();
            C0094d.m406i().m421q();
        }
    }

    @Override // p043b7.InterfaceC2895f
    /* renamed from: j */
    public void mo4018j(Context context, AbstractC40454m abstractC40454m) {
        Uri uriM164405y0;
        if (!(abstractC40454m instanceof C40448g) || (uriM164405y0 = ((C40448g) abstractC40454m).m164405y0()) == null) {
            return;
        }
        C41879b.m169325b().mo91644p(context, uriM164405y0);
    }

    @Override // p043b7.InterfaceC2895f
    /* renamed from: a */
    public void mo4009a(Context context, AiNoticeCache aiNoticeCache) {
        C41879b.m169325b().mo91629a(context, aiNoticeCache);
    }

    @Override // p043b7.InterfaceC2895f
    /* renamed from: b */
    public void mo4010b(Context context, C40450i c40450i, AiIntentData aiIntentData) {
        C41879b.m169325b().mo91630b(context, c40450i, aiIntentData);
    }

    @Override // p043b7.InterfaceC2895f
    /* renamed from: c */
    public void mo4011c(Context context, C40455n c40455n, AiData.MicroApp microApp) {
        C41879b.m169325b().mo91631c(context, c40455n, microApp);
    }

    @Override // p043b7.InterfaceC2895f
    /* renamed from: d */
    public void mo4012d(Context context, AbstractC40454m abstractC40454m, AiData.MenuItem menuItem) {
        C41879b.m169325b().mo91632d(context, abstractC40454m, menuItem);
    }

    @Override // p043b7.InterfaceC2895f
    /* renamed from: e */
    public void mo4013e(Context context, C40447f c40447f) {
        C41879b.m169325b().mo91633e(context, c40447f);
    }

    @Override // p043b7.InterfaceC2895f
    /* renamed from: f */
    public void mo4014f(Context context, AiAgentFile aiAgentFile) {
        C41879b.m169325b().mo91634f(context, aiAgentFile);
    }

    @Override // p043b7.InterfaceC2895f
    /* renamed from: g */
    public void mo4015g() {
        MessageCenter.m19324q().m19332l();
        C0094d.m406i().m409c(false);
    }

    @Override // p043b7.InterfaceC2895f
    /* renamed from: h */
    public void mo4016h(Context context, AbstractC40454m abstractC40454m, Object obj) {
        C41879b.m169325b().mo91652x(context, abstractC40454m, obj);
    }

    @Override // p043b7.InterfaceC2895f
    /* renamed from: i */
    public void mo4017i(AbstractC40454m abstractC40454m) {
        if (abstractC40454m.mo19404E()) {
            TencentFlowingTTS.m20164j().m20172l(abstractC40454m.m164478j(), TencentTimbre.valueOf(C41309b.m167128c()), abstractC40454m.mo164403q());
        }
    }

    @Override // p043b7.InterfaceC2895f
    /* renamed from: k */
    public void mo4019k(Context context, Uri uri) {
        AiImagePreviewActivity.m20262A5(context, uri);
    }

    @Override // p043b7.InterfaceC2895f
    /* renamed from: m */
    public void mo4021m() {
        TencentFlowingTTS.m20164j().m20166e();
    }
}
