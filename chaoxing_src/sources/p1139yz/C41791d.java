package p1139yz;

import com.prolificinteractive.materialcalendarview.CalendarDay;
import org.threeten.p836bp.format.DateTimeFormatter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yz.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41791d implements InterfaceC41794g {

    /* renamed from: c */
    public final DateTimeFormatter f151581c;

    public C41791d() {
        this(DateTimeFormatter.ofPattern(InterfaceC41794g.f151585a));
    }

    public C41791d(DateTimeFormatter dateTimeFormatter) {
        this.f151581c = dateTimeFormatter;
    }

    @Override // p1139yz.InterfaceC41794g
    /* renamed from: a */
    public CharSequence mo169065a(CalendarDay calendarDay) {
        return this.f151581c.format(calendarDay.getDate());
    }
}
