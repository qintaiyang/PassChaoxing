package com.chaoxing.mobile.office.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.AddAttendanceWiFiActivity;
import com.chaoxing.mobile.office.RemindSettingActivity;
import com.chaoxing.mobile.office.WiFiPunchMainActivity;
import com.chaoxing.mobile.office.attendance.statistics.AttendanceStatisticsActivity;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20089e1;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.reader.util.C23881f;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchTopTitleLayout extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public AppCompatTextView f74308a;

    /* renamed from: b */
    public TextView f74309b;

    /* renamed from: c */
    public ImageView f74310c;

    /* renamed from: d */
    public ImageView f74311d;

    /* renamed from: e */
    public boolean f74312e;

    /* renamed from: f */
    public boolean f74313f;

    /* renamed from: g */
    public boolean f74314g;

    public PunchTopTitleLayout(Context context) {
        this(context, null);
    }

    public PunchTopTitleLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: g */
    public boolean m79917g() {
        return this.f74312e;
    }

    public View getLeftView() {
        return this.f74308a;
    }

    public View getRightView() {
        return this.f74310c;
    }

    /* renamed from: h */
    public PunchTopTitleLayout m79918h() {
        this.f74308a.setOnClickListener(this);
        return this;
    }

    /* renamed from: i */
    public PunchTopTitleLayout m79919i(boolean admin) {
        this.f74312e = admin;
        return this;
    }

    /* renamed from: j */
    public PunchTopTitleLayout m79920j(boolean isLoaded) {
        this.f74314g = isLoaded;
        return this;
    }

    /* renamed from: k */
    public PunchTopTitleLayout m79921k(int visible) {
        this.f74311d.setVisibility(visible);
        return this;
    }

    /* renamed from: l */
    public PunchTopTitleLayout m79922l(int resId) {
        this.f74310c.setImageResource(resId);
        return this;
    }

    /* renamed from: m */
    public PunchTopTitleLayout m79923m(int dp2) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f74310c.getLayoutParams();
        if (dp2 > 0) {
            float f11 = dp2;
            layoutParams.height = (int) (getContext().getResources().getDisplayMetrics().density * f11);
            layoutParams.width = (int) (f11 * getContext().getResources().getDisplayMetrics().density);
        } else {
            layoutParams.height = -2;
            layoutParams.width = -2;
        }
        this.f74310c.setLayoutParams(layoutParams);
        return this;
    }

    /* renamed from: n */
    public PunchTopTitleLayout m79924n(int visible) {
        this.f74310c.setVisibility(visible);
        return this;
    }

    /* renamed from: o */
    public PunchTopTitleLayout m79925o(int resId) {
        this.f74309b.setText(getContext().getResources().getString(resId));
        return this;
    }

    /* renamed from: p */
    public PunchTopTitleLayout m79926p(String text) {
        this.f74309b.setText(text);
        return this;
    }

    public void setHasAttendanceRules(boolean hasAttendanceRules) {
        this.f74313f = hasAttendanceRules;
    }

    public PunchTopTitleLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m79916f();
    }

    /* renamed from: a */
    public static /* synthetic */ void m79911a(PunchTopTitleLayout punchTopTitleLayout, PopupWindow popupWindow, View view) {
        punchTopTitleLayout.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        popupWindow.dismiss();
        punchTopTitleLayout.getContext().startActivity(new Intent(punchTopTitleLayout.getContext(), (Class<?>) AttendanceStatisticsActivity.class));
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: b */
    public static /* synthetic */ void m79912b(PunchTopTitleLayout punchTopTitleLayout, PopupWindow popupWindow, View view) {
        punchTopTitleLayout.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        popupWindow.dismiss();
        punchTopTitleLayout.getContext().startActivity(new Intent(punchTopTitleLayout.getContext(), (Class<?>) AddAttendanceWiFiActivity.class));
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: c */
    public static /* synthetic */ void m79913c(PunchTopTitleLayout punchTopTitleLayout, PopupWindow popupWindow, View view) {
        punchTopTitleLayout.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (punchTopTitleLayout.f74314g) {
            popupWindow.dismiss();
            Intent intent = new Intent(punchTopTitleLayout.getContext(), (Class<?>) RemindSettingActivity.class);
            intent.putExtra("attendanceRules", punchTopTitleLayout.f74313f);
            punchTopTitleLayout.getContext().startActivity(intent);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: d */
    public static /* synthetic */ void m79914d(PunchTopTitleLayout punchTopTitleLayout, PopupWindow popupWindow, View view) {
        punchTopTitleLayout.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        popupWindow.dismiss();
        ((Activity) punchTopTitleLayout.getContext()).startActivityForResult(new Intent(punchTopTitleLayout.getContext(), (Class<?>) AttendanceBlueToothManagerActivity.class), WiFiPunchMainActivity.f73039o);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: e */
    public static /* synthetic */ void m79915e(PunchTopTitleLayout punchTopTitleLayout, PopupWindow popupWindow, View view) {
        punchTopTitleLayout.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        popupWindow.dismiss();
        C20077a2.m79222J(punchTopTitleLayout.getContext(), AccountManager.m97946E().m97969F(), C20143w1.m79479B());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: f */
    public final void m79916f() {
        View.inflate(getContext(), C8207R.layout.view_punch_top_title, this);
        this.f74308a = (AppCompatTextView) findViewById(C8207R.id.tvLeft);
        this.f74309b = (TextView) findViewById(C8207R.id.tvTitle);
        this.f74310c = (ImageView) findViewById(C8207R.id.ivRight);
        this.f74311d = (ImageView) findViewById(C8207R.id.redDotIv);
        this.f74310c.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f74308a) {
            ((Activity) getContext()).onBackPressed();
        } else if (v11 == this.f74310c) {
            m79927q();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: q */
    public void m79927q() {
        float f11;
        int i11;
        View viewInflate = View.inflate(getContext(), C8207R.layout.wifi_punch_menu_popupwindow, null);
        Context context = getContext();
        if (this.f74312e) {
            f11 = 119.0f;
        } else {
            f11 = 110.0f;
        }
        final PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, f11), -2);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.settingTv);
        TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.bluetoothSettingTv);
        ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.bluetoothSettingDividerIv);
        TextView textView3 = (TextView) viewInflate.findViewById(C8207R.id.shareTv);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(C8207R.id.remindLayout);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(C8207R.id.settingDividerIv);
        ImageView imageView3 = (ImageView) viewInflate.findViewById(C8207R.id.redDotIv);
        TextView textView4 = (TextView) viewInflate.findViewById(C8207R.id.entry_attendance);
        if (C20089e1.m79293t(getContext())) {
            i11 = 8;
        } else {
            i11 = 0;
        }
        imageView3.setVisibility(i11);
        if (this.f74312e) {
            textView.setVisibility(0);
            imageView2.setVisibility(0);
            textView2.setVisibility(0);
            imageView.setVisibility(0);
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.widget.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PunchTopTitleLayout.m79914d(this.f74508a, popupWindow, view);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.widget.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PunchTopTitleLayout.m79912b(this.f74527a, popupWindow, view);
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.widget.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PunchTopTitleLayout.m79915e(this.f74530a, popupWindow, view);
            }
        });
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.widget.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PunchTopTitleLayout.m79913c(this.f74533a, popupWindow, view);
            }
        });
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.widget.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PunchTopTitleLayout.m79911a(this.f74535a, popupWindow, view);
            }
        });
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(false);
        popupWindow.showAtLocation(this.f74310c, 8388661, 0, C23881f.m97044c(getContext(), 70));
    }
}
