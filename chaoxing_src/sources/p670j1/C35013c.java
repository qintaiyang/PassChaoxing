package p670j1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.time.DateTimeException;
import kotlin.text.C36700v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j1.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C35013c implements InterfaceC35019i {

    /* renamed from: a */
    public static final C35013c f132472a = new C35013c();

    @Override // p670j1.InterfaceC35019i
    /* renamed from: a */
    public boolean mo139025a(String str) {
        char cCharAt;
        if (str == null || str.isEmpty()) {
            return false;
        }
        if (str.length() != 19 || str.charAt(4) != '-' || str.charAt(7) != '-' || (((cCharAt = str.charAt(10)) != ' ' && cCharAt != 'T') || str.charAt(13) != ':' || str.charAt(16) != ':')) {
            try {
                int length = str.length();
                char[] cArr = new char[length + 2];
                cArr[0] = C36700v0.f136558b;
                str.getChars(0, str.length(), cArr, 1);
                cArr[length + 1] = C36700v0.f136558b;
                return JSONReader.m10003M1(cArr, JSONSchema.f8694d).m10067U0();
            } catch (JSONException | DateTimeException unused) {
                return false;
            }
        }
        char cCharAt2 = str.charAt(0);
        char cCharAt3 = str.charAt(1);
        char cCharAt4 = str.charAt(2);
        char cCharAt5 = str.charAt(3);
        char cCharAt6 = str.charAt(5);
        char cCharAt7 = str.charAt(6);
        char cCharAt8 = str.charAt(8);
        char cCharAt9 = str.charAt(9);
        char cCharAt10 = str.charAt(11);
        char cCharAt11 = str.charAt(12);
        char cCharAt12 = str.charAt(14);
        char cCharAt13 = str.charAt(15);
        char cCharAt14 = str.charAt(17);
        char cCharAt15 = str.charAt(18);
        if (cCharAt2 < '0' || cCharAt2 > '9' || cCharAt3 < '0' || cCharAt3 > '9' || cCharAt4 < '0' || cCharAt4 > '9' || cCharAt5 < '0' || cCharAt5 > '9' || cCharAt6 < '0' || cCharAt6 > '9' || cCharAt7 < '0' || cCharAt7 > '9' || cCharAt8 < '0' || cCharAt8 > '9' || cCharAt9 < '0' || cCharAt9 > '9' || cCharAt10 < '0' || cCharAt10 > '9' || cCharAt11 < '0' || cCharAt11 > '9' || cCharAt12 < '0' || cCharAt12 > '9' || cCharAt13 < '0' || cCharAt13 > '9' || cCharAt14 < '0' || cCharAt14 > '9' || cCharAt15 < '0' || cCharAt15 > '9') {
            return false;
        }
        int i11 = ((cCharAt2 - '0') * 1000) + ((cCharAt3 - '0') * 100) + ((cCharAt4 - '0') * 10) + (cCharAt5 - '0');
        int i12 = ((cCharAt6 - '0') * 10) + (cCharAt7 - '0');
        int i13 = ((cCharAt8 - '0') * 10) + (cCharAt9 - '0');
        int i14 = ((cCharAt10 - '0') * 10) + (cCharAt11 - '0');
        int i15 = ((cCharAt12 - '0') * 10) + (cCharAt13 - '0');
        int i16 = ((cCharAt14 - '0') * 10) + (cCharAt15 - '0');
        if (i12 > 12) {
            return false;
        }
        int i17 = 28;
        if (i13 > 28) {
            if (i12 != 2) {
                i17 = (i12 == 4 || i12 == 6 || i12 == 9 || i12 == 11) ? 30 : 31;
            } else if ((i11 & 3) == 0 && (i11 % 100 != 0 || i11 % 400 == 0)) {
                i17 = 29;
            }
            if (i13 > i17) {
                return false;
            }
        }
        return i14 <= 24 && i15 <= 60 && i16 <= 61;
    }
}
