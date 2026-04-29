package p867pz;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.necer.calendar.BaseCalendar;
import com.necer.enumeration.CalendarType;
import com.necer.utils.C29100c;
import java.util.ArrayList;
import java.util.List;
import org.joda.time.LocalDate;
import p935rz.AbstractC39952a;
import p935rz.InterfaceC39953b;
import p935rz.InterfaceC39955d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pz.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C39154a {

    /* renamed from: a */
    public int f142366a;

    /* renamed from: b */
    public LocalDate f142367b;

    /* renamed from: c */
    public BaseCalendar f142368c;

    /* renamed from: d */
    public CalendarType f142369d;

    /* renamed from: e */
    public Rect f142370e;

    /* renamed from: f */
    public List<LocalDate> f142371f;

    /* renamed from: g */
    public List<LocalDate> f142372g;

    /* renamed from: h */
    public List<RectF> f142373h;

    /* renamed from: i */
    public GestureDetector f142374i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pz.a$a */
    public class a extends GestureDetector.SimpleOnGestureListener {
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) throws Resources.NotFoundException {
            for (int i11 = 0; i11 < C39154a.this.f142373h.size(); i11++) {
                if (((RectF) C39154a.this.f142373h.get(i11)).contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    C39154a.this.m159463d((LocalDate) C39154a.this.f142372g.get(i11));
                    return true;
                }
            }
            return true;
        }

        public a() {
        }
    }

    /* renamed from: C */
    public void m159462C() {
        for (int i11 = 0; i11 < this.f142366a; i11++) {
            for (int i12 = 0; i12 < 7; i12++) {
                m159461B(this.f142373h.get((i11 * 7) + i12), i11, i12);
            }
        }
    }

    /* renamed from: A */
    public boolean m159460A(MotionEvent motionEvent) {
        return this.f142374i.onTouchEvent(motionEvent);
    }

    /* renamed from: B */
    public final RectF m159461B(RectF rectF, int i11, int i12) {
        float measuredWidth = this.f142368c.getMeasuredWidth();
        float measuredHeight = this.f142368c.getMeasuredHeight();
        int i13 = this.f142366a;
        if (i13 == 5 || i13 == 1) {
            float f11 = measuredHeight / i13;
            float f12 = (i12 * measuredWidth) / 7.0f;
            float f13 = i11 * f11;
            rectF.set(f12, f13, (measuredWidth / 7.0f) + f12, f11 + f13);
            return rectF;
        }
        float f14 = measuredHeight / 5.0f;
        float f15 = (4.0f * f14) / 5.0f;
        float f16 = (i12 * measuredWidth) / 7.0f;
        float f17 = i11 * f15;
        float f18 = (f14 - f15) / 2.0f;
        rectF.set(f16, f17 + f18, (measuredWidth / 7.0f) + f16, f17 + f15 + f18);
        return rectF;
    }

    /* renamed from: d */
    public final void m159463d(LocalDate localDate) throws Resources.NotFoundException {
        CalendarType calendarType = this.f142369d;
        CalendarType calendarType2 = CalendarType.MONTH;
        if (calendarType == calendarType2 && C29100c.m116734k(localDate, this.f142367b)) {
            this.f142368c.m116665G(localDate);
        } else if (this.f142369d == calendarType2 && C29100c.m116735l(localDate, this.f142367b)) {
            this.f142368c.m116666H(localDate);
        } else {
            this.f142368c.m116664F(localDate);
        }
    }

    /* renamed from: e */
    public List<LocalDate> m159464e() {
        return this.f142371f;
    }

    /* renamed from: f */
    public Rect m159465f() {
        return this.f142370e;
    }

    /* renamed from: g */
    public AbstractC39952a m159466g() {
        return this.f142368c.getCalendarAdapter();
    }

    /* renamed from: h */
    public InterfaceC39953b m159467h() {
        return this.f142368c.getCalendarBackground();
    }

    /* renamed from: i */
    public int m159468i() {
        return this.f142368c.getMeasuredHeight();
    }

    /* renamed from: j */
    public InterfaceC39955d m159469j() {
        return this.f142368c.getCalendarPainter();
    }

    /* renamed from: k */
    public CalendarType m159470k() {
        return this.f142369d;
    }

    /* renamed from: l */
    public LocalDate m159471l() {
        return this.f142369d == CalendarType.MONTH ? new LocalDate(this.f142367b.getYear(), this.f142367b.getMonthOfYear(), 1) : this.f142372g.get(0);
    }

    /* renamed from: m */
    public List<LocalDate> m159472m() {
        return this.f142372g;
    }

    /* renamed from: n */
    public List<LocalDate> m159473n() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.f142372g.size(); i11++) {
            LocalDate localDate = this.f142372g.get(i11);
            List<LocalDate> list = this.f142371f;
            if (list != null && list.contains(localDate)) {
                arrayList.add(localDate);
            }
        }
        return arrayList;
    }

    /* renamed from: o */
    public List<LocalDate> m159474o() {
        return this.f142372g;
    }

    /* renamed from: p */
    public int m159475p(LocalDate localDate) {
        return (this.f142366a == 5 ? this.f142368c.getMeasuredHeight() / 5 : ((this.f142368c.getMeasuredHeight() / 5) * 4) / 5) * (this.f142372g.indexOf(localDate) / 7);
    }

    /* renamed from: q */
    public int m159476q() {
        return (this.f142368c.getMeasuredHeight() * 4) / 5;
    }

    /* renamed from: r */
    public int m159477r() {
        return this.f142366a;
    }

    /* renamed from: s */
    public final List<RectF> m159478s() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.f142372g.size(); i11++) {
            arrayList.add(new RectF());
        }
        return arrayList;
    }

    /* renamed from: t */
    public LocalDate m159479t() {
        List<LocalDate> list = this.f142372g;
        return list.get((list.size() / 2) + 1);
    }

    /* renamed from: u */
    public LocalDate m159480u() {
        return this.f142367b;
    }

    /* renamed from: v */
    public LocalDate m159481v() {
        LocalDate localDate = new LocalDate();
        return m159473n().size() != 0 ? m159473n().get(0) : this.f142372g.contains(localDate) ? localDate : this.f142372g.get(0);
    }

    /* renamed from: x */
    public RectF m159483x(int i11, int i12) {
        return m159461B(this.f142373h.get((i11 * 7) + i12), i11, i12);
    }

    /* renamed from: y */
    public boolean m159484y(LocalDate localDate) {
        return this.f142368c.m116662D(localDate);
    }

    /* renamed from: z */
    public boolean m159485z(LocalDate localDate) {
        return this.f142369d == CalendarType.MONTH ? C29100c.m116733j(localDate, this.f142367b) : this.f142372g.contains(localDate);
    }

    public C39154a(BaseCalendar baseCalendar, LocalDate localDate, CalendarType calendarType) {
        List<LocalDate> listM116731h;
        this.f142368c = baseCalendar;
        this.f142369d = calendarType;
        this.f142367b = localDate;
        if (calendarType == CalendarType.MONTH) {
            listM116731h = C29100c.m116729f(localDate, baseCalendar.getFirstDayOfWeek(), this.f142368c.m116661C());
        } else {
            listM116731h = C29100c.m116731h(localDate, baseCalendar.getFirstDayOfWeek());
        }
        this.f142372g = listM116731h;
        this.f142366a = listM116731h.size() / 7;
        this.f142373h = m159478s();
        this.f142371f = this.f142368c.getTotalCheckedDateList();
        this.f142370e = new Rect(0, 0, baseCalendar.getMeasuredWidth(), baseCalendar.getMeasuredHeight());
        this.f142374i = new GestureDetector(baseCalendar.getContext(), new a());
    }

    /* renamed from: w */
    public int m159482w() {
        return m159475p(m159481v());
    }
}
