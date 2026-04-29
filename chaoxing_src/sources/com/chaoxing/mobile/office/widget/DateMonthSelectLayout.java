package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.necer.calendar.BaseCalendar;
import com.necer.calendar.EmuiCalendar;
import com.necer.calendar.WeekCalendar;
import com.necer.enumeration.CalendarState;
import com.necer.enumeration.CheckModel;
import com.necer.enumeration.DateChangeBehavior;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.joda.time.LocalDate;
import p903qz.InterfaceC39351a;
import p935rz.AbstractC39952a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DateMonthSelectLayout extends LinearLayout implements View.OnClickListener {

    /* renamed from: i */
    public static final String f74110i = "2015-01-01";

    /* renamed from: a */
    public Date f74111a;

    /* renamed from: b */
    public InterfaceC20166b f74112b;

    /* renamed from: c */
    public EmuiCalendar f74113c;

    /* renamed from: d */
    public TextView f74114d;

    /* renamed from: e */
    public TextView f74115e;

    /* renamed from: f */
    public TextView f74116f;

    /* renamed from: g */
    public AppCompatImageView f74117g;

    /* renamed from: h */
    public LinearLayout.LayoutParams f74118h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.DateMonthSelectLayout$a */
    public static class C20165a extends AbstractC39952a {
        @Override // p935rz.AbstractC39952a
        /* renamed from: b */
        public void mo79708b(View view, LocalDate localDate, List<LocalDate> totalCheckedDateList) {
            View viewFindViewById = view.findViewById(C8207R.id.itemLayout);
            TextView textView = (TextView) view.findViewById(C8207R.id.itemTv);
            textView.setTextColor(-16777216);
            textView.setText(String.valueOf(localDate.getDayOfMonth()));
            if (totalCheckedDateList.contains(localDate)) {
                textView.setTextColor(-1);
                viewFindViewById.setBackgroundResource(C8207R.drawable.bg_calendar_checked_today);
            } else {
                textView.setTextColor(-16777216);
                viewFindViewById.setBackgroundResource(C8207R.drawable.bg_unchecked);
            }
        }

        @Override // p935rz.AbstractC39952a
        /* renamed from: c */
        public void mo79709c(View view, LocalDate localDate) {
            View viewFindViewById = view.findViewById(C8207R.id.itemLayout);
            TextView textView = (TextView) view.findViewById(C8207R.id.itemTv);
            textView.setText(String.valueOf(localDate.getDayOfMonth()));
            textView.setTextColor(Color.parseColor("#898989"));
            viewFindViewById.setBackgroundResource(C8207R.drawable.bg_unchecked);
        }

        @Override // p935rz.AbstractC39952a
        /* renamed from: d */
        public void mo79710d(View view, LocalDate localDate, List<LocalDate> totalCheckedDateList) {
            View viewFindViewById = view.findViewById(C8207R.id.itemLayout);
            TextView textView = (TextView) view.findViewById(C8207R.id.itemTv);
            textView.setText(String.valueOf(localDate.getDayOfMonth()));
            if (totalCheckedDateList.contains(localDate)) {
                textView.setTextColor(-1);
                viewFindViewById.setBackgroundResource(C8207R.drawable.bg_calendar_checked_not_current_month_day);
            } else {
                textView.setTextColor(-7829368);
                viewFindViewById.setBackgroundResource(C8207R.drawable.bg_unchecked);
            }
        }

        @Override // p935rz.AbstractC39952a
        /* renamed from: e */
        public void mo79711e(View view, LocalDate localDate, List<LocalDate> totalCheckedDateList) {
            View viewFindViewById = view.findViewById(C8207R.id.itemLayout);
            TextView textView = (TextView) view.findViewById(C8207R.id.itemTv);
            textView.setText(String.valueOf(localDate.getDayOfMonth()));
            if (totalCheckedDateList.contains(localDate)) {
                textView.setTextColor(-1);
                viewFindViewById.setBackgroundResource(C8207R.drawable.bg_calendar_checked_today);
            } else {
                textView.setTextColor(view.getContext().getResources().getColor(C8207R.color.ds_color_base_blue));
                viewFindViewById.setBackgroundResource(C8207R.drawable.bg_calendar_unchecked_today);
            }
        }

        @Override // p935rz.AbstractC39952a
        /* renamed from: a */
        public View mo79707a(Context context) {
            return LayoutInflater.from(context).inflate(C8207R.layout.item_ds_calendar, (ViewGroup) null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.DateMonthSelectLayout$b */
    public interface InterfaceC20166b {
        /* renamed from: a */
        void mo79712a(Date date);
    }

    public DateMonthSelectLayout(Context context) {
        this(context, null);
    }

    public DateMonthSelectLayout(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public final void m79700c() throws Resources.NotFoundException {
        this.f74113c.mo116674m();
        Date date = new Date();
        this.f74111a = date;
        this.f74115e.setText(m79701d(date));
        this.f74116f.setVisibility(8);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(this.f74111a);
        this.f74114d.setText(String.format(getContext().getResources().getString(C8207R.string.ds_year), Integer.valueOf(calendar.get(1))));
        InterfaceC20166b interfaceC20166b = this.f74112b;
        if (interfaceC20166b != null) {
            interfaceC20166b.mo79712a(this.f74111a);
        }
    }

    /* renamed from: d */
    public final String m79701d(Date date) {
        return new SimpleDateFormat("MM月dd日", Locale.getDefault()).format(date);
    }

    /* renamed from: f */
    public final void m79703f() throws Resources.NotFoundException {
        EmuiCalendar emuiCalendar = (EmuiCalendar) findViewById(C8207R.id.emuiCalendar);
        this.f74113c = emuiCalendar;
        this.f74118h = (LinearLayout.LayoutParams) emuiCalendar.getLayoutParams();
        this.f74113c.setCalendarAdapter(new C20165a());
        this.f74113c.mo116668c(f74110i, C20143w1.m79479B());
        this.f74113c.setGestureMoveEnable(false);
        this.f74113c.setCheckMode(CheckModel.SINGLE_DEFAULT_UNCHECKED);
        this.f74113c.setOnCalendarChangedListener(new InterfaceC39351a() { // from class: com.chaoxing.mobile.office.widget.x
            @Override // p903qz.InterfaceC39351a
            /* renamed from: a */
            public final void mo80111a(BaseCalendar baseCalendar, int i11, int i12, LocalDate localDate, DateChangeBehavior dateChangeBehavior) throws Resources.NotFoundException {
                DateMonthSelectLayout.m79699b(this.f74578a, baseCalendar, i11, i12, localDate, dateChangeBehavior);
            }
        });
    }

    /* renamed from: g */
    public final void m79704g() {
        LinearLayout.LayoutParams layoutParams = this.f74118h;
        if (layoutParams != null) {
            EmuiCalendar emuiCalendar = this.f74113c;
            layoutParams.height = emuiCalendar.f109608d;
            emuiCalendar.setLayoutParams(layoutParams);
        }
        this.f74117g.setImageResource(C8207R.mipmap.ds_icon_up);
    }

    public Date getSelectDate() {
        return this.f74111a;
    }

    /* renamed from: h */
    public final void m79705h() {
        LinearLayout.LayoutParams layoutParams = this.f74118h;
        if (layoutParams != null) {
            EmuiCalendar emuiCalendar = this.f74113c;
            layoutParams.height = emuiCalendar.f109607c;
            emuiCalendar.setLayoutParams(layoutParams);
        }
        this.f74117g.setImageResource(C8207R.mipmap.ds_icon_down);
    }

    public void setDateSelectListener(InterfaceC20166b onDateSelectListener) {
        this.f74112b = onDateSelectListener;
    }

    public DateMonthSelectLayout(Context context, @Nullable AttributeSet attrs, int defStyleAttr) throws Resources.NotFoundException {
        super(context, attrs, defStyleAttr);
        m79702e();
    }

    /* renamed from: a */
    public static /* synthetic */ void m79698a(DateMonthSelectLayout dateMonthSelectLayout, View view) throws Resources.NotFoundException {
        dateMonthSelectLayout.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        dateMonthSelectLayout.m79700c();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: b */
    public static /* synthetic */ void m79699b(DateMonthSelectLayout dateMonthSelectLayout, BaseCalendar baseCalendar, int i11, int i12, LocalDate localDate, DateChangeBehavior dateChangeBehavior) throws Resources.NotFoundException {
        dateMonthSelectLayout.getClass();
        if (dateChangeBehavior == DateChangeBehavior.INITIALIZE) {
            dateMonthSelectLayout.f74113c.mo116674m();
            dateMonthSelectLayout.f74116f.setVisibility(8);
            dateMonthSelectLayout.f74114d.setText(String.format(dateMonthSelectLayout.getContext().getResources().getString(C8207R.string.ds_year), Integer.valueOf(i11)));
            WeekCalendar weekCalendar = dateMonthSelectLayout.f74113c.f109605a;
            if (weekCalendar != null) {
                dateMonthSelectLayout.f74115e.setText(dateMonthSelectLayout.m79701d(weekCalendar.getInitializeDate().toDate()));
            }
            dateMonthSelectLayout.m79705h();
            return;
        }
        if (dateChangeBehavior == DateChangeBehavior.CLICK) {
            dateMonthSelectLayout.f74114d.setText(String.format(dateMonthSelectLayout.getContext().getResources().getString(C8207R.string.ds_year), Integer.valueOf(i11)));
            if (localDate != null) {
                Date date = localDate.toDate();
                dateMonthSelectLayout.f74111a = date;
                dateMonthSelectLayout.m79706i(date);
                dateMonthSelectLayout.f74115e.setText(dateMonthSelectLayout.m79701d(localDate.toDate()));
                InterfaceC20166b interfaceC20166b = dateMonthSelectLayout.f74112b;
                if (interfaceC20166b != null) {
                    interfaceC20166b.mo79712a(dateMonthSelectLayout.f74111a);
                }
            }
        }
    }

    /* renamed from: e */
    public final void m79702e() throws Resources.NotFoundException {
        View.inflate(getContext(), C8207R.layout.item_date_calendar_select, this);
        setOrientation(1);
        this.f74117g = (AppCompatImageView) findViewById(C8207R.id.calenderModelIv);
        this.f74114d = (TextView) findViewById(C8207R.id.yearTv);
        this.f74115e = (TextView) findViewById(C8207R.id.dateTv);
        this.f74111a = new Date();
        m79703f();
        TextView textView = (TextView) findViewById(C8207R.id.chooseTodayTv);
        this.f74116f = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.widget.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                DateMonthSelectLayout.m79698a(this.f74584a, view);
            }
        });
        this.f74117g.setOnClickListener(this);
    }

    /* renamed from: i */
    public final void m79706i(Date clickDate) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(clickDate);
        int i11 = calendar.get(1);
        int i12 = calendar.get(2);
        int i13 = calendar.get(5);
        int i14 = calendar2.get(1);
        int i15 = calendar2.get(2);
        int i16 = calendar2.get(5);
        if (i11 == i14 && i12 == i15 && i13 == i16) {
            this.f74116f.setVisibility(8);
        } else {
            this.f74116f.setVisibility(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f74117g) {
            if (this.f74113c.getCalendarState() == CalendarState.WEEK) {
                this.f74113c.mo116703b();
                m79704g();
            } else {
                this.f74113c.mo116705l();
                m79705h();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
