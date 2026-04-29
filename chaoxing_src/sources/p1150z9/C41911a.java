package p1150z9;

import androidx.annotation.NonNull;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.HttpUrl;
import p1078x9.C41341a;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: z9.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41911a {
    /* renamed from: a */
    public static String m169488a(@NonNull List<Cookie> cookies) {
        StringBuilder sb2 = new StringBuilder();
        int size = cookies.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 > 0) {
                sb2.append("; ");
            }
            Cookie cookie = cookies.get(i11);
            sb2.append(cookie.name());
            sb2.append(C32947a.f126952h);
            sb2.append(cookie.value());
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public static List<Cookie> m169489b(@NonNull HttpUrl url) {
        ArrayList arrayList = new ArrayList();
        String strM167338a = C41341a.m167338a(url.toString());
        if (!C33960f.m137127c(strM167338a)) {
            for (String str : strM167338a.split(";")) {
                Cookie cookie = Cookie.parse(url, str);
                if (cookie != null) {
                    arrayList.add(cookie);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static void m169490c(@NonNull HttpUrl url, @NonNull List<Cookie> cookies) {
        ArrayList arrayList = new ArrayList();
        Iterator<Cookie> it = cookies.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toString());
        }
        C41341a.m167339b(url.toString(), arrayList);
    }
}
