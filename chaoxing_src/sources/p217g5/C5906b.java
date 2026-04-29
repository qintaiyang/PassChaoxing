package p217g5;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.aicore.config.AbstractC5161a;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.config.AiToolItem;
import com.chaoxing.aicore.config.C5162b;
import com.chaoxing.aicore.config.C5163c;
import com.chaoxing.aicore.config.C5164d;
import p206f5.C5843a;
import p342s4.C7181c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g5.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5906b extends AbstractC5161a {
    @Override // com.chaoxing.aicore.config.AbstractC5161a
    /* renamed from: a */
    public boolean mo15739a(Context context) {
        return TextUtils.equals("com.xuexitong.firefly", context.getPackageName());
    }

    @Override // com.chaoxing.aicore.config.AbstractC5161a
    /* renamed from: j */
    public void mo15748j(Context context) {
        this.f15168a = new C5163c.b().m15787l("118788786").m15788m("TMdWmbhq7ib84Vdu27sLXRa4").m15789n("g2nsZCE4JZY1634lu2MczBn3VGaWYEVk").m15795t("5c90818a").m15790o("7bbcff065aa04a2a9ecfefb9d173c27a").m15791p("ffe80972aad147fa9f12884030052af9").m15792q(1305412496).m15793r("AKIDkLjy3xd7PULySo9KmBTcXGoAI4cx4zmO").m15794s("Thi3CBzfEbnyznR7f4MVWQNDqMk4IMK9").m15786k();
        this.f15169b = new C5162b.b().m15761g("chaoxingstudyapp").m15762h("8QDj^3D4m#aJ4+gP").m15763i("845b4136-44b9-11ef-98fa-02679e12e113").m15764j("f900d8ea-79c2-11f0-b20f-02679e7f1714").m15765k(true).m15760f();
        this.f15170c = new AiRobotConfig.C5160b().m15733h("10008360").m15736k("5236db7d98d846eb9f1fa9e4d9d44b67").m15734i("4a1e131bd4f6b1f779efed0134c34ef9").m15732g();
        this.f15171d = new AiRobotConfig.C5160b().m15733h("10008360").m15736k("eaea1348b99f4df09b0008233a2f320e").m15734i("4a1e131bd4f6b1f779efed0134c34ef9").m15732g();
        this.f15176i = true;
        C5843a.a aVar = new C5843a.a();
        AiToolItem aiToolItem = AiToolItem.camera;
        AiToolItem aiToolItem2 = AiToolItem.image;
        AiToolItem aiToolItem3 = AiToolItem.file;
        this.f15172e = aVar.m19696g(new AiToolItem[]{aiToolItem, aiToolItem2, aiToolItem3, AiToolItem.cloud}).m19692c(new String[]{C7181c.f22528O, C7181c.f22535b, "mobi", C7181c.f22534a, C7181c.f22536c, C7181c.f22537d}).m19691b(5).m19693d(20971520L).m19694e(1).m19690a();
        this.f15173f = new C5843a.a().m19696g(new AiToolItem[]{aiToolItem, aiToolItem2, aiToolItem3}).m19692c(new String[]{C7181c.f22536c, C7181c.f22537d, C7181c.f22538e, C7181c.f22539f, C7181c.f22540g, C7181c.f22541h, C7181c.f22534a, "csv"}).m19691b(1).m19693d(545259520L).m19694e(1).m19695f(545259520L).m19690a();
        this.f15174g = new C5843a.a().m19696g(new AiToolItem[]{aiToolItem3}).m19692c(new String[]{C7181c.f22538e, C7181c.f22539f, "csv"}).m19691b(Integer.MAX_VALUE).m19693d(5242880L).m19690a();
        this.f15175h = new C5164d.b().m15810h(true).m15812j(true).m15815m(false).m15811i(true).m15814l(true).m15813k(true).m15809g();
    }
}
