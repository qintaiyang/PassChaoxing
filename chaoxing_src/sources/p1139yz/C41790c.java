package p1139yz;

import androidx.annotation.NonNull;
import com.prolificinteractive.materialcalendarview.CalendarDay;
import java.util.Locale;
import org.threeten.p836bp.format.DateTimeFormatter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yz.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41790c implements InterfaceC41792e {

    /* renamed from: c */
    public final DateTimeFormatter f151580c;

    public C41790c() {
        this(DateTimeFormatter.ofPattern("d", Locale.getDefault()));
    }

    public C41790c(@NonNull DateTimeFormatter dateTimeFormatter) {
        this.f151580c = dateTimeFormatter;
    }

    @Override // p1139yz.InterfaceC41792e
    @NonNull
    /* renamed from: a */
    public String mo169064a(@NonNull CalendarDay calendarDay) {
        return this.f151580c.format(calendarDay.getDate());
    }
}
