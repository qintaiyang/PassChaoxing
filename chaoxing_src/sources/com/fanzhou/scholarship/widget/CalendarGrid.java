package com.fanzhou.scholarship.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.lang.reflect.Array;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CalendarGrid extends View {

    /* renamed from: s */
    public static final int f99866s = 0;

    /* renamed from: t */
    public static final int f99867t = 1;

    /* renamed from: u */
    public static final int f99868u = -1;

    /* renamed from: a */
    public C26046c f99869a;

    /* renamed from: b */
    public Bitmap f99870b;

    /* renamed from: c */
    public Bitmap f99871c;

    /* renamed from: d */
    public Bitmap f99872d;

    /* renamed from: e */
    public Drawable f99873e;

    /* renamed from: f */
    public Drawable f99874f;

    /* renamed from: g */
    public int f99875g;

    /* renamed from: h */
    public int f99876h;

    /* renamed from: i */
    public int f99877i;

    /* renamed from: j */
    public int f99878j;

    /* renamed from: k */
    public int f99879k;

    /* renamed from: l */
    public int f99880l;

    /* renamed from: m */
    public C26045b f99881m;

    /* renamed from: n */
    public C26045b f99882n;

    /* renamed from: o */
    public C26045b[][] f99883o;

    /* renamed from: p */
    public boolean f99884p;

    /* renamed from: q */
    public InterfaceC26028d f99885q;

    /* renamed from: r */
    public int f99886r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.CalendarGrid$a */
    public class C26025a extends C26045b {
        public C26025a(int year, int month, int dayOfMon, Rect rect, float s11) {
            super(year, month, dayOfMon, rect, s11);
            m106427j(-16738616);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.CalendarGrid$b */
    public class C26026b extends C26045b {
        public C26026b(int year, int month, int dayOfMon, Rect rect, float s11) {
            super(year, month, dayOfMon, rect, s11);
            m106427j(-7829368);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.CalendarGrid$c */
    public class C26027c extends C26045b {
        public C26027c(int year, int month, int dayOfMon, Rect rect, float s11) {
            super(year, month, dayOfMon, rect, s11);
            m106427j(-3355444);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.CalendarGrid$d */
    public interface InterfaceC26028d {
        /* renamed from: e2 */
        void mo106024e2(C26045b cell);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.CalendarGrid$e */
    public class C26029e extends C26045b {
        public C26029e(int year, int month, int dayOfMon, Rect rect, float s11) {
            super(year, month, dayOfMon, rect, s11);
            m106427j(-572719104);
        }
    }

    public CalendarGrid(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public boolean m106274b(int day) {
        return day == 1;
    }

    public CalendarGrid(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: e */
    public void m106277e() throws Resources.NotFoundException {
        if (this.f99869a == null) {
            return;
        }
        m106275c();
        C26030f[][] c26030fArr = (C26030f[][]) Array.newInstance((Class<?>) C26030f.class, 6, 7);
        for (int i11 = 0; i11 < c26030fArr.length; i11++) {
            int[] digitsForRow = this.f99869a.getDigitsForRow(i11);
            for (int i12 = 0; i12 < digitsForRow.length; i12++) {
                if (this.f99869a.isWithinCurrentMonth(i11, i12)) {
                    c26030fArr[i11][i12] = new C26030f(digitsForRow[i12], 0);
                } else if (i11 == 0) {
                    c26030fArr[i11][i12] = new C26030f(this, digitsForRow[i12]);
                } else {
                    c26030fArr[i11][i12] = new C26030f(digitsForRow[i12], 1);
                }
            }
        }
        Rect rect = new Rect(getPaddingLeft(), getPaddingTop(), getPaddingLeft() + this.f99876h, getPaddingTop() + this.f99875g);
        for (int i13 = 0; i13 < this.f99883o.length; i13++) {
            for (int i14 = 0; i14 < this.f99883o[i13].length; i14++) {
                m106279g(c26030fArr, rect, i13, i14);
                rect.offset(this.f99876h, 0);
            }
            rect.offset(getPaddingLeft(), this.f99875g);
            rect.left = getPaddingLeft();
            rect.right = getPaddingLeft() + this.f99876h;
        }
    }

    /* renamed from: f */
    public void m106278f(C26030f[][] tmp, Rect Bound, int week, int day) {
        int i11 = tmp[week][day].f99892b;
        if (i11 != 0) {
            if (i11 == -1) {
                this.f99883o[week][day] = new C26026b(this.f99869a.getYear(), this.f99869a.getMonth() - 1, tmp[week][day].f99891a, new Rect(Bound), this.f99879k);
                return;
            } else {
                this.f99883o[week][day] = new C26027c(this.f99869a.getYear(), this.f99869a.getMonth() + 1, tmp[week][day].f99891a, new Rect(Bound), this.f99879k);
                return;
            }
        }
        if (day == 0 || day == 6) {
            this.f99883o[week][day] = new C26029e(this.f99869a.getYear(), this.f99869a.getMonth(), tmp[week][day].f99891a, new Rect(Bound), this.f99879k);
        } else {
            this.f99883o[week][day] = new C26045b(this.f99869a.getYear(), this.f99869a.getMonth(), tmp[week][day].f99891a, new Rect(Bound), this.f99879k);
        }
    }

    /* renamed from: g */
    public void m106279g(C26030f[][] tmp, Rect Bound, int week, int day) {
        C26030f c26030f = tmp[week][day];
        int i11 = c26030f.f99892b;
        if (i11 == 0) {
            if (this.f99869a.m106433b(c26030f.f99891a)) {
                this.f99883o[week][day] = new C26025a(this.f99869a.getYear(), this.f99869a.getMonth(), tmp[week][day].f99891a, new Rect(Bound), this.f99879k);
                return;
            } else {
                this.f99883o[week][day] = new C26026b(this.f99869a.getYear(), this.f99869a.getMonth(), tmp[week][day].f99891a, new Rect(Bound), this.f99879k);
                return;
            }
        }
        if (i11 == -1) {
            this.f99883o[week][day] = new C26026b(this.f99869a.getYear(), this.f99869a.getMonth() - 1, tmp[week][day].f99891a, new Rect(Bound), this.f99879k);
        } else {
            this.f99883o[week][day] = new C26027c(this.f99869a.getYear(), this.f99869a.getMonth() + 1, tmp[week][day].f99891a, new Rect(Bound), this.f99879k);
        }
    }

    public int getMonth() {
        return this.f99869a.getMonth();
    }

    public int getRowsInThisMonth() {
        C26046c c26046c = this.f99869a;
        return c26046c.getRowOf(c26046c.getNumberOfDaysInMonth()) + 1;
    }

    public int getYear() {
        return this.f99869a.getYear();
    }

    public C26046c getmHelper() {
        return this.f99869a;
    }

    /* renamed from: h */
    public final boolean m106280h(C26045b day) {
        C26045b c26045b = this.f99882n;
        return c26045b != null && c26045b.m106423f() == day.m106423f() && this.f99882n.m106422e() == day.m106422e() && this.f99882n.m106421d() == day.m106421d();
    }

    /* renamed from: i */
    public boolean m106281i() {
        return this.f99884p;
    }

    /* renamed from: j */
    public boolean m106282j(int day) {
        return this.f99869a.getNumberOfDaysInMonth() == day;
    }

    /* renamed from: k */
    public boolean m106283k() throws Resources.NotFoundException {
        if (!this.f99869a.m106434c()) {
            return false;
        }
        m106277e();
        invalidate();
        return true;
    }

    /* renamed from: l */
    public boolean m106284l() throws Resources.NotFoundException {
        if (!this.f99869a.m106435d()) {
            return false;
        }
        m106277e();
        invalidate();
        return true;
    }

    /* renamed from: m */
    public int m106285m() {
        return this.f99869a.m106436e();
    }

    /* renamed from: n */
    public int m106286n() {
        return this.f99869a.m106437f();
    }

    /* renamed from: o */
    public int m106287o() {
        return this.f99869a.m106438g();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) throws Resources.NotFoundException {
        if (this.f99883o != null && event.getAction() == 1) {
            for (C26045b[] c26045bArr : this.f99883o) {
                for (C26045b c26045b : c26045bArr) {
                    if (c26045b.m106424g((int) event.getX(), (int) event.getY()) && c26045b.m106422e() == this.f99869a.getMonth() && this.f99869a.m106433b(c26045b.m106421d())) {
                        InterfaceC26028d interfaceC26028d = this.f99885q;
                        if (interfaceC26028d != null) {
                            interfaceC26028d.mo106024e2(c26045b);
                        }
                        this.f99882n = c26045b;
                        m106289q(c26045b.m106422e());
                    }
                }
            }
        }
        return super.onTouchEvent(event);
    }

    /* renamed from: p */
    public int m106288p() {
        return this.f99869a.m106439h();
    }

    /* renamed from: q */
    public void m106289q(int setMonth) throws Resources.NotFoundException {
        this.f99886r = setMonth;
        m106277e();
        invalidate();
    }

    public void setOnCellTouchListener(InterfaceC26028d onCellTouchListener) {
        this.f99885q = onCellTouchListener;
    }

    public void setThisMonthOnly(boolean thisMonthOnly) {
        this.f99884p = thisMonthOnly;
    }

    public void setmHelper(C26046c mHelper) {
        this.f99869a = mHelper;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.widget.CalendarGrid$f */
    public class C26030f {

        /* renamed from: a */
        public int f99891a;

        /* renamed from: b */
        public int f99892b;

        public C26030f(int d11, int b11) {
            this.f99891a = d11;
            this.f99892b = b11;
        }

        public C26030f(final CalendarGrid this$0, int d11) {
            this(d11, -1);
        }
    }

    public CalendarGrid(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f99881m = null;
        this.f99882n = null;
        this.f99884p = true;
        this.f99885q = null;
        m106276d();
    }

    /* renamed from: a */
    public Bitmap m106273a(Resources res, int id2, int width, int height) {
        Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(res, id2);
        if (width == 0) {
            width = bitmapDecodeResource.getWidth();
        }
        if (height == 0) {
            height = bitmapDecodeResource.getHeight();
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, width, height, false);
        if (bitmapCreateScaledBitmap != bitmapDecodeResource) {
            bitmapDecodeResource.recycle();
        }
        return bitmapCreateScaledBitmap;
    }

    /* renamed from: c */
    public void m106275c() throws Resources.NotFoundException {
        Resources resources = getResources();
        this.f99878j = this.f99876h * 7;
        this.f99877i = this.f99875g * getRowsInThisMonth();
        this.f99871c = m106273a(resources, C25727R.drawable.calendar_frame_top, this.f99878j, 0);
        this.f99872d = m106273a(resources, C25727R.drawable.calendar_frame_left, 0, this.f99877i);
        Drawable drawable = resources.getDrawable(C25727R.drawable.calendar_grid_background);
        this.f99874f = drawable;
        drawable.setBounds(getPaddingLeft(), getPaddingTop(), getPaddingLeft() + this.f99878j, getPaddingTop() + this.f99877i);
        this.f99883o = (C26045b[][]) Array.newInstance((Class<?>) C26045b.class, getRowsInThisMonth(), 7);
    }

    /* renamed from: d */
    public void m106276d() {
        Resources resources = getResources();
        this.f99875g = (int) resources.getDimension(C25727R.dimen.cell_height);
        this.f99876h = (int) resources.getDimension(C25727R.dimen.cell_width);
        this.f99879k = (int) resources.getDimension(C25727R.dimen.cell_text_size_normal);
        this.f99880l = (int) resources.getDimension(C25727R.dimen.cell_text_size_selected);
        this.f99870b = m106273a(resources, C25727R.drawable.cell_frame, this.f99876h, this.f99875g);
        this.f99873e = resources.getDrawable(C25727R.drawable.cell_selected_background);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f99869a != null) {
            this.f99874f.draw(canvas);
            canvas.drawBitmap(this.f99871c, getPaddingLeft(), getPaddingTop(), (Paint) null);
            canvas.drawBitmap(this.f99872d, getPaddingLeft(), getPaddingTop(), (Paint) null);
            for (C26045b[] c26045bArr : this.f99883o) {
                for (C26045b c26045b : c26045bArr) {
                    if (m106280h(c26045b)) {
                        this.f99873e.setBounds(c26045b.m106419b());
                        this.f99873e.draw(canvas);
                        c26045b.m106429l(c26045b.m106420c() | 16777215);
                    } else {
                        c26045b.m106429l(c26045b.m106420c());
                    }
                    canvas.drawBitmap(this.f99870b, c26045b.m106419b().left, c26045b.m106419b().top, (Paint) null);
                    if (c26045b.m106422e() == this.f99886r) {
                        c26045b.m106418a(canvas);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) throws Resources.NotFoundException {
        m106277e();
        super.onLayout(changed, left, top2, right, bottom);
    }
}
