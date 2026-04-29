package p222h0;

import androidx.annotation.Nullable;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p178d0.C5655a;
import p178d0.C5656b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5956k {

    /* renamed from: f */
    public static final JsonReader.C3168a f18613f = JsonReader.C3168a.m6257a("ef");

    /* renamed from: g */
    public static final JsonReader.C3168a f18614g = JsonReader.C3168a.m6257a("nm", DispatchConstants.VERSION);

    /* renamed from: a */
    public C5655a f18615a;

    /* renamed from: b */
    public C5656b f18616b;

    /* renamed from: c */
    public C5656b f18617c;

    /* renamed from: d */
    public C5656b f18618d;

    /* renamed from: e */
    public C5656b f18619e;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m20056a(JsonReader jsonReader, C3152k c3152k) throws IOException {
        jsonReader.mo6245h();
        String strMo6243f0 = "";
        while (jsonReader.mo6252p()) {
            int iMo6250n0 = jsonReader.mo6250n0(f18614g);
            if (iMo6250n0 != 0) {
                char c10 = 1;
                if (iMo6250n0 != 1) {
                    jsonReader.mo6251o0();
                    jsonReader.mo6253p0();
                } else {
                    strMo6243f0.getClass();
                    switch (strMo6243f0.hashCode()) {
                        case 353103893:
                            if (!strMo6243f0.equals("Distance")) {
                                c10 = 65535;
                                break;
                            } else {
                                c10 = 0;
                                break;
                            }
                        case 397447147:
                            if (!strMo6243f0.equals("Opacity")) {
                            }
                            break;
                        case 1041377119:
                            if (strMo6243f0.equals("Direction")) {
                                c10 = 2;
                                break;
                            }
                            break;
                        case 1379387491:
                            if (strMo6243f0.equals("Shadow Color")) {
                                c10 = 3;
                                break;
                            }
                            break;
                        case 1383710113:
                            if (strMo6243f0.equals("Softness")) {
                                c10 = 4;
                                break;
                            }
                            break;
                    }
                    switch (c10) {
                        case 0:
                            this.f18618d = C5942d.m20031e(jsonReader, c3152k);
                            break;
                        case 1:
                            this.f18616b = C5942d.m20032f(jsonReader, c3152k, false);
                            break;
                        case 2:
                            this.f18617c = C5942d.m20032f(jsonReader, c3152k, false);
                            break;
                        case 3:
                            this.f18615a = C5942d.m20029c(jsonReader, c3152k);
                            break;
                        case 4:
                            this.f18619e = C5942d.m20031e(jsonReader, c3152k);
                            break;
                        default:
                            jsonReader.mo6253p0();
                            break;
                    }
                }
            } else {
                strMo6243f0 = jsonReader.mo6243f0();
            }
        }
        jsonReader.mo6247j();
    }

    @Nullable
    /* renamed from: b */
    public C5954j m20057b(JsonReader jsonReader, C3152k c3152k) throws IOException {
        C5656b c5656b;
        C5656b c5656b2;
        C5656b c5656b3;
        C5656b c5656b4;
        while (jsonReader.mo6252p()) {
            if (jsonReader.mo6250n0(f18613f) != 0) {
                jsonReader.mo6251o0();
                jsonReader.mo6253p0();
            } else {
                jsonReader.mo6244g();
                while (jsonReader.mo6252p()) {
                    m20056a(jsonReader, c3152k);
                }
                jsonReader.mo6246i();
            }
        }
        C5655a c5655a = this.f18615a;
        if (c5655a != null && (c5656b = this.f18616b) != null && (c5656b2 = this.f18617c) != null && (c5656b3 = this.f18618d) != null && (c5656b4 = this.f18619e) != null) {
            return new C5954j(c5655a, c5656b, c5656b2, c5656b3, c5656b4);
        }
        return null;
    }
}
