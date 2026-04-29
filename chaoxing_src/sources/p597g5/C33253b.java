package p597g5;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.aicore.config.AbstractC5687a;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.config.AiToolItem;
import com.chaoxing.aicore.config.C5688b;
import com.chaoxing.aicore.config.C5689c;
import com.chaoxing.aicore.config.C5690d;
import com.liulishuo.okdownload.core.download.C28841g;
import p566f5.C32965a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g5.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33253b extends AbstractC5687a {
    @Override // com.chaoxing.aicore.config.AbstractC5687a
    /* renamed from: a */
    public boolean mo18999a(Context context) {
        return TextUtils.equals("com.xuexitong.firefly", context.getPackageName());
    }

    @Override // com.chaoxing.aicore.config.AbstractC5687a
    /* renamed from: j */
    public void mo19008j(Context context) {
        this.f16895a = new C5689c.b().m19047l("118788786").m19048m("TMdWmbhq7ib84Vdu27sLXRa4").m19049n("g2nsZCE4JZY1634lu2MczBn3VGaWYEVk").m19055t("5c90818a").m19050o("7bbcff065aa04a2a9ecfefb9d173c27a").m19051p("ffe80972aad147fa9f12884030052af9").m19052q(1305412496).m19053r("AKIDkLjy3xd7PULySo9KmBTcXGoAI4cx4zmO").m19054s("Thi3CBzfEbnyznR7f4MVWQNDqMk4IMK9").m19046k();
        this.f16896b = new C5688b.b().m19021g("chaoxingstudyapp").m19022h("8QDj^3D4m#aJ4+gP").m19023i("845b4136-44b9-11ef-98fa-02679e12e113").m19024j("f900d8ea-79c2-11f0-b20f-02679e7f1714").m19025k(true).m19020f();
        this.f16897c = new AiRobotConfig.C5686b().m18993h("10008360").m18996k("5236db7d98d846eb9f1fa9e4d9d44b67").m18994i("4a1e131bd4f6b1f779efed0134c34ef9").m18992g();
        this.f16898d = new AiRobotConfig.C5686b().m18993h("10008360").m18996k("eaea1348b99f4df09b0008233a2f320e").m18994i("4a1e131bd4f6b1f779efed0134c34ef9").m18992g();
        this.f16903i = true;
        C32965a.a aVar = new C32965a.a();
        AiToolItem aiToolItem = AiToolItem.camera;
        AiToolItem aiToolItem2 = AiToolItem.image;
        AiToolItem aiToolItem3 = AiToolItem.file;
        this.f16899e = aVar.m134025g(new AiToolItem[]{aiToolItem, aiToolItem2, aiToolItem3, AiToolItem.cloud}).m134021c(new String[]{"epub", "txt", "mobi", "pdf", "doc", "docx"}).m134020b(5).m134022d(20971520L).m134023e(1).m134019a();
        this.f16900f = new C32965a.a().m134025g(new AiToolItem[]{aiToolItem, aiToolItem2, aiToolItem3}).m134021c(new String[]{"doc", "docx", "xls", "xlsx", "ppt", "pptx", "pdf", "csv"}).m134020b(1).m134022d(545259520L).m134023e(1).m134024f(545259520L).m134019a();
        this.f16901g = new C32965a.a().m134025g(new AiToolItem[]{aiToolItem3}).m134021c(new String[]{"xls", "xlsx", "csv"}).m134020b(Integer.MAX_VALUE).m134022d(C28841g.f108546e).m134019a();
        this.f16902h = new C5690d.b().m19070h(true).m19072j(true).m19075m(false).m19071i(true).m19074l(true).m19073k(true).m19069g();
    }
}
