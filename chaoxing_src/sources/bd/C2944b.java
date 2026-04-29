package bd;

import com.osfans.trime.core.Rime;
import com.osfans.trime.ime.enums.Keycode;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bd.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2944b {

    /* renamed from: b */
    public static volatile C2944b f3007b;

    /* renamed from: a */
    public final Map<Integer, Integer> f3008a = new HashMap();

    /* renamed from: a */
    public static C2944b m4196a() {
        if (f3007b == null) {
            synchronized (C2944b.class) {
                try {
                    if (f3007b == null) {
                        f3007b = new C2944b();
                    }
                } finally {
                }
            }
        }
        return f3007b;
    }

    /* renamed from: c */
    public static int m4197c(int i11) {
        if (i11 < 0 || i11 >= Keycode.values().length) {
            return 0;
        }
        return Rime.get_keycode_by_name(Keycode.keyNameOf(i11));
    }

    /* renamed from: b */
    public int m4198b(int i11) {
        if (!this.f3008a.containsKey(Integer.valueOf(i11))) {
            this.f3008a.put(Integer.valueOf(i11), Integer.valueOf(m4197c(i11)));
        }
        return this.f3008a.get(Integer.valueOf(i11)).intValue();
    }
}
