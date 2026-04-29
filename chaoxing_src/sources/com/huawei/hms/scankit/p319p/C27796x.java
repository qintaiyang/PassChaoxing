package com.huawei.hms.scankit.p319p;

import android.text.TextUtils;
import com.huawei.hms.p317ml.scan.HmsScan;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27796x extends AbstractC27767t6 {

    /* renamed from: b */
    private static final Pattern f104896b = Pattern.compile("(?:BIZCARD:)([\\s\\S]+)", 2);

    /* renamed from: a */
    private static HmsScan.PeopleName m112330a(String str, String str2, String str3) {
        HmsScan.PeopleName peopleName = new HmsScan.PeopleName("", "", "", "", "", "", "");
        peopleName.givenName = str;
        peopleName.familyName = str2;
        peopleName.fullName = str3;
        return peopleName;
    }

    /* renamed from: c */
    private static HmsScan.AddressInfo[] m112333c(String str) {
        return (str == null || str.isEmpty()) ? new HmsScan.AddressInfo[0] : new HmsScan.AddressInfo[]{new HmsScan.AddressInfo(new String[]{str}, HmsScan.AddressInfo.OTHER_USE_TYPE)};
    }

    /* renamed from: d */
    private static HmsScan.EmailContent[] m112334d(String str) {
        return (str == null || str.isEmpty()) ? new HmsScan.EmailContent[0] : new HmsScan.EmailContent[]{new HmsScan.EmailContent(str, "", "", HmsScan.EmailContent.OTHER_USE_TYPE)};
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27767t6
    /* renamed from: b */
    public HmsScan mo111139b(C27758s6 c27758s6) {
        String strM112118a = AbstractC27767t6.m112118a(c27758s6);
        if (TextUtils.isEmpty(strM112118a)) {
            return null;
        }
        Matcher matcher = f104896b.matcher(strM112118a);
        if (!matcher.matches()) {
            return null;
        }
        String[] strArrSplit = matcher.group(1).split("(?<=(?<!\\\\)(?:\\\\\\\\){0,100});");
        String strM112331a = m112331a(strArrSplit, "N:");
        String strM112331a2 = m112331a(strArrSplit, "X:");
        String strTrim = (strM112331a + " " + strM112331a2).trim();
        String strM112331a3 = m112331a(strArrSplit, "T:");
        String strM112331a4 = m112331a(strArrSplit, "C:");
        String strM112331a5 = m112331a(strArrSplit, "A:");
        return new HmsScan(c27758s6.m112045k(), AbstractC27767t6.m112117a(c27758s6.m112036c()), strTrim, HmsScan.CONTACT_DETAIL_FORM, c27758s6.m112043i(), AbstractC27767t6.m112120a(c27758s6.m112044j()), null, new C27821z6(new HmsScan.ContactDetail(m112330a(strM112331a, strM112331a2, strTrim), strM112331a3, strM112331a4, m112332b(m112331a(strArrSplit, "B:"), m112331a(strArrSplit, "F:"), m112331a(strArrSplit, "M:")), m112334d(m112331a(strArrSplit, "E:")), m112333c(strM112331a5), new String[0], null)));
    }

    /* renamed from: a */
    private static String m112331a(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (str2.startsWith(str)) {
                return AbstractC27767t6.m112121b(str2.substring(str.length()));
            }
        }
        return "";
    }

    /* renamed from: b */
    private static HmsScan.TelPhoneNumber[] m112332b(String str, String str2, String str3) {
        HmsScan.TelPhoneNumber[] telPhoneNumberArr = new HmsScan.TelPhoneNumber[0];
        ArrayList arrayList = new ArrayList(3);
        if (str != null && !str.isEmpty()) {
            arrayList.add(new HmsScan.TelPhoneNumber(HmsScan.TelPhoneNumber.OFFICE_USE_TYPE, str));
        }
        if (str2 != null && !str2.isEmpty()) {
            arrayList.add(new HmsScan.TelPhoneNumber(HmsScan.TelPhoneNumber.FAX_USE_TYPE, str2));
        }
        if (str3 != null && !str3.isEmpty()) {
            arrayList.add(new HmsScan.TelPhoneNumber(HmsScan.TelPhoneNumber.CELLPHONE_NUMBER_USE_TYPE, str3));
        }
        return (HmsScan.TelPhoneNumber[]) arrayList.toArray(telPhoneNumberArr);
    }
}
