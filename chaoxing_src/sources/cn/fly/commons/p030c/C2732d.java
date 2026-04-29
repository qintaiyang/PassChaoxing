package cn.fly.commons.p030c;

import android.content.Context;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2723ae;
import cn.fly.commons.C2788n;
import cn.fly.tools.b.c;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.util.HashMap;

/* renamed from: cn.fly.commons.c.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2732d {

    /* renamed from: a */
    private static final String f2932a = C2788n.m3334a("005*bjbddg*bKdg");

    /* renamed from: a */
    public static synchronized HashMap<String, Object> m3029a(Context context) {
        try {
            HashMap<String, Object> map = new HashMap<>();
            HashMap<String, Object> mapM3028a = m3028a();
            boolean z = mapM3028a != null && mapM3028a.size() > 0;
            if (z) {
                HashMap map2 = new HashMap();
                if (mapM3028a.containsKey(C2788n.m3334a("0046bebabgba"))) {
                    mapM3028a.put(C2788n.m3334a("005b?bebabgba"), mapM3028a.remove(C2788n.m3334a("004*bebabgba")));
                }
                map2.putAll(mapM3028a);
                map.put(C2788n.m3334a("009%cdbgbadgcbEbafd"), map2);
            }
            String strAo = c.a(context).d().ao();
            if (!z && TextUtils.isEmpty(strAo)) {
                return null;
            }
            map.put(C2788n.m3334a("004Vbi?b@bgba"), strAo);
            m3030a(strAo);
            return map;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: b */
    public static String m3031b(Context context) {
        return C2733e.m3035b(context);
    }

    /* renamed from: a */
    private static HashMap<String, Object> m3028a() {
        HashMap<String, Object> map;
        File file = new File(FlySDK.getContext().getFilesDir().getAbsolutePath() + C2788n.m3334a("005j]fabidd$j"), f2932a);
        if (file.exists()) {
            map = (HashMap) ResHelper.readObjectFromFile(file.getAbsolutePath());
            C2723ae.m2847b().m2868b("all_ds", map);
            file.delete();
        } else {
            map = null;
        }
        return (map == null || map.isEmpty()) ? (HashMap) C2723ae.m2847b().m2872c("all_ds", null) : map;
    }

    /* renamed from: a */
    private static void m3030a(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            map.put(C2788n.m3334a("0043biWb;bgba"), str);
        }
        C2723ae.m2847b().m2868b("all_ds", map);
    }
}
