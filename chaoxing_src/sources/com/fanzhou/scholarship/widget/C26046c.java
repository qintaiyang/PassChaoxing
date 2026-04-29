package com.fanzhou.scholarship.widget;

import android.util.MonthDisplayHelper;
import com.fanzhou.scholarship.widget.C26044a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.scholarship.widget.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26046c extends MonthDisplayHelper {

    /* renamed from: a */
    public C26044a f100052a;

    public C26046c(int year, int month) {
        super(year, month);
    }

    public C26046c(int year, int month, int weekStartDay) {
        super(year, month, weekStartDay);
    }

    /* renamed from: a */
    public C26044a m106432a() {
        return this.f100052a;
    }

    /* renamed from: b */
    public boolean m106433b(int day) {
        return this.f100052a.m106390h(day);
    }

    /* renamed from: c */
    public boolean m106434c() {
        if (this.f100052a.m106404v().m106412f() < 0) {
            C26044a.c cVarM106392j = this.f100052a.m106392j();
            if (cVarM106392j == null) {
                return false;
            }
            cVarM106392j.m106407a();
        }
        nextMonth();
        return true;
    }

    /* renamed from: d */
    public boolean m106435d() {
        if (this.f100052a.m106404v().m106413g() < 0) {
            C26044a.c cVarM106397o = this.f100052a.m106397o();
            if (cVarM106397o == null) {
                return false;
            }
            cVarM106397o.m106411e();
        }
        previousMonth();
        return true;
    }

    /* renamed from: e */
    public int m106436e() {
        return this.f100052a.m106404v().m106414h();
    }

    /* renamed from: f */
    public int m106437f() {
        return this.f100052a.m106398p();
    }

    /* renamed from: g */
    public int m106438g() {
        return this.f100052a.m106404v().m106415i();
    }

    /* renamed from: h */
    public int m106439h() {
        return this.f100052a.m106399q();
    }

    /* renamed from: i */
    public void m106440i(C26044a calendarData) {
        this.f100052a = calendarData;
    }
}
