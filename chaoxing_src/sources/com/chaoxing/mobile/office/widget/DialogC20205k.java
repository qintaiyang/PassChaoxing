package com.chaoxing.mobile.office.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsChooseAttendanceGroupAdapter;
import com.chaoxing.mobile.office.bean.AttendanceRules;
import com.chaoxing.mobile.office.utils.AbstractViewOnClickListenerC20080b1;
import com.chaoxing.mobile.office.widget.AttendanceGroupSelectLayout;
import com.chaoxing.mobile.util.C22766f;
import com.yanzhenjie.recyclerview.SwipeRecyclerView2;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.widget.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC20205k extends Dialog {

    /* renamed from: a */
    public AppCompatTextView f74466a;

    /* renamed from: b */
    public DailyStatisticsChooseAttendanceGroupAdapter f74467b;

    /* renamed from: c */
    public final List<AttendanceRules> f74468c;

    /* renamed from: d */
    public int f74469d;

    /* renamed from: e */
    public String f74470e;

    /* renamed from: f */
    public AttendanceGroupSelectLayout.InterfaceC20161a f74471f;

    /* renamed from: g */
    public final AbstractViewOnClickListenerC20080b1 f74472g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.k$a */
    public class a extends AbstractViewOnClickListenerC20080b1 {
        public a() {
        }

        @Override // com.chaoxing.mobile.office.utils.AbstractViewOnClickListenerC20080b1
        /* renamed from: a */
        public void mo78339a(View v11) {
            if (v11 == DialogC20205k.this.f74466a) {
                if (DialogC20205k.this.f74471f != null) {
                    DialogC20205k.this.f74471f.mo79641a(DialogC20205k.this.f74469d, DialogC20205k.this.f74470e);
                }
                DialogC20205k.this.dismiss();
            }
        }
    }

    public DialogC20205k(@NonNull Context context, List<AttendanceRules> list, int groupId, AttendanceGroupSelectLayout.InterfaceC20161a onAttendanceGroupSelectListener) {
        super(context, C8207R.style.abnormal_dialog_style);
        this.f74472g = new a();
        this.f74468c = new ArrayList(list);
        this.f74469d = groupId;
        this.f74470e = m80043f();
        this.f74471f = onAttendanceGroupSelectListener;
    }

    /* renamed from: a */
    public static /* synthetic */ void m80038a(DialogC20205k dialogC20205k, int i11) {
        AttendanceRules attendanceRulesM78549o = dialogC20205k.f74467b.m78549o(i11);
        dialogC20205k.f74469d = attendanceRulesM78549o.getId();
        dialogC20205k.f74470e = attendanceRulesM78549o.getName();
        dialogC20205k.f74467b.m78550p(dialogC20205k.f74469d);
        dialogC20205k.f74467b.notifyDataSetChanged();
    }

    /* renamed from: f */
    public final String m80043f() {
        if (C22766f.m91330a(this.f74468c)) {
            return "";
        }
        for (AttendanceRules attendanceRules : this.f74468c) {
            if (attendanceRules.getId() == this.f74469d) {
                return attendanceRules.getName();
            }
        }
        return "";
    }

    /* renamed from: g */
    public final void m80044g() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.width = -1;
            window.setAttributes(attributes);
        }
        setCanceledOnTouchOutside(true);
        SwipeRecyclerView2 swipeRecyclerView2 = (SwipeRecyclerView2) findViewById(C8207R.id.recyclerView);
        ((TextView) findViewById(C8207R.id.title)).setText(getContext().getResources().getString(C8207R.string.choose_attendance_group));
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(C8207R.id.confirmTv);
        this.f74466a = appCompatTextView;
        appCompatTextView.setOnClickListener(this.f74472g);
        swipeRecyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        DailyStatisticsChooseAttendanceGroupAdapter dailyStatisticsChooseAttendanceGroupAdapter = new DailyStatisticsChooseAttendanceGroupAdapter(this.f74468c, this.f74469d);
        this.f74467b = dailyStatisticsChooseAttendanceGroupAdapter;
        dailyStatisticsChooseAttendanceGroupAdapter.m78551q(new DailyStatisticsChooseAttendanceGroupAdapter.InterfaceC19866c() { // from class: com.chaoxing.mobile.office.widget.j
            @Override // com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsChooseAttendanceGroupAdapter.InterfaceC19866c
            /* renamed from: a */
            public final void mo78555a(int i11) {
                DialogC20205k.m80038a(this.f74464a, i11);
            }
        });
        swipeRecyclerView2.setAdapter(this.f74467b);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.attendance_daily_stcts_filters_dialog);
        m80044g();
    }
}
