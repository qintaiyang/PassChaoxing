package so;

import android.text.TextUtils;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.study.account.AccountManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p509d9.C32466b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: so.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40078a {

    /* renamed from: a */
    public static final List<String> f146076a;

    static {
        ArrayList arrayList = new ArrayList();
        f146076a = arrayList;
        arrayList.add("15304064");
        arrayList.add("15684428");
        arrayList.add("17327127");
        arrayList.add("17416512");
        arrayList.add("17782366");
        arrayList.add("18092520");
        arrayList.add("18218856");
        arrayList.add("18252955");
        arrayList.add("19444726");
        arrayList.add("21024571");
        arrayList.add("21024575");
        arrayList.add("21024597");
        arrayList.add("21024684");
        arrayList.add("21024712");
        arrayList.add("21024743");
        arrayList.add("21024753");
        arrayList.add("21024789");
        arrayList.add("21024836");
        arrayList.add("21024869");
        arrayList.add("21024873");
        arrayList.add("21024877");
        arrayList.add("21024925");
        arrayList.add("21024940");
        arrayList.add("21024996");
        arrayList.add("21025048");
        arrayList.add("21025049");
        arrayList.add("21025056");
        arrayList.add("21025086");
        arrayList.add("21025089");
        arrayList.add("21025109");
        arrayList.add("21025149");
        arrayList.add("21025275");
        arrayList.add("21025335");
        arrayList.add("21025342");
        arrayList.add("21025345");
        arrayList.add("21025355");
        arrayList.add("21025429");
        arrayList.add("21025454");
        arrayList.add("21025456");
        arrayList.add("21025506");
        arrayList.add("21025509");
        arrayList.add("21025524");
        arrayList.add("21025534");
        arrayList.add("21481432");
        arrayList.add("21481449");
        arrayList.add("21481490");
        arrayList.add("21481522");
        arrayList.add("21481647");
        arrayList.add("21481661");
        arrayList.add("21481787");
        arrayList.add("21481795");
        arrayList.add("21481891");
        arrayList.add("21481924");
        arrayList.add("21482000");
        arrayList.add("21482138");
        arrayList.add("21482191");
        arrayList.add("21482349");
        arrayList.add("21661941");
        arrayList.add("21662436");
        arrayList.add("21662450");
        arrayList.add("21662457");
        arrayList.add("21662616");
        arrayList.add("21662633");
        arrayList.add("21662639");
        arrayList.add("21662714");
        arrayList.add("21662722");
        arrayList.add("21662742");
        arrayList.add("21662760");
        arrayList.add("21662769");
        arrayList.add("21662778");
        arrayList.add("21662795");
        arrayList.add("21663759");
        arrayList.add("21663766");
        arrayList.add("23017715");
        arrayList.add("23066401");
        arrayList.add("24454603");
        arrayList.add("25483242");
        arrayList.add("27053575");
        arrayList.add("33736132");
        arrayList.add("46554541");
        arrayList.add("48869505");
        arrayList.add("61925515");
        arrayList.add("68816910");
        arrayList.add("71120622");
        arrayList.add("86493421");
        arrayList.add("143904965");
    }

    /* renamed from: a */
    public static boolean m162931a() {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C32466b.m132284e(C8104e.m30969l().m30979m())) {
            return false;
        }
        if (Objects.equals(puid, "96266791") || Objects.equals(puid, "22703503") || Objects.equals(puid, "27444265")) {
            return true;
        }
        if (TextUtils.isDigitsOnly(puid)) {
            try {
                long j11 = Long.parseLong(puid) % 10;
                if (j11 == 3 || j11 == 7) {
                    if (!f146076a.contains(puid)) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
