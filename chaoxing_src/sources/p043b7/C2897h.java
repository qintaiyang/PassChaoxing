package p043b7;

import android.app.Application;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.aicore.account.AiAccount;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import p006a5.C0092b;
import p006a5.C0094d;
import p1042w8.C41151e;
import p1147z6.C41879b;
import p537e6.C32733e;
import p599g7.C33265d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b7.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2897h {

    /* renamed from: a */
    public static final C2897h f2892a = new C2897h();

    /* renamed from: a */
    public static C2897h m4022a() {
        return f2892a;
    }

    /* renamed from: b */
    public void m4023b() {
        AppCompatActivity appCompatActivity;
        if (!AiAccountManager.m18917c().m18920e() && (appCompatActivity = (AppCompatActivity) C0092b.m378f().m386h()) != null && !appCompatActivity.isFinishing()) {
            C5993c.m20589c().m20595h(appCompatActivity);
        }
    }

    /* renamed from: c */
    public void m4024c(AiAccount aiAccount) {
        AiAccountManager.m18917c().m18924i(aiAccount);
    }

    /* renamed from: d */
    public void m4025d(Application application) {
        C33265d.m135039k(application);
        C33265d.m135037i(new C2890a());
        C32733e.m133113d().m133117f(application);
        C41151e.f149437e = C41879b.m169325b().mo91611C();
    }

    /* renamed from: e */
    public void m4026e() {
        C0094d.m406i().m423s();
        C0094d.m406i().m409c(true);
        C5993c.m20589c().m20592e();
    }
}
