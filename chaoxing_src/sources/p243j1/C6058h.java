package p243j1;

import com.alibaba.android.arouter.utils.C3209b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j1.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6058h implements InterfaceC6059i {

    /* renamed from: a */
    public static final Pattern f18789a = Pattern.compile("^\\s*?(.+)@(.+?)\\s*$");

    /* renamed from: b */
    public static final Pattern f18790b = Pattern.compile("^\\[(.*)\\]$");

    /* renamed from: c */
    public static final Pattern f18791c = Pattern.compile("^\\s*(((\\\\.)|[^\\s\\p{Cntrl}\\(\\)<>@,;:'\\\\\\\"\\.\\[\\]]|')+|(\"[^\"]*\"))(\\.(((\\\\.)|[^\\s\\p{Cntrl}\\(\\)<>@,;:'\\\\\\\"\\.\\[\\]]|')+|(\"[^\"]*\")))*$");

    /* renamed from: d */
    public static final C6058h f18792d = new C6058h();

    @Override // p243j1.InterfaceC6059i
    /* renamed from: a */
    public boolean mo20374a(String str) {
        if (str == null || str.endsWith(C3209b.f5673h)) {
            return false;
        }
        Matcher matcher = f18789a.matcher(str);
        return matcher.matches() && m20388e(matcher.group(1)) && m20385b(matcher.group(2));
    }

    /* renamed from: b */
    public static boolean m20385b(String str) {
        Matcher matcher = f18790b.matcher(str);
        if (!matcher.matches()) {
            return C6055e.m20378d(str) || C6055e.m20382h(str);
        }
        String strGroup = matcher.group(1);
        return m20386c(strGroup) || m20387d(strGroup);
    }

    /* renamed from: c */
    public static boolean m20386c(String str) {
        String[] strArrSplit = str.split("\\.");
        for (int i9 = 0; i9 <= 3; i9++) {
            String str2 = strArrSplit[i9];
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
    public static boolean m20387d(String str) {
        int iIntValue;
        boolean zContains = str.contains("::");
        if (zContains && str.indexOf("::") != str.lastIndexOf("::")) {
            return false;
        }
        if ((str.startsWith(":") && !str.startsWith("::")) || (str.endsWith(":") && !str.endsWith("::"))) {
            return false;
        }
        String[] strArrSplit = str.split(":");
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
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            String str2 = strArrSplit[i11];
            if (str2.length() == 0) {
                i10++;
                if (i10 > 1) {
                    return false;
                }
            } else if (str2.contains(C3209b.f5673h)) {
                if (!str.endsWith(str2) || i11 > strArrSplit.length - 1 || i11 > 6 || !m20386c(str2)) {
                    return false;
                }
                i9 += 2;
                i10 = 0;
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
                i10 = 0;
            }
            i9++;
        }
        return i9 >= 8 || zContains;
    }

    /* renamed from: e */
    public static boolean m20388e(String str) {
        if (str == null || str.length() > 64) {
            return false;
        }
        return f18791c.matcher(str).matches();
    }
}
