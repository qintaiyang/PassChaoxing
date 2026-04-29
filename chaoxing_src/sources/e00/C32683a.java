package e00;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c00.InterfaceC3049b;
import f00.C32937a;
import f00.C32938b;
import f00.C32939c;
import g00.C33204a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e00.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32683a {

    /* renamed from: a */
    public C33204a f126201a;

    /* renamed from: b */
    public C32938b f126202b;

    /* renamed from: c */
    public C32939c f126203c;

    /* renamed from: d */
    public C32937a f126204d;

    /* renamed from: a */
    public void m132884a(@NonNull Canvas canvas) {
        this.f126202b.m133964a(canvas);
    }

    @NonNull
    /* renamed from: b */
    public C33204a m132885b() {
        if (this.f126201a == null) {
            this.f126201a = new C33204a();
        }
        return this.f126201a;
    }

    /* renamed from: c */
    public void m132886c(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this.f126204d.m133959c(context, attributeSet);
    }

    /* renamed from: d */
    public Pair<Integer, Integer> m132887d(int i11, int i12) {
        return this.f126203c.m133972a(this.f126201a, i11, i12);
    }

    /* renamed from: e */
    public void m132888e(@Nullable C32938b.b bVar) {
        this.f126202b.m133968e(bVar);
    }

    /* renamed from: f */
    public void m132889f(@Nullable MotionEvent motionEvent) {
        this.f126202b.m133969f(motionEvent);
    }

    /* renamed from: g */
    public void m132890g(@Nullable InterfaceC3049b interfaceC3049b) {
        this.f126202b.m133970g(interfaceC3049b);
    }

    public C32683a() {
        C33204a c33204a = new C33204a();
        this.f126201a = c33204a;
        this.f126202b = new C32938b(c33204a);
        this.f126203c = new C32939c();
        this.f126204d = new C32937a(this.f126201a);
    }
}
