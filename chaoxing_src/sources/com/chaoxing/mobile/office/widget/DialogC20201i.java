package com.chaoxing.mobile.office.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.apiresponse.AttendanceRulesBean;
import com.chaoxing.mobile.office.bean.AttendanceScheduleGroup;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.util.C22766f;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.office.widget.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC20201i extends Dialog implements View.OnClickListener {

    /* renamed from: j */
    public static final String f74450j = "emptyObjName";

    /* renamed from: k */
    public static final int f74451k = 7;

    /* renamed from: a */
    public TextView f74452a;

    /* renamed from: b */
    public TextView f74453b;

    /* renamed from: c */
    public LinearLayout f74454c;

    /* renamed from: d */
    public final Context f74455d;

    /* renamed from: e */
    public ScrollView f74456e;

    /* renamed from: f */
    public int f74457f;

    /* renamed from: g */
    public final AttendanceRulesBean f74458g;

    /* renamed from: h */
    public final List<String> f74459h;

    /* renamed from: i */
    public final List<AttendanceScheduleGroup> f74460i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.i$b */
    public static class b {

        /* renamed from: a */
        public final Context f74461a;

        /* renamed from: b */
        public AttendanceRulesBean f74462b;

        /* renamed from: b */
        public DialogC20201i m80036b() {
            return new DialogC20201i(this.f74461a, this);
        }

        /* renamed from: c */
        public b m80037c(AttendanceRulesBean attendanceRulesBean) {
            this.f74462b = attendanceRulesBean;
            return this;
        }

        public b(Context context) {
            this.f74461a = context;
        }
    }

    public DialogC20201i(@NonNull Context context, b builder) {
        super(context, C8207R.style.wifipunch_dialog_style);
        this.f74459h = new ArrayList();
        this.f74460i = new ArrayList(7);
        this.f74455d = context;
        this.f74458g = builder.f74462b;
    }

    /* renamed from: b */
    public final List<AttendanceScheduleGroup> m80028b() {
        AttendanceScheduleGroup attendanceScheduleGroup = this.f74460i.get(0);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.f74460i.size(); i11++) {
            AttendanceScheduleGroup attendanceScheduleGroup2 = this.f74460i.get(i11);
            if (attendanceScheduleGroup != null && attendanceScheduleGroup.equals(attendanceScheduleGroup2)) {
                arrayList.add(attendanceScheduleGroup2);
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public final void m80032f() {
        if (C22766f.m91330a(this.f74459h)) {
            return;
        }
        this.f74454c.setVisibility(0);
        this.f74453b.setVisibility(0);
        this.f74454c.removeAllViews();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f74456e.getLayoutParams();
        layoutParams.height = (this.f74455d.getResources().getDisplayMetrics().heightPixels / 2) - ((93 * this.f74457f) + 1);
        this.f74456e.setLayoutParams(layoutParams);
        for (int i11 = 0; i11 < this.f74459h.size(); i11++) {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            TextView textView = new TextView(getContext());
            textView.setTextSize(13.0f);
            textView.setTextColor(Color.parseColor("#666666"));
            textView.setText(this.f74459h.get(i11));
            if (i11 != this.f74459h.size() - 1) {
                marginLayoutParams.setMargins(0, 0, 0, this.f74457f * 20);
                textView.setLayoutParams(marginLayoutParams);
            }
            this.f74454c.addView(textView);
        }
    }

    /* renamed from: g */
    public final void m80033g() {
        AttendanceRulesBean attendanceRulesBean = this.f74458g;
        if (attendanceRulesBean == null || C22766f.m91330a(attendanceRulesBean.getAttendScheduleGroup())) {
            return;
        }
        for (int i11 = 0; i11 < 7; i11++) {
            AttendanceScheduleGroup attendanceScheduleGroup = new AttendanceScheduleGroup();
            attendanceScheduleGroup.setIndex(i11);
            attendanceScheduleGroup.setName(f74450j);
            this.f74460i.add(attendanceScheduleGroup);
        }
        List<AttendanceScheduleGroup> attendScheduleGroup = this.f74458g.getAttendScheduleGroup();
        for (int i12 = 0; i12 < attendScheduleGroup.size(); i12++) {
            AttendanceScheduleGroup attendanceScheduleGroup2 = attendScheduleGroup.get(i12);
            if (attendanceScheduleGroup2.getIndex() != -1) {
                this.f74460i.set(attendanceScheduleGroup2.getIndex(), attendanceScheduleGroup2);
            }
        }
        m80027a();
    }

    /* renamed from: h */
    public final void m80034h() {
        this.f74457f = (int) (this.f74455d.getResources().getDisplayMetrics().density + 0.5f);
        Window window = getWindow();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) this.f74455d).getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (C22766f.m91330a(this.f74459h)) {
                attributes.height = -2;
            } else {
                attributes.height = displayMetrics.heightPixels / 2;
            }
            window.setAttributes(attributes);
        }
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        this.f74452a = (TextView) findViewById(C8207R.id.iKnowTv);
        this.f74453b = (TextView) findViewById(C8207R.id.workTimeLabel);
        this.f74456e = (ScrollView) findViewById(C8207R.id.contentSV);
        this.f74454c = (LinearLayout) findViewById(C8207R.id.attGroupInfoLayout);
        this.f74452a.setOnClickListener(this);
        TextView textView = (TextView) findViewById(C8207R.id.attNameTv);
        AttendanceRulesBean attendanceRulesBean = this.f74458g;
        if (attendanceRulesBean != null && !C22766f.m91330a(attendanceRulesBean.getAttendScheduleGroup())) {
            textView.setText(this.f74458g.getAttendScheduleGroup().get(0).getGroupName());
        }
        m80033g();
        m80032f();
    }

    /* renamed from: a */
    public final void m80027a() {
        List<AttendanceScheduleGroup> listM80028b = m80028b();
        if (listM80028b.get(0).getName().equalsIgnoreCase(f74450j)) {
            this.f74459h.add(m80029c(listM80028b));
        } else {
            this.f74459h.add(m80031e(listM80028b));
        }
        this.f74460i.removeAll(listM80028b);
        if (!this.f74460i.isEmpty()) {
            m80027a();
        }
    }

    /* renamed from: c */
    public final String m80029c(List<AttendanceScheduleGroup> list) {
        if (C22766f.m91330a(list)) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            int index = list.get(i11).getIndex();
            if (i11 == 0) {
                sb2.append(getContext().getResources().getString(C8207R.string.week));
                sb2.append(m80030d(index));
            } else {
                sb2.append("、");
                sb2.append(m80030d(index));
            }
        }
        sb2.append("\n");
        sb2.append(getContext().getResources().getString(C8207R.string.rest));
        return sb2.toString();
    }

    /* renamed from: d */
    public final String m80030d(int i11) throws Resources.NotFoundException {
        String[] stringArray = getContext().getResources().getStringArray(C8207R.array.week_day_title);
        if (i11 >= 0 && i11 <= stringArray.length - 1) {
            return stringArray[i11];
        }
        return "";
    }

    /* renamed from: e */
    public final String m80031e(List<AttendanceScheduleGroup> list) {
        if (C22766f.m91330a(list)) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        AttendanceScheduleGroup attendanceScheduleGroup = list.get(0);
        for (int i11 = 0; i11 < list.size(); i11++) {
            AttendanceScheduleGroup attendanceScheduleGroup2 = list.get(i11);
            if (i11 == 0) {
                sb2.append(getContext().getResources().getString(C8207R.string.week));
                sb2.append(m80030d(attendanceScheduleGroup2.getIndex()));
            } else {
                sb2.append("、");
                sb2.append(m80030d(attendanceScheduleGroup2.getIndex()));
            }
        }
        if (attendanceScheduleGroup.getScheduleNum() == 4) {
            sb2.append("\n");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getStartTime()));
            sb2.append("—");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getEndTime()));
            sb2.append(" ");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getSecondStartTime()));
            sb2.append("—");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getSecondEndTime()));
            sb2.append("\n");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getThirdStartTime()));
            sb2.append("—");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getThirdEndTime()));
            sb2.append(" ");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getFourthStartTime()));
            sb2.append("—");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getFourthEndTime()));
        } else if (attendanceScheduleGroup.getScheduleNum() == 3) {
            sb2.append("\n");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getStartTime()));
            sb2.append("—");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getEndTime()));
            sb2.append(" ");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getSecondStartTime()));
            sb2.append("—");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getSecondEndTime()));
            sb2.append("\n");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getThirdStartTime()));
            sb2.append("—");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getThirdEndTime()));
        } else if (attendanceScheduleGroup.getScheduleNum() == 2) {
            sb2.append("\n");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getStartTime()));
            sb2.append("—");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getEndTime()));
            sb2.append(" ");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getSecondStartTime()));
            sb2.append("—");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getSecondEndTime()));
        } else {
            sb2.append("\n");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getStartTime()));
            sb2.append("—");
            sb2.append(C20143w1.m79493j(attendanceScheduleGroup.getEndTime()));
        }
        return sb2.toString();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f74452a) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.attendance_group_dialog);
        m80034h();
    }
}
