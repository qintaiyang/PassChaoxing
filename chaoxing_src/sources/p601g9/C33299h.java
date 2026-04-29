package p601g9;

import com.chaoxing.android.cxfile.CxFile;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g9.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33299h {

    /* renamed from: a */
    public CxFile f127767a;

    /* renamed from: b */
    public boolean f127768b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C33299h c33299h = (C33299h) obj;
            if (this.f127768b == c33299h.f127768b && Objects.equals(this.f127767a, c33299h.f127767a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f127767a, Boolean.valueOf(this.f127768b));
    }

    public C33299h(CxFile cxFile, boolean z11) {
        this.f127767a = cxFile;
        this.f127768b = z11;
    }
}
