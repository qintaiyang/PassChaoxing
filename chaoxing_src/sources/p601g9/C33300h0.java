package p601g9;

import com.chaoxing.android.cxfile.CxFile;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g9.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33300h0 {

    /* renamed from: a */
    public CxFile f127769a;

    /* renamed from: b */
    public boolean f127770b;

    /* renamed from: c */
    public String f127771c;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C33300h0 c33300h0 = (C33300h0) obj;
            if (this.f127770b == c33300h0.f127770b && Objects.equals(this.f127769a, c33300h0.f127769a) && Objects.equals(this.f127771c, c33300h0.f127771c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f127769a, Boolean.valueOf(this.f127770b), this.f127771c);
    }

    public C33300h0(CxFile cxFile, boolean z11, String str) {
        this.f127769a = cxFile;
        this.f127770b = z11;
        this.f127771c = str;
    }
}
