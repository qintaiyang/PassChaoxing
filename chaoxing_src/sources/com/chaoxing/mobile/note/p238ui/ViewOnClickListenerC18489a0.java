package com.chaoxing.mobile.note.p238ui;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.manager.C7685b;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.C11330m;
import com.chaoxing.mobile.conferencesw.C11350s1;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferenceys.C11442b;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.ui.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC18489a0 extends PopupWindow implements View.OnClickListener {

    /* renamed from: p */
    public static final String f66539p = "MeetJoinPopupWindow";

    /* renamed from: a */
    public TextView f66540a;

    /* renamed from: b */
    public TextView f66541b;

    /* renamed from: c */
    public TextView f66542c;

    /* renamed from: d */
    public TextView f66543d;

    /* renamed from: e */
    public TextView f66544e;

    /* renamed from: f */
    public View f66545f;

    /* renamed from: g */
    public View f66546g;

    /* renamed from: h */
    public LessonOnlineManager f66547h;

    /* renamed from: i */
    public RelativeLayout f66548i;

    /* renamed from: j */
    public RelativeLayout f66549j;

    /* renamed from: k */
    public RelativeLayout f66550k;

    /* renamed from: l */
    public TextView f66551l;

    /* renamed from: m */
    public TextView f66552m;

    /* renamed from: n */
    public Activity f66553n;

    /* renamed from: o */
    public c f66554o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.a0$a */
    public class a implements InterfaceC24110v {
        public a() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            C6335d.m22919d().m23008u().mo22909i(ViewOnClickListenerC18489a0.f66539p, "endMeeting operate");
            if (ViewOnClickListenerC18489a0.this.f66554o != null) {
                ViewOnClickListenerC18489a0.this.f66554o.mo43904a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.a0$b */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.a0$c */
    public interface c {
        /* renamed from: a */
        void mo43904a();
    }

    /* renamed from: e */
    public c m72516e() {
        return this.f66554o;
    }

    /* renamed from: f */
    public final void m72517f() {
        try {
            if (this.f66553n == null) {
                return;
            }
            if (this.f66547h.f37209Q != null) {
                C6335d.m22919d().m23008u().mo22909i(f66539p, "showExistPopWindow...reEnterClass");
                if (C11350s1.m43557a0(C11350s1.m43547D(AccountManager.m97946E().m97969F().getPuid()))) {
                    LessonOnlineManager lessonOnlineManager = this.f66547h;
                    lessonOnlineManager.m41961R5(lessonOnlineManager.f37209Q.getGroupid(), -1);
                }
                this.f66547h.m42109i7();
            }
            C7685b.m29117f(this.f66553n.getApplicationContext()).m29129c();
            this.f66547h.m41832B5(false, -1);
            c cVar = this.f66554o;
            if (cVar != null) {
                cVar.mo43904a();
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z(f66539p, e11);
        }
    }

    /* renamed from: g */
    public void m72518g(c onJoinBlockListener) {
        this.f66554o = onJoinBlockListener;
    }

    /* renamed from: h */
    public final void m72519h() {
        Activity activity = this.f66553n;
        if (activity == null || activity.isDestroyed()) {
            return;
        }
        try {
            C6335d.m22919d().m23008u().mo22909i(f66539p, "showEndConfirm...");
            DialogC8106g dialogC8106g = new DialogC8106g(this.f66553n);
            dialogC8106g.m31017B(this.f66553n.getString(C8207R.string.course_online_end_confirm));
            dialogC8106g.setCancelable(false);
            dialogC8106g.m31021F(C8207R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.note.ui.y
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    dialogInterface.dismiss();
                }
            });
            dialogC8106g.m31026K(C8207R.string.ys_end, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.note.ui.z
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    ViewOnClickListenerC18489a0.m72512a(this.f67370a, dialogInterface, i11);
                }
            }).show();
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z(f66539p, e11);
        }
    }

    /* renamed from: i */
    public void m72520i() {
        Activity activity = this.f66553n;
        if (activity == null || activity.isDestroyed()) {
            return;
        }
        DialogC8106g dialogC8106g = new DialogC8106g(this.f66553n);
        dialogC8106g.m31039t(C8207R.string.course_online_teacher_not_allowed_leave);
        dialogC8106g.m31026K(C8207R.string.common_dialog_know, new b());
        dialogC8106g.show();
    }

    public ViewOnClickListenerC18489a0(Activity context) {
        super(context);
        this.f66553n = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f66547h = LessonOnlineManager.m41732W3(context);
        View viewInflate = layoutInflaterFrom.inflate(C8207R.layout.meet_join_menu, (ViewGroup) null);
        this.f66546g = viewInflate;
        this.f66544e = (TextView) viewInflate.findViewById(C8207R.id.tip);
        this.f66548i = (RelativeLayout) this.f66546g.findViewById(C8207R.id.rl_return_current);
        this.f66540a = (TextView) this.f66546g.findViewById(C8207R.id.tv_leave);
        this.f66549j = (RelativeLayout) this.f66546g.findViewById(C8207R.id.rl_leave);
        this.f66543d = (TextView) this.f66546g.findViewById(C8207R.id.tv_end_group);
        this.f66545f = this.f66546g.findViewById(C8207R.id.viewline);
        this.f66541b = (TextView) this.f66546g.findViewById(C8207R.id.tv_end);
        this.f66550k = (RelativeLayout) this.f66546g.findViewById(C8207R.id.rl_end);
        this.f66542c = (TextView) this.f66546g.findViewById(C8207R.id.tv_Cancel);
        this.f66551l = (TextView) this.f66546g.findViewById(C8207R.id.tvLeaveTip);
        this.f66552m = (TextView) this.f66546g.findViewById(C8207R.id.tvEndTip);
        this.f66548i.setOnClickListener(this);
        this.f66549j.setOnClickListener(this);
        this.f66550k.setOnClickListener(this);
        this.f66543d.setOnClickListener(this);
        this.f66542c.setOnClickListener(this);
        this.f66546g.setOnClickListener(this);
        setContentView(this.f66546g);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        setOutsideTouchable(true);
    }

    /* renamed from: a */
    public static /* synthetic */ void m72512a(ViewOnClickListenerC18489a0 viewOnClickListenerC18489a0, DialogInterface dialogInterface, int i11) {
        viewOnClickListenerC18489a0.getClass();
        dialogInterface.dismiss();
        C7685b.m29117f(viewOnClickListenerC18489a0.f66553n).m29129c();
        viewOnClickListenerC18489a0.f66547h.m41999W2(viewOnClickListenerC18489a0.new a());
    }

    /* renamed from: d */
    public final void m72515d() {
        try {
            if (C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
                m72519h();
                return;
            }
            if (C11330m.f38430b == 0) {
                m72520i();
                return;
            }
            C7685b.m29117f(this.f66553n).m29129c();
            this.f66547h.m41832B5(false, 0);
            c cVar = this.f66554o;
            if (cVar != null) {
                cVar.mo43904a();
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z(f66539p, e11);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f66548i)) {
            LessonOnlineManager.m41729V3().m42197s7();
            C11442b.m43900g(this.f66553n);
            dismiss();
        } else if (v11.equals(this.f66549j)) {
            m72517f();
            dismiss();
        } else if (v11.equals(this.f66550k)) {
            m72515d();
            dismiss();
        } else if (v11.equals(this.f66542c) || v11.equals(this.f66546g)) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.widget.PopupWindow
    public void showAtLocation(View parent, int gravity, int x11, int y11) {
        if (C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
            this.f66550k.setVisibility(0);
            this.f66551l.setVisibility(0);
        } else {
            this.f66550k.setVisibility(8);
            this.f66551l.setVisibility(8);
        }
        super.showAtLocation(parent, gravity, x11, y11);
    }
}
