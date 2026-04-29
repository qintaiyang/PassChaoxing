package p1014vb;

import com.xiaomi.mipush.sdk.Constants;
import org.joda.time.DateTimeConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vb.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40710j {

    /* renamed from: a */
    public int f148327a;

    /* renamed from: a */
    public String m165568a(String format) throws NumberFormatException {
        StringBuilder sb2 = new StringBuilder();
        if (format.equalsIgnoreCase("hh:mm:ss,ms")) {
            String strValueOf = String.valueOf(this.f148327a / DateTimeConstants.MILLIS_PER_HOUR);
            if (strValueOf.length() == 1) {
                sb2.append('0');
            }
            sb2.append(strValueOf);
            sb2.append(':');
            String strValueOf2 = String.valueOf((this.f148327a / 60000) % 60);
            if (strValueOf2.length() == 1) {
                sb2.append('0');
            }
            sb2.append(strValueOf2);
            sb2.append(':');
            String strValueOf3 = String.valueOf((this.f148327a / 1000) % 60);
            if (strValueOf3.length() == 1) {
                sb2.append('0');
            }
            sb2.append(strValueOf3);
            sb2.append(',');
            String strValueOf4 = String.valueOf(this.f148327a % 1000);
            if (strValueOf4.length() == 1) {
                sb2.append("00");
            } else if (strValueOf4.length() == 2) {
                sb2.append('0');
            }
            sb2.append(strValueOf4);
        } else if (format.equalsIgnoreCase("h:mm:ss.cs")) {
            String strValueOf5 = String.valueOf(this.f148327a / DateTimeConstants.MILLIS_PER_HOUR);
            if (strValueOf5.length() == 1) {
                sb2.append('0');
            }
            sb2.append(strValueOf5);
            sb2.append(':');
            String strValueOf6 = String.valueOf((this.f148327a / 60000) % 60);
            if (strValueOf6.length() == 1) {
                sb2.append('0');
            }
            sb2.append(strValueOf6);
            sb2.append(':');
            String strValueOf7 = String.valueOf((this.f148327a / 1000) % 60);
            if (strValueOf7.length() == 1) {
                sb2.append('0');
            }
            sb2.append(strValueOf7);
            sb2.append('.');
            String strValueOf8 = String.valueOf((this.f148327a / 10) % 100);
            if (strValueOf8.length() == 1) {
                sb2.append('0');
            }
            sb2.append(strValueOf8);
        } else if (format.startsWith("hhmmssff/")) {
            float f11 = Float.parseFloat(format.split("/")[1]);
            String strValueOf9 = String.valueOf(this.f148327a / DateTimeConstants.MILLIS_PER_HOUR);
            if (strValueOf9.length() == 1) {
                sb2.append('0');
            }
            sb2.append(strValueOf9);
            String strValueOf10 = String.valueOf((this.f148327a / 60000) % 60);
            if (strValueOf10.length() == 1) {
                sb2.append('0');
            }
            sb2.append(strValueOf10);
            String strValueOf11 = String.valueOf((this.f148327a / 1000) % 60);
            if (strValueOf11.length() == 1) {
                sb2.append('0');
            }
            sb2.append(strValueOf11);
            String strValueOf12 = String.valueOf(((this.f148327a % 1000) * ((int) f11)) / 1000);
            if (strValueOf12.length() == 1) {
                sb2.append('0');
            }
            sb2.append(strValueOf12);
        } else if (format.startsWith("h:m:s:f/")) {
            float f12 = Float.parseFloat(format.split("/")[1]);
            sb2.append(String.valueOf(this.f148327a / DateTimeConstants.MILLIS_PER_HOUR));
            sb2.append(':');
            sb2.append(String.valueOf((this.f148327a / 60000) % 60));
            sb2.append(':');
            sb2.append(String.valueOf((this.f148327a / 1000) % 60));
            sb2.append(':');
            sb2.append(String.valueOf(((this.f148327a % 1000) * ((int) f12)) / 1000));
        } else if (format.startsWith("hh:mm:ss:ff/")) {
            float f13 = Float.parseFloat(format.split("/")[1]);
            String strValueOf13 = String.valueOf(this.f148327a / DateTimeConstants.MILLIS_PER_HOUR);
            if (strValueOf13.length() == 1) {
                sb2.append('0');
            }
            sb2.append(strValueOf13);
            sb2.append(':');
            String strValueOf14 = String.valueOf((this.f148327a / 60000) % 60);
            if (strValueOf14.length() == 1) {
                sb2.append('0');
            }
            sb2.append(strValueOf14);
            sb2.append(':');
            String strValueOf15 = String.valueOf((this.f148327a / 1000) % 60);
            if (strValueOf15.length() == 1) {
                sb2.append('0');
            }
            sb2.append(strValueOf15);
            sb2.append(':');
            String strValueOf16 = String.valueOf(((this.f148327a % 1000) * ((int) f13)) / 1000);
            if (strValueOf16.length() == 1) {
                sb2.append('0');
            }
            sb2.append(strValueOf16);
        }
        return sb2.toString();
    }

    public C40710j(String format, String value) throws NumberFormatException {
        if (format.equalsIgnoreCase("hh:mm:ss,ms")) {
            int i11 = Integer.parseInt(value.substring(0, 2));
            this.f148327a = Integer.parseInt(value.substring(9, 12)) + (Integer.parseInt(value.substring(6, 8)) * 1000) + (Integer.parseInt(value.substring(3, 5)) * 60000) + (i11 * DateTimeConstants.MILLIS_PER_HOUR);
            return;
        }
        if (format.equalsIgnoreCase("h:mm:ss.cs")) {
            int i12 = Integer.parseInt(value.substring(0, 1));
            this.f148327a = (Integer.parseInt(value.substring(8, 10)) * 10) + (Integer.parseInt(value.substring(5, 7)) * 1000) + (Integer.parseInt(value.substring(2, 4)) * 60000) + (i12 * DateTimeConstants.MILLIS_PER_HOUR);
            return;
        }
        if (format.equalsIgnoreCase("h:m:s:f/fps")) {
            String[] strArrSplit = value.split("/");
            float f11 = Float.parseFloat(strArrSplit[1]);
            String[] strArrSplit2 = strArrSplit[0].split(Constants.COLON_SEPARATOR);
            int i13 = Integer.parseInt(strArrSplit2[0]);
            this.f148327a = ((int) ((Integer.parseInt(strArrSplit2[3]) * 1000) / f11)) + (Integer.parseInt(strArrSplit2[2]) * 1000) + (Integer.parseInt(strArrSplit2[1]) * 60000) + (i13 * DateTimeConstants.MILLIS_PER_HOUR);
        }
    }
}
