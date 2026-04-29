package p1043w9;

import org.android.agoo.message.MessageService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w9.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41171d {

    /* renamed from: a */
    public final long f149490a;

    /* renamed from: b */
    public final long f149491b;

    /* renamed from: c */
    public final float f149492c;

    /* renamed from: d */
    public final String f149493d;

    public String toString() {
        return "Progress{totalCount=" + this.f149490a + ", counting=" + this.f149491b + ", progressValue=" + this.f149492c + ", progressValueString='" + this.f149493d + "'}";
    }

    public C41171d(long totalCount, long counting) {
        float f11;
        String str;
        this.f149490a = totalCount;
        this.f149491b = counting;
        if (totalCount > 0) {
            f11 = (((counting * 100.0f) * 100.0f) / totalCount) / 100.0f;
        } else {
            f11 = 0.0f;
        }
        this.f149492c = f11;
        if (f11 == 0.0f) {
            str = "0";
        } else if (f11 == 100.0f) {
            str = MessageService.MSG_DB_COMPLETE;
        } else {
            str = f11 + "";
        }
        this.f149493d = str;
    }
}
