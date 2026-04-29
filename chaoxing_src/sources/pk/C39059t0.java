package pk;

import android.graphics.Color;
import android.text.TextUtils;
import android.util.ArrayMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pk.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C39059t0 {

    /* renamed from: a */
    public static final String[] f142103a = {"#ff555d", "#ff8d27", "#5e8bff", "#37e08f", "#a468ff", "#ffc21d", "#e14fea", "#ff7faf", "#3de3d9", "#00b5f9", "#75c6a3", "#62e3ff", "#b7ef7b", "#da86a0", "#91a0ca"};

    /* renamed from: b */
    public static final Map<String, String> f142104b = new ArrayMap();

    /* renamed from: c */
    public static final Random f142105c = new Random();

    /* renamed from: a */
    public static void m159050a() {
        f142104b.clear();
    }

    /* renamed from: b */
    public static int m159051b(String type) {
        Map<String, String> map = f142104b;
        String str = map.get(type);
        if (!TextUtils.isEmpty(str)) {
            return Color.parseColor(str);
        }
        m159053d(new String[]{type});
        return Color.parseColor(map.get(type));
    }

    /* renamed from: c */
    public static void m159052c(List<String> types) {
        if (types == null || types.isEmpty()) {
            return;
        }
        String[] strArr = new String[types.size()];
        types.toArray(strArr);
        m159053d(strArr);
    }

    /* renamed from: d */
    public static void m159053d(String[] types) {
        if (types == null || types.length == 0) {
            return;
        }
        if (!f142104b.isEmpty()) {
            int i11 = 0;
            for (String str : types) {
                if (!f142104b.containsKey(str)) {
                    i11++;
                }
            }
            if (i11 == 0) {
                return;
            }
            String[] strArr = new String[i11];
            int length = types.length;
            for (int i12 = 0; i12 < length; i12++) {
                String str2 = types[i12];
                if (!f142104b.containsKey(str2)) {
                    strArr[i12] = str2;
                }
            }
            types = strArr;
        }
        int size = f142104b.size();
        int length2 = types.length;
        for (int i13 = 0; i13 < length2; i13++) {
            String str3 = types[i13];
            int i14 = i13 + size;
            String[] strArr2 = f142103a;
            if (i14 < strArr2.length) {
                m159054e(str3, strArr2[i14]);
            } else {
                m159054e(str3, m159055f());
            }
        }
    }

    /* renamed from: e */
    public static void m159054e(String type, String color) {
        f142104b.put(type, color);
    }

    /* renamed from: f */
    public static String m159055f() {
        Random random = f142105c;
        String upperCase = Integer.toHexString(random.nextInt(256)).toUpperCase();
        String upperCase2 = Integer.toHexString(random.nextInt(256)).toUpperCase();
        String upperCase3 = Integer.toHexString(random.nextInt(256)).toUpperCase();
        if (upperCase.length() == 1) {
            upperCase = "0" + upperCase;
        }
        if (upperCase2.length() == 1) {
            upperCase2 = "0" + upperCase2;
        }
        if (upperCase3.length() == 1) {
            upperCase3 = "0" + upperCase3;
        }
        String str = "#" + upperCase + upperCase2 + upperCase3;
        Iterator<String> it = f142104b.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (str.equals(it.next())) {
                m159055f();
                break;
            }
        }
        return str;
    }
}
