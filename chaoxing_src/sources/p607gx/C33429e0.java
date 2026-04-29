package p607gx;

import com.chaoxing.mobile.note.dao.C17340l;
import com.chaoxing.mobile.study.home.mainpage.RecommendType;
import com.google.zxing.C26984k;
import io.noties.markwon.ext.latex.C34207e;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33429e0 extends AbstractC33449t {

    /* renamed from: g */
    public static final Pattern f128089g = Pattern.compile("BEGIN:VCARD", 2);

    /* renamed from: h */
    public static final Pattern f128090h = Pattern.compile("\\d{4}-?\\d{2}-?\\d{2}");

    /* renamed from: i */
    public static final Pattern f128091i = Pattern.compile("\r\n[ \t]");

    /* renamed from: j */
    public static final Pattern f128092j = Pattern.compile("\\\\[nN]");

    /* renamed from: k */
    public static final Pattern f128093k = Pattern.compile("\\\\([,;\\\\])");

    /* renamed from: l */
    public static final Pattern f128094l = Pattern.compile("=");

    /* renamed from: m */
    public static final Pattern f128095m = Pattern.compile(";");

    /* renamed from: n */
    public static final Pattern f128096n = Pattern.compile("(?<!\\\\);+");

    /* renamed from: o */
    public static final Pattern f128097o = Pattern.compile(",");

    /* renamed from: p */
    public static final Pattern f128098p = Pattern.compile("[;,]");

    /* renamed from: A */
    public static String[] m135429A(Collection<List<String>> collection) {
        String strSubstring;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(collection.size());
        for (List<String> list : collection) {
            String str = list.get(0);
            if (str != null && !str.isEmpty()) {
                int i11 = 1;
                while (true) {
                    if (i11 >= list.size()) {
                        strSubstring = null;
                        break;
                    }
                    strSubstring = list.get(i11);
                    int iIndexOf = strSubstring.indexOf(61);
                    if (iIndexOf < 0) {
                        break;
                    }
                    if (C17340l.f61902g.equalsIgnoreCase(strSubstring.substring(0, iIndexOf))) {
                        strSubstring = strSubstring.substring(iIndexOf + 1);
                        break;
                    }
                    i11++;
                }
                arrayList.add(strSubstring);
            }
        }
        return (String[]) arrayList.toArray(AbstractC33449t.f128170f);
    }

    /* renamed from: r */
    public static void m135431r(Iterable<List<String>> iterable) {
        int iIndexOf;
        if (iterable != null) {
            for (List<String> list : iterable) {
                String str = list.get(0);
                String[] strArr = new String[5];
                int i11 = 0;
                int i12 = 0;
                while (i11 < 4 && (iIndexOf = str.indexOf(59, i12)) >= 0) {
                    strArr[i11] = str.substring(i12, iIndexOf);
                    i11++;
                    i12 = iIndexOf + 1;
                }
                strArr[i11] = str.substring(i12);
                StringBuilder sb2 = new StringBuilder(100);
                m135435v(strArr, 3, sb2);
                m135435v(strArr, 1, sb2);
                m135435v(strArr, 2, sb2);
                m135435v(strArr, 0, sb2);
                m135435v(strArr, 4, sb2);
                list.set(0, sb2.toString().trim());
            }
        }
    }

    /* renamed from: s */
    public static boolean m135432s(CharSequence charSequence) {
        return charSequence == null || f128090h.matcher(charSequence).matches();
    }

    /* renamed from: u */
    public static List<List<String>> m135434u(CharSequence charSequence, String str, boolean z11, boolean z12) {
        ArrayList arrayList;
        boolean z13;
        String str2;
        String str3;
        int iIndexOf;
        int i11;
        String strReplaceAll;
        int length = str.length();
        int i12 = 0;
        int i13 = 0;
        ArrayList arrayList2 = null;
        while (i13 < length) {
            int i14 = 2;
            Matcher matcher = Pattern.compile("(?:^|\n)" + ((Object) charSequence) + "(?:;([^:]*))?:", 2).matcher(str);
            if (i13 > 0) {
                i13--;
            }
            if (!matcher.find(i13)) {
                break;
            }
            int iEnd = matcher.end(i12);
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                String[] strArrSplit = f128095m.split(strGroup);
                int length2 = strArrSplit.length;
                int i15 = 0;
                arrayList = null;
                z13 = false;
                str2 = null;
                str3 = null;
                while (i15 < length2) {
                    String str4 = strArrSplit[i15];
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    arrayList.add(str4);
                    String[] strArrSplit2 = f128094l.split(str4, i14);
                    if (strArrSplit2.length > 1) {
                        String str5 = strArrSplit2[0];
                        String str6 = strArrSplit2[1];
                        if ("ENCODING".equalsIgnoreCase(str5) && "QUOTED-PRINTABLE".equalsIgnoreCase(str6)) {
                            z13 = true;
                        } else if ("CHARSET".equalsIgnoreCase(str5)) {
                            str2 = str6;
                        } else if ("VALUE".equalsIgnoreCase(str5)) {
                            str3 = str6;
                        }
                    }
                    i15++;
                    i14 = 2;
                }
            } else {
                arrayList = null;
                z13 = false;
                str2 = null;
                str3 = null;
            }
            int i16 = iEnd;
            while (true) {
                iIndexOf = str.indexOf(10, i16);
                if (iIndexOf < 0) {
                    break;
                }
                if (iIndexOf < str.length() - 1) {
                    int i17 = iIndexOf + 1;
                    if (str.charAt(i17) == ' ' || str.charAt(i17) == '\t') {
                        i16 = iIndexOf + 2;
                    }
                }
                if (!z13 || ((iIndexOf < 1 || str.charAt(iIndexOf - 1) != '=') && (iIndexOf < 2 || str.charAt(iIndexOf - 2) != '='))) {
                    break;
                }
                i16 = iIndexOf + 1;
            }
            if (iIndexOf < 0) {
                i11 = length;
            } else if (iIndexOf <= iEnd) {
                i11 = iIndexOf + 1;
            } else {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(1);
                }
                if (iIndexOf >= 1 && str.charAt(iIndexOf - 1) == '\r') {
                    iIndexOf--;
                }
                String strSubstring = str.substring(iEnd, iIndexOf);
                if (z11) {
                    strSubstring = strSubstring.trim();
                }
                if (z13) {
                    strReplaceAll = m135430q(strSubstring, str2);
                    if (z12) {
                        strReplaceAll = f128096n.matcher(strReplaceAll).replaceAll("\n").trim();
                    }
                } else {
                    if (z12) {
                        strSubstring = f128096n.matcher(strSubstring).replaceAll("\n").trim();
                    }
                    strReplaceAll = f128093k.matcher(f128092j.matcher(f128091i.matcher(strSubstring).replaceAll("")).replaceAll("\n")).replaceAll("$1");
                }
                if ("uri".equals(str3)) {
                    try {
                        strReplaceAll = URI.create(strReplaceAll).getSchemeSpecificPart();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                if (arrayList == null) {
                    ArrayList arrayList3 = new ArrayList(1);
                    arrayList3.add(strReplaceAll);
                    arrayList2.add(arrayList3);
                    i11 = iIndexOf + 1;
                } else {
                    arrayList.add(0, strReplaceAll);
                    arrayList2.add(arrayList);
                    i11 = iIndexOf + 1;
                }
            }
            i13 = i11;
            i12 = 0;
        }
        return arrayList2;
    }

    /* renamed from: v */
    public static void m135435v(String[] strArr, int i11, StringBuilder sb2) {
        String str = strArr[i11];
        if (str == null || str.isEmpty()) {
            return;
        }
        if (sb2.length() > 0) {
            sb2.append(C34207e.f129636e);
        }
        sb2.append(strArr[i11]);
    }

    /* renamed from: y */
    public static String m135437y(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* renamed from: z */
    public static String[] m135438z(Collection<List<String>> collection) {
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<List<String>> it = collection.iterator();
        while (it.hasNext()) {
            String str = it.next().get(0);
            if (str != null && !str.isEmpty()) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(AbstractC33449t.f128170f);
    }

    /* renamed from: q */
    public static String m135430q(CharSequence charSequence, String str) {
        char cCharAt;
        int length = charSequence.length();
        StringBuilder sb2 = new StringBuilder(length);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i11 = 0;
        while (i11 < length) {
            char cCharAt2 = charSequence.charAt(i11);
            if (cCharAt2 != '\n' && cCharAt2 != '\r') {
                if (cCharAt2 != '=') {
                    m135436w(byteArrayOutputStream, str, sb2);
                    sb2.append(cCharAt2);
                } else if (i11 < length - 2 && (cCharAt = charSequence.charAt(i11 + 1)) != '\r' && cCharAt != '\n') {
                    i11 += 2;
                    char cCharAt3 = charSequence.charAt(i11);
                    int iM135539l = AbstractC33449t.m135539l(cCharAt);
                    int iM135539l2 = AbstractC33449t.m135539l(cCharAt3);
                    if (iM135539l >= 0 && iM135539l2 >= 0) {
                        byteArrayOutputStream.write((iM135539l << 4) + iM135539l2);
                    }
                }
            }
            i11++;
        }
        m135436w(byteArrayOutputStream, str, sb2);
        return sb2.toString();
    }

    /* renamed from: t */
    public static List<String> m135433t(CharSequence charSequence, String str, boolean z11, boolean z12) {
        List<List<String>> listM135434u = m135434u(charSequence, str, z11, z12);
        if (listM135434u != null && !listM135434u.isEmpty()) {
            return listM135434u.get(0);
        }
        return null;
    }

    /* renamed from: w */
    public static void m135436w(ByteArrayOutputStream byteArrayOutputStream, String str, StringBuilder sb2) {
        String str2;
        if (byteArrayOutputStream.size() > 0) {
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (str == null) {
                str2 = new String(byteArray, StandardCharsets.UTF_8);
            } else {
                try {
                    str2 = new String(byteArray, str);
                } catch (UnsupportedEncodingException unused) {
                    str2 = new String(byteArray, StandardCharsets.UTF_8);
                }
            }
            byteArrayOutputStream.reset();
            sb2.append(str2);
        }
    }

    @Override // p607gx.AbstractC33449t
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public C33426d mo135397k(C26984k c26984k) {
        String[] strArrSplit;
        String[] strArrSplit2;
        String[] strArr;
        String strM135531c = AbstractC33449t.m135531c(c26984k);
        Matcher matcher = f128089g.matcher(strM135531c);
        if (!matcher.find() || matcher.start() != 0) {
            return null;
        }
        List<List<String>> listM135434u = m135434u("FN", strM135531c, true, false);
        if (listM135434u == null) {
            listM135434u = m135434u("N", strM135531c, true, false);
            m135431r(listM135434u);
        }
        List<String> listM135433t = m135433t("NICKNAME", strM135531c, true, false);
        if (listM135433t == null) {
            strArrSplit = null;
        } else {
            strArrSplit = f128097o.split(listM135433t.get(0));
        }
        List<List<String>> listM135434u2 = m135434u("TEL", strM135531c, true, false);
        List<List<String>> listM135434u3 = m135434u("EMAIL", strM135531c, true, false);
        List<String> listM135433t2 = m135433t(RecommendType.InterfaceC22189g.f81785d, strM135531c, false, false);
        List<List<String>> listM135434u4 = m135434u("ADR", strM135531c, true, true);
        List<String> listM135433t3 = m135433t("ORG", strM135531c, true, true);
        List<String> listM135433t4 = m135433t("BDAY", strM135531c, true, false);
        if (listM135433t4 != null && !m135432s(listM135433t4.get(0))) {
            listM135433t4 = null;
        }
        List<String> listM135433t5 = m135433t("TITLE", strM135531c, true, false);
        List<List<String>> listM135434u5 = m135434u("URL", strM135531c, true, false);
        List<String> listM135433t6 = m135433t("IMPP", strM135531c, true, false);
        List<String> listM135433t7 = m135433t("GEO", strM135531c, true, false);
        if (listM135433t7 == null) {
            strArrSplit2 = null;
        } else {
            strArrSplit2 = f128098p.split(listM135433t7.get(0));
        }
        if (strArrSplit2 != null && strArrSplit2.length != 2) {
            strArr = null;
        } else {
            strArr = strArrSplit2;
        }
        return new C33426d(m135438z(listM135434u), strArrSplit, null, m135438z(listM135434u2), m135429A(listM135434u2), m135438z(listM135434u3), m135429A(listM135434u3), m135437y(listM135433t6), m135437y(listM135433t2), m135438z(listM135434u4), m135429A(listM135434u4), m135437y(listM135433t3), m135437y(listM135433t4), m135437y(listM135433t5), m135438z(listM135434u5), strArr);
    }
}
