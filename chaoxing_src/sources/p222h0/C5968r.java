package p222h0;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5968r implements InterfaceC5963n0<Integer> {

    /* renamed from: a */
    public static final C5968r f18634a = new C5968r();

    @Override // p222h0.InterfaceC5963n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer mo20014a(JsonReader jsonReader, float f10) throws IOException {
        return Integer.valueOf(Math.round(C5969s.m20078g(jsonReader) * f10));
    }
}
