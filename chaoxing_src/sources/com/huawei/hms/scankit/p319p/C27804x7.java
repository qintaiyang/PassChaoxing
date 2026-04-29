package com.huawei.hms.scankit.p319p;

import com.chaoxing.mobile.note.dao.C17340l;
import com.huawei.hms.p317ml.scan.HmsScan;
import io.noties.markwon.ext.latex.C34207e;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.x7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27804x7 extends AbstractC27767t6 {

    /* renamed from: b */
    private static final Pattern f104917b = Pattern.compile("\r?\n[ \t]");

    /* renamed from: c */
    private static final Pattern f104918c = Pattern.compile("=");

    /* renamed from: d */
    private static final Pattern f104919d = Pattern.compile(";");

    /* renamed from: e */
    private static final Pattern f104920e = Pattern.compile("(?<!\\\\);+");

    /* renamed from: f */
    static final String[] f104921f = new String[0];

    /* renamed from: a */
    public static int m112369a(char c11) {
        if (c11 >= '0' && c11 <= '9') {
            return c11 - '0';
        }
        if (c11 >= 'a' && c11 <= 'f') {
            return c11 - 'W';
        }
        if (c11 < 'A' || c11 > 'F') {
            return -1;
        }
        return c11 - '7';
    }

    /* renamed from: c */
    private static HmsScan.TelPhoneNumber[] m112384c(String[] strArr, String[] strArr2) {
        if (strArr.length != strArr2.length) {
            return new HmsScan.TelPhoneNumber[0];
        }
        HmsScan.TelPhoneNumber[] telPhoneNumberArr = new HmsScan.TelPhoneNumber[strArr.length];
        for (int i11 = 0; i11 < strArr.length; i11++) {
            int i12 = HmsScan.TelPhoneNumber.OTHER_USE_TYPE;
            HmsScan.TelPhoneNumber telPhoneNumber = new HmsScan.TelPhoneNumber(i12, strArr2[i11]);
            String str = strArr[i11];
            if (str != null) {
                if (str.equals("WORK")) {
                    telPhoneNumber.useType = HmsScan.TelPhoneNumber.OFFICE_USE_TYPE;
                } else if (strArr[i11].equals("HOME")) {
                    telPhoneNumber.useType = HmsScan.TelPhoneNumber.RESIDENTIAL_USE_TYPE;
                } else if (strArr[i11].equals("CELL")) {
                    telPhoneNumber.useType = HmsScan.TelPhoneNumber.CELLPHONE_NUMBER_USE_TYPE;
                } else if (strArr[i11].equals("FAX")) {
                    telPhoneNumber.useType = HmsScan.TelPhoneNumber.FAX_USE_TYPE;
                } else {
                    telPhoneNumber.useType = i12;
                }
            }
            telPhoneNumberArr[i11] = telPhoneNumber;
        }
        return telPhoneNumberArr;
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27767t6
    /* renamed from: b */
    public HmsScan mo111139b(C27758s6 c27758s6) {
        String strM112118a = AbstractC27767t6.m112118a(c27758s6);
        if (!strM112118a.startsWith("BEGIN:VCARD")) {
            return null;
        }
        String str = strM112118a + "\n";
        String strM112373a = m112373a("N", str, true, false);
        if (strM112373a == null || strM112373a.isEmpty() || strM112373a.split(";").length == 0) {
            return null;
        }
        String strM112373a2 = m112373a("FN", str, true, false);
        if (strM112373a2 == null || strM112373a2.isEmpty()) {
            strM112373a2 = m112383c(strM112373a);
        }
        String str2 = strM112373a2;
        List<List<String>> listM112380b = m112380b("TEL", str, true, false);
        List<List<String>> listM112380b2 = m112380b("EMAIL", str, true, false);
        List<List<String>> listM112380b3 = m112380b("ADR", str, true, true);
        return new HmsScan(c27758s6.m112045k(), AbstractC27767t6.m112117a(c27758s6.m112036c()), str2, HmsScan.CONTACT_DETAIL_FORM, c27758s6.m112043i(), AbstractC27767t6.m112120a(c27758s6.m112044j()), null, new C27821z6(new HmsScan.ContactDetail(m112371a(strM112373a, str2), m112373a("TITLE", str, true, false), m112373a("ORG", str, true, true), m112384c(m112382b(listM112380b), m112379a(listM112380b)), m112381b(m112382b(listM112380b2), m112379a(listM112380b2)), m112378a(m112382b(listM112380b3), m112379a(listM112380b3)), m112379a(m112380b("URL", str, true, false)), null)));
    }

    /* renamed from: a */
    public static int m112370a(int i11, String str, boolean z11) {
        int iIndexOf;
        while (true) {
            iIndexOf = str.indexOf(10, i11);
            if (iIndexOf < 0) {
                break;
            }
            if (iIndexOf < str.length() - 1) {
                int i12 = iIndexOf + 1;
                if (str.charAt(i12) == ' ' || str.charAt(i12) == '\t') {
                    i11 = iIndexOf + 2;
                }
            }
            if (!z11 || (!m112377a(iIndexOf, 1, str) && !m112377a(iIndexOf, 2, str))) {
                break;
            }
            i11 = iIndexOf + 1;
        }
        return iIndexOf;
    }

    /* renamed from: a */
    public static void m112375a(String str, boolean z11, boolean z12, String str2, boolean z13, List<String> list, List<List<String>> list2) {
        String strReplaceAll;
        if (z11) {
            str = str.trim();
        }
        if (z12) {
            strReplaceAll = m112372a((CharSequence) str, str2);
            if (z13) {
                strReplaceAll = f104920e.matcher(strReplaceAll).replaceAll(" ").trim();
            }
        } else {
            if (z13) {
                str = f104920e.matcher(str).replaceAll(" ").trim();
            }
            strReplaceAll = f104917b.matcher(str).replaceAll("");
        }
        if (list == null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(strReplaceAll);
            list2.add(arrayList);
        } else {
            list.add(0, strReplaceAll);
            list2.add(list);
        }
    }

    /* renamed from: a */
    private static String m112372a(CharSequence charSequence, String str) {
        char cCharAt;
        int length = charSequence.length();
        StringBuilder sb2 = new StringBuilder(length);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i11 = 0;
        while (i11 < length) {
            char cCharAt2 = charSequence.charAt(i11);
            if (cCharAt2 != '\n' && cCharAt2 != '\r') {
                if (cCharAt2 != '=') {
                    m112374a(byteArrayOutputStream, str, sb2);
                    sb2.append(cCharAt2);
                } else if (i11 < length - 2 && (cCharAt = charSequence.charAt(i11 + 1)) != '\r' && cCharAt != '\n') {
                    i11 += 2;
                    char cCharAt3 = charSequence.charAt(i11);
                    int iM112369a = m112369a(cCharAt);
                    int iM112369a2 = m112369a(cCharAt3);
                    if (iM112369a >= 0 && iM112369a2 >= 0) {
                        byteArrayOutputStream.write((iM112369a << 4) + iM112369a2);
                    }
                }
            }
            i11++;
        }
        m112374a(byteArrayOutputStream, str, sb2);
        return sb2.toString();
    }

    /* renamed from: c */
    private static String m112383c(String str) {
        int iIndexOf;
        if (str == null || str.isEmpty()) {
            return null;
        }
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
        m112376a(strArr, 3, sb2);
        m112376a(strArr, 1, sb2);
        m112376a(strArr, 2, sb2);
        m112376a(strArr, 0, sb2);
        m112376a(strArr, 4, sb2);
        return sb2.toString().trim();
    }

    /* renamed from: b */
    public static List<List<String>> m112380b(CharSequence charSequence, String str, boolean z11, boolean z12) {
        boolean z13;
        String str2;
        ArrayList arrayList;
        int length = str.length();
        Pattern patternCompile = Pattern.compile("(?:^|\n)" + ((Object) charSequence) + "(?:;([^:\n(?![ |\t])]*))?:");
        int i11 = 0;
        ArrayList arrayList2 = null;
        while (i11 < length) {
            Matcher matcher = patternCompile.matcher(str);
            if (i11 > 0) {
                i11--;
            }
            if (!matcher.find(i11)) {
                break;
            }
            int iEnd = matcher.end(0);
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                z13 = false;
                ArrayList arrayList3 = null;
                String str3 = null;
                for (String str4 : f104919d.split(strGroup)) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList(1);
                    }
                    arrayList3.add(str4);
                    String[] strArrSplit = f104918c.split(str4, 2);
                    if (strArrSplit.length > 1) {
                        if ("ENCODING".equalsIgnoreCase(strArrSplit[0]) && "QUOTED-PRINTABLE".equalsIgnoreCase(strArrSplit[1])) {
                            z13 = true;
                        } else if ("CHARSET".equalsIgnoreCase(strArrSplit[0])) {
                            str3 = strArrSplit[1];
                        }
                    }
                }
                arrayList = arrayList3;
                str2 = str3;
            } else {
                z13 = false;
                str2 = null;
                arrayList = null;
            }
            int iM112370a = m112370a(iEnd, str, z13);
            if (iM112370a < 0) {
                iM112370a = length;
            } else if (iM112370a > iEnd) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(1);
                }
                ArrayList arrayList4 = arrayList2;
                if (iM112370a >= 1 && str.charAt(iM112370a - 1) == '\r') {
                    iM112370a--;
                }
                m112375a(str.substring(iEnd, iM112370a), z11, z13, str2, z12, arrayList, arrayList4);
                arrayList2 = arrayList4;
            }
            i11 = iM112370a + 1;
        }
        return arrayList2;
    }

    /* renamed from: a */
    private static void m112374a(ByteArrayOutputStream byteArrayOutputStream, String str, StringBuilder sb2) {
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

    /* renamed from: a */
    private static String m112373a(CharSequence charSequence, String str, boolean z11, boolean z12) {
        List<List<String>> listM112380b = m112380b(charSequence, str, z11, z12);
        String str2 = "";
        if (listM112380b != null && !listM112380b.isEmpty()) {
            for (List<String> list : listM112380b) {
                if (list.get(0) != null && !list.get(0).isEmpty()) {
                    str2 = list.get(0);
                }
            }
        }
        return str2;
    }

    /* renamed from: a */
    private static String[] m112379a(Collection<List<String>> collection) {
        if (collection != null && !collection.isEmpty()) {
            ArrayList arrayList = new ArrayList(collection.size());
            Iterator<List<String>> it = collection.iterator();
            while (it.hasNext()) {
                String str = it.next().get(0);
                if (str != null && !str.isEmpty()) {
                    arrayList.add(str);
                }
            }
            return (String[]) arrayList.toArray(f104921f);
        }
        return new String[0];
    }

    /* renamed from: b */
    private static String[] m112382b(Collection<List<String>> collection) {
        String strSubstring;
        if (collection != null && !collection.isEmpty()) {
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
                        if (C17340l.f61902g.equals(strSubstring.substring(0, iIndexOf))) {
                            strSubstring = strSubstring.substring(iIndexOf + 1);
                            break;
                        }
                        i11++;
                    }
                    arrayList.add(strSubstring);
                }
            }
            return (String[]) arrayList.toArray(f104921f);
        }
        return new String[0];
    }

    /* renamed from: a */
    private static HmsScan.PeopleName m112371a(String str, String str2) {
        HmsScan.PeopleName peopleName = new HmsScan.PeopleName("", "", "", "", "", "", "");
        if (str != null) {
            String[] strArrSplit = str.split(";");
            if (strArrSplit.length > 0) {
                peopleName.familyName = strArrSplit[0];
            }
            if (strArrSplit.length > 1) {
                peopleName.givenName = strArrSplit[1];
            }
            if (strArrSplit.length > 2) {
                peopleName.middleName = strArrSplit[2];
            }
            if (strArrSplit.length > 3) {
                peopleName.namePrefix = strArrSplit[3];
            }
            if (strArrSplit.length > 4) {
                peopleName.nameSuffix = strArrSplit[4];
            }
        }
        if (str2 != null) {
            peopleName.fullName = str2;
        }
        return peopleName;
    }

    /* renamed from: b */
    private static HmsScan.EmailContent[] m112381b(String[] strArr, String[] strArr2) {
        if (strArr.length != strArr2.length) {
            return new HmsScan.EmailContent[0];
        }
        HmsScan.EmailContent[] emailContentArr = new HmsScan.EmailContent[strArr.length];
        for (int i11 = 0; i11 < strArr.length; i11++) {
            HmsScan.EmailContent emailContent = new HmsScan.EmailContent(strArr2[i11], "", "", HmsScan.EmailContent.OTHER_USE_TYPE);
            String str = strArr[i11];
            if (str != null) {
                if (str.equals("WORK")) {
                    emailContent.addressType = HmsScan.EmailContent.OFFICE_USE_TYPE;
                } else if (strArr[i11].equals("HOME")) {
                    emailContent.addressType = HmsScan.TelPhoneNumber.RESIDENTIAL_USE_TYPE;
                }
            }
            emailContentArr[i11] = emailContent;
        }
        return emailContentArr;
    }

    /* renamed from: a */
    private static HmsScan.AddressInfo[] m112378a(String[] strArr, String[] strArr2) {
        if (strArr.length != strArr2.length) {
            return new HmsScan.AddressInfo[0];
        }
        HmsScan.AddressInfo[] addressInfoArr = new HmsScan.AddressInfo[strArr.length];
        for (int i11 = 0; i11 < strArr.length; i11++) {
            HmsScan.AddressInfo addressInfo = new HmsScan.AddressInfo(new String[]{strArr2[i11]}, HmsScan.AddressInfo.OTHER_USE_TYPE);
            String str = strArr[i11];
            if (str != null) {
                if (str.equals("WORK")) {
                    addressInfo.addressType = HmsScan.AddressInfo.OFFICE_TYPE;
                } else if (strArr[i11].equals("HOME")) {
                    addressInfo.addressType = HmsScan.AddressInfo.RESIDENTIAL_USE_TYPE;
                }
            }
            addressInfoArr[i11] = addressInfo;
        }
        return addressInfoArr;
    }

    /* renamed from: a */
    private static void m112376a(String[] strArr, int i11, StringBuilder sb2) {
        String str = strArr[i11];
        if (str == null || str.isEmpty()) {
            return;
        }
        if (sb2.length() > 0) {
            sb2.append(C34207e.f129636e);
        }
        sb2.append(strArr[i11]);
    }

    /* renamed from: a */
    private static boolean m112377a(int i11, int i12, String str) {
        return i11 >= i12 && str.charAt(i11 - i12) == '=';
    }
}
