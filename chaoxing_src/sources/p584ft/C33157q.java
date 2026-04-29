package p584ft;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ft.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33157q {

    /* renamed from: a */
    public Map<String, String[]> f127480a;

    /* renamed from: b */
    public String f127481b;

    /* renamed from: a */
    public String m134696a(String name) {
        String[] strArr = this.f127480a.get(name);
        if (strArr == null || strArr.length <= 0) {
            return null;
        }
        return strArr[0];
    }

    /* renamed from: b */
    public int m134697b(String content) {
        int i11;
        String strSubstring;
        String[] strArr;
        if (content == null || content.length() == 0) {
            return -1;
        }
        if (content.length() == 0) {
            return -3;
        }
        this.f127480a = new HashMap();
        int i12 = 0;
        while (true) {
            int iIndexOf = content.indexOf(38, i12);
            int i13 = iIndexOf + 1;
            if (i13 > 0) {
                strSubstring = content.substring(i12, iIndexOf);
                i11 = i13;
            } else {
                i11 = i12;
                strSubstring = content.substring(i12);
            }
            String[] strArrSplit = strSubstring.split("=");
            String str = strArrSplit[0];
            String str2 = strArrSplit.length == 1 ? "" : strArrSplit[1];
            if (this.f127480a.containsKey(str)) {
                String[] strArr2 = this.f127480a.get(str);
                int length = strArr2.length;
                strArr = new String[length + 1];
                System.arraycopy(strArr2, 0, strArr, 0, length);
                strArr[length] = str2;
            } else {
                strArr = new String[]{str2};
            }
            this.f127480a.put(str, strArr);
            if (i13 <= 0) {
                return 0;
            }
            i12 = i11;
        }
    }
}
