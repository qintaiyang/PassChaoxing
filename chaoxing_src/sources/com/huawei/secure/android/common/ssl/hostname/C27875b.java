package com.huawei.secure.android.common.ssl.hostname;

import com.huawei.secure.android.common.ssl.util.C27880e;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.SSLException;
import kotlin.text.C36700v0;
import p056c2.C3087b;
import p921rh.C39569b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.secure.android.common.ssl.hostname.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27875b {

    /* renamed from: a */
    private static final Pattern f105393a = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");

    /* renamed from: b */
    private static final String[] f105394b;

    /* renamed from: a */
    public static final void m112754a(String str, X509Certificate x509Certificate, boolean z11) throws SSLException, CertificateParsingException {
        String[] strArrM112757a = m112757a(x509Certificate);
        String[] strArrM112759b = m112759b(x509Certificate);
        C27880e.m112803a("", "cn is : " + Arrays.toString(strArrM112757a));
        C27880e.m112803a("", "san is : " + Arrays.toString(strArrM112759b));
        m112755a(str, strArrM112757a, strArrM112759b, z11);
    }

    /* renamed from: b */
    public static String[] m112759b(X509Certificate x509Certificate) throws CertificateParsingException {
        Collection<List<?>> subjectAlternativeNames;
        LinkedList linkedList = new LinkedList();
        try {
            subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
        } catch (CertificateParsingException e11) {
            C27880e.m112804a("", "Error parsing certificate.", e11);
            subjectAlternativeNames = null;
        }
        if (subjectAlternativeNames != null) {
            for (List<?> list : subjectAlternativeNames) {
                if (((Integer) list.get(0)).intValue() == 2) {
                    linkedList.add((String) list.get(1));
                }
            }
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        String[] strArr = new String[linkedList.size()];
        linkedList.toArray(strArr);
        return strArr;
    }

    static {
        String[] strArr = {"ac", "co", "com", "ed", "edu", "go", "gouv", "gov", C39569b.a.f143600m, "lg", "ne", C3087b.f3580k, "or", "org"};
        f105394b = strArr;
        Arrays.sort(strArr);
    }

    /* renamed from: c */
    private static boolean m112760c(String str) {
        return f105393a.matcher(str).matches();
    }

    /* renamed from: a */
    public static final void m112755a(String str, String[] strArr, String[] strArr2, boolean z11) throws SSLException {
        String str2;
        LinkedList linkedList = new LinkedList();
        if (strArr != null && strArr.length > 0 && (str2 = strArr[0]) != null) {
            linkedList.add(str2);
        }
        if (strArr2 != null) {
            for (String str3 : strArr2) {
                if (str3 != null) {
                    linkedList.add(str3);
                }
            }
        }
        if (!linkedList.isEmpty()) {
            StringBuffer stringBuffer = new StringBuffer();
            String lowerCase = str.trim().toLowerCase(Locale.ENGLISH);
            Iterator it = linkedList.iterator();
            boolean zEquals = false;
            while (it.hasNext()) {
                String lowerCase2 = ((String) it.next()).toLowerCase(Locale.ENGLISH);
                stringBuffer.append(" <");
                stringBuffer.append(lowerCase2);
                stringBuffer.append(C36700v0.f136562f);
                if (it.hasNext()) {
                    stringBuffer.append(" OR");
                }
                if (lowerCase2.startsWith("*.") && lowerCase2.indexOf(46, 2) != -1 && m112756a(lowerCase2) && !m112760c(str)) {
                    boolean zEndsWith = lowerCase.endsWith(lowerCase2.substring(1));
                    if (zEndsWith && z11) {
                        zEquals = m112758b(lowerCase) == m112758b(lowerCase2);
                    } else {
                        zEquals = zEndsWith;
                    }
                } else {
                    zEquals = lowerCase.equals(lowerCase2);
                }
                if (zEquals) {
                    break;
                }
            }
            if (zEquals) {
                return;
            }
            throw new SSLException("hostname in certificate didn't match: <" + str + "> !=" + ((Object) stringBuffer));
        }
        throw new SSLException("Certificate for <" + str + "> doesn't contain CN or DNS subjectAlt");
    }

    /* renamed from: b */
    public static int m112758b(String str) {
        int i11 = 0;
        for (int i12 = 0; i12 < str.length(); i12++) {
            if (str.charAt(i12) == '.') {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: a */
    public static boolean m112756a(String str) {
        int length = str.length();
        if (length >= 7 && length <= 9) {
            int i11 = length - 3;
            if (str.charAt(i11) == '.') {
                return Arrays.binarySearch(f105394b, str.substring(2, i11)) < 0;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static String[] m112757a(X509Certificate x509Certificate) {
        List<String> listM112753b = new C27874a(x509Certificate.getSubjectX500Principal()).m112753b(AdvanceSetting.CLEAR_NOTIFICATION);
        if (listM112753b.isEmpty()) {
            return null;
        }
        String[] strArr = new String[listM112753b.size()];
        listM112753b.toArray(strArr);
        return strArr;
    }
}
