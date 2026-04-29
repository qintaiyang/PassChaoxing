package p038b2;

import android.text.TextUtils;
import com.alipay.sdk.app.PayResultActivity;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import java.util.Collections;
import java.util.List;
import p502d2.C32376a;
import p533e2.C32695a;
import p774n2.C37855k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2853a {

    /* renamed from: a */
    public static String f2832a = "";

    /* renamed from: b */
    public static final C32695a.b f2833b;

    /* renamed from: c */
    public static final C32695a.b f2834c;

    /* renamed from: d */
    public static List<C32695a.b> f2835d;

    static {
        C32695a.b bVar = new C32695a.b(C37855k.f139782b, 73, C32376a.f125330j);
        f2833b = bVar;
        f2834c = new C32695a.b(PayResultActivity.f9679d, 40, "e6b1bdcb890370f2f2419fe06d0fdf7628ad0083d52da1ecfe991164711bbf9297e75353de96f1740695d07610567b1240549af9cbd87d06919ac31c859ad37ab6907c311b4756e1e208775989a4f691bff4bbbc58174d2a96b1d0d970a05114d7ee57dfc33b1bafaf6e0d820e838427018b6435f903df04ba7fd34d73f843df9434b164e0220baabb10c8978c3f4c6b7da79d8220a968356d15090dea07df9606f665cbec14d218dd3d691cce2866a58840971b6a57b76af88b1a65fdffd2c080281a6ab20be5879e0330eb7ff70871ce684e7174ada5dc3159c461375a0796b17ce7beca83cf34f65976d237aee993db48d34a4e344f4d8b7e99119168bdd7");
        f2835d = Collections.singletonList(bVar);
    }

    /* renamed from: a */
    public static String m3124a() {
        return f2832a;
    }

    /* renamed from: b */
    public static void m3125b(String str) {
        f2832a = str;
        str.getClass();
        if (str.equals("hk")) {
            f2835d = Collections.singletonList(f2834c);
        } else {
            f2835d = Collections.singletonList(f2833b);
        }
    }

    /* renamed from: c */
    public static boolean m3126c() {
        return TextUtils.isEmpty(f2832a) || TextUtils.equals(AdvanceSetting.CLEAR_NOTIFICATION, f2832a);
    }
}
