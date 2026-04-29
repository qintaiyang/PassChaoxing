package com.chaoxing.mobile.mobileoa.schedule;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.mobileoa.schedule.DialogC17261m;
import com.chaoxing.mobile.mobileoa.schedule.DialogC17264p;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.prolificinteractive.materialcalendarview.C29897i;
import com.prolificinteractive.materialcalendarview.CalendarDay;
import com.prolificinteractive.materialcalendarview.InterfaceC29896h;
import com.prolificinteractive.materialcalendarview.InterfaceC29903o;
import com.prolificinteractive.materialcalendarview.InterfaceC29904p;
import com.prolificinteractive.materialcalendarview.MaterialCalendarView;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Calendar;
import java.util.Date;
import org.threeten.p836bp.LocalDate;
import org.threeten.p836bp.LocalDateTime;
import org.threeten.p836bp.LocalTime;
import p1173zz.C41999a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC17260l extends Dialog implements InterfaceC29904p, InterfaceC29903o, View.OnClickListener, DialogC17264p.a, DialogC17261m.a {

    /* renamed from: a */
    public Context f61685a;

    /* renamed from: b */
    public ImageView f61686b;

    /* renamed from: c */
    public ImageView f61687c;

    /* renamed from: d */
    public MaterialCalendarView f61688d;

    /* renamed from: e */
    public LinearLayout f61689e;

    /* renamed from: f */
    public LinearLayout f61690f;

    /* renamed from: g */
    public TextView f61691g;

    /* renamed from: h */
    public TextView f61692h;

    /* renamed from: i */
    public TextView f61693i;

    /* renamed from: j */
    public TextView f61694j;

    /* renamed from: k */
    public TextView f61695k;

    /* renamed from: l */
    public TextView f61696l;

    /* renamed from: m */
    public CalendarDay f61697m;

    /* renamed from: n */
    public boolean f61698n;

    /* renamed from: o */
    public int f61699o;

    /* renamed from: p */
    public int f61700p;

    /* renamed from: q */
    public int f61701q;

    /* renamed from: r */
    public long f61702r;

    /* renamed from: s */
    public boolean f61703s;

    /* renamed from: t */
    public ScheduleInfo f61704t;

    /* renamed from: u */
    public b f61705u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.l$a */
    public class a implements InterfaceC29896h {

        /* renamed from: a */
        public final int f61706a;

        @Override // com.prolificinteractive.materialcalendarview.InterfaceC29896h
        /* renamed from: b */
        public void mo66868b(C29897i view) {
            view.m120987j(true);
            view.m120978a(new ForegroundColorSpan(Color.parseColor(WheelView.f45512z)));
        }

        public a(int color) {
            this.f61706a = color;
        }

        @Override // com.prolificinteractive.materialcalendarview.InterfaceC29896h
        /* renamed from: a */
        public boolean mo66867a(CalendarDay day) {
            LocalDate date = day.getDate();
            if (date != null && date.getDayOfYear() == LocalDate.now().getDayOfYear()) {
                return false;
            }
            return date.isBefore(LocalDate.now());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.l$b */
    public interface b {
        /* renamed from: V0 */
        void mo66729V0(long happentime, boolean remindState, long remindTime);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.l$c */
    public class c implements InterfaceC29896h {

        /* renamed from: a */
        public final int f61708a;

        public c(int color) {
            this.f61708a = color;
        }

        @Override // com.prolificinteractive.materialcalendarview.InterfaceC29896h
        /* renamed from: b */
        public void mo66868b(C29897i view) {
            view.m120978a(new C41999a(6.0f, Color.parseColor("#0099ff")));
        }

        @Override // com.prolificinteractive.materialcalendarview.InterfaceC29896h
        /* renamed from: a */
        public boolean mo66867a(CalendarDay day) {
            LocalDate date = day.getDate();
            if (date == null || date.getDayOfYear() != LocalDate.now().getDayOfYear()) {
                return false;
            }
            return true;
        }
    }

    public DialogC17260l(Context context, ScheduleInfo info) {
        this(context, C8207R.style.schedule_common_dialog_style, info);
    }

    @Override // com.chaoxing.mobile.mobileoa.schedule.DialogC17261m.a
    /* renamed from: B1 */
    public void mo56730B1(int hour, int minute) {
        this.f61698n = true;
        this.f61699o = hour;
        this.f61700p = minute;
        this.f61701q = 1;
        this.f61693i.setText(m66862c(hour) + Constants.COLON_SEPARATOR + m66862c(minute));
        this.f61686b.setImageResource(C8207R.drawable.schedule_calendar_happen_icon_checked);
        this.f61693i.setTextColor(Color.parseColor("#333333"));
        m66865f(0L);
        this.f61703s = true;
    }

    public DialogC17260l(Context context, int themeResId, ScheduleInfo info) {
        super(context, themeResId);
        this.f61698n = false;
        this.f61699o = 0;
        this.f61700p = 0;
        this.f61701q = 0;
        this.f61702r = 0L;
        this.f61703s = false;
        this.f61685a = context;
        this.f61704t = info;
    }

    @Override // com.chaoxing.mobile.mobileoa.schedule.DialogC17264p.a
    /* renamed from: a */
    public void mo66860a(boolean remindState, long checkedDuringTime) {
        this.f61703s = remindState;
        m66865f(checkedDuringTime);
    }

    @Override // com.prolificinteractive.materialcalendarview.InterfaceC29903o
    /* renamed from: a2 */
    public void mo34652a2(@NonNull MaterialCalendarView materialCalendarView, @NonNull CalendarDay calendarDay, boolean b11) {
        this.f61697m = calendarDay;
    }

    @Override // com.prolificinteractive.materialcalendarview.InterfaceC29904p
    /* renamed from: b */
    public void mo66861b(MaterialCalendarView materialCalendarView, CalendarDay calendarDay) {
        this.f61696l.setText(calendarDay.getYear() + "年" + calendarDay.getMonth() + "月");
    }

    /* renamed from: c */
    public String m66862c(int num) {
        StringBuilder sb2;
        if (num < 10) {
            sb2 = new StringBuilder();
            sb2.append("0");
            sb2.append(num);
        } else {
            sb2 = new StringBuilder();
            sb2.append(num);
            sb2.append("");
        }
        return sb2.toString();
    }

    /* renamed from: d */
    public void m66863d() {
        this.f61688d.m120868q();
        this.f61699o = 0;
        this.f61700p = 0;
        this.f61701q = 0;
        this.f61698n = false;
        this.f61703s = false;
        this.f61694j.setText(this.f61685a.getResources().getString(C8207R.string.schedule_set_reminder));
        this.f61693i.setText(this.f61685a.getResources().getString(C8207R.string.schedule_set_time));
        this.f61693i.setTextColor(Color.parseColor(WheelView.f45512z));
        this.f61694j.setTextColor(Color.parseColor(WheelView.f45512z));
        this.f61686b.setImageResource(C8207R.drawable.schedule_calendar_happen_icon_normal);
        this.f61687c.setImageResource(C8207R.drawable.schedule_calendar_remind_icon_normal);
        this.f61697m = null;
        ScheduleInfo scheduleInfo = this.f61704t;
        if (scheduleInfo != null) {
            scheduleInfo.setHappentime(0L);
        }
    }

    /* renamed from: e */
    public void m66864e() {
        View viewInflate = LayoutInflater.from(this.f61685a).inflate(C8207R.layout.dialog_schedule_calendar, (ViewGroup) null);
        setContentView(viewInflate);
        MaterialCalendarView materialCalendarView = (MaterialCalendarView) viewInflate.findViewById(C8207R.id.calendarView);
        this.f61688d = materialCalendarView;
        materialCalendarView.setOnDateChangedListener(this);
        this.f61688d.setOnMonthChangedListener(this);
        this.f61688d.m120862j(new a(-256));
        this.f61688d.m120862j(new c(-256));
        this.f61688d.setTopbarVisible(false);
        this.f61691g = (TextView) viewInflate.findViewById(C8207R.id.calendar_cancle);
        this.f61692h = (TextView) viewInflate.findViewById(C8207R.id.calendar_ok);
        this.f61693i = (TextView) viewInflate.findViewById(C8207R.id.calendar_time_tv);
        this.f61694j = (TextView) viewInflate.findViewById(C8207R.id.calendar_remind_tv);
        this.f61689e = (LinearLayout) viewInflate.findViewById(C8207R.id.calendar_time);
        this.f61690f = (LinearLayout) viewInflate.findViewById(C8207R.id.calendar_remind);
        this.f61686b = (ImageView) viewInflate.findViewById(C8207R.id.calendar_dialog_time_flag_icon);
        this.f61687c = (ImageView) viewInflate.findViewById(C8207R.id.calendar_dialog_remind_flag_icon);
        this.f61695k = (TextView) viewInflate.findViewById(C8207R.id.clear_schedule_time);
        this.f61696l = (TextView) viewInflate.findViewById(C8207R.id.calendar_top_title);
        this.f61691g.setOnClickListener(this);
        this.f61692h.setOnClickListener(this);
        this.f61689e.setOnClickListener(this);
        this.f61690f.setOnClickListener(this);
        this.f61695k.setOnClickListener(this);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -2;
        attributes.height = -2;
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(true);
        if (this.f61704t == null) {
            this.f61688d.setSelectedDate(LocalDate.now());
            this.f61697m = this.f61688d.getSelectedDate();
            this.f61696l.setText(this.f61697m.getYear() + "年" + this.f61697m.getMonth() + "月");
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(this.f61704t.getHappentime());
        LocalDate localDateOfYearDay = LocalDate.ofYearDay(calendar.get(1), calendar.get(6));
        LocalDateTime localDateTimeM158330of = LocalDateTime.m158330of(localDateOfYearDay, LocalTime.m158332of(calendar.get(11), calendar.get(12), calendar.get(13)));
        if (this.f61704t.getHappentime() != 0) {
            this.f61688d.setSelectedDate(localDateOfYearDay);
        } else {
            this.f61688d.setSelectedDate(LocalDate.now());
        }
        this.f61697m = this.f61688d.getSelectedDate();
        this.f61696l.setText(this.f61697m.getYear() + "年" + this.f61697m.getMonth() + "月");
        if (this.f61704t.getHappentime() == 0) {
            this.f61693i.setText(this.f61685a.getResources().getString(C8207R.string.schedule_set_time));
            this.f61698n = false;
        } else if (localDateTimeM158330of.getSecond() == 0 && localDateTimeM158330of.getHour() == 0 && localDateTimeM158330of.getMinute() == 0) {
            this.f61693i.setText(this.f61685a.getResources().getString(C8207R.string.schedule_set_time));
            this.f61698n = false;
        } else {
            this.f61693i.setText(C17268t.m66919b(this.f61704t.getHappentime()));
            this.f61699o = localDateTimeM158330of.getHour();
            this.f61700p = localDateTimeM158330of.getMinute();
            this.f61698n = true;
            this.f61693i.setTextColor(Color.parseColor("#333333"));
            this.f61686b.setImageResource(C8207R.drawable.schedule_calendar_happen_icon_checked);
        }
        if (!this.f61698n || this.f61704t.getRemindtime() == 0 || this.f61704t.getRemindState() == 0) {
            this.f61694j.setText(this.f61685a.getResources().getString(C8207R.string.schedule_set_reminder));
            this.f61702r = -1L;
            m66865f(-1L);
        } else {
            this.f61703s = true;
            this.f61702r = this.f61704t.getHappentime() - this.f61704t.getRemindtime();
            m66865f(this.f61704t.getHappentime() - this.f61704t.getRemindtime());
            this.f61694j.setTextColor(Color.parseColor("#333333"));
            this.f61687c.setImageResource(C8207R.drawable.schedule_calendar_remind_icon_checked);
        }
    }

    /* renamed from: f */
    public void m66865f(long remindTime) {
        this.f61687c.setImageResource(C8207R.drawable.schedule_calendar_remind_icon_checked);
        this.f61694j.setTextColor(Color.parseColor("#333333"));
        this.f61702r = remindTime;
        if (remindTime == 0) {
            this.f61694j.setText(this.f61685a.getResources().getString(C8207R.string.schedule_remind_zhunshi));
            return;
        }
        if (remindTime == 120000) {
            this.f61694j.setText(this.f61685a.getResources().getString(C8207R.string.schedule_remind_2_min_advance));
            return;
        }
        if (remindTime == 300000) {
            this.f61694j.setText(this.f61685a.getResources().getString(C8207R.string.schedule_remind_5_min_advance));
            return;
        }
        if (remindTime == 1800000) {
            this.f61694j.setText(this.f61685a.getResources().getString(C8207R.string.schedule_remind_30_min_advance));
            return;
        }
        if (remindTime == 3600000) {
            this.f61694j.setText(this.f61685a.getResources().getString(C8207R.string.schedule_remind_1_hour_advance));
            return;
        }
        if (remindTime == 86400000) {
            this.f61694j.setText(this.f61685a.getResources().getString(C8207R.string.schedule_remind_1_day_advance));
            return;
        }
        if (remindTime == 172800000) {
            this.f61694j.setText(this.f61685a.getResources().getString(C8207R.string.schedule_remind_2_day_advance));
        } else if (remindTime == -1) {
            this.f61694j.setText(this.f61685a.getResources().getString(C8207R.string.schedule_set_reminder));
            this.f61694j.setTextColor(Color.parseColor(WheelView.f45512z));
            this.f61687c.setImageResource(C8207R.drawable.schedule_calendar_remind_icon_normal);
        }
    }

    /* renamed from: g */
    public void m66866g(b timeInfoListener) {
        this.f61705u = timeInfoListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.calendar_cancle) {
            dismiss();
        } else {
            if (id2 == C8207R.id.calendar_ok) {
                if (this.f61697m == null) {
                    this.f61705u.mo66729V0(0L, false, 0L);
                } else {
                    Calendar calendar = Calendar.getInstance();
                    calendar.set(this.f61697m.getYear(), this.f61697m.getMonth() - 1, this.f61697m.getDay(), this.f61699o, this.f61700p, this.f61701q);
                    b bVar = this.f61705u;
                    long timeInMillis = calendar.getTimeInMillis();
                    boolean z11 = this.f61703s;
                    bVar.mo66729V0(timeInMillis, z11, z11 ? calendar.getTimeInMillis() - this.f61702r : 0L);
                }
                dismiss();
            } else if (id2 == C8207R.id.calendar_time) {
                if (this.f61697m == null) {
                    C6518a.m23606k(this.f61685a, "请选择日期").m23623s();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                DialogC17261m dialogC17261m = new DialogC17261m(this.f61685a);
                dialogC17261m.m66871c(this);
                dialogC17261m.show();
                ScheduleInfo scheduleInfo = this.f61704t;
                if (scheduleInfo != null && scheduleInfo.getHappentime() != 0) {
                    Date date = new Date(this.f61704t.getHappentime());
                    if (date.getSeconds() != 0 || date.getHours() != 0 || date.getMinutes() != 0) {
                        dialogC17261m.m66872d(date.getHours(), date.getMinutes());
                    }
                }
            } else if (id2 == C8207R.id.calendar_remind) {
                if (this.f61698n) {
                    DialogC17264p dialogC17264p = new DialogC17264p(this.f61685a);
                    dialogC17264p.m66887d(this);
                    dialogC17264p.show();
                    dialogC17264p.m66888e(this.f61702r);
                } else {
                    Context context = this.f61685a;
                    C6518a.m23606k(context, context.getResources().getString(C8207R.string.schedule_no_set_time_tip)).m23623s();
                }
            } else if (id2 == C8207R.id.clear_schedule_time) {
                m66863d();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m66864e();
    }
}
