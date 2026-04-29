package com.prolificinteractive.materialcalendarview;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import org.threeten.p836bp.DayOfWeek;
import p1139yz.InterfaceC41795h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"ViewConstructor"})
/* renamed from: com.prolificinteractive.materialcalendarview.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29907t extends AppCompatTextView {

    /* renamed from: a */
    public InterfaceC41795h f113364a;

    /* renamed from: b */
    public DayOfWeek f113365b;

    /* renamed from: e */
    public void m121007e(DayOfWeek dayOfWeek) {
        this.f113365b = dayOfWeek;
        setText(this.f113364a.mo169063a(dayOfWeek));
    }

    /* renamed from: f */
    public void m121008f(@Nullable InterfaceC41795h interfaceC41795h) {
        if (interfaceC41795h == null) {
            interfaceC41795h = InterfaceC41795h.f151587a;
        }
        this.f113364a = interfaceC41795h;
        m121007e(this.f113365b);
    }

    public C29907t(Context context, DayOfWeek dayOfWeek) {
        super(context);
        this.f113364a = InterfaceC41795h.f151587a;
        setGravity(17);
        setTextAlignment(4);
        m121007e(dayOfWeek);
    }
}
