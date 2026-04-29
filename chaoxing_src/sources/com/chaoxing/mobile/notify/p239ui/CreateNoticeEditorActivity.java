package com.chaoxing.mobile.notify.p239ui;

import ae.C0133a;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import ax.C2815a;
import com.android.common.utils.CommonUtils;
import com.android.common.utils.NetworkUtils;
import com.android.common.utils.StringUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.libhtmleditor.manager.C7684a;
import com.chaoxing.libhtmleditor.manager.C7688e;
import com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8528c;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.attachment.model.AttRemind;
import com.chaoxing.mobile.chat.manager.C8700c4;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.p229ui.SelClazzReceiverActivity;
import com.chaoxing.mobile.fanya.p229ui.SelTeacherReceiverActivity;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.note.C17353h;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.note.manager.C17370l;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.notify.C19066f;
import com.chaoxing.mobile.notify.C19071k;
import com.chaoxing.mobile.notify.InterfaceC19063c;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.NotifyHistory;
import com.chaoxing.mobile.notify.bean.C19062a;
import com.chaoxing.mobile.notify.bean.ExtendParam;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
import com.chaoxing.mobile.notify.bean.NoticeRecentReceiverDataInfo;
import com.chaoxing.mobile.notify.bean.NoticeRemindInfo;
import com.chaoxing.mobile.notify.p239ui.NoticeHtmlEditorFragment;
import com.chaoxing.mobile.notify.viewmodel.NoticeViewModel;
import com.chaoxing.mobile.notify.widget.C19736l;
import com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19730f;
import com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19731g;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.util.C22758b;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Mirror;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelDataInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.bean.C24157d;
import com.chaoxing.study.contacts.bean.C24158e;
import com.chaoxing.study.contacts.manager.C24184c;
import com.chaoxing.study.contacts.p267ui.ChooseAllContactPersonnelFragment;
import com.chaoxing.study.contacts.p267ui.ChooseContactsPersonnelActivity;
import com.chaoxing.study.contacts.statistic.C24204b;
import com.chaoxing.study.mine.MyInfoEditActivity;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.connect.common.Constants;
import de.C32518b;
import de.C32535s;
import hk.C33653b;
import hk.C33654c;
import hk.C33658g;
import hk.C33665n;
import hk.C33668q;
import ie.C33960f;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import junit.framework.C35212b;
import md.AbstractC37734d;
import md.C37732b;
import nr.C38004i;
import org.android.agoo.message.MessageService;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p514df.C32548f;
import p548ek.C32825f;
import p658ik.C33987i;
import p658ik.C33988j;
import p658ik.C33989k;
import p688jk.C35159e;
import p790ns.C38006a;
import p899qv.C39327a;
import p961t9.C40262a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CreateNoticeEditorActivity extends BaseActivity {

    /* renamed from: s1 */
    public static final String f70031s1 = "CreateNoticeEditorActivity";

    /* renamed from: t1 */
    public static final int f70032t1 = 65297;

    /* renamed from: u1 */
    public static final int f70033u1 = 65298;

    /* renamed from: v1 */
    public static final int f70034v1 = 65299;

    /* renamed from: w1 */
    public static final int f70035w1 = 65300;

    /* renamed from: x1 */
    public static final int f70036x1 = 65301;

    /* renamed from: y1 */
    public static final int f70037y1 = 65302;

    /* renamed from: z1 */
    public static final int f70038z1 = 1;

    /* renamed from: A */
    public int f70039A;

    /* renamed from: C */
    public String f70041C;

    /* renamed from: C0 */
    public NoticeInfo f70042C0;

    /* renamed from: G */
    public int f70046G;

    /* renamed from: H */
    public int f70047H;

    /* renamed from: I */
    public long f70048I;

    /* renamed from: J */
    public int f70049J;

    /* renamed from: K */
    public int f70050K;

    /* renamed from: M */
    public int f70052M;

    /* renamed from: O */
    public boolean f70054O;

    /* renamed from: P0 */
    public long f70056P0;

    /* renamed from: R */
    public NoticeRemindInfo f70058R;

    /* renamed from: U */
    public EditorData f70061U;

    /* renamed from: V0 */
    public String f70063V0;

    /* renamed from: W0 */
    public EditorData f70065W0;

    /* renamed from: X */
    public boolean f70066X;

    /* renamed from: X0 */
    public boolean f70067X0;

    /* renamed from: Y */
    public Timer f70068Y;

    /* renamed from: Y0 */
    public String f70069Y0;

    /* renamed from: Z */
    public String f70070Z;

    /* renamed from: Z0 */
    public boolean f70071Z0;

    /* renamed from: a */
    public CToolbar f70072a;

    /* renamed from: a0 */
    public boolean f70073a0;

    /* renamed from: a1 */
    public Note f70074a1;

    /* renamed from: b */
    public NoticeHtmlEditorFragment f70075b;

    /* renamed from: b0 */
    public boolean f70076b0;

    /* renamed from: b1 */
    public Note f70077b1;

    /* renamed from: c */
    public NoticeViewModel f70078c;

    /* renamed from: c1 */
    public String f70080c1;

    /* renamed from: d */
    public C33658g f70081d;

    /* renamed from: d1 */
    public String f70082d1;

    /* renamed from: e */
    public C33653b f70083e;

    /* renamed from: e1 */
    public String f70084e1;

    /* renamed from: f1 */
    public ArrayList<NoticePersonnelInfo> f70086f1;

    /* renamed from: g */
    public View f70087g;

    /* renamed from: g1 */
    public ArrayList<NoticePersonnelInfo> f70088g1;

    /* renamed from: h */
    public TextView f70089h;

    /* renamed from: h1 */
    public boolean f70090h1;

    /* renamed from: i */
    public View f70091i;

    /* renamed from: i1 */
    public boolean f70092i1;

    /* renamed from: j */
    public C22758b f70093j;

    /* renamed from: j1 */
    public boolean f70094j1;

    /* renamed from: l1 */
    public C19062a f70098l1;

    /* renamed from: n */
    public String f70101n;

    /* renamed from: n1 */
    public boolean f70102n1;

    /* renamed from: o */
    public boolean f70103o;

    /* renamed from: o1 */
    public int f70104o1;

    /* renamed from: p */
    public String f70105p;

    /* renamed from: q1 */
    public CustomerDialog f70108q1;

    /* renamed from: r */
    public int f70109r;

    /* renamed from: s */
    public int f70111s;

    /* renamed from: t */
    public String f70112t;

    /* renamed from: u */
    public String f70113u;

    /* renamed from: v */
    public NoticeInfo f70114v;

    /* renamed from: x */
    public int f70116x;

    /* renamed from: y */
    public Bundle f70117y;

    /* renamed from: z */
    public NoticeInfo f70118z;

    /* renamed from: f */
    public Handler f70085f = new Handler();

    /* renamed from: k */
    public SelPersonInfo f70095k = new SelPersonInfo();

    /* renamed from: l */
    public SelPersonInfo f70097l = new SelPersonInfo();

    /* renamed from: m */
    public List<ContactPersonInfo> f70099m = new ArrayList();

    /* renamed from: q */
    public boolean f70107q = true;

    /* renamed from: w */
    public ArrayList<NoticeInfo> f70115w = new ArrayList<>();

    /* renamed from: B */
    public int f70040B = 0;

    /* renamed from: D */
    public List<Clazz> f70043D = new ArrayList();

    /* renamed from: E */
    public ArrayList<Attachment> f70044E = new ArrayList<>();

    /* renamed from: F */
    public String f70045F = "1";

    /* renamed from: L */
    public int f70051L = -1;

    /* renamed from: N */
    public String f70053N = "";

    /* renamed from: P */
    public boolean f70055P = false;

    /* renamed from: Q */
    public boolean f70057Q = false;

    /* renamed from: S */
    public ExecutorService f70059S = Executors.newSingleThreadExecutor();

    /* renamed from: T */
    public Executor f70060T = C10881c.m41488h(2);

    /* renamed from: V */
    public Bundle f70062V = new Bundle();

    /* renamed from: W */
    public int[] f70064W = null;

    /* renamed from: c0 */
    public String f70079c0 = "";

    /* renamed from: k1 */
    public int f70096k1 = 0;

    /* renamed from: m1 */
    public int f70100m1 = 0;

    /* renamed from: p1 */
    public int f70106p1 = 0;

    /* renamed from: r1 */
    public final C19066f.v f70110r1 = new C19162g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class FanyaNoticeMissionItemModel implements Serializable {
        private String cid;
        private String stuid;

        public /* synthetic */ FanyaNoticeMissionItemModel(CreateNoticeEditorActivity createNoticeEditorActivity, String str, String str2, C19170k c19170k) {
            this(str, str2);
        }

        private FanyaNoticeMissionItemModel(String cid, String stuid) {
            this.cid = cid;
            this.stuid = stuid;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$a */
    public class C19150a implements ViewOnClickListenerC19730f.a {

        /* renamed from: a */
        public final /* synthetic */ EditorData f70119a;

        public C19150a(final EditorData val$editorData) {
            this.f70119a = val$editorData;
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19730f.a
        /* renamed from: a */
        public void mo57225a() {
            C24204b.m98720h0();
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19730f.a
        /* renamed from: b */
        public void mo57226b() {
            C24204b.m98724j0();
            if (CreateNoticeEditorActivity.this.f70118z == null || CreateNoticeEditorActivity.this.f70118z.getSendTime() <= 0) {
                CreateNoticeEditorActivity.this.f70048I = 0L;
            }
            CreateNoticeEditorActivity.this.m75545N7(this.f70119a, true);
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19730f.a
        /* renamed from: c */
        public void mo57227c() {
            C24204b.m98722i0();
            CreateNoticeEditorActivity.this.m75559X6(this.f70119a);
            CreateNoticeEditorActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$a0 */
    public class DialogInterfaceOnClickListenerC19151a0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC19151a0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (CreateNoticeEditorActivity.this.f70065W0 != null) {
                CreateNoticeEditorActivity createNoticeEditorActivity = CreateNoticeEditorActivity.this;
                createNoticeEditorActivity.m75587y7(createNoticeEditorActivity.f70065W0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$b */
    public class C19152b implements PopupWindow.OnDismissListener {
        public C19152b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (C8104e.m30969l().m30986t()) {
                C8163b.m31316i(CreateNoticeEditorActivity.this.getWindow(), C8104e.m30969l().m30982p(), -1, true);
            } else {
                C8163b.m31317j(CreateNoticeEditorActivity.this.getWindow(), -1, true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$b0 */
    public class DialogInterfaceOnClickListenerC19153b0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC19153b0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (CreateNoticeEditorActivity.this.f70065W0 != null) {
                CreateNoticeEditorActivity createNoticeEditorActivity = CreateNoticeEditorActivity.this;
                createNoticeEditorActivity.m75545N7(createNoticeEditorActivity.f70065W0, true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$c */
    public class RunnableC19154c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$autoExit;
        final /* synthetic */ EditorData val$editorData;

        public RunnableC19154c(final EditorData val$editorData, final boolean val$autoExit) {
            this.val$editorData = val$editorData;
            this.val$autoExit = val$autoExit;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateNoticeEditorActivity.this.m75547P7(this.val$editorData, this.val$autoExit);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$c0 */
    public class DialogInterfaceOnClickListenerC19155c0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC19155c0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (CreateNoticeEditorActivity.this.f70065W0 != null) {
                CreateNoticeEditorActivity createNoticeEditorActivity = CreateNoticeEditorActivity.this;
                createNoticeEditorActivity.m75587y7(createNoticeEditorActivity.f70065W0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$d */
    public class DialogInterfaceOnClickListenerC19156d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditorData f70125a;

        /* renamed from: b */
        public final /* synthetic */ boolean f70126b;

        public DialogInterfaceOnClickListenerC19156d(final EditorData val$editorData, final boolean val$autoExit) {
            this.f70125a = val$editorData;
            this.f70126b = val$autoExit;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CreateNoticeEditorActivity.this.m75547P7(this.f70125a, this.f70126b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$d0 */
    public class DialogInterfaceOnClickListenerC19157d0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC19157d0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (CreateNoticeEditorActivity.this.f70065W0 != null) {
                CreateNoticeEditorActivity createNoticeEditorActivity = CreateNoticeEditorActivity.this;
                createNoticeEditorActivity.m75545N7(createNoticeEditorActivity.f70065W0, true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$e */
    public class DialogInterfaceOnClickListenerC19158e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditorData f70129a;

        /* renamed from: b */
        public final /* synthetic */ boolean f70130b;

        public DialogInterfaceOnClickListenerC19158e(final EditorData val$editorData, final boolean val$autoExit) {
            this.f70129a = val$editorData;
            this.f70130b = val$autoExit;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            CreateNoticeEditorActivity.this.m75476V7(0L);
            CreateNoticeEditorActivity.this.m75547P7(this.f70129a, this.f70130b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$e0 */
    public class DialogInterfaceOnClickListenerC19159e0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC19159e0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CreateNoticeEditorActivity.this.startActivity(new Intent(CreateNoticeEditorActivity.this, (Class<?>) MyInfoEditActivity.class));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$f */
    public class RunnableC19160f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$autoExit;
        final /* synthetic */ NoticeInfo val$noticeInfo2;

        public RunnableC19160f(final boolean val$autoExit, final NoticeInfo val$noticeInfo2) {
            this.val$autoExit = val$autoExit;
            this.val$noticeInfo2 = val$noticeInfo2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EventBus.getDefault().post(new C33987i());
            if (this.val$autoExit) {
                C6335d.m22919d().m23008u().mo22909i(CreateNoticeEditorActivity.f70031s1, "saveNoticeInfo start uploadNoticeDraft--");
                if (CreateNoticeEditorActivity.this.f70068Y != null) {
                    CreateNoticeEditorActivity.this.f70068Y.cancel();
                }
                C19066f.m74974E(CreateNoticeEditorActivity.this).m75017c0(this.val$noticeInfo2.getUu_id());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$f0 */
    public class C19161f0 implements Observer<C32518b<Result<String>>> {
        public C19161f0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<String>> response) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$g */
    public class C19162g implements C19066f.v {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$g$a */
        public class a implements C19736l.c {

            /* renamed from: a */
            public final /* synthetic */ NoticeInfo f70135a;

            /* renamed from: b */
            public final /* synthetic */ String f70136b;

            /* renamed from: c */
            public final /* synthetic */ String f70137c;

            /* renamed from: d */
            public final /* synthetic */ String f70138d;

            /* renamed from: e */
            public final /* synthetic */ C19736l f70139e;

            public a(final NoticeInfo val$noticeInfo, final String val$files_url, final String val$attachment_json, final String val$rtf_content, final C19736l val$verifyPwdPopup) {
                this.f70135a = val$noticeInfo;
                this.f70136b = val$files_url;
                this.f70137c = val$attachment_json;
                this.f70138d = val$rtf_content;
                this.f70139e = val$verifyPwdPopup;
            }

            @Override // com.chaoxing.mobile.notify.widget.C19736l.c
            /* renamed from: a */
            public void mo75423a(String value) {
                C19066f.m74974E(CreateNoticeEditorActivity.this).m75011X(value);
                C19066f.m74974E(CreateNoticeEditorActivity.this).m75006R(this.f70135a, this.f70136b, this.f70137c, this.f70138d);
                this.f70139e.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$g$b */
        public class b implements PopupWindow.OnDismissListener {
            public b() {
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                C19066f.m74974E(CreateNoticeEditorActivity.this).m75011X("");
            }
        }

        public C19162g() {
        }

        @Override // com.chaoxing.mobile.notify.C19066f.v
        /* renamed from: a */
        public void mo75044a(C32518b<TData<String>> response, NoticeInfo noticeInfo, String files_url, String attachment_json, String rtf_content) {
            C19162g c19162g;
            if (response.m132376g()) {
                TData<String> tData = response.f125855c;
                if (tData != null && noticeInfo != null) {
                    int result = tData.getResult();
                    C6335d.m22919d().m23008u().mo22909i(CreateNoticeEditorActivity.f70031s1, " result " + result + " Uu_id== " + noticeInfo.getUu_id() + " sendTime ==  " + noticeInfo.getSendTime() + " noticeInfo.getId()== " + noticeInfo.getId());
                    if (result == 1) {
                        if (noticeInfo.getSendTime() > 0) {
                            CreateNoticeEditorActivity createNoticeEditorActivity = CreateNoticeEditorActivity.this;
                            C6518a.m23606k(createNoticeEditorActivity, createNoticeEditorActivity.getString(C8207R.string.notice_timed_send_save_to_draft)).m23623s();
                        }
                        C19066f.m74974E(CreateNoticeEditorActivity.this).m75005Q(noticeInfo);
                        CreateNoticeEditorActivity.this.finish();
                    } else {
                        String errorMsg = tData.getErrorMsg();
                        C6335d.m22919d().m23008u().mo22909i(CreateNoticeEditorActivity.f70031s1, " onUpdateNoticeDraftData errorMsg: " + errorMsg);
                        if (result != -1 && result != -2) {
                            if (result == -3) {
                                if (CreateNoticeEditorActivity.this.f70075b != null) {
                                    CreateNoticeEditorActivity.this.f70075b.m75903uf();
                                }
                                C6518a.m23606k(CreateNoticeEditorActivity.this, errorMsg).m23618n(17, 0, 0).m23623s();
                            } else {
                                if (noticeInfo.getSendTime() > 0) {
                                    C6518a.m23606k(CreateNoticeEditorActivity.this, errorMsg).m23618n(17, 0, 0).m23623s();
                                    noticeInfo.setSendTime(0L);
                                    C19066f.m74974E(CreateNoticeEditorActivity.this).m75006R(noticeInfo, files_url, attachment_json, rtf_content);
                                    return;
                                }
                                C6518a.m23606k(CreateNoticeEditorActivity.this, errorMsg).m23618n(17, 0, 0).m23623s();
                            }
                        } else {
                            C19736l c19736l = new C19736l(CreateNoticeEditorActivity.this);
                            c19736l.m77739c();
                            c19736l.m77743g(errorMsg);
                            if (result == -2) {
                                c19736l.m77742f();
                            }
                            a aVar = new a(noticeInfo, files_url, attachment_json, rtf_content, c19736l);
                            c19162g = this;
                            c19736l.m77741e(aVar);
                            c19736l.setOnDismissListener(new b());
                            c19736l.m77744h();
                        }
                    }
                    c19162g = this;
                } else {
                    c19162g = this;
                }
                C19066f.m74974E(CreateNoticeEditorActivity.this).m75007S();
                return;
            }
            if (response.m132373d()) {
                C19066f.m74974E(CreateNoticeEditorActivity.this).m75008T();
                C6335d.m22919d().m23008u().mo22911w(CreateNoticeEditorActivity.f70031s1, "onUpdateNoticeDraftData isError--");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$g0 */
    public class C19163g0 extends C2815a<ArrayList<TopicImage>> {
        public C19163g0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$h */
    public class RunnableC19164h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$autoExit;

        public RunnableC19164h(final boolean val$autoExit) {
            this.val$autoExit = val$autoExit;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EventBus.getDefault().post(new C33987i());
            if (this.val$autoExit) {
                if (CreateNoticeEditorActivity.this.f70068Y != null) {
                    CreateNoticeEditorActivity.this.f70068Y.cancel();
                }
                C17353h.m67404p(CreateNoticeEditorActivity.this).m67411r();
                CreateNoticeEditorActivity.this.finish();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$h0 */
    public class C19165h0 implements InterfaceC40499d<String> {

        /* renamed from: a */
        public final /* synthetic */ int f70143a;

        /* renamed from: b */
        public final /* synthetic */ int f70144b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$h0$a */
        public class a implements Observer<C32518b<TData<NoticeRecentReceiverDataInfo>>> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(C32518b<TData<NoticeRecentReceiverDataInfo>> response) {
                TData<NoticeRecentReceiverDataInfo> tData;
                int i11;
                if (response.m132376g() && (tData = response.f125855c) != null) {
                    if (tData.getResult() == 1) {
                        NoticeRecentReceiverDataInfo data = tData.getData();
                        List<NotifyHistory> addResult = data.getAddResult();
                        List<NotifyHistory> delResult = data.getDelResult();
                        if (!C33960f.m137131g(addResult)) {
                            Iterator<NotifyHistory> it = addResult.iterator();
                            while (it.hasNext()) {
                                CreateNoticeEditorActivity.this.f70083e.m136025g(it.next());
                            }
                        }
                        if (!C33960f.m137131g(delResult)) {
                            String puid = AccountManager.m97946E().m97969F().getPuid();
                            for (NotifyHistory notifyHistory : delResult) {
                                C33653b c33653b = CreateNoticeEditorActivity.this.f70083e;
                                String id2 = notifyHistory.getId();
                                String uuid = notifyHistory.getUuid();
                                if (C19165h0.this.f70143a == 0) {
                                    i11 = 1000;
                                } else {
                                    i11 = 0;
                                }
                                c33653b.m136020b(puid, id2, uuid, i11);
                            }
                            return;
                        }
                        return;
                    }
                    if (tData.getResult() == 0) {
                        C6335d.m22919d().m23008u().mo22909i(CreateNoticeEditorActivity.f70031s1, " getResult() == 0 " + tData.getErrorMsg());
                    }
                }
            }
        }

        public C19165h0(final int val$sourceType, final int val$type) {
            this.f70143a = val$sourceType;
            this.f70144b = val$type;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String recentReceiver) {
            String str;
            String str2;
            C6335d.m22919d().m23008u().mo22909i(CreateNoticeEditorActivity.f70031s1, "addOrUpdateRecentReceiver " + this.f70143a + " -- " + this.f70144b);
            NoticeViewModel noticeViewModel = CreateNoticeEditorActivity.this.f70078c;
            if (this.f70143a == 0) {
                str = Constants.DEFAULT_UIN;
            } else {
                str = "0";
            }
            int i11 = this.f70144b;
            if (i11 != 0) {
                str2 = "";
            } else {
                str2 = recentReceiver;
            }
            if (i11 != 1) {
                recentReceiver = "";
            }
            noticeViewModel.m77471f(str, str2, recentReceiver).observe(CreateNoticeEditorActivity.this, new a());
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C6335d.m22919d().m23008u().mo22907e(CreateNoticeEditorActivity.f70031s1, " onError: " + tr2.getMessage());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$i */
    public class C19166i implements Observer<Note> {

        /* renamed from: a */
        public final /* synthetic */ EditorData f70147a;

        public C19166i(final EditorData val$editorData) {
            this.f70147a = val$editorData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note != null) {
                CreateNoticeEditorActivity.this.m75573l8(this.f70147a, note);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$i0 */
    public class C19167i0 implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ NotifyHistory f70149a;

        public C19167i0(final NotifyHistory val$notifyHistory) {
            this.f70149a = val$notifyHistory;
        }

        /* renamed from: a */
        public String m75592a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM75060b = C19071k.m75059a(CreateNoticeEditorActivity.this).m75060b(this.f70149a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM75060b;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM75592a = m75592a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM75592a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$j */
    public class C19168j implements InterfaceC40499d<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ HashMap f70151a;

        public C19168j(final HashMap val$hashMap) {
            this.f70151a = val$hashMap;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<String> data) {
            if (data == null) {
                CreateNoticeEditorActivity.this.f70057Q = false;
                CreateNoticeEditorActivity.this.f70087g.setVisibility(8);
            } else if (data.getResult() == 1) {
                CreateNoticeEditorActivity.this.m75572k8(this.f70151a);
            } else {
                CreateNoticeEditorActivity.this.f70057Q = false;
                CreateNoticeEditorActivity.this.f70087g.setVisibility(8);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$j0 */
    public class C19169j0 extends TimerTask {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$j0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (CreateNoticeEditorActivity.this.f70075b != null && !CreateNoticeEditorActivity.this.f70067X0) {
                    CreateNoticeEditorActivity.this.f70075b.m29470Ec(2);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C19169j0() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            CreateNoticeEditorActivity.this.f70085f.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$k */
    public class C19170k extends C2815a<ArrayList<NoticePersonnelInfo>> {
        public C19170k() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$k0 */
    public class RunnableC19171k0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19171k0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8162a.m31305e(CreateNoticeEditorActivity.this.getCurrentFocus());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$l */
    public class C19172l implements Observer<Void> {
        public C19172l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Void unused) {
            CreateNoticeEditorActivity.this.setResult(-1);
            CreateNoticeEditorActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$l0 */
    public class RunnableC19173l0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19173l0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8162a.m31305e(CreateNoticeEditorActivity.this.getCurrentFocus());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$m */
    public class C19174m implements Observer<Note> {

        /* renamed from: a */
        public final /* synthetic */ EditorData f70155a;

        public C19174m(final EditorData val$editorData) {
            this.f70155a = val$editorData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note != null) {
                CreateNoticeEditorActivity.this.m75556U7(this.f70155a, note);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$m0 */
    public class C19175m0 extends C2815a<ExtendParam> {
        public C19175m0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$n */
    public class C19176n implements InterfaceC40499d<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ HashMap f70158a;

        public C19176n(final HashMap val$hashMap) {
            this.f70158a = val$hashMap;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<String> data) {
            if (data == null) {
                CreateNoticeEditorActivity.this.f70057Q = false;
                CreateNoticeEditorActivity.this.f70087g.setVisibility(8);
            } else if (data.getResult() == 1) {
                CreateNoticeEditorActivity.this.m75554T7(this.f70158a);
            } else {
                CreateNoticeEditorActivity.this.f70057Q = false;
                CreateNoticeEditorActivity.this.f70087g.setVisibility(8);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$n0 */
    public class C19177n0 implements NoticeHtmlEditorFragment.InterfaceC19271k {
        public C19177n0() {
        }

        @Override // com.chaoxing.mobile.notify.p239ui.NoticeHtmlEditorFragment.InterfaceC19271k
        /* renamed from: a */
        public void mo75597a(ContactPersonInfo personInfo) {
            CreateNoticeEditorActivity.this.m75465M7(personInfo);
        }

        @Override // com.chaoxing.mobile.notify.p239ui.NoticeHtmlEditorFragment.InterfaceC19271k
        /* renamed from: b */
        public void mo75598b(Clazz clazz) {
            CreateNoticeEditorActivity.this.f70043D.remove(clazz);
        }

        @Override // com.chaoxing.mobile.notify.p239ui.NoticeHtmlEditorFragment.InterfaceC19271k
        /* renamed from: c */
        public void mo75599c(boolean show) {
            CreateNoticeEditorActivity.this.f70071Z0 = show;
            CreateNoticeEditorActivity.this.f70091i.setVisibility(show ? 0 : 8);
        }

        @Override // com.chaoxing.mobile.notify.p239ui.NoticeHtmlEditorFragment.InterfaceC19271k
        /* renamed from: d */
        public void mo75600d(int type) {
            if (type == 0) {
                CreateNoticeEditorActivity.this.m75515r6();
                return;
            }
            if (type == 1) {
                CreateNoticeEditorActivity.this.m75517s6();
            } else if (type == 2) {
                CreateNoticeEditorActivity.this.m75533D7();
            } else if (type == 3) {
                CreateNoticeEditorActivity.this.m75535E7();
            }
        }

        @Override // com.chaoxing.mobile.notify.p239ui.NoticeHtmlEditorFragment.InterfaceC19271k
        /* renamed from: e */
        public void mo75601e() {
            CreateNoticeEditorActivity.this.m75529z6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$o */
    public class C19178o implements Observer<Void> {
        public C19178o() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Void unused) {
            CreateNoticeEditorActivity.this.setResult(-1);
            CreateNoticeEditorActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$o0 */
    public class C19179o0 implements CommonHtmlEditorFragment.InterfaceC7749m2 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$o0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ boolean val$isContent;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$o0$a$a, reason: collision with other inner class name */
            public class C42120a extends AbstractC37734d {
                public C42120a() {
                }

                @Override // md.AbstractC37734d
                /* renamed from: c */
                public void mo29676c(String result) {
                    CreateNoticeEditorActivity.this.f70076b0 = TextUtils.equals(result, "false");
                    CreateNoticeEditorActivity.this.m75529z6();
                    if (CreateNoticeEditorActivity.this.f70094j1 || !CreateNoticeEditorActivity.this.f70076b0) {
                        return;
                    }
                    C24204b.m98728l0();
                    CreateNoticeEditorActivity.this.f70094j1 = true;
                }
            }

            public a(final boolean val$isContent) {
                this.val$isContent = val$isContent;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CreateNoticeEditorActivity.this.f70073a0 = this.val$isContent;
                CreateNoticeEditorActivity.this.f70075b.m75906xf(new C42120a());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$o0$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ UploadAttachment val$attachment;

            public b(final UploadAttachment val$attachment) {
                this.val$attachment = val$attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C8700c4.m33018k(CreateNoticeEditorActivity.this).m33022g(this.val$attachment);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C19179o0() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: X */
        public void mo29695X(boolean isContent) {
            CreateNoticeEditorActivity.this.f70085f.post(new a(isContent));
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: c0 */
        public boolean mo29700c0() {
            return !CreateNoticeEditorActivity.this.f70071Z0;
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: g0 */
        public void mo29704g0(UploadAttachment attachment) {
            CreateNoticeEditorActivity.this.f70085f.postDelayed(new b(attachment), 500L);
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: Y */
        public void mo29696Y(EditorData editorData, boolean isRecording, int action) {
            if (!CommonUtils.isFastClick(String.valueOf(hashCode() + action), 1000L)) {
                if (action != 0) {
                    if (action != 1) {
                        if (action == 2) {
                            CreateNoticeEditorActivity.this.m75584v6(editorData);
                            return;
                        }
                        return;
                    } else if (isRecording) {
                        C6518a.m23606k(CreateNoticeEditorActivity.this, "正在录音,请稍后再试").m23623s();
                        return;
                    } else if (!CreateNoticeEditorActivity.this.m75576o7(editorData)) {
                        CreateNoticeEditorActivity.this.f70065W0 = editorData;
                        CreateNoticeEditorActivity.this.m75587y7(editorData);
                        return;
                    } else {
                        C6518a.m23606k(CreateNoticeEditorActivity.this, "有文件未上传").m23623s();
                        return;
                    }
                }
                if (isRecording) {
                    C6518a.m23606k(CreateNoticeEditorActivity.this, "正在录音,请稍后再试").m23623s();
                } else if (!CreateNoticeEditorActivity.this.m75576o7(editorData)) {
                    CreateNoticeEditorActivity.this.m75586x7(editorData);
                } else {
                    C6518a.m23606k(CreateNoticeEditorActivity.this, "有文件未上传").m23623s();
                }
            }
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: T */
        public void mo29693T(String type) {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: f0 */
        public void mo29703f0(boolean isChange) {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: z */
        public void mo29706z(Attachment attachment) {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: K */
        public void mo29691K() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: V */
        public void mo29694V() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: Z */
        public void mo29697Z() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: b0 */
        public void mo29699b0() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: d0 */
        public void mo29701d0() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: e0 */
        public void mo29702e0() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: q */
        public void mo29705q() {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: a0 */
        public void mo29698a0(boolean isContent, int action) {
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment.InterfaceC7749m2
        /* renamed from: O */
        public void mo29692O(int time, String cid, String attachmentStr) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$p */
    public class C19180p implements C7684a.d {

        /* renamed from: a */
        public final /* synthetic */ HashMap f70164a;

        /* renamed from: b */
        public final /* synthetic */ EditorData f70165b;

        public C19180p(final HashMap val$hashMap, final EditorData val$editorData) {
            this.f70164a = val$hashMap;
            this.f70165b = val$editorData;
        }

        @Override // com.chaoxing.libhtmleditor.manager.C7684a.d
        /* renamed from: a */
        public void mo29111a(String content, List<String> imageList) {
            this.f70164a.put("rtf_content", content + "");
            if (imageList.size() > 0) {
                this.f70164a.put("files_url", CreateNoticeEditorActivity.this.m75519t6(imageList));
            }
            CreateNoticeEditorActivity.this.m75566f8(this.f70164a, this.f70165b);
        }

        @Override // com.chaoxing.libhtmleditor.manager.C7684a.d
        /* renamed from: b */
        public void mo29112b() {
            CreateNoticeEditorActivity.this.f70057Q = false;
            C6518a.m23606k(CreateNoticeEditorActivity.this, "转换失败").m23617m(1).m23623s();
            CreateNoticeEditorActivity.this.m75481X7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$p0 */
    public class C19181p0 extends C2815a<ExtendParam> {
        public C19181p0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$q */
    public class C19182q implements Observer<C32518b<TData<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ EditorData f70168a;

        public C19182q(final EditorData val$editorData) {
            this.f70168a = val$editorData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> response) {
            NoticeInfo noticeInfoM136072m;
            if (response.m132376g()) {
                CreateNoticeEditorActivity.this.f70057Q = false;
                CreateNoticeEditorActivity.this.f70087g.setVisibility(8);
                TData<NoticeInfo> tData = response.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        if (CreateNoticeEditorActivity.this.f70068Y != null) {
                            CreateNoticeEditorActivity.this.f70068Y.cancel();
                        }
                        if (CreateNoticeEditorActivity.this.f70116x == C10883e.f36850d0 || (CreateNoticeEditorActivity.this.f70118z != null && "1".equals(CreateNoticeEditorActivity.this.f70118z.getType_notice()))) {
                            if (CreateNoticeEditorActivity.this.f70118z != null) {
                                noticeInfoM136072m = CreateNoticeEditorActivity.this.f70081d.m136072m(String.valueOf(CreateNoticeEditorActivity.this.f70118z.getId()));
                            } else {
                                noticeInfoM136072m = null;
                            }
                            if (noticeInfoM136072m != null) {
                                CreateNoticeEditorActivity.this.f70081d.delete(noticeInfoM136072m.getUu_id());
                                C19066f.m74974E(CreateNoticeEditorActivity.this).m75017c0(noticeInfoM136072m.getUu_id());
                            }
                            EventBus.getDefault().post(new C33987i());
                        }
                        Intent intent = new Intent();
                        C12265d.m47318b().m47322e("noticeInfo", tData.getData());
                        CreateNoticeEditorActivity.this.setResult(-1, intent);
                        CreateNoticeEditorActivity.this.finish();
                        C6518a.m23606k(CreateNoticeEditorActivity.this, tData.getMsg()).m23623s();
                        return;
                    }
                    if (tData.getResult() == -4) {
                        CreateNoticeEditorActivity.this.m75560Y6(tData.getMsg(), this.f70168a, tData.getErrorMsg());
                        return;
                    } else if (tData.getErrorCode() == 804032) {
                        CreateNoticeEditorActivity.this.m75491c8(tData.getErrorMsg());
                        return;
                    } else {
                        C6518a.m23606k(CreateNoticeEditorActivity.this, tData.getErrorMsg()).m23623s();
                        CreateNoticeEditorActivity.this.m75481X7();
                        return;
                    }
                }
                return;
            }
            if (response.m132373d()) {
                CreateNoticeEditorActivity.this.f70057Q = false;
                CreateNoticeEditorActivity.this.f70087g.setVisibility(8);
                CreateNoticeEditorActivity.this.m75481X7();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$q0 */
    public class C19183q0 implements ViewOnClickListenerC19731g.a {

        /* renamed from: a */
        public final /* synthetic */ EditorData f70170a;

        public C19183q0(final EditorData val$editorData) {
            this.f70170a = val$editorData;
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19731g.a
        /* renamed from: b */
        public void mo75446b() {
            if ((CreateNoticeEditorActivity.this.f70118z == null || CreateNoticeEditorActivity.this.f70118z.getSendTime() <= 0) && CreateNoticeEditorActivity.this.f70116x != C10883e.f36848c0) {
                CreateNoticeEditorActivity.this.f70048I = 0L;
            }
            CreateNoticeEditorActivity.this.m75545N7(this.f70170a, true);
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19731g.a
        /* renamed from: c */
        public void mo75447c() {
            CreateNoticeEditorActivity.this.m75558W6(this.f70170a);
        }

        @Override // com.chaoxing.mobile.notify.widget.ViewOnClickListenerC19731g.a
        /* renamed from: a */
        public void mo75445a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$r */
    public class C19184r implements C7684a.d {

        /* renamed from: a */
        public final /* synthetic */ HashMap f70172a;

        /* renamed from: b */
        public final /* synthetic */ EditorData f70173b;

        public C19184r(final HashMap val$hashMap, final EditorData val$editorData) {
            this.f70172a = val$hashMap;
            this.f70173b = val$editorData;
        }

        @Override // com.chaoxing.libhtmleditor.manager.C7684a.d
        /* renamed from: a */
        public void mo29111a(String content, List<String> imageList) {
            this.f70172a.put("rtf_content", content + "");
            if (imageList.size() > 0) {
                this.f70172a.put("files_url", CreateNoticeEditorActivity.this.m75519t6(imageList));
            }
            if (CreateNoticeEditorActivity.this.f70116x == C10883e.f36833Q) {
                CreateNoticeEditorActivity.this.m75575m8(this.f70172a, this.f70173b);
            } else {
                CreateNoticeEditorActivity.this.m75579p8(this.f70172a, this.f70173b);
            }
        }

        @Override // com.chaoxing.libhtmleditor.manager.C7684a.d
        /* renamed from: b */
        public void mo29112b() {
            CreateNoticeEditorActivity.this.f70055P = false;
            CreateNoticeEditorActivity createNoticeEditorActivity = CreateNoticeEditorActivity.this;
            C6518a.m23606k(createNoticeEditorActivity, createNoticeEditorActivity.getString(C8207R.string.image_convert_failed_toast)).m23617m(1).m23623s();
            CreateNoticeEditorActivity.this.m75563d8();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$r0 */
    public class C19185r0 implements PopupWindow.OnDismissListener {
        public C19185r0() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (C8104e.m30969l().m30986t()) {
                C8163b.m31316i(CreateNoticeEditorActivity.this.getWindow(), C8104e.m30969l().m30982p(), -1, true);
            } else {
                C8163b.m31317j(CreateNoticeEditorActivity.this.getWindow(), -1, true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$s */
    public class C19186s implements Observer<C32518b<TData<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ EditorData f70176a;

        public C19186s(final EditorData val$editorData) {
            this.f70176a = val$editorData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> response) {
            if (response.m132376g()) {
                CreateNoticeEditorActivity.this.f70055P = false;
                CreateNoticeEditorActivity.this.m75561Z6(response.f125855c, this.f70176a);
            } else if (response.m132373d()) {
                CreateNoticeEditorActivity.this.f70055P = false;
                CreateNoticeEditorActivity.this.f70087g.setVisibility(8);
                CreateNoticeEditorActivity.this.m75481X7();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$t */
    public class C19187t implements Observer<C32518b<TData<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ EditorData f70178a;

        public C19187t(final EditorData val$editorData) {
            this.f70178a = val$editorData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeInfo>> response) {
            if (response.m132376g()) {
                CreateNoticeEditorActivity.this.f70055P = false;
                C6335d.m22919d().m23008u().mo22909i(CreateNoticeEditorActivity.f70031s1, "getUploadParams----sendNotice接口成功");
                CreateNoticeEditorActivity.this.m75561Z6(response.f125855c, this.f70178a);
            } else if (response.m132373d()) {
                CreateNoticeEditorActivity.this.f70055P = false;
                C6335d.m22919d().m23008u().mo22909i(CreateNoticeEditorActivity.f70031s1, "getUploadParams----sendNotice接口失败");
                CreateNoticeEditorActivity.this.f70087g.setVisibility(8);
                CreateNoticeEditorActivity.this.m75481X7();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$u */
    public class C19188u implements C19736l.c {

        /* renamed from: a */
        public final /* synthetic */ EditorData f70180a;

        /* renamed from: b */
        public final /* synthetic */ C19736l f70181b;

        public C19188u(final EditorData val$editorData, final C19736l val$verifyPwdPopup) {
            this.f70180a = val$editorData;
            this.f70181b = val$verifyPwdPopup;
        }

        @Override // com.chaoxing.mobile.notify.widget.C19736l.c
        /* renamed from: a */
        public void mo75423a(String value) {
            CreateNoticeEditorActivity.this.f70053N = value;
            CreateNoticeEditorActivity.this.m75577o8(this.f70180a);
            this.f70181b.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$v */
    public class C19189v extends C2815a<ArrayList<NoticePersonnelInfo>> {
        public C19189v() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$w */
    public class C19190w implements PopupWindow.OnDismissListener {
        public C19190w() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            CreateNoticeEditorActivity.this.f70053N = "";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$x */
    public class C19191x extends C2815a<ArrayList<String>> {
        public C19191x() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$y */
    public class C19192y implements Observer<C32518b<TMsg<NoticeInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ int f70186a;

        /* renamed from: b */
        public final /* synthetic */ EditorData f70187b;

        /* renamed from: c */
        public final /* synthetic */ List f70188c;

        public C19192y(final int val$id, final EditorData val$editorData, final List val$attachmentReminds) {
            this.f70186a = val$id;
            this.f70187b = val$editorData;
            this.f70188c = val$attachmentReminds;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<NoticeInfo>> response) {
            if (response.m132376g()) {
                TMsg<NoticeInfo> tMsg = response.f125855c;
                if (tMsg != null) {
                    if (tMsg.getResult() == 1) {
                        CreateNoticeEditorActivity.this.m75541K7(this.f70186a, this.f70187b);
                        NoticeInfo msg = tMsg.getMsg();
                        if (!this.f70188c.isEmpty()) {
                            ArrayList arrayList = new ArrayList();
                            String strM107913D = null;
                            for (Attachment attachment : this.f70188c) {
                                if (strM107913D == null) {
                                    strM107913D = C41243d.m166798a().m107913D(C13449m.m51856q(msg));
                                }
                                AttRemind att_remind = attachment.getAtt_remind();
                                if (att_remind != null) {
                                    if (att_remind.getRemindId() == 0) {
                                        if (att_remind.getRemindBean() != null) {
                                            this.f70188c.add(attachment);
                                            arrayList.add(att_remind.getRemindBean());
                                        }
                                    } else {
                                        C38004i.m156559j(CreateNoticeEditorActivity.this, Long.valueOf(attachment.getAtt_remind().getCreatTime()), strM107913D);
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                List<RemindBean> listM156558i = C38004i.m156558i(CreateNoticeEditorActivity.this, arrayList, strM107913D);
                                Iterator it = this.f70188c.iterator();
                                while (it.hasNext()) {
                                    AttRemind att_remind2 = ((Attachment) it.next()).getAtt_remind();
                                    for (RemindBean remindBean : listM156558i) {
                                        if (remindBean == att_remind2.getRemindBean()) {
                                            att_remind2.setRemindId(remindBean.getId());
                                            att_remind2.setRemindBean(null);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    CreateNoticeEditorActivity.this.m75536F7();
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                CreateNoticeEditorActivity.this.m75481X7();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.CreateNoticeEditorActivity$z */
    public class C19193z implements Observer<C32518b<Result<String>>> {
        public C19193z() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<String>> response) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X7 */
    public void m75481X7() {
        this.f70067X0 = false;
        new CustomerDialog(this).m24858C(getString(C25727R.string.send_fail)).m24864I(getString(C8207R.string.save_note_draft), new DialogInterfaceOnClickListenerC19153b0()).m24869N(getString(C8207R.string.retry), new DialogInterfaceOnClickListenerC19151a0()).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t6 */
    public String m75519t6(List<String> imageList) {
        int i11 = 0;
        while (i11 < imageList.size()) {
            String str = imageList.get(i11);
            if (!str.contains("http") && !str.contains("https")) {
                imageList.remove(str);
                i11--;
            }
            i11++;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < imageList.size(); i12++) {
            String str2 = imageList.get(i12);
            if (i12 == imageList.size() - 1) {
                stringBuffer.append(str2);
            } else {
                stringBuffer.append(str2 + ";");
            }
        }
        return String.valueOf(stringBuffer);
    }

    /* renamed from: S7 */
    public final void m75552S7(EditorData editorData) {
        this.f70055P = true;
        this.f70087g.setVisibility(0);
        if (this.f70077b1 == null) {
            this.f70077b1 = new Note();
        }
        this.f70077b1.setIsRtf(1);
        String str = this.f70082d1;
        if (str != null) {
            this.f70077b1.setNotebookCid(str);
        }
        if (TextUtils.isEmpty(this.f70080c1)) {
            this.f70080c1 = UUID.randomUUID().toString();
        }
        this.f70077b1.setCid(this.f70080c1);
        editorData.setId(this.f70080c1);
        this.f70077b1.setEditorId(editorData.getId());
        editorData.setTitle(this.f70075b.m75904vf());
        this.f70077b1.setEditorData(editorData);
        this.f70077b1.setEditStatus(3);
        this.f70077b1.setTitle(this.f70075b.m75904vf());
        this.f70077b1.setAttachment(editorData.getAttachmentList());
        this.f70077b1.setContent(editorData.getNoteContent());
        C32825f.m133578j().m133600s(this.f70077b1, getApplicationContext()).observe(this, new C19174m(editorData));
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x06a1, code lost:
    
        r0.put("togen", p688jk.C35159e.m139533f(r12.f70095k));
     */
    /* renamed from: V6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m75557V6(EditorData editorData) {
        HashMap<String, String> map = new HashMap<>();
        this.f70095k.updateData(true);
        this.f70097l.updateData(true);
        Set<String> setM75457G6 = m75457G6(this.f70095k);
        Set<String> setM75455F6 = m75455F6(this.f70095k);
        Iterator<String> it = setM75457G6.iterator();
        String strSubstring = "";
        while (it.hasNext()) {
            strSubstring = strSubstring + it.next() + ",";
        }
        if (strSubstring.length() > 0) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        map.put("touids", strSubstring);
        if (C33960f.m137137m(this.f70113u)) {
            try {
                new JSONObject(this.f70113u);
                map.put("cparams", this.f70113u);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        Iterator<String> it2 = setM75455F6.iterator();
        String strSubstring2 = "";
        while (it2.hasNext()) {
            strSubstring2 = strSubstring2 + it2.next() + ",";
        }
        if (strSubstring2.length() > 0) {
            strSubstring2 = strSubstring2.substring(0, strSubstring2.length() - 1);
        }
        map.put("topuids", strSubstring2);
        Iterator<Group> it3 = this.f70095k.list_group.iterator();
        String strSubstring3 = "";
        String strSubstring4 = strSubstring3;
        while (it3.hasNext()) {
            Group next = it3.next();
            if (this.f70039A == 1) {
                strSubstring3 = strSubstring3 + next.getBbsid() + ",";
            } else {
                strSubstring4 = strSubstring4 + next.getId() + ",";
            }
        }
        if (strSubstring3.length() > 0) {
            strSubstring3 = strSubstring3.substring(0, strSubstring3.length() - 1);
        }
        map.put("tobbsids", strSubstring3);
        if (strSubstring4.length() > 0) {
            strSubstring4 = strSubstring4.substring(0, strSubstring4.length() - 1);
        }
        map.put("tocircles", strSubstring4);
        if (this.f70116x == C10883e.f36833Q) {
            map.put("circleId", strSubstring4);
        }
        Iterator it4 = new HashSet(this.f70095k.list_clazz).iterator();
        String strSubstring5 = "";
        while (it4.hasNext()) {
            strSubstring5 = strSubstring5 + ((Clazz) it4.next()).f23564id + ",";
        }
        if (strSubstring5.length() > 0) {
            strSubstring5 = strSubstring5.substring(0, strSubstring5.length() - 1);
        }
        map.put("toclazzids", strSubstring5);
        ArrayList<NoticePersonnelInfo> arrayListM139535h = C35159e.m139535h(this.f70095k);
        if (arrayListM139535h != null && !arrayListM139535h.isEmpty()) {
            Iterator<NoticePersonnelInfo> it5 = arrayListM139535h.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                } else if (it5.next().getType() != 16) {
                    map.put("todeptids", C35159e.m139529b(this.f70095k));
                    break;
                }
            }
        }
        map.put("tozhuantiids", C35159e.m139531d(this.f70095k));
        map.put("uid", AccountManager.m97946E().m97969F().getUid());
        map.put("title", this.f70075b.m75904vf());
        map.put("content", editorData.getText());
        map.put("pcode", this.f70053N);
        ArrayList arrayList = new ArrayList();
        Iterator<NoticeInfo> it6 = this.f70115w.iterator();
        while (it6.hasNext()) {
            arrayList.add(it6.next().getId() + "");
        }
        Collections.reverse(arrayList);
        Iterator it7 = arrayList.iterator();
        String strSubstring6 = "";
        while (it7.hasNext()) {
            strSubstring6 = strSubstring6 + ((String) it7.next()) + ",";
        }
        if (strSubstring6.length() > 0) {
            strSubstring6 = strSubstring6.substring(0, strSubstring6.length() - 1);
        }
        if (this.f70116x != C10883e.f36833Q) {
            map.put("replyFloor", strSubstring6);
        }
        if (!C33960f.m137131g(arrayList)) {
            map.put("replyNoticeId", ((String) arrayList.get(0)) + "");
        }
        if (this.f70058R != null) {
            map.put("send_msg_sms", this.f70058R.getSend_msg_sms() + "");
            map.put("send_msg_time", this.f70058R.getSend_msg_time() + "");
            map.put("send_msg_email", this.f70058R.getSend_msg_email() + "");
            map.put("send_email_time", this.f70058R.getSend_email_time() + "");
            map.put("send_msg_voice", this.f70058R.getSend_msg_voice() + "");
            map.put("send_voice_time", this.f70058R.getSend_voice_time() + "");
            map.put("send_msg_app", this.f70058R.getSend_msg_app() + "");
            map.put("send_app_time", this.f70058R.getSend_app_time() + "");
            map.put("send_msg_wx", this.f70058R.getSend_msg_wx() + "");
            map.put("send_wx_time", this.f70058R.getSend_wx_time() + "");
            map.put("send_msg_sms_self", this.f70058R.getSend_msg_sms_self() + "");
            map.put("send_msg_time_self", this.f70058R.getSend_msg_time_self() + "");
            map.put("send_msg_email_self", this.f70058R.getSend_msg_email_self() + "");
            map.put("send_email_time_self", this.f70058R.getSend_email_time_self() + "");
            map.put("send_msg_voice_self", this.f70058R.getSend_msg_voice_self() + "");
            map.put("send_voice_time_self", this.f70058R.getSend_voice_time_self() + "");
            map.put("send_msg_app_self", this.f70058R.getSend_msg_app_self() + "");
            map.put("send_app_time_self", this.f70058R.getSend_app_time_self() + "");
            map.put("send_msg_wx_self", this.f70058R.getSend_msg_wx_self() + "");
            map.put("send_wx_time_self", this.f70058R.getSend_wx_time_self() + "");
        }
        if (this.f70116x != C10883e.f36833Q) {
            map.put("users", C35159e.m139532e(this.f70095k));
        }
        map.put("tochatids", C35159e.m139528a(this.f70095k));
        map.put("tocc", C35159e.m139534g(this.f70097l));
        if (this.f70039A == 1 && this.f70116x != C10883e.f36833Q) {
            map.put("flag", "course_activity");
            map.put("noticeTarget", C35159e.m139530c(this.f70095k));
        }
        map.put(C33654c.a.f128542f, this.f70052M + "");
        if (this.f70118z != null) {
            map.put(C33654c.a.f128542f, this.f70118z.getSourceType() + "");
            if (!TextUtils.isEmpty(this.f70118z.getTag())) {
                map.put("tag", this.f70118z.getTag());
            }
            if (this.f70103o) {
                map.put("foldId", this.f70118z.getFoldId() + "");
            }
        } else if (!this.f70103o && this.f70109r != 1) {
            map.put(C33654c.a.f128542f, Constants.DEFAULT_UIN);
        }
        if (!TextUtils.isEmpty(this.f70101n)) {
            map.put(C33654c.a.f128542f, "14");
            if (this.f70040B == 1) {
                map.put("tag", "fyjxcourseId" + this.f70101n);
            } else {
                map.put("tag", "courseId" + this.f70101n);
            }
        } else if (!TextUtils.isEmpty(this.f70112t)) {
            map.put("tag", this.f70112t);
            if (this.f70112t.contains("circleId")) {
                map.put(C33654c.a.f128542f, this.f70052M + "");
            }
        }
        Mirror mirrorM32294a = C8528c.m32294a(this.f70041C);
        String moocDomain = mirrorM32294a != null ? mirrorM32294a.getMoocDomain() : "";
        if (this.f70040B == 1) {
            map.put("moocUrl", moocDomain);
        }
        ArrayList<Attachment> attachmentList = editorData.getAttachmentList();
        if (!C33960f.m137131g(attachmentList)) {
            map.put("attachment", C41243d.m166798a().m107913D(attachmentList));
        }
        if (this.f70116x != C10883e.f36833Q) {
            C35159e.m139540m(this.f70096k1);
            if (C22775j0.m91367f(this, "sendCandidate_xr", MessageService.MSG_DB_COMPLETE).equals(MessageService.MSG_DB_COMPLETE)) {
                map.put("letter_mode", this.f70045F);
            } else {
                map.put("letter_mode", "0");
            }
            map.put("orderly_receive", C35159e.m139537j(this.f70095k));
            ArrayList<NoticePersonnelInfo> arrayListM139535h2 = C35159e.m139535h(this.f70095k);
            if (arrayListM139535h2 != null && !arrayListM139535h2.isEmpty()) {
                Iterator<NoticePersonnelInfo> it8 = arrayListM139535h2.iterator();
                while (true) {
                    if (!it8.hasNext()) {
                        break;
                    }
                    NoticePersonnelInfo next2 = it8.next();
                    if (next2.getType() != 14 && next2.getType() != 15 && next2.getType() != 16 && next2.getType() != 17 && next2.getType() != 18) {
                        if (next2.getType() != 1 && next2.getType() != 2 && next2.getType() != 3 && next2.getType() != 4 && next2.getType() != 6) {
                            map.put("togen", C35159e.m139533f(this.f70095k));
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
        }
        map.put("allow_comments", this.f70046G + "");
        map.put(NoticeSettingsActivity.f70942Y0, this.f70047H + "");
        map.put("nonRecCanReadAttachment", this.f70104o1 + "");
        map.put(MapBundleKey.MapObjKey.OBJ_SL_VISI, this.f70106p1 + "");
        map.put(NoticeSettingsActivity.f70937C0, this.f70049J + "");
        if (this.f70050K != 0) {
            map.put(C33665n.f128634J, this.f70050K + "");
        }
        if (this.f70051L != -1) {
            map.put("sendType", this.f70051L + "");
        }
        map.put("isRtf", "1");
        if (!TextUtils.isEmpty(editorData.getContent())) {
            C7684a.m29093o(this).m29098l(editorData.getContent(), new C19184r(map, editorData));
            return;
        }
        map.put("rtf_content", "");
        if (this.f70116x == C10883e.f36833Q) {
            m75575m8(map, editorData);
        } else {
            m75579p8(map, editorData);
        }
    }

    /* renamed from: d8 */
    public final void m75563d8() {
        this.f70067X0 = false;
        new CustomerDialog(this).m24858C(getString(C8207R.string.notice_upload_photo_error)).m24864I(getString(C8207R.string.save_note_draft), new DialogInterfaceOnClickListenerC19157d0()).m24869N(getString(C8207R.string.retry), new DialogInterfaceOnClickListenerC19155c0()).show();
    }

    /* renamed from: g7 */
    public final void m75567g7() {
        Note noteM67271v;
        DataHolder dataHolderM31229e;
        ExtendParam extendParam;
        Intent intent = getIntent();
        SelPersonInfo selPersonInfo = (SelPersonInfo) intent.getParcelableExtra(C33665n.f128666z);
        if (selPersonInfo != null) {
            this.f70095k = selPersonInfo;
        }
        SelPersonInfo selPersonInfo2 = (SelPersonInfo) intent.getParcelableExtra(C33665n.f128625A);
        if (selPersonInfo2 != null) {
            this.f70097l = selPersonInfo2;
        }
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("selSubjectItems");
        if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
            this.f70095k.addPersonList(parcelableArrayListExtra, 10);
        }
        this.f70107q = intent.getBooleanExtra("canChangeReceiver", true);
        this.f70109r = intent.getIntExtra("from_common", 0);
        this.f70111s = intent.getIntExtra(com.taobao.accs.common.Constants.KEY_SEND_TYPE, -1);
        this.f70103o = intent.getBooleanExtra("isRetracement", false);
        this.f70105p = intent.getStringExtra("focusPosition");
        this.f70112t = intent.getStringExtra("tag");
        this.f70113u = intent.getStringExtra("cparams");
        this.f70114v = (NoticeInfo) C12265d.m47318b().m47321d("replyNotice");
        Course course = (Course) C12265d.m47318b().m47320c("course");
        if (course != null) {
            this.f70101n = course.f23564id;
            this.f70040B = course.isMirror;
            this.f70041C = course.fid;
            this.f70069Y0 = course.name;
        }
        int intExtra = intent.getIntExtra("receiver_type", 0);
        this.f70096k1 = intExtra;
        this.f70098l1.m74955c(intExtra);
        if (this.f70114v != null) {
            C12265d.m47318b().m47320c("replyNotice");
        }
        NoticeInfo noticeInfo = this.f70114v;
        if (noticeInfo != null) {
            if (noticeInfo.getSourceType() == 4001 || this.f70114v.getSourceType() == 4002) {
                String content = this.f70114v.getContent();
                String str = content.split("\n")[0];
                if (str.equals("同意") || str.equals("拒绝")) {
                    this.f70114v.setContent(this.f70114v.getCreaterName() + "的审批意见: " + content);
                }
            }
            this.f70115w.add(this.f70114v);
            if (this.f70114v.getReply() != null) {
                this.f70115w.addAll(this.f70114v.getReply());
                this.f70114v.setReply(null);
            }
        }
        int intExtra2 = intent.getIntExtra(C10883e.f36843a, 0);
        this.f70116x = intExtra2;
        if (intExtra2 == C10883e.f36870n0) {
            String stringExtra = intent.getStringExtra("sends");
            if (!TextUtils.isEmpty(stringExtra)) {
                ArrayList<NoticePersonnelInfo> arrayList = (ArrayList) C41243d.m166798a().m107936s(stringExtra, new C19170k().m2969g());
                this.f70086f1 = arrayList;
                if (!C33960f.m137131g(arrayList)) {
                    this.f70095k = m75550R6(this.f70086f1);
                }
            }
            String stringExtra2 = intent.getStringExtra("toccs");
            if (!TextUtils.isEmpty(stringExtra2)) {
                ArrayList<NoticePersonnelInfo> arrayList2 = (ArrayList) C41243d.m166798a().m107936s(stringExtra2, new C19189v().m2969g());
                this.f70088g1 = arrayList2;
                if (!C33960f.m137131g(arrayList2)) {
                    this.f70097l = m75550R6(this.f70088g1);
                }
            }
        }
        this.f70117y = intent.getBundleExtra("args");
        NoticeInfo noticeInfo2 = (NoticeInfo) C12265d.m47318b().m47321d("notice");
        this.f70118z = noticeInfo2;
        if (noticeInfo2 != null) {
            C12265d.m47318b().m47320c("notice");
        }
        if (this.f70116x == C10883e.f36850d0) {
            NoticeInfo noticeInfo3 = this.f70118z;
            if (noticeInfo3 != null && noticeInfo3.getReply() != null && this.f70118z.getReply().size() > 0) {
                this.f70114v = this.f70118z.getReply().get(0);
                this.f70115w.addAll(this.f70118z.getReply());
            }
            NoticeInfo noticeInfo4 = this.f70118z;
            if (noticeInfo4 != null && !TextUtils.isEmpty(noticeInfo4.getTag())) {
                String tag = this.f70118z.getTag();
                this.f70112t = tag;
                if (tag.contains("circleId")) {
                    this.f70102n1 = true;
                }
            }
        }
        if (this.f70061U == null) {
            EditorData editorData = new EditorData();
            this.f70061U = editorData;
            editorData.setId(UUID.randomUUID().toString());
        }
        if (this.f70116x == C10883e.f36848c0) {
            NoticeInfo noticeInfo5 = (NoticeInfo) C12265d.m47318b().m47321d("noticeInfo");
            this.f70118z = noticeInfo5;
            if (noticeInfo5 != null) {
                C12265d.m47318b().m47320c("noticeInfo");
            }
            NoticeInfo noticeInfo6 = this.f70118z;
            if (noticeInfo6 != null) {
                this.f70042C0 = (NoticeInfo) C22765e0.m91329a(noticeInfo6);
                this.f70118z.setImgs((ArrayList) C41243d.m166798a().m107936s(this.f70118z.getImgStr(), new C19163g0().m2969g()));
                if (!TextUtils.isEmpty(this.f70118z.getReplyStr())) {
                    NoticeInfo noticeInfo7 = (NoticeInfo) C41243d.m166798a().m107935r(this.f70118z.getReplyStr(), NoticeInfo.class);
                    this.f70114v = noticeInfo7;
                    if (noticeInfo7 != null) {
                        this.f70115w.add(noticeInfo7);
                        if (this.f70114v.getReply() != null) {
                            this.f70115w.addAll(this.f70114v.getReply());
                            this.f70114v.setReply(null);
                        }
                    }
                }
                SelPersonInfo selPersonInfo3 = (SelPersonInfo) C40262a.m163448a(this.f70118z.getSelPersonInfo(), SelPersonInfo.class);
                if (selPersonInfo3 != null) {
                    this.f70095k = selPersonInfo3;
                }
                SelPersonInfo selPersonInfo4 = (SelPersonInfo) C40262a.m163448a(this.f70118z.getSelPersonInfoCs(), SelPersonInfo.class);
                if (selPersonInfo4 != null) {
                    this.f70097l = selPersonInfo4;
                }
                if (this.f70118z.getSourceType() == 0) {
                    this.f70109r = 1;
                }
                if (!TextUtils.isEmpty(this.f70118z.getTag())) {
                    String tag2 = this.f70118z.getTag();
                    this.f70112t = tag2;
                    if (tag2.contains("courseId")) {
                        this.f70039A = 1;
                        this.f70101n = this.f70112t.substring(this.f70112t.lastIndexOf("d") + 1);
                    } else if (this.f70112t.contains("circleId")) {
                        this.f70107q = false;
                        this.f70102n1 = true;
                    }
                }
                if (!TextUtils.isEmpty(this.f70118z.getIssuingId())) {
                    this.f70050K = Integer.parseInt(this.f70118z.getIssuingId());
                }
                if (!TextUtils.isEmpty(this.f70118z.getExtendParamStr()) && (extendParam = (ExtendParam) C40262a.m163449b(this.f70118z.getExtendParamStr(), new C19175m0().m2969g())) != null) {
                    this.f70049J = extendParam.getShowRead();
                    this.f70047H = extendParam.getShowComments();
                    this.f70104o1 = extendParam.getNonRecCanReadAttachment();
                    this.f70106p1 = extendParam.getVisible();
                }
                this.f70051L = this.f70118z.getSendType();
                NoticeRemindInfo noticeRemindInfo = (NoticeRemindInfo) C40262a.m163448a(this.f70118z.getRemindInfo(), NoticeRemindInfo.class);
                if (noticeRemindInfo != null) {
                    this.f70058R = noticeRemindInfo;
                }
            }
        }
        if (intent.getIntExtra("isShowCs", 0) == 1) {
            this.f70072a.getRightAction2().setText(C8207R.string.commen_done);
        } else {
            this.f70072a.getRightAction2().setText(C8207R.string.button_send);
        }
        NoticeInfo noticeInfo8 = this.f70118z;
        if (noticeInfo8 != null && "1".equals(noticeInfo8.getType_notice())) {
            this.f70072a.getRightAction2().setText(C8207R.string.commen_done);
            this.f70107q = false;
        }
        Bundle bundle = this.f70117y;
        if (bundle != null) {
            int i11 = bundle.getInt("mFrom");
            this.f70039A = i11;
            if (i11 == 1) {
                ArrayList<Clazz> arrayList3 = new ArrayList<>();
                if (course != null) {
                    arrayList3 = course.clazzList;
                }
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    Iterator<Clazz> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        Clazz next = it.next();
                        if (next != null && TextUtils.isEmpty(next.name)) {
                            next.name = "默认班级";
                        }
                    }
                }
                this.f70079c0 = "《" + this.f70069Y0 + "》";
                if (arrayList3 != null) {
                    if (this.f70116x != C10883e.f36850d0) {
                        this.f70095k.list_clazz.addAll(arrayList3);
                    }
                    this.f70043D.addAll(arrayList3);
                }
                this.f70062V.putString("other", this.f70117y.getString("other"));
            }
        }
        NoticeInfo noticeInfo9 = this.f70118z;
        if (noticeInfo9 != null) {
            String title = noticeInfo9.getTitle();
            if (!TextUtils.isEmpty(title)) {
                this.f70079c0 = title;
            }
            this.f70061U.setContent(this.f70118z.getRtf_content());
        }
        String stringExtra3 = intent.getStringExtra("_note_holder_id");
        if (!TextUtils.isEmpty(stringExtra3) && (dataHolderM31229e = DataHolder.m31229e(stringExtra3, Note.class)) != null) {
            this.f70077b1 = (Note) dataHolderM31229e.m31236f();
        }
        Note note = this.f70077b1;
        if (note != null && note.getEditStatus() != 5 && (noteM67271v = C17335g.m67238p(this).m67271v(this.f70077b1.getCid())) != null && noteM67271v.getCategory() == 2 && !TextUtils.isEmpty(noteM67271v.getExtension())) {
            this.f70077b1 = noteM67271v;
        }
        Note note2 = this.f70077b1;
        if (note2 != null) {
            String title2 = note2.getTitle();
            if (!TextUtils.isEmpty(title2)) {
                this.f70079c0 = title2;
            }
            if (this.f70077b1.getEditorData() != null) {
                this.f70061U.setContent(this.f70077b1.getEditorData().getContent());
                this.f70061U.setId(this.f70077b1.getCid());
            }
            if (TextUtils.isEmpty(this.f70080c1)) {
                this.f70080c1 = this.f70077b1.getCid();
            }
            this.f70074a1 = (Note) C22765e0.m91329a(this.f70077b1);
            this.f70107q = true;
        }
        this.f70082d1 = intent.getStringExtra("noteBookCid");
        String stringExtra4 = intent.getStringExtra("summary_uuid");
        this.f70084e1 = stringExtra4;
        if (!TextUtils.isEmpty(stringExtra4)) {
            this.f70092i1 = true;
        }
        C22775j0.m91371j(this, "ds", this.f70039A == 1 ? "1" : null);
        m75570i7();
        int i12 = this.f70116x;
        if (i12 == C10883e.f36861j) {
            this.f70044E = intent.getParcelableArrayListExtra("attachmentList");
            ArrayList<? extends Parcelable> parcelableArrayListExtra2 = intent.getParcelableArrayListExtra("pictureList");
            if (parcelableArrayListExtra2 != null && !parcelableArrayListExtra2.isEmpty()) {
                this.f70062V.putParcelableArrayList("pictureList", parcelableArrayListExtra2);
            }
            this.f70063V0 = intent.getStringExtra(CreateTopicActivityNew.f51321l1);
            this.f70052M = intent.getIntExtra("sourceType", 0);
            this.f70116x = intent.getIntExtra(C10883e.f36843a, 0);
            if (this.f70052M == 0) {
                this.f70072a.setTitle(getString(C8207R.string.pcenter_contents_sendNotice));
                C22775j0.m91371j(this, "sendCandidate_xr", "0");
                this.f70109r = 1;
            } else {
                this.f70072a.setTitle(getString(C8207R.string.pcenter_notify_letter));
                C22775j0.m91371j(this, "sendCandidate_xr", MessageService.MSG_DB_COMPLETE);
            }
        } else if (i12 == C10883e.f36842Z) {
            this.f70107q = intent.getBooleanExtra("canChangeReceiver", true);
            String stringExtra5 = intent.getStringExtra("title");
            SelPersonInfo selPersonInfo5 = (SelPersonInfo) intent.getParcelableExtra("selPersonInfo2");
            if (selPersonInfo5 != null) {
                this.f70097l = selPersonInfo5;
            }
            String stringExtra6 = intent.getStringExtra("remark");
            if (!TextUtils.isEmpty(stringExtra6)) {
                this.f70061U.setContent(stringExtra6);
            }
            this.f70079c0 = stringExtra5;
            this.f70072a.setTitle(getString(C8207R.string.topic_share));
        } else if (i12 == C10883e.f36839W) {
            this.f70044E = intent.getParcelableArrayListExtra("attachmentList");
            this.f70107q = intent.getBooleanExtra("canChangeReceiver", true);
            SelPersonInfo selPersonInfo6 = (SelPersonInfo) intent.getParcelableExtra(C33665n.f128666z);
            if (selPersonInfo6 != null) {
                this.f70095k = selPersonInfo6;
            }
            SelPersonInfo selPersonInfo7 = (SelPersonInfo) intent.getParcelableExtra("selPersonInfo2");
            if (selPersonInfo7 != null) {
                this.f70097l = selPersonInfo7;
            }
            String stringExtra7 = intent.getStringExtra("title");
            this.f70052M = intent.getIntExtra("sourceType", 0);
            if (TextUtils.isEmpty(stringExtra7)) {
                this.f70079c0 = "Re:";
            } else {
                this.f70079c0 = "Re:" + stringExtra7;
            }
            this.f70072a.setTitle(getString(C8207R.string.pcenter_letter_reply));
            NoticeInfo noticeInfo10 = this.f70114v;
            if (noticeInfo10 != null && noticeInfo10.getSourceType() == 4000 && !TextUtils.isEmpty(stringExtra7)) {
                this.f70079c0 = stringExtra7;
            }
        } else if (i12 == C10883e.f36840X) {
            this.f70044E = intent.getParcelableArrayListExtra("attachmentList");
            this.f70107q = intent.getBooleanExtra("canChangeReceiver", true);
            SelPersonInfo selPersonInfo8 = (SelPersonInfo) intent.getParcelableExtra(C33665n.f128666z);
            if (selPersonInfo8 != null) {
                this.f70095k = selPersonInfo8;
            }
            SelPersonInfo selPersonInfo9 = (SelPersonInfo) intent.getParcelableExtra("selPersonInfo2");
            if (selPersonInfo9 != null) {
                this.f70097l = selPersonInfo9;
            }
            String stringExtra8 = intent.getStringExtra("title");
            this.f70052M = intent.getIntExtra("sourceType", 0);
            if (TextUtils.isEmpty(stringExtra8)) {
                this.f70079c0 = "Re:";
            } else {
                this.f70079c0 = "Re:" + stringExtra8;
            }
            this.f70072a.setTitle(getString(C8207R.string.pcenter_letter_reply_all));
            NoticeInfo noticeInfo11 = this.f70114v;
            if (noticeInfo11 != null && noticeInfo11.getSourceType() == 4000 && !TextUtils.isEmpty(stringExtra8)) {
                this.f70079c0 = stringExtra8;
            }
        } else if (i12 == C10883e.f36870n0) {
            this.f70072a.setTitle(getString(C8207R.string.message_write_summary));
        }
        ArrayList<Attachment> arrayList4 = this.f70044E;
        if (arrayList4 != null) {
            this.f70062V.putParcelableArrayList("listAttachment", arrayList4);
        }
        m75507k7();
    }

    /* renamed from: i8 */
    public final void m75571i8(EditorData editorData) {
        this.f70057Q = true;
        this.f70087g.setVisibility(0);
        if (this.f70077b1 == null) {
            this.f70077b1 = new Note();
        }
        if (TextUtils.isEmpty(this.f70080c1)) {
            this.f70080c1 = UUID.randomUUID().toString();
        }
        this.f70077b1.setCid(this.f70080c1);
        editorData.setId(this.f70080c1);
        this.f70077b1.setEditorId(editorData.getId());
        editorData.setTitle(this.f70075b.m75904vf());
        this.f70077b1.setEditorData(editorData);
        this.f70077b1.setTitle(this.f70075b.m75904vf());
        this.f70077b1.setAttachment(editorData.getAttachmentList());
        this.f70077b1.setContent(editorData.getNoteContent());
        this.f70077b1.setEditStatus(1);
        C32825f.m133578j().m133600s(this.f70077b1, getApplicationContext()).observe(this, new C19166i(editorData));
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBundle("arg_editor", this.f70062V);
        outState.putParcelable("mEditorData", this.f70061U);
        NoticeHtmlEditorFragment noticeHtmlEditorFragment = this.f70075b;
        outState.putString("titleText", noticeHtmlEditorFragment == null ? "" : noticeHtmlEditorFragment.m75904vf());
    }

    /* renamed from: F6 */
    public static Set<String> m75455F6(SelPersonInfo selPersonInfo) {
        HashSet hashSet = new HashSet();
        Iterator<ContactPersonInfo> it = selPersonInfo.getList_person_all().iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            if (!StringUtils.isEmpty(next.getPuid())) {
                hashSet.add(next.getPuid());
            }
        }
        return hashSet;
    }

    /* renamed from: G6 */
    public static Set<String> m75457G6(SelPersonInfo selPersonInfo) {
        HashSet hashSet = new HashSet();
        Iterator<ContactPersonInfo> it = selPersonInfo.getList_person_all().iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            if (!StringUtils.isEmpty(next.getUid()) && StringUtils.isEmpty(next.getPuid())) {
                hashSet.add(next.getUid());
            }
        }
        return hashSet;
    }

    /* renamed from: K6 */
    private String m75462K6(String data) {
        C19170k c19170k;
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; this.f70099m.size() > i11; i11++) {
            ContactPersonInfo contactPersonInfo = this.f70099m.get(i11);
            String classId = contactPersonInfo.getClassId();
            if (!TextUtils.isEmpty(classId)) {
                if (map.containsKey(classId)) {
                    map.put(classId, ((String) map.get(classId)) + "," + contactPersonInfo.getPuid());
                } else {
                    map.put(classId, contactPersonInfo.getPuid());
                }
            }
        }
        Iterator it = map.entrySet().iterator();
        while (true) {
            c19170k = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            arrayList.add(new FanyaNoticeMissionItemModel(this, (String) entry.getKey(), (String) entry.getValue(), c19170k));
        }
        Iterator<Clazz> it2 = this.f70043D.iterator();
        while (it2.hasNext()) {
            arrayList.add(new FanyaNoticeMissionItemModel(this, it2.next().f23564id, "", c19170k));
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("classes", new JSONArray(C41243d.m166798a().m107913D(arrayList)));
            jSONObject.put("message", new JSONObject(data));
            return jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M7 */
    public void m75465M7(ContactPersonInfo info) {
        if (this.f70039A != 1) {
            return;
        }
        for (int i11 = 0; i11 < this.f70099m.size(); i11++) {
            ContactPersonInfo contactPersonInfo = this.f70099m.get(i11);
            if (contactPersonInfo.equals(info.getPuid())) {
                this.f70099m.remove(contactPersonInfo);
                return;
            }
        }
    }

    /* renamed from: P6 */
    private String m75468P6(SelDataInfo selDataInfo) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < selDataInfo.size(); i11++) {
            Parcelable obj = selDataInfo.get(i11).getObj();
            if (obj instanceof ContactPersonInfo) {
                sb2.append(((ContactPersonInfo) obj).getName());
                sb2.append("、");
            } else if (obj instanceof Group) {
                sb2.append(((Group) obj).getName());
                sb2.append("、");
            } else if (obj instanceof ContactsDepartmentInfo) {
                sb2.append(((ContactsDepartmentInfo) obj).getName());
                sb2.append("、");
            } else if (obj instanceof Clazz) {
                sb2.append(((Clazz) obj).name);
                sb2.append("、");
            } else if (obj instanceof AttChatGroup) {
                sb2.append(((AttChatGroup) obj).getGroupName());
                sb2.append("、");
            }
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    /* renamed from: e8 */
    public static void m75495e8(Context context) {
        Intent intent = new Intent(context, (Class<?>) CreateNoticeEditorActivity.class);
        intent.putExtra(com.taobao.accs.common.Constants.KEY_SEND_TYPE, 0);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: h7 */
    private void m75500h7() {
        this.f70075b.m29592ie(new C19179o0());
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.cToolBar);
        this.f70072a = cToolbar;
        cToolbar.setTitle(getString(C8207R.string.pcenter_message_notify));
        this.f70072a.getRightAction2().setActionText(getString(C8207R.string.button_send));
        this.f70072a.getLeftAction().setContentDescription(getString(C8207R.string.back));
        this.f70072a.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: com.chaoxing.mobile.notify.ui.d
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar2, View view) {
                CreateNoticeEditorActivity.m75477W4(this.f71896a, cToolbar2, view);
            }
        });
        this.f70087g = findViewById(C8207R.id.loading_view);
        this.f70089h = (TextView) findViewById(C8207R.id.tvLoading);
        this.f70091i = findViewById(C8207R.id.top_cover);
    }

    /* renamed from: j7 */
    private void m75505j7() {
        int[] iArr = this.f70064W;
        if (iArr == null || iArr.length <= 0) {
            if (this.f70039A == 1) {
                if (C39327a.f143035m) {
                    this.f70064W = new int[]{C7688e.f24970a0, C7688e.f24971b, C7688e.f24963U, C7688e.f24990s, C7688e.f24950H, C7688e.f24975d, C7688e.f24989r, C7688e.f24988q, C7688e.f24981j, C7688e.f24956N, C7688e.f24954L, C7688e.f24946D};
                    return;
                } else {
                    this.f70064W = new int[]{C7688e.f24970a0, C7688e.f24971b, C7688e.f24963U, C7688e.f24990s, C7688e.f24950H, C7688e.f24975d, C7688e.f24989r, C7688e.f24988q, C7688e.f24981j, C7688e.f24956N, C7688e.f24954L, C7688e.f24946D};
                    return;
                }
            }
            if (C39327a.f143035m) {
                this.f70064W = new int[]{C7688e.f24970a0, C7688e.f24971b, C7688e.f24963U, C7688e.f24990s, C7688e.f24950H, C7688e.f24975d, C7688e.f24989r, C7688e.f24988q, C7688e.f24980i, C7688e.f24981j, C7688e.f24956N, C7688e.f24954L, C7688e.f24982k, C7688e.f24983l, C7688e.f24987p};
            } else {
                this.f70064W = new int[]{C7688e.f24970a0, C7688e.f24971b, C7688e.f24963U, C7688e.f24990s, C7688e.f24950H, C7688e.f24975d, C7688e.f24989r, C7688e.f24988q, C7688e.f24980i, C7688e.f24981j, C7688e.f24956N, C7688e.f24954L, C7688e.f24982k, C7688e.f24983l, C7688e.f24987p};
            }
        }
    }

    /* renamed from: k7 */
    private void m75507k7() {
        NoticeInfo noticeInfo;
        String strM91367f = C22775j0.m91367f(this, "sendCandidate_xr", "0");
        C24184c.m98451m(this).m98460I(strM91367f.equals(MessageService.MSG_DB_COMPLETE) ? 2 : 1);
        if (strM91367f.equals(MessageService.MSG_DB_COMPLETE)) {
            this.f70066X = true;
            this.f70045F = "1";
        } else if (strM91367f.equals("0")) {
            this.f70066X = true;
            this.f70045F = "0";
        }
        NoticeInfo noticeInfo2 = this.f70118z;
        if (noticeInfo2 != null) {
            if (!TextUtils.isEmpty(noticeInfo2.getLetterMode())) {
                this.f70045F = this.f70118z.getLetterMode();
            }
            this.f70046G = this.f70118z.getAllowComments();
            if (this.f70118z.getExtendParam() != null) {
                this.f70049J = this.f70118z.getExtendParam().getShowRead();
                this.f70047H = this.f70118z.getExtendParam().getShowComments();
                this.f70104o1 = this.f70118z.getExtendParam().getNonRecCanReadAttachment();
                this.f70106p1 = this.f70118z.getExtendParam().getVisible();
            }
        }
        if (this.f70116x == C10883e.f36848c0 && (noticeInfo = this.f70118z) != null && !"0".equals(noticeInfo.getType_notice())) {
            this.f70066X = false;
        }
        int i11 = this.f70116x;
        if (i11 == C10883e.f36842Z || i11 == C10883e.f36839W || i11 == C10883e.f36840X || i11 == C10883e.f36870n0) {
            this.f70066X = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r6 */
    public void m75515r6() {
        if (this.f70039A == 1) {
            Intent intent = new Intent(this, (Class<?>) SelClazzReceiverActivity.class);
            intent.putExtra("selectedClazzItems", this.f70095k.list_clazz);
            intent.putExtra("courseId", this.f70101n);
            intent.putExtra("choiceMode", true);
            intent.putExtra("choosePersonisShow", true);
            Bundle bundle = this.f70117y;
            intent.putExtra("clazzId", bundle == null ? "" : bundle.getString("clazzId"));
            intent.putExtra(C10883e.f36843a, C10883e.f36822F);
            intent.putParcelableArrayListExtra("selectedItems", this.f70095k.getPersonList(7));
            startActivityForResult(intent, 65297);
            return;
        }
        C24204b.m98732n0();
        if (this.f70096k1 != 0) {
            m75539I7();
            return;
        }
        Intent intent2 = new Intent(this, (Class<?>) SelReceiverActivity.class);
        intent2.putExtra(C33665n.f128666z, this.f70095k);
        intent2.putExtra("mFrom", this.f70116x);
        intent2.putExtra("noticeType", 0);
        intent2.putExtra("isFirstOpen", this.f70100m1);
        if (TextUtils.equals(MessageService.MSG_DB_COMPLETE, C22775j0.m91367f(this, "sendCandidate_xr", "0"))) {
            intent2.putExtra("fromPick", 2);
            intent2.putExtra("showContactsAuth", C24157d.f90842c);
            intent2.putExtra("showChatAuth", C24157d.f90843d);
            intent2.putExtra("showCourseAuth", C24157d.f90844e);
            intent2.putExtra("showGroupAuth", C24157d.f90845f);
            intent2.putExtra("contactTitle", C24157d.f90856q);
            intent2.putExtra("chatTitle", C24157d.f90863x);
            intent2.putExtra("groupTitle", C24157d.f90832D);
            intent2.putExtra("courseTitle", C24157d.f90839K);
            intent2.putExtra("contactManageRange", C24157d.f90854o);
            intent2.putExtra("chatManageRange", C24157d.f90862w);
            intent2.putExtra("groupManageRange", C24157d.f90831C);
            intent2.putExtra("courseManageRange", C24157d.f90838J);
        } else {
            intent2.putExtra("fromPick", 1);
            intent2.putExtra("showContactsAuth", C24158e.f90879c);
            intent2.putExtra("showChatAuth", C24158e.f90880d);
            intent2.putExtra("showCourseAuth", C24158e.f90881e);
            intent2.putExtra("showGroupAuth", C24158e.f90882f);
            intent2.putExtra("contactTitle", C24158e.f90893q);
            intent2.putExtra("chatTitle", C24158e.f90900x);
            intent2.putExtra("groupTitle", C24158e.f90869D);
            intent2.putExtra("courseTitle", C24158e.f90876K);
            intent2.putExtra("contactManageRange", C24158e.f90891o);
            intent2.putExtra("chatManageRange", C24158e.f90899w);
            intent2.putExtra("groupManageRange", C24158e.f90868C);
            intent2.putExtra("courseManageRange", C24158e.f90875J);
        }
        startActivityForResult(intent2, 65299);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s6 */
    public void m75517s6() {
        if (this.f70039A == 1) {
            Intent intent = new Intent(this, (Class<?>) SelTeacherReceiverActivity.class);
            intent.putExtra("courseId", this.f70101n);
            intent.putParcelableArrayListExtra("selectedItems", this.f70097l.getPersonList(7));
            startActivityForResult(intent, 65298);
            return;
        }
        C24204b.m98726k0();
        if (this.f70096k1 != 0) {
            m75540J7();
            return;
        }
        Intent intent2 = new Intent(this, (Class<?>) SelReceiverActivity.class);
        intent2.putExtra(C33665n.f128666z, this.f70097l);
        intent2.putExtra("mFrom", this.f70116x);
        intent2.putExtra("noticeType", 1);
        intent2.putExtra("isFirstOpen", this.f70100m1);
        if (TextUtils.equals(MessageService.MSG_DB_COMPLETE, C22775j0.m91367f(this, "sendCandidate_xr", "0"))) {
            intent2.putExtra("fromPick", 2);
            intent2.putExtra("showContactsAuth", C24157d.f90842c);
            intent2.putExtra("showChatAuth", C24157d.f90843d);
            intent2.putExtra("showCourseAuth", C24157d.f90844e);
            intent2.putExtra("showGroupAuth", C24157d.f90845f);
            intent2.putExtra("contactTitle", C24157d.f90856q);
            intent2.putExtra("chatTitle", C24157d.f90863x);
            intent2.putExtra("groupTitle", C24157d.f90832D);
            intent2.putExtra("courseTitle", C24157d.f90839K);
            intent2.putExtra("contactManageRange", C24157d.f90854o);
            intent2.putExtra("chatManageRange", C24157d.f90862w);
            intent2.putExtra("groupManageRange", C24157d.f90831C);
            intent2.putExtra("courseManageRange", C24157d.f90838J);
        } else {
            intent2.putExtra("fromPick", 1);
            intent2.putExtra("showContactsAuth", C24158e.f90879c);
            intent2.putExtra("showChatAuth", C24158e.f90880d);
            intent2.putExtra("showCourseAuth", C24158e.f90881e);
            intent2.putExtra("showGroupAuth", C24158e.f90882f);
            intent2.putExtra("contactTitle", C24158e.f90893q);
            intent2.putExtra("chatTitle", C24158e.f90900x);
            intent2.putExtra("groupTitle", C24158e.f90869D);
            intent2.putExtra("courseTitle", C24158e.f90876K);
            intent2.putExtra("contactManageRange", C24158e.f90891o);
            intent2.putExtra("chatManageRange", C24158e.f90899w);
            intent2.putExtra("groupManageRange", C24158e.f90868C);
            intent2.putExtra("courseManageRange", C24158e.f90875J);
        }
        startActivityForResult(intent2, 65300);
    }

    /* renamed from: x6 */
    private boolean m75525x6(String puid, NotifyHistory notifyHistory) {
        return (this.f70083e.m136026h(notifyHistory).booleanValue() && this.f70083e.m136023e(puid, notifyHistory.getId(), notifyHistory.getUuid(), notifyHistory.getSourceType()).getTop() == 1) ? false : true;
    }

    /* renamed from: y6 */
    private boolean m75527y6() {
        NoticeRemindInfo noticeRemindInfo = this.f70058R;
        if (noticeRemindInfo != null) {
            return noticeRemindInfo.getSend_email_time() - System.currentTimeMillis() <= 0 && this.f70058R.getSend_msg_time() - System.currentTimeMillis() <= 0 && this.f70058R.getSend_voice_time() - System.currentTimeMillis() <= 0 && this.f70058R.getSend_app_time() - System.currentTimeMillis() <= 0 && this.f70058R.getSend_wx_time() - System.currentTimeMillis() <= 0;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z6 */
    public void m75529z6() {
        if ((!m75523w6(this.f70075b.m75904vf()) || this.f70073a0) && this.f70095k.getSize() > 0) {
            this.f70072a.getRightAction2().setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
            this.f70072a.getRightAction2().setClickable(true);
        } else {
            this.f70072a.getRightAction2().setTextColor(getResources().getColor(C8207R.color.gray_999999));
            this.f70072a.getRightAction2().setClickable(false);
        }
    }

    /* renamed from: A6 */
    public final void m75530A6() {
        NoticeInfo noticeInfo;
        if (this.f70048I <= 0 || (noticeInfo = this.f70118z) == null || noticeInfo.getSendTime() <= 0) {
            this.f70072a.getRightAction2().setText(C8207R.string.button_send);
        } else {
            this.f70072a.getRightAction2().setText(C8207R.string.save);
        }
    }

    /* renamed from: D6 */
    public final void m75532D6(EditorData editorData) {
        ViewOnClickListenerC19731g viewOnClickListenerC19731g = new ViewOnClickListenerC19731g(this);
        if (this.f70048I > 0) {
            viewOnClickListenerC19731g.m77715a(getString(C8207R.string.notice_timed_send_save_and_send_as_scheduled));
        }
        viewOnClickListenerC19731g.m77716b(new C19183q0(editorData));
        viewOnClickListenerC19731g.setOnDismissListener(new C19185r0());
        viewOnClickListenerC19731g.showAtLocation(this.f70072a, 80, 0, 0);
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(getWindow(), C8104e.m30969l().m30982p(), -1, true);
        } else {
            C8163b.m31317j(getWindow(), -2137417319, true);
        }
    }

    /* renamed from: D7 */
    public void m75533D7() {
        Intent intent = new Intent(this, (Class<?>) NoticeUnreadRemindActivity.class);
        intent.putExtra("noticeRemindInfo", this.f70058R);
        startActivityForResult(intent, 65301);
    }

    /* renamed from: E6 */
    public final ArrayList<ContactsDepartmentInfo> m75534E6(ArrayList<ContactsDepartmentInfo> list_dept) {
        ArrayList<ContactsDepartmentInfo> arrayList = new ArrayList<>();
        if (list_dept != null && list_dept.size() != 0) {
            Iterator<ContactsDepartmentInfo> it = list_dept.iterator();
            while (it.hasNext()) {
                ContactsDepartmentInfo next = it.next();
                String id2 = next.getId();
                if (!C33960f.m137131g(arrayList)) {
                    Iterator<ContactsDepartmentInfo> it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            arrayList.add(next);
                            break;
                        }
                        if (TextUtils.equals(it2.next().getId(), id2)) {
                            break;
                        }
                    }
                } else {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: E7 */
    public void m75535E7() {
        Intent intent = new Intent(this, (Class<?>) NoticeSettingsActivity.class);
        intent.putExtra("isLetter", MessageService.MSG_DB_COMPLETE.equals(C22775j0.m91367f(this, "sendCandidate_xr", "0")));
        intent.putExtra("replyMode", this.f70045F);
        intent.putExtra("allowComments", this.f70046G);
        intent.putExtra(NoticeSettingsActivity.f70942Y0, this.f70047H);
        intent.putExtra(NoticeSettingsActivity.f70943Z0, this.f70116x);
        intent.putExtra(NoticeSettingsActivity.f70939V0, this.f70050K);
        intent.putExtra("sendType", this.f70051L);
        intent.putExtra("from", this.f70039A);
        intent.putExtra(NoticeSettingsActivity.f70944a1, this.f70102n1);
        intent.putExtra(NoticeSettingsActivity.f70937C0, this.f70049J);
        intent.putExtra("sendTime", this.f70048I);
        intent.putExtra("nonRecCanReadAttachment", this.f70104o1);
        intent.putExtra("noticeRemindInfo", this.f70058R);
        intent.putExtra("isRtf", true);
        intent.putExtra(MapBundleKey.MapObjKey.OBJ_SL_VISI, this.f70106p1);
        startActivityForResult(intent, 65302);
    }

    /* renamed from: F7 */
    public final void m75536F7() {
        String uu_id;
        NoticeInfo noticeInfo = this.f70114v;
        EventBus.getDefault().post(new C33988j(noticeInfo != null ? noticeInfo.getId() : 0));
        Timer timer = this.f70068Y;
        if (timer != null) {
            timer.cancel();
        }
        if (TextUtils.isEmpty(this.f70070Z)) {
            NoticeInfo noticeInfo2 = this.f70118z;
            if (noticeInfo2 == null || TextUtils.isEmpty(noticeInfo2.getUu_id())) {
                uu_id = "";
            } else {
                this.f70081d.delete(this.f70118z.getUu_id());
                uu_id = this.f70118z.getUu_id();
            }
        } else {
            this.f70081d.delete(this.f70070Z);
            uu_id = this.f70070Z;
        }
        C19066f.m74974E(this).m75017c0(uu_id);
        EventBus.getDefault().post(new C33987i());
        EventBus.getDefault().post(new C33989k("1"));
        setResult(-1);
        finish();
    }

    /* renamed from: G7 */
    public final void m75537G7(final EditorData editorData, final boolean autoExit) {
        String strM91367f = C22775j0.m91367f(this, "sendCandidate_xr", "0");
        final String str = "定时发送设置失败，该" + (TextUtils.equals(strM91367f, MessageService.MSG_DB_COMPLETE) ? "信函" : TextUtils.equals(strM91367f, "0") ? "通知" : "") + "将保存为普通草稿";
        this.f70085f.post(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.f
            @Override // java.lang.Runnable
            public final void run() {
                CreateNoticeEditorActivity.m75473U4(this.f71902a, str, editorData, autoExit);
            }
        });
    }

    /* renamed from: H6 */
    public final ArrayList<Attachment> m75538H6(ArrayList<Attachment> list, int attachmentType) {
        ArrayList<Attachment> arrayList = new ArrayList<>();
        if (!C33960f.m137131g(list)) {
            Iterator<Attachment> it = list.iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                if (next.getAttachmentType() == attachmentType) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: I7 */
    public final void m75539I7() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        C38006a.m156581c(this.f70095k.getPersonList(0));
        bundle.putParcelableArrayList("selectedDeptItems", this.f70095k.getDepartmentList(false));
        if (this.f70116x == C10883e.f36870n0) {
            bundle.putBoolean("onlyChoicePerson", true);
            bundle.putInt("functionalDept", 0);
        } else {
            bundle.putBoolean("onlyChoicePerson", false);
            bundle.putInt("functionalDept", 1);
        }
        bundle.putInt("fromType", 0);
        bundle.putInt("fromNotice", 1);
        bundle.putInt("fromNoticeRouting", 0);
        bundle.putParcelable(C33665n.f128666z, this.f70095k);
        bundle.putParcelableArrayList("selectedCommonReceiver", this.f70095k.list_common);
        bundle.putInt("mFrom", this.f70116x);
        bundle.putInt("from_customized", ChooseContactsPersonnelActivity.f91771b);
        bundle.putBoolean("isChooseOrganization", true);
        C8107h.m31048c(this, ChooseAllContactPersonnelFragment.class, bundle, 65299);
    }

    /* renamed from: J7 */
    public final void m75540J7() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        C38006a.m156581c(this.f70097l.getPersonList(0));
        bundle.putParcelableArrayList("selectedDeptItems", this.f70097l.getDepartmentList(false));
        if (this.f70116x == C10883e.f36870n0) {
            bundle.putBoolean("onlyChoicePerson", true);
            bundle.putInt("functionalDept", 0);
        } else {
            bundle.putBoolean("onlyChoicePerson", false);
            bundle.putInt("functionalDept", 1);
        }
        bundle.putInt("fromType", 0);
        bundle.putInt("fromNotice", 1);
        bundle.putInt("fromNoticeRouting", 1);
        bundle.putParcelable(C33665n.f128666z, this.f70097l);
        bundle.putParcelableArrayList("selectedCommonReceiver", this.f70097l.list_common);
        bundle.putInt("mFrom", this.f70116x);
        bundle.putInt("from_customized", ChooseContactsPersonnelActivity.f91771b);
        bundle.putBoolean("isChooseOrganization", true);
        C8107h.m31048c(this, ChooseAllContactPersonnelFragment.class, bundle, 65300);
    }

    /* renamed from: L6 */
    public int m75542L6() {
        return this.f70116x;
    }

    /* renamed from: N7 */
    public final void m75545N7(EditorData editorData, boolean autoExit) {
        this.f70060T.execute(new RunnableC19154c(editorData, autoExit));
    }

    /* renamed from: O7 */
    public final void m75546O7(EditorData editorData) {
        ViewOnClickListenerC19730f viewOnClickListenerC19730f = new ViewOnClickListenerC19730f(this);
        viewOnClickListenerC19730f.m77714a(new C19150a(editorData));
        viewOnClickListenerC19730f.setOnDismissListener(new C19152b());
        viewOnClickListenerC19730f.showAtLocation(this.f70072a, 80, 0, 0);
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(getWindow(), C8104e.m30969l().m30982p(), -1, true);
        } else {
            C8163b.m31317j(getWindow(), -2137417319, true);
        }
    }

    /* renamed from: Q6 */
    public final String m75548Q6(ArrayList<NoticeInfo> replyNotice) {
        ArrayList arrayList = new ArrayList();
        Iterator<NoticeInfo> it = replyNotice.iterator();
        while (it.hasNext()) {
            NoticeInfo next = it.next();
            HashMap map = new HashMap();
            map.put("title", next.getTitle());
            map.put("createrName", next.getCreaterName());
            map.put("createrPuid", Integer.valueOf(next.getCreaterPuid()));
            map.put("insertTime", C10025l.m38273f(next.getInsertTime()));
            map.put("insertTimestamp", Long.valueOf(next.getInsertTime()));
            map.put("receiverArray", next.getReceiverArray());
            map.put("tocc", next.getTocc());
            map.put("count_read", Integer.valueOf(next.getCount_read()));
            map.put("count_all", Integer.valueOf(next.getCount_all()));
            map.put("rtf_content", next.getRtf_content());
            map.put("status", Integer.valueOf(next.getStatus()));
            int i11 = 1;
            if (next.getExtendParam() != null && next.getExtendParam().getShowRead() == 1) {
                i11 = 0;
            }
            map.put("hasSendsign", Integer.valueOf(i11));
            arrayList.add(map);
        }
        return C41243d.m166798a().m107913D(arrayList);
    }

    /* renamed from: Q7 */
    public final void m75549Q7(EditorData editorData, boolean autoExit) {
        if (this.f70077b1 == null) {
            this.f70077b1 = new Note();
        }
        String strM75904vf = this.f70075b.m75904vf();
        this.f70077b1.setTitle(strM75904vf);
        String str = this.f70082d1;
        if (str != null) {
            this.f70077b1.setNotebookCid(str);
        }
        if (TextUtils.isEmpty(this.f70080c1)) {
            this.f70080c1 = UUID.randomUUID().toString();
        }
        this.f70077b1.setCid(this.f70080c1);
        editorData.setId(this.f70080c1);
        this.f70077b1.setEditorId(editorData.getId());
        editorData.setTitle(strM75904vf);
        this.f70077b1.setContent(editorData.getText());
        C17370l.m67545a(this).m67546b(this.f70077b1, editorData);
        this.f70077b1.setIsRtf(1);
        this.f70077b1.setEditStatus(5);
        this.f70077b1.setEditorData(editorData);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("receiveParams", m75551S6(this.f70095k.getSelDataInfo()));
            jSONObject.put("ccParams", m75551S6(this.f70097l.getSelDataInfo()));
            if (!TextUtils.isEmpty(this.f70084e1)) {
                jSONObject.put("summaryUuid", this.f70084e1);
            }
            this.f70077b1.setExtension(jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        this.f70077b1.setCategory(2);
        C17335g.m67238p(this).m67243F(this.f70077b1);
        runOnUiThread(new RunnableC19164h(autoExit));
    }

    /* renamed from: R6 */
    public final SelPersonInfo m75550R6(List<NoticePersonnelInfo> noticePersonnelInfos) {
        ArrayList arrayList;
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        Iterator<NoticePersonnelInfo> it = noticePersonnelInfos.iterator();
        while (it.hasNext()) {
            NoticePersonnelInfo next = it.next();
            int type = next.getType();
            String name = next.getName();
            String puid = next.getPuid();
            String circleId = next.getCircleId();
            String deptId = next.getDeptId();
            String clazzId = next.getClazzId();
            String chatId = next.getChatId();
            Iterator<NoticePersonnelInfo> it2 = it;
            int opt = next.getOpt();
            String id2 = next.getId();
            SelPersonInfo selPersonInfo2 = selPersonInfo;
            String ext = next.getExt();
            ArrayList arrayList8 = arrayList7;
            if (type == 1) {
                ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                contactPersonInfo.setName(name);
                contactPersonInfo.setPuid(puid);
                contactPersonInfo.setOpt(opt);
                arrayList2.add(contactPersonInfo);
            } else if (type == 2) {
                Group group = new Group();
                group.setName(name);
                group.setId(circleId);
                arrayList3.add(group);
            } else if (type == 3) {
                ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
                contactsDepartmentInfo.setName(name);
                contactsDepartmentInfo.setId(deptId);
                arrayList4.add(contactsDepartmentInfo);
            } else if (type == 4) {
                Clazz clazz = new Clazz();
                clazz.name = name;
                clazz.f23564id = clazzId;
                arrayList5.add(clazz);
            } else if (type == 6) {
                AttChatGroup attChatGroup = new AttChatGroup();
                attChatGroup.setGroupName(name);
                attChatGroup.setGroupId(chatId);
                arrayList6.add(attChatGroup);
            } else {
                CommonReceiver commonReceiver = new CommonReceiver();
                commonReceiver.setType(type);
                commonReceiver.setId(id2);
                commonReceiver.setName(name);
                commonReceiver.setExt(ext);
                commonReceiver.setOpt(opt);
                arrayList = arrayList8;
                arrayList.add(commonReceiver);
                it = it2;
                arrayList7 = arrayList;
                selPersonInfo = selPersonInfo2;
            }
            arrayList = arrayList8;
            it = it2;
            arrayList7 = arrayList;
            selPersonInfo = selPersonInfo2;
        }
        ArrayList arrayList9 = arrayList7;
        SelPersonInfo selPersonInfo3 = selPersonInfo;
        selPersonInfo3.list_person.addAll(arrayList2);
        selPersonInfo3.list_group.addAll(arrayList3);
        selPersonInfo3.list_dept.addAll(arrayList4);
        selPersonInfo3.list_clazz.addAll(arrayList5);
        selPersonInfo3.list_chat_group.addAll(arrayList6);
        selPersonInfo3.list_common.addAll(arrayList9);
        return selPersonInfo3;
    }

    /* renamed from: S6 */
    public final String m75551S6(SelDataInfo selDataInfo) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < selDataInfo.size(); i11++) {
            Parcelable obj = selDataInfo.get(i11).getObj();
            if (obj instanceof ContactPersonInfo) {
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) obj;
                NoticePersonnelInfo noticePersonnelInfo = new NoticePersonnelInfo();
                noticePersonnelInfo.setName(contactPersonInfo.getName());
                noticePersonnelInfo.setPuid(contactPersonInfo.getPuid());
                noticePersonnelInfo.setOpt(contactPersonInfo.getOpt());
                noticePersonnelInfo.setType(1);
                arrayList.add(noticePersonnelInfo);
            }
        }
        return C0133a.m642g(arrayList);
    }

    /* renamed from: T6 */
    public final String m75553T6(EditorData editorData) {
        String strM75904vf = this.f70075b.m75904vf();
        if (!TextUtils.isEmpty(strM75904vf)) {
            return strM75904vf;
        }
        String text = editorData.getText();
        if (!TextUtils.isEmpty(text)) {
            if (text.length() <= 30) {
                return text;
            }
            return text.substring(0, 28) + C35212b.f133044f;
        }
        if (editorData.getImgList() != null && editorData.getImgList().size() > 0) {
            return "[图片]";
        }
        ArrayList<Attachment> attachmentList = editorData.getAttachmentList();
        if (attachmentList == null || attachmentList.isEmpty()) {
            return "通知";
        }
        Iterator<Attachment> it = attachmentList.iterator();
        while (it.hasNext()) {
            if (it.next().getAtt_red_packet() == null) {
                return "[附件]";
            }
        }
        return "[红包]";
    }

    /* renamed from: T7 */
    public final void m75554T7(HashMap<String, String> hashMap) {
        ((InterfaceC19063c) C32535s.m132434f("https://appswh.chaoxing.com/").m160426g(InterfaceC19063c.class)).m74956a(hashMap).observe(this, new Observer() { // from class: com.chaoxing.mobile.notify.ui.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CreateNoticeEditorActivity.m75484a5(this.f71899a, (C32518b) obj);
            }
        });
    }

    /* renamed from: U6 */
    public final void m75555U6(EditorData editorData) {
        HashMap<String, String> map = new HashMap<>();
        map.put("uid", AccountManager.m97946E().m97969F().getUid());
        if (this.f70118z != null) {
            map.put(C33668q.f128738h, this.f70118z.getId() + "");
            map.put("sid", this.f70118z.getIdCode() + "");
        }
        map.put("title", this.f70075b.m75904vf());
        map.put("content", editorData.getText());
        if (this.f70058R != null) {
            map.put("send_msg_sms", this.f70058R.getSend_msg_sms() + "");
            map.put("send_msg_time", this.f70058R.getSend_msg_time() + "");
            map.put("send_msg_email", this.f70058R.getSend_msg_email() + "");
            map.put("send_email_time", this.f70058R.getSend_email_time() + "");
            map.put("send_msg_voice", this.f70058R.getSend_msg_voice() + "");
            map.put("send_voice_time", this.f70058R.getSend_voice_time() + "");
            map.put("send_msg_app", this.f70058R.getSend_msg_app() + "");
            map.put("send_app_time", this.f70058R.getSend_app_time() + "");
            map.put("send_msg_wx", this.f70058R.getSend_msg_wx() + "");
            map.put("send_wx_time", this.f70058R.getSend_wx_time() + "");
            map.put("send_msg_sms_self", this.f70058R.getSend_msg_sms_self() + "");
            map.put("send_msg_time_self", this.f70058R.getSend_msg_time_self() + "");
            map.put("send_msg_email_self", this.f70058R.getSend_msg_email_self() + "");
            map.put("send_email_time_self", this.f70058R.getSend_email_time_self() + "");
            map.put("send_msg_voice_self", this.f70058R.getSend_msg_voice_self() + "");
            map.put("send_voice_time_self", this.f70058R.getSend_voice_time_self() + "");
            map.put("send_msg_app_self", this.f70058R.getSend_msg_app_self() + "");
            map.put("send_app_time_self", this.f70058R.getSend_app_time_self() + "");
            map.put("send_msg_wx_self", this.f70058R.getSend_msg_wx_self() + "");
            map.put("send_wx_time_self", this.f70058R.getSend_wx_time_self() + "");
        }
        if (C22775j0.m91367f(this, "sendCandidate_xr", MessageService.MSG_DB_COMPLETE).equals(MessageService.MSG_DB_COMPLETE)) {
            map.put("letter_mode", this.f70045F);
        } else {
            map.put("letter_mode", "0");
        }
        ArrayList<Attachment> attachmentList = editorData.getAttachmentList();
        if (!C33960f.m137131g(attachmentList)) {
            map.put("attachment", C41243d.m166798a().m107913D(attachmentList));
        }
        map.put("allow_comments", this.f70046G + "");
        map.put(NoticeSettingsActivity.f70942Y0, this.f70047H + "");
        map.put("nonRecCanReadAttachment", this.f70104o1 + "");
        map.put(MapBundleKey.MapObjKey.OBJ_SL_VISI, this.f70106p1 + "");
        if (this.f70049J != 1) {
            map.put(NoticeSettingsActivity.f70937C0, this.f70049J + "");
        }
        map.put("isRtf", "1");
        if (!TextUtils.isEmpty(editorData.getContent())) {
            C7684a.m29093o(this).m29098l(editorData.getContent(), new C19180p(map, editorData));
        } else {
            map.put("rtf_content", "");
            m75566f8(map, editorData);
        }
    }

    /* renamed from: U7 */
    public void m75556U7(EditorData editorData, Note noteData) {
        HashMap map = new HashMap();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        if (TextUtils.isEmpty(this.f70084e1)) {
            this.f70084e1 = UUID.randomUUID().toString();
        }
        map.put("uuid", this.f70084e1);
        map.put("cid", noteData.getCid());
        map.put("title", noteData.getTitle());
        map.put("content", editorData.getText());
        map.put("receiveParams", m75551S6(this.f70095k.getSelDataInfo()));
        map.put("ccParams", m75551S6(this.f70097l.getSelDataInfo()));
        C17373o.m67576n(this).m67579j(noteData.getCid(), new C19176n(map));
    }

    /* renamed from: W6 */
    public final void m75558W6(EditorData editorData) {
        Timer timer = this.f70068Y;
        if (timer != null) {
            timer.cancel();
        }
        if (this.f70090h1) {
            C17335g.m67238p(this).m67243F(this.f70074a1);
            finish();
            return;
        }
        NoticeInfo noticeInfo = this.f70118z;
        if (noticeInfo == null || noticeInfo.getSendTime() <= 0) {
            this.f70042C0.setIsNormalSave(0);
            this.f70081d.m136078t(this.f70042C0);
            finish();
            return;
        }
        this.f70048I = this.f70118z.getSendTime();
        if (!NetworkUtils.isNetworkAvailable(this)) {
            m75537G7(editorData, true);
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f70031s1, "重启任务giveUpEditDraft...");
        this.f70081d.m136069j(this.f70118z);
        C19066f.m74974E(this).m75017c0(this.f70118z.getUu_id());
        finish();
    }

    /* renamed from: X6 */
    public final void m75559X6(EditorData data) {
        Timer timer = this.f70068Y;
        if (timer != null) {
            timer.cancel();
        }
        if (this.f70090h1) {
            C17335g.m67238p(this).m67247J(data.getId());
            return;
        }
        this.f70081d.delete(this.f70070Z);
        C19066f.m74974E(this).m75017c0(this.f70070Z);
        EventBus.getDefault().post(new C33987i());
    }

    /* renamed from: Z7 */
    public final void m75562Z7() {
        new CustomerDialog(this).m24883z(C8207R.string.notice_timed_send_please_click_save_again).m24867L(C8207R.string.notice_got_it, null).show();
    }

    /* renamed from: e7 */
    public SpannableString m75564e7(String source, ArrayList<String> keywords) {
        SpannableString spannableString = new SpannableString(source);
        Matcher matcher = Pattern.compile(TextUtils.join("|", keywords)).matcher(source);
        while (matcher.find()) {
            spannableString.setSpan(new BackgroundColorSpan(Color.parseColor("#80FFFF00")), matcher.start(), matcher.end(), 33);
        }
        return spannableString;
    }

    /* renamed from: f7 */
    public final void m75565f7() {
        NoticeInfo noticeInfo;
        if (!TextUtils.isEmpty(this.f70063V0)) {
            this.f70062V.putString("content", this.f70063V0);
        }
        if (!TextUtils.isEmpty(this.f70061U.getContent()) || !TextUtils.isEmpty(this.f70063V0)) {
            this.f70073a0 = true;
        }
        this.f70062V.putString(CommonHtmlEditorFragment.f25096U1, DataHolder.m31235r(this, EditorData.class).m31239k(this.f70061U).m31238j(true).m31237g());
        this.f70062V.putString("notice_title", this.f70079c0);
        ArrayList<NoticeInfo> arrayList = this.f70115w;
        if (arrayList != null && arrayList.size() > 0) {
            C37732b.m155205b().m155209e("replyNotice", m75548Q6(this.f70115w));
        }
        this.f70062V.putBoolean("allowDrag", !TextUtils.isEmpty(this.f70101n) || ((noticeInfo = this.f70118z) != null && noticeInfo.getSourceType() == 14));
        this.f70062V.putBoolean("canChangeReceiver", (this.f70107q || this.f70103o) ? false : true);
        this.f70062V.putBoolean("showCc", this.f70097l.getSize() == 0);
        this.f70062V.putBoolean("showReplyMode", this.f70066X);
        this.f70062V.putIntArray("list_tools", this.f70064W);
        this.f70062V.putString("focusPosition", this.f70105p);
        if (!TextUtils.isEmpty(this.f70101n)) {
            this.f70062V.putString("courseId", this.f70101n);
        }
        this.f70062V.putBoolean("cancelFloatView", true);
        NoticeHtmlEditorFragment noticeHtmlEditorFragment = new NoticeHtmlEditorFragment();
        this.f70075b = noticeHtmlEditorFragment;
        noticeHtmlEditorFragment.setArguments(this.f70062V);
        this.f70075b.m75890Af(new C19177n0());
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_editor, this.f70075b).commit();
    }

    /* renamed from: f8 */
    public final void m75566f8(HashMap<String, String> hashMap, EditorData editorData) {
        this.f70078c.m77465R(hashMap).observe(this, new C19182q(editorData));
    }

    /* renamed from: g8 */
    public final void m75568g8(SelPersonInfo selPersonInfo, int i11) {
        int i12 = !MessageService.MSG_DB_COMPLETE.equals(C22775j0.m91367f(this, "sendCandidate_xr", MessageService.MSG_DB_COMPLETE)) ? 1 : 0;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        SelPersonInfo.ArrayListObj<Group> arrayListObj = selPersonInfo.list_group;
        SelPersonInfo.ArrayListObj<Clazz> arrayListObj2 = selPersonInfo.list_clazz;
        SelPersonInfo.ArrayListObj<ContactsDepartmentInfo> arrayListObj3 = selPersonInfo.list_dept;
        SelPersonInfo.ArrayListObj<ContactPersonInfo> arrayListObj4 = selPersonInfo.list_person;
        SelPersonInfo.ArrayListObj<AttChatGroup> arrayListObj5 = selPersonInfo.list_chat_group;
        SelPersonInfo.ArrayListObj<CommonReceiver> arrayListObj6 = selPersonInfo.list_common;
        ArrayList arrayList = new ArrayList();
        if (arrayListObj != null) {
            Iterator<Group> it = arrayListObj.iterator();
            while (it.hasNext()) {
                Group next = it.next();
                if (next != null) {
                    NotifyHistory notifyHistory = new NotifyHistory();
                    notifyHistory.setId(next.getId());
                    notifyHistory.setTargetType(2);
                    notifyHistory.setJson(C41243d.m166798a().m107913D(next));
                    arrayList.add(notifyHistory);
                }
            }
        }
        if (arrayListObj2 != null) {
            Iterator<Clazz> it2 = arrayListObj2.iterator();
            while (it2.hasNext()) {
                Clazz next2 = it2.next();
                if (next2 != null) {
                    NotifyHistory notifyHistory2 = new NotifyHistory();
                    notifyHistory2.setId(next2.f23564id);
                    notifyHistory2.setTargetType(4);
                    notifyHistory2.setJson(C41243d.m166798a().m107913D(next2));
                    arrayList.add(notifyHistory2);
                }
            }
        }
        if (arrayListObj3 != null) {
            Iterator<ContactsDepartmentInfo> it3 = m75534E6(arrayListObj3).iterator();
            while (it3.hasNext()) {
                ContactsDepartmentInfo next3 = it3.next();
                if (next3 != null) {
                    NotifyHistory notifyHistory3 = new NotifyHistory();
                    notifyHistory3.setId(next3.getId());
                    notifyHistory3.setTargetType(3);
                    notifyHistory3.setJson(C41243d.m166798a().m107913D(next3));
                    arrayList.add(notifyHistory3);
                }
            }
        }
        if (arrayListObj6 != null) {
            Iterator<CommonReceiver> it4 = arrayListObj6.iterator();
            while (it4.hasNext()) {
                CommonReceiver next4 = it4.next();
                if (next4 != null) {
                    NotifyHistory notifyHistory4 = new NotifyHistory();
                    notifyHistory4.setId(next4.getId() + "_" + next4.getExt());
                    if (next4.getType() == 14) {
                        notifyHistory4.setTargetType(14);
                    } else if (next4.getType() == 17) {
                        notifyHistory4.setTargetType(17);
                    } else if (next4.getType() == 18) {
                        notifyHistory4.setTargetType(18);
                    } else {
                        notifyHistory4.setTargetType(next4.getType());
                    }
                    notifyHistory4.setJson(C41243d.m166798a().m107913D(next4));
                    arrayList.add(notifyHistory4);
                }
            }
        }
        if (arrayListObj4 != null) {
            Iterator<ContactPersonInfo> it5 = arrayListObj4.iterator();
            while (it5.hasNext()) {
                ContactPersonInfo next5 = it5.next();
                if (next5 != null) {
                    NotifyHistory notifyHistory5 = new NotifyHistory();
                    notifyHistory5.setId(next5.getPuid());
                    notifyHistory5.setTargetType(1);
                    notifyHistory5.setJson(C41243d.m166798a().m107913D(next5));
                    arrayList.add(notifyHistory5);
                }
            }
        }
        if (arrayListObj4 != null) {
            Iterator<AttChatGroup> it6 = arrayListObj5.iterator();
            while (it6.hasNext()) {
                AttChatGroup next6 = it6.next();
                if (next6 != null) {
                    NotifyHistory notifyHistory6 = new NotifyHistory();
                    notifyHistory6.setId(next6.getGroupId());
                    notifyHistory6.setTargetType(6);
                    notifyHistory6.setJson(C41243d.m166798a().m107913D(next6));
                    arrayList.add(notifyHistory6);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            if (m75525x6(puid, arrayList.get(0))) {
                m75580q6(arrayList.get(0), i12, i11);
                return;
            }
            return;
        }
        NotifyHistory notifyHistory7 = new NotifyHistory();
        notifyHistory7.setTargetType(7);
        notifyHistory7.setListReceverGroup(arrayList);
        notifyHistory7.setJson(C41243d.m166798a().m107913D(arrayList));
        if (m75525x6(puid, notifyHistory7)) {
            m75580q6(notifyHistory7, i12, i11);
        }
    }

    /* renamed from: i7 */
    public final void m75570i7() {
        if (this.f70109r == 1 || this.f70039A == 1) {
            this.f70072a.setTitle(getString(C8207R.string.pcenter_contents_sendNotice));
            C22775j0.m91371j(this, "sendCandidate_xr", "0");
        } else if (this.f70116x == C10883e.f36861j) {
            C22775j0.m91371j(this, "sendCandidate_xr", "0");
        } else {
            this.f70072a.setTitle(getString(C8207R.string.pcenter_notify_letter));
            C22775j0.m91371j(this, "sendCandidate_xr", MessageService.MSG_DB_COMPLETE);
        }
        int i11 = this.f70111s;
        if (i11 != -1) {
            if (i11 == 0) {
                this.f70072a.setTitle(getString(C8207R.string.pcenter_notify_letter));
                C22775j0.m91371j(this, "sendCandidate_xr", MessageService.MSG_DB_COMPLETE);
                this.f70109r = 0;
            } else {
                this.f70072a.setTitle(getString(C8207R.string.pcenter_contents_sendNotice));
                C22775j0.m91371j(this, "sendCandidate_xr", "0");
                this.f70109r = 1;
            }
        }
        if (this.f70112t != null) {
            this.f70072a.setTitle(getString(C8207R.string.pcenter_contents_sendNotice));
            C22775j0.m91371j(this, "sendCandidate_xr", "0");
        }
        NoticeInfo noticeInfo = this.f70118z;
        if (noticeInfo != null) {
            if (noticeInfo.getSourceType() == 0) {
                this.f70072a.setTitle(getString(C8207R.string.pcenter_contents_sendNotice));
                C22775j0.m91371j(this, "sendCandidate_xr", "0");
            } else if (this.f70118z.getSourceType() == 1000) {
                this.f70072a.setTitle(getString(C8207R.string.pcenter_notify_letter));
                C22775j0.m91371j(this, "sendCandidate_xr", MessageService.MSG_DB_COMPLETE);
            } else if (this.f70118z.getTag() != null) {
                this.f70072a.setTitle(getString(C8207R.string.pcenter_contents_sendNotice));
                C22775j0.m91371j(this, "sendCandidate_xr", "0");
            }
        }
    }

    /* renamed from: k8 */
    public final void m75572k8(HashMap<String, String> hashMap) {
        ((InterfaceC19063c) C32535s.m132434f("https://appswh.chaoxing.com/").m160426g(InterfaceC19063c.class)).m74958c(hashMap).observe(this, new Observer() { // from class: com.chaoxing.mobile.notify.ui.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CreateNoticeEditorActivity.m75471T4(this.f71908a, (C32518b) obj);
            }
        });
    }

    /* renamed from: l8 */
    public void m75573l8(EditorData editorData, Note noteData) {
        HashMap map = new HashMap();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("uuid", this.f70084e1);
        map.put("cid", noteData.getCid());
        map.put("title", noteData.getTitle());
        map.put("content", editorData.getText());
        map.put("receiveParams", m75551S6(this.f70095k.getSelDataInfo()));
        map.put("ccParams", m75551S6(this.f70097l.getSelDataInfo()));
        C17373o.m67576n(this).m67579j(noteData.getCid(), new C19168j(map));
    }

    /* renamed from: m7 */
    public final void m75574m7() {
        NoticeInfo noticeInfo = this.f70118z;
        if (noticeInfo == null || noticeInfo.getSendTime() <= System.currentTimeMillis()) {
            return;
        }
        m75476V7(this.f70118z.getSendTime());
        m75562Z7();
    }

    /* renamed from: m8 */
    public final void m75575m8(HashMap<String, String> hashMap, EditorData editorData) {
        this.f70078c.m77461N(hashMap).observe(this, new C19186s(editorData));
    }

    /* renamed from: o8 */
    public final void m75577o8(EditorData editorData) {
        NoticeInfo noticeInfo;
        int i11;
        NoticeInfo noticeInfo2;
        if (((this.f70118z == null && TextUtils.isEmpty(this.f70112t) && TextUtils.isEmpty(this.f70101n)) || ((noticeInfo = this.f70118z) != null && TextUtils.isEmpty(noticeInfo.getTag()) && this.f70118z.getSourceType() != 14)) && (i11 = this.f70116x) != C10883e.f36839W && i11 != C10883e.f36840X && i11 != C10883e.f36842Z && ((noticeInfo2 = this.f70118z) == null || !"2".equals(noticeInfo2.getType_notice()))) {
            m75568g8(this.f70095k, 0);
            m75568g8(this.f70097l, 1);
        }
        if (!C33960f.m137136l(this)) {
            C6518a.m23605j(this, C25727R.string.message_no_network).m23623s();
            this.f70054O = true;
            m75545N7(editorData, true);
        } else {
            if (AccountManager.m97946E().m98012c0()) {
                AccountManager.m97946E().m97988O0();
                return;
            }
            this.f70055P = true;
            this.f70089h.setVisibility(0);
            if (this.f70116x == C10883e.f36833Q) {
                this.f70089h.setText("发布中.....");
            } else {
                this.f70089h.setText(getString(C8207R.string.notice_tip_sending));
            }
            this.f70087g.setVisibility(0);
            m75557V6(editorData);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (((Boolean) C22775j0.m91366e(this, C22784o.f84163e, Boolean.FALSE)).booleanValue()) {
            C22784o.m91400F(this, this.f70072a);
        } else {
            C8162a.m31301a(getCurrentFocus());
            this.f70075b.m29470Ec(0);
        }
    }

    /* renamed from: p7 */
    public final boolean m75578p7() {
        ExtendParam extendParam;
        NoticeInfo noticeInfo = this.f70118z;
        if (noticeInfo == null || TextUtils.isEmpty(noticeInfo.getExtendParamStr()) || (extendParam = (ExtendParam) C40262a.m163449b(this.f70118z.getExtendParamStr(), new C19181p0().m2969g())) == null) {
            return true;
        }
        return this.f70049J == extendParam.getShowRead() && this.f70047H == extendParam.getShowComments() && this.f70104o1 == extendParam.getNonRecCanReadAttachment() && this.f70106p1 == extendParam.getVisible();
    }

    /* renamed from: p8 */
    public final void m75579p8(HashMap<String, String> hashMap, EditorData editorData) {
        this.f70078c.m77460M(hashMap).observe(this, new C19187t(editorData));
    }

    /* renamed from: q6 */
    public final void m75580q6(NotifyHistory notifyHistory, int sourceType, int type) {
        if (notifyHistory == null) {
            return;
        }
        C40496a.m164886b().mo31222a(new C19167i0(notifyHistory)).mo31205b(new C19165h0(sourceType, type));
    }

    /* renamed from: r7 */
    public final boolean m75581r7() {
        NoticeHtmlEditorFragment noticeHtmlEditorFragment = this.f70075b;
        if (noticeHtmlEditorFragment == null || this.f70118z == null) {
            return false;
        }
        return (TextUtils.isEmpty(noticeHtmlEditorFragment.m75904vf()) && TextUtils.isEmpty(this.f70118z.getTitle())) || TextUtils.equals(this.f70075b.m75904vf(), this.f70118z.getTitle());
    }

    /* renamed from: u6 */
    public void m75582u6() {
        Timer timer = new Timer();
        this.f70068Y = timer;
        timer.schedule(new C19169j0(), 1000L, 3000L);
    }

    /* renamed from: u7 */
    public final void m75583u7(final int id2, String sid, String noticeUUID, final List<Attachment> attachmentReminds, EditorData editorData) {
        this.f70087g.setVisibility(0);
        NoticeViewModel noticeViewModel = this.f70078c;
        NoticeInfo noticeInfo = this.f70118z;
        noticeViewModel.m77479n(noticeInfo == null ? 0 : noticeInfo.getSendTag(), id2 + "", sid, noticeUUID, null, "1").observe(this, new C19192y(id2, editorData, attachmentReminds));
    }

    /* renamed from: v6 */
    public final void m75584v6(EditorData editorData) {
        if (this.f70056P0 <= 0 || System.currentTimeMillis() - this.f70056P0 <= 35000) {
            if (this.f70095k.getSize() > 0 || this.f70097l.getSize() > 0 || !m75523w6(this.f70075b.m75904vf()) || !m75523w6(editorData.getContent())) {
                if (!TextUtils.equals(this.f70079c0, this.f70075b.m75904vf()) || this.f70076b0) {
                    m75545N7(editorData, false);
                }
            }
        }
    }

    /* renamed from: x7 */
    public final void m75586x7(EditorData editorData) {
        int i11 = this.f70116x;
        if (i11 == C10883e.f36870n0) {
            if (this.f70074a1 != null) {
                if (!TextUtils.equals(this.f70075b.m75904vf(), this.f70074a1.getTitle()) || this.f70076b0) {
                    m75532D6(editorData);
                    return;
                } else {
                    finish();
                    return;
                }
            }
            if (!m75523w6(this.f70075b.m75904vf()) || this.f70073a0) {
                m75546O7(editorData);
                return;
            } else {
                m75559X6(editorData);
                finish();
                return;
            }
        }
        NoticeInfo noticeInfo = this.f70118z;
        if (noticeInfo == null) {
            if (i11 == C10883e.f36839W || i11 == C10883e.f36840X || i11 == C10883e.f36842Z) {
                if (this.f70073a0 || !m75527y6()) {
                    m75546O7(editorData);
                    return;
                } else {
                    m75559X6(editorData);
                    finish();
                    return;
                }
            }
            if (TextUtils.isEmpty(this.f70101n)) {
                if (!m75523w6(this.f70075b.m75904vf()) || this.f70073a0 || !m75527y6()) {
                    m75546O7(editorData);
                    return;
                } else {
                    m75559X6(editorData);
                    finish();
                    return;
                }
            }
            if (!TextUtils.equals(this.f70079c0, this.f70075b.m75904vf()) || this.f70073a0 || !m75527y6()) {
                m75546O7(editorData);
                return;
            } else {
                m75559X6(editorData);
                finish();
                return;
            }
        }
        if (i11 != C10883e.f36848c0) {
            if (this.f70103o) {
                m75546O7(editorData);
                return;
            }
            if (noticeInfo.getSourceType() != 0 && this.f70118z.getSourceType() != 1000 && this.f70118z.getSourceType() != 14) {
                if (!m75523w6(this.f70075b.m75904vf()) || this.f70073a0 || !m75527y6()) {
                    m75546O7(editorData);
                    return;
                } else {
                    m75559X6(editorData);
                    finish();
                    return;
                }
            }
            if (!m75581r7() || this.f70076b0 || ((this.f70118z.getLetterMode() != null && !this.f70045F.equals(this.f70118z.getLetterMode())) || !m75527y6())) {
                m75546O7(editorData);
                return;
            } else {
                m75559X6(editorData);
                finish();
                return;
            }
        }
        SelPersonInfo selPersonInfo = (SelPersonInfo) C40262a.m163448a(noticeInfo.getSelPersonInfo(), SelPersonInfo.class);
        SelPersonInfo selPersonInfo2 = (SelPersonInfo) C40262a.m163448a(this.f70118z.getSelPersonInfoCs(), SelPersonInfo.class);
        if (m75523w6(this.f70075b.m75904vf()) && !this.f70073a0 && m75527y6()) {
            m75558W6(editorData);
            return;
        }
        if (m75581r7() && !this.f70076b0 && ((this.f70118z.getLetterMode() == null || this.f70045F.equals(this.f70118z.getLetterMode())) && m75527y6() && this.f70118z.getSendTime() == this.f70048I && (((!TextUtils.isEmpty(this.f70118z.getIssuingId()) && this.f70050K == Integer.parseInt(this.f70118z.getIssuingId())) || this.f70050K == 0) && m75578p7() && this.f70051L == this.f70118z.getSendType() && this.f70046G == this.f70118z.getAllowComments() && !m75490c7(selPersonInfo, this.f70095k) && !m75490c7(selPersonInfo2, this.f70097l)))) {
            m75558W6(editorData);
            return;
        }
        if (m75581r7() && !this.f70076b0 && ((this.f70118z.getLetterMode() == null || this.f70045F.equals(this.f70118z.getLetterMode())) && m75527y6() && this.f70118z.getSendTime() == this.f70048I && (((!TextUtils.isEmpty(this.f70118z.getIssuingId()) && this.f70050K == Integer.parseInt(this.f70118z.getIssuingId())) || this.f70050K == 0) && m75578p7() && this.f70051L == this.f70118z.getSendType() && this.f70046G == this.f70118z.getAllowComments() && (m75490c7(selPersonInfo, this.f70095k) || m75490c7(selPersonInfo2, this.f70097l))))) {
            m75545N7(editorData, true);
        } else {
            m75532D6(editorData);
        }
    }

    /* renamed from: C6 */
    private void m75452C6() {
        C19066f.m74974E(this).m75010W(this.f70110r1);
        this.f70078c = (NoticeViewModel) new ViewModelProvider(this).get(NoticeViewModel.class);
        this.f70081d = C33658g.m136067o(this);
        this.f70083e = new C33653b(this);
        initView();
        m75567g7();
        m75505j7();
        m75565f7();
        m75500h7();
        if (this.f70116x == C10883e.f36870n0) {
            this.f70090h1 = true;
        }
        m75582u6();
        int i11 = this.f70116x;
        if (i11 == C10883e.f36848c0) {
            m75574m7();
            NoticeHtmlEditorFragment noticeHtmlEditorFragment = this.f70075b;
            if (noticeHtmlEditorFragment != null) {
                noticeHtmlEditorFragment.m75892Cf(this.f70051L);
            }
        } else if (i11 == C10883e.f36833Q) {
            this.f70075b.m75892Cf(1);
            this.f70102n1 = true;
        }
        NoticeInfo noticeInfo = this.f70118z;
        if (noticeInfo != null && noticeInfo.getTag() != null && this.f70118z.getTag().indexOf("circleId") != -1) {
            this.f70075b.m75892Cf(1);
        }
    }

    /* renamed from: L7 */
    private void m75464L7(int notifyType) {
        List<NotifyHistory> listM136021c = this.f70083e.m136021c(AccountManager.m97946E().m97969F().getUid(), notifyType);
        ArrayList arrayList = new ArrayList();
        for (NotifyHistory notifyHistory : listM136021c) {
            if (notifyHistory.getTop() != 1) {
                arrayList.add(notifyHistory);
            }
        }
        if (arrayList.size() > 30) {
            int size = arrayList.size() - 30;
            for (int i11 = 0; i11 < size; i11++) {
                NotifyHistory notifyHistory2 = (NotifyHistory) arrayList.get(i11);
                if (notifyHistory2 != null) {
                    this.f70083e.m136020b(notifyHistory2.getPuid(), notifyHistory2.getId(), notifyHistory2.getUuid(), notifyHistory2.getSourceType());
                }
            }
        }
    }

    /* renamed from: R7 */
    private void m75470R7(String data) {
        if (!TextUtils.isEmpty(data)) {
            EventBus.getDefault().post(new C32548f(-4));
            String strM75462K6 = m75462K6(data);
            if (strM75462K6 != null) {
                this.f70078c.m77459L(strM75462K6).observe(this, new C19161f0());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: T4 */
    public static /* synthetic */ void m75471T4(CreateNoticeEditorActivity createNoticeEditorActivity, C32518b c32518b) {
        createNoticeEditorActivity.getClass();
        if (c32518b.m132376g()) {
            TData tData = (TData) c32518b.f125855c;
            if (tData != null && tData.getResult() == 1) {
                Timer timer = createNoticeEditorActivity.f70068Y;
                if (timer != null) {
                    timer.cancel();
                }
                C32825f.m133578j().m133602u(createNoticeEditorActivity.getApplicationContext(), createNoticeEditorActivity.f70077b1, false).observe(createNoticeEditorActivity, createNoticeEditorActivity.new C19172l());
                return;
            }
            createNoticeEditorActivity.f70057Q = false;
            createNoticeEditorActivity.f70087g.setVisibility(8);
            return;
        }
        if (c32518b.m132373d()) {
            createNoticeEditorActivity.f70057Q = false;
            createNoticeEditorActivity.f70087g.setVisibility(8);
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m75473U4(CreateNoticeEditorActivity createNoticeEditorActivity, String str, EditorData editorData, boolean z11) {
        createNoticeEditorActivity.getClass();
        new CustomerDialog(createNoticeEditorActivity).m24858C(str).m24862G(C8207R.string.save_note_draft, createNoticeEditorActivity.new DialogInterfaceOnClickListenerC19158e(editorData, z11)).m24867L(C8207R.string.retry, createNoticeEditorActivity.new DialogInterfaceOnClickListenerC19156d(editorData, z11)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V7 */
    public void m75476V7(long time) {
        C6335d.m22919d().m23008u().mo22909i(f70031s1, "setSendTime..." + time);
        this.f70048I = time;
        m75530A6();
        NoticeHtmlEditorFragment noticeHtmlEditorFragment = this.f70075b;
        if (noticeHtmlEditorFragment != null) {
            noticeHtmlEditorFragment.m75891Bf(this.f70048I);
        }
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m75477W4(CreateNoticeEditorActivity createNoticeEditorActivity, CToolbar cToolbar, View view) {
        createNoticeEditorActivity.getClass();
        if (!C33960f.m137134j(500L) && !createNoticeEditorActivity.f70055P && !createNoticeEditorActivity.f70057Q) {
            if (view == createNoticeEditorActivity.f70072a.getLeftAction()) {
                createNoticeEditorActivity.onBackPressed();
                C24204b.m98718g0();
            } else if (view == createNoticeEditorActivity.f70072a.getRightAction2()) {
                createNoticeEditorActivity.f70067X0 = true;
                createNoticeEditorActivity.f70075b.m29556Yd(1, true);
                C24204b.m98734o0();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a5 */
    public static /* synthetic */ void m75484a5(CreateNoticeEditorActivity createNoticeEditorActivity, C32518b c32518b) {
        createNoticeEditorActivity.getClass();
        if (c32518b.m132376g()) {
            TData tData = (TData) c32518b.f125855c;
            if (tData != null && tData.getResult() == 1) {
                Timer timer = createNoticeEditorActivity.f70068Y;
                if (timer != null) {
                    timer.cancel();
                }
                C32825f.m133578j().m133602u(createNoticeEditorActivity.getApplicationContext(), createNoticeEditorActivity.f70077b1, false).observe(createNoticeEditorActivity, createNoticeEditorActivity.new C19178o());
                return;
            }
            createNoticeEditorActivity.f70055P = false;
            createNoticeEditorActivity.f70087g.setVisibility(8);
            return;
        }
        if (c32518b.m132373d()) {
            createNoticeEditorActivity.f70055P = false;
            createNoticeEditorActivity.f70087g.setVisibility(8);
        }
    }

    /* renamed from: c7 */
    private boolean m75490c7(SelPersonInfo oldPersonInfo, SelPersonInfo newPersonInfo) {
        SelDataInfo selDataInfo = oldPersonInfo.getSelDataInfo();
        SelDataInfo selDataInfo2 = newPersonInfo.getSelDataInfo();
        if (selDataInfo.size() != selDataInfo2.size()) {
            return true;
        }
        for (int i11 = 0; i11 < selDataInfo.size(); i11++) {
            if (!selDataInfo.get(i11).equals(selDataInfo2.get(i11))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c8 */
    public void m75491c8(String errorMsg) {
        if (!C26119y.m106919e0(this)) {
            CustomerDialog customerDialog = this.f70108q1;
            if (customerDialog != null && customerDialog.isShowing()) {
                return;
            }
            if (TextUtils.isEmpty(errorMsg)) {
                errorMsg = "暂无权限，请先绑定单位后重试";
            }
            CustomerDialog customerDialog2 = new CustomerDialog(this);
            this.f70108q1 = customerDialog2;
            customerDialog2.m24858C(errorMsg).m24864I(getString(C8207R.string.notice_cancel), null).m24869N(getString(C8207R.string.notice_to_bind), new DialogInterfaceOnClickListenerC19159e0());
            this.f70108q1.show();
            this.f70067X0 = false;
        }
    }

    /* renamed from: w6 */
    private boolean m75523w6(String target) {
        if (target.length() == 0) {
            return true;
        }
        return !Pattern.compile("\\S").matcher(target).find();
    }

    /* renamed from: B6 */
    public boolean m75531B6(String source, ArrayList<String> keywords) {
        if (TextUtils.isEmpty(source)) {
            return false;
        }
        return Pattern.compile(TextUtils.join("|", keywords)).matcher(source).find();
    }

    /* renamed from: K7 */
    public final void m75541K7(int id2, EditorData editorData) {
        String strM75544N6 = m75544N6(id2, editorData);
        if (strM75544N6 != null) {
            this.f70078c.m77453F(strM75544N6).observe(this, new C19193z());
        }
    }

    /* renamed from: M6 */
    public final List<Attachment> m75543M6(EditorData editorData) {
        ArrayList<Attachment> arrayListM75538H6 = m75538H6(editorData.getAttachmentList(), 27);
        ArrayList arrayList = new ArrayList();
        if (arrayListM75538H6 != null && !arrayListM75538H6.isEmpty()) {
            for (Attachment attachment : arrayListM75538H6) {
                AttRemind att_remind = attachment.getAtt_remind();
                if (att_remind != null && att_remind.getRemindId() == 0 && att_remind.getRemindBean() != null) {
                    arrayList.add(attachment);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: N6 */
    public final String m75544N6(int noticeId, EditorData editorData) {
        ArrayList<Attachment> arrayListM75538H6 = m75538H6(editorData.getAttachmentList(), 15);
        if (arrayListM75538H6.isEmpty()) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("noticeid", noticeId + "");
            JSONArray jSONArray = new JSONArray();
            Iterator<Attachment> it = arrayListM75538H6.iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("activeid", C8280a.m31746a(next));
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("activeids", jSONArray);
            return jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: P7 */
    public final void m75547P7(EditorData editorData, boolean z11) {
        NoticeInfo noticeInfoM136072m;
        C6335d.m22919d().m23008u().mo22909i(f70031s1, "saveNoticeInfo isSummary=" + this.f70090h1 + ",autoExit=" + z11);
        if (this.f70090h1) {
            m75549Q7(editorData, z11);
            return;
        }
        NoticeInfo noticeInfo = new NoticeInfo();
        noticeInfo.setTitle(this.f70075b.m75904vf());
        SelPersonInfo selPersonInfo = this.f70095k;
        if (selPersonInfo != null && selPersonInfo.getSize() > 0 && z11 && this.f70048I > 0) {
            if (!NetworkUtils.isNetworkAvailable(this)) {
                m75537G7(editorData, z11);
                return;
            }
            if (this.f70048I < System.currentTimeMillis()) {
                runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        CreateNoticeEditorActivity createNoticeEditorActivity = this.f71912a;
                        C6518a.m23606k(createNoticeEditorActivity, createNoticeEditorActivity.getString(C8207R.string.notice_timed_send_current_time_must_be_earlier_than_sending_time)).m23623s();
                    }
                });
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(f70031s1, "noticeInfo2.setSendTime() = " + this.f70048I);
            noticeInfo.setSendTime(this.f70048I);
        }
        noticeInfo.setContent(editorData.getText());
        noticeInfo.setAttachment(editorData.getAttachmentListStr());
        ArrayList arrayList = new ArrayList();
        for (NoteImage noteImage : C7684a.m29093o(this).m29102q(editorData.getContent())) {
            TopicImage topicImage = new TopicImage();
            topicImage.setCode(noteImage.getCode());
            topicImage.setConfig(noteImage.getConfig());
            topicImage.setHeight(noteImage.getHeight());
            topicImage.setImgUrl(noteImage.getImgUrl());
            if (!TextUtils.isEmpty(noteImage.getImgUrl())) {
                topicImage.setLitimg(noteImage.getImgUrl());
            } else {
                topicImage.setLitimg(noteImage.getLocalPath());
            }
            topicImage.setWidth(noteImage.getWidth());
            arrayList.add(topicImage);
        }
        noticeInfo.setImgStr(C41243d.m166798a().m107913D(arrayList));
        noticeInfo.setIsRtf(1);
        noticeInfo.setRtf_content(editorData.getContent());
        noticeInfo.setCreaterName(AccountManager.m97946E().m97969F().getName());
        noticeInfo.setCreaterPuid(Integer.parseInt(AccountManager.m97946E().m97969F().getPuid()));
        if (!TextUtils.isEmpty(this.f70112t)) {
            noticeInfo.setTag(this.f70112t);
        } else if (!TextUtils.isEmpty(this.f70101n)) {
            if (this.f70040B == 1) {
                noticeInfo.setTag("fyjxcourseId" + this.f70101n);
            } else {
                noticeInfo.setTag("courseId" + this.f70101n);
            }
        } else {
            NoticeInfo noticeInfo2 = this.f70118z;
            if (noticeInfo2 != null) {
                noticeInfo.setTag(noticeInfo2.getTag());
            }
        }
        if (!TextUtils.isEmpty(this.f70069Y0)) {
            noticeInfo.setCourse_name(this.f70069Y0);
        }
        NoticeRemindInfo noticeRemindInfo = this.f70058R;
        if (noticeRemindInfo != null) {
            noticeInfo.setRemindInfo(C40262a.m163454g(noticeRemindInfo));
        }
        NoticeInfo noticeInfo3 = this.f70118z;
        if (noticeInfo3 != null) {
            if (this.f70116x == C10883e.f36848c0) {
                noticeInfo.setUu_id(noticeInfo3.getUu_id());
            } else if (noticeInfo3.getId() != 0 && (noticeInfoM136072m = this.f70081d.m136072m(String.valueOf(this.f70118z.getId()))) != null) {
                noticeInfo.setUu_id(noticeInfoM136072m.getUu_id());
            }
            if (!this.f70103o) {
                noticeInfo.setId(this.f70118z.getId());
                noticeInfo.setIdCode(this.f70118z.getIdCode());
            }
        }
        if (TextUtils.isEmpty(noticeInfo.getUu_id())) {
            if (TextUtils.isEmpty(this.f70070Z)) {
                this.f70070Z = C19066f.m74974E(this).m74994F(UUID.randomUUID().toString());
            }
            noticeInfo.setUu_id(this.f70070Z);
        }
        int i11 = this.f70116x;
        if (i11 == C10883e.f36848c0) {
            NoticeInfo noticeInfo4 = this.f70118z;
            if (noticeInfo4 != null) {
                noticeInfo.setType_notice(noticeInfo4.getType_notice());
            }
        } else if (i11 == C10883e.f36861j) {
            noticeInfo.setType_notice("3");
        } else if (i11 != C10883e.f36839W && i11 != C10883e.f36840X && i11 != C10883e.f36842Z) {
            if (i11 != C10883e.f36850d0 || this.f70103o) {
                noticeInfo.setType_notice("0");
            } else {
                noticeInfo.setType_notice("1");
            }
        } else {
            noticeInfo.setType_notice("2");
        }
        String strM91367f = C22775j0.m91367f(this, "sendCandidate_xr", MessageService.MSG_DB_COMPLETE);
        NoticeInfo noticeInfo5 = this.f70118z;
        if (noticeInfo5 != null) {
            noticeInfo.setSourceType(noticeInfo5.getSourceType());
        } else if (MessageService.MSG_DB_COMPLETE.equals(strM91367f)) {
            noticeInfo.setSourceType(1000);
        } else if (this.f70109r == 1 || this.f70102n1) {
            noticeInfo.setSourceType(0);
        } else {
            noticeInfo.setSourceType(14);
        }
        noticeInfo.setToNameStr(m75468P6(this.f70095k.getSelDataInfo()));
        noticeInfo.setInsertTime(System.currentTimeMillis());
        try {
            noticeInfo.setSelPersonInfo(C40262a.m163454g(this.f70095k));
            noticeInfo.setSelPersonInfoCs(C40262a.m163454g(this.f70097l));
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f70031s1, "saveNoticeInfo...", e11);
        }
        noticeInfo.setLetterMode(this.f70045F);
        noticeInfo.setAllowComments(this.f70046G);
        ExtendParam extendParam = noticeInfo.getExtendParam();
        if (extendParam == null) {
            extendParam = new ExtendParam();
        }
        int i12 = this.f70049J;
        if (i12 != 1) {
            extendParam.setShowRead(i12);
        }
        if (this.f70050K != 0) {
            noticeInfo.setIssuingId(this.f70050K + "");
        }
        extendParam.setShowComments(this.f70047H);
        extendParam.setNonRecCanReadAttachment(this.f70104o1);
        extendParam.setVisible(this.f70106p1);
        noticeInfo.setSendType(this.f70051L);
        noticeInfo.setExtendParam(extendParam);
        noticeInfo.setDraft_type(this.f70054O ? 1 : 0);
        noticeInfo.setIsNormalSave(!z11 ? 1 : 0);
        this.f70081d.m136078t(noticeInfo);
        runOnUiThread(new RunnableC19160f(z11, noticeInfo));
    }

    /* renamed from: Y6 */
    public final void m75560Y6(String msg, EditorData editorData, String errorMsg) {
        if (!TextUtils.isEmpty(msg)) {
            ArrayList<String> arrayList = new ArrayList<>(new LinkedHashSet((Collection) C41243d.m166798a().m107936s(msg, new C19191x().m2969g())));
            String strM75904vf = this.f70075b.m75904vf();
            String text = editorData.getText();
            if (m75531B6(strM75904vf, arrayList)) {
                this.f70075b.m75893Df(m75564e7(strM75904vf, arrayList));
            }
            if (m75531B6(text, arrayList)) {
                this.f70075b.m29590he(arrayList);
            }
        }
        C6518a.m23606k(this, errorMsg).m23618n(17, 0, 0).m23623s();
    }

    /* renamed from: Z6 */
    public final void m75561Z6(TData<NoticeInfo> tData, EditorData editorData) {
        NoticeInfo noticeInfo;
        if (C26119y.m106919e0(this)) {
            return;
        }
        this.f70087g.setVisibility(8);
        if (tData != null) {
            int result = tData.getResult();
            boolean z11 = false;
            if (result == 1) {
                NoticeInfo data = tData.getData();
                int id2 = data.getId();
                String idCode = data.getIdCode();
                String uuid = data.getUuid();
                C6335d.m22919d().m23008u().mo22909i(f70031s1, " handleUploadResult data.getId() == " + data.getId());
                m75569h8(id2 + "", editorData);
                if (this.f70116x == C10883e.f36848c0 && (noticeInfo = this.f70118z) != null) {
                    this.f70081d.delete(noticeInfo.getUu_id());
                }
                int i11 = this.f70116x;
                if (i11 != C10883e.f36839W && i11 != C10883e.f36840X) {
                    if (i11 == C10883e.f36842Z) {
                        C6518a.m23606k(this, "转发成功").m23623s();
                    }
                } else {
                    C6518a.m23606k(this, "发送成功").m23623s();
                }
                if (this.f70116x != C10883e.f36833Q) {
                    if (this.f70039A == 1) {
                        m75470R7(C41243d.m166798a().m107913D(data));
                    }
                    if (id2 != 0 && (!this.f70095k.list_clazz.isEmpty() || !this.f70097l.list_clazz.isEmpty() || !m75538H6(editorData.getAttachmentList(), 15).isEmpty())) {
                        z11 = true;
                    }
                }
                List<Attachment> listM75543M6 = m75543M6(editorData);
                if (!z11 && listM75543M6.isEmpty()) {
                    m75536F7();
                    return;
                } else {
                    m75583u7(id2, idCode, uuid, listM75543M6, editorData);
                    return;
                }
            }
            String errorMsg = tData.getErrorMsg();
            C6335d.m22919d().m23008u().mo22909i(f70031s1, " result== " + result + " returnMsg== " + errorMsg);
            if (result != -1 && result != -2) {
                if (result == -3) {
                    NoticeHtmlEditorFragment noticeHtmlEditorFragment = this.f70075b;
                    if (noticeHtmlEditorFragment != null) {
                        noticeHtmlEditorFragment.m75903uf();
                    }
                    C6518a.m23606k(this, errorMsg).m23618n(17, 0, 0).m23623s();
                    return;
                }
                if (result == -4) {
                    m75560Y6(tData.getMsg(), editorData, errorMsg);
                    return;
                } else if (tData.getErrorCode() == 804032) {
                    m75491c8(tData.getErrorMsg());
                    return;
                } else {
                    C6518a.m23606k(this, errorMsg).m23623s();
                    m75481X7();
                    return;
                }
            }
            C19736l c19736l = new C19736l(this);
            c19736l.m77739c();
            c19736l.m77743g(errorMsg);
            if (result == -2) {
                c19736l.m77742f();
            }
            c19736l.m77741e(new C19188u(editorData, c19736l));
            c19736l.setOnDismissListener(new C19190w());
            c19736l.m77744h();
            return;
        }
        m75481X7();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: h8 */
    public final void m75569h8(String id2, EditorData editorData) {
        ArrayList<Attachment> arrayListM75538H6 = m75538H6(editorData.getAttachmentList(), 19);
        if (arrayListM75538H6 != null && !arrayListM75538H6.isEmpty()) {
            RedPaperParam redPaperParam = new RedPaperParam();
            redPaperParam.setSid(id2);
            redPaperParam.setName(m75553T6(editorData));
            redPaperParam.setStype("5");
            JSONArray jSONArray = new JSONArray();
            try {
                Iterator<Attachment> it = arrayListM75538H6.iterator();
                while (it.hasNext()) {
                    AttRedPacket att_red_packet = it.next().getAtt_red_packet();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("id", att_red_packet.getId());
                    jSONObject.put("attachs", C41243d.m166798a().m107913D(redPaperParam));
                    jSONArray.put(jSONObject);
                }
                if (jSONArray.length() > 0) {
                    String strM87284ud = C21883s.m87284ud();
                    HashMap map = new HashMap();
                    map.put("redpacketAttach", jSONArray.toString());
                    C18593k.m73108e(this, strM87284ud, map, null);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: o7 */
    public final boolean m75576o7(EditorData editorData) {
        ArrayList<Attachment> attachmentList = editorData.getAttachmentList();
        if (attachmentList != null && !attachmentList.isEmpty()) {
            Iterator<Attachment> it = attachmentList.iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                if (next.getAttachmentType() == 26) {
                    if (next.getAtt_voice() != null && TextUtils.isEmpty(next.getAtt_voice().getObjectId2())) {
                        return true;
                    }
                } else if (next.getAttachmentType() == 29 && next.getAtt_video() != null && TextUtils.isEmpty(next.getAtt_video().getObjectId2())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65297) {
            if (resultCode == -1 && data != null) {
                ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
                ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedClazzItems");
                if (parcelableArrayListExtra2 != null) {
                    this.f70095k.list_clazz.clear();
                    this.f70095k.list_clazz.addAll(parcelableArrayListExtra2);
                    this.f70043D.clear();
                    this.f70043D.addAll(parcelableArrayListExtra2);
                }
                if (parcelableArrayListExtra != null) {
                    this.f70095k.setPersonList(parcelableArrayListExtra, 7);
                    this.f70099m.clear();
                    this.f70099m.addAll(parcelableArrayListExtra);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65298) {
            if (resultCode == -1 && data != null) {
                ArrayList parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectedItems");
                ArrayList parcelableArrayListExtra4 = data.getParcelableArrayListExtra("selectedClazzItems");
                if (parcelableArrayListExtra4 != null) {
                    this.f70097l.list_clazz.clear();
                    this.f70097l.list_clazz.addAll(parcelableArrayListExtra4);
                    this.f70043D.clear();
                    this.f70043D.addAll(parcelableArrayListExtra4);
                }
                if (parcelableArrayListExtra3 != null) {
                    this.f70097l.setPersonList(parcelableArrayListExtra3, 7);
                    this.f70099m.clear();
                    this.f70099m.addAll(parcelableArrayListExtra3);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65299) {
            if (resultCode == -1 && data != null) {
                Parcelable parcelableExtra = data.getParcelableExtra(C33665n.f128666z);
                this.f70100m1 = data.getIntExtra("isFirstOpen", 1);
                if (parcelableExtra instanceof SelPersonInfo) {
                    SelPersonInfo selPersonInfo = (SelPersonInfo) parcelableExtra;
                    this.f70095k = selPersonInfo;
                    this.f70075b.m75907yf(selPersonInfo);
                }
                this.f70075b.m29569ce(true);
            }
            this.f70085f.postDelayed(new RunnableC19171k0(), 200L);
            return;
        }
        if (requestCode == 65300) {
            if (resultCode == -1 && data != null) {
                Parcelable parcelableExtra2 = data.getParcelableExtra(C33665n.f128625A);
                this.f70100m1 = data.getIntExtra("isFirstOpen", 1);
                if (parcelableExtra2 instanceof SelPersonInfo) {
                    SelPersonInfo selPersonInfo2 = (SelPersonInfo) parcelableExtra2;
                    this.f70097l = selPersonInfo2;
                    this.f70075b.m75908zf(selPersonInfo2);
                }
                this.f70075b.m29569ce(true);
            }
            this.f70085f.postDelayed(new RunnableC19173l0(), 200L);
            return;
        }
        if (requestCode == 65302) {
            if (resultCode == -1 && data != null) {
                this.f70045F = data.getStringExtra("replyMode");
                this.f70046G = data.getIntExtra("allowComments", 0);
                this.f70047H = data.getIntExtra(NoticeSettingsActivity.f70942Y0, 0);
                long longExtra = data.getLongExtra("sendTime", 0L);
                this.f70049J = data.getIntExtra(NoticeSettingsActivity.f70937C0, 0);
                this.f70050K = data.getIntExtra(NoticeSettingsActivity.f70939V0, 0);
                this.f70051L = data.getIntExtra("sendType", 0);
                this.f70104o1 = data.getIntExtra("nonRecCanReadAttachment", 0);
                this.f70106p1 = data.getIntExtra(MapBundleKey.MapObjKey.OBJ_SL_VISI, 0);
                NoticeHtmlEditorFragment noticeHtmlEditorFragment = this.f70075b;
                if (noticeHtmlEditorFragment != null) {
                    noticeHtmlEditorFragment.m75892Cf(this.f70051L);
                    if (this.f70051L == 1) {
                        this.f70097l.clear();
                        this.f70075b.m75902tf();
                    }
                }
                this.f70058R = (NoticeRemindInfo) data.getParcelableExtra("noticeRemindInfo");
                m75529z6();
                m75476V7(longExtra);
                return;
            }
            return;
        }
        if (requestCode == 65301 && resultCode == -1 && data != null) {
            this.f70058R = (NoticeRemindInfo) data.getParcelableExtra("noticeRemindInfo");
            m75529z6();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            this.f70079c0 = savedInstanceState.getString("titleText");
            Bundle bundle = savedInstanceState.getBundle("arg_editor");
            this.f70062V = bundle;
            if (bundle == null) {
                this.f70062V = new Bundle();
            }
            EditorData editorData = (EditorData) savedInstanceState.getParcelable("mEditorData");
            this.f70061U = editorData;
            if (editorData == null) {
                NBSAppInstrumentation.activityCreateEndIns();
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(f70031s1, "取onCreate = " + this.f70061U.getId() + "=" + this.f70061U.getContent());
        }
        C8121c.m31110c(this).m31129n(false);
        setContentView(C8207R.layout.activity_create_notice);
        this.f70098l1 = C19062a.m74953a(this);
        m75452C6();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f70059S.shutdownNow();
        Timer timer = this.f70068Y;
        if (timer != null) {
            timer.cancel();
        }
        C24184c.m98451m(this).m98460I(0);
        EventBus.getDefault().unregister(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f70056P0 = System.currentTimeMillis();
        this.f70093j.m91288a();
        this.f70093j = null;
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        if (savedInstanceState != null) {
            this.f70079c0 = savedInstanceState.getString("titleText");
            Bundle bundle = savedInstanceState.getBundle("arg_editor");
            this.f70062V = bundle;
            if (bundle == null) {
                this.f70062V = new Bundle();
            }
            EditorData editorData = (EditorData) savedInstanceState.getParcelable("mEditorData");
            this.f70061U = editorData;
            if (editorData != null) {
                C6335d.m22919d().m23008u().mo22909i(f70031s1, "取onRestoreInstanceState = " + this.f70061U.getId() + "=" + this.f70061U.getContent());
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        this.f70056P0 = 0L;
        this.f70093j = new C22758b(getApplicationContext());
        NoticeHtmlEditorFragment noticeHtmlEditorFragment = this.f70075b;
        if (noticeHtmlEditorFragment != null) {
            noticeHtmlEditorFragment.m75907yf(this.f70095k);
            this.f70075b.m75908zf(this.f70097l);
            m75529z6();
        }
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: v7 */
    public final void m75585v7(EditorData editorData) {
        if (!C33960f.m137136l(this)) {
            C6518a.m23605j(this, C25727R.string.message_no_network).m23623s();
            this.f70054O = true;
            m75545N7(editorData, true);
        } else {
            if (AccountManager.m97946E().m98012c0()) {
                AccountManager.m97946E().m97988O0();
                return;
            }
            this.f70057Q = true;
            this.f70089h.setVisibility(0);
            this.f70089h.setText("正在更新...");
            this.f70087g.setVisibility(0);
            m75555U6(editorData);
        }
    }

    /* renamed from: y7 */
    public final void m75587y7(EditorData editorData) {
        C8162a.m31301a(getCurrentFocus());
        if (this.f70048I > 0) {
            m75545N7(editorData, true);
            return;
        }
        int i11 = this.f70116x;
        if (i11 == C10883e.f36870n0) {
            if (this.f70092i1) {
                m75571i8(editorData);
                return;
            } else {
                m75552S7(editorData);
                return;
            }
        }
        NoticeInfo noticeInfo = this.f70118z;
        if (noticeInfo != null) {
            if (i11 == C10883e.f36848c0) {
                if ("1".equals(noticeInfo.getType_notice())) {
                    m75585v7(editorData);
                    return;
                } else {
                    m75577o8(editorData);
                    return;
                }
            }
            if (this.f70103o) {
                m75577o8(editorData);
                return;
            } else {
                m75585v7(editorData);
                return;
            }
        }
        m75577o8(editorData);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        super.onSaveInstanceState(outState, outPersistentState);
        if (outState != null) {
            outState.putBundle("arg_editor", this.f70062V);
            outState.putParcelable("mEditorData", this.f70061U);
            NoticeHtmlEditorFragment noticeHtmlEditorFragment = this.f70075b;
            outState.putString("titleText", noticeHtmlEditorFragment == null ? "" : noticeHtmlEditorFragment.m75904vf());
        }
    }
}
