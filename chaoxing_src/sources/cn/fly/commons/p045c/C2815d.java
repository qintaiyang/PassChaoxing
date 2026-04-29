package cn.fly.commons.p045c;

import android.content.Context;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2806ae;
import cn.fly.commons.C2871n;
import cn.fly.tools.p053b.C2933c;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.util.HashMap;

/* renamed from: cn.fly.commons.c.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2815d {

    /* renamed from: a */
    private static final String f3174a = C2871n.m3606a("005*bjbddg*bKdg");

    /* renamed from: a */
    public static synchronized HashMap<String, Object> m3308a(Context context) {
        try {
            HashMap<String, Object> map = new HashMap<>();
            HashMap<String, Object> mapM3307a = m3307a();
            boolean z9 = mapM3307a != null && mapM3307a.size() > 0;
            if (z9) {
                HashMap map2 = new HashMap();
                if (mapM3307a.containsKey(C2871n.m3606a("0046bebabgba"))) {
                    mapM3307a.put(C2871n.m3606a("005b?bebabgba"), mapM3307a.remove(C2871n.m3606a("004*bebabgba")));
                }
                map2.putAll(mapM3307a);
                map.put(C2871n.m3606a("009%cdbgbadgcbEbafd"), map2);
            }
            String strMo4250ao = C2933c.m4413a(context).m4418d().mo4250ao();
            if (!z9 && TextUtils.isEmpty(strMo4250ao)) {
                return null;
            }
            map.put(C2871n.m3606a("004Vbi?b@bgba"), strMo4250ao);
            m3309a(strMo4250ao);
            return map;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: b */
    public static String m3310b(Context context) {
        return C2816e.m3314b(context);
    }

    /* renamed from: a */
    private static HashMap<String, Object> m3307a() {
        HashMap<String, Object> map;
        File file = new File(FlySDK.getContext().getFilesDir().getAbsolutePath() + C2871n.m3606a("005j]fabidd$j"), f3174a);
        if (file.exists()) {
            map = (HashMap) ResHelper.readObjectFromFile(file.getAbsolutePath());
            C2806ae.m3141b().m3162b("all_ds", map);
            file.delete();
        } else {
            map = null;
        }
        return (map == null || map.isEmpty()) ? (HashMap) C2806ae.m3141b().m3166c("all_ds", null) : map;
    }

    /* renamed from: a */
    private static void m3309a(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put(C2871n.m3606a("0043biWb;bgba"), str);
        }
        C2806ae.m3141b().m3162b("all_ds", map);
    }
}
