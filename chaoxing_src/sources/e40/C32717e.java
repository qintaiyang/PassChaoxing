package e40;

import a40.AbstractC0077b;
import a40.C0078c;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import e40.C32716d;
import io.noties.markwon.image.C34304h;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e40.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32717e implements C32716d.a {

    /* renamed from: a */
    public final AbstractC0077b f126300a;

    @Override // e40.C32716d.a
    /* renamed from: a */
    public C34304h mo133093a(@NonNull Map<String, String> map) throws NumberFormatException {
        C34304h.a aVarM133094b;
        C34304h.a aVarM133094b2;
        String str = map.get("style");
        if (!TextUtils.isEmpty(str)) {
            aVarM133094b = null;
            aVarM133094b2 = null;
            for (C0078c c0078c : this.f126300a.mo273b(str)) {
                String strM279a = c0078c.m279a();
                if ("width".equals(strM279a)) {
                    aVarM133094b = m133094b(c0078c.m282d());
                } else if ("height".equals(strM279a)) {
                    aVarM133094b2 = m133094b(c0078c.m282d());
                }
                if (aVarM133094b != null && aVarM133094b2 != null) {
                    break;
                }
            }
        } else {
            aVarM133094b = null;
            aVarM133094b2 = null;
        }
        if (aVarM133094b != null && aVarM133094b2 != null) {
            return new C34304h(aVarM133094b, aVarM133094b2);
        }
        if (aVarM133094b == null) {
            aVarM133094b = m133094b(map.get("width"));
        }
        if (aVarM133094b2 == null) {
            aVarM133094b2 = m133094b(map.get("height"));
        }
        if (aVarM133094b == null && aVarM133094b2 == null) {
            return null;
        }
        return new C34304h(aVarM133094b, aVarM133094b2);
    }

    public C32717e(@NonNull AbstractC0077b abstractC0077b) {
        this.f126300a = abstractC0077b;
    }

    @Nullable
    @VisibleForTesting
    /* renamed from: b */
    public C34304h.a m133094b(@Nullable String str) throws NumberFormatException {
        String strSubstring;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int length = str.length();
        int i11 = length - 1;
        for (int i12 = i11; i12 > -1; i12--) {
            if (Character.isDigit(str.charAt(i12))) {
                int i13 = i12 + 1;
                try {
                    float f11 = Float.parseFloat(str.substring(0, i13));
                    if (i12 == i11) {
                        strSubstring = null;
                    } else {
                        strSubstring = str.substring(i13, length);
                    }
                    return new C34304h.a(f11, strSubstring);
                } catch (NumberFormatException unused) {
                    return null;
                }
            }
        }
        return null;
    }
}
