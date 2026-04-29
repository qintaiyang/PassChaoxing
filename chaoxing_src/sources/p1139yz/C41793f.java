package p1139yz;

import android.text.SpannableStringBuilder;
import com.prolificinteractive.materialcalendarview.CalendarDay;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yz.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41793f implements InterfaceC41794g {

    /* renamed from: c */
    public final CharSequence[] f151584c;

    @Override // p1139yz.InterfaceC41794g
    /* renamed from: a */
    public CharSequence mo169065a(CalendarDay calendarDay) {
        return new SpannableStringBuilder().append(this.f151584c[calendarDay.getMonth() - 1]).append((CharSequence) " ").append((CharSequence) String.valueOf(calendarDay.getYear()));
    }

    public C41793f(CharSequence[] charSequenceArr) {
        if (charSequenceArr != null) {
            if (charSequenceArr.length >= 12) {
                this.f151584c = charSequenceArr;
                return;
            }
            throw new IllegalArgumentException("Label array is too short");
        }
        throw new IllegalArgumentException("Label array cannot be null");
    }
}
