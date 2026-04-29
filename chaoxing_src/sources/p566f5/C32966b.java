package p566f5;

import android.content.Context;
import android.widget.Toast;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.config.AbstractC5687a;
import com.chaoxing.aicore.config.AiRobotConfig;
import java.util.ArrayList;
import java.util.List;
import p597g5.C33252a;
import p597g5.C33253b;
import p597g5.C33254c;
import p597g5.C33255d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f5.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32966b extends AbstractC5687a {

    /* renamed from: j */
    public final List<AbstractC5687a> f127074j;

    @Override // com.chaoxing.aicore.config.AbstractC5687a
    /* renamed from: a */
    public boolean mo18999a(Context context) {
        return true;
    }

    /* renamed from: l */
    public static boolean m134026l(String robotId) {
        return ("cc6477e8e3e9420caa72b35228bb2459".equals(robotId) || "357bf2660dba4420bd2d6eaec57bb57d".equals(robotId) || "5236db7d98d846eb9f1fa9e4d9d44b67".equals(robotId) || "a9f7731e77e342b09d65bd6bf6d60d03".equals(robotId) || "1f2c9f27ed4e4700b2dd2f90048ae309".equals(robotId) || "4477f84205b94d3ea80f71d0d2350fbc".equals(robotId) || "5b53664802d74d33ae2645328e778656".equals(robotId)) ? false : true;
    }

    @Override // com.chaoxing.aicore.config.AbstractC5687a
    /* renamed from: j */
    public void mo19008j(Context context) {
        for (AbstractC5687a abstractC5687a : this.f127074j) {
            if (abstractC5687a.mo18999a(context)) {
                abstractC5687a.mo19008j(context);
                m19000b(abstractC5687a);
                return;
            }
        }
        Toast.makeText(context, "请检查包名是否正确", 0).show();
    }

    public C32966b() {
        ArrayList arrayList = new ArrayList();
        this.f127074j = arrayList;
        arrayList.add(new C33255d());
        arrayList.add(new C33254c());
        arrayList.add(new C33252a());
        arrayList.add(new C33253b());
    }

    /* renamed from: m */
    public AiRobotConfig m134027m() {
        if (AiAccountManager.m18917c().m18919d().getIndustry() == 28) {
            return this.f16898d;
        }
        return this.f16897c;
    }
}
