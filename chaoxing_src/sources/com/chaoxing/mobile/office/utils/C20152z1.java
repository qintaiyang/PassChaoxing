package com.chaoxing.mobile.office.utils;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.apiresponse.AttendanceRulesBean;
import com.chaoxing.mobile.office.bean.AttendanceRules;
import com.chaoxing.mobile.office.bean.StatisticsFilterBean;
import com.chaoxing.mobile.office.widget.AttendanceGroupSelectLayout;
import com.chaoxing.mobile.office.widget.DialogC20201i;
import com.chaoxing.mobile.office.widget.DialogC20205k;
import com.chaoxing.mobile.office.widget.DialogC20229w;
import com.chaoxing.mobile.office.widget.DialogC20234y0;
import com.chaoxing.mobile.office.widget.DialogC20236z0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.z1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20152z1 {

    /* renamed from: a */
    public final List<Dialog> f73978a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.utils.z1$b */
    public static final class b {

        /* renamed from: a */
        public static final C20152z1 f73979a = new C20152z1();
    }

    public C20152z1() {
        this.f73978a = new ArrayList();
    }

    /* renamed from: a */
    public void m79535a(Dialog dialog) {
        this.f73978a.add(dialog);
    }

    /* renamed from: b */
    public void m79536b() {
        for (Dialog dialog : this.f73978a) {
            if (dialog != null && dialog.isShowing()) {
                dialog.dismiss();
            }
        }
        this.f73978a.clear();
    }

    /* renamed from: d */
    public void m79537d(Context context, AttendanceRulesBean attendanceRulesBean) {
        DialogC20201i dialogC20201iM80036b = new DialogC20201i.b(context).m80037c(attendanceRulesBean).m80036b();
        dialogC20201iM80036b.show();
        this.f73978a.add(dialogC20201iM80036b);
    }

    /* renamed from: e */
    public void m79538e(Context context, List<AttendanceRules> list, int groupId, AttendanceGroupSelectLayout.InterfaceC20161a onAttendanceGroupSelectListener) {
        DialogC20205k dialogC20205k = new DialogC20205k(context, list, groupId, onAttendanceGroupSelectListener);
        dialogC20205k.show();
        this.f73978a.add(dialogC20205k);
    }

    /* renamed from: f */
    public void m79539f(Context context, String message, View.OnClickListener onClickListener) {
        DialogC20234y0 dialogC20234y0M80126h = new DialogC20234y0.b(context).m80128j(message).m80127i(true).m80133o(context.getResources().getString(C8207R.string.go_to_collect)).m80130l(onClickListener).m80126h();
        dialogC20234y0M80126h.show();
        this.f73978a.add(dialogC20234y0M80126h);
    }

    /* renamed from: g */
    public void m79540g(Context context, String message, View.OnClickListener onClickListener) {
        DialogC20234y0 dialogC20234y0M80126h = new DialogC20234y0.b(context).m80128j(message).m80127i(true).m80130l(onClickListener).m80126h();
        dialogC20234y0M80126h.show();
        this.f73978a.add(dialogC20234y0M80126h);
    }

    /* renamed from: h */
    public void m79541h(Context context, String message, boolean showCancel, View.OnClickListener onClickListener, View.OnClickListener onCancelListener) {
        DialogC20234y0 dialogC20234y0M80126h = new DialogC20234y0.b(context).m80128j(message).m80127i(true).m80132n(showCancel).m80130l(onClickListener).m80129k(onCancelListener).m80126h();
        dialogC20234y0M80126h.show();
        this.f73978a.add(dialogC20234y0M80126h);
    }

    /* renamed from: i */
    public void m79542i(Context context, List<StatisticsFilterBean> beanList) {
        DialogC20229w dialogC20229w = new DialogC20229w(context, beanList);
        dialogC20229w.show();
        this.f73978a.add(dialogC20229w);
    }

    /* renamed from: j */
    public void m79543j(Context context, String message) {
        DialogC20234y0 dialogC20234y0M80126h = new DialogC20234y0.b(context).m80128j(message).m80126h();
        dialogC20234y0M80126h.show();
        this.f73978a.add(dialogC20234y0M80126h);
    }

    /* renamed from: k */
    public void m79544k(Context context, int duty, long punchTime) {
        DialogC20236z0 dialogC20236z0M80139e = new DialogC20236z0.b(context).m80142h(C20143w1.m79500q(punchTime)).m80140f(duty == 1).m80141g(null).m80139e();
        dialogC20236z0M80139e.show();
        this.f73978a.add(dialogC20236z0M80139e);
    }

    /* renamed from: l */
    public void m79545l(Context context, int duty, long punchTime, String punchName) {
        DialogC20236z0 dialogC20236z0M80139e = new DialogC20236z0.b(context).m80142h(C20143w1.m79500q(punchTime)).m80140f(duty == 1).m80141g(punchName).m80139e();
        dialogC20236z0M80139e.show();
        this.f73978a.add(dialogC20236z0M80139e);
    }

    /* renamed from: m */
    public void m79546m(Context context, String message) {
        DialogC20234y0 dialogC20234y0M80126h = new DialogC20234y0.b(context).m80128j(message).m80131m(true).m80126h();
        dialogC20234y0M80126h.show();
        this.f73978a.add(dialogC20234y0M80126h);
    }

    /* renamed from: c */
    public static C20152z1 m79534c() {
        return b.f73979a;
    }
}
