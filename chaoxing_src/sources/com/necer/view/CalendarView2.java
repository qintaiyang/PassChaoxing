package com.necer.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.necer.calendar.BaseCalendar;
import com.necer.enumeration.CalendarType;
import com.necer.utils.C29100c;
import com.necer.utils.C29101d;
import java.util.ArrayList;
import java.util.List;
import nz.C38030a;
import org.joda.time.LocalDate;
import p867pz.C39154a;
import p935rz.AbstractC39952a;
import p935rz.InterfaceC39953b;
import sz.InterfaceC40110a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CalendarView2 extends GridView implements InterfaceC40110a {

    /* renamed from: a */
    public C39154a f109733a;

    /* renamed from: b */
    public AbstractC39952a f109734b;

    /* renamed from: c */
    public List<LocalDate> f109735c;

    /* renamed from: d */
    public int f109736d;

    /* renamed from: e */
    public BaseAdapter f109737e;

    @Override // sz.InterfaceC40110a
    /* renamed from: a */
    public void mo116750a(int i11) {
        this.f109736d = i11;
        invalidate();
    }

    @Override // sz.InterfaceC40110a
    /* renamed from: b */
    public int mo116751b(LocalDate localDate) {
        return this.f109733a.m159475p(localDate);
    }

    @Override // sz.InterfaceC40110a
    /* renamed from: c */
    public void mo116752c() {
        this.f109737e.notifyDataSetChanged();
    }

    /* renamed from: d */
    public void m116754d(int i11, View view) {
        LocalDate localDate = this.f109735c.get(i11);
        if (!this.f109733a.m159484y(localDate)) {
            this.f109734b.mo79709c(view, localDate);
            return;
        }
        if (!this.f109733a.m159485z(localDate)) {
            this.f109734b.mo79710d(view, localDate, this.f109733a.m159464e());
        } else if (C29100c.m116736m(localDate)) {
            this.f109734b.mo79711e(view, localDate, this.f109733a.m159464e());
        } else {
            this.f109734b.mo79708b(view, localDate, this.f109733a.m159464e());
        }
    }

    /* renamed from: e */
    public final void m116755e(Canvas canvas, InterfaceC39953b interfaceC39953b) {
        int iM159476q = this.f109736d;
        if (iM159476q == -1) {
            iM159476q = this.f109733a.m159476q();
        }
        Drawable drawableMo116713a = interfaceC39953b.mo116713a(this.f109733a.m159479t(), iM159476q, this.f109733a.m159468i());
        Rect rectM159465f = this.f109733a.m159465f();
        drawableMo116713a.setBounds(C29101d.m116737a(rectM159465f.centerX(), rectM159465f.centerY(), drawableMo116713a));
        drawableMo116713a.draw(canvas);
    }

    @Override // sz.InterfaceC40110a
    public CalendarType getCalendarType() {
        return this.f109733a.m159470k();
    }

    @Override // sz.InterfaceC40110a
    public List<LocalDate> getCurrPagerCheckDateList() {
        return this.f109733a.m159473n();
    }

    @Override // sz.InterfaceC40110a
    public List<LocalDate> getCurrPagerDateList() {
        return this.f109733a.m159472m();
    }

    @Override // sz.InterfaceC40110a
    public LocalDate getCurrPagerFirstDate() {
        return this.f109733a.m159471l();
    }

    @Override // sz.InterfaceC40110a
    public LocalDate getMiddleLocalDate() {
        return this.f109733a.m159479t();
    }

    @Override // sz.InterfaceC40110a
    public LocalDate getPagerInitialDate() {
        return this.f109733a.m159480u();
    }

    @Override // sz.InterfaceC40110a
    public LocalDate getPivotDate() {
        return this.f109733a.m159481v();
    }

    @Override // sz.InterfaceC40110a
    public int getPivotDistanceFromTop() {
        return this.f109733a.m159482w();
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f109733a.m159460A(motionEvent);
    }

    public CalendarView2(Context context, BaseCalendar baseCalendar, LocalDate localDate, CalendarType calendarType) {
        super(context);
        this.f109736d = -1;
        setWillNotDraw(false);
        setNumColumns(7);
        C39154a c39154a = new C39154a(baseCalendar, localDate, calendarType);
        this.f109733a = c39154a;
        this.f109734b = c39154a.m159466g();
        this.f109735c = this.f109733a.m159474o();
        float fM159468i = this.f109733a.m159468i() / 5.0f;
        float f11 = (4.0f * fM159468i) / 5.0f;
        if (this.f109733a.m159477r() == 6) {
            int i11 = (int) ((fM159468i - f11) / 2.0f);
            setPadding(0, i11, 0, i11);
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < this.f109735c.size(); i12++) {
            arrayList.add(this.f109734b.mo79707a(context));
        }
        C38030a c38030a = new C38030a(arrayList);
        this.f109737e = c38030a;
        setAdapter((ListAdapter) c38030a);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m116755e(canvas, this.f109733a.m159467h());
    }

    @Override // android.widget.AbsListView, android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f109733a.m159462C();
    }
}
