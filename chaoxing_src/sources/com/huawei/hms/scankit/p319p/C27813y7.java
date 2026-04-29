package com.huawei.hms.scankit.p319p;

import com.huawei.hms.p317ml.scan.HmsScan;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.y7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27813y7 extends AbstractC27767t6 {
    /* renamed from: a */
    private static void m112434a(String[] strArr, HmsScan.EventTime eventTime) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        for (String str : strArr) {
            C27607d3.m111216a(str, eventTime);
        }
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27767t6
    /* renamed from: b */
    public HmsScan mo111139b(C27758s6 c27758s6) {
        String strM112118a = AbstractC27767t6.m112118a(c27758s6);
        if (!strM112118a.startsWith("BEGIN:VEVENT")) {
            return null;
        }
        String str = strM112118a + "\n";
        String strM112433a = m112433a("SUMMARY", str, true);
        String strM112433a2 = m112433a("LOCATION", str, true);
        String strM112433a3 = m112433a("ORGANIZER", str, true);
        String strM112433a4 = m112433a("DESCRIPTION", str, true);
        String strM112433a5 = m112433a("STATUS", str, true);
        String[] strArrM112435b = m112435b("DTSTART", str, true);
        String[] strArrM112435b2 = m112435b("DTEND", str, true);
        HmsScan.EventTime eventTime = new HmsScan.EventTime(-1, -1, -1, -1, -1, -1, false, "");
        HmsScan.EventTime eventTime2 = new HmsScan.EventTime(-1, -1, -1, -1, -1, -1, false, "");
        m112434a(strArrM112435b, eventTime);
        m112434a(strArrM112435b2, eventTime2);
        return new HmsScan(c27758s6.m112045k(), AbstractC27767t6.m112117a(c27758s6.m112036c()), strM112433a, HmsScan.EVENT_INFO_FORM, c27758s6.m112043i(), AbstractC27767t6.m112120a(c27758s6.m112044j()), null, new C27821z6(new HmsScan.EventInfo(strM112433a, eventTime, eventTime2, strM112433a2, strM112433a4, strM112433a3, strM112433a5)));
    }

    /* renamed from: a */
    private static String m112433a(CharSequence charSequence, String str, boolean z11) {
        List<List<String>> listM112380b = C27804x7.m112380b(charSequence, str, z11, false);
        return (listM112380b == null || listM112380b.isEmpty()) ? "" : listM112380b.get(listM112380b.size() - 1).get(0);
    }

    /* renamed from: b */
    private static String[] m112435b(CharSequence charSequence, String str, boolean z11) {
        List<List<String>> listM112380b = C27804x7.m112380b(charSequence, str, z11, false);
        if (listM112380b != null && !listM112380b.isEmpty()) {
            int size = listM112380b.size();
            String[] strArr = new String[size];
            for (int i11 = 0; i11 < size; i11++) {
                strArr[i11] = listM112380b.get(i11).get(0);
            }
            return strArr;
        }
        return new String[0];
    }
}
