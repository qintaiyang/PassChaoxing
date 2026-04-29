package p610h0;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33492r implements InterfaceC33487n0<Integer> {

    /* renamed from: a */
    public static final C33492r f128228a = new C33492r();

    @Override // p610h0.InterfaceC33487n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer mo135567a(JsonReader jsonReader, float f11) throws IOException {
        return Integer.valueOf(Math.round(C33493s.m135631g(jsonReader) * f11));
    }
}
