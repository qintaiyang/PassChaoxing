package com.chaoxing.mobile.office.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.office.calendarview.CalendarModel;
import com.chaoxing.mobile.office.calendarview.CalendarPunchView;
import com.chaoxing.mobile.util.C22766f;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import p888qk.C39298f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public abstract class BaseCalendarView extends View {

    /* renamed from: j */
    public static final String f73509j = "BaseCalendarView";

    /* renamed from: k */
    public static final float f73510k = 7.0f;

    /* renamed from: a */
    public int f73511a;

    /* renamed from: b */
    public int f73512b;

    /* renamed from: c */
    public int f73513c;

    /* renamed from: d */
    public int f73514d;

    /* renamed from: e */
    public float f73515e;

    /* renamed from: f */
    public final List<CalendarModel> f73516f;

    /* renamed from: g */
    public MODEL f73517g;

    /* renamed from: h */
    public final GestureDetector f73518h;

    /* renamed from: i */
    public CalendarPunchView.InterfaceC19990b f73519i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MODEL {
        MONTH,
        WEEK
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.calendarview.BaseCalendarView$a */
    public class C19988a extends GestureDetector.SimpleOnGestureListener {
        public C19988a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            if (BaseCalendarView.this.getTag() != null) {
                ((CalendarModel) BaseCalendarView.this.getTag()).setPress(false);
                BaseCalendarView.this.setTag(null);
            }
            float x11 = e11.getX() / (BaseCalendarView.this.getWidth() / 7.0f);
            if (x11 >= 7.0f) {
                x11 = 6.0f;
            }
            int y11 = (int) ((((int) (((int) e11.getY()) / (BaseCalendarView.this.getHeight() / BaseCalendarView.this.f73515e))) * 7.0f) + x11);
            if (y11 >= 0 && y11 < BaseCalendarView.this.f73516f.size()) {
                CalendarModel calendarModel = BaseCalendarView.this.f73516f.get(y11);
                calendarModel.setPress(true);
                BaseCalendarView.this.setTag(calendarModel);
                BaseCalendarView.this.postInvalidate();
            }
            return super.onDown(e11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e11) {
            Object tag = BaseCalendarView.this.getTag();
            if (tag != null) {
                CalendarModel calendarModel = (CalendarModel) tag;
                calendarModel.setPress(false);
                BaseCalendarView.this.postInvalidate();
                int year = calendarModel.getYear();
                int month = calendarModel.getMonth();
                int day = calendarModel.getDay();
                if (!C39298f.m159932V(year, month, day) && BaseCalendarView.this.f73519i != null) {
                    BaseCalendarView.this.f73519i.mo78236M0(year, month, day, BaseCalendarView.this.f73511a, true, calendarModel.isBefore());
                }
                BaseCalendarView.this.setTag(null);
            }
            return super.onSingleTapUp(e11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            if (Math.abs(distanceY) > 10.0f && BaseCalendarView.this.getTag() != null) {
                CalendarModel calendarModel = (CalendarModel) BaseCalendarView.this.getTag();
                calendarModel.setPress(false);
                float x11 = e12.getX() / (BaseCalendarView.this.getWidth() / 7.0f);
                if (x11 >= 7.0f) {
                    x11 = 6.0f;
                }
                int y11 = (int) ((((int) (((int) e12.getY()) / (BaseCalendarView.this.getHeight() / BaseCalendarView.this.f73515e))) * 7.0f) + x11);
                if (y11 > 0 && y11 < BaseCalendarView.this.f73516f.size() && calendarModel != BaseCalendarView.this.f73516f.get(y11)) {
                    BaseCalendarView.this.setTag(null);
                    BaseCalendarView.this.postInvalidate();
                }
            }
            return super.onScroll(e12, e22, distanceX, distanceY);
        }
    }

    /* renamed from: g */
    public abstract void mo79036g(Canvas canvas, CalendarModel calendarModel, int width, int height, int cx2, int cy2);

    /* renamed from: h */
    public abstract void mo79037h(Canvas canvas, CalendarModel calendarModel, int x11, int y11, int itemWidth, int itemHeight);

    /* renamed from: i */
    public abstract void mo79038i(Canvas canvas, CalendarModel calendarModel, int left, int top2, int cx2, int cy2);

    /* renamed from: e */
    public void m79034e(MODEL model) {
        this.f73517g = model;
        postInvalidate();
    }

    /* renamed from: f */
    public final void m79035f(int mYear, int mMonth) {
        int i11;
        int iM159972x;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18 = mMonth;
        Calendar calendarM159959l = C39298f.m159959l();
        calendarM159959l.set(1, mYear);
        int i19 = i18 - 1;
        calendarM159959l.set(2, i19);
        this.f73511a = calendarM159959l.getActualMaximum(5);
        Calendar calendar = Calendar.getInstance();
        calendar.set(mYear, i19, 1);
        int i21 = calendar.get(7) - 1;
        int iM159972x2 = C39298f.m159972x(mYear, mMonth);
        calendar.set(mYear, i19, iM159972x2);
        if (i18 == 1) {
            i14 = mYear - 1;
            int i22 = i18 + 1;
            i11 = mYear;
            iM159972x = i21 == 0 ? 0 : C39298f.m159972x(i14, 12);
            i12 = i22;
            i13 = 12;
        } else if (i18 == 12) {
            i11 = mYear + 1;
            i13 = i19;
            iM159972x = i21 == 0 ? 0 : C39298f.m159972x(mYear, i19);
            i12 = 1;
            i14 = mYear;
        } else {
            int i23 = i18 + 1;
            i11 = mYear;
            iM159972x = i21 == 0 ? 0 : C39298f.m159972x(mYear, i19);
            i12 = i23;
            i13 = i19;
            i14 = i11;
        }
        this.f73516f.clear();
        int iM159927Q = C39298f.m159927Q();
        int iM159971w = C39298f.m159971w();
        int iM159963o = C39298f.m159963o();
        int i24 = 0;
        int i25 = 1;
        while (i24 < this.f73515e * 7.0f) {
            CalendarModel calendarModel = new CalendarModel();
            if (i24 < i21) {
                i15 = (iM159972x - i21) + i24 + 1;
                calendarModel.setCurMonth(false);
                i16 = i14;
                i18 = i13;
            } else if (i24 >= iM159972x2 + i21) {
                calendarModel.setCurMonth(false);
                int i26 = i25;
                i25++;
                i15 = i26;
                i16 = i11;
                i18 = i12;
            } else {
                i15 = (i24 - i21) + 1;
                calendarModel.setCurMonth(true);
                i16 = mYear;
            }
            calendarModel.setYear(i16);
            calendarModel.setMonth(i18);
            calendarModel.setDay(i15);
            C39298f.m159952h0(calendarModel);
            if (i16 == iM159927Q && i18 == iM159971w && i15 == iM159963o) {
                i17 = i11;
                calendarModel.setToady(true);
            } else {
                i17 = i11;
            }
            if (i16 == this.f73513c && i18 == this.f73514d && i15 == this.f73512b) {
                calendarModel.setSelect(true);
            }
            this.f73516f.add(calendarModel);
            i24++;
            i18 = mMonth;
            i11 = i17;
        }
    }

    public List<CalendarModel> getModelList() {
        return this.f73516f;
    }

    public int getMonth() {
        List<CalendarModel> list = this.f73516f;
        return list.get(list.size() / 2).getMonth();
    }

    public int getYear() {
        List<CalendarModel> list = this.f73516f;
        return list.get(list.size() / 2).getYear();
    }

    /* renamed from: j */
    public final void m79039j(int mYear, int mMonth, int mDay) {
        this.f73513c = mYear;
        this.f73514d = mMonth;
        this.f73512b = mDay;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f73516f.isEmpty()) {
            return;
        }
        int width = (int) (getWidth() / 7.0f);
        this.f73515e = MODEL.MONTH == this.f73517g ? 6.0f : 1.0f;
        int height = (int) (getHeight() / this.f73515e);
        int i11 = 0;
        int i12 = 0;
        while (i12 < this.f73515e) {
            int i13 = i11;
            for (int i14 = 0; i14 < 7.0f; i14++) {
                if (i13 >= this.f73515e * 7.0f) {
                    return;
                }
                CalendarModel calendarModel = this.f73516f.get(i13);
                int i15 = i14 * width;
                int i16 = i12 * height;
                int i17 = i15 + (width / 2);
                int i18 = i16 + (height / 2);
                mo79036g(canvas, calendarModel, width, height, i17, i18);
                int i19 = width;
                int i21 = height;
                mo79038i(canvas, calendarModel, i15, i16, i17, i18);
                if (calendarModel.isSchemes()) {
                    mo79037h(canvas, calendarModel, i15, i16, i19, i21);
                    width = i19;
                    height = i21;
                } else {
                    width = i19;
                    height = i21;
                }
                i13++;
            }
            i12++;
            i11 = i13;
        }
    }

    public void setOnCalendarChangeListener(CalendarPunchView.InterfaceC19990b listener) {
        this.f73519i = listener;
    }

    public void setSchemeList(List<CalendarModel.SchemeModel> schemeList) {
        try {
            if (C22766f.m91330a(this.f73516f) || C22766f.m91330a(schemeList)) {
                return;
            }
            for (CalendarModel.SchemeModel schemeModel : schemeList) {
                for (CalendarModel calendarModel : this.f73516f) {
                    if (schemeModel.getKey().startsWith(calendarModel.getKey())) {
                        calendarModel.setSchemeModel(schemeModel);
                    }
                }
            }
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f73509j, (String) null, e11);
        }
    }

    public BaseCalendarView(Context context, MODEL model) {
        super(context);
        this.f73511a = 0;
        this.f73515e = 6.0f;
        this.f73516f = new ArrayList();
        this.f73518h = new GestureDetector(getContext(), new C19988a());
        this.f73517g = model;
    }

    /* renamed from: d */
    public final void m79033d(int mYear, int mMonth, List<CalendarModel.SchemeModel> schemeList) {
        m79035f(mYear, mMonth);
        setSchemeList(schemeList);
        postInvalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent e11) {
        if (e11.getPointerCount() > 1) {
            return false;
        }
        this.f73518h.onTouchEvent(e11);
        return true;
    }
}
