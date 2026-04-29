package tj;

import com.chaoxing.android.log.C6335d;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tj.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C40308b {

    /* renamed from: a */
    public static final String f146873a = "KeyWordManager";

    /* renamed from: b */
    public static final int f146874b = 128;

    /* renamed from: c */
    public static C40308b f146875c;

    /* renamed from: a */
    public static C40308b m163733a() {
        if (f146875c == null) {
            f146875c = new C40308b();
        }
        return f146875c;
    }

    /* renamed from: b */
    public boolean m163734b(String keyword) {
        C6335d.m22919d().m23008u().mo22909i(f146873a, "kwMaxLengthCheck keyword" + keyword);
        if (!C26117w.m106867s(keyword) && keyword.length() <= 128) {
            return true;
        }
        return false;
    }
}
