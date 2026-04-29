package p670j1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.time.DateTimeException;
import kotlin.text.C36700v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j1.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C35014d implements InterfaceC35019i {

    /* renamed from: a */
    public static final C35014d f132473a = new C35014d();

    @Override // p670j1.InterfaceC35019i
    /* renamed from: a */
    public boolean mo139025a(String str) {
        if (str != null && !str.isEmpty()) {
            if (str.length() == 10 && str.charAt(4) == '-' && str.charAt(7) == '-') {
                int iCharAt = ((str.charAt(0) - '0') * 1000) + ((str.charAt(1) - '0') * 100) + ((str.charAt(2) - '0') * 10) + (str.charAt(3) - '0');
                int iCharAt2 = ((str.charAt(5) - '0') * 10) + (str.charAt(6) - '0');
                int iCharAt3 = ((str.charAt(8) - '0') * 10) + (str.charAt(9) - '0');
                if (iCharAt2 > 12) {
                    return false;
                }
                int i11 = 31;
                if (iCharAt3 > 28) {
                    if (iCharAt2 == 2) {
                        i11 = ((iCharAt & 3) != 0 || (iCharAt % 100 == 0 && iCharAt % 400 != 0)) ? 28 : 29;
                    } else if (iCharAt2 == 4 || iCharAt2 == 6 || iCharAt2 == 9 || iCharAt2 == 11) {
                        i11 = 30;
                    }
                    if (iCharAt3 > i11) {
                        return false;
                    }
                } else if (iCharAt3 > 31) {
                    return false;
                }
                return true;
            }
            try {
                int length = str.length();
                char[] cArr = new char[length + 2];
                cArr[0] = C36700v0.f136558b;
                str.getChars(0, str.length(), cArr, 1);
                cArr[length + 1] = C36700v0.f136558b;
                return JSONReader.m10003M1(cArr, JSONSchema.f8694d).m10064T0();
            } catch (JSONException | DateTimeException unused) {
            }
        }
        return false;
    }
}
