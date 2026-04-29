package y70;

import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y70.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41605d {
    /* renamed from: a */
    public boolean m168461a(C41606e c41606e, String str) throws NumberFormatException {
        if (c41606e == null || str == null) {
            return true;
        }
        String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
        if (strArrSplit.length != 3) {
            return true;
        }
        byte[] bArrM168444c = C41602a.m168444c(strArrSplit[0]);
        int i11 = Integer.parseInt(strArrSplit[1]);
        byte[] bArrM168444c2 = C41602a.m168444c(strArrSplit[2]);
        c41606e.m168472j(bArrM168444c);
        c41606e.m168471i(i11);
        c41606e.m168468f(bArrM168444c2);
        return false;
    }

    /* renamed from: b */
    public String m168462b(C41606e c41606e) {
        return C41602a.m168442a(c41606e.m168467e()) + Constants.COLON_SEPARATOR + String.valueOf(c41606e.m168466d()) + Constants.COLON_SEPARATOR + C41602a.m168442a(c41606e.m168463a());
    }
}
