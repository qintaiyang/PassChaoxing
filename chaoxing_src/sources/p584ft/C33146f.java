package p584ft;

import androidx.exifinterface.media.ExifInterface;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.text.DecimalFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ft.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33146f {

    /* renamed from: a */
    public static final DecimalFormat f127411a = new DecimalFormat("#,##0.00");

    /* renamed from: a */
    public static String m134597a(long btyes) {
        String[] strArr = {NBSSpanMetricUnit.Byte, "K", "M", "G", ExifInterface.GPS_DIRECTION_TRUE};
        double d11 = btyes;
        int i11 = 0;
        while (i11 < 4 && d11 >= 1024.0d) {
            d11 /= 1024.0d;
            i11++;
        }
        return f127411a.format(d11) + strArr[i11];
    }

    /* renamed from: b */
    public static String m134598b(int addr) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(addr & 255);
        sb2.append('.');
        sb2.append((addr >>> 8) & 255);
        sb2.append('.');
        sb2.append((addr >>> 16) & 255);
        sb2.append('.');
        sb2.append((addr >>> 24) & 255);
        return sb2.toString();
    }

    /* renamed from: c */
    public static String m134599c(int addr) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(addr & 255);
        sb2.append('.');
        sb2.append((addr >>> 8) & 255);
        sb2.append('.');
        sb2.append((addr >>> 16) & 255);
        sb2.append('.');
        return sb2.toString();
    }
}
