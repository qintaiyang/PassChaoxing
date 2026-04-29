package com.chaoxing.mobile.chat.p217ui.picker;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.p217ui.picker.CalendarView;
import com.chaoxing.mobile.chat.util.C10025l;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.p434rd.animation.type.C29916b;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p683jf.C35141b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CalendarView extends FrameLayout {

    /* renamed from: h */
    public static final String f33244h = "CalendarView";

    /* renamed from: a */
    public RecyclerView f33245a;

    /* renamed from: b */
    public CalendarAdapter f33246b;

    /* renamed from: c */
    public C35141b f33247c;

    /* renamed from: d */
    public C35141b f33248d;

    /* renamed from: e */
    public InterfaceC9946b f33249e;

    /* renamed from: f */
    public Date f33250f;

    /* renamed from: g */
    public Date f33251g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class CalendarAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* renamed from: a */
        public ArrayList<C35141b> f33252a = new ArrayList<>();

        /* renamed from: b */
        public InterfaceC9944c f33253b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public class DayViewHolder extends RecyclerView.ViewHolder {

            /* renamed from: a */
            public TextView f33254a;

            /* renamed from: b */
            public TextView f33255b;

            /* renamed from: c */
            public TextView f33256c;

            public DayViewHolder(@NonNull View itemView) {
                super(itemView);
                this.f33254a = (TextView) itemView.findViewById(C8207R.id.tv_day);
                this.f33255b = (TextView) itemView.findViewById(C8207R.id.tv_check_in);
                this.f33256c = (TextView) itemView.findViewById(C8207R.id.tv_check_out);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public class MonthViewHolder extends RecyclerView.ViewHolder {

            /* renamed from: a */
            public TextView f33258a;

            public MonthViewHolder(@NonNull View itemView) {
                super(itemView);
                this.f33258a = (TextView) itemView.findViewById(C8207R.id.tv_month);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.picker.CalendarView$CalendarAdapter$a */
        public class ViewOnClickListenerC9942a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ DayViewHolder f33260a;

            public ViewOnClickListenerC9942a(final DayViewHolder val$dayViewHolder) {
                this.f33260a = val$dayViewHolder;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (CalendarAdapter.this.f33253b != null) {
                    CalendarAdapter.this.f33253b.mo38060a(v11, this.f33260a.getLayoutPosition());
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.picker.CalendarView$CalendarAdapter$b */
        public class ViewOnClickListenerC9943b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ MonthViewHolder f33262a;

            public ViewOnClickListenerC9943b(final MonthViewHolder val$monthViewHolder) {
                this.f33262a = val$monthViewHolder;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (CalendarAdapter.this.f33253b != null) {
                    CalendarAdapter.this.f33253b.mo38060a(v11, this.f33262a.getLayoutPosition());
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.picker.CalendarView$CalendarAdapter$c */
        public interface InterfaceC9944c {
            /* renamed from: a */
            void mo38060a(View v11, int position);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f33252a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            return this.f33252a.get(position).m139348d();
        }

        /* renamed from: o */
        public InterfaceC9944c m38058o() {
            return this.f33253b;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
            if (i11 == C35141b.f132697f) {
                DayViewHolder dayViewHolder = new DayViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C8207R.layout.item_day, viewGroup, false));
                dayViewHolder.itemView.setOnClickListener(new ViewOnClickListenerC9942a(dayViewHolder));
                return dayViewHolder;
            }
            if (i11 != C35141b.f132698g) {
                return null;
            }
            MonthViewHolder monthViewHolder = new MonthViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C8207R.layout.item_month, viewGroup, false));
            monthViewHolder.itemView.setOnClickListener(new ViewOnClickListenerC9943b(monthViewHolder));
            return monthViewHolder;
        }

        /* renamed from: p */
        public void m38059p(InterfaceC9944c onRecyclerviewItemClick) {
            this.f33253b = onRecyclerviewItemClick;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
            if (viewHolder instanceof MonthViewHolder) {
                ((MonthViewHolder) viewHolder).f33258a.setText(this.f33252a.get(i11).m139349g());
                return;
            }
            DayViewHolder dayViewHolder = (DayViewHolder) viewHolder;
            C35141b c35141b = this.f33252a.get(i11);
            dayViewHolder.f33254a.setText(c35141b.m139346b());
            dayViewHolder.f33255b.setVisibility(8);
            dayViewHolder.f33256c.setVisibility(8);
            if (CalendarView.m38044g(c35141b) >= 1) {
                dayViewHolder.itemView.setBackgroundColor(-1);
                dayViewHolder.f33254a.setTextColor(Color.parseColor("#999999"));
                return;
            }
            if (c35141b.m139347c() != C35141b.f132699h && c35141b.m139347c() != C35141b.f132700i && c35141b.m139347c() != C35141b.f132701j) {
                if (c35141b.m139347c() == C35141b.f132702k) {
                    dayViewHolder.itemView.setBackgroundColor(Color.parseColor("#EAF7FF"));
                    dayViewHolder.f33254a.setTextColor(Color.parseColor("#333333"));
                    int i12 = -((int) C6514d.m23592a(dayViewHolder.itemView.getContext(), 5.0f));
                    dayViewHolder.itemView.setPadding(i12, 0, i12, 0);
                    return;
                }
                dayViewHolder.itemView.setBackgroundColor(-1);
                dayViewHolder.f33254a.setTextColor(Color.parseColor("#333333"));
                Date date = c35141b.f132706c;
                if (date != null && C10025l.m38283p(date)) {
                    dayViewHolder.f33255b.setVisibility(0);
                    dayViewHolder.f33255b.setText(C8207R.string.pcenter_replyme_today);
                    dayViewHolder.f33255b.setTextColor(Color.parseColor("#0099ff"));
                    return;
                }
                return;
            }
            dayViewHolder.itemView.setBackgroundResource(C8207R.drawable.radius_0099ff_10dp);
            dayViewHolder.f33254a.setTextColor(-1);
            dayViewHolder.f33255b.setTextColor(Color.parseColor(C29916b.f113391i));
            dayViewHolder.f33256c.setTextColor(Color.parseColor(C29916b.f113391i));
            if (c35141b.m139347c() == C35141b.f132700i) {
                dayViewHolder.f33255b.setVisibility(0);
                dayViewHolder.f33255b.setText(C8207R.string.ys_end);
            } else if (c35141b.m139347c() == C35141b.f132699h) {
                dayViewHolder.f33255b.setVisibility(0);
                dayViewHolder.f33255b.setText(C8207R.string.message_chatinfo_select_begin);
            } else {
                dayViewHolder.f33255b.setText(C8207R.string.message_chatinfo_select_begin);
                dayViewHolder.f33256c.setVisibility(0);
                dayViewHolder.f33255b.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.picker.CalendarView$a */
    public class C9945a extends GridLayoutManager.SpanSizeLookup {
        public C9945a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i11) {
            return C35141b.f132698g == CalendarView.this.f33246b.f33252a.get(i11).m139348d() ? 7 : 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.picker.CalendarView$b */
    public interface InterfaceC9946b {
        /* renamed from: a */
        void mo38061a(Date startDate, Date endDate);
    }

    public CalendarView(Context context) {
        super(context);
        m38050i(context);
    }

    /* renamed from: c */
    public final void m38045c(List<C35141b> dateBeans, int count, String monthStr) {
        for (int i11 = 0; i11 < count; i11++) {
            C35141b c35141b = new C35141b();
            c35141b.m139354n(monthStr);
            dateBeans.add(c35141b);
        }
    }

    /* renamed from: g */
    public static int m38044g(C35141b dateBean) {
        if (dateBean == null || dateBean.m139345a() == null) {
            return 0;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(dateBean.m139345a());
        return calendar.get(6) - Calendar.getInstance().get(6);
    }

    /* renamed from: d */
    public final void m38046d() {
        C35141b c35141b = this.f33247c;
        if (c35141b != null) {
            c35141b.m139352j(C35141b.f132703l);
            this.f33247c = null;
        }
        C35141b c35141b2 = this.f33248d;
        if (c35141b2 != null) {
            c35141b2.m139352j(C35141b.f132703l);
            this.f33248d = null;
        }
    }

    /* renamed from: e */
    public final void m38047e() {
        C35141b c35141b;
        if (this.f33248d == null || (c35141b = this.f33247c) == null) {
            return;
        }
        int iIndexOf = this.f33246b.f33252a.indexOf(this.f33248d);
        for (int iIndexOf2 = this.f33246b.f33252a.indexOf(c35141b) + 1; iIndexOf2 < iIndexOf; iIndexOf2++) {
            this.f33246b.f33252a.get(iIndexOf2).m139352j(C35141b.f132703l);
        }
    }

    /* renamed from: f */
    public final List<C35141b> m38048f(Date startDate, Date endDate) throws ParseException {
        ArrayList arrayList = new ArrayList();
        try {
            Calendar calendar = Calendar.getInstance();
            boolean zEquals = Locale.getDefault().getLanguage().equals(SocializeProtocolConstants.PROTOCOL_KEY_EN);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(zEquals ? "yyyy.MM.dd" : "yyyy年MM月dd日");
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(zEquals ? "yyyy.MM" : "yyyy年MM月");
            Date date = startDate == null ? new Date() : startDate;
            Date date2 = endDate == null ? new Date() : endDate;
            Log.d(f33244h, "startDate:" + simpleDateFormat.format(date) + "----------endDate:" + simpleDateFormat.format(date2));
            Date date3 = simpleDateFormat.parse(simpleDateFormat.format(date2));
            calendar.setTime(simpleDateFormat.parse(simpleDateFormat.format(date)));
            calendar.set(5, 1);
            Calendar calendar2 = Calendar.getInstance();
            while (calendar.getTimeInMillis() <= date3.getTime()) {
                C35141b c35141b = new C35141b();
                c35141b.m139350h(calendar.getTime());
                c35141b.m139354n(simpleDateFormat2.format(c35141b.m139345a()));
                c35141b.m139353k(C35141b.f132698g);
                arrayList.add(c35141b);
                calendar2.setTime(calendar.getTime());
                calendar2.set(5, 1);
                calendar.getTime();
                calendar2.add(2, 1);
                calendar2.add(5, -1);
                Date time = calendar2.getTime();
                calendar2.set(5, 1);
                while (calendar2.getTimeInMillis() <= time.getTime()) {
                    if (calendar2.get(5) == 1) {
                        switch (calendar2.get(7)) {
                            case 2:
                                m38045c(arrayList, 1, c35141b.m139349g());
                                break;
                            case 3:
                                m38045c(arrayList, 2, c35141b.m139349g());
                                break;
                            case 4:
                                m38045c(arrayList, 3, c35141b.m139349g());
                                break;
                            case 5:
                                m38045c(arrayList, 4, c35141b.m139349g());
                                break;
                            case 6:
                                m38045c(arrayList, 5, c35141b.m139349g());
                                break;
                            case 7:
                                m38045c(arrayList, 6, c35141b.m139349g());
                                break;
                        }
                    }
                    C35141b c35141b2 = new C35141b();
                    c35141b2.m139350h(calendar2.getTime());
                    c35141b2.m139351i(calendar2.get(5) + "");
                    c35141b2.m139354n(c35141b.m139349g());
                    arrayList.add(c35141b2);
                    if (calendar2.getTimeInMillis() == time.getTime()) {
                        switch (calendar2.get(7)) {
                            case 1:
                                m38045c(arrayList, 6, c35141b.m139349g());
                                break;
                            case 2:
                                m38045c(arrayList, 5, c35141b.m139349g());
                                break;
                            case 3:
                                m38045c(arrayList, 4, c35141b.m139349g());
                                break;
                            case 4:
                                m38045c(arrayList, 3, c35141b.m139349g());
                                break;
                            case 5:
                                m38045c(arrayList, 2, c35141b.m139349g());
                                break;
                            case 6:
                                m38045c(arrayList, 1, c35141b.m139349g());
                                break;
                        }
                    }
                    calendar2.add(5, 1);
                }
                calendar.add(2, 1);
            }
            return arrayList;
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f33244h, "error ", e11);
            return arrayList;
        }
    }

    /* renamed from: h */
    public final String m38049h(String mWay) {
        return "1".equals(mWay) ? "天" : "2".equals(mWay) ? "一" : "3".equals(mWay) ? "二" : "4".equals(mWay) ? "三" : "5".equals(mWay) ? "四" : "6".equals(mWay) ? "五" : "7".equals(mWay) ? "六" : mWay;
    }

    /* renamed from: k */
    public final void m38052k(C35141b dateBean, C35141b endDate) {
        if (dateBean == null) {
            return;
        }
        dateBean.m139352j(C35141b.f132699h);
        this.f33247c = dateBean;
        InterfaceC9946b interfaceC9946b = this.f33249e;
        if (interfaceC9946b != null) {
            interfaceC9946b.mo38061a(dateBean.m139345a(), endDate == null ? null : endDate.m139345a());
        }
    }

    /* renamed from: l */
    public final void m38053l(C35141b dateBean) {
        if (dateBean == null) {
            return;
        }
        dateBean.m139352j(C35141b.f132701j);
        this.f33247c = dateBean;
        this.f33248d = dateBean;
        InterfaceC9946b interfaceC9946b = this.f33249e;
        if (interfaceC9946b != null) {
            interfaceC9946b.mo38061a(dateBean.m139345a(), dateBean.m139345a());
        }
    }

    /* renamed from: m */
    public final void m38054m(C35141b startDate, C35141b dateBean) {
        if (dateBean == null) {
            return;
        }
        dateBean.m139352j(C35141b.f132700i);
        this.f33248d = dateBean;
        m38056o();
        InterfaceC9946b interfaceC9946b = this.f33249e;
        if (interfaceC9946b != null) {
            interfaceC9946b.mo38061a(startDate == null ? null : startDate.m139345a(), dateBean.m139345a());
        }
    }

    /* renamed from: n */
    public CalendarView m38055n(Date startDate, Date endDate) {
        this.f33250f = startDate;
        this.f33251g = endDate;
        this.f33246b.f33252a.addAll(m38048f(startDate, endDate));
        if (this.f33246b.getItemCount() - 1 >= 0) {
            this.f33245a.scrollToPosition(this.f33246b.getItemCount() - 1);
        }
        return this;
    }

    /* renamed from: o */
    public final void m38056o() {
        C35141b c35141b;
        if (this.f33248d == null || (c35141b = this.f33247c) == null) {
            return;
        }
        int iIndexOf = this.f33246b.f33252a.indexOf(this.f33248d);
        for (int iIndexOf2 = this.f33246b.f33252a.indexOf(c35141b) + 1; iIndexOf2 < iIndexOf; iIndexOf2++) {
            C35141b c35141b2 = this.f33246b.f33252a.get(iIndexOf2);
            if (!TextUtils.isEmpty(c35141b2.m139346b())) {
                c35141b2.m139352j(C35141b.f132702k);
            }
        }
    }

    public void setOnDateSelected(InterfaceC9946b onDateSelected) {
        this.f33249e = onDateSelected;
    }

    public CalendarView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m38050i(context);
    }

    /* renamed from: i */
    public final void m38050i(Context context) {
        addView(LayoutInflater.from(context).inflate(C8207R.layout.item_calendar, (ViewGroup) this, false));
        this.f33245a = (RecyclerView) findViewById(C8207R.id.recyclerView);
        this.f33246b = new CalendarAdapter();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, 7);
        gridLayoutManager.setSpanSizeLookup(new C9945a());
        this.f33245a.setLayoutManager(gridLayoutManager);
        this.f33245a.setAdapter(this.f33246b);
        this.f33246b.m38059p(new CalendarAdapter.InterfaceC9944c() { // from class: jf.a
            @Override // com.chaoxing.mobile.chat.ui.picker.CalendarView.CalendarAdapter.InterfaceC9944c
            /* renamed from: a */
            public final void mo38060a(View view, int i11) {
                CalendarView calendarView = this.f132696a;
                calendarView.m38051j(calendarView.f33246b.f33252a.get(i11));
            }
        });
    }

    /* renamed from: j */
    public final void m38051j(C35141b dateBean) {
        if (dateBean.m139348d() != C35141b.f132698g && !TextUtils.isEmpty(dateBean.m139346b()) && m38044g(dateBean) < 1) {
            C35141b c35141b = this.f33247c;
            if (c35141b == null) {
                m38046d();
                m38052k(dateBean, this.f33248d);
            } else {
                C35141b c35141b2 = this.f33248d;
                if (c35141b2 == null) {
                    if (c35141b == dateBean) {
                        m38053l(dateBean);
                    } else if (dateBean.m139345a().getTime() < this.f33247c.m139345a().getTime()) {
                        this.f33247c.m139352j(C35141b.f132703l);
                        m38052k(dateBean, this.f33248d);
                    } else {
                        m38054m(this.f33247c, dateBean);
                    }
                } else if (c35141b != null && c35141b2 != null) {
                    if (dateBean.f132705b == C35141b.f132701j) {
                        c35141b.m139352j(C35141b.f132703l);
                        this.f33247c = null;
                        m38054m(null, dateBean);
                    } else {
                        m38047e();
                        m38046d();
                        m38052k(dateBean, null);
                    }
                }
            }
            this.f33246b.notifyDataSetChanged();
        }
    }
}
