package com.huawei.hms.hatool;

import android.annotation.TargetApi;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.alibaba.android.arouter.utils.C3734b;
import com.huawei.secure.android.common.encrypt.hash.SHA;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.p1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27449p1 {

    /* renamed from: a */
    private static final String[] f103318a = {"e2f856b9f9a4fd4cb2795aeaf83268e4bff189aaec05d691ffde76e075b82648", "173cf86fe9894a0f70dadd09d4fd88c380836099d4939f8c3754361bdc16a32b", "b368b110e3b565fe97c91f786e11bc48754cc8e4e6f21d8a94a68ac6ad67aaaf", "db48223fd9e143f7e133c57f5d08a4e38549ce3ebd921fe3b4003c26e5e35bed", "4bdecdf772491e35c4e8b48f88aee22bae1311984f2e1da4dfad0b78ee7f5163", "3081a0adab3018d57165e6dd24074bdbac640f6dbe21a9e24d3474a87ebf38b8", "db53fcdc9ab71e9bdd4eab257fe1aba7989ad2b24fbe3a85dfef72ea1dd6bae2", "d80f18e8081b624cc64985f87f70118f1702985d2e10dbc985ee7be334fd3c7d", "5fed96c85bd58c58aadbd465c172a4c9a794d8eb2f86cbc7bcee6caf4c7a2c5f", "07ff9b7aeeff969173c45b285fe0fecdbaae244576ff7a2796a36f1c0c11adb4", "92974c6802419e4d18b5ec536cbfa167b8e8eff09ec4c8510a5b95750b1e0c82", "403f14ad2f0e5eb3c4f3a0bcd5c1592cc4492662ad53191c92905255d4990656", "4230baa077b401374d0fc012375047e79ea0790d58d095ef18d97d95470c738d", "f8d927750a0952ffb5bd87dfb83d781ae65f7bed043a7886d1d3cdcfc94bb77a", "e9702f1e92e97fce49cdf81a5fa730a4e913554d09b3fe41e1d8a7fba00a8459", "24fbae40bcd50b759b26e3ba0f46aa25e932fa7da05f226d75ec507bcf53bce5"};

    @TargetApi(9)
    /* renamed from: a */
    public static String m110376a(String str) {
        if (TextUtils.isEmpty(str)) {
            C27460v.m110474c("hmsSdk", "url is null");
            return str;
        }
        try {
            if (URLUtil.isNetworkUrl(str) && !str.toLowerCase(Locale.US).startsWith("http:")) {
                return new URI(str).getHost();
            }
            C27460v.m110471b("hmsSdk", "url don't starts with https");
            return null;
        } catch (URISyntaxException e11) {
            C27460v.m110471b("hmsSdk", "getHostByURI error : " + e11.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private static String m110377a(String str, int i11) {
        if (TextUtils.isEmpty(str) || i11 <= 0) {
            C27460v.m110474c("hmsSdk", "url is null");
            return str;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length < i11) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(strArrSplit[strArrSplit.length - i11]);
        for (int i12 = 1; i12 < i11; i12++) {
            stringBuffer.append(C3734b.f7400h);
            stringBuffer.append(strArrSplit[(strArrSplit.length - i11) + i12]);
        }
        return stringBuffer.toString();
    }

    /* renamed from: b */
    public static boolean m110379b(String str) {
        if (C27447p.f103310a.booleanValue()) {
            return true;
        }
        for (String str2 : f103318a) {
            if (m110378a(str, str2, 2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m110378a(String str, String str2, int i11) {
        String string;
        StringBuilder sb2;
        String str3;
        String strM110376a = m110376a(str);
        if (TextUtils.isEmpty(strM110376a) || TextUtils.isEmpty(str2)) {
            string = "url or whitelistHash is null";
        } else {
            String strM110377a = m110377a(strM110376a, i11);
            if (!TextUtils.isEmpty(strM110377a)) {
                if (str2.equals(SHA.sha256Encrypt(strM110376a))) {
                    return true;
                }
                if (!str2.equals(SHA.sha256Encrypt(strM110377a))) {
                    return false;
                }
                try {
                    String strSubstring = strM110376a.substring(0, strM110376a.length() - strM110377a.length());
                    if (strSubstring.endsWith(C3734b.f7400h)) {
                        return strSubstring.matches("^[A-Za-z0-9.-]+$");
                    }
                    return false;
                } catch (IndexOutOfBoundsException e11) {
                    e = e11;
                    sb2 = new StringBuilder();
                    str3 = "IndexOutOfBoundsException";
                    sb2.append(str3);
                    sb2.append(e.getMessage());
                    string = sb2.toString();
                    C27460v.m110471b("hmsSdk", string);
                    return false;
                } catch (Exception e12) {
                    e = e12;
                    sb2 = new StringBuilder();
                    str3 = "Exception : ";
                    sb2.append(str3);
                    sb2.append(e.getMessage());
                    string = sb2.toString();
                    C27460v.m110471b("hmsSdk", string);
                    return false;
                }
            }
            string = "get urlLastNStr is null";
        }
        C27460v.m110471b("hmsSdk", string);
        return false;
    }
}
