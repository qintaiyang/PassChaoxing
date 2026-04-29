package com.chaoxing.mobile.chat.p217ui;

import ae.C0133a;
import af.C0135b;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.p212ui.course.StudentCourseActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseActivity2;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.bean.ChatGroupPublicBean;
import com.chaoxing.mobile.chat.bean.CodeData;
import com.chaoxing.mobile.chat.bean.SettingPermissionSuBean;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.C8794v2;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.mobile.chat.p217ui.C9866c2;
import com.chaoxing.mobile.chat.p217ui.C9885f3;
import com.chaoxing.mobile.chat.widget.ConversationGroupHeader;
import com.chaoxing.mobile.chat.widget.ConversationInfoFooter;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.p229ui.ClassTaskActivity;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.JoinGroupWithDialogHelper;
import com.chaoxing.mobile.group.p230ui.CreateNewGroupActivity;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.resource.flower.C21122e;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.util.C22799v0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.manager.C24192k;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment2;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.SwipeListView;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.exceptions.HyphenateException;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import ie.C33964j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import p514df.C32558k;
import p514df.C32560l;
import p544ef.C32810a;
import p583fs.C33140i;
import p693js.C35189c;
import p790ns.C38006a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationGroupDetailActivity extends BaseActivity2 implements ConversationGroupHeader.InterfaceC10126p, ConversationInfoFooter.InterfaceC10129c, C9866c2.i, View.OnClickListener {

    /* renamed from: F */
    public static final String f30964F = "ConversationGroupDetailActivity";

    /* renamed from: G */
    public static final int f30965G = 2;

    /* renamed from: H */
    public static final int f30966H = 21;

    /* renamed from: I */
    public static final int f30967I = 22;

    /* renamed from: J */
    public static final int f30968J = 23;

    /* renamed from: K */
    public static final int f30969K = 24;

    /* renamed from: L */
    public static final int f30970L = 26;

    /* renamed from: M */
    public static final int f30971M = 65287;

    /* renamed from: N */
    public static final int f30972N = 65288;

    /* renamed from: O */
    public static final int f30973O = 65289;

    /* renamed from: P */
    public static final int f30974P = 20;

    /* renamed from: Q */
    public static final int f30975Q = 3;

    /* renamed from: A */
    public String f30976A;

    /* renamed from: B */
    public int f30977B;

    /* renamed from: C */
    public int f30978C;

    /* renamed from: E */
    public LiveData<List<ContactPersonInfo>> f30980E;

    /* renamed from: c */
    public SwipeListView f30981c;

    /* renamed from: d */
    public Button f30982d;

    /* renamed from: e */
    public View f30983e;

    /* renamed from: f */
    public String f30984f;

    /* renamed from: g */
    public EMGroup f30985g;

    /* renamed from: h */
    public TextView f30986h;

    /* renamed from: i */
    public Button f30987i;

    /* renamed from: j */
    public View f30988j;

    /* renamed from: k */
    public ArrayList<ContactPersonInfo> f30989k;

    /* renamed from: l */
    public ArrayList<ContactPersonInfo> f30990l;

    /* renamed from: n */
    public C35189c f30992n;

    /* renamed from: o */
    public ConversationGroupHeader f30993o;

    /* renamed from: p */
    public ConversationInfoFooter f30994p;

    /* renamed from: q */
    public C9885f3 f30995q;

    /* renamed from: v */
    public C24183b f31000v;

    /* renamed from: x */
    public ChatCourseInfo f31002x;

    /* renamed from: y */
    public boolean f31003y;

    /* renamed from: z */
    public List<Course> f31004z;

    /* renamed from: m */
    public List<UserFlower> f30991m = null;

    /* renamed from: r */
    public boolean f30996r = false;

    /* renamed from: s */
    public boolean f30997s = false;

    /* renamed from: t */
    public int f30998t = 5;

    /* renamed from: u */
    public ExecutorService f30999u = Executors.newSingleThreadExecutor();

    /* renamed from: w */
    public Handler f31001w = new Handler();

    /* renamed from: D */
    public int f30979D = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$a */
    public class DialogInterfaceOnClickListenerC9215a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f31005a;

        public DialogInterfaceOnClickListenerC9215a(final CustomerDialog val$cd) {
            this.f31005a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f31005a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$a0 */
    public class C9216a0 implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f31007a;

        /* renamed from: b */
        public final /* synthetic */ boolean f31008b;

        public C9216a0(final ContactPersonInfo val$member, final boolean val$add) {
            this.f31007a = val$member;
            this.f31008b = val$add;
        }

        /* renamed from: a */
        public Boolean m35890a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f31007a.getUid());
                if (this.f31008b) {
                    EMClient.getInstance().groupManager().muteGroupMembers(ConversationGroupDetailActivity.this.f30984f, arrayList, 31104000000L);
                } else {
                    EMClient.getInstance().groupManager().unMuteGroupMembers(ConversationGroupDetailActivity.this.f30984f, arrayList);
                }
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                Boolean bool2 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM35890a = m35890a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM35890a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$b */
    public class DialogInterfaceOnClickListenerC9217b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f31010a;

        public DialogInterfaceOnClickListenerC9217b(final ContactPersonInfo val$member) {
            this.f31010a = val$member;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationGroupDetailActivity.this.m35827R5(this.f31010a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$b0 */
    public class C9218b0 implements InterfaceC40499d<Boolean> {
        public C9218b0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            ConversationGroupDetailActivity.this.f30983e.setVisibility(8);
            if (!aBoolean.booleanValue()) {
                C6518a.m23606k(ConversationGroupDetailActivity.this, "操作失败！").m23623s();
            } else {
                ConversationGroupDetailActivity.this.m35888u6(false);
                ConversationGroupDetailActivity.this.setResult(1, null);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ConversationGroupDetailActivity.this.f30983e.setVisibility(8);
            C6518a.m23606k(ConversationGroupDetailActivity.this, "操作失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$c */
    public class DialogInterfaceOnClickListenerC9219c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f31013a;

        public DialogInterfaceOnClickListenerC9219c(final CustomerDialog val$cd) {
            this.f31013a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f31013a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$c0 */
    public class C9220c0 implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f31015a;

        /* renamed from: b */
        public final /* synthetic */ boolean f31016b;

        public C9220c0(final ContactPersonInfo val$member, final boolean val$add) {
            this.f31015a = val$member;
            this.f31016b = val$add;
        }

        /* renamed from: a */
        public Boolean m35892a() {
            String str;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (ConversationGroupDetailActivity.this.f31003y) {
                    HashMap map = new HashMap();
                    map.put("chatId", ConversationGroupDetailActivity.this.f30984f + "");
                    String puid = this.f31015a.getPuid();
                    map.put("userIds", puid);
                    map.put("opUser", AccountManager.m97946E().m97969F().getPuid());
                    if (this.f31016b) {
                        str = "1";
                    } else {
                        str = "3";
                    }
                    map.put("role", str);
                    map.put("enc", C33964j.m137169c(ConversationGroupDetailActivity.this.f30984f + puid + str + "uhZxJkJmck"));
                    C39533e0<String> c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://cv-p.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168580i(map).execute();
                    if (c39533e0Execute != null && c39533e0Execute.m160413a() != null) {
                        try {
                            if (new JSONObject(c39533e0Execute.m160413a()).optInt("result", 0) == 1) {
                                if (this.f31016b) {
                                    EMClient.getInstance().groupManager().addGroupAdmin(ConversationGroupDetailActivity.this.f30984f, this.f31015a.getUid());
                                    if (this.f31015a.getMute() == 1) {
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(this.f31015a.getUid());
                                        EMClient.getInstance().groupManager().unMuteGroupMembers(ConversationGroupDetailActivity.this.f30984f, arrayList);
                                    }
                                } else {
                                    EMClient.getInstance().groupManager().removeGroupAdmin(ConversationGroupDetailActivity.this.f30984f, this.f31015a.getUid());
                                }
                                ConversationGroupDetailActivity conversationGroupDetailActivity = ConversationGroupDetailActivity.this;
                                conversationGroupDetailActivity.f30985g = C8717g0.m33300o0(conversationGroupDetailActivity.f30984f);
                                C8717g0.m33259Y(ConversationGroupDetailActivity.this.f30985g);
                            } else {
                                Boolean bool = Boolean.FALSE;
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return bool;
                            }
                        } catch (JSONException unused) {
                            Boolean bool2 = Boolean.FALSE;
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return bool2;
                        }
                    } else {
                        Boolean bool3 = Boolean.FALSE;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return bool3;
                    }
                } else {
                    if (this.f31016b) {
                        EMClient.getInstance().groupManager().addGroupAdmin(ConversationGroupDetailActivity.this.f30984f, this.f31015a.getUid());
                        if (this.f31015a.getMute() == 1) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(this.f31015a.getUid());
                            EMClient.getInstance().groupManager().unMuteGroupMembers(ConversationGroupDetailActivity.this.f30984f, arrayList2);
                        }
                    } else {
                        EMClient.getInstance().groupManager().removeGroupAdmin(ConversationGroupDetailActivity.this.f30984f, this.f31015a.getUid());
                    }
                    ConversationGroupDetailActivity conversationGroupDetailActivity2 = ConversationGroupDetailActivity.this;
                    conversationGroupDetailActivity2.f30985g = C8717g0.m33300o0(conversationGroupDetailActivity2.f30984f);
                    C8717g0.m33259Y(ConversationGroupDetailActivity.this.f30985g);
                }
                Boolean bool4 = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool4;
            } catch (HyphenateException e11) {
                e = e11;
                e.printStackTrace();
                Boolean bool5 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool5;
            } catch (IOException e12) {
                e = e12;
                e.printStackTrace();
                Boolean bool52 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool52;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM35892a = m35892a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM35892a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$d */
    public class DialogInterfaceOnClickListenerC9221d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f31018a;

        public DialogInterfaceOnClickListenerC9221d(final ContactPersonInfo val$member) {
            this.f31018a = val$member;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationGroupDetailActivity.this.m35859K5(this.f31018a, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$d0 */
    public class C9222d0 implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ boolean f31020a;

        /* renamed from: b */
        public final /* synthetic */ EMGroup f31021b;

        public C9222d0(final boolean val$dismiss, final EMGroup val$groupInfo) {
            this.f31020a = val$dismiss;
            this.f31021b = val$groupInfo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            ConversationGroupDetailActivity.this.f30983e.setVisibility(8);
            if (!aBoolean.booleanValue()) {
                C6518a.m23606k(ConversationGroupDetailActivity.this, "操作失败！").m23623s();
                return;
            }
            if (this.f31020a) {
                C6518a.m23606k(ConversationGroupDetailActivity.this, "解散成功").m23623s();
            } else {
                C6518a.m23606k(ConversationGroupDetailActivity.this, "退出成功").m23623s();
            }
            ConversationGroupDetailActivity.this.m35882o6(this.f31021b);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            ConversationGroupDetailActivity.this.f30983e.setVisibility(8);
            C6518a.m23606k(ConversationGroupDetailActivity.this, "操作失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$e */
    public class C9223e implements InterfaceC40499d<ArrayList<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ List f31023a;

        public C9223e(final List val$list_uid_not_exist) {
            this.f31023a = val$list_uid_not_exist;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<ContactPersonInfo> contactPersonInfos) {
            if (C26119y.m106919e0(ConversationGroupDetailActivity.this)) {
                return;
            }
            ConversationGroupDetailActivity.this.f30990l.clear();
            if (contactPersonInfos != null) {
                ConversationGroupDetailActivity.this.f30990l.addAll(contactPersonInfos);
            }
            if (!this.f31023a.isEmpty()) {
                ConversationGroupDetailActivity.this.m35842m6(this.f31023a);
            }
            ConversationGroupDetailActivity.this.m35851w6();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$e0 */
    public class C9224e0 implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ boolean f31025a;

        /* renamed from: b */
        public final /* synthetic */ EMGroup f31026b;

        public C9224e0(final boolean val$dismiss, final EMGroup val$groupInfo) {
            this.f31025a = val$dismiss;
            this.f31026b = val$groupInfo;
        }

        /* renamed from: a */
        public Boolean m35895a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
            } catch (HyphenateException | IOException e11) {
                e11.printStackTrace();
            }
            if (this.f31025a) {
                EMClient.getInstance().groupManager().destroyGroup(this.f31026b.getGroupId());
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(AccountManager.m97946E().m97969F().getPuid());
            C39533e0<TData<String>> c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168576g(ConversationGroupDetailActivity.this.f30984f, arrayList.toString()).execute();
            if (c39533e0Execute != null && c39533e0Execute.m160413a() != null && c39533e0Execute.m160413a().getResult() == 1) {
                Boolean bool2 = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
            Boolean bool3 = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool3;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM35895a = m35895a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM35895a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$f */
    public class C9225f implements InterfaceC40498c<ArrayList<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ List f31028a;

        /* renamed from: b */
        public final /* synthetic */ boolean f31029b;

        /* renamed from: c */
        public final /* synthetic */ List f31030c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$f$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ArrayList val$arrayList;

            public a(final ArrayList val$arrayList) {
                this.val$arrayList = val$arrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C26119y.m106919e0(ConversationGroupDetailActivity.this)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (!this.val$arrayList.isEmpty() && ConversationGroupDetailActivity.this.f30990l.size() < this.val$arrayList.size()) {
                    ConversationGroupDetailActivity.this.f30990l.clear();
                    ConversationGroupDetailActivity.this.f30990l.addAll(this.val$arrayList);
                    if (ConversationGroupDetailActivity.this.f30990l.size() <= ConversationGroupDetailActivity.this.f30998t) {
                        ConversationGroupDetailActivity.this.m35851w6();
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9225f(final List val$list_uid, final boolean val$reLoadMemberFromWeb, final List val$list_uid_not_exist) {
            this.f31028a = val$list_uid;
            this.f31029b = val$reLoadMemberFromWeb;
            this.f31030c = val$list_uid_not_exist;
        }

        /* renamed from: a */
        public ArrayList<ContactPersonInfo> m35896a() {
            ContactPersonInfo contactPersonInfoM139874Q;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<ContactPersonInfo> arrayList = new ArrayList<>();
            if (ConversationGroupDetailActivity.this.f30985g != null) {
                List list = this.f31028a;
                if (list == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
                if (list.size() <= 1) {
                    ConversationGroupDetailActivity.this.f30997s = false;
                }
                String owner = ConversationGroupDetailActivity.this.f30985g.getOwner();
                boolean z11 = false;
                int i11 = 0;
                for (String str : this.f31028a) {
                    try {
                        contactPersonInfoM139874Q = ConversationGroupDetailActivity.this.f30992n.m139874Q(str);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        contactPersonInfoM139874Q = null;
                    }
                    if (contactPersonInfoM139874Q != null) {
                        if (C8717g0.m33269d1(ConversationGroupDetailActivity.this.f30985g, str)) {
                            contactPersonInfoM139874Q.setMute(1);
                        } else {
                            contactPersonInfoM139874Q.setMute(0);
                        }
                        if (str.equals(owner)) {
                            contactPersonInfoM139874Q.setManager(5);
                        } else if (C8717g0.m33261Z0(ConversationGroupDetailActivity.this.f30985g, str)) {
                            contactPersonInfoM139874Q.setManager(1);
                        } else {
                            contactPersonInfoM139874Q.setManager(0);
                        }
                        if (!z11 && contactPersonInfoM139874Q.isSmartService()) {
                            z11 = true;
                        }
                        arrayList.add(contactPersonInfoM139874Q);
                        if (this.f31029b) {
                            this.f31030c.add(str);
                        }
                    } else {
                        arrayList.add(ConversationGroupDetailActivity.this.m35826O5(str));
                        this.f31030c.add(str);
                    }
                    i11++;
                    if (i11 % 5 == 0) {
                        ConversationGroupDetailActivity.this.runOnUiThread(new a(new ArrayList(arrayList)));
                    }
                }
                if (z11) {
                    C8768q1.m33722A2(arrayList);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ArrayList<ContactPersonInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<ContactPersonInfo> arrayListM35896a = m35896a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM35896a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$f0 */
    public class C9226f0 implements InterfaceC40498c<Void> {
        public C9226f0() {
        }

        /* renamed from: a */
        public Void m35897a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C8717g0.m33259Y(C8717g0.m33300o0(ConversationGroupDetailActivity.this.f30984f));
            } catch (HyphenateException e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM35897a = m35897a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM35897a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$g */
    public class C9227g implements Observer<C32518b<CodeData<SettingPermissionSuBean>>> {
        public C9227g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CodeData<SettingPermissionSuBean>> codeDataApiResponse) {
            CodeData<SettingPermissionSuBean> codeData;
            if (codeDataApiResponse.m132376g() && (codeData = codeDataApiResponse.f125855c) != null && codeData.getCode() == 200 && codeData.getData() != null) {
                SettingPermissionSuBean data = codeData.getData();
                ConversationGroupDetailActivity.this.f30979D = data.getEas();
                C6335d.m22919d().m23008u().mo22909i(ConversationGroupDetailActivity.f30964F, "settingPermissionSu eas = " + ConversationGroupDetailActivity.this.f30979D + " ; eat= " + data.getEat());
                ConversationGroupHeader conversationGroupHeader = ConversationGroupDetailActivity.this.f30993o;
                if (conversationGroupHeader != null) {
                    conversationGroupHeader.setEas(data.getEas());
                }
                ConversationGroupDetailActivity.this.f30995q.m37978i(data.getEat(), data.getEas());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$g0 */
    public class ViewOnClickListenerC9228g0 implements View.OnClickListener {
        public ViewOnClickListenerC9228g0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationGroupDetailActivity.this.f30981c.smoothScrollToPosition(0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$h */
    public class RunnableC9229h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9229h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ConversationGroupDetailActivity.this.f30981c.getFirstVisiblePosition() > 0) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (ConversationGroupDetailActivity.this.f30981c.getChildAt(0).getTop() > 0) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            ConversationGroupDetailActivity.this.f30981c.m107074y();
            if (ConversationGroupDetailActivity.this.f30977B == 0) {
                ConversationGroupDetailActivity.this.m35872g6();
            } else {
                ConversationGroupDetailActivity.this.f30994p.f33936i.setVisibility(0);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$h0 */
    public class C9230h0 implements InterfaceC40499d<Void> {
        public C9230h0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            ConversationGroupDetailActivity conversationGroupDetailActivity = ConversationGroupDetailActivity.this;
            conversationGroupDetailActivity.f30996r = TextUtils.equals(conversationGroupDetailActivity.f30985g.getOwner(), AccountManager.m97946E().m97969F().getUid());
            ConversationGroupDetailActivity conversationGroupDetailActivity2 = ConversationGroupDetailActivity.this;
            conversationGroupDetailActivity2.f30993o.setGroupData(conversationGroupDetailActivity2.f30985g);
            ConversationGroupDetailActivity conversationGroupDetailActivity3 = ConversationGroupDetailActivity.this;
            conversationGroupDetailActivity3.f30994p.setGroupData(conversationGroupDetailActivity3.f30985g);
            ConversationGroupDetailActivity.this.m35888u6(false);
            ConversationGroupDetailActivity.this.setResult(1);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$i */
    public class ViewOnApplyWindowInsetsListenerC9231i implements View.OnApplyWindowInsetsListener {
        public ViewOnApplyWindowInsetsListenerC9231i() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsets onApplyWindowInsets(@NonNull View view, @NonNull WindowInsets insets) {
            ConversationGroupHeader conversationGroupHeader = ConversationGroupDetailActivity.this.f30993o;
            int measuredHeight = conversationGroupHeader == null ? 0 : conversationGroupHeader.getMeasuredHeight();
            View view2 = ConversationGroupDetailActivity.this.f30988j;
            int measuredHeight2 = view2 == null ? 0 : view2.getMeasuredHeight();
            int count = ConversationGroupDetailActivity.this.f30995q.getCount() * ((int) C6514d.m23592a(ConversationGroupDetailActivity.this.getApplicationContext(), 65.0f));
            int systemWindowInsetTop = insets.getSystemWindowInsetTop();
            int systemWindowInsetBottom = insets.getSystemWindowInsetBottom();
            int i11 = measuredHeight + measuredHeight2 + count + systemWindowInsetTop + systemWindowInsetBottom;
            ConversationGroupDetailActivity conversationGroupDetailActivity = ConversationGroupDetailActivity.this;
            conversationGroupDetailActivity.f30994p.f33936i.setVisibility(i11 <= conversationGroupDetailActivity.f30978C ? 8 : 0);
            C6335d.m22919d().m23008u().mo22909i(ConversationGroupDetailActivity.f30964F, " isLoadFooterVisible " + i11 + " ---  screenHeight== " + ConversationGroupDetailActivity.this.f30978C + " --- " + measuredHeight + " --- " + measuredHeight2 + " --- " + count + " --- " + systemWindowInsetTop + " --- " + systemWindowInsetBottom);
            return insets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$i0 */
    public class C9232i0 implements InterfaceC40498c<Void> {
        public C9232i0() {
        }

        /* renamed from: a */
        public Void m35900a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ConversationGroupDetailActivity conversationGroupDetailActivity = ConversationGroupDetailActivity.this;
                conversationGroupDetailActivity.f30985g = C8717g0.m33300o0(conversationGroupDetailActivity.f30984f);
                C8717g0.m33259Y(ConversationGroupDetailActivity.this.f30985g);
            } catch (HyphenateException e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM35900a = m35900a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM35900a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$j */
    public class DialogInterfaceOnClickListenerC9233j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f31038a;

        /* renamed from: b */
        public final /* synthetic */ boolean f31039b;

        public DialogInterfaceOnClickListenerC9233j(final EMGroup val$groupInfo, final boolean val$dismiss) {
            this.f31038a = val$groupInfo;
            this.f31039b = val$dismiss;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationGroupDetailActivity.this.m35829X5(this.f31038a, this.f31039b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$j0 */
    public class C9234j0 implements Observer<List<ContactPersonInfo>> {
        public C9234j0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ContactPersonInfo> contactPersonInfos) {
            if (contactPersonInfos == null || contactPersonInfos.isEmpty()) {
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(ConversationGroupDetailActivity.f30964F, "loadUsersFromWeb onChanged = " + contactPersonInfos.size());
            ConversationGroupDetailActivity.this.m35888u6(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$k */
    public class C9235k implements C9885f3.i {
        public C9235k() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: a */
        public void mo34783a(ContactPersonInfo delMember) {
            ConversationGroupDetailActivity.this.f30981c.m107220N();
            if (delMember == null) {
                return;
            }
            ConversationGroupDetailActivity.this.m35846s6(delMember);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: b */
        public void mo34784b(ContactPersonInfo member) {
            ConversationGroupDetailActivity.this.m35825L5(member.getUid(), true);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: c */
        public void mo34785c(ContactPersonInfo member) {
            ConversationGroupDetailActivity.this.m35825L5(member.getUid(), false);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: d */
        public void mo34786d(ContactPersonInfo member) {
            ConversationGroupDetailActivity.this.f30981c.m107220N();
            if (member == null) {
                return;
            }
            ConversationGroupDetailActivity.this.m35871d6(member, true);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: e */
        public void mo34787e(ContactPersonInfo member) {
            ConversationGroupDetailActivity.this.f30981c.m107220N();
            if (member == null) {
                return;
            }
            ConversationGroupDetailActivity.this.m35859K5(member, false);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: f */
        public void mo34788f(ContactPersonInfo member) {
            ConversationGroupDetailActivity.this.f30981c.m107220N();
            if (member == null) {
                return;
            }
            ConversationGroupDetailActivity.this.m35871d6(member, false);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: g */
        public void mo34789g(ContactPersonInfo member) {
            ConversationGroupDetailActivity.this.f30981c.m107220N();
            if (member == null) {
                return;
            }
            ConversationGroupDetailActivity.this.m35885r6(member);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$k0 */
    public class C9236k0 implements Observer<C32518b<String>> {
        public C9236k0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> response) {
            if (!response.m132375f() && response.m132376g()) {
                String str = response.f125855c;
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        boolean z11 = true;
                        if (jSONObject.optInt("result") == 1) {
                            int iOptInt = jSONObject.optInt("switch");
                            ConversationInfoFooter conversationInfoFooter = ConversationGroupDetailActivity.this.f30994p;
                            if (conversationInfoFooter != null) {
                                if (iOptInt != 1) {
                                    z11 = false;
                                }
                                conversationInfoFooter.m38606d(z11);
                            }
                        }
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$l */
    public class DialogInterfaceOnClickListenerC9237l implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f31044a;

        /* renamed from: b */
        public final /* synthetic */ boolean f31045b;

        public DialogInterfaceOnClickListenerC9237l(final EMGroup val$groupInfo, final boolean val$dismiss) {
            this.f31044a = val$groupInfo;
            this.f31045b = val$dismiss;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationGroupDetailActivity.this.m35865V5(this.f31044a, this.f31045b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$l0 */
    public class ViewOnClickListenerC9238l0 implements View.OnClickListener {
        public ViewOnClickListenerC9238l0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationGroupDetailActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$m */
    public class C9239m implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f31048a;

        public C9239m(final EMGroup val$groupInfo) {
            this.f31048a = val$groupInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> response) {
            String str = "解散失败";
            if (response.m132376g()) {
                ConversationGroupDetailActivity.this.f30983e.setVisibility(8);
                String str2 = response.f125855c;
                if (TextUtils.isEmpty(str2)) {
                    C6518a.m23606k(ConversationGroupDetailActivity.this, "解散失败").m23623s();
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    if (jSONObject.optInt("result") == 1) {
                        ConversationGroupDetailActivity.this.m35864T5(this.f31048a);
                    } else {
                        String strOptString = jSONObject.optString("errorMsg");
                        if (!TextUtils.isEmpty(strOptString)) {
                            str = strOptString;
                        }
                        C6518a.m23606k(ConversationGroupDetailActivity.this, str).m23623s();
                    }
                    return;
                } catch (JSONException e11) {
                    e11.printStackTrace();
                    return;
                }
            }
            if (response.m132373d()) {
                ConversationGroupDetailActivity.this.f30983e.setVisibility(8);
                C6518a.m23606k(ConversationGroupDetailActivity.this, "解散失败").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$m0 */
    public class C9240m0 implements InterfaceC40499d<Void> {
        public C9240m0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            ConversationGroupDetailActivity.this.m35888u6(false);
            ConversationGroupDetailActivity.this.m35884q6();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$n */
    public class C9241n implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f31051a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$n$a */
        public class a extends C2815a<List<Course>> {
            public a() {
            }
        }

        public C9241n(final EMGroup val$groupInfo) {
            this.f31051a = val$groupInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> response) {
            String strM35867Y5 = "退出失败";
            if (response.m132376g()) {
                ConversationGroupDetailActivity.this.f30983e.setVisibility(8);
                String str = response.f125855c;
                if (TextUtils.isEmpty(str)) {
                    C6518a.m23606k(ConversationGroupDetailActivity.this, "退出失败").m23623s();
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.optInt("result") == 1) {
                        ConversationGroupDetailActivity.this.m35866W5(this.f31051a);
                        return;
                    }
                    String strOptString = jSONObject.optString("canNotExitCourses");
                    if (!TextUtils.isEmpty(strOptString)) {
                        strM35867Y5 = ConversationGroupDetailActivity.this.m35867Y5((List) C0133a.m638c(strOptString, new a().m2969g()));
                    } else {
                        String strOptString2 = jSONObject.optString("msg");
                        if (!TextUtils.isEmpty(strOptString2)) {
                            strM35867Y5 = strOptString2;
                        }
                    }
                    if (!TextUtils.isEmpty(strM35867Y5)) {
                        C6518a.m23606k(ConversationGroupDetailActivity.this, strM35867Y5).m23623s();
                        return;
                    }
                    return;
                } catch (JSONException e11) {
                    e11.printStackTrace();
                    return;
                }
            }
            if (response.m132373d()) {
                ConversationGroupDetailActivity.this.f30983e.setVisibility(8);
                C6518a.m23606k(ConversationGroupDetailActivity.this, "退出失败").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$n0 */
    public class C9242n0 implements InterfaceC40498c<Void> {
        public C9242n0() {
        }

        /* renamed from: a */
        public Void m35906a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C8717g0.m33303p0(ConversationGroupDetailActivity.this.f30984f, true);
                C8717g0.m33307r0(ConversationGroupDetailActivity.this.f30984f);
            } catch (HyphenateException e11) {
                C6335d.m22919d().m23008u().mo22907e(ConversationGroupDetailActivity.f30964F, "loadGroupInfo error:" + e11.getMessage());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM35906a = m35906a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM35906a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$o */
    public class C9243o implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f31055a;

        public C9243o(final EMGroup val$groupInfo) {
            this.f31055a = val$groupInfo;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6518a.m23606k(ConversationGroupDetailActivity.this, "退出失败").m23623s();
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            if (aBoolean.booleanValue()) {
                C6518a.m23606k(ConversationGroupDetailActivity.this, "退出成功").m23623s();
                ConversationGroupDetailActivity.this.m35882o6(this.f31055a);
            } else {
                C6518a.m23606k(ConversationGroupDetailActivity.this, "退出失败").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$o0 */
    public class ViewOnClickListenerC9244o0 implements View.OnClickListener {
        public ViewOnClickListenerC9244o0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationGroupDetailActivity.this.m35887t6();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$p */
    public class C9245p implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f31058a;

        public C9245p(final EMGroup val$groupInfo) {
            this.f31058a = val$groupInfo;
        }

        /* renamed from: a */
        public Boolean m35908a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(AccountManager.m97946E().m97969F().getPuid());
                C39533e0<TData<String>> c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168576g(this.f31058a.getGroupId(), arrayList.toString()).execute();
                if (c39533e0Execute != null && c39533e0Execute.m160413a() != null && c39533e0Execute.m160413a().getResult() == 1) {
                    Boolean bool = Boolean.TRUE;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return bool;
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            Boolean bool2 = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM35908a = m35908a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM35908a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$p0 */
    public class C9246p0 implements Observer<C32518b<TData<ChatGroupPublicBean>>> {
        public C9246p0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<ChatGroupPublicBean>> apiResponse) {
            if (ConversationGroupDetailActivity.this.isFinishing()) {
                return;
            }
            if (!apiResponse.m132376g()) {
                if (apiResponse.m132373d()) {
                    ConversationGroupDetailActivity.this.m35883p6(null);
                    return;
                }
                return;
            }
            TData<ChatGroupPublicBean> tData = apiResponse.f125855c;
            if (tData == null || tData.getResult() != 1) {
                ConversationGroupDetailActivity.this.m35883p6(null);
            } else {
                ConversationGroupDetailActivity.this.m35883p6(tData.getData());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$q */
    public class C9247q implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f31061a;

        public C9247q(final EMGroup val$groupInfo) {
            this.f31061a = val$groupInfo;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6518a.m23606k(ConversationGroupDetailActivity.this, "解散失败").m23623s();
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            if (aBoolean.booleanValue()) {
                C6518a.m23606k(ConversationGroupDetailActivity.this, "解散成功").m23623s();
                ConversationGroupDetailActivity.this.m35882o6(this.f31061a);
            } else {
                C6518a.m23606k(ConversationGroupDetailActivity.this, "解散失败").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$r */
    public class C9248r implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f31063a;

        public C9248r(final EMGroup val$groupInfo) {
            this.f31063a = val$groupInfo;
        }

        /* renamed from: a */
        public Boolean m35911a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                EMClient.getInstance().groupManager().destroyGroup(this.f31063a.getGroupId());
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                Boolean bool2 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM35911a = m35911a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM35911a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$s */
    public class DialogInterfaceOnClickListenerC9249s implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f31065a;

        public DialogInterfaceOnClickListenerC9249s(final EMGroup val$groupInfo) {
            this.f31065a = val$groupInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationGroupDetailActivity.this.m35828U5(this.f31065a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$t */
    public class C9250t implements InterfaceC40499d<Boolean> {
        public C9250t() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            ConversationGroupDetailActivity.this.f30983e.setVisibility(8);
            if (aBoolean.booleanValue()) {
                ConversationGroupDetailActivity.this.m35888u6(false);
            } else {
                C6518a.m23606k(ConversationGroupDetailActivity.this, "操作失败！").m23623s();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ConversationGroupDetailActivity.this.f30983e.setVisibility(8);
            C6518a.m23606k(ConversationGroupDetailActivity.this, "操作失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$u */
    public class C9251u implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f31068a;

        public C9251u(final String val$delMemberId) {
            this.f31068a = val$delMemberId;
        }

        /* renamed from: a */
        public Boolean m35913a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                EMClient.getInstance().groupManager().removeUserFromGroup(ConversationGroupDetailActivity.this.f30984f, this.f31068a);
                ConversationGroupDetailActivity conversationGroupDetailActivity = ConversationGroupDetailActivity.this;
                conversationGroupDetailActivity.f30985g = C8717g0.m33300o0(conversationGroupDetailActivity.f30984f);
                C8717g0.m33259Y(ConversationGroupDetailActivity.this.f30985g);
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                Boolean bool2 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM35913a = m35913a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM35913a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$v */
    public class C9252v implements AdapterView.OnItemClickListener {
        public C9252v() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parent.getItemAtPosition(position);
            if (contactPersonInfo == null) {
                NBSActionInstrumentation.onItemClickExit();
            } else if (contactPersonInfo.getMemberType() != 0) {
                NBSActionInstrumentation.onItemClickExit();
            } else {
                ConversationGroupDetailActivity.this.m35876j8(contactPersonInfo.getUid());
                NBSActionInstrumentation.onItemClickExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$w */
    public class C9253w implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ String f31071a;

        public C9253w(final String val$groupId) {
            this.f31071a = val$groupId;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0087  */
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            String errorMsg;
            if (!ConversationGroupDetailActivity.this.isFinishing() && apiResponse.m132376g()) {
                TData<String> tData = apiResponse.f125855c;
                if (tData == null) {
                    errorMsg = "操作失败";
                } else {
                    if (tData.getResult() == 1) {
                        ConversationFolderManager.m32731F(C6759c.m24570a()).m32757R(this.f31071a, null);
                        C6335d.m22919d().m23008u().mo22909i(ConversationGroupDetailActivity.f30964F, "deleteConversation dismissGroup");
                        EMClient.getInstance().chatManager().deleteConversation(this.f31071a, true);
                        EventBus.getDefault().post(new C0135b(1, this.f31071a));
                        C8794v2.m34189q(C6759c.m24570a()).m34194n(this.f31071a, null);
                        if (C26119y.m106919e0(ConversationGroupDetailActivity.this)) {
                            return;
                        }
                        ConversationGroupDetailActivity.this.setResult(2);
                        ConversationGroupDetailActivity.this.finish();
                        return;
                    }
                    if (!TextUtils.isEmpty(tData.getErrorMsg())) {
                        errorMsg = tData.getErrorMsg();
                    }
                }
                C6518a.m23606k(C6759c.m24570a(), errorMsg).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$x */
    public class C9254x implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f31073a;

        public C9254x(final ContactPersonInfo val$member) {
            this.f31073a = val$member;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            ConversationGroupDetailActivity.this.f30983e.setVisibility(8);
            if (!aBoolean.booleanValue()) {
                C6518a.m23606k(ConversationGroupDetailActivity.this, "操作失败！").m23623s();
                return;
            }
            Iterator it = ConversationGroupDetailActivity.this.f30990l.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) it.next();
                if (this.f31073a.getUid().equals(contactPersonInfo.getUid())) {
                    ConversationGroupDetailActivity.this.f30990l.remove(contactPersonInfo);
                    break;
                }
            }
            ConversationGroupDetailActivity.this.m35888u6(false);
            ConversationGroupDetailActivity.this.setResult(1, null);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            ConversationGroupDetailActivity.this.f30983e.setVisibility(8);
            C6518a.m23606k(ConversationGroupDetailActivity.this, "操作失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$y */
    public class C9255y implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f31075a;

        public C9255y(final ContactPersonInfo val$member) {
            this.f31075a = val$member;
        }

        /* renamed from: a */
        public Boolean m35916a() {
            C39533e0<TData<String>> c39533e0Execute;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (this.f31075a.getMute() == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f31075a.getUid());
                    EMClient.getInstance().groupManager().unMuteGroupMembers(ConversationGroupDetailActivity.this.f30984f, arrayList);
                }
                ArrayList arrayList2 = new ArrayList();
                ContactPersonInfo contactPersonInfoM139874Q = ConversationGroupDetailActivity.this.f30992n.m139874Q(this.f31075a.getUid());
                if (contactPersonInfoM139874Q != null && !TextUtils.isEmpty(contactPersonInfoM139874Q.getPuid())) {
                    arrayList2.add(contactPersonInfoM139874Q.getPuid());
                    if (ConversationGroupDetailActivity.this.f31003y) {
                        HashMap map = new HashMap();
                        map.put("chatId", ConversationGroupDetailActivity.this.f30984f + "");
                        String puid = contactPersonInfoM139874Q.getPuid();
                        map.put("userIds", puid);
                        map.put("opUser", AccountManager.m97946E().m97969F().getPuid());
                        map.put("enc", C33964j.m137169c(ConversationGroupDetailActivity.this.f30984f + puid + "uhZxJkJmck"));
                        C39533e0<String> c39533e0Execute2 = ((InterfaceC41629a) C32535s.m132434f("https://cv-p.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168553P(map).execute();
                        if (c39533e0Execute2 != null && c39533e0Execute2.m160413a() != null) {
                            try {
                                if (new JSONObject(c39533e0Execute2.m160413a()).optInt("result", 0) == 1) {
                                    c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168583k(ConversationGroupDetailActivity.this.f30984f, arrayList2.toString()).execute();
                                } else {
                                    Boolean bool = Boolean.FALSE;
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return bool;
                                }
                            } catch (JSONException unused) {
                                Boolean bool2 = Boolean.FALSE;
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return bool2;
                            }
                        } else {
                            Boolean bool3 = Boolean.FALSE;
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return bool3;
                        }
                    } else {
                        c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168576g(ConversationGroupDetailActivity.this.f30984f, arrayList2.toString()).execute();
                    }
                    if (c39533e0Execute != null && c39533e0Execute.m160413a() != null && c39533e0Execute.m160413a().getResult() == 1) {
                        ConversationGroupDetailActivity conversationGroupDetailActivity = ConversationGroupDetailActivity.this;
                        conversationGroupDetailActivity.f30985g = C8717g0.m33303p0(conversationGroupDetailActivity.f30984f, true);
                        C8717g0.m33259Y(ConversationGroupDetailActivity.this.f30985g);
                        Boolean bool4 = Boolean.TRUE;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return bool4;
                    }
                }
            } catch (HyphenateException e11) {
                e = e11;
                C6335d.m22919d().m23008u().mo22908e(ConversationGroupDetailActivity.f30964F, "delMember error", e);
                Boolean bool5 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool5;
            } catch (IOException e12) {
                e = e12;
                C6335d.m22919d().m23008u().mo22908e(ConversationGroupDetailActivity.f30964F, "delMember error", e);
                Boolean bool52 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool52;
            }
            Boolean bool522 = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool522;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM35916a = m35916a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM35916a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationGroupDetailActivity$z */
    public class C9256z implements InterfaceC40499d<Boolean> {
        public C9256z() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            ConversationGroupDetailActivity.this.f30983e.setVisibility(8);
            if (!aBoolean.booleanValue()) {
                C6518a.m23606k(ConversationGroupDetailActivity.this, "操作失败！").m23623s();
            } else {
                ConversationGroupDetailActivity.this.m35888u6(false);
                ConversationGroupDetailActivity.this.setResult(1, null);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ConversationGroupDetailActivity.this.f30983e.setVisibility(8);
            C6518a.m23606k(ConversationGroupDetailActivity.this, "操作失败！").m23623s();
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.C9866c2.i
    /* renamed from: L3 */
    public void mo34764L3(String uid) {
        ValidateFriendActivity.m100022q5(this, 3, uid, false);
    }

    /* renamed from: j8 */
    public void m35876j8(String uId) {
        Intent intentM101055b = C24702w.m101055b(this, null, uId);
        intentM101055b.putExtra("extroInfo", m35830Z5());
        intentM101055b.putExtra(C10883e.f36845b, C10883e.f36854f0);
        intentM101055b.putExtra("clazzData", this.f31002x);
        startActivityForResult(intentM101055b, 23);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L5 */
    public void m35825L5(String uid, boolean add) {
        ValidateFriendActivity.m100022q5(this, 65287, uid, !add);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R5 */
    public void m35827R5(final ContactPersonInfo member) {
        this.f30983e.setBackgroundColor(0);
        this.f30983e.setVisibility(0);
        C40496a.m164887c().mo31222a(new C9255y(member)).mo31205b(new C9254x(member));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X5 */
    public void m35829X5(final EMGroup groupInfo, final boolean dismiss) {
        this.f30983e.setVisibility(0);
        C40496a.m164887c().mo31222a(new C9224e0(dismiss, groupInfo)).mo31205b(new C9222d0(dismiss, groupInfo));
    }

    /* renamed from: Z5 */
    private String m35830Z5() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("chatId", this.f30985g.getGroupId());
            jSONObject.put("chatName", C8717g0.m33260Y0(this.f30985g) ? "未命名" : this.f30985g.getGroupName());
            ContactPersonInfo contactPersonInfoM139874Q = this.f30992n.m139874Q(this.f30985g.getOwner());
            if (contactPersonInfoM139874Q != null) {
                jSONObject.put("groupOwner", contactPersonInfoM139874Q.getShowName());
                jSONObject.put("groupOwnerPuid", contactPersonInfoM139874Q.getPuid());
            }
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    /* renamed from: e6 */
    private void m35835e6() {
        this.f30981c = (SwipeListView) findViewById(C8207R.id.lvGroupUser);
        this.f30986h = (TextView) findViewById(C8207R.id.tvTitle);
        this.f30987i = (Button) findViewById(C8207R.id.btnRight);
        this.f30983e = findViewById(C8207R.id.viewLoading);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f30982d = button;
        button.setVisibility(0);
        this.f30982d.setOnClickListener(new ViewOnClickListenerC9238l0());
        this.f30987i.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C25727R.drawable.icon_group_add), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f30987i.setVisibility(8);
        this.f30988j = findViewById(C8207R.id.viewTitleBar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m6 */
    public void m35842m6(List<String> uids) {
        if (uids == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f30964F, "loadUsersFromWeb = " + uids.size());
        LiveData<List<ContactPersonInfo>> liveData = this.f30980E;
        if (liveData != null) {
            liveData.removeObservers(this);
        }
        LiveData<List<ContactPersonInfo>> liveDataM98534o = C24192k.m98527i(this).m98534o(uids);
        this.f30980E = liveDataM98534o;
        liveDataM98534o.observe(this, new C9234j0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s6 */
    public void m35846s6(final ContactPersonInfo member) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.something_delete_resource);
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC9215a(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.comment_delete), new DialogInterfaceOnClickListenerC9217b(member));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w6 */
    public void m35851w6() {
        this.f30989k.clear();
        if (this.f30998t >= this.f30985g.getAdminList().size() + this.f30985g.getMembers().size() + 1) {
            this.f30989k.addAll(this.f30990l);
            this.f30994p.f33935h.setVisibility(8);
            if (this.f30977B == 0) {
                m35872g6();
            } else {
                this.f30994p.f33936i.setVisibility(0);
            }
        } else {
            this.f30994p.f33935h.setVisibility(0);
            this.f30994p.f33936i.setVisibility(8);
            if (this.f30998t < this.f30990l.size()) {
                this.f30989k.addAll(this.f30990l.subList(0, this.f30998t));
            } else {
                this.f30989k.addAll(this.f30990l);
            }
        }
        m35875j6(this.f30989k);
        if (this.f30985g.getAdminList().size() + this.f30985g.getMembers().size() < 5) {
            this.f31001w.postDelayed(new RunnableC9229h(), 50L);
        }
        C9885f3 c9885f3 = this.f30995q;
        if (c9885f3 != null) {
            c9885f3.notifyDataSetChanged();
        }
    }

    @Override // com.chaoxing.mobile.chat.widget.ConversationGroupHeader.InterfaceC10126p
    /* renamed from: A4 */
    public void mo35855A4() {
        Intent intent = new Intent(this, (Class<?>) CreateNewGroupActivity.class);
        intent.putExtra(JoinGroupWithDialogHelper.f46537m, "0");
        intent.putExtra("oneKeyCircle", true);
        intent.putExtra("groupChatId", this.f30985g.getGroupId());
        startActivityForResult(intent, 65288);
    }

    @Override // com.chaoxing.mobile.chat.widget.ConversationInfoFooter.InterfaceC10129c
    /* renamed from: G */
    public void mo35857G(final EMGroup groupInfo, final boolean dismiss) {
        if (this.f31003y) {
            m35880n6(groupInfo, dismiss);
            return;
        }
        String string = getString(C8207R.string.exit_chat_message);
        CustomerDialog customerDialog = new CustomerDialog(this);
        if (dismiss) {
            string = getString(C8207R.string.dismiss_chat_message);
        }
        customerDialog.m24858C(string).m24864I(getString(C8207R.string.comment_cancle), null);
        customerDialog.m24869N(getString(dismiss ? C8207R.string.grouplist_Dismiss : C8207R.string.grouplist_Quit), new DialogInterfaceOnClickListenerC9233j(groupInfo, dismiss));
        customerDialog.show();
        C6778g.m24682d().m24683a(customerDialog);
    }

    @Override // com.chaoxing.mobile.chat.widget.ConversationGroupHeader.InterfaceC10126p
    /* renamed from: I */
    public void mo35858I() {
        Intent intent = new Intent(this, (Class<?>) ConversationGroupManageFragment.class);
        intent.putExtra("imGroupId", this.f30984f);
        intent.putExtra("eas", this.f30979D);
        intent.putExtra("groupType", this.f30977B);
        startFragmentForResult(intent, 26);
    }

    /* renamed from: K5 */
    public final void m35859K5(final ContactPersonInfo member, boolean add) {
        this.f30983e.setBackgroundColor(0);
        this.f30983e.setVisibility(0);
        C40496a.m164887c().mo31222a(new C9220c0(member, add)).mo31205b(new C9218b0());
    }

    @Override // com.chaoxing.mobile.chat.widget.ConversationGroupHeader.InterfaceC10126p
    /* renamed from: L */
    public void mo35860L() {
        Intent intent = new Intent(this, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", "groupChat");
        bundle.putString("sourceIdstr", this.f30985g.getGroupId());
        bundle.putString("sourceContent", m35830Z5());
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.C9866c2.i
    /* renamed from: N */
    public void mo34765N(String delMemberId, int position, int delCount) {
        this.f30983e.setVisibility(0);
        C40496a.m164887c().mo31222a(new C9251u(delMemberId)).mo31205b(new C9250t());
    }

    /* renamed from: P5 */
    public final String m35861P5(List<ContactPersonInfo> personInfos) {
        String strM83445a;
        if (personInfos == null || personInfos.isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this.f30991m) {
            try {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(personInfos);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ContactPersonInfo contactPersonInfo = (ContactPersonInfo) it.next();
                    Iterator<UserFlower> it2 = this.f30991m.iterator();
                    while (it2.hasNext() && !TextUtils.equals(it2.next().getPuid(), contactPersonInfo.getPuid())) {
                    }
                    if (!arrayList.contains(contactPersonInfo.getPuid())) {
                        arrayList.add(contactPersonInfo.getPuid());
                    }
                }
                strM83445a = C21122e.m83445a(arrayList);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strM83445a;
    }

    @Override // com.chaoxing.mobile.chat.widget.ConversationInfoFooter.InterfaceC10129c
    /* renamed from: R */
    public void mo35862R(EMGroup groupInfo) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.dismiss_chat_message).m24864I(getString(C8207R.string.comment_cancle), null).m24867L(C8207R.string.grouplist_Dismiss, new DialogInterfaceOnClickListenerC9249s(groupInfo));
        customerDialog.show();
    }

    @Override // com.chaoxing.mobile.chat.widget.ConversationGroupHeader.InterfaceC10126p
    /* renamed from: S */
    public void mo35863S(EMGroup groupInfo) {
        if (this.f30996r || C8717g0.m33261Z0(groupInfo, AccountManager.m97946E().m97969F().getUid())) {
            Intent intent = new Intent(this, (Class<?>) GroupNameEditActivity.class);
            intent.putExtra("imGroupId", groupInfo.getGroupId());
            intent.putExtra("imGroupName", groupInfo.getGroupName());
            intent.putExtra("classChat", this.f31003y);
            startActivityForResult(intent, 21);
        }
    }

    /* renamed from: V5 */
    public final void m35865V5(EMGroup groupInfo, boolean dismiss) {
        this.f30983e.setVisibility(0);
        if (dismiss) {
            ((InterfaceC41629a) C32535s.m132434f("https://cv-p.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168563Z(this.f30984f).observe(this, new C9239m(groupInfo));
        } else {
            ((InterfaceC41629a) C32535s.m132434f("https://cv-p.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168539B(this.f30984f).observe(this, new C9241n(groupInfo));
        }
    }

    /* renamed from: Y5 */
    public final String m35867Y5(List<Course> courseList) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("你加入的");
        if (courseList == null || courseList.size() == 0) {
            sb2.append(C8717g0.m33260Y0(this.f30985g) ? this.f31002x.getCoursename() : this.f30985g.getGroupName());
        } else {
            int i11 = 0;
            if (courseList.size() > 3) {
                while (i11 < 3) {
                    sb2.append(courseList.get(i11).name);
                    if (i11 < 2) {
                        sb2.append("、");
                    }
                    i11++;
                }
                sb2.append("等");
                sb2.append(courseList.size());
                sb2.append("门");
            } else {
                while (i11 < courseList.size()) {
                    sb2.append(courseList.get(i11).name);
                    if (i11 < courseList.size() - 1) {
                        sb2.append("、");
                    }
                    i11++;
                }
            }
        }
        sb2.append("课程的教师不允许退课。");
        return sb2.toString();
    }

    /* renamed from: a6 */
    public final void m35868a6(String chatID) {
        ((InterfaceC41629a) C32535s.m132434f("https://im.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168560W(chatID).observe(this, new C9246p0());
    }

    /* renamed from: b6 */
    public final void m35869b6(String classid, String courseid) {
        Intent intent = new Intent(this, (Class<?>) ClassTaskActivity.class);
        new Clazz().f23564id = classid;
        intent.putExtra("from", 3);
        Course course = new Course();
        course.f23564id = courseid;
        List<Course> list = this.f31004z;
        intent.putExtra("hasAssociate", list != null && list.size() > 0);
        C12265d.m47318b().m47322e("course", course);
        startActivity(intent);
    }

    /* renamed from: c6 */
    public final void m35870c6(Course course) {
        Intent intent = new Intent(this, (Class<?>) StudentCourseActivity.class);
        Clazz clazz = new Clazz();
        clazz.f23564id = CourseChatActivity.f31746X2.get(course.f23564id);
        clazz.chatid = this.f31002x.getChatid();
        clazz.course = course;
        intent.putExtra("clazz", (Parcelable) clazz);
        startActivity(intent);
    }

    /* renamed from: d6 */
    public final void m35871d6(ContactPersonInfo member, boolean add) {
        this.f30983e.setBackgroundColor(0);
        this.f30983e.setVisibility(0);
        C40496a.m164887c().mo31222a(new C9216a0(member, add)).mo31205b(new C9256z());
    }

    public void initData() {
        ChatCourseInfo chatCourseInfo;
        EMGroup eMGroup = this.f30985g;
        if (eMGroup != null) {
            this.f30996r = eMGroup.getOwner().equals(AccountManager.m97946E().m97969F().getUid());
            if (this.f30993o == null) {
                ConversationGroupHeader conversationGroupHeader = new ConversationGroupHeader(this);
                this.f30993o = conversationGroupHeader;
                this.f30981c.addHeaderView(conversationGroupHeader);
            }
            if (this.f30994p == null) {
                ConversationInfoFooter conversationInfoFooter = new ConversationInfoFooter(this);
                this.f30994p = conversationInfoFooter;
                this.f30981c.addFooterView(conversationInfoFooter);
                this.f30994p.f33935h.setOnClickListener(new ViewOnClickListenerC9244o0());
            }
            this.f30993o.setGroupInfoHeaderListener(this);
            if (this.f31003y && (chatCourseInfo = this.f31002x) != null) {
                this.f30993o.setChatCourseInfo(chatCourseInfo);
            }
            this.f30993o.setGroupData(this.f30985g);
            this.f30994p.setGroupInfoFooterListener(this);
            this.f30994p.setGroupData(this.f30985g);
            if (this.f30977B == 0) {
                this.f30994p.setFootViewVisible(false);
                this.f30993o.setRlNoDisturbingVisibility(false);
            }
            m35888u6(false);
            this.f30987i.setOnClickListener(this);
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.C9866c2.i
    /* renamed from: j2 */
    public void mo34769j2() {
        if (this.f30985g != null) {
            Intent intent = new Intent(this, (Class<?>) AllContactNewFragment2.class);
            Bundle bundle = new Bundle();
            bundle.putBoolean("classChat", this.f31003y);
            bundle.putBoolean("showDeptList", true);
            bundle.putBoolean("showSearchHeader", true);
            bundle.putInt(C10883e.f36847c, C10883e.f36889x);
            bundle.putInt("newTeamDept", 2);
            bundle.putString("from", "addGroupMember");
            bundle.putBoolean("onlyChoicePerson", true);
            bundle.putBoolean("showSelectMessage", true);
            bundle.putInt("chatSign", 2);
            bundle.putString("imGroupId", this.f30985g.getGroupId());
            C38006a.m156581c(this.f30990l);
            intent.putExtras(bundle);
            startFragmentForResult(intent, 22);
            C33140i.m134546m(this).m134553o(this, false);
        }
    }

    @Override // com.chaoxing.mobile.chat.widget.ConversationGroupHeader.InterfaceC10126p
    /* renamed from: n1 */
    public void mo35879n1() {
        if (!this.f31003y) {
            Bundle bundle = new Bundle();
            bundle.putString("chatId", this.f30984f);
            bundle.putBoolean("isOwner", this.f30985g.getOwner().equals(this.f30976A));
            if (this.f30985g.getAdminList() != null) {
                bundle.putBoolean("isAdmin", this.f30985g.getAdminList().contains(this.f30976A));
            }
            C8107h.m31046a(this, ChatHistoryFileFragment.class, bundle);
            return;
        }
        ChatCourseInfo chatCourseInfo = this.f31002x;
        if (chatCourseInfo != null && chatCourseInfo.isTeacher()) {
            List<Course> list = this.f31004z;
            if (list == null || list.size() <= 0) {
                ChatCourseInfo chatCourseInfo2 = this.f31002x;
                m35869b6(chatCourseInfo2.classid, chatCourseInfo2.courseid);
                return;
            } else {
                if (this.f31004z.size() == 1) {
                    m35869b6(CourseChatActivity.f31746X2.get(this.f31004z.get(0).f23564id), this.f31004z.get(0).f23564id);
                    return;
                }
                Intent intent = new Intent(this, (Class<?>) CourseAssociateActivity.class);
                intent.putExtra("fromType", 1);
                intent.putExtra("selectType", 3);
                intent.putExtra("courseInfo", this.f31002x);
                startActivity(intent);
                return;
            }
        }
        List<Course> list2 = this.f31004z;
        if (list2 != null && list2.size() > 0) {
            if (this.f31004z.size() == 1) {
                m35870c6(this.f31004z.get(0));
                return;
            }
            Intent intent2 = new Intent(this, (Class<?>) CourseAssociateActivity.class);
            intent2.putExtra("fromType", 1);
            intent2.putExtra("selectType", 3);
            intent2.putExtra("courseInfo", this.f31002x);
            startActivity(intent2);
            return;
        }
        Intent intent3 = new Intent(this, (Class<?>) StudentCourseActivity.class);
        Clazz clazz = new Clazz();
        ChatCourseInfo chatCourseInfo3 = this.f31002x;
        if (chatCourseInfo3 != null) {
            clazz.f23564id = chatCourseInfo3.getClassid();
            clazz.chatid = this.f31002x.getChatid();
            Course course = new Course();
            ChatCourseInfo chatCourseInfo4 = this.f31002x;
            course.f23564id = chatCourseInfo4.courseid;
            course.name = chatCourseInfo4.getCoursename();
            course.imageurl = this.f31002x.getImageUrl();
            course.isMirror = this.f31002x.getIsMirror();
            course.bbsid = this.f31002x.getBbsid();
            course.teacherfactor = this.f31002x.getTeacherfactor();
            course.role = this.f31002x.getRole();
            clazz.course = course;
        }
        intent3.putExtra("clazz", (Parcelable) clazz);
        startActivity(intent3);
    }

    /* renamed from: n6 */
    public final void m35880n6(EMGroup groupInfo, boolean dismiss) {
        String str;
        CustomerDialog customerDialog = new CustomerDialog(this);
        if (dismiss) {
            str = "解散后，班级群聊将不存在";
        } else {
            ChatCourseInfo chatCourseInfo = this.f31002x;
            str = (chatCourseInfo == null || !chatCourseInfo.isTeacher()) ? "退出后，将删除你所有的学习记录和成绩。确认退出？" : "确认退出班级空间？";
        }
        customerDialog.m24858C(str).m24864I(getString(C8207R.string.comment_cancle), null);
        customerDialog.m24869N(getString(dismiss ? C8207R.string.grouplist_Dismiss : C8207R.string.grouplist_Quit), new DialogInterfaceOnClickListenerC9237l(groupInfo, dismiss));
        customerDialog.show();
    }

    @Override // com.chaoxing.mobile.chat.widget.ConversationGroupHeader.InterfaceC10126p
    /* renamed from: o1 */
    public void mo35881o1() {
        Intent intent = new Intent(this, (Class<?>) SelectNewOwnerActivity.class);
        intent.putExtra("imGroupName", this.f30984f);
        startActivityForResult(intent, 65289);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.f30997s) {
            super.onBackPressed();
        } else {
            this.f30997s = false;
            m35888u6(false);
        }
    }

    @Subscribe
    public void onCourseAssociate(C32560l event) {
        if (!this.f31003y || event == null) {
            return;
        }
        ArrayList<Course> arrayListM132463a = event.m132463a();
        List<Course> list = this.f31004z;
        if (list == null || arrayListM132463a == null) {
            return;
        }
        list.clear();
        this.f31004z.addAll(arrayListM132463a);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f31000v.m98438q();
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    /* renamed from: p6 */
    public final void m35883p6(ChatGroupPublicBean bean) {
        ConversationGroupHeader conversationGroupHeader = this.f30993o;
        if (conversationGroupHeader != null) {
            conversationGroupHeader.setTvGroupPublicContent(bean);
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.C9866c2.i
    /* renamed from: q */
    public void mo34771q() {
        if (this.f30996r) {
            this.f30997s = !this.f30997s;
            m35888u6(false);
        }
    }

    /* renamed from: q6 */
    public final void m35884q6() {
        if (this.f31003y) {
            ChatCourseInfo chatCourseInfo = this.f31002x;
            if (chatCourseInfo == null || C26117w.m106867s(chatCourseInfo.classid)) {
                C6335d.m22919d().m23008u().mo22909i(f30964F, "settingPermissionSu error");
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(f30964F, "settingPermissionSu = " + this.f31002x.classid);
            C32810a.m133397e().m133406j(this.f31002x.classid).observe(this, new C9227g());
        }
    }

    /* renamed from: r6 */
    public final void m35885r6(final ContactPersonInfo member) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        if (this.f31003y) {
            customerDialog.m24858C("确定要把" + member.getShowName() + "设为教师吗");
        } else {
            customerDialog.m24858C(getString(C8207R.string.message_chat_group_add_admin, member.getShowName()));
        }
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC9219c(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC9221d(member));
        customerDialog.show();
    }

    @Override // com.chaoxing.mobile.chat.widget.ConversationGroupHeader.InterfaceC10126p
    /* renamed from: s */
    public void mo35886s() {
        Intent intent = new Intent(this, (Class<?>) SearchImGroupMemberActivity.class);
        intent.putExtra("imGroupId", this.f30984f);
        startActivityForResult(intent, 22);
    }

    /* renamed from: t6 */
    public void m35887t6() {
        this.f30998t += 20;
        m35851w6();
    }

    /* renamed from: u6 */
    public void m35888u6(final boolean reLoadMemberFromWeb) {
        if (this.f30985g == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f30964F, "updateMembers");
        ArrayList arrayList = new ArrayList(this.f30985g.getAdminList());
        arrayList.addAll(this.f30985g.getMembers());
        EMGroup eMGroup = this.f30985g;
        if (eMGroup != null) {
            String owner = eMGroup.getOwner();
            arrayList.remove(owner);
            arrayList.add(0, owner);
        }
        this.f30993o.f33891m.setVisibility(0);
        this.f30993o.f33892n.setText(getString(C8207R.string.pcenter_contents_member) + "(" + arrayList.size() + "人)");
        ArrayList arrayList2 = new ArrayList();
        C40496a.m164887c().m31224b(new C9225f(arrayList, reLoadMemberFromWeb, arrayList2), this.f30999u).mo31205b(new C9223e(arrayList2));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updateConversation(C32558k updateConversationEvent) {
        EMGroup eMGroup;
        if (this.f30993o == null || (eMGroup = this.f30985g) == null || !TextUtils.equals(eMGroup.getGroupId(), updateConversationEvent.f125917a)) {
            return;
        }
        this.f30993o.setIsNoDisturbing(this.f30985g.getGroupId());
    }

    /* renamed from: v6 */
    public final void m35889v6() {
        ((InterfaceC41629a) C32535s.m132434f("https://cv-p.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168571d0(this.f30984f).observe(this, new C9236k0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O5 */
    public ContactPersonInfo m35826O5(String uid) {
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setUid(uid);
        return contactPersonInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U5 */
    public void m35828U5(EMGroup emGroup) {
        ((InterfaceC41629a) C32535s.m132432d("https://learn.chaoxing.com/", true).m160426g(InterfaceC41629a.class)).m168592t(emGroup.getGroupId()).observeForever(new C9253w(emGroup.getGroupId()));
    }

    @Override // com.chaoxing.mobile.chat.widget.ConversationGroupHeader.InterfaceC10126p
    /* renamed from: B4 */
    public void mo35856B4() {
        C6335d.m22919d().mo22935D("onAssociateCourse...");
        Intent intent = new Intent(this, (Class<?>) CourseAssociateActivity.class);
        intent.putExtra("fromType", 1);
        if (this.f31002x == null && this.f30985g != null) {
            ChatCourseInfo chatCourseInfo = new ChatCourseInfo();
            this.f31002x = chatCourseInfo;
            chatCourseInfo.setChatid(this.f30985g.getGroupId());
        }
        intent.putExtra("courseInfo", this.f31002x);
        startActivity(intent);
    }

    /* renamed from: T5 */
    public final void m35864T5(EMGroup groupInfo) {
        C40496a.m164887c().mo31222a(new C9248r(groupInfo)).mo31205b(new C9247q(groupInfo));
    }

    /* renamed from: W5 */
    public final void m35866W5(EMGroup groupInfo) {
        C40496a.m164887c().mo31222a(new C9245p(groupInfo)).mo31205b(new C9243o(groupInfo));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: g6 */
    public final void m35872g6() {
        getWindow().getDecorView().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC9231i());
    }

    @Override // com.chaoxing.mobile.chat.widget.ConversationGroupHeader.InterfaceC10126p
    /* renamed from: h */
    public void mo35873h() {
        mo34769j2();
    }

    /* renamed from: i6 */
    public final void m35874i6(String puids) {
        C33960f.m137127c(puids);
    }

    /* renamed from: k6 */
    public void m35877k6() {
        C40496a.m164887c().m31224b(new C9242n0(), this.f30999u).mo31205b(new C9240m0());
    }

    @Override // com.chaoxing.mobile.chat.widget.ConversationGroupHeader.InterfaceC10126p
    /* renamed from: m1 */
    public void mo35878m1(ChatGroupPublicBean bean) {
        C6335d.m22919d().mo22935D("onGroupPublic.." + bean);
        if (bean != null && !TextUtils.isEmpty(bean.getUrl())) {
            C22799v0.m91521c(this, getString(C8207R.string.pcenter_wechat_group_public), bean.getUrl(), 0);
        } else {
            C6518a.m23606k(this, "数据加载失败，请稍后再试").m23623s();
        }
    }

    /* renamed from: o6 */
    public final void m35882o6(EMGroup groupInfo) {
        C6335d.m22919d().m23008u().mo22909i(f30964F, "deleteConversation onExitGroupSuccess");
        C8717g0.m33263a0(this, groupInfo.getGroupId());
        ConversationFolderManager.m32731F(this).m32757R(groupInfo.getGroupId(), null);
        EventBus.getDefault().post(new C0135b(1, groupInfo.getGroupId()));
        setResult(2);
        C8794v2.m34189q(this).m34194n(groupInfo.getGroupId(), null);
        finish();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 21) {
            if (data != null && this.f30993o != null) {
                EMGroup eMGroupM33298n0 = C8717g0.m33298n0(this.f30984f);
                this.f30985g = eMGroupM33298n0;
                this.f30993o.setGroupData(eMGroupM33298n0);
                setResult(1, data);
                return;
            }
            return;
        }
        if (requestCode == 22) {
            if (resultCode == -1) {
                this.f30985g = C8717g0.m33298n0(this.f30984f);
                initData();
                setResult(1, null);
                return;
            }
            return;
        }
        if (requestCode == 24) {
            if (resultCode == -1) {
                setResult(1, null);
                return;
            }
            return;
        }
        if (requestCode == 65287) {
            if (resultCode == -1) {
                this.f30995q.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 3) {
            this.f30995q.notifyDataSetChanged();
            return;
        }
        if (requestCode == 23) {
            m35888u6(false);
            return;
        }
        if (requestCode == 26) {
            if (resultCode == -1) {
                EMGroup eMGroupM33298n02 = C8717g0.m33298n0(this.f30984f);
                this.f30985g = eMGroupM33298n02;
                this.f30996r = eMGroupM33298n02.getOwner().equals(AccountManager.m97946E().m97969F().getUid());
                this.f30993o.setGroupData(this.f30985g);
                this.f30994p.setGroupData(this.f30985g);
                m35888u6(false);
                setResult(1);
                return;
            }
            return;
        }
        if (requestCode == 65288) {
            if (resultCode == -1) {
                ConversationGroupHeader conversationGroupHeader = this.f30993o;
                if (conversationGroupHeader != null) {
                    conversationGroupHeader.m38594x();
                }
                C40496a.m164887c().mo31222a(new C9226f0()).execute();
                return;
            }
            return;
        }
        if (requestCode == 65289 && resultCode == -1) {
            C40496a.m164887c().mo31222a(new C9232i0()).mo31205b(new C9230h0());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f30987i) {
            mo34769j2();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_conversation_detail);
        this.f30992n = C35189c.m139842N(this);
        m35835e6();
        this.f30978C = getResources().getDisplayMetrics().heightPixels;
        this.f31000v = new C24183b(this);
        this.f30991m = new ArrayList();
        this.f30986h.setText(getString(C8207R.string.pcenter_wechat_GroupChatInfo));
        this.f30989k = new ArrayList<>();
        this.f30990l = new ArrayList<>();
        String stringExtra = getIntent().getStringExtra("imGroupName");
        this.f30984f = stringExtra;
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f30985g = C8717g0.m33298n0(this.f30984f);
        }
        if (this.f30985g == null) {
            C6518a.m23606k(this, "获取群聊详情失败!").m23623s();
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        this.f31002x = (ChatCourseInfo) getIntent().getParcelableExtra("courseInfo");
        this.f31004z = getIntent().getParcelableArrayListExtra("courseList");
        this.f30977B = getIntent().getIntExtra("groupType", 1);
        C12265d.m47318b().m47321d("clazzIdMap");
        GroupAuth groupAuth = new GroupAuth();
        this.f30976A = AccountManager.m97946E().m97969F().getUid();
        boolean zM33757l1 = C8768q1.m33757l1(this.f30985g);
        this.f31003y = zM33757l1;
        if (zM33757l1) {
            this.f30986h.setText(getString(C8207R.string.pcenter_wechat_classes_info));
        }
        boolean zM33775t1 = C8768q1.m33775t1(this.f30985g);
        if (this.f30985g.getOwner().equals(this.f30976A) || C8717g0.m33261Z0(this.f30985g, this.f30976A)) {
            groupAuth.setShowSignbanSet(1);
            if (!zM33775t1) {
                groupAuth.setDelMem(1);
            }
            if (this.f30985g.getOwner().equals(this.f30976A) && !zM33775t1) {
                groupAuth.setAddManager(1);
            }
            if (this.f30977B == 0) {
                groupAuth.setAddManager(1);
            }
            this.f30981c.m107217F(SwipeListView.f100641V0);
        }
        C9885f3 c9885f3 = new C9885f3(this, this.f30989k, groupAuth, this.f30991m, this.f31003y);
        this.f30995q = c9885f3;
        c9885f3.m37979j(this.f31000v);
        this.f30995q.m37981l(new C9235k());
        initData();
        if (this.f31003y && !TextUtils.equals(this.f30985g.getOwner(), this.f30976A)) {
            m35889v6();
        }
        m35877k6();
        this.f30981c.setAdapter((BaseAdapter) this.f30995q);
        this.f30981c.m107073x(false);
        this.f30981c.setOnItemClickListener(new C9252v());
        this.f30983e.setBackgroundColor(0);
        this.f30988j.setOnClickListener(new ViewOnClickListenerC9228g0());
        EventBus.getDefault().register(this);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        C9885f3 c9885f3 = this.f30995q;
        if (c9885f3 != null) {
            c9885f3.notifyDataSetChanged();
        }
        m35868a6(this.f30984f);
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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

    /* renamed from: j6 */
    public final void m35875j6(ArrayList<ContactPersonInfo> personInfos) {
    }
}
