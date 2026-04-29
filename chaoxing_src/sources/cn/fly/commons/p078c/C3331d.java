package cn.fly.commons.p078c;

import android.content.Context;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C3322ae;
import cn.fly.commons.C3387n;
import cn.fly.tools.p086b.C3449c;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.util.HashMap;

/* renamed from: cn.fly.commons.c.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3331d {

    /* renamed from: a */
    private static final String f4881a = C3387n.m6897a("005*bjbddg*bKdg");

    /* renamed from: a */
    public static synchronized HashMap<String, Object> m6599a(Context context) {
        try {
            HashMap<String, Object> map = new HashMap<>();
            HashMap<String, Object> mapM6598a = m6598a();
            boolean z11 = mapM6598a != null && mapM6598a.size() > 0;
            if (z11) {
                HashMap map2 = new HashMap();
                if (mapM6598a.containsKey(C3387n.m6897a("0046bebabgba"))) {
                    mapM6598a.put(C3387n.m6897a("005b?bebabgba"), mapM6598a.remove(C3387n.m6897a("004*bebabgba")));
                }
                map2.putAll(mapM6598a);
                map.put(C3387n.m6897a("009%cdbgbadgcbEbafd"), map2);
            }
            String strMo7541ao = C3449c.m7704a(context).m7709d().mo7541ao();
            if (!z11 && TextUtils.isEmpty(strMo7541ao)) {
                return null;
            }
            map.put(C3387n.m6897a("004Vbi?b@bgba"), strMo7541ao);
            m6600a(strMo7541ao);
            return map;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public static String m6601b(Context context) {
        return C3332e.m6605b(context);
    }

    /* renamed from: a */
    private static HashMap<String, Object> m6598a() {
        HashMap<String, Object> map;
        File file = new File(FlySDK.getContext().getFilesDir().getAbsolutePath() + C3387n.m6897a("005j]fabidd$j"), f4881a);
        if (file.exists()) {
            map = (HashMap) ResHelper.readObjectFromFile(file.getAbsolutePath());
            C3322ae.m6432b().m6453b("all_ds", map);
            file.delete();
        } else {
            map = null;
        }
        return (map == null || map.isEmpty()) ? (HashMap) C3322ae.m6432b().m6457c("all_ds", null) : map;
    }

    /* renamed from: a */
    private static void m6600a(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put(C3387n.m6897a("0043biWb;bgba"), str);
        }
        C3322ae.m6432b().m6453b("all_ds", map);
    }
}
