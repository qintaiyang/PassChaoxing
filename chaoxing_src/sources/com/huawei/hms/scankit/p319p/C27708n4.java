package com.huawei.hms.scankit.p319p;

import com.huawei.hms.p317ml.scan.HmsScan;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.n4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27708n4 extends AbstractC27767t6 {

    /* renamed from: b */
    private static final Pattern f104487b = Pattern.compile("geo:([\\s\\-0-9.]+),([\\s\\-0-9.]+)(?:[,?].*)?", 2);

    @Override // com.huawei.hms.scankit.p319p.AbstractC27767t6
    /* renamed from: b */
    public HmsScan mo111139b(C27758s6 c27758s6) {
        String strM112118a = AbstractC27767t6.m112118a(c27758s6);
        Matcher matcher = f104487b.matcher(strM112118a);
        if (!matcher.matches()) {
            return null;
        }
        try {
            return new HmsScan(c27758s6.m112045k(), AbstractC27767t6.m112117a(c27758s6.m112036c()), strM112118a, HmsScan.LOCATION_COORDINATE_FORM, c27758s6.m112043i(), AbstractC27767t6.m112120a(c27758s6.m112044j()), null, new C27821z6(new HmsScan.LocationCoordinate(Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
