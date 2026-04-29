package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.AttendanceRules;
import com.chaoxing.mobile.office.utils.C20152z1;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AttendanceGroupSelectLayout extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public TextView f74034a;

    /* renamed from: b */
    public InterfaceC20161a f74035b;

    /* renamed from: c */
    public int f74036c;

    /* renamed from: d */
    public String f74037d;

    /* renamed from: e */
    public List<AttendanceRules> f74038e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.AttendanceGroupSelectLayout$a */
    public interface InterfaceC20161a {
        /* renamed from: a */
        void mo79641a(int id2, String name);
    }

    public AttendanceGroupSelectLayout(Context context) {
        this(context, null);
    }

    public AttendanceGroupSelectLayout(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public void m79639b(int id2, String name, List<AttendanceRules> list) {
        this.f74036c = id2;
        if (!C26117w.m106865q(name)) {
            this.f74034a.setText(name);
        }
        this.f74038e = list;
    }

    public int getAttendanceGroupID() {
        return this.f74036c;
    }

    public void setAttendanceGroupID(int attendanceGroupID) {
        this.f74036c = attendanceGroupID;
    }

    public void setOnAttendanceGroupSelectListener(InterfaceC20161a onAttendanceGroupSelectListener) {
        this.f74035b = onAttendanceGroupSelectListener;
    }

    public void setText(String text) {
        this.f74034a.setText(text);
    }

    public AttendanceGroupSelectLayout(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f74036c = -1;
        this.f74037d = "";
        this.f74038e = new ArrayList();
        m79638a();
    }

    /* renamed from: a */
    public final void m79638a() {
        View.inflate(getContext(), C8207R.layout.item_attendance_group_select, this);
        setOrientation(1);
        TextView textView = (TextView) findViewById(C8207R.id.chooseAttendanceGroupTv);
        this.f74034a = textView;
        textView.setOnClickListener(this);
    }

    /* renamed from: c */
    public final void m79640c() {
        C20152z1.m79534c().m79538e(getContext(), this.f74038e, this.f74036c, this.f74035b);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f74034a) {
            m79640c();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public void setAttendanceGroupName(String name) {
        if (!C26117w.m106865q(name)) {
            this.f74034a.setText(name);
        }
    }
}
