package p020b7;

import a5.d;
import android.content.Context;
import android.net.Uri;
import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.data.AiIntentData;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.notice.p175db.model.AiNoticeCache;
import com.chaoxing.aicore.tencent.tts.TencentFlowingTTS;
import com.chaoxing.aicore.tencent.tts.TencentTimbre;
import com.chaoxing.aivoiceui.image.AiImagePreviewActivity;
import p363u5.AbstractC7384m;
import p363u5.C7377f;
import p363u5.C7378g;
import p363u5.C7380i;
import p363u5.C7385n;
import p393x5.C7756b;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b7.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2614g implements InterfaceC2613f {
    @Override // p020b7.InterfaceC2613f
    /* renamed from: l */
    public void mo1983l(int i9, boolean z9) {
        if (i9 != 1) {
            d.i().d();
        } else {
            mo1978g();
            d.i().q();
        }
    }

    @Override // p020b7.InterfaceC2613f
    /* renamed from: j */
    public void mo1981j(Context context, AbstractC7384m abstractC7384m) {
        Uri uriM24627y0;
        if (!(abstractC7384m instanceof C7378g) || (uriM24627y0 = ((C7378g) abstractC7384m).m24627y0()) == null) {
            return;
        }
        C7910b.m26178b().mo26166p(context, uriM24627y0);
    }

    @Override // p020b7.InterfaceC2613f
    /* renamed from: a */
    public void mo1972a(Context context, AiNoticeCache aiNoticeCache) {
        C7910b.m26178b().mo26151a(context, aiNoticeCache);
    }

    @Override // p020b7.InterfaceC2613f
    /* renamed from: b */
    public void mo1973b(Context context, C7380i c7380i, AiIntentData aiIntentData) {
        C7910b.m26178b().mo26152b(context, c7380i, aiIntentData);
    }

    @Override // p020b7.InterfaceC2613f
    /* renamed from: c */
    public void mo1974c(Context context, C7385n c7385n, AiData.MicroApp microApp) {
        C7910b.m26178b().mo26153c(context, c7385n, microApp);
    }

    @Override // p020b7.InterfaceC2613f
    /* renamed from: d */
    public void mo1975d(Context context, AbstractC7384m abstractC7384m, AiData.MenuItem menuItem) {
        C7910b.m26178b().mo26154d(context, abstractC7384m, menuItem);
    }

    @Override // p020b7.InterfaceC2613f
    /* renamed from: e */
    public void mo1976e(Context context, C7377f c7377f) {
        C7910b.m26178b().mo26155e(context, c7377f);
    }

    @Override // p020b7.InterfaceC2613f
    /* renamed from: f */
    public void mo1977f(Context context, AiAgentFile aiAgentFile) {
        C7910b.m26178b().mo26156f(context, aiAgentFile);
    }

    @Override // p020b7.InterfaceC2613f
    /* renamed from: g */
    public void mo1978g() {
        MessageCenter.m16064q().m16072l();
        d.i().c(false);
    }

    @Override // p020b7.InterfaceC2613f
    /* renamed from: h */
    public void mo1979h(Context context, AbstractC7384m abstractC7384m, Object obj) {
        C7910b.m26178b().mo26174x(context, abstractC7384m, obj);
    }

    @Override // p020b7.InterfaceC2613f
    /* renamed from: i */
    public void mo1980i(AbstractC7384m abstractC7384m) {
        if (abstractC7384m.mo16144E()) {
            TencentFlowingTTS.m16905j().m16913l(abstractC7384m.m24700j(), TencentTimbre.valueOf(C7756b.m25385c()), abstractC7384m.mo24625q());
        }
    }

    @Override // p020b7.InterfaceC2613f
    /* renamed from: k */
    public void mo1982k(Context context, Uri uri) {
        AiImagePreviewActivity.m17003A5(context, uri);
    }

    @Override // p020b7.InterfaceC2613f
    /* renamed from: m */
    public void mo1984m() {
        TencentFlowingTTS.m16905j().m16907e();
    }
}
