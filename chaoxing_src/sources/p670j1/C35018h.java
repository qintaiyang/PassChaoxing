package p670j1;

import com.alibaba.android.arouter.utils.C3734b;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j1.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C35018h implements InterfaceC35019i {

    /* renamed from: a */
    public static final Pattern f132479a = Pattern.compile("^\\s*?(.+)@(.+?)\\s*$");

    /* renamed from: b */
    public static final Pattern f132480b = Pattern.compile("^\\[(.*)\\]$");

    /* renamed from: c */
    public static final Pattern f132481c = Pattern.compile("^\\s*(((\\\\.)|[^\\s\\p{Cntrl}\\(\\)<>@,;:'\\\\\\\"\\.\\[\\]]|')+|(\"[^\"]*\"))(\\.(((\\\\.)|[^\\s\\p{Cntrl}\\(\\)<>@,;:'\\\\\\\"\\.\\[\\]]|')+|(\"[^\"]*\")))*$");

    /* renamed from: d */
    public static final C35018h f132482d = new C35018h();

    @Override // p670j1.InterfaceC35019i
    /* renamed from: a */
    public boolean mo139025a(String str) {
        if (str == null || str.endsWith(C3734b.f7400h)) {
            return false;
        }
        Matcher matcher = f132479a.matcher(str);
        return matcher.matches() && m139039e(matcher.group(1)) && m139036b(matcher.group(2));
    }

    /* renamed from: b */
    public static boolean m139036b(String str) {
        Matcher matcher = f132480b.matcher(str);
        if (!matcher.matches()) {
            return C35015e.m139029d(str) || C35015e.m139033h(str);
        }
        String strGroup = matcher.group(1);
        return m139037c(strGroup) || m139038d(strGroup);
    }

    /* renamed from: c */
    public static boolean m139037c(String str) {
        String[] strArrSplit = str.split("\\.");
        for (int i11 = 0; i11 <= 3; i11++) {
            String str2 = strArrSplit[i11];
            if (str2 != null && str2.length() != 0) {
                try {
                    if (Integer.parseInt(str2) > 255) {
                        return false;
                    }
                    if (str2.length() > 1 && str2.startsWith("0")) {
                        return false;
                    }
                } catch (NumberFormatException unused) {
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m139038d(String str) {
        int iIntValue;
        boolean zContains = str.contains("::");
        if (zContains && str.indexOf("::") != str.lastIndexOf("::")) {
            return false;
        }
        if ((str.startsWith(Constants.COLON_SEPARATOR) && !str.startsWith("::")) || (str.endsWith(Constants.COLON_SEPARATOR) && !str.endsWith("::"))) {
            return false;
        }
        String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
        if (zContains) {
            ArrayList arrayList = new ArrayList(Arrays.asList(strArrSplit));
            if (str.endsWith("::")) {
                arrayList.add("");
            } else if (str.startsWith("::") && !arrayList.isEmpty()) {
                arrayList.remove(0);
            }
            strArrSplit = (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
        if (strArrSplit.length > 8) {
            return false;
        }
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < strArrSplit.length; i13++) {
            String str2 = strArrSplit[i13];
            if (str2.length() == 0) {
                i12++;
                if (i12 > 1) {
                    return false;
                }
            } else if (str2.contains(C3734b.f7400h)) {
                if (!str.endsWith(str2) || i13 > strArrSplit.length - 1 || i13 > 6 || !m139037c(str2)) {
                    return false;
                }
                i11 += 2;
                i12 = 0;
            } else {
                if (str2.length() > 4) {
                    return false;
                }
                try {
                    iIntValue = Integer.valueOf(str2, 16).intValue();
                } catch (NumberFormatException unused) {
                }
                if (iIntValue < 0 || iIntValue > 65535) {
                    return false;
                }
                i12 = 0;
            }
            i11++;
        }
        return i11 >= 8 || zContains;
    }

    /* renamed from: e */
    public static boolean m139039e(String str) {
        if (str == null || str.length() > 64) {
            return false;
        }
        return f132481c.matcher(str).matches();
    }
}
