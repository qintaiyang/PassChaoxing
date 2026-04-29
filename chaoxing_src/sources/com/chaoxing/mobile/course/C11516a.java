package com.chaoxing.mobile.course;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import androidx.appcompat.app.AlertDialog;
import com.chaoxing.fanya.aphone.p212ui.course.StudentCourseActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8115p;
import com.chaoxing.library.app.FragmentContainerActivity;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.SmartAssistantFloatWindow;
import com.chaoxing.mobile.course.p225ui.TeacherUnitActivity;
import com.chaoxing.mobile.fanya.p229ui.TeacherCourseActivity;
import com.chaoxing.mobile.robot.RobotActivity;
import com.chaoxing.study.account.AccountManager;
import ga.C33328b;
import ie.C33967m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11516a {

    /* renamed from: e */
    public static C11516a f39521e;

    /* renamed from: a */
    public SmartAssistantFloatWindow f39522a;

    /* renamed from: b */
    public Context f39523b;

    /* renamed from: c */
    public boolean f39524c = false;

    /* renamed from: d */
    public InterfaceC8103d f39525d = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.a$a */
    public class a implements SmartAssistantFloatWindow.InterfaceC11515e {
        public a() {
        }

        @Override // com.chaoxing.mobile.course.SmartAssistantFloatWindow.InterfaceC11515e
        /* renamed from: a */
        public void mo44196a() throws Resources.NotFoundException {
            C11516a.this.f39524c = true;
            C11516a.this.f39522a.m44190f();
        }

        @Override // com.chaoxing.mobile.course.SmartAssistantFloatWindow.InterfaceC11515e
        /* renamed from: b */
        public void mo44197b() throws Resources.NotFoundException {
            C11516a.this.f39524c = true;
            C11516a.this.m44208k();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.a$b */
    public class b extends C8115p {
        public b() {
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) throws Resources.NotFoundException {
            if (C11516a.this.f39522a != null) {
                if (((activity instanceof FragmentContainerActivity) || (activity instanceof TeacherUnitActivity) || (activity instanceof StudentCourseActivity) || (activity instanceof TeacherCourseActivity)) && !C11516a.this.f39524c) {
                    C11516a.this.f39522a.m44195k();
                }
            }
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) throws Resources.NotFoundException {
            if (C11516a.this.f39522a != null) {
                C11516a.this.f39522a.m44190f();
            }
        }
    }

    /* renamed from: m */
    public final void m44210m() throws Resources.NotFoundException {
        this.f39524c = false;
        this.f39522a.m44195k();
    }

    /* renamed from: g */
    public static C11516a m44203g() {
        if (f39521e == null) {
            synchronized (C11516a.class) {
                try {
                    if (f39521e == null) {
                        f39521e = new C11516a();
                    }
                } finally {
                }
            }
        }
        return f39521e;
    }

    /* renamed from: f */
    public void m44204f() {
        SmartAssistantFloatWindow smartAssistantFloatWindow = this.f39522a;
        if (smartAssistantFloatWindow != null) {
            smartAssistantFloatWindow.m44194j();
            this.f39522a = null;
            C8104e.m30969l().m30988v(this.f39525d);
        }
        f39521e = null;
        this.f39523b = null;
    }

    /* renamed from: h */
    public void m44205h() throws Resources.NotFoundException {
        SmartAssistantFloatWindow smartAssistantFloatWindow = this.f39522a;
        if (smartAssistantFloatWindow != null) {
            smartAssistantFloatWindow.m44190f();
        }
    }

    /* renamed from: i */
    public boolean m44206i(Context context) {
        return C33967m.m137200g(context, AccountManager.m97946E().m97969F().getPuid() + "course_assistant", false);
    }

    /* renamed from: j */
    public boolean m44207j() {
        SmartAssistantFloatWindow smartAssistantFloatWindow = this.f39522a;
        if (smartAssistantFloatWindow != null) {
            return smartAssistantFloatWindow.m44192h();
        }
        return false;
    }

    /* renamed from: k */
    public final void m44208k() throws Resources.NotFoundException {
        Intent intent = new Intent(this.f39523b, (Class<?>) RobotActivity.class);
        intent.setFlags(268435456);
        this.f39523b.startActivity(intent);
        m44205h();
    }

    /* renamed from: l */
    public void m44209l(final Activity activity) {
        this.f39523b = activity;
        if (!C33328b.m135101a(activity)) {
            new AlertDialog.Builder(this.f39523b).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: jg.g
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    Activity activity2 = activity;
                    activity2.startActivity(C33328b.m135102b(activity2));
                }
            }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, (DialogInterface.OnClickListener) null).setCancelable(false).show();
            return;
        }
        C8104e.m30969l().m30971d(this.f39525d);
        if (this.f39522a == null) {
            SmartAssistantFloatWindow smartAssistantFloatWindow = new SmartAssistantFloatWindow(this.f39523b);
            this.f39522a = smartAssistantFloatWindow;
            smartAssistantFloatWindow.setup(true);
            m44210m();
        } else {
            m44210m();
        }
        this.f39522a.setOnClickListener(new a());
    }
}
