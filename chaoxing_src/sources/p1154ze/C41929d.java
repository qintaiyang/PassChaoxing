package p1154ze;

import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.voice.C22820i;
import com.chaoxing.study.account.AccountManager;
import java.math.BigDecimal;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ze.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41929d implements InterfaceC41928c {

    /* renamed from: a */
    public static String f152250a = "CxAsrCallbackImpl";

    /* renamed from: b */
    public static String f152251b = "KEY_CX_ASR_PERCENT";

    /* renamed from: c */
    public static String f152252c = "0";

    /* renamed from: d */
    public static boolean f152253d = false;

    /* renamed from: e */
    public static int f152254e = 0;

    /* renamed from: f */
    public static final int f152255f = 1;

    /* renamed from: c */
    public static boolean m169658c() {
        return f152254e >= 1;
    }

    /* renamed from: d */
    public static void m169659d(String cxAsrPercent) {
        f152252c = cxAsrPercent;
        C22775j0.m91371j(C6759c.m24570a(), f152251b, cxAsrPercent);
        f152253d = m169657b();
    }

    @Override // p1154ze.InterfaceC41928c
    /* renamed from: a */
    public boolean mo169656a() {
        return f152253d && !m169658c();
    }

    public C41929d() {
        f152252c = C22775j0.m91367f(C6759c.m24570a(), f152251b, "0");
        f152253d = m169657b();
    }

    /* renamed from: b */
    public static boolean m169657b() throws NumberFormatException {
        float f11;
        long j11;
        boolean z11 = true;
        if (C22820i.m91607X() || TextUtils.equals("1", f152252c)) {
            return true;
        }
        if (TextUtils.equals("0", f152252c)) {
            return false;
        }
        try {
            f11 = Float.parseFloat(f152252c);
        } catch (Exception e11) {
            e11.printStackTrace();
            f11 = 0.0f;
        }
        if (f11 == 0.0f) {
            C6335d.m22919d().m23008u().mo22909i(f152250a, "cxAsrIsReady percent == 0");
            return false;
        }
        int iIntValue = new BigDecimal(1).divide(new BigDecimal(f152252c)).intValue();
        try {
            j11 = Long.parseLong(AccountManager.m97946E().m97969F().getPuid());
        } catch (Exception e12) {
            e12.printStackTrace();
            j11 = -1;
        }
        if (j11 % iIntValue >= 1) {
            z11 = false;
        }
        C6335d.m22919d().m23008u().mo22909i(f152250a, "cxAsrIsReady percent=" + f11 + " support=" + z11);
        return z11;
    }
}
