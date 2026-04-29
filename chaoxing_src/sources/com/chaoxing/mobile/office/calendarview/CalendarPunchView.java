package com.chaoxing.mobile.office.calendarview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.calendarview.BaseCalendarView;
import com.chaoxing.mobile.office.calendarview.C19992a;
import com.chaoxing.mobile.office.calendarview.CalendarModel;
import com.chaoxing.mobile.office.calendarview.CalendarPunchView;
import com.chaoxing.mobile.util.C22766f;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Calendar;
import java.util.List;
import p888qk.C39298f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class CalendarPunchView extends RecyclerView {

    /* renamed from: t */
    public static final String f73521t = "CalendarPunchView";

    /* renamed from: u */
    public static final int f73522u = 2015;

    /* renamed from: v */
    public static final int f73523v = 2095;

    /* renamed from: a */
    public final C19992a f73524a;

    /* renamed from: b */
    public int f73525b;

    /* renamed from: c */
    public int f73526c;

    /* renamed from: d */
    public int f73527d;

    /* renamed from: e */
    public int f73528e;

    /* renamed from: f */
    public int f73529f;

    /* renamed from: g */
    public int f73530g;

    /* renamed from: h */
    public int f73531h;

    /* renamed from: i */
    public float f73532i;

    /* renamed from: j */
    public int f73533j;

    /* renamed from: k */
    public int f73534k;

    /* renamed from: l */
    public CalendarAdapter f73535l;

    /* renamed from: m */
    public Paint f73536m;

    /* renamed from: n */
    public Paint f73537n;

    /* renamed from: o */
    public Paint f73538o;

    /* renamed from: p */
    public CharSequence[] f73539p;

    /* renamed from: q */
    public final Handler f73540q;

    /* renamed from: r */
    public BaseCalendarView.MODEL f73541r;

    /* renamed from: s */
    public InterfaceC19990b f73542s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class CalendarAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* renamed from: a */
        public List<CalendarModel.SchemeModel> f73543a;

        public CalendarAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (CalendarPunchView.this.getTag() != null) {
                return ((Integer) CalendarPunchView.this.getTag()).intValue();
            }
            if (CalendarPunchView.this.f73529f < CalendarPunchView.this.f73528e || CalendarPunchView.this.f73530g < 1 || CalendarPunchView.this.f73531h > 12) {
                return 1;
            }
            int i11 = (((CalendarPunchView.this.f73529f - CalendarPunchView.this.f73528e) - 1) * 12) + (13 - CalendarPunchView.this.f73530g) + CalendarPunchView.this.f73531h;
            CalendarPunchView.this.setTag(Integer.valueOf(i11));
            return i11;
        }

        /* renamed from: n */
        public void m79063n(List<CalendarModel.SchemeModel> schemeList) {
            this.f73543a = schemeList;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            C19993b c19993b = new C19993b(CalendarPunchView.this.getContext().getApplicationContext(), CalendarPunchView.this.f73541r);
            if (CalendarPunchView.this.f73542s != null) {
                c19993b.setOnCalendarChangeListener(CalendarPunchView.this.f73542s);
            }
            c19993b.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            return new C19991c(c19993b);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            C19993b c19993b = (C19993b) holder.itemView;
            c19993b.m79039j(CalendarPunchView.this.f73525b, CalendarPunchView.this.f73526c, CalendarPunchView.this.f73527d);
            int i11 = 12;
            int i12 = (CalendarPunchView.this.f73530g + position) / 12;
            int i13 = (position + CalendarPunchView.this.f73530g) % 12;
            int i14 = CalendarPunchView.this.f73528e + i12;
            if (i13 == 0) {
                i14--;
            } else {
                i11 = i13;
            }
            c19993b.m79033d(i14, i11, this.f73543a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.calendarview.CalendarPunchView$b */
    public interface InterfaceC19990b {
        /* renamed from: M0 */
        void mo78236M0(int year, int month, int day, int maxDay, boolean isClick, boolean isClickBefore);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.calendarview.CalendarPunchView$c */
    public static final class C19991c extends RecyclerView.ViewHolder {
        public C19991c(View itemView) {
            super(itemView);
        }
    }

    public CalendarPunchView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CalendarPunchView(@NonNull Context context, @Nullable AttributeSet attrs) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attrs);
        this.f73524a = new C19992a(getContext().getApplicationContext(), 0, false);
        this.f73525b = C39298f.m159927Q();
        this.f73526c = C39298f.m159971w();
        this.f73527d = C39298f.m159963o();
        this.f73528e = f73522u;
        this.f73529f = f73523v;
        this.f73530g = 1;
        this.f73531h = 12;
        this.f73532i = TypedValue.applyDimension(2, 16.0f, getResources().getDisplayMetrics());
        this.f73533j = -16777216;
        this.f73534k = -1;
        this.f73540q = new Handler(Looper.getMainLooper());
        this.f73541r = BaseCalendarView.MODEL.MONTH;
        float dimension = getResources().getDisplayMetrics().density * 30.0f;
        TypedArray typedArray = 0;
        try {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C8207R.styleable.CalendarPunchView);
                try {
                    this.f73527d = typedArrayObtainStyledAttributes.getInt(C8207R.styleable.CalendarPunchView_cl_select_day, this.f73527d);
                    this.f73528e = typedArrayObtainStyledAttributes.getInt(C8207R.styleable.CalendarPunchView_cl_min_year, this.f73528e);
                    int i11 = typedArrayObtainStyledAttributes.getInt(C8207R.styleable.CalendarPunchView_cl_max_year, this.f73529f);
                    this.f73529f = i11;
                    if (this.f73528e <= 2015) {
                        this.f73528e = f73522u;
                    }
                    if (i11 >= 2095) {
                        this.f73529f = f73523v;
                    }
                    this.f73530g = typedArrayObtainStyledAttributes.getInt(C8207R.styleable.CalendarPunchView_cl_min_year_month, this.f73530g);
                    this.f73531h = typedArrayObtainStyledAttributes.getInt(C8207R.styleable.CalendarPunchView_cl_max_year_month, this.f73531h);
                    dimension = typedArrayObtainStyledAttributes.getDimension(C8207R.styleable.CalendarPunchView_cl_week_height, dimension);
                    this.f73533j = typedArrayObtainStyledAttributes.getColor(C8207R.styleable.CalendarPunchView_cl_week_text_color, this.f73533j);
                    this.f73532i = typedArrayObtainStyledAttributes.getDimension(C8207R.styleable.CalendarPunchView_cl_week_text_size, this.f73532i);
                    this.f73534k = typedArrayObtainStyledAttributes.getColor(C8207R.styleable.CalendarPunchView_cl_week_bg_color, this.f73534k);
                    this.f73539p = typedArrayObtainStyledAttributes.getTextArray(C8207R.styleable.CalendarPunchView_cl_weekday_labels);
                } catch (Exception e11) {
                    e = e11;
                    C6335d.m22919d().mo22908e(f73521t, (String) null, e);
                    if (typedArrayObtainStyledAttributes != null) {
                        typedArrayObtainStyledAttributes.recycle();
                    }
                    setPadding(getLeft(), (int) (getTop() + dimension), getRight(), getBottom());
                    m79056q();
                    m79053p();
                }
            } catch (Throwable th2) {
                th = th2;
                typedArray = context;
                if (typedArray != 0) {
                    typedArray.recycle();
                }
                throw th;
            }
        } catch (Exception e12) {
            e = e12;
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th3) {
            th = th3;
            if (typedArray != 0) {
            }
            throw th;
        }
        typedArrayObtainStyledAttributes.recycle();
        setPadding(getLeft(), (int) (getTop() + dimension), getRight(), getBottom());
        m79056q();
        m79053p();
    }

    /* renamed from: p */
    private void m79053p() {
        this.f73524a.setStackFromEnd(true);
        setLayoutManager(this.f73524a);
        setHasFixedSize(true);
        setItemViewCacheSize(0);
        CalendarAdapter calendarAdapter = new CalendarAdapter();
        this.f73535l = calendarAdapter;
        setAdapter(calendarAdapter);
        this.f73524a.m79064n(new C19992a.a() { // from class: qk.c
            @Override // com.chaoxing.mobile.office.calendarview.C19992a.a
            /* renamed from: a */
            public final void mo79065a(BaseCalendarView baseCalendarView, int i11, int i12, boolean z11, boolean z12) {
                CalendarPunchView.m79042c(this.f142905a, baseCalendarView, i11, i12, z11, z12);
            }
        });
    }

    public long getSelectDate() {
        return C39298f.m159962n(this.f73525b, this.f73526c, this.f73527d);
    }

    /* renamed from: n */
    public final Paint m79054n(int color, float textSize) {
        Paint paint = new Paint(1);
        paint.setColor(color);
        paint.setTextSize(textSize);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setFakeBoldText(false);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        return paint;
    }

    /* renamed from: o */
    public final void m79055o(Canvas canvas) {
        float f11 = (this.f73536m.getFontMetrics().bottom - this.f73536m.getFontMetrics().top) / 3.0f;
        int width = getWidth() / 7;
        float paddingTop = getPaddingTop() / 2.0f;
        CharSequence[] charSequenceArr = this.f73539p;
        if (charSequenceArr == null || charSequenceArr.length != 7) {
            return;
        }
        for (int i11 = 0; i11 < 7; i11++) {
            canvas.drawText((String) this.f73539p[i11], (width * i11) + (width / 2.0f), paddingTop + f11, this.f73536m);
        }
    }

    /* renamed from: q */
    public final void m79056q() {
        this.f73536m = m79054n(this.f73533j, this.f73532i);
        this.f73538o = m79054n(this.f73534k, this.f73532i);
        this.f73537n = m79054n(-1, this.f73532i);
    }

    /* renamed from: r */
    public void m79057r(int year, @IntRange(from = 1, m970to = 12) int month, int day) {
        int i11;
        int i12 = this.f73529f;
        int i13 = this.f73528e;
        if (i12 < i13 || (i11 = this.f73530g) < 1 || this.f73531h > 12) {
            throw new RuntimeException("初始化参数错误");
        }
        this.f73527d = day;
        this.f73525b = year;
        this.f73526c = month;
        this.f73524a.scrollToPositionWithOffset(year == i13 ? month - 1 : month + (((year - i13) * 12) - i11), 0);
        if (isComputingLayout()) {
            this.f73540q.post(new Runnable() { // from class: qk.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f142907a.f73535l.notifyDataSetChanged();
                }
            });
        } else {
            this.f73535l.notifyDataSetChanged();
        }
    }

    /* renamed from: s */
    public void m79058s(int year, @IntRange(from = 1, m970to = 12) int month, int day, List<CalendarModel.SchemeModel> schemeList) {
        int i11;
        int i12 = this.f73529f;
        int i13 = this.f73528e;
        if (i12 < i13 || (i11 = this.f73530g) < 1 || this.f73531h > 12) {
            throw new RuntimeException("初始化参数错误");
        }
        this.f73527d = day;
        this.f73525b = year;
        this.f73526c = month;
        this.f73524a.scrollToPositionWithOffset(year == i13 ? month - 1 : month + (((year - i13) * 12) - i11), 0);
        this.f73535l.m79063n(schemeList);
        if (isComputingLayout()) {
            this.f73540q.post(new Runnable() { // from class: qk.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f142906a.f73535l.notifyDataSetChanged();
                }
            });
        } else {
            this.f73535l.notifyDataSetChanged();
        }
    }

    public void setModel(BaseCalendarView.MODEL model) {
        this.f73541r = model;
    }

    public void setOnCalendarChangeListener(InterfaceC19990b listener) {
        this.f73542s = listener;
    }

    /* renamed from: t */
    public void m79059t(int year, @IntRange(from = 1, m970to = 12) int month, List<CalendarModel.SchemeModel> schemeList) {
        int i11;
        int i12 = this.f73529f;
        int i13 = this.f73528e;
        if (i12 < i13 || (i11 = this.f73530g) < 1 || this.f73531h > 12) {
            throw new RuntimeException("初始化参数错误");
        }
        this.f73524a.scrollToPositionWithOffset(year == i13 ? month - 1 : month + (((year - i13) * 12) - i11), 0);
        this.f73535l.m79063n(schemeList);
        if (isComputingLayout()) {
            this.f73540q.post(new Runnable() { // from class: qk.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f142904a.f73535l.notifyDataSetChanged();
                }
            });
        } else {
            this.f73535l.notifyDataSetChanged();
        }
    }

    /* renamed from: u */
    public void m79060u(List<CalendarModel.SchemeModel> schemeList) {
        try {
            int iFindFirstVisibleItemPosition = this.f73524a.findFirstVisibleItemPosition();
            if (iFindFirstVisibleItemPosition < 0) {
                return;
            }
            View viewFindViewByPosition = this.f73524a.findViewByPosition(iFindFirstVisibleItemPosition);
            if (viewFindViewByPosition instanceof BaseCalendarView) {
                BaseCalendarView baseCalendarView = (BaseCalendarView) viewFindViewByPosition;
                List<CalendarModel> modelList = baseCalendarView.getModelList();
                if (C22766f.m91330a(modelList)) {
                    return;
                }
                if (!C22766f.m91330a(schemeList)) {
                    for (CalendarModel.SchemeModel schemeModel : schemeList) {
                        for (CalendarModel calendarModel : modelList) {
                            if (schemeModel.getKey().startsWith(calendarModel.getKey())) {
                                calendarModel.setSchemeModel(schemeModel);
                            }
                        }
                    }
                }
                baseCalendarView.postInvalidate();
            }
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f73521t, (String) null, e11);
        }
    }

    /* renamed from: v */
    public void m79061v(int mMinYear, @IntRange(from = 1, m970to = 12) int mMinYearMonth, int mMaxYear, @IntRange(from = 1, m970to = 12) int mMaxYearMonth) {
        this.f73528e = mMinYear;
        this.f73529f = mMaxYear;
        this.f73530g = mMinYearMonth;
        this.f73531h = mMaxYearMonth;
    }

    /* renamed from: c */
    public static /* synthetic */ void m79042c(CalendarPunchView calendarPunchView, BaseCalendarView baseCalendarView, int i11, int i12, boolean z11, boolean z12) {
        calendarPunchView.getClass();
        List<CalendarModel> modelList = baseCalendarView.getModelList();
        if (modelList != null && modelList.size() != 0) {
            int year = baseCalendarView.getYear();
            int month = baseCalendarView.getMonth();
            Calendar calendarM159959l = C39298f.m159959l();
            calendarM159959l.set(1, year);
            calendarM159959l.set(2, month - 1);
            int actualMaximum = calendarM159959l.getActualMaximum(5);
            calendarPunchView.f73535l.m79063n(null);
            calendarPunchView.f73542s.mo78236M0(year, month, 1, actualMaximum, false, false);
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int direction) {
        return super.canScrollHorizontally(direction);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        if (ev2.getY() <= getPaddingTop()) {
            return false;
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getPaddingTop(), this.f73538o);
        m79055o(canvas);
        canvas.drawRect(0.0f, getPaddingTop(), getWidth(), getHeight(), this.f73537n);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void scrollTo(int year, @IntRange(from = 1, m970to = 12) int month) {
        int i11;
        if (getAdapter() != null) {
            int i12 = this.f73529f;
            int i13 = this.f73528e;
            if (i12 >= i13 && (i11 = this.f73530g) >= 1 && this.f73531h <= 12) {
                if (year == i13) {
                    smoothScrollToPosition(month - 1);
                    return;
                } else {
                    smoothScrollToPosition((((year - i13) * 12) - i11) + month);
                    return;
                }
            }
        }
        throw new RuntimeException("初始化参数错误");
    }

    public void setDate(long dateTime) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(dateTime);
        m79057r(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
    }

    /* renamed from: w */
    public void m79062w() {
        m79057r(C39298f.m159927Q(), C39298f.m159971w(), C39298f.m159963o());
    }
}
