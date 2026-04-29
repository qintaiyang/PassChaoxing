package tz;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tz.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40394f implements InterfaceC40404p<Number> {
    @Override // tz.InterfaceC40404p
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float evaluate(float f11, Number number, Number number2) {
        float fFloatValue = number.floatValue();
        return Float.valueOf(fFloatValue + (f11 * (number2.floatValue() - fFloatValue)));
    }
}
