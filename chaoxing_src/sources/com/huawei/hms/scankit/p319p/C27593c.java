package com.huawei.hms.scankit.p319p;

import android.text.TextUtils;
import com.huawei.hms.p317ml.scan.HmsScan;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27593c extends AbstractC27767t6 {

    /* renamed from: b */
    private static final Pattern f103952b = Pattern.compile("(?:MECARD:)([\\s\\S]+)", 2);

    /* renamed from: c */
    static final String[] f103953c = new String[0];

    /* renamed from: a */
    private static HmsScan.PeopleName m111133a(String str, String str2) {
        HmsScan.PeopleName peopleName = new HmsScan.PeopleName("", "", "", "", "", "", "");
        peopleName.spelling = str2;
        int iIndexOf = str.indexOf(",");
        if (iIndexOf < 0) {
            peopleName.fullName = str;
            String[] strArrSplit = str.split(" ");
            if (strArrSplit.length > 0) {
                peopleName.givenName = strArrSplit[0];
            }
            if (strArrSplit.length > 1) {
                peopleName.familyName = strArrSplit[1];
            }
            return peopleName;
        }
        peopleName.familyName = str.substring(0, iIndexOf);
        int i11 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(",", i11);
        if (iIndexOf2 < 0) {
            peopleName.givenName = str.substring(i11);
        } else {
            peopleName.givenName = str.substring(i11, iIndexOf2);
        }
        peopleName.fullName = peopleName.givenName + " " + peopleName.familyName;
        return peopleName;
    }

    /* renamed from: c */
    private static HmsScan.TelPhoneNumber[] m111138c(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return new HmsScan.TelPhoneNumber[0];
        }
        HmsScan.TelPhoneNumber[] telPhoneNumberArr = new HmsScan.TelPhoneNumber[strArr.length];
        for (int i11 = 0; i11 < strArr.length; i11++) {
            telPhoneNumberArr[i11] = new HmsScan.TelPhoneNumber(HmsScan.TelPhoneNumber.OTHER_USE_TYPE, strArr[i11]);
        }
        return telPhoneNumberArr;
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27767t6
    /* renamed from: b */
    public HmsScan mo111139b(C27758s6 c27758s6) {
        String strM112118a = AbstractC27767t6.m112118a(c27758s6);
        if (TextUtils.isEmpty(strM112118a)) {
            return null;
        }
        Matcher matcher = f103952b.matcher(strM112118a);
        if (!matcher.matches()) {
            return null;
        }
        String[] strArrSplit = matcher.group(1).split("(?<=(?<!\\\\)(?:\\\\\\\\){0,100});");
        String strM111134a = m111134a(strArrSplit, "N:");
        if (strM111134a.length() == 0) {
            return null;
        }
        String[] strArrM111137b = m111137b(strArrSplit, "TEL:");
        String[] strArrM111137b2 = m111137b(strArrSplit, "EMAIL:");
        String[] strArrM111137b3 = m111137b(strArrSplit, "ADR:");
        String[] strArrM111137b4 = m111137b(strArrSplit, "URL:");
        String strM111134a2 = m111134a(strArrSplit, "SOUND:");
        HmsScan.ContactDetail contactDetail = new HmsScan.ContactDetail(m111133a(strM111134a, strM111134a2), "", m111134a(strArrSplit, "ORG:"), m111138c(strArrM111137b), m111136b(strArrM111137b2), m111135a(strArrM111137b3), strArrM111137b4, m111134a(strArrSplit, "NOTE:"));
        return new HmsScan(c27758s6.m112045k(), AbstractC27767t6.m112117a(c27758s6.m112036c()), contactDetail.peopleName.fullName, HmsScan.CONTACT_DETAIL_FORM, c27758s6.m112043i(), AbstractC27767t6.m112120a(c27758s6.m112044j()), null, new C27821z6(contactDetail));
    }

    /* renamed from: a */
    private static HmsScan.AddressInfo[] m111135a(String[] strArr) {
        if (strArr != null && strArr.length != 0) {
            HmsScan.AddressInfo[] addressInfoArr = new HmsScan.AddressInfo[strArr.length];
            for (int i11 = 0; i11 < strArr.length; i11++) {
                addressInfoArr[i11] = new HmsScan.AddressInfo(new String[]{strArr[i11]}, HmsScan.AddressInfo.OTHER_USE_TYPE);
            }
            return addressInfoArr;
        }
        return new HmsScan.AddressInfo[0];
    }

    /* renamed from: a */
    private static String m111134a(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (str2.startsWith(str)) {
                return AbstractC27767t6.m112121b(str2.substring(str.length()));
            }
        }
        return "";
    }

    /* renamed from: b */
    private static HmsScan.EmailContent[] m111136b(String[] strArr) {
        if (strArr != null && strArr.length != 0) {
            HmsScan.EmailContent[] emailContentArr = new HmsScan.EmailContent[strArr.length];
            for (int i11 = 0; i11 < strArr.length; i11++) {
                emailContentArr[i11] = new HmsScan.EmailContent(strArr[i11], "", "", HmsScan.EmailContent.OTHER_USE_TYPE);
            }
            return emailContentArr;
        }
        return new HmsScan.EmailContent[0];
    }

    /* renamed from: b */
    private static String[] m111137b(String[] strArr, String str) {
        ArrayList arrayList = new ArrayList(5);
        for (String str2 : strArr) {
            if (str2.startsWith(str)) {
                arrayList.add(AbstractC27767t6.m112121b(str2.substring(str.length())));
            }
        }
        return (String[]) arrayList.toArray(f103953c);
    }
}
