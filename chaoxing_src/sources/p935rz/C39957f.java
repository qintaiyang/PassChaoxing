package p935rz;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import org.joda.time.LocalDate;
import p844oz.C38849a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rz.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C39957f implements InterfaceC39953b {

    /* renamed from: a */
    public C38849a f145743a;

    /* renamed from: b */
    public int f145744b;

    @Override // p935rz.InterfaceC39953b
    /* renamed from: a */
    public Drawable mo116713a(LocalDate localDate, int i11, int i12) {
        this.f145743a.setAlpha((this.f145744b * i11) / i12);
        this.f145743a.m158642b(String.valueOf(localDate.getMonthOfYear()));
        return this.f145743a;
    }

    public C39957f(float f11, int i11, int i12) {
        this.f145744b = i12;
        C38849a c38849a = new C38849a(f11);
        this.f145743a = c38849a;
        c38849a.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.SRC_IN));
    }
}
