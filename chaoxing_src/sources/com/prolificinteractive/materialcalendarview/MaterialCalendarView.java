package com.prolificinteractive.materialcalendarview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ArrayRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.threeten.p836bp.DayOfWeek;
import org.threeten.p836bp.LocalDate;
import org.threeten.p836bp.temporal.WeekFields;
import p1139yz.C41788a;
import p1139yz.C41793f;
import p1139yz.InterfaceC41792e;
import p1139yz.InterfaceC41794g;
import p1139yz.InterfaceC41795h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MaterialCalendarView extends ViewGroup {

    /* renamed from: C */
    public static final int f113223C = -10;

    /* renamed from: D */
    public static final int f113224D = 0;

    /* renamed from: E */
    public static final int f113225E = 1;

    /* renamed from: F */
    public static final int f113226F = 2;

    /* renamed from: G */
    public static final int f113227G = 3;

    /* renamed from: H */
    public static final int f113228H = 0;

    /* renamed from: I */
    public static final int f113229I = 1;

    /* renamed from: J */
    public static final int f113230J = 2;

    /* renamed from: K */
    public static final int f113231K = 4;

    /* renamed from: L */
    public static final int f113232L = 4;

    /* renamed from: M */
    public static final int f113233M = 7;

    /* renamed from: N */
    public static final int f113234N = 0;

    /* renamed from: O */
    public static final int f113235O = 1;

    /* renamed from: P */
    public static final int f113236P = 44;

    /* renamed from: Q */
    public static final int f113237Q = 7;

    /* renamed from: R */
    public static final int f113238R = 6;

    /* renamed from: S */
    public static final int f113239S = 1;

    /* renamed from: A */
    public boolean f113240A;

    /* renamed from: B */
    public C29885h f113241B;

    /* renamed from: a */
    public final C29906s f113242a;

    /* renamed from: b */
    public final TextView f113243b;

    /* renamed from: c */
    public final ImageView f113244c;

    /* renamed from: d */
    public final ImageView f113245d;

    /* renamed from: e */
    public final C29891c f113246e;

    /* renamed from: f */
    public AbstractC29892d<?> f113247f;

    /* renamed from: g */
    public CalendarDay f113248g;

    /* renamed from: h */
    public LinearLayout f113249h;

    /* renamed from: i */
    public CalendarMode f113250i;

    /* renamed from: j */
    public boolean f113251j;

    /* renamed from: k */
    public final ArrayList<InterfaceC29896h> f113252k;

    /* renamed from: l */
    public final View.OnClickListener f113253l;

    /* renamed from: m */
    public final ViewPager.OnPageChangeListener f113254m;

    /* renamed from: n */
    public CalendarDay f113255n;

    /* renamed from: o */
    public CalendarDay f113256o;

    /* renamed from: p */
    public InterfaceC29903o f113257p;

    /* renamed from: q */
    public InterfaceC29902n f113258q;

    /* renamed from: r */
    public InterfaceC29904p f113259r;

    /* renamed from: s */
    public InterfaceC29905q f113260s;

    /* renamed from: t */
    public CharSequence f113261t;

    /* renamed from: u */
    public int f113262u;

    /* renamed from: v */
    public int f113263v;

    /* renamed from: w */
    public int f113264w;

    /* renamed from: x */
    public int f113265x;

    /* renamed from: y */
    public boolean f113266y;

    /* renamed from: z */
    public DayOfWeek f113267z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C29877a();
        boolean allowClickDaysOutsideCurrentMonth;
        boolean cacheCurrentPosition;
        CalendarDay currentMonth;
        boolean dynamicHeightEnabled;
        CalendarDay maxDate;
        CalendarDay minDate;
        List<CalendarDay> selectedDates;
        int selectionMode;
        int showOtherDates;
        boolean topbarVisible;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.prolificinteractive.materialcalendarview.MaterialCalendarView$SavedState$a */
        public class C29877a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, ViewOnClickListenerC29878a viewOnClickListenerC29878a) {
            this(parcel);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.showOtherDates = 4;
            this.allowClickDaysOutsideCurrentMonth = true;
            this.minDate = null;
            this.maxDate = null;
            this.selectedDates = new ArrayList();
            this.topbarVisible = true;
            this.selectionMode = 1;
            this.dynamicHeightEnabled = false;
            this.currentMonth = null;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.showOtherDates);
            parcel.writeByte(this.allowClickDaysOutsideCurrentMonth ? (byte) 1 : (byte) 0);
            parcel.writeParcelable(this.minDate, 0);
            parcel.writeParcelable(this.maxDate, 0);
            parcel.writeTypedList(this.selectedDates);
            parcel.writeInt(this.topbarVisible ? 1 : 0);
            parcel.writeInt(this.selectionMode);
            parcel.writeInt(this.dynamicHeightEnabled ? 1 : 0);
            parcel.writeParcelable(this.currentMonth, 0);
            parcel.writeByte(this.cacheCurrentPosition ? (byte) 1 : (byte) 0);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.showOtherDates = 4;
            this.allowClickDaysOutsideCurrentMonth = true;
            this.minDate = null;
            this.maxDate = null;
            this.selectedDates = new ArrayList();
            this.topbarVisible = true;
            this.selectionMode = 1;
            this.dynamicHeightEnabled = false;
            this.currentMonth = null;
            this.showOtherDates = parcel.readInt();
            this.allowClickDaysOutsideCurrentMonth = parcel.readByte() != 0;
            ClassLoader classLoader = CalendarDay.class.getClassLoader();
            this.minDate = (CalendarDay) parcel.readParcelable(classLoader);
            this.maxDate = (CalendarDay) parcel.readParcelable(classLoader);
            parcel.readTypedList(this.selectedDates, CalendarDay.CREATOR);
            this.topbarVisible = parcel.readInt() == 1;
            this.selectionMode = parcel.readInt();
            this.dynamicHeightEnabled = parcel.readInt() == 1;
            this.currentMonth = (CalendarDay) parcel.readParcelable(classLoader);
            this.cacheCurrentPosition = parcel.readByte() != 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.prolificinteractive.materialcalendarview.MaterialCalendarView$a */
    public class ViewOnClickListenerC29878a implements View.OnClickListener {
        public ViewOnClickListenerC29878a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (view == MaterialCalendarView.this.f113245d) {
                MaterialCalendarView.this.f113246e.setCurrentItem(MaterialCalendarView.this.f113246e.getCurrentItem() + 1, true);
            } else if (view == MaterialCalendarView.this.f113244c) {
                MaterialCalendarView.this.f113246e.setCurrentItem(MaterialCalendarView.this.f113246e.getCurrentItem() - 1, true);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.prolificinteractive.materialcalendarview.MaterialCalendarView$b */
    public class C29879b implements ViewPager.OnPageChangeListener {
        public C29879b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i11) {
            MaterialCalendarView.this.f113242a.m121005k(MaterialCalendarView.this.f113248g);
            MaterialCalendarView materialCalendarView = MaterialCalendarView.this;
            materialCalendarView.f113248g = materialCalendarView.f113247f.mo120912h(i11);
            MaterialCalendarView.this.m120861W();
            MaterialCalendarView materialCalendarView2 = MaterialCalendarView.this;
            materialCalendarView2.m120871t(materialCalendarView2.f113248g);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i11, float f11, int i12) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.prolificinteractive.materialcalendarview.MaterialCalendarView$c */
    public class C29880c implements ViewPager.PageTransformer {
        public C29880c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.PageTransformer
        public void transformPage(View view, float f11) {
            view.setAlpha((float) Math.sqrt(1.0f - Math.abs(f11)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.prolificinteractive.materialcalendarview.MaterialCalendarView$e */
    public static class C29882e extends ViewGroup.MarginLayoutParams {
        public C29882e(int i11) {
            super(-1, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.prolificinteractive.materialcalendarview.MaterialCalendarView$f */
    public @interface InterfaceC29883f {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    @SuppressLint({"UniqueConstants"})
    /* renamed from: com.prolificinteractive.materialcalendarview.MaterialCalendarView$g */
    public @interface InterfaceC29884g {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.prolificinteractive.materialcalendarview.MaterialCalendarView$h */
    public class C29885h {

        /* renamed from: a */
        public final CalendarMode f113272a;

        /* renamed from: b */
        public final DayOfWeek f113273b;

        /* renamed from: c */
        public final CalendarDay f113274c;

        /* renamed from: d */
        public final CalendarDay f113275d;

        /* renamed from: e */
        public final boolean f113276e;

        /* renamed from: f */
        public final boolean f113277f;

        public /* synthetic */ C29885h(MaterialCalendarView materialCalendarView, C29886i c29886i, ViewOnClickListenerC29878a viewOnClickListenerC29878a) {
            this(c29886i);
        }

        public C29885h(C29886i c29886i) {
            this.f113272a = c29886i.f113279a;
            this.f113273b = c29886i.f113280b;
            this.f113274c = c29886i.f113282d;
            this.f113275d = c29886i.f113283e;
            this.f113276e = c29886i.f113281c;
            this.f113277f = c29886i.f113284f;
        }

        /* renamed from: g */
        public C29886i m120884g() {
            return new C29886i(MaterialCalendarView.this, this, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.prolificinteractive.materialcalendarview.MaterialCalendarView$i */
    public class C29886i {

        /* renamed from: a */
        public CalendarMode f113279a;

        /* renamed from: b */
        public DayOfWeek f113280b;

        /* renamed from: c */
        public boolean f113281c;

        /* renamed from: d */
        public CalendarDay f113282d;

        /* renamed from: e */
        public CalendarDay f113283e;

        /* renamed from: f */
        public boolean f113284f;

        public /* synthetic */ C29886i(MaterialCalendarView materialCalendarView, C29885h c29885h, ViewOnClickListenerC29878a viewOnClickListenerC29878a) {
            this(c29885h);
        }

        public C29886i() {
            this.f113281c = false;
            this.f113282d = null;
            this.f113283e = null;
            this.f113279a = CalendarMode.MONTHS;
            this.f113280b = LocalDate.now().with(WeekFields.m158370of(Locale.getDefault()).dayOfWeek(), 1L).getDayOfWeek();
        }

        /* renamed from: g */
        public void m120891g() throws Resources.NotFoundException {
            MaterialCalendarView materialCalendarView = MaterialCalendarView.this;
            materialCalendarView.m120869r(new C29885h(materialCalendarView, this, null));
        }

        /* renamed from: h */
        public C29886i m120892h(boolean z11) {
            this.f113281c = z11;
            return this;
        }

        /* renamed from: i */
        public C29886i m120893i(CalendarMode calendarMode) {
            this.f113279a = calendarMode;
            return this;
        }

        /* renamed from: j */
        public C29886i m120894j(DayOfWeek dayOfWeek) {
            this.f113280b = dayOfWeek;
            return this;
        }

        /* renamed from: k */
        public C29886i m120895k(@Nullable CalendarDay calendarDay) {
            this.f113283e = calendarDay;
            return this;
        }

        /* renamed from: m */
        public C29886i m120897m(@Nullable CalendarDay calendarDay) {
            this.f113282d = calendarDay;
            return this;
        }

        /* renamed from: o */
        public C29886i m120899o(boolean z11) {
            this.f113284f = z11;
            return this;
        }

        /* renamed from: l */
        public C29886i m120896l(@Nullable LocalDate localDate) {
            m120895k(CalendarDay.from(localDate));
            return this;
        }

        /* renamed from: n */
        public C29886i m120898n(@Nullable LocalDate localDate) {
            m120897m(CalendarDay.from(localDate));
            return this;
        }

        public C29886i(C29885h c29885h) {
            this.f113281c = false;
            this.f113282d = null;
            this.f113283e = null;
            this.f113279a = c29885h.f113272a;
            this.f113280b = c29885h.f113273b;
            this.f113282d = c29885h.f113274c;
            this.f113283e = c29885h.f113275d;
            this.f113281c = c29885h.f113276e;
            this.f113284f = c29885h.f113277f;
        }
    }

    public MaterialCalendarView(Context context) {
        this(context, null);
    }

    /* renamed from: T */
    public static boolean m120828T(int i11) {
        return (i11 & 1) != 0;
    }

    /* renamed from: K */
    public void m120852K(CalendarDay calendarDay) {
        m120870s(calendarDay, false);
    }

    public void setCurrentDate(@Nullable LocalDate localDate) throws Resources.NotFoundException {
        setCurrentDate(CalendarDay.from(localDate));
    }

    public void setSelectedDate(@Nullable LocalDate localDate) {
        setSelectedDate(CalendarDay.from(localDate));
    }

    public void setTitleMonths(CharSequence[] charSequenceArr) {
        setTitleFormatter(new C41793f(charSequenceArr));
    }

    public void setWeekDayLabels(CharSequence[] charSequenceArr) {
        setWeekDayFormatter(new C41788a(charSequenceArr));
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* renamed from: v */
    public final int m120873v(int i11) {
        return (int) TypedValue.applyDimension(1, i11, getResources().getDisplayMetrics());
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.prolificinteractive.materialcalendarview.MaterialCalendarView$d */
    public static /* synthetic */ class C29881d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f113271a;

        static {
            int[] iArr = new int[CalendarMode.values().length];
            f113271a = iArr;
            try {
                iArr[CalendarMode.MONTHS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113271a[CalendarMode.WEEKS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public MaterialCalendarView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f113252k = new ArrayList<>();
        ViewOnClickListenerC29878a viewOnClickListenerC29878a = new ViewOnClickListenerC29878a();
        this.f113253l = viewOnClickListenerC29878a;
        C29879b c29879b = new C29879b();
        this.f113254m = c29879b;
        this.f113255n = null;
        this.f113256o = null;
        this.f113262u = 0;
        this.f113263v = -10;
        this.f113264w = -10;
        this.f113265x = 1;
        this.f113266y = true;
        setClipToPadding(false);
        setClipChildren(false);
        View viewInflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(C29887R.layout.mc_calendar_view, (ViewGroup) null, false);
        this.f113249h = (LinearLayout) viewInflate.findViewById(C29887R.id.header);
        ImageView imageView = (ImageView) viewInflate.findViewById(C29887R.id.previous);
        this.f113244c = imageView;
        TextView textView = (TextView) viewInflate.findViewById(C29887R.id.month_name);
        this.f113243b = textView;
        ImageView imageView2 = (ImageView) viewInflate.findViewById(C29887R.id.next);
        this.f113245d = imageView2;
        C29891c c29891c = new C29891c(getContext());
        this.f113246e = c29891c;
        imageView.setOnClickListener(viewOnClickListenerC29878a);
        imageView2.setOnClickListener(viewOnClickListenerC29878a);
        C29906s c29906s = new C29906s(textView);
        this.f113242a = c29906s;
        c29891c.setOnPageChangeListener(c29879b);
        c29891c.setPageTransformer(false, new C29880c());
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C29887R.styleable.MaterialCalendarView, 0, 0);
        try {
            try {
                int integer = typedArrayObtainStyledAttributes.getInteger(C29887R.styleable.MaterialCalendarView_mcv_calendarMode, 0);
                int integer2 = typedArrayObtainStyledAttributes.getInteger(C29887R.styleable.MaterialCalendarView_mcv_firstDayOfWeek, -1);
                c29906s.m121004j(typedArrayObtainStyledAttributes.getInteger(C29887R.styleable.MaterialCalendarView_mcv_titleAnimationOrientation, 0));
                if (integer2 < 1 || integer2 > 7) {
                    this.f113267z = WeekFields.m158370of(Locale.getDefault()).getFirstDayOfWeek();
                } else {
                    this.f113267z = DayOfWeek.m158320of(integer2);
                }
                this.f113240A = typedArrayObtainStyledAttributes.getBoolean(C29887R.styleable.MaterialCalendarView_mcv_showWeekDays, true);
                m120848G().m120894j(this.f113267z).m120893i(CalendarMode.values()[integer]).m120899o(this.f113240A).m120891g();
                setSelectionMode(typedArrayObtainStyledAttributes.getInteger(C29887R.styleable.MaterialCalendarView_mcv_selectionMode, 1));
                int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(C29887R.styleable.MaterialCalendarView_mcv_tileSize, -10);
                if (layoutDimension > -10) {
                    setTileSize(layoutDimension);
                }
                int layoutDimension2 = typedArrayObtainStyledAttributes.getLayoutDimension(C29887R.styleable.MaterialCalendarView_mcv_tileWidth, -10);
                if (layoutDimension2 > -10) {
                    setTileWidth(layoutDimension2);
                }
                int layoutDimension3 = typedArrayObtainStyledAttributes.getLayoutDimension(C29887R.styleable.MaterialCalendarView_mcv_tileHeight, -10);
                if (layoutDimension3 > -10) {
                    setTileHeight(layoutDimension3);
                }
                setLeftArrow(typedArrayObtainStyledAttributes.getResourceId(C29887R.styleable.MaterialCalendarView_mcv_leftArrow, C29887R.drawable.mcv_action_previous));
                setRightArrow(typedArrayObtainStyledAttributes.getResourceId(C29887R.styleable.MaterialCalendarView_mcv_rightArrow, C29887R.drawable.mcv_action_next));
                setSelectionColor(typedArrayObtainStyledAttributes.getColor(C29887R.styleable.MaterialCalendarView_mcv_selectionColor, m120841z(context)));
                CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(C29887R.styleable.MaterialCalendarView_mcv_weekDayLabels);
                if (textArray != null) {
                    setWeekDayFormatter(new C41788a(textArray));
                }
                CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(C29887R.styleable.MaterialCalendarView_mcv_monthLabels);
                if (textArray2 != null) {
                    setTitleFormatter(new C41793f(textArray2));
                }
                setHeaderTextAppearance(typedArrayObtainStyledAttributes.getResourceId(C29887R.styleable.MaterialCalendarView_mcv_headerTextAppearance, C29887R.style.TextAppearance_MaterialCalendarWidget_Header));
                setWeekDayTextAppearance(typedArrayObtainStyledAttributes.getResourceId(C29887R.styleable.MaterialCalendarView_mcv_weekDayTextAppearance, C29887R.style.TextAppearance_MaterialCalendarWidget_WeekDay));
                setDateTextAppearance(typedArrayObtainStyledAttributes.getResourceId(C29887R.styleable.MaterialCalendarView_mcv_dateTextAppearance, C29887R.style.TextAppearance_MaterialCalendarWidget_Date));
                setShowOtherDates(typedArrayObtainStyledAttributes.getInteger(C29887R.styleable.MaterialCalendarView_mcv_showOtherDates, 4));
                setAllowClickDaysOutsideCurrentMonth(typedArrayObtainStyledAttributes.getBoolean(C29887R.styleable.MaterialCalendarView_mcv_allowClickDaysOutsideCurrentMonth, true));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            typedArrayObtainStyledAttributes.recycle();
            m120859R();
            CalendarDay calendarDay = CalendarDay.today();
            this.f113248g = calendarDay;
            setCurrentDate(calendarDay);
            if (isInEditMode()) {
                removeView(this.f113246e);
                C29901m c29901m = new C29901m(this, this.f113248g, getFirstDayOfWeek(), true);
                c29901m.m120955s(getSelectionColor());
                c29901m.m120948l(this.f113247f.m120934f());
                c29901m.m120959w(this.f113247f.m120935l());
                c29901m.m120957u(getShowOtherDates());
                addView(c29901m, new C29882e(this.f113250i.visibleWeeksCount + 1));
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* renamed from: S */
    public static boolean m120827S(int i11) {
        return (i11 & 4) != 0;
    }

    /* renamed from: U */
    public static boolean m120829U(int i11) {
        return (i11 & 2) != 0;
    }

    private int getWeekCountBasedOnMode() {
        AbstractC29892d<?> abstractC29892d;
        C29891c c29891c;
        CalendarMode calendarMode = this.f113250i;
        int i11 = calendarMode.visibleWeeksCount;
        if (calendarMode.equals(CalendarMode.MONTHS) && this.f113251j && (abstractC29892d = this.f113247f) != null && (c29891c = this.f113246e) != null) {
            LocalDate date = abstractC29892d.mo120912h(c29891c.getCurrentItem()).getDate();
            i11 = date.withDayOfMonth(date.lengthOfMonth()).get(WeekFields.m158371of(this.f113267z, 1).weekOfMonth());
        }
        return this.f113240A ? i11 + 1 : i11;
    }

    /* renamed from: z */
    public static int m120841z(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.R.attr.colorAccent, typedValue, true);
        return typedValue.data;
    }

    /* renamed from: C */
    public void m120844C() {
        this.f113247f.mo120917n();
    }

    /* renamed from: D */
    public boolean m120845D() {
        return this.f113251j;
    }

    /* renamed from: E */
    public boolean m120846E() {
        return this.f113246e.m120931q();
    }

    /* renamed from: F */
    public boolean m120847F() {
        return this.f113240A;
    }

    /* renamed from: G */
    public C29886i m120848G() {
        return new C29886i();
    }

    /* renamed from: H */
    public void m120849H(@NonNull CalendarDay calendarDay, boolean z11) {
        int i11 = this.f113265x;
        if (i11 == 2) {
            this.f113247f.mo120922t(calendarDay, z11);
            m120870s(calendarDay, z11);
            return;
        }
        if (i11 != 3) {
            this.f113247f.mo120908c();
            this.f113247f.mo120922t(calendarDay, true);
            m120870s(calendarDay, true);
            return;
        }
        List<CalendarDay> listMo120914j = this.f113247f.mo120914j();
        if (listMo120914j.size() == 0) {
            this.f113247f.mo120922t(calendarDay, z11);
            m120870s(calendarDay, z11);
            return;
        }
        if (listMo120914j.size() != 1) {
            this.f113247f.mo120908c();
            this.f113247f.mo120922t(calendarDay, z11);
            m120870s(calendarDay, z11);
            return;
        }
        CalendarDay calendarDay2 = listMo120914j.get(0);
        if (calendarDay2.equals(calendarDay)) {
            this.f113247f.mo120922t(calendarDay, z11);
            m120870s(calendarDay, z11);
        } else if (calendarDay2.isAfter(calendarDay)) {
            this.f113247f.mo120921s(calendarDay, calendarDay2);
            m120872u(this.f113247f.mo120914j());
        } else {
            this.f113247f.mo120921s(calendarDay2, calendarDay);
            m120872u(this.f113247f.mo120914j());
        }
    }

    /* renamed from: J */
    public void m120851J(C29895g c29895g) {
        InterfaceC29902n interfaceC29902n = this.f113258q;
        if (interfaceC29902n != null) {
            interfaceC29902n.m120993a(this, c29895g.m120967g());
        }
    }

    /* renamed from: L */
    public void m120853L(InterfaceC29896h interfaceC29896h) {
        this.f113252k.remove(interfaceC29896h);
        this.f113247f.mo120926x(this.f113252k);
    }

    /* renamed from: M */
    public void m120854M() {
        this.f113252k.clear();
        this.f113247f.mo120926x(this.f113252k);
    }

    /* renamed from: N */
    public void m120855N(CalendarDay calendarDay, CalendarDay calendarDay2) {
        if (calendarDay == null || calendarDay2 == null) {
            return;
        }
        if (calendarDay.isAfter(calendarDay2)) {
            this.f113247f.mo120921s(calendarDay2, calendarDay);
            m120872u(this.f113247f.mo120914j());
        } else {
            this.f113247f.mo120921s(calendarDay, calendarDay2);
            m120872u(this.f113247f.mo120914j());
        }
    }

    /* renamed from: O */
    public void m120856O(@Nullable CalendarDay calendarDay, boolean z11) throws Resources.NotFoundException {
        if (calendarDay == null) {
            return;
        }
        this.f113246e.setCurrentItem(this.f113247f.mo120911g(calendarDay), z11);
        m120861W();
    }

    /* renamed from: P */
    public void m120857P(@Nullable CalendarDay calendarDay, boolean z11) {
        if (calendarDay == null) {
            return;
        }
        this.f113247f.mo120922t(calendarDay, z11);
    }

    /* renamed from: Q */
    public final void m120858Q(CalendarDay calendarDay, CalendarDay calendarDay2) throws Resources.NotFoundException {
        CalendarDay calendarDay3 = this.f113248g;
        this.f113247f.mo120927y(calendarDay, calendarDay2);
        this.f113248g = calendarDay3;
        if (calendarDay != null) {
            if (!calendarDay.isAfter(calendarDay3)) {
                calendarDay = this.f113248g;
            }
            this.f113248g = calendarDay;
        }
        this.f113246e.setCurrentItem(this.f113247f.mo120911g(calendarDay3), false);
        m120861W();
    }

    /* renamed from: R */
    public final void m120859R() throws Resources.NotFoundException {
        addView(this.f113249h);
        this.f113246e.setId(C29887R.id.mcv_pager);
        this.f113246e.setOffscreenPageLimit(1);
        addView(this.f113246e, new C29882e(this.f113240A ? this.f113250i.visibleWeeksCount + 1 : this.f113250i.visibleWeeksCount));
    }

    /* renamed from: V */
    public C29885h m120860V() {
        return this.f113241B;
    }

    /* renamed from: W */
    public final void m120861W() {
        this.f113242a.m121000f(this.f113248g);
        m120840w(this.f113244c, m120866n());
        m120840w(this.f113245d, m120867o());
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C29882e;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C29882e(1);
    }

    public CharSequence getCalendarContentDescription() {
        CharSequence charSequence = this.f113261t;
        return charSequence != null ? charSequence : getContext().getString(C29887R.string.calendar);
    }

    public CalendarMode getCalendarMode() {
        return this.f113250i;
    }

    public CalendarDay getCurrentDate() {
        return this.f113247f.mo120912h(this.f113246e.getCurrentItem());
    }

    public DayOfWeek getFirstDayOfWeek() {
        return this.f113267z;
    }

    public Drawable getLeftArrow() {
        return this.f113244c.getDrawable();
    }

    public CalendarDay getMaximumDate() {
        return this.f113256o;
    }

    public CalendarDay getMinimumDate() {
        return this.f113255n;
    }

    public Drawable getRightArrow() {
        return this.f113245d.getDrawable();
    }

    @Nullable
    public CalendarDay getSelectedDate() {
        List<CalendarDay> listMo120914j = this.f113247f.mo120914j();
        if (listMo120914j.isEmpty()) {
            return null;
        }
        return listMo120914j.get(listMo120914j.size() - 1);
    }

    @NonNull
    public List<CalendarDay> getSelectedDates() {
        return this.f113247f.mo120914j();
    }

    public int getSelectionColor() {
        return this.f113262u;
    }

    public int getSelectionMode() {
        return this.f113265x;
    }

    public int getShowOtherDates() {
        return this.f113247f.mo120915k();
    }

    public int getTileHeight() {
        return this.f113263v;
    }

    @Deprecated
    public int getTileSize() {
        return Math.max(this.f113263v, this.f113264w);
    }

    public int getTileWidth() {
        return this.f113264w;
    }

    public int getTitleAnimationOrientation() {
        return this.f113242a.m121003i();
    }

    public boolean getTopbarVisible() {
        return this.f113249h.getVisibility() == 0;
    }

    /* renamed from: j */
    public void m120862j(InterfaceC29896h interfaceC29896h) {
        if (interfaceC29896h == null) {
            return;
        }
        this.f113252k.add(interfaceC29896h);
        this.f113247f.mo120926x(this.f113252k);
    }

    /* renamed from: k */
    public void m120863k(Collection<? extends InterfaceC29896h> collection) {
        if (collection == null) {
            return;
        }
        this.f113252k.addAll(collection);
        this.f113247f.mo120926x(this.f113252k);
    }

    /* renamed from: m */
    public boolean m120865m() {
        return this.f113266y;
    }

    /* renamed from: n */
    public boolean m120866n() {
        return this.f113246e.getCurrentItem() > 0;
    }

    /* renamed from: o */
    public boolean m120867o() {
        return this.f113246e.getCurrentItem() < this.f113247f.getCount() - 1;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        m120860V().m120884g().m120897m(savedState.minDate).m120895k(savedState.maxDate).m120892h(savedState.cacheCurrentPosition).m120891g();
        setShowOtherDates(savedState.showOtherDates);
        setAllowClickDaysOutsideCurrentMonth(savedState.allowClickDaysOutsideCurrentMonth);
        m120868q();
        Iterator<CalendarDay> it = savedState.selectedDates.iterator();
        while (it.hasNext()) {
            m120857P(it.next(), true);
        }
        setTopbarVisible(savedState.topbarVisible);
        setSelectionMode(savedState.selectionMode);
        setDynamicHeightEnabled(savedState.dynamicHeightEnabled);
        setCurrentDate(savedState.currentMonth);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.showOtherDates = getShowOtherDates();
        savedState.allowClickDaysOutsideCurrentMonth = m120865m();
        savedState.minDate = getMinimumDate();
        savedState.maxDate = getMaximumDate();
        savedState.selectedDates = getSelectedDates();
        savedState.selectionMode = getSelectionMode();
        savedState.topbarVisible = getTopbarVisible();
        savedState.dynamicHeightEnabled = this.f113251j;
        savedState.currentMonth = this.f113248g;
        savedState.cacheCurrentPosition = this.f113241B.f113276e;
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f113246e.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0077  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m120869r(C29885h c29885h) throws Resources.NotFoundException {
        CalendarDay calendarDayMo120912h;
        AbstractC29892d<?> c29900l;
        if (this.f113247f == null || !c29885h.f113276e) {
            calendarDayMo120912h = null;
        } else {
            calendarDayMo120912h = this.f113247f.mo120912h(this.f113246e.getCurrentItem());
            if (this.f113250i != c29885h.f113272a) {
                CalendarDay selectedDate = getSelectedDate();
                CalendarMode calendarMode = this.f113250i;
                if (calendarMode == CalendarMode.MONTHS && selectedDate != null) {
                    CalendarDay calendarDayFrom = CalendarDay.from(calendarDayMo120912h.getDate().plusDays(1L));
                    if (selectedDate.equals(calendarDayMo120912h) || (selectedDate.isAfter(calendarDayMo120912h) && selectedDate.isBefore(calendarDayFrom))) {
                    }
                } else if (calendarMode == CalendarMode.WEEKS) {
                    CalendarDay calendarDayFrom2 = CalendarDay.from(calendarDayMo120912h.getDate().plusDays(6L));
                    calendarDayMo120912h = (selectedDate == null || !(selectedDate.equals(calendarDayMo120912h) || selectedDate.equals(calendarDayFrom2) || (selectedDate.isAfter(calendarDayMo120912h) && selectedDate.isBefore(calendarDayFrom2)))) ? calendarDayFrom2 : selectedDate;
                }
            }
        }
        this.f113241B = c29885h;
        this.f113250i = c29885h.f113272a;
        this.f113267z = c29885h.f113273b;
        this.f113255n = c29885h.f113274c;
        this.f113256o = c29885h.f113275d;
        this.f113240A = c29885h.f113277f;
        int i11 = C29881d.f113271a[this.f113250i.ordinal()];
        if (i11 == 1) {
            c29900l = new C29900l(this);
        } else {
            if (i11 != 2) {
                throw new IllegalArgumentException("Provided display mode which is not yet implemented");
            }
            c29900l = new WeekPagerAdapter(this);
        }
        AbstractC29892d<?> abstractC29892d = this.f113247f;
        if (abstractC29892d == null) {
            this.f113247f = c29900l;
        } else {
            this.f113247f = abstractC29892d.mo120920r(c29900l);
        }
        this.f113247f.mo120902C(this.f113240A);
        this.f113246e.setAdapter(this.f113247f);
        m120858Q(this.f113255n, this.f113256o);
        this.f113246e.setLayoutParams(new C29882e(this.f113240A ? this.f113250i.visibleWeeksCount + 1 : this.f113250i.visibleWeeksCount));
        setCurrentDate((this.f113265x != 1 || this.f113247f.mo120914j().isEmpty()) ? CalendarDay.today() : this.f113247f.mo120914j().get(0));
        if (calendarDayMo120912h != null) {
            this.f113246e.setCurrentItem(this.f113247f.mo120911g(calendarDayMo120912h));
        }
        m120844C();
        m120861W();
    }

    /* renamed from: s */
    public void m120870s(CalendarDay calendarDay, boolean z11) {
        InterfaceC29903o interfaceC29903o = this.f113257p;
        if (interfaceC29903o != null) {
            interfaceC29903o.mo34652a2(this, calendarDay, z11);
        }
    }

    public void setAllowClickDaysOutsideCurrentMonth(boolean z11) {
        this.f113266y = z11;
    }

    public void setContentDescriptionArrowFuture(CharSequence charSequence) {
        this.f113245d.setContentDescription(charSequence);
    }

    public void setContentDescriptionArrowPast(CharSequence charSequence) {
        this.f113244c.setContentDescription(charSequence);
    }

    public void setContentDescriptionCalendar(CharSequence charSequence) {
        this.f113261t = charSequence;
    }

    public void setCurrentDate(@Nullable CalendarDay calendarDay) throws Resources.NotFoundException {
        m120856O(calendarDay, true);
    }

    public void setDateTextAppearance(int i11) {
        this.f113247f.mo120923u(i11);
    }

    public void setDayFormatter(InterfaceC41792e interfaceC41792e) {
        AbstractC29892d<?> abstractC29892d = this.f113247f;
        if (interfaceC41792e == null) {
            interfaceC41792e = InterfaceC41792e.f151583b;
        }
        abstractC29892d.mo120924v(interfaceC41792e);
    }

    public void setDayFormatterContentDescription(InterfaceC41792e interfaceC41792e) {
        this.f113247f.mo120925w(interfaceC41792e);
    }

    public void setDynamicHeightEnabled(boolean z11) {
        this.f113251j = z11;
    }

    public void setHeaderTextAppearance(int i11) {
        this.f113243b.setTextAppearance(getContext(), i11);
    }

    public void setLeftArrow(@DrawableRes int i11) {
        this.f113244c.setImageResource(i11);
    }

    public void setOnDateChangedListener(InterfaceC29903o interfaceC29903o) {
        this.f113257p = interfaceC29903o;
    }

    public void setOnDateLongClickListener(InterfaceC29902n interfaceC29902n) {
        this.f113258q = interfaceC29902n;
    }

    public void setOnMonthChangedListener(InterfaceC29904p interfaceC29904p) {
        this.f113259r = interfaceC29904p;
    }

    public void setOnRangeSelectedListener(InterfaceC29905q interfaceC29905q) {
        this.f113260s = interfaceC29905q;
    }

    public void setOnTitleClickListener(View.OnClickListener onClickListener) {
        this.f113243b.setOnClickListener(onClickListener);
    }

    public void setPagingEnabled(boolean z11) {
        this.f113246e.m120932r(z11);
        m120861W();
    }

    public void setRightArrow(@DrawableRes int i11) {
        this.f113245d.setImageResource(i11);
    }

    public void setSelectedDate(@Nullable CalendarDay calendarDay) {
        m120868q();
        if (calendarDay != null) {
            m120857P(calendarDay, true);
        }
    }

    public void setSelectionColor(int i11) {
        if (i11 == 0) {
            if (!isInEditMode()) {
                return;
            } else {
                i11 = -7829368;
            }
        }
        this.f113262u = i11;
        this.f113247f.mo120928z(i11);
        invalidate();
    }

    public void setSelectionMode(int i11) {
        int i12 = this.f113265x;
        this.f113265x = i11;
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    this.f113265x = 0;
                    if (i12 != 0) {
                        m120868q();
                    }
                } else {
                    m120868q();
                }
            }
        } else if ((i12 == 2 || i12 == 3) && !getSelectedDates().isEmpty()) {
            setSelectedDate(getSelectedDate());
        }
        this.f113247f.mo120900A(this.f113265x != 0);
    }

    public void setShowOtherDates(int i11) {
        this.f113247f.mo120901B(i11);
    }

    public void setTileHeight(int i11) {
        this.f113263v = i11;
        requestLayout();
    }

    public void setTileSize(int i11) {
        this.f113264w = i11;
        this.f113263v = i11;
        requestLayout();
    }

    public void setTileWidth(int i11) {
        this.f113264w = i11;
        requestLayout();
    }

    public void setTitleAnimationOrientation(int i11) {
        this.f113242a.m121004j(i11);
    }

    public void setTitleFormatter(@Nullable InterfaceC41794g interfaceC41794g) {
        this.f113242a.m121006l(interfaceC41794g);
        this.f113247f.mo120903D(interfaceC41794g);
        m120861W();
    }

    public void setTitleMonths(@ArrayRes int i11) {
        setTitleMonths(getResources().getTextArray(i11));
    }

    public void setTopbarVisible(boolean z11) {
        this.f113249h.setVisibility(z11 ? 0 : 8);
        requestLayout();
    }

    public void setWeekDayFormatter(InterfaceC41795h interfaceC41795h) {
        AbstractC29892d<?> abstractC29892d = this.f113247f;
        if (interfaceC41795h == null) {
            interfaceC41795h = InterfaceC41795h.f151587a;
        }
        abstractC29892d.mo120904E(interfaceC41795h);
    }

    public void setWeekDayLabels(@ArrayRes int i11) {
        setWeekDayLabels(getResources().getTextArray(i11));
    }

    public void setWeekDayTextAppearance(int i11) {
        this.f113247f.mo120905G(i11);
    }

    /* renamed from: t */
    public void m120871t(CalendarDay calendarDay) {
        InterfaceC29904p interfaceC29904p = this.f113259r;
        if (interfaceC29904p != null) {
            interfaceC29904p.mo66861b(this, calendarDay);
        }
    }

    /* renamed from: u */
    public void m120872u(@NonNull List<CalendarDay> list) {
        InterfaceC29905q interfaceC29905q = this.f113260s;
        if (interfaceC29905q != null) {
            interfaceC29905q.m120994a(this, list);
        }
    }

    @Override // android.view.ViewGroup
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public C29882e generateDefaultLayoutParams() {
        return new C29882e(1);
    }

    @Override // android.view.ViewGroup
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public C29882e generateLayoutParams(AttributeSet attributeSet) {
        return new C29882e(1);
    }

    /* renamed from: p */
    public static int m120839p(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 1073741824) {
                return i11;
            }
            return size;
        }
        return Math.min(i11, size);
    }

    /* renamed from: w */
    public static void m120840w(View view, boolean z11) {
        float f11;
        view.setEnabled(z11);
        if (z11) {
            f11 = 1.0f;
        } else {
            f11 = 0.1f;
        }
        view.setAlpha(f11);
    }

    /* renamed from: A */
    public void m120842A() throws Resources.NotFoundException {
        if (m120867o()) {
            C29891c c29891c = this.f113246e;
            c29891c.setCurrentItem(c29891c.getCurrentItem() + 1, true);
        }
    }

    /* renamed from: B */
    public void m120843B() throws Resources.NotFoundException {
        if (m120866n()) {
            C29891c c29891c = this.f113246e;
            c29891c.setCurrentItem(c29891c.getCurrentItem() - 1, true);
        }
    }

    /* renamed from: I */
    public void m120850I(C29895g c29895g) {
        CalendarDay currentDate = getCurrentDate();
        CalendarDay calendarDayM120967g = c29895g.m120967g();
        int month = currentDate.getMonth();
        int month2 = calendarDayM120967g.getMonth();
        if (this.f113250i == CalendarMode.MONTHS && this.f113266y && month != month2) {
            if (currentDate.isAfter(calendarDayM120967g)) {
                m120843B();
            } else if (currentDate.isBefore(calendarDayM120967g)) {
                m120842A();
            }
        }
        m120849H(c29895g.m120967g(), !c29895g.isChecked());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(@NonNull SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(@NonNull SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    /* renamed from: l */
    public void m120864l(InterfaceC29896h... interfaceC29896hArr) {
        m120863k(Arrays.asList(interfaceC29896hArr));
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(MaterialCalendarView.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(MaterialCalendarView.class.getName());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingRight = ((i13 - i11) - paddingLeft) - getPaddingRight();
        int paddingTop = getPaddingTop();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int i16 = ((paddingRight - measuredWidth) / 2) + paddingLeft;
                int measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                childAt.layout(i16, paddingTop, measuredWidth + i16, measuredHeight);
                paddingTop = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int iM120873v;
        int size = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        int mode2 = View.MeasureSpec.getMode(i12);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int weekCountBasedOnMode = getWeekCountBasedOnMode();
        if (getTopbarVisible()) {
            weekCountBasedOnMode++;
        }
        int iMin = paddingLeft / 7;
        int iM120873v2 = paddingTop / weekCountBasedOnMode;
        int i13 = this.f113264w;
        int i14 = -1;
        if (i13 == -10 && this.f113263v == -10) {
            if (mode != 1073741824 && mode != Integer.MIN_VALUE) {
                if (mode2 != 1073741824 && mode2 != Integer.MIN_VALUE) {
                    iMin = -1;
                } else {
                    iMin = iM120873v2;
                }
            } else if (mode2 == 1073741824) {
                iMin = Math.min(iMin, iM120873v2);
            }
            iM120873v2 = -1;
        } else {
            if (i13 > 0) {
                iMin = i13;
            }
            int i15 = this.f113263v;
            if (i15 > 0) {
                i14 = iMin;
                iM120873v2 = i15;
            } else {
                i14 = iMin;
            }
            iMin = -1;
        }
        if (iMin > 0) {
            iM120873v2 = iMin;
        } else if (iMin <= 0) {
            if (i14 <= 0) {
                iM120873v = m120873v(44);
            } else {
                iM120873v = i14;
            }
            if (iM120873v2 <= 0) {
                iM120873v2 = m120873v(44);
            }
            iMin = iM120873v;
        } else {
            iMin = i14;
        }
        int i16 = iMin * 7;
        setMeasuredDimension(m120839p(getPaddingLeft() + getPaddingRight() + i16, i11), m120839p((weekCountBasedOnMode * iM120873v2) + getPaddingTop() + getPaddingBottom(), i12));
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            childAt.measure(View.MeasureSpec.makeMeasureSpec(i16, 1073741824), View.MeasureSpec.makeMeasureSpec(((ViewGroup.MarginLayoutParams) ((C29882e) childAt.getLayoutParams())).height * iM120873v2, 1073741824));
        }
    }

    /* renamed from: q */
    public void m120868q() {
        List<CalendarDay> selectedDates = getSelectedDates();
        this.f113247f.mo120908c();
        Iterator<CalendarDay> it = selectedDates.iterator();
        while (it.hasNext()) {
            m120870s(it.next(), false);
        }
    }

    public void setTileHeightDp(int i11) {
        setTileHeight(m120873v(i11));
    }

    public void setTileSizeDp(int i11) {
        setTileSize(m120873v(i11));
    }

    public void setTileWidthDp(int i11) {
        setTileWidth(m120873v(i11));
    }
}
