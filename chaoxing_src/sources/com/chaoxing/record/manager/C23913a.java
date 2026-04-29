package com.chaoxing.record.manager;

import ae.C0133a;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.AudioRecord;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.libhtmleditor.manager.C7685b;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8115p;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttVoice;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.record.C23910a;
import com.chaoxing.record.C23912c;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.record.view.FloatRecordView;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ga.C33328b;
import ie.C33960f;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;
import java.util.UUID;
import l30.C37316a;
import org.greenrobot.eventbus.EventBus;
import p1063wv.C41243d;
import p20.C38876c;
import p584ft.C33161u;
import p810od.C38135b;
import p878q9.C39258a;
import p985ud.C40496a;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import r40.InterfaceC39432g;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.record.manager.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23913a {

    /* renamed from: I */
    public static final int f89905I = 16000;

    /* renamed from: J */
    public static final int f89906J = 8000;

    /* renamed from: K */
    public static final int f89907K = 16;

    /* renamed from: L */
    public static final int f89908L = 2;

    /* renamed from: M */
    public static final int f89909M = 1;

    /* renamed from: N */
    public static C23913a f89910N = null;

    /* renamed from: O */
    public static String f89911O = null;

    /* renamed from: P */
    public static final String f89912P = "/voice/";

    /* renamed from: Q */
    public static String f89913Q = null;

    /* renamed from: R */
    public static boolean f89914R = false;

    /* renamed from: S */
    public static FloatRecordView f89915S = null;

    /* renamed from: T */
    public static int f89916T = 0;

    /* renamed from: U */
    public static String f89917U = null;

    /* renamed from: V */
    public static String f89918V = null;

    /* renamed from: W */
    public static boolean f89919W = true;

    /* renamed from: X */
    public static final String f89920X = "newhtmleditor";

    /* renamed from: Y */
    public static final String f89921Y = "oldhtmleditor";

    /* renamed from: Z */
    public static final String f89922Z = "jsexcutor";

    /* renamed from: a0 */
    public static final String f89923a0 = "recordvoicefragment";

    /* renamed from: b0 */
    public static final String f89924b0 = "voiceinput";

    /* renamed from: c0 */
    public static final String f89925c0 = "voiceinput4lesson";

    /* renamed from: d0 */
    public static InterfaceC8103d f89926d0 = new g();

    /* renamed from: A */
    public InterfaceC40497b<Void> f89927A;

    /* renamed from: B */
    public String f89928B;

    /* renamed from: C */
    public String f89929C;

    /* renamed from: E */
    public TelephonyManager f89931E;

    /* renamed from: F */
    public String f89932F;

    /* renamed from: G */
    public int f89933G;

    /* renamed from: b */
    public p f89936b;

    /* renamed from: c */
    public AudioRecord f89937c;

    /* renamed from: i */
    public File f89943i;

    /* renamed from: j */
    public String f89944j;

    /* renamed from: k */
    public String f89945k;

    /* renamed from: m */
    public s f89947m;

    /* renamed from: n */
    public Context f89948n;

    /* renamed from: r */
    public String f89952r;

    /* renamed from: s */
    public C23910a f89953s;

    /* renamed from: w */
    public String f89957w;

    /* renamed from: x */
    public boolean f89958x;

    /* renamed from: y */
    public Bundle f89959y;

    /* renamed from: a */
    public int f89935a = 0;

    /* renamed from: d */
    public boolean f89938d = false;

    /* renamed from: e */
    public int f89939e = 0;

    /* renamed from: f */
    public boolean f89940f = false;

    /* renamed from: g */
    public long f89941g = 0;

    /* renamed from: h */
    public long f89942h = 0;

    /* renamed from: l */
    public long f89946l = 0;

    /* renamed from: o */
    public Handler f89949o = new Handler();

    /* renamed from: p */
    public boolean f89950p = false;

    /* renamed from: q */
    public boolean f89951q = false;

    /* renamed from: t */
    public WindowManager f89954t = null;

    /* renamed from: u */
    public WindowManager.LayoutParams f89955u = null;

    /* renamed from: v */
    public SimpleDateFormat f89956v = new SimpleDateFormat("H:mm:ss");

    /* renamed from: z */
    public boolean f89960z = false;

    /* renamed from: H */
    public PhoneStateListener f89934H = new b();

    /* renamed from: D */
    public MirrorConfig f89930D = new MirrorConfig(AccountManager.m97946E().m97969F().getFid(), 0, "");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.manager.a$a */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            if (C23913a.this.f89951q) {
                C23913a.this.m97526L0();
                return;
            }
            C23913a.this.f89950p = true;
            C23913a c23913a = C23913a.this;
            c23913a.m97560j1(c23913a.f89943i);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.manager.a$b */
    public class b extends PhoneStateListener {
        public b() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int i11, String str) {
            super.onCallStateChanged(i11, str);
            if ((i11 == 1 || i11 == 2) && C23913a.this.f89939e == 1) {
                C23913a.this.m97520D0();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.manager.a$c */
    public class c implements Observer<File> {

        /* renamed from: a */
        public final /* synthetic */ r f89963a;

        public c(r rVar) {
            this.f89963a = rVar;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable File file) {
            C6335d.m22919d().mo22909i("voice", "----uniteAMRFile---file---" + file.getPath() + "-----file.isFile====" + file.isFile());
            C23913a.this.f89938d = false;
            C23913a.this.f89943i = file;
            if (C23913a.this.f89940f) {
                r rVar = this.f89963a;
                if (rVar == null) {
                    if (C23913a.this.f89951q) {
                        C23913a.this.m97557h1();
                    } else {
                        C23913a c23913a = C23913a.this;
                        c23913a.m97560j1(c23913a.f89943i);
                    }
                } else {
                    rVar.mo37946a(file);
                }
                C23913a.this.f89940f = false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.manager.a$d */
    public class d implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ File f89965a;

        /* renamed from: b */
        public final /* synthetic */ String f89966b;

        public d(File file, String str) {
            this.f89965a = file;
            this.f89966b = str;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            if (result.getStatus() == 1) {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                if (cloudDiskFile1 != null && !C33960f.m137127c(cloudDiskFile1.getObjectId())) {
                    C23913a.this.f89950p = false;
                    AttVoice attVoice = new AttVoice();
                    attVoice.setCreateTime(C23913a.this.f89941g);
                    attVoice.setFileLength(this.f89965a.length());
                    long j11 = C23913a.this.f89942h / 1000;
                    if (j11 <= 0) {
                        j11 = 1;
                    }
                    attVoice.setVoiceLength(j11);
                    attVoice.setUrl("");
                    attVoice.setObjectId("");
                    attVoice.setObjectId2(cloudDiskFile1.getObjectId());
                    attVoice.setFileTitle(C23913a.this.f89944j);
                    attVoice.setType(this.f89966b);
                    Attachment attachment = new Attachment();
                    attachment.setAttachmentType(26);
                    attachment.setAtt_voice(attVoice);
                    if (TextUtils.isEmpty(C23913a.f89911O)) {
                        String unused = C23913a.f89911O = UUID.randomUUID().toString();
                    }
                    attachment.setCid(C23913a.f89911O);
                    C6335d.m22919d().mo22935D("onUploadSuccess:" + C41243d.m166798a().m107913D(attachment));
                    if (C23913a.this.f89947m != null) {
                        C23913a.this.f89947m.mo29805x(attachment);
                    }
                    C23913a.this.m97541Y();
                    return;
                }
                if (C23913a.this.f89947m != null) {
                    C23913a.this.f89947m.mo29800v();
                }
                C23913a.this.f89950p = false;
                C6518a.m23606k(C23913a.this.f89948n, "上传失败!").m23623s();
                return;
            }
            if (C23913a.this.f89947m != null) {
                C23913a.this.f89947m.mo29800v();
            }
            C23913a.this.f89950p = false;
            C6518a.m23606k(C23913a.this.f89948n, "上传失败!").m23623s();
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() {
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int i11, int i12) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.manager.a$e */
    public class e implements q {

        /* renamed from: a */
        public final /* synthetic */ boolean f89968a;

        /* renamed from: b */
        public final /* synthetic */ FragmentActivity f89969b;

        /* renamed from: c */
        public final /* synthetic */ q f89970c;

        /* renamed from: d */
        public final /* synthetic */ Fragment f89971d;

        /* renamed from: e */
        public final /* synthetic */ int f89972e;

        @Override // com.chaoxing.record.manager.C23913a.q
        /* renamed from: a */
        public void mo29810a(boolean z11) {
            if (!z11) {
                q qVar = this.f89970c;
                if (qVar != null) {
                    qVar.mo29810a(false);
                    return;
                }
                return;
            }
            if (!this.f89968a) {
                q qVar2 = this.f89970c;
                if (qVar2 != null) {
                    qVar2.mo29810a(true);
                    return;
                }
                return;
            }
            if (C33328b.m135101a(this.f89969b)) {
                q qVar3 = this.f89970c;
                if (qVar3 != null) {
                    qVar3.mo29810a(true);
                    return;
                }
                return;
            }
            AlertDialog.Builder message = new AlertDialog.Builder(this.f89969b).setTitle(C7662R.string.alert_title_float_window_permission).setMessage(C7662R.string.alert_message_float_window_permission);
            int i11 = C7662R.string.alert_ok_float_window_permission;
            final FragmentActivity fragmentActivity = this.f89969b;
            final Fragment fragment = this.f89971d;
            final int i12 = this.f89972e;
            final q qVar4 = this.f89970c;
            AlertDialog.Builder positiveButton = message.setPositiveButton(i11, new DialogInterface.OnClickListener() { // from class: com.chaoxing.record.manager.b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i13) {
                    C23913a.e.m97574c(this.f89986a, fragmentActivity, fragment, i12, qVar4, dialogInterface, i13);
                }
            });
            int i13 = C7662R.string.alert_cancel_float_window_permission;
            final q qVar5 = this.f89970c;
            positiveButton.setNegativeButton(i13, new DialogInterface.OnClickListener() { // from class: com.chaoxing.record.manager.c
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i14) {
                    C23913a.e.m97573b(this.f89991a, qVar5, dialogInterface, i14);
                }
            }).setCancelable(false).show();
        }

        public e(boolean z11, FragmentActivity fragmentActivity, q qVar, Fragment fragment, int i11) {
            this.f89968a = z11;
            this.f89969b = fragmentActivity;
            this.f89970c = qVar;
            this.f89971d = fragment;
            this.f89972e = i11;
        }

        /* renamed from: b */
        public static /* synthetic */ void m97573b(e eVar, q qVar, DialogInterface dialogInterface, int i11) {
            eVar.getClass();
            if (qVar != null) {
                qVar.mo29810a(false);
            }
            if (!C23913a.m97511v0()) {
                C23913a.this.m97541Y();
            }
        }

        /* renamed from: c */
        public static /* synthetic */ void m97574c(e eVar, FragmentActivity fragmentActivity, Fragment fragment, int i11, q qVar, DialogInterface dialogInterface, int i12) {
            eVar.getClass();
            Intent intentM135102b = C33328b.m135102b(fragmentActivity);
            if (fragment != null) {
                fragment.startActivityForResult(intentM135102b, i11);
                return;
            }
            if (qVar != null) {
                qVar.mo29810a(false);
            }
            if (!C23913a.m97511v0()) {
                C23913a.this.m97541Y();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.manager.a$f */
    public class f implements InterfaceC39432g<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ q f89974a;

        public f(q qVar) {
            this.f89974a = qVar;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            q qVar = this.f89974a;
            if (qVar != null) {
                qVar.mo29810a(bool.booleanValue());
            }
            if (bool.booleanValue()) {
                return;
            }
            if (!C23913a.m97511v0()) {
                C23913a.this.m97541Y();
            }
            Context context = C23913a.this.f89948n;
            C6518a.m23606k(context, context.getResources().getString(C25727R.string.public_permission_record_audio)).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.manager.a$g */
    public class g extends C8115p {
        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            if (activity != null) {
                if (C23913a.f89910N != null) {
                    C40307a.m163723q().mo63185b(activity);
                }
                if (!TextUtils.isEmpty(C23913a.f89918V) && C23913a.f89910N != null && C23913a.f89914R) {
                    C23913a.f89910N.m97539X();
                    return;
                }
                if (TextUtils.equals(C23913a.f89913Q, activity.toString()) && C23913a.f89910N != null && C23913a.f89914R) {
                    C23913a.f89910N.m97539X();
                } else {
                    if (C23913a.f89910N == null || C23913a.f89916T != 2) {
                        return;
                    }
                    C23913a.f89910N.m97539X();
                }
            }
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            if (C23913a.f89910N != null && C23913a.f89910N.m97565n0() == 1 && activity != null) {
                C40307a.m163723q().mo63184a(activity);
            }
            if (!TextUtils.isEmpty(C23913a.f89918V) && C23913a.f89910N != null && C23913a.m97516y0()) {
                boolean unused = C23913a.f89914R = true;
                C23913a.m97458A0();
                return;
            }
            if (activity != null) {
                String unused2 = C23913a.f89913Q = activity.toString();
            }
            if (C23913a.f89915S != null) {
                boolean unused3 = C23913a.f89914R = C23913a.f89915S.isShown();
            } else {
                boolean unused4 = C23913a.f89914R = false;
            }
            C23913a.m97458A0();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.record.manager.a$h */
    public class h implements View.OnClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.record.manager.a$h$a */
        public class a implements q {
            public a() {
            }

            @Override // com.chaoxing.record.manager.C23913a.q
            /* renamed from: a */
            public void mo29810a(boolean z11) {
                if (z11) {
                    if (C23913a.f89916T != 1) {
                        C23913a.this.m97548b1(true);
                        return;
                    }
                    EventBus.getDefault().post(new C38135b());
                    C23913a.this.m97522H0();
                    C23913a.this.m97548b1(true);
                }
            }
        }

        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C23913a.this.f89939e == 4) {
                if (C40307a.m163720n().mo63326c()) {
                    C6518a.m23606k(C23913a.this.f89948n, "正在直播请稍后再试").m23623s();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                FragmentActivity fragmentActivity = (FragmentActivity) C8104e.m30969l().m30980n();
                if (fragmentActivity == null) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                C23913a.this.m97532S(new C38876c(fragmentActivity), new a());
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (!TextUtils.isEmpty(C23913a.f89918V)) {
                C23913a.this.m97522H0();
                C40307a.m163708b().mo63194a(C23913a.this.f89959y);
            } else if (C23913a.f89916T == 1) {
                C23913a.this.m97522H0();
                C23913a.this.m97519C0();
            } else if (C23913a.f89916T == 2) {
                if (C23913a.this.f89947m != null) {
                    C23913a.this.f89947m.mo29788n0();
                }
            } else {
                C23913a.this.m97522H0();
                if (C23913a.this.f89951q) {
                    C23913a.this.m97520D0();
                }
                if (C23913a.this.f89947m != null) {
                    C23913a.this.f89947m.mo29761J1();
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.record.manager.a$i */
    public class i implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ boolean f89978a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.record.manager.a$i$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C23913a.f89915S != null) {
                    C23913a.f89915S.setPause(false);
                    C23913a.f89915S.m97622g();
                }
                if (C23913a.this.f89947m != null) {
                    C23913a.this.f89947m.mo29747B();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public i(boolean z11) {
            this.f89978a = z11;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            C23913a c23913a = C23913a.this;
            c23913a.f89937c = c23913a.m97536U();
            if (TextUtils.isEmpty(C23913a.f89911O)) {
                String unused = C23913a.f89911O = UUID.randomUUID().toString();
            }
            try {
                C23913a.this.f89937c.startRecording();
                C23913a.this.f89939e = 1;
                C23913a.this.f89949o.post(new a());
                if (this.f89978a) {
                    if (TextUtils.isEmpty(C23913a.this.f89944j)) {
                        if (C23913a.this.f89933G == 1) {
                            C23913a.this.f89944j = new SimpleDateFormat(C37316a.f137891a).format(new Date()) + ".pcm";
                        } else {
                            C23913a.this.f89944j = new SimpleDateFormat(C37316a.f137891a).format(new Date()) + C23912c.f89897h;
                        }
                        C23913a c23913a2 = C23913a.this;
                        c23913a2.f89945k = c23913a2.m97567r0(c23913a2.f89948n, c23913a2.f89944j);
                        C23913a.this.f89953s = new C23910a(C23913a.this.f89945k);
                    }
                    if (C23913a.this.f89953s != null) {
                        C23910a c23910a = C23913a.this.f89953s;
                        if (C23913a.this.f89933G != 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        c23910a.m97442i(z11);
                    } else {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return null;
                    }
                }
                while (C23913a.this.f89939e == 1 && C23913a.this.f89937c != null) {
                    int i11 = C23913a.this.f89935a;
                    byte[] bArr = new byte[i11];
                    int i12 = C23913a.this.f89937c.read(bArr, 0, C23913a.this.f89935a);
                    if (i12 > 0) {
                        if (this.f89978a && C23913a.this.f89953s != null && i12 <= i11) {
                            C6335d.m22919d().mo22909i("voice", "-startRecord--buffer.length---" + i11 + "-----readsize==" + i12);
                            C23913a.this.f89953s.m97440g(bArr);
                        }
                        byte[] bArrCopyOf = Arrays.copyOf(bArr, i12);
                        if (C23913a.this.f89936b != null && bArrCopyOf.length > 0) {
                            double dM97478R = C23913a.m97478R(bArrCopyOf);
                            C6335d.m22919d().mo22907e("RecordHeader", "-------startRecord------");
                            C23913a.this.f89936b.mo29802w(bArrCopyOf, dM97478R);
                        }
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                C23913a.this.m97522H0();
                if (C23913a.this.f89936b != null) {
                    C23913a.this.f89936b.mo29796t(th2);
                }
            }
            if (C23913a.this.f89953s != null && this.f89978a) {
                C23913a.this.f89953s.m97441h();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.manager.a$j */
    public class j implements q {
        public j() {
        }

        @Override // com.chaoxing.record.manager.C23913a.q
        /* renamed from: a */
        public void mo29810a(boolean z11) {
            if (z11) {
                C23913a.this.m97542Y0();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.manager.a$k */
    public class k implements q {
        public k() {
        }

        @Override // com.chaoxing.record.manager.C23913a.q
        /* renamed from: a */
        public void mo29810a(boolean z11) {
            if (z11) {
                C23913a.this.m97542Y0();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.record.manager.a$l */
    public class l implements InterfaceC40498c<Void> {
        public l() {
        }

        /* renamed from: a */
        public Void m97576a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C23913a.this.m97556g1();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM97576a = m97576a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM97576a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.record.manager.a$m */
    public class m implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ long val$time;

        public m(long j11) {
            this.val$time = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C23913a.this.f89927A != null && !C23913a.this.f89927A.isCanceled()) {
                C23913a.this.f89946l = this.val$time;
                if (C23913a.f89915S != null) {
                    C23913a.f89915S.m97623h(C23913a.this.f89946l);
                }
                if (C23913a.this.f89947m != null) {
                    C23913a.this.f89947m.mo29794s0(C23913a.this.f89946l);
                }
                if (C23913a.this.f89939e == 1) {
                    C23913a c23913a = C23913a.this;
                    if (c23913a.f89946l >= 18000000) {
                        c23913a.m97520D0();
                        C23913a.this.m97562k1();
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.manager.a$n */
    public class n implements DialogInterface.OnClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.record.manager.a$n$a */
        public class a implements Observer<File> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable File file) {
                C6335d.m22919d().mo22909i("voice", "-voiceTolimiteTime--file---" + file.getPath() + "-----file.isFile====" + file.isFile());
                C23913a.this.m97557h1();
            }
        }

        public n() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            if (C23913a.this.f89953s != null) {
                C23913a.this.f89953s.m97438e().observeForever(new a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.manager.a$o */
    public class o implements DialogInterface.OnClickListener {
        public o() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            if (C23913a.this.f89947m != null) {
                C23913a.this.f89947m.mo29759I0();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.manager.a$p */
    public interface p {
        /* renamed from: t */
        void mo29796t(Throwable th2);

        /* renamed from: w */
        void mo29802w(byte[] bArr, double d11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.manager.a$q */
    public interface q {
        /* renamed from: a */
        void mo29810a(boolean z11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.manager.a$r */
    public interface r {
        /* renamed from: a */
        void mo37946a(File file);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.manager.a$s */
    public interface s {
        /* renamed from: B */
        void mo29747B();

        /* renamed from: C */
        void mo29749C();

        /* renamed from: I0 */
        void mo29759I0();

        /* renamed from: J1 */
        void mo29761J1();

        /* renamed from: Z */
        void mo29779Z();

        /* renamed from: Z0 */
        void mo29780Z0();

        /* renamed from: g1 */
        void mo29782g1();

        /* renamed from: i1 */
        void mo29783i1();

        /* renamed from: n0 */
        void mo29788n0();

        /* renamed from: s0 */
        void mo29794s0(long j11);

        /* renamed from: v */
        void mo29800v();

        /* renamed from: x */
        void mo29805x(Attachment attachment);
    }

    /* renamed from: V */
    public static C23913a m97479V(Context context, String str) {
        return m97480W(context, str, 0);
    }

    /* renamed from: Y0 */
    public void m97542Y0() {
        m97548b1(true);
    }

    /* renamed from: d1 */
    public void m97551d1(boolean z11) {
        m97552e1(z11, null);
    }

    /* renamed from: j1 */
    public final void m97560j1(File file) {
        if (file == null) {
            m97551d1(true);
            return;
        }
        if (!file.exists()) {
            this.f89950p = false;
            return;
        }
        s sVar = this.f89947m;
        if (sVar != null) {
            sVar.mo29749C();
        }
        String path = file.getPath();
        String strSubstring = path.substring(path.lastIndexOf(C3734b.f7400h) + 1);
        HashMap map = new HashMap();
        map.put("sync", this.f89960z + "");
        map.put("uploadConfigs", this.f89928B);
        map.put("mirrorConfig", C0133a.m642g(this.f89930D));
        if (C33960f.m137137m(this.f89929C)) {
            HashMap map2 = (HashMap) C0133a.m637b(this.f89929C, HashMap.class);
            for (String str : map2.keySet()) {
                map.put(str, (String) map2.get(str));
            }
        }
        C40307a.m163711e().mo63262k(file, map, new d(file, strSubstring));
    }

    /* renamed from: A0 */
    public static void m97458A0() {
        C23913a c23913a = f89910N;
        if (c23913a != null) {
            c23913a.m97522H0();
        }
    }

    /* renamed from: F0 */
    public static void m97464F0() {
        C23913a c23913a = f89910N;
        if (c23913a != null) {
            c23913a.m97541Y();
        }
    }

    /* renamed from: G0 */
    public static void m97466G0(String str) {
        C23913a c23913a = f89910N;
        if (c23913a != null) {
            c23913a.m97543Z(str);
        }
    }

    /* renamed from: M0 */
    public static void m97473M0(boolean z11) {
        f89919W = z11;
    }

    /* renamed from: R */
    public static double m97478R(byte[] bArr) {
        double dAbs = 0.0d;
        for (int i11 = 0; i11 < bArr.length; i11 += 2) {
            int i12 = (bArr[i11] & 255) + ((bArr[i11 + 1] & 255) << 8);
            if (i12 >= 32768) {
                i12 = 65535 - i12;
            }
            dAbs += Math.abs(i12);
        }
        return Math.log10(((dAbs / bArr.length) / 2.0d) + 1.0d) * 10.0d;
    }

    /* renamed from: W0 */
    public static void m97481W0(String str) {
        f89917U = str;
    }

    /* renamed from: e0 */
    public static String m97488e0() {
        return f89911O;
    }

    /* renamed from: h0 */
    public static C23913a m97492h0() {
        return f89910N;
    }

    /* renamed from: i0 */
    public static String m97494i0() {
        return f89918V;
    }

    /* renamed from: q0 */
    public static String m97504q0() {
        return f89917U;
    }

    /* renamed from: t0 */
    public static boolean m97508t0(Activity activity, String str) {
        if (f89910N != null && !TextUtils.equals(f89917U, str)) {
            C6518a.m23606k(activity, "有其他录音正在进行......").m23623s();
            return true;
        }
        if (C40307a.m163720n().mo63326c()) {
            C6518a.m23606k(activity, "正在直播请稍后再试").m23623s();
            return true;
        }
        if (!C40307a.m163710d().mo63242c()) {
            return false;
        }
        C6518a.m23606k(activity, "正在语音通话，请稍后再试").m23623s();
        return true;
    }

    /* renamed from: v0 */
    public static boolean m97511v0() {
        C23913a c23913a = f89910N;
        return (c23913a == null || c23913a.f89943i == null) ? false : true;
    }

    /* renamed from: w0 */
    public static boolean m97513w0() {
        return f89919W;
    }

    /* renamed from: y0 */
    public static boolean m97516y0() {
        return f89915S != null;
    }

    /* renamed from: B0 */
    public void m97518B0() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.f89948n.getSystemService("phone");
            this.f89931E = telephonyManager;
            telephonyManager.listen(this.f89934H, 32);
        } catch (Exception unused) {
        }
        C8104e.m30969l().m30971d(f89926d0);
    }

    /* renamed from: C0 */
    public void m97519C0() {
        if (this.f89939e == 1) {
            m97520D0();
        }
        this.f89936b = null;
        C6335d.m22919d().mo22909i("AudioRecordManager", "onEndRecord==" + this.f89939e);
        int i11 = this.f89939e;
        if (i11 == 2 || i11 == 4) {
            m97557h1();
        }
    }

    /* renamed from: D0 */
    public void m97520D0() {
        AudioRecord audioRecord = this.f89937c;
        if (audioRecord != null && this.f89939e == 1) {
            audioRecord.release();
        }
        this.f89937c = null;
        this.f89939e = 4;
        InterfaceC40497b<Void> interfaceC40497b = this.f89927A;
        if (interfaceC40497b != null && !interfaceC40497b.isCanceled()) {
            this.f89927A.cancel();
        }
        C23910a c23910a = this.f89953s;
        if (c23910a != null) {
            this.f89942h = c23910a.m97439f();
        }
        s sVar = this.f89947m;
        if (sVar != null) {
            sVar.mo29779Z();
        }
    }

    /* renamed from: E0 */
    public void m97521E0() {
        AudioRecord audioRecord = this.f89937c;
        if (audioRecord != null && this.f89939e == 1) {
            audioRecord.release();
        }
        this.f89937c = null;
        this.f89939e = 4;
        InterfaceC40497b<Void> interfaceC40497b = this.f89927A;
        if (interfaceC40497b != null && !interfaceC40497b.isCanceled()) {
            this.f89927A.cancel();
        }
        C23910a c23910a = this.f89953s;
        if (c23910a != null) {
            this.f89942h = c23910a.m97439f();
        }
        m97557h1();
        m97522H0();
        s sVar = this.f89947m;
        if (sVar != null) {
            sVar.mo29782g1();
        }
    }

    /* renamed from: H0 */
    public void m97522H0() {
        FloatRecordView floatRecordView = f89915S;
        if (floatRecordView != null) {
            this.f89954t.removeView(floatRecordView);
            f89915S = null;
        }
    }

    /* renamed from: I0 */
    public void m97523I0(p pVar) {
        this.f89936b = pVar;
    }

    /* renamed from: J0 */
    public void m97524J0(int i11) {
        f89916T = i11;
    }

    /* renamed from: K0 */
    public void m97525K0(Bundle bundle) {
        this.f89959y = bundle;
    }

    /* renamed from: L0 */
    public final void m97526L0() {
        File file = this.f89943i;
        if (file == null || !file.exists()) {
            return;
        }
        AttVoice attVoice = new AttVoice();
        attVoice.setCreateTime(this.f89941g);
        attVoice.setFileLength(this.f89943i.length());
        long j11 = this.f89942h / 1000;
        if (j11 <= 0) {
            j11 = 1;
        }
        attVoice.setVoiceLength(j11);
        attVoice.setUrl("");
        attVoice.setObjectId("");
        attVoice.setObjectId2("");
        attVoice.setFileTitle(this.f89944j);
        attVoice.setLocal_Path(this.f89943i.getAbsolutePath());
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(26);
        attachment.setAtt_voice(attVoice);
        if (TextUtils.isEmpty(f89911O)) {
            f89911O = UUID.randomUUID().toString();
        }
        attachment.setCid(f89911O);
        s sVar = this.f89947m;
        if (sVar != null) {
            sVar.mo29805x(attachment);
        }
        this.f89950p = false;
    }

    /* renamed from: N0 */
    public void m97527N0(boolean z11) {
        this.f89951q = z11;
    }

    /* renamed from: O0 */
    public void m97528O0(String str) {
        this.f89957w = str;
    }

    /* renamed from: P0 */
    public void m97529P0(MirrorConfig mirrorConfig) {
        MirrorConfig mirrorConfig2 = this.f89930D;
        if (mirrorConfig2 == null || mirrorConfig == null) {
            return;
        }
        mirrorConfig2.setMirrorConfig(mirrorConfig.getMirrorConfig());
        this.f89930D.setIsMirror(mirrorConfig.getIsMirror());
        this.f89930D.setFid(mirrorConfig.getFid());
    }

    /* renamed from: Q0 */
    public void m97530Q0(boolean z11) {
        this.f89960z = z11;
    }

    /* renamed from: R0 */
    public void m97531R0(String str) {
        f89918V = str;
    }

    /* renamed from: S */
    public final void m97532S(C38876c c38876c, q qVar) {
        c38876c.m158743q("android.permission.RECORD_AUDIO").subscribe(new f(qVar));
    }

    /* renamed from: S0 */
    public void m97533S0(String str) {
        this.f89952r = str;
    }

    /* renamed from: T */
    public final void m97534T() {
        AudioRecord audioRecord = this.f89937c;
        if (audioRecord != null && this.f89939e == 1) {
            audioRecord.release();
        }
        this.f89937c = null;
        if (this.f89943i != null) {
            this.f89943i = null;
        }
        m97522H0();
        f89918V = null;
        this.f89952r = null;
        f89919W = true;
        this.f89959y = null;
        f89917U = null;
        f89911O = null;
        this.f89939e = 0;
        this.f89941g = 0L;
        this.f89942h = 0L;
        this.f89946l = 0L;
        this.f89938d = false;
        this.f89944j = "";
        this.f89950p = false;
        this.f89940f = false;
        this.f89960z = false;
        this.f89928B = null;
        this.f89933G = 0;
    }

    /* renamed from: T0 */
    public void m97535T0(s sVar) {
        this.f89947m = sVar;
    }

    /* renamed from: U0 */
    public void m97537U0(String str) {
        this.f89928B = str;
    }

    /* renamed from: V0 */
    public void m97538V0(String str) {
        this.f89929C = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Y */
    public final void m97541Y() {
        C6335d.m22919d().m23008u().mo22909i("AudioRecordManager", "----destroy---entrance_tag---" + this.f89932F);
        try {
            try {
                C23913a c23913a = f89910N;
                if (c23913a != null) {
                    c23913a.m97545a0();
                }
                try {
                    PhoneStateListener phoneStateListener = this.f89934H;
                    if (phoneStateListener != null) {
                        TelephonyManager telephonyManager = this.f89931E;
                        if (telephonyManager != null) {
                            telephonyManager.listen(phoneStateListener, 0);
                        }
                        this.f89934H = null;
                    }
                } catch (Exception unused) {
                }
                try {
                    C40307a.m163723q().mo63185b(this.f89948n);
                } catch (Exception unused2) {
                }
                if (f89926d0 != null) {
                    C8104e.m30969l().m30988v(f89926d0);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } finally {
            f89911O = null;
            f89917U = null;
            this.f89932F = "";
            f89910N = null;
        }
    }

    /* renamed from: Z */
    public final void m97543Z(String str) {
        if (TextUtils.equals(str, f89917U)) {
            m97541Y();
        }
    }

    /* renamed from: Z0 */
    public void m97544Z0(Fragment fragment, int i11) {
        m97570x0(fragment, true, i11, new k());
    }

    /* renamed from: a0 */
    public void m97545a0() {
        InterfaceC40497b<Void> interfaceC40497b = this.f89927A;
        if (interfaceC40497b != null && !interfaceC40497b.isCanceled()) {
            this.f89927A.cancel();
        }
        this.f89936b = null;
        this.f89947m = null;
        m97534T();
    }

    /* renamed from: a1 */
    public void m97546a1(Fragment fragment, boolean z11, int i11) {
        m97570x0(fragment, z11, i11, new j());
    }

    /* renamed from: b0 */
    public String m97547b0(long j11) {
        long j12 = j11 / 1024;
        if (j12 <= 0) {
            return "" + j11 + NBSSpanMetricUnit.Byte;
        }
        long j13 = j11 / 1048576;
        if (j13 > 0) {
            return "" + j13 + C3734b.f7400h + (((j11 % 1048576) * 10) / 1048576) + NBSSpanMetricUnit.Megabytes;
        }
        return "" + j12 + C3734b.f7400h + (((j11 % 1024) * 10) / 1024) + NBSSpanMetricUnit.Kilobytes;
    }

    /* renamed from: d0 */
    public Bundle m97550d0() {
        return this.f89959y;
    }

    /* renamed from: e1 */
    public void m97552e1(boolean z11, r rVar) {
        C23910a c23910a;
        this.f89940f = z11;
        if (this.f89938d || (c23910a = this.f89953s) == null) {
            return;
        }
        this.f89938d = true;
        c23910a.m97438e().observeForever(new c(rVar));
    }

    /* renamed from: f0 */
    public long m97553f0() {
        return this.f89946l;
    }

    /* renamed from: g0 */
    public String m97555g0() {
        return this.f89944j;
    }

    /* renamed from: g1 */
    public final void m97556g1() {
        while (true) {
            InterfaceC40497b<Void> interfaceC40497b = this.f89927A;
            if (interfaceC40497b == null || interfaceC40497b.isCanceled()) {
                return;
            }
            long jCurrentTimeMillis = (this.f89942h + System.currentTimeMillis()) - this.f89941g;
            m97568s0(jCurrentTimeMillis);
            SystemClock.sleep(1000 - (jCurrentTimeMillis % 1000));
        }
    }

    /* renamed from: h1 */
    public void m97557h1() {
        File file;
        File file2;
        if (this.f89943i == null) {
            m97551d1(true);
            return;
        }
        if (this.f89951q) {
            if (!C33960f.m137135k(this.f89948n) || (file2 = this.f89943i) == null || file2.length() < C28841g.f108548g) {
                m97526L0();
                return;
            } else {
                m97540X0(this.f89943i.length());
                return;
            }
        }
        if (this.f89950p) {
            return;
        }
        if (!C33960f.m137136l(this.f89948n)) {
            C6518a.m23606k(this.f89948n, "网络已断开").m23623s();
            return;
        }
        if (C33960f.m137135k(this.f89948n) && (file = this.f89943i) != null && file.length() >= C28841g.f108548g) {
            m97540X0(this.f89943i.length());
        } else {
            this.f89950p = true;
            m97560j1(this.f89943i);
        }
    }

    /* renamed from: i1 */
    public void m97558i1() {
        if (this.f89943i == null) {
            m97551d1(true);
        } else if (this.f89951q) {
            m97526L0();
        }
    }

    /* renamed from: j0 */
    public String m97559j0() {
        return this.f89952r;
    }

    /* renamed from: k0 */
    public final int m97561k0() {
        if (this.f89935a == 0) {
            this.f89935a = AudioRecord.getMinBufferSize(8000, 16, 2);
        }
        return this.f89935a;
    }

    /* renamed from: l0 */
    public File m97563l0() {
        return this.f89943i;
    }

    /* renamed from: m0 */
    public String m97564m0() {
        return this.f89945k;
    }

    /* renamed from: n0 */
    public int m97565n0() {
        return this.f89939e;
    }

    /* renamed from: p0 */
    public Attachment m97566p0() {
        if (C26117w.m106867s(this.f89945k)) {
            return null;
        }
        AttVoice attVoice = new AttVoice();
        attVoice.setCreateTime(this.f89941g);
        attVoice.setFileLength(0L);
        attVoice.setVoiceLength(0L);
        attVoice.setUrl("");
        attVoice.setObjectId("");
        attVoice.setObjectId2("");
        attVoice.setFileTitle(this.f89944j);
        attVoice.setLocal_Path(this.f89945k);
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(26);
        attachment.setAtt_voice(attVoice);
        if (TextUtils.isEmpty(f89911O)) {
            f89911O = UUID.randomUUID().toString();
        }
        attachment.setCid(f89911O);
        return attachment;
    }

    /* renamed from: s0 */
    public final void m97568s0(long j11) {
        this.f89949o.post(new m(j11));
    }

    /* renamed from: u0 */
    public boolean m97569u0() {
        FloatRecordView floatRecordView;
        return f89916T == 2 && (floatRecordView = f89915S) != null && floatRecordView.isShown() && this.f89939e == 1;
    }

    /* renamed from: x0 */
    public void m97570x0(Fragment fragment, boolean z11, int i11, q qVar) {
        FragmentActivity activity;
        C38876c c38876c;
        this.f89958x = z11;
        if (fragment == null || C26119y.m106919e0(fragment.getContext())) {
            activity = (FragmentActivity) C8104e.m30969l().m30980n();
            c38876c = null;
        } else {
            activity = fragment.getActivity();
            c38876c = new C38876c(fragment);
        }
        FragmentActivity fragmentActivity = activity;
        if (fragmentActivity == null) {
            if (qVar != null) {
                if (!m97511v0()) {
                    m97541Y();
                }
                qVar.mo29810a(false);
                return;
            }
            return;
        }
        if (C40307a.m163720n().mo63326c()) {
            C6518a.m23606k(this.f89948n, "正在直播请稍后再试").m23623s();
            qVar.mo29810a(false);
        } else {
            if (c38876c == null) {
                c38876c = new C38876c(fragmentActivity);
            }
            m97532S(c38876c, new e(z11, fragmentActivity, qVar, fragment, i11));
        }
    }

    /* renamed from: z0 */
    public boolean m97571z0() {
        return this.f89950p;
    }

    public C23913a(Context context) {
        this.f89948n = context;
    }

    /* renamed from: W */
    public static C23913a m97480W(Context context, String str, int i11) {
        C6335d.m22919d().m23008u().mo22909i("AudioRecordManager", "----createInstance---entrance_tag---" + str + "--mContext==" + context.toString() + "--recordFileType==" + i11);
        C23913a c23913a = new C23913a(context.getApplicationContext());
        f89910N = c23913a;
        c23913a.m97518B0();
        C23913a c23913a2 = f89910N;
        c23913a2.f89932F = str;
        c23913a2.f89933G = i11;
        return c23913a2;
    }

    /* renamed from: c0 */
    public static File m97485c0(String str, Context context) {
        return new File(m97501o0(context), ("/Android/data/" + context.getPackageName() + "/") + str + "/voice/");
    }

    /* renamed from: o0 */
    public static File m97501o0(Context context) {
        File directory = C39258a.m159706h(context).getDirectory();
        if (directory.exists()) {
            return directory;
        }
        return context.getFilesDir();
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: U */
    public final AudioRecord m97536U() {
        return new AudioRecord(1, 8000, 16, 1, m97561k0());
    }

    /* renamed from: X */
    public void m97539X() {
        m97522H0();
        FloatRecordView floatRecordView = new FloatRecordView(this.f89948n);
        f89915S = floatRecordView;
        floatRecordView.setText(m97549c1((this.f89942h + System.currentTimeMillis()) - this.f89941g));
        f89915S.setOnClickListener(new h());
        this.f89954t = (WindowManager) this.f89948n.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f89955u = layoutParams;
        layoutParams.type = 2038;
        if (Build.VERSION.SDK_INT < 26) {
            layoutParams.type = 2002;
        }
        layoutParams.format = 1;
        layoutParams.flags = 40;
        layoutParams.gravity = 51;
        if (f89916T == 2) {
            layoutParams.x = (int) (C6515e.m23597b(C6515e.m23600e(this.f89948n)).getWidth() - C6514d.m23592a(this.f89948n, 76.0f));
            this.f89955u.y = (int) (C6515e.m23597b(C6515e.m23600e(this.f89948n)).getHeight() - C6514d.m23592a(this.f89948n, 360.0f));
        } else {
            layoutParams.x = (int) (C6515e.m23597b(C6515e.m23600e(this.f89948n)).getWidth() - C6514d.m23592a(this.f89948n, 76.0f));
            this.f89955u.y = C7685b.m29114A(this.f89948n, 100, true);
        }
        this.f89955u.width = (int) C6514d.m23592a(this.f89948n, 60.0f);
        this.f89955u.height = (int) C6514d.m23592a(this.f89948n, 60.0f);
        if (this.f89939e == 4) {
            f89915S.setPause(true);
        } else {
            f89915S.setPause(false);
        }
        f89915S.setWindowManagerParams(this.f89955u);
        this.f89954t.addView(f89915S, this.f89955u);
    }

    /* renamed from: X0 */
    public final void m97540X0(long j11) {
        CustomerDialog customerDialog = new CustomerDialog(C8104e.m30969l().m30980n());
        customerDialog.m24858C("正在使用非WiFi环境，将消耗" + m97547b0(j11) + "流量，是否继续");
        customerDialog.m24862G(C25727R.string.cancel, new o());
        customerDialog.m24867L(C8279R.string.lib_attachment_continuation, new a());
        customerDialog.show();
    }

    /* renamed from: b1 */
    public void m97548b1(boolean z11) {
        C40496a.m164886b().mo31222a(new i(z11)).execute();
        m97554f1();
    }

    /* renamed from: c1 */
    public final String m97549c1(long j11) {
        if (j11 >= 3600000) {
            this.f89956v.applyPattern("H:mm:ss");
        } else {
            this.f89956v.applyPattern("mm:ss");
        }
        this.f89956v.setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
        return this.f89956v.format(Long.valueOf(j11));
    }

    /* renamed from: f1 */
    public final void m97554f1() {
        this.f89941g = System.currentTimeMillis();
        InterfaceC40497b<Void> interfaceC40497b = this.f89927A;
        if (interfaceC40497b != null && !interfaceC40497b.isCanceled()) {
            this.f89927A.cancel();
        }
        InterfaceC40497b<Void> interfaceC40497bMo31222a = C40496a.m164886b().mo31222a(new l());
        this.f89927A = interfaceC40497bMo31222a;
        interfaceC40497bMo31222a.execute();
    }

    /* renamed from: k1 */
    public final void m97562k1() {
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (C33161u.m134726O(this.f89948n) && activityM30980n != null && !activityM30980n.isFinishing()) {
            CustomerDialog customerDialog = new CustomerDialog(activityM30980n);
            customerDialog.m24858C("录音时间达到5小时上限，已停止录音。");
            customerDialog.m24862G(C25727R.string.comment_ok, null);
            customerDialog.m24867L(C7662R.string.record_upload, new n());
            customerDialog.show();
        }
    }

    /* renamed from: r0 */
    public final String m97567r0(Context context, String str) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (TextUtils.isEmpty(puid)) {
            puid = AccountManager.m97946E().m97969F().getName();
        }
        File fileM97485c0 = m97485c0(puid, context);
        if (!fileM97485c0.exists()) {
            fileM97485c0.mkdirs();
        }
        return fileM97485c0 + "/" + str;
    }
}
