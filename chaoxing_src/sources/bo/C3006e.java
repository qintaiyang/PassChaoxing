package bo;

import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bo.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3006e {

    /* renamed from: a */
    public static final String f3238a = "data_key_app_center_unit";

    /* renamed from: b */
    public static final String f3239b = "data_key_app_center_search";

    /* renamed from: c */
    public static final Map<String, List<InviteCode>> f3240c = new HashMap();

    /* renamed from: a */
    public static void m4540a(String dataKey) {
        f3240c.remove(dataKey);
    }

    /* renamed from: b */
    public static List<InviteCode> m4541b(String dataKey) {
        return f3240c.remove(dataKey);
    }

    /* renamed from: c */
    public static void m4542c(String dataKey, List<InviteCode> codeList) {
        f3240c.put(dataKey, codeList);
    }
}
