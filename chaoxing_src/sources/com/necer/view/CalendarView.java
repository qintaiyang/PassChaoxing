package com.necer.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import com.necer.calendar.BaseCalendar;
import com.necer.enumeration.CalendarType;
import com.necer.utils.C29100c;
import com.necer.utils.C29101d;
import java.util.List;
import org.joda.time.LocalDate;
import p867pz.C39154a;
import p935rz.InterfaceC39953b;
import p935rz.InterfaceC39955d;
import sz.InterfaceC40110a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CalendarView extends View implements InterfaceC40110a {

    /* renamed from: a */
    public C39154a f109730a;

    /* renamed from: b */
    public int f109731b;

    /* renamed from: c */
    public List<LocalDate> f109732c;

    /* renamed from: e */
    public final void m116753e(Canvas canvas, InterfaceC39955d interfaceC39955d) {
        for (int i11 = 0; i11 < this.f109730a.m159477r(); i11++) {
            for (int i12 = 0; i12 < 7; i12++) {
                RectF rectFM159483x = this.f109730a.m159483x(i11, i12);
                LocalDate localDate = this.f109732c.get((i11 * 7) + i12);
                if (!this.f109730a.m159484y(localDate)) {
                    interfaceC39955d.mo162440c(canvas, rectFM159483x, localDate);
                } else if (!this.f109730a.m159485z(localDate)) {
                    interfaceC39955d.mo162439b(canvas, rectFM159483x, localDate, this.f109730a.m159464e());
                } else if (C29100c.m116736m(localDate)) {
                    interfaceC39955d.mo162438a(canvas, rectFM159483x, localDate, this.f109730a.m159464e());
                } else {
                    interfaceC39955d.mo162441d(canvas, rectFM159483x, localDate, this.f109730a.m159464e());
                }
            }
        }
    }

    /* renamed from: d */
    private void m116749d(Canvas canvas, InterfaceC39953b interfaceC39953b) {
        int iM159476q = this.f109731b;
        if (iM159476q == -1) {
            iM159476q = this.f109730a.m159476q();
        }
        Drawable drawableMo116713a = interfaceC39953b.mo116713a(this.f109730a.m159479t(), iM159476q, this.f109730a.m159468i());
        Rect rectM159465f = this.f109730a.m159465f();
        drawableMo116713a.setBounds(C29101d.m116737a(rectM159465f.centerX(), rectM159465f.centerY(), drawableMo116713a));
        drawableMo116713a.draw(canvas);
    }

    @Override // sz.InterfaceC40110a
    /* renamed from: a */
    public void mo116750a(int i11) {
        this.f109731b = i11;
        invalidate();
    }

    @Override // sz.InterfaceC40110a
    /* renamed from: b */
    public int mo116751b(LocalDate localDate) {
        return this.f109730a.m159475p(localDate);
    }

    @Override // sz.InterfaceC40110a
    public CalendarType getCalendarType() {
        return this.f109730a.m159470k();
    }

    @Override // sz.InterfaceC40110a
    public List<LocalDate> getCurrPagerCheckDateList() {
        return this.f109730a.m159473n();
    }

    @Override // sz.InterfaceC40110a
    public List<LocalDate> getCurrPagerDateList() {
        return this.f109730a.m159472m();
    }

    @Override // sz.InterfaceC40110a
    public LocalDate getCurrPagerFirstDate() {
        return this.f109730a.m159471l();
    }

    @Override // sz.InterfaceC40110a
    public LocalDate getMiddleLocalDate() {
        return this.f109730a.m159479t();
    }

    @Override // sz.InterfaceC40110a
    public LocalDate getPagerInitialDate() {
        return this.f109730a.m159480u();
    }

    @Override // sz.InterfaceC40110a
    public LocalDate getPivotDate() {
        return this.f109730a.m159481v();
    }

    @Override // sz.InterfaceC40110a
    public int getPivotDistanceFromTop() {
        return this.f109730a.m159482w();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        m116749d(canvas, this.f109730a.m159467h());
        m116753e(canvas, this.f109730a.m159469j());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f109730a.m159460A(motionEvent);
    }

    public CalendarView(Context context, BaseCalendar baseCalendar, LocalDate localDate, CalendarType calendarType) {
        super(context);
        this.f109731b = -1;
        C39154a c39154a = new C39154a(baseCalendar, localDate, calendarType);
        this.f109730a = c39154a;
        this.f109732c = c39154a.m159474o();
    }

    @Override // sz.InterfaceC40110a
    /* renamed from: c */
    public void mo116752c() {
        invalidate();
    }
}
