package p206f5;

import android.content.Context;
import android.widget.Toast;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.config.AbstractC5161a;
import com.chaoxing.aicore.config.AiRobotConfig;
import java.util.ArrayList;
import java.util.List;
import p217g5.C5905a;
import p217g5.C5906b;
import p217g5.C5907c;
import p217g5.C5908d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f5.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5844b extends AbstractC5161a {

    /* renamed from: j */
    public final List<AbstractC5161a> f18421j;

    @Override // com.chaoxing.aicore.config.AbstractC5161a
    /* renamed from: a */
    public boolean mo15739a(Context context) {
        return true;
    }

    /* renamed from: l */
    public static boolean m19697l(String robotId) {
        return ("cc6477e8e3e9420caa72b35228bb2459".equals(robotId) || "357bf2660dba4420bd2d6eaec57bb57d".equals(robotId) || "5236db7d98d846eb9f1fa9e4d9d44b67".equals(robotId) || "a9f7731e77e342b09d65bd6bf6d60d03".equals(robotId) || "1f2c9f27ed4e4700b2dd2f90048ae309".equals(robotId) || "4477f84205b94d3ea80f71d0d2350fbc".equals(robotId) || "5b53664802d74d33ae2645328e778656".equals(robotId)) ? false : true;
    }

    @Override // com.chaoxing.aicore.config.AbstractC5161a
    /* renamed from: j */
    public void mo15748j(Context context) {
        for (AbstractC5161a abstractC5161a : this.f18421j) {
            if (abstractC5161a.mo15739a(context)) {
                abstractC5161a.mo15748j(context);
                m15740b(abstractC5161a);
                return;
            }
        }
        Toast.makeText(context, "请检查包名是否正确", 0).show();
    }

    public C5844b() {
        ArrayList arrayList = new ArrayList();
        this.f18421j = arrayList;
        arrayList.add(new C5908d());
        arrayList.add(new C5907c());
        arrayList.add(new C5905a());
        arrayList.add(new C5906b());
    }

    /* renamed from: m */
    public AiRobotConfig m19698m() {
        if (AiAccountManager.m15657c().m15659d().getIndustry() == 28) {
            return this.f15171d;
        }
        return this.f15170c;
    }
}
