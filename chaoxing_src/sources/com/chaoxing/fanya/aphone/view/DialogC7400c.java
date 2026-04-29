package com.chaoxing.fanya.aphone.view;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import bi.C2980e;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.p229ui.CreateClassActivity;
import com.chaoxing.mobile.fanya.p229ui.TeacherClassManagerActivity;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.group.p230ui.GroupScanInstructionsActivity;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.fanya.aphone.view.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DialogC7400c extends Dialog {

    /* renamed from: a */
    public Context f23540a;

    /* renamed from: b */
    public TextView f23541b;

    /* renamed from: c */
    public View f23542c;

    /* renamed from: d */
    public ImageView f23543d;

    /* renamed from: e */
    public com.chaoxing.core.widget.CircleProgressBar f23544e;

    /* renamed from: f */
    public TextView f23545f;

    /* renamed from: g */
    public View f23546g;

    /* renamed from: h */
    public TextView f23547h;

    /* renamed from: i */
    public ImageView f23548i;

    /* renamed from: j */
    public TextView f23549j;

    /* renamed from: k */
    public String f23550k;

    /* renamed from: l */
    public String f23551l;

    /* renamed from: m */
    public Course f23552m;

    /* renamed from: n */
    public TextView f23553n;

    /* renamed from: o */
    public View f23554o;

    /* renamed from: p */
    public CourseQrCode f23555p;

    /* renamed from: q */
    public h f23556q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.view.c$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC7400c.this.m27493w();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.view.c$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (DialogC7400c.this.f23556q != null) {
                DialogC7400c.this.f23556q.mo27498a();
            }
            DialogC7400c.this.m27483E();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.view.c$c */
    public class c implements Observer<Course> {
        public c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                DialogC7400c.this.f23552m = course;
                C13449m.m51832V(DialogC7400c.this.f23540a, DialogC7400c.this.f23552m, DialogC7400c.this.f23555p);
            }
            DialogC7400c.this.f23544e.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.view.c$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC7400c.this.m27488r();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.view.c$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC7400c.this.m27490t();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.view.c$f */
    public class f implements View.OnLongClickListener {
        public f() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            C26117w.m106850b(DialogC7400c.this.f23540a, DialogC7400c.this.f23541b.getText().toString().trim());
            C6518a.m23606k(DialogC7400c.this.f23540a, "邀请码已复制到粘贴板").m23623s();
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.view.c$g */
    public class g extends Thread {
        final /* synthetic */ String val$url;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.fanya.aphone.view.c$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ byte[] val$ss;

            public a(final byte[] val$ss) {
                this.val$ss = val$ss;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                DialogC7400c.this.f23544e.setVisibility(8);
                ComponentCallbacks2C5403c.m17354E(DialogC7400c.this.getContext()).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16002b).mo18272H0(true)).mo17510l(this.val$ss).m17547m1(DialogC7400c.this.f23543d);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public g(final String val$url) {
            this.val$url = val$url;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (C26119y.m106919e0(DialogC7400c.this.getContext())) {
                return;
            }
            try {
                DialogC7400c.this.f23543d.post(new a(C26107m.m106673f(this.val$url)));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.view.c$h */
    public interface h {
        /* renamed from: a */
        void mo27498a();
    }

    public DialogC7400c(Context context) {
        super(context, C8207R.style.customer_dialog);
        this.f23540a = context;
        m27492v();
    }

    /* renamed from: B */
    public void m27480B(h mOptionListener) {
        this.f23556q = mOptionListener;
    }

    /* renamed from: C */
    public void m27481C(boolean showClassManage) {
        this.f23546g.setVisibility(showClassManage ? 0 : 8);
    }

    /* renamed from: D */
    public void m27482D(boolean show) {
        this.f23553n.setVisibility(show ? 0 : 8);
    }

    /* renamed from: E */
    public final void m27483E() {
        this.f23544e.setVisibility(0);
        C6932e.m25628j(this.f23540a, this.f23552m.f23564id, new c());
    }

    /* renamed from: n */
    public void m27484n(boolean canGotoUserInfoActivity) {
        if (canGotoUserInfoActivity) {
            this.f23545f.setVisibility(0);
        } else {
            this.f23545f.setVisibility(8);
        }
    }

    /* renamed from: p */
    public void m27486p(CourseQrCode qrCode) {
        if (qrCode == null) {
            return;
        }
        this.f23555p = qrCode;
        String invitecode = qrCode.getInvitecode();
        String cls2dbcurl = qrCode.getCls2dbcurl();
        if (C26117w.m106865q(invitecode)) {
            this.f23542c.setVisibility(8);
            this.f23554o.setVisibility(8);
        } else {
            this.f23541b.setText("  " + invitecode);
            this.f23542c.setVisibility(0);
            this.f23554o.setVisibility(0);
        }
        if (qrCode.getValidtime() > 0) {
            this.f23549j.setText("该邀请码" + new SimpleDateFormat("yyyy年MM月dd日").format(new Date(qrCode.getValidtime())) + "前有效");
            this.f23549j.setVisibility(0);
        }
        if (C26117w.m106865q(cls2dbcurl)) {
            C6518a.m23606k(getContext(), "邀请码获取失败了").m23623s();
        } else {
            this.f23544e.setVisibility(0);
            new g(cls2dbcurl).start();
        }
    }

    /* renamed from: q */
    public final void m27487q(String name) {
        Intent intent = new Intent(this.f23540a, (Class<?>) CreateClassActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseid", this.f23552m.f23564id);
        bundle.putString("clazzid", this.f23550k);
        bundle.putString("clazzname", name);
        bundle.putString("title", this.f23540a.getString(C8207R.string.teacher_class_name));
        intent.putExtras(bundle);
        getContext().startActivity(intent);
    }

    /* renamed from: s */
    public String m27489s() {
        return this.f23550k;
    }

    /* renamed from: t */
    public final void m27490t() {
        getContext().startActivity(new Intent(this.f23540a, (Class<?>) GroupScanInstructionsActivity.class));
    }

    /* renamed from: u */
    public final void m27491u() {
        ((Button) findViewById(C8207R.id.btnShare)).setOnClickListener(new d());
        ((TextView) findViewById(C8207R.id.tvScanHint)).setOnClickListener(new e());
        this.f23541b.setOnLongClickListener(new f());
        this.f23548i.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.fanya.aphone.view.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC7400c.m27466a(this.f23539a, view);
            }
        });
    }

    /* renamed from: v */
    public final void m27492v() {
        super.setContentView(C8207R.layout.dialog_qrcode_view);
        this.f23541b = (TextView) findViewById(C8207R.id.tvInvitCode);
        this.f23542c = findViewById(C8207R.id.ll_invite_code);
        this.f23543d = (ImageView) findViewById(C8207R.id.ivQRCode);
        this.f23544e = (com.chaoxing.core.widget.CircleProgressBar) findViewById(C8207R.id.pbLoading);
        this.f23545f = (TextView) findViewById(C8207R.id.tvShowUserInfo);
        this.f23548i = (ImageView) findViewById(C8207R.id.iv_copy);
        this.f23546g = findViewById(C8207R.id.rl_class_name);
        this.f23547h = (TextView) findViewById(C8207R.id.tv_class_name);
        TextView textView = (TextView) findViewById(C8207R.id.tv_invalidate_time);
        this.f23549j = textView;
        textView.setVisibility(8);
        this.f23547h.setText(this.f23540a.getResources().getString(C8207R.string.mission_class_manager));
        this.f23547h.setOnClickListener(new a());
        TextView textView2 = (TextView) findViewById(C8207R.id.tvCourseName);
        this.f23553n = textView2;
        textView2.setVisibility(8);
        View viewFindViewById = findViewById(C8207R.id.ivForward);
        this.f23554o = viewFindViewById;
        viewFindViewById.setOnClickListener(new b());
        m27491u();
    }

    /* renamed from: w */
    public final void m27493w() {
        TeacherClassManagerActivity.m50357v7(this.f23540a, this.f23550k, this.f23552m.f23564id, this.f23551l, 0);
        dismiss();
    }

    /* renamed from: x */
    public void m27494x(String clazzName) {
        this.f23551l = clazzName;
        C26117w.m106867s(clazzName);
    }

    /* renamed from: y */
    public void m27495y(String clazzId) {
        this.f23550k = clazzId;
    }

    /* renamed from: z */
    public void m27496z(Course course) {
        this.f23552m = course;
    }

    /* renamed from: a */
    public static /* synthetic */ void m27466a(DialogC7400c dialogC7400c, View view) {
        dialogC7400c.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C26117w.m106850b(dialogC7400c.f23540a, dialogC7400c.f23541b.getText().toString().trim());
        C6518a.m23606k(dialogC7400c.f23540a, "邀请码已复制到粘贴板").m23623s();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: A */
    public void m27479A(String courseName) {
        if (C26117w.m106867s(courseName)) {
            return;
        }
        this.f23553n.setText(courseName);
        this.f23553n.setVisibility(0);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ClassCastScreenManager.m101093h().m101140x(2);
        super.dismiss();
    }

    /* renamed from: o */
    public void m27485o(String inviteCode, String url) {
        if (!C26117w.m106865q(inviteCode)) {
            this.f23541b.setText("  " + inviteCode);
        }
        if (C26117w.m106865q(url)) {
            C6518a.m23606k(getContext(), "邀请码获取失败了").m23623s();
            return;
        }
        this.f23544e.setVisibility(0);
        Bitmap bitmapM4418e = C2980e.m4418e(url, (int) C6514d.m23592a(getContext(), 182.0f));
        if (bitmapM4418e != null) {
            this.f23543d.setImageBitmap(bitmapM4418e);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        ClassCastScreenManager.m101093h().m101106K(C21883s.m86805O2(this.f23550k, AccountManager.m97946E().m97969F().getFid()), 2);
        super.show();
    }

    /* renamed from: r */
    public final void m27488r() {
    }
}
