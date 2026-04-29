package p1139yz;

import org.threeten.p836bp.DayOfWeek;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yz.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41788a implements InterfaceC41795h {

    /* renamed from: b */
    public final CharSequence[] f151579b;

    @Override // p1139yz.InterfaceC41795h
    /* renamed from: a */
    public CharSequence mo169063a(DayOfWeek dayOfWeek) {
        return this.f151579b[dayOfWeek.getValue() - 1];
    }

    public C41788a(CharSequence[] charSequenceArr) {
        if (charSequenceArr != null) {
            if (charSequenceArr.length == 7) {
                this.f151579b = charSequenceArr;
                return;
            }
            throw new IllegalArgumentException("Array must contain exactly 7 elements");
        }
        throw new IllegalArgumentException("Cannot be null");
    }
}
