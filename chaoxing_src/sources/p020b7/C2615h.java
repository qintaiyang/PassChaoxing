package p020b7;

import a5.b;
import a5.d;
import android.app.Application;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.aicore.account.AiAccount;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aivoiceui.p176ui.C5467c;
import p196e6.C5802e;
import p219g7.C5915d;
import p386w8.C7702e;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b7.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2615h {

    /* renamed from: a */
    public static final C2615h f2014a = new C2615h();

    /* renamed from: a */
    public static C2615h m1985a() {
        return f2014a;
    }

    /* renamed from: b */
    public void m1986b() {
        AppCompatActivity appCompatActivity;
        if (!AiAccountManager.m15657c().m15660e() && (appCompatActivity = (AppCompatActivity) b.f().h()) != null && !appCompatActivity.isFinishing()) {
            C5467c.m17330c().m17336h(appCompatActivity);
        }
    }

    /* renamed from: c */
    public void m1987c(AiAccount aiAccount) {
        AiAccountManager.m15657c().m15664i(aiAccount);
    }

    /* renamed from: d */
    public void m1988d(Application application) {
        C5915d.m19960k(application);
        C5915d.m19958i(new C2608a());
        C5802e.m19538d().m19542f(application);
        C7702e.f23653e = C7910b.m26178b().mo26135C();
    }

    /* renamed from: e */
    public void m1989e() {
        d.i().s();
        d.i().c(true);
        C5467c.m17330c().m17333e();
    }
}
