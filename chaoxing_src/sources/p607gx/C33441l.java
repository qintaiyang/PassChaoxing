package p607gx;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26984k;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.panoramagl.enumerations.PLCameraParameterType;
import com.tencent.connect.common.Constants;
import io.noties.markwon.ext.latex.C34207e;
import java.util.HashMap;
import kotlin.text.C36700v0;
import p794nx.C38027b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33441l extends AbstractC33449t {
    /* renamed from: r */
    public static String m135513r(int i11, String str) {
        StringBuilder sb2 = new StringBuilder();
        String strSubstring = str.substring(i11);
        for (int i12 = 0; i12 < strSubstring.length(); i12++) {
            char cCharAt = strSubstring.charAt(i12);
            if (cCharAt != '(') {
                sb2.append(cCharAt);
            } else {
                if (m135512q(i12, strSubstring) != null) {
                    break;
                }
                sb2.append('(');
            }
        }
        return sb2.toString();
    }

    /* renamed from: q */
    public static String m135512q(int i11, String str) {
        if (str.charAt(i11) != '(') {
            return null;
        }
        String strSubstring = str.substring(i11 + 1);
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < strSubstring.length(); i12++) {
            char cCharAt = strSubstring.charAt(i12);
            if (cCharAt == ')') {
                return sb2.toString();
            }
            if (cCharAt < '0' || cCharAt > '9') {
                return null;
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0051  */
    @Override // p607gx.AbstractC33449t
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C33440k mo135397k(C26984k c26984k) {
        HashMap map;
        if (c26984k.m108608b() != BarcodeFormat.RSS_EXPANDED) {
            return null;
        }
        String strM135531c = AbstractC33449t.m135531c(c26984k);
        HashMap map2 = new HashMap();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String strSubstring = null;
        String strSubstring2 = null;
        String strSubstring3 = null;
        String strSubstring4 = null;
        int i11 = 0;
        while (i11 < strM135531c.length()) {
            String strM135512q = m135512q(i11, strM135531c);
            if (strM135512q == null) {
                return null;
            }
            char c11 = 2;
            int length = i11 + strM135512q.length() + 2;
            String strM135513r = m135513r(length, strM135531c);
            int length2 = length + strM135513r.length();
            switch (strM135512q.hashCode()) {
                case PLCameraParameterType.PLCameraParameterTypeFovRange /* 1536 */:
                    if (!strM135512q.equals("00")) {
                        c11 = 65535;
                        break;
                    } else {
                        c11 = 0;
                        break;
                    }
                case 1537:
                    if (strM135512q.equals(HiAnalyticsConstant.KeyAndValue.NUMBER_01)) {
                        c11 = 1;
                        break;
                    }
                    break;
                case 1567:
                    if (!strM135512q.equals("10")) {
                    }
                    break;
                case 1568:
                    if (strM135512q.equals("11")) {
                        c11 = 3;
                        break;
                    }
                    break;
                case 1570:
                    if (strM135512q.equals("13")) {
                        c11 = 4;
                        break;
                    }
                    break;
                case 1572:
                    if (strM135512q.equals("15")) {
                        c11 = 5;
                        break;
                    }
                    break;
                case 1574:
                    if (strM135512q.equals(Constants.VIA_REPORT_TYPE_START_GROUP)) {
                        c11 = 6;
                        break;
                    }
                    break;
                case 1567966:
                    if (strM135512q.equals("3100")) {
                        c11 = 7;
                        break;
                    }
                    break;
                case 1567967:
                    if (strM135512q.equals("3101")) {
                        c11 = '\b';
                        break;
                    }
                    break;
                case 1567968:
                    if (strM135512q.equals("3102")) {
                        c11 = '\t';
                        break;
                    }
                    break;
                case 1567969:
                    if (strM135512q.equals("3103")) {
                        c11 = '\n';
                        break;
                    }
                    break;
                case 1567970:
                    if (strM135512q.equals("3104")) {
                        c11 = 11;
                        break;
                    }
                    break;
                case 1567971:
                    if (strM135512q.equals("3105")) {
                        c11 = '\f';
                        break;
                    }
                    break;
                case 1567972:
                    if (strM135512q.equals("3106")) {
                        c11 = '\r';
                        break;
                    }
                    break;
                case 1567973:
                    if (strM135512q.equals("3107")) {
                        c11 = 14;
                        break;
                    }
                    break;
                case 1567974:
                    if (strM135512q.equals("3108")) {
                        c11 = 15;
                        break;
                    }
                    break;
                case 1567975:
                    if (strM135512q.equals("3109")) {
                        c11 = 16;
                        break;
                    }
                    break;
                case 1568927:
                    if (strM135512q.equals("3200")) {
                        c11 = 17;
                        break;
                    }
                    break;
                case 1568928:
                    if (strM135512q.equals("3201")) {
                        c11 = 18;
                        break;
                    }
                    break;
                case 1568929:
                    if (strM135512q.equals("3202")) {
                        c11 = 19;
                        break;
                    }
                    break;
                case 1568930:
                    if (strM135512q.equals("3203")) {
                        c11 = 20;
                        break;
                    }
                    break;
                case 1568931:
                    if (strM135512q.equals("3204")) {
                        c11 = 21;
                        break;
                    }
                    break;
                case 1568932:
                    if (strM135512q.equals("3205")) {
                        c11 = 22;
                        break;
                    }
                    break;
                case 1568933:
                    if (strM135512q.equals("3206")) {
                        c11 = 23;
                        break;
                    }
                    break;
                case 1568934:
                    if (strM135512q.equals("3207")) {
                        c11 = 24;
                        break;
                    }
                    break;
                case 1568935:
                    if (strM135512q.equals("3208")) {
                        c11 = 25;
                        break;
                    }
                    break;
                case 1568936:
                    if (strM135512q.equals("3209")) {
                        c11 = 26;
                        break;
                    }
                    break;
                case 1575716:
                    if (strM135512q.equals("3920")) {
                        c11 = 27;
                        break;
                    }
                    break;
                case 1575717:
                    if (strM135512q.equals("3921")) {
                        c11 = C38027b.f140452n;
                        break;
                    }
                    break;
                case 1575718:
                    if (strM135512q.equals("3922")) {
                        c11 = C38027b.f140453o;
                        break;
                    }
                    break;
                case 1575719:
                    if (strM135512q.equals("3923")) {
                        c11 = C38027b.f140454p;
                        break;
                    }
                    break;
                case 1575747:
                    if (strM135512q.equals("3930")) {
                        c11 = 31;
                        break;
                    }
                    break;
                case 1575748:
                    if (strM135512q.equals("3931")) {
                        c11 = C34207e.f129636e;
                        break;
                    }
                    break;
                case 1575749:
                    if (strM135512q.equals("3932")) {
                        c11 = '!';
                        break;
                    }
                    break;
                case 1575750:
                    if (strM135512q.equals("3933")) {
                        c11 = C36700v0.f136558b;
                        break;
                    }
                    break;
            }
            switch (c11) {
                case 0:
                    map = map2;
                    str2 = strM135513r;
                    continue;
                    map2 = map;
                    i11 = length2;
                case 1:
                    map = map2;
                    str = strM135513r;
                    continue;
                    map2 = map;
                    i11 = length2;
                case 2:
                    map = map2;
                    str3 = strM135513r;
                    continue;
                    map2 = map;
                    i11 = length2;
                case 3:
                    map = map2;
                    str4 = strM135513r;
                    continue;
                    map2 = map;
                    i11 = length2;
                case 4:
                    map = map2;
                    str5 = strM135513r;
                    continue;
                    map2 = map;
                    i11 = length2;
                case 5:
                    map = map2;
                    str6 = strM135513r;
                    continue;
                    map2 = map;
                    i11 = length2;
                case 6:
                    map = map2;
                    str7 = strM135513r;
                    continue;
                    map2 = map;
                    i11 = length2;
                case 7:
                case '\b':
                case '\t':
                case '\n':
                case 11:
                case '\f':
                case '\r':
                case 14:
                case 15:
                case 16:
                    map = map2;
                    strSubstring = strM135512q.substring(3);
                    str9 = C33440k.f128139q;
                    break;
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    map = map2;
                    strSubstring = strM135512q.substring(3);
                    str9 = C33440k.f128140r;
                    break;
                case 27:
                case 28:
                case 29:
                case 30:
                    map = map2;
                    strSubstring3 = strM135512q.substring(3);
                    strSubstring2 = strM135513r;
                    continue;
                    map2 = map;
                    i11 = length2;
                case 31:
                case ' ':
                case '!':
                case '\"':
                    if (strM135513r.length() < 4) {
                        return null;
                    }
                    strSubstring2 = strM135513r.substring(3);
                    map = map2;
                    strSubstring4 = strM135513r.substring(0, 3);
                    strSubstring3 = strM135512q.substring(3);
                    continue;
                    map2 = map;
                    i11 = length2;
                default:
                    map2.put(strM135512q, strM135513r);
                    map = map2;
                    continue;
                    map2 = map;
                    i11 = length2;
            }
            str8 = strM135513r;
            map2 = map;
            i11 = length2;
        }
        return new C33440k(strM135531c, str, str2, str3, str4, str5, str6, str7, str8, str9, strSubstring, strSubstring2, strSubstring3, strSubstring4, map2);
    }
}
