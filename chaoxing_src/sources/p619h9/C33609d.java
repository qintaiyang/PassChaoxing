package p619h9;

import java.io.File;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h9.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33609d {

    /* renamed from: a */
    public File f128399a;

    /* renamed from: b */
    public boolean f128400b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C33609d c33609d = (C33609d) obj;
            if (this.f128400b == c33609d.f128400b && Objects.equals(this.f128399a, c33609d.f128399a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f128399a, Boolean.valueOf(this.f128400b));
    }

    public C33609d(File file, boolean z11) {
        this.f128399a = file;
        this.f128400b = z11;
    }
}
