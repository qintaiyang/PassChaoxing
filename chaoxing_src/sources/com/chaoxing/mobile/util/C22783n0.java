package com.chaoxing.mobile.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22783n0 {

    /* renamed from: a */
    public static final int f84159a = 5;

    /* renamed from: a */
    public static String m91394a(String punchCardText) {
        StringBuilder sb2 = new StringBuilder();
        if (punchCardText.length() > 5) {
            String strSubstring = punchCardText.substring(0, 5);
            String strSubstring2 = punchCardText.substring(5);
            sb2.append(strSubstring);
            sb2.append("\n");
            sb2.append(strSubstring2);
        } else {
            sb2.append(punchCardText);
        }
        return sb2.toString();
    }
}
