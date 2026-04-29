package com.chaoxing.reminder.dialog;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TimePicker;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.reminder.C23932R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DateTimeDialog extends AlertDialog implements RadioGroup.OnCheckedChangeListener, ViewPager.OnPageChangeListener, TimePicker.OnTimeChangedListener, DatePicker.OnDateChangedListener, View.OnClickListener {

    /* renamed from: a */
    public Button f90292a;

    /* renamed from: b */
    public Button f90293b;

    /* renamed from: c */
    public RadioGroup f90294c;

    /* renamed from: d */
    public RadioButton f90295d;

    /* renamed from: e */
    public RadioButton f90296e;

    /* renamed from: f */
    public DatePicker f90297f;

    /* renamed from: g */
    public TimePicker f90298g;

    /* renamed from: h */
    public ViewPager f90299h;

    /* renamed from: i */
    public View f90300i;

    /* renamed from: j */
    public View f90301j;

    /* renamed from: k */
    public Date f90302k;

    /* renamed from: l */
    public Calendar f90303l;

    /* renamed from: m */
    public InterfaceC23973a f90304m;

    /* renamed from: n */
    public SimpleDateFormat f90305n;

    /* renamed from: o */
    public SimpleDateFormat f90306o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ViewPagerAdapter extends PagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return 2;
        }

        public ViewPagerAdapter() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i11) {
            View view = i11 == 0 ? DateTimeDialog.this.f90300i : DateTimeDialog.this.f90301j;
            viewGroup.addView(view);
            return view;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i11, Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.dialog.DateTimeDialog$a */
    public interface InterfaceC23973a {
        /* renamed from: a */
        void mo76683a(Date date);
    }

    public DateTimeDialog(Context context, InterfaceC23973a interfaceC23973a) {
        this(context, null, interfaceC23973a);
    }

    public DateTimeDialog(Context context, Date date, InterfaceC23973a interfaceC23973a) throws Resources.NotFoundException {
        super(context);
        this.f90305n = new SimpleDateFormat("yyyy年MM月dd日");
        this.f90306o = new SimpleDateFormat("HH时mm分");
        this.f90302k = date;
        this.f90304m = interfaceC23973a;
        m97731d();
    }

    /* renamed from: d */
    private void m97731d() throws Resources.NotFoundException {
        LayoutInflater layoutInflaterCloneInContext = LayoutInflater.from(getContext()).cloneInContext(new ContextThemeWrapper(getContext(), R.style.Theme.Holo.Light));
        View viewInflate = layoutInflaterCloneInContext.inflate(C23932R.layout.layout_date_time_picker_dialog, (ViewGroup) null);
        setView(viewInflate);
        TimePicker timePicker = new TimePicker(getContext());
        this.f90298g = timePicker;
        Boolean bool = Boolean.TRUE;
        timePicker.setIs24HourView(bool);
        this.f90299h = (ViewPager) viewInflate.findViewById(C23932R.id.contentViewPager);
        this.f90293b = (Button) viewInflate.findViewById(C23932R.id.okButton);
        this.f90292a = (Button) viewInflate.findViewById(C23932R.id.cancelButton);
        this.f90294c = (RadioGroup) viewInflate.findViewById(C23932R.id.titleGroup);
        this.f90295d = (RadioButton) viewInflate.findViewById(C23932R.id.dateButton);
        this.f90296e = (RadioButton) viewInflate.findViewById(C23932R.id.timeButton);
        View viewInflate2 = layoutInflaterCloneInContext.inflate(C23932R.layout.layout_date_picker, (ViewGroup) null);
        this.f90300i = viewInflate2;
        this.f90297f = (DatePicker) viewInflate2.findViewById(C23932R.id.datePicker);
        View viewInflate3 = layoutInflaterCloneInContext.inflate(C23932R.layout.layout_time_picker, (ViewGroup) null);
        this.f90301j = viewInflate3;
        TimePicker timePicker2 = (TimePicker) viewInflate3.findViewById(C23932R.id.timePicker);
        this.f90298g = timePicker2;
        timePicker2.setIs24HourView(bool);
        if (this.f90302k == null) {
            Calendar calendar = Calendar.getInstance();
            this.f90303l = calendar;
            this.f90302k = calendar.getTime();
        } else {
            Calendar calendar2 = Calendar.getInstance();
            this.f90303l = calendar2;
            calendar2.setTime(this.f90302k);
        }
        this.f90295d.setText(this.f90305n.format(this.f90302k));
        this.f90296e.setText(this.f90306o.format(this.f90302k));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f90298g.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f90297f.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, this.f90297f.getMeasuredHeight() > this.f90298g.getMeasuredHeight() ? this.f90297f.getMeasuredHeight() : this.f90298g.getMeasuredHeight());
        layoutParams.addRule(3, this.f90294c.getId());
        this.f90299h.setLayoutParams(layoutParams);
        this.f90299h.setAdapter(new ViewPagerAdapter());
        this.f90297f.init(this.f90303l.get(1), this.f90303l.get(2), this.f90303l.get(5), this);
        this.f90298g.setCurrentHour(Integer.valueOf(this.f90303l.get(11)));
        this.f90298g.setCurrentMinute(Integer.valueOf(this.f90303l.get(12)));
        this.f90294c.setOnCheckedChangeListener(this);
        this.f90299h.addOnPageChangeListener(this);
        this.f90298g.setOnTimeChangedListener(this);
        this.f90292a.setOnClickListener(this);
        this.f90293b.setOnClickListener(this);
    }

    /* renamed from: e */
    public void m97733e(InterfaceC23973a interfaceC23973a) {
        this.f90304m = interfaceC23973a;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i11) throws Resources.NotFoundException {
        if (i11 == this.f90295d.getId()) {
            this.f90299h.setCurrentItem(0);
        } else {
            this.f90299h.setCurrentItem(1);
        }
    }

    @Override // android.widget.DatePicker.OnDateChangedListener
    public void onDateChanged(DatePicker datePicker, int i11, int i12, int i13) {
        this.f90303l.set(1, datePicker.getYear());
        this.f90303l.set(2, datePicker.getMonth());
        this.f90303l.set(5, datePicker.getDayOfMonth());
        this.f90295d.setText(this.f90305n.format(this.f90303l.getTime()));
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i11) {
        if (i11 == 0) {
            this.f90294c.check(this.f90295d.getId());
        } else {
            this.f90294c.check(this.f90296e.getId());
        }
    }

    @Override // android.widget.TimePicker.OnTimeChangedListener
    public void onTimeChanged(TimePicker timePicker, int i11, int i12) {
        Calendar calendar = this.f90303l;
        calendar.set(1, calendar.get(1));
        Calendar calendar2 = this.f90303l;
        calendar2.set(2, calendar2.get(2));
        Calendar calendar3 = this.f90303l;
        calendar3.set(5, calendar3.get(5));
        this.f90303l.set(11, i11);
        this.f90303l.set(12, i12);
        this.f90296e.setText(this.f90306o.format(this.f90303l.getTime()));
    }

    /* renamed from: c */
    public void m97732c() {
        if (!isShowing()) {
            show();
        } else {
            dismiss();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C23932R.id.cancelButton) {
            m97732c();
        } else if (id2 == C23932R.id.okButton) {
            m97732c();
            InterfaceC23973a interfaceC23973a = this.f90304m;
            if (interfaceC23973a != null) {
                interfaceC23973a.mo76683a(this.f90303l.getTime());
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i11) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i11, float f11, int i12) {
    }
}
