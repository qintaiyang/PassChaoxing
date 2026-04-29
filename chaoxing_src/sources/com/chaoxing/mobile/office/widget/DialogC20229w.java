package com.chaoxing.mobile.office.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.C19923b0;
import com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsFiltersAdapter;
import com.chaoxing.mobile.office.bean.StatisticsFilterBean;
import com.chaoxing.mobile.office.utils.AbstractViewOnClickListenerC20080b1;
import com.chaoxing.mobile.office.utils.AttendanceContext;
import com.chaoxing.mobile.util.C22766f;
import com.yanzhenjie.recyclerview.SwipeRecyclerView2;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.widget.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC20229w extends Dialog {

    /* renamed from: a */
    public AppCompatTextView f74550a;

    /* renamed from: b */
    public DailyStatisticsFiltersAdapter f74551b;

    /* renamed from: c */
    public final List<StatisticsFilterBean> f74552c;

    /* renamed from: d */
    public final AbstractViewOnClickListenerC20080b1 f74553d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.w$a */
    public class a extends AbstractViewOnClickListenerC20080b1 {
        public a() {
        }

        @Override // com.chaoxing.mobile.office.utils.AbstractViewOnClickListenerC20080b1
        /* renamed from: a */
        public void mo78339a(View v11) {
            if (v11 == DialogC20229w.this.f74550a) {
                if (DialogC20229w.this.f74551b.m78558p().size() <= 0) {
                    C6518a.m23606k(DialogC20229w.this.getContext(), "请选择统计项").m23623s();
                } else {
                    EventBus.getDefault().post(new C19923b0(DialogC20229w.this.f74551b.m78558p()));
                    DialogC20229w.this.dismiss();
                }
            }
        }
    }

    public DialogC20229w(@NonNull Context context, List<StatisticsFilterBean> filterBeans) {
        super(context, C8207R.style.abnormal_dialog_style);
        this.f74553d = new a();
        this.f74552c = filterBeans;
    }

    /* renamed from: a */
    public static /* synthetic */ void m80076a(DialogC20229w dialogC20229w, int i11) {
        StatisticsFilterBean statisticsFilterBeanM78557o = dialogC20229w.f74551b.m78557o(i11);
        if (statisticsFilterBeanM78557o.getSelect() == 1) {
            statisticsFilterBeanM78557o.setSelect(0);
        } else {
            statisticsFilterBeanM78557o.setSelect(1);
        }
        dialogC20229w.f74551b.notifyItemChanged(i11);
    }

    /* renamed from: d */
    public final List<StatisticsFilterBean> m80079d() {
        List<StatisticsFilterBean> listValueOf = AttendanceContext.DailyFilterOptionEnum.valueOf();
        if (!C22766f.m91330a(listValueOf)) {
            Iterator<StatisticsFilterBean> it = listValueOf.iterator();
            while (it.hasNext()) {
                it.next().setSelect(0);
            }
        }
        if (C22766f.m91330a(this.f74552c)) {
            Iterator<StatisticsFilterBean> it2 = listValueOf.iterator();
            while (it2.hasNext()) {
                it2.next().setSelect(1);
            }
        }
        if (!C22766f.m91330a(this.f74552c) && !C22766f.m91330a(listValueOf)) {
            for (StatisticsFilterBean statisticsFilterBean : this.f74552c) {
                Iterator<StatisticsFilterBean> it3 = listValueOf.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        StatisticsFilterBean next = it3.next();
                        if (statisticsFilterBean.getSeq() == next.getSeq()) {
                            next.setSelect(1);
                            break;
                        }
                    }
                }
            }
        }
        return listValueOf;
    }

    /* renamed from: e */
    public final void m80080e() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.width = -1;
            window.setAttributes(attributes);
        }
        setCanceledOnTouchOutside(true);
        SwipeRecyclerView2 swipeRecyclerView2 = (SwipeRecyclerView2) findViewById(C8207R.id.recyclerView);
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(C8207R.id.confirmTv);
        this.f74550a = appCompatTextView;
        appCompatTextView.setOnClickListener(this.f74553d);
        swipeRecyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        DailyStatisticsFiltersAdapter dailyStatisticsFiltersAdapter = new DailyStatisticsFiltersAdapter(m80079d());
        this.f74551b = dailyStatisticsFiltersAdapter;
        dailyStatisticsFiltersAdapter.m78559q(new DailyStatisticsFiltersAdapter.InterfaceC19869c() { // from class: com.chaoxing.mobile.office.widget.v
            @Override // com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsFiltersAdapter.InterfaceC19869c
            /* renamed from: a */
            public final void mo78563a(int i11) {
                DialogC20229w.m80076a(this.f74547a, i11);
            }
        });
        swipeRecyclerView2.setAdapter(this.f74551b);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.attendance_daily_stcts_filters_dialog);
        m80080e();
    }
}
