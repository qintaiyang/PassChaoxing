package com.chaoxing.mobile.chat.p217ui;

import android.R;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.core.view.GravityCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import bw.C3030c;
import com.alibaba.android.arouter.launcher.C3731a;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.filepicker.FilePickerActivity;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.app.InterfaceC8100a;
import com.chaoxing.library.app.InterfaceC8101b;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseFragment2;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.chat.C8559a;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ChatLiveInfo2;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.InterfaceC8612c;
import com.chaoxing.mobile.chat.PopupItemButton;
import com.chaoxing.mobile.chat.bean.AnswerInfoBean;
import com.chaoxing.mobile.chat.bean.ChatMessageBody;
import com.chaoxing.mobile.chat.bean.ChatMsgReply;
import com.chaoxing.mobile.chat.bean.ExpressionInfo;
import com.chaoxing.mobile.chat.bean.VoiceToTextCacheBean;
import com.chaoxing.mobile.chat.bean.VoiceToTextResult;
import com.chaoxing.mobile.chat.manager.C8700c4;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8775r3;
import com.chaoxing.mobile.chat.manager.C8787u0;
import com.chaoxing.mobile.chat.manager.C8794v2;
import com.chaoxing.mobile.chat.manager.C8799w2;
import com.chaoxing.mobile.chat.manager.C8815z3;
import com.chaoxing.mobile.chat.manager.ChatRecordManager;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.chat.p217ui.C9874d4;
import com.chaoxing.mobile.chat.p217ui.ChatFooterFragment;
import com.chaoxing.mobile.chat.p217ui.ChatRoomFragment;
import com.chaoxing.mobile.chat.util.C10011e;
import com.chaoxing.mobile.chat.util.C10013f;
import com.chaoxing.mobile.chat.util.C10014f0;
import com.chaoxing.mobile.chat.util.C10026l0;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.chat.widget.C10209f;
import com.chaoxing.mobile.chat.widget.C10217h;
import com.chaoxing.mobile.chat.widget.ChatRecordListView;
import com.chaoxing.mobile.chat.widget.VoiceRcdWindow;
import com.chaoxing.mobile.chat.widget.textview.C10245a;
import com.chaoxing.mobile.chat.widget.textview.SelectTextEvent;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardActivity;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.C14130c;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.live.C16622e;
import com.chaoxing.mobile.live.C16651j3;
import com.chaoxing.mobile.live.C16669n1;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.live.LiveException;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.MyClassListFragment;
import com.chaoxing.mobile.note.util.C18585c;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.notify.p239ui.TopicDiscussionActivity;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.rklive.C21727k1;
import com.chaoxing.mobile.util.C22758b;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.ocr.p261ui.camera.CameraActivity;
import com.chaoxing.record.C23912c;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24198n;
import com.chaoxing.study.contacts.InterfaceC24199o;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.manager.C24192k;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.hyphenate.EMCallBack;
import com.hyphenate.EMMessageListener;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.EMChatRoom;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMCursorResult;
import com.hyphenate.chat.EMImageMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMMessageBody;
import com.hyphenate.chat.EMMessagePinInfo;
import com.hyphenate.chat.EMTextMessageBody;
import com.hyphenate.chat.EMVoiceMessageBody;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.util.EMLog;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import com.umeng.analytics.MobclickAgent;
import hk.C33665n;
import ie.C33960f;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import l30.C37316a;
import ne.InterfaceC37924t;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p006a5.C0096f;
import p1063wv.C41243d;
import p1156zg.C41939h;
import p20.C38876c;
import p514df.C32545d0;
import p514df.C32559k0;
import p540e9.C32778a;
import p624he.C33627c;
import p638hy.C33720e;
import p638hy.C33722g;
import p693js.C35189c;
import p716kf.C35305a;
import p740le.C37442g;
import p878q9.C39258a;
import p878q9.C39260c;
import p899qv.C39327a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import p987uf.C40506e;
import r40.InterfaceC39432g;
import re.C39511a;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatRoomFragment extends BaseFragment2 implements InterfaceC9915k3, InterfaceC8612c, ChatFooterFragment.InterfaceC8843n, C8775r3.m {

    /* renamed from: C0 */
    public static final int f29964C0 = 65319;

    /* renamed from: P0 */
    public static final int f29965P0 = 65320;

    /* renamed from: V0 */
    public static final int f29966V0 = 65321;

    /* renamed from: W */
    public static final String f29967W = "ChatRoomFragment";

    /* renamed from: W0 */
    public static final int f29968W0 = 65328;

    /* renamed from: X */
    public static final int f29969X = 65313;

    /* renamed from: X0 */
    public static final int f29970X0 = 65337;

    /* renamed from: Y */
    public static final int f29971Y = 65314;

    /* renamed from: Y0 */
    public static final int f29972Y0 = 65346;

    /* renamed from: Z */
    public static final int f29973Z = 65315;

    /* renamed from: Z0 */
    public static final int f29974Z0 = 65348;

    /* renamed from: a0 */
    public static final int f29975a0 = 65316;

    /* renamed from: a1 */
    public static final int f29976a1 = 65350;

    /* renamed from: b0 */
    public static final int f29977b0 = 65317;

    /* renamed from: b1 */
    public static final int f29978b1 = 65352;

    /* renamed from: c0 */
    public static final int f29979c0 = 65318;

    /* renamed from: c1 */
    public static final int f29980c1 = 65353;

    /* renamed from: d1 */
    public static final int f29981d1 = 65360;

    /* renamed from: e1 */
    public static final int f29982e1 = 65361;

    /* renamed from: f1 */
    public static final int f29983f1 = 65331;

    /* renamed from: g1 */
    public static final int f29984g1 = 65362;

    /* renamed from: h1 */
    public static final int f29985h1 = 65363;

    /* renamed from: i1 */
    public static final int f29986i1 = 65364;

    /* renamed from: j1 */
    public static final int f29987j1 = 65365;

    /* renamed from: k1 */
    public static final int f29988k1 = 65366;

    /* renamed from: l1 */
    public static final int f29989l1 = 360;

    /* renamed from: m1 */
    public static final String f29990m1 = "sp_live_imgroup_id";

    /* renamed from: n1 */
    public static final String f29991n1 = "sp_live_anchor_id";

    /* renamed from: o1 */
    public static final String f29992o1 = "sp_live_chat_id";

    /* renamed from: p1 */
    public static final String f29993p1 = "sp_live_info";

    /* renamed from: q1 */
    public static final String f29994q1 = "sp_live_course_info";

    /* renamed from: r1 */
    public static final String f29995r1 = "voiceToTextShowIfValid";

    /* renamed from: s1 */
    public static final String f29996s1 = "NO_VALID";

    /* renamed from: t1 */
    public static final String f29997t1 = "RESET";

    /* renamed from: A */
    public ChatRecordManager f29998A;

    /* renamed from: C */
    public EMConversation f30000C;

    /* renamed from: D */
    public C10217h f30001D;

    /* renamed from: E */
    public C8787u0 f30002E;

    /* renamed from: F */
    public C8923l1 f30003F;

    /* renamed from: G */
    public C22758b f30004G;

    /* renamed from: H */
    public Clazz f30005H;

    /* renamed from: N */
    public AudioManager f30011N;

    /* renamed from: R */
    public boolean f30015R;

    /* renamed from: i */
    public TextView f30020i;

    /* renamed from: j */
    public ChatRecordListView f30021j;

    /* renamed from: k */
    public View f30022k;

    /* renamed from: l */
    public TextView f30023l;

    /* renamed from: m */
    public TextView f30024m;

    /* renamed from: n */
    public ChatFooterFragment f30025n;

    /* renamed from: o */
    public ViewGroup f30026o;

    /* renamed from: p */
    public C9927n f30027p;

    /* renamed from: q */
    public VoiceRcdWindow f30028q;

    /* renamed from: u */
    public C23912c f30032u;

    /* renamed from: v */
    public C9874d4 f30033v;

    /* renamed from: w */
    public View f30034w;

    /* renamed from: y */
    public String f30036y;

    /* renamed from: z */
    public EMChatRoom f30037z;

    /* renamed from: r */
    public int f30029r = 0;

    /* renamed from: s */
    public int f30030s = 0;

    /* renamed from: t */
    public int f30031t = 0;

    /* renamed from: x */
    public ExecutorService f30035x = Executors.newFixedThreadPool(3);

    /* renamed from: B */
    public List<C8559a> f29999B = new ArrayList();

    /* renamed from: I */
    public long f30006I = -1;

    /* renamed from: J */
    public Handler f30007J = new Handler();

    /* renamed from: K */
    public Handler f30008K = new HandlerC8929n1(this, null);

    /* renamed from: L */
    public Handler f30009L = new HandlerC8918k();

    /* renamed from: M */
    public boolean f30010M = false;

    /* renamed from: O */
    public List<String> f30012O = Collections.synchronizedList(new ArrayList());

    /* renamed from: P */
    public C21592x.a f30013P = new C8948x();

    /* renamed from: Q */
    public C14123t.a f30014Q = new C8950y();

    /* renamed from: S */
    public boolean f30016S = true;

    /* renamed from: T */
    public InterfaceC8926m1 f30017T = new C8916j0();

    /* renamed from: U */
    public EMMessageListener f30018U = new C8919k0();

    /* renamed from: V */
    public InterfaceC8101b f30019V = new C8893b1();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$a */
    public class C8888a implements InterfaceC39432g<Boolean> {
        public C8888a() {
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean aBoolean) throws IllegalStateException, Resources.NotFoundException, NumberFormatException {
            if (aBoolean.booleanValue()) {
                try {
                    ChatRoomFragment.this.f30011N.requestAudioFocus(null, 3, 2);
                    ChatRoomFragment.this.f30032u.m97455l();
                    ChatRoomFragment.this.f30032u.m97454k(null, ChatRoomFragment.this.f30036y, ChatRoomFragment.this.getContext(), 3, 1, 8000, 64);
                    return;
                } catch (Exception e11) {
                    C6335d.m22919d().m23008u().mo22909i("ChatRoomFragment", "onClickRecordVoice..e." + e11);
                    ChatRoomFragment.this.f30028q.setCancelRecord(true);
                    ChatRoomFragment.this.m34881ya();
                    C6518a.m23606k(ChatRoomFragment.this.getContext(), "请检查是否开启录音权限!").m23623s();
                    return;
                }
            }
            C6518a.m23606k(ChatRoomFragment.this.getContext(), ChatRoomFragment.this.getResources().getString(C25727R.string.public_permission_record_audio)).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$a0 */
    public class C8889a0 implements C40279a.h {
        public C8889a0() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, ChatRoomFragment.this.f26984e.getResources().getString(C8207R.string.pupop_window_local_file))) {
                ChatRoomFragment.this.m34851hb();
            } else if (C26117w.m106852d(item, ChatRoomFragment.this.f26984e.getResources().getString(C8207R.string.pc_file))) {
                ChatRoomFragment.this.m34895Na();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$a1 */
    public class RunnableC8890a1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8890a1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatRoomFragment.this.m34914ib();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$b */
    public class C8891b implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30040a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC24110v f30041b;

        public C8891b(final EMMessage val$message, final InterfaceC24110v val$operable) {
            this.f30040a = val$message;
            this.f30041b = val$operable;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            InterfaceC24110v interfaceC24110v;
            C6335d.m22919d().mo22935D("onComplete o");
            if (ChatRoomFragment.this.m34884Ab(this.f30040a) && (interfaceC24110v = this.f30041b) != null) {
                interfaceC24110v.mo30046a();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6335d.m22919d().mo22935D("throwable = " + throwable.toString());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$b0 */
    public class C8892b0 implements Observer<List<Object>> {
        public C8892b0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                for (Object obj : selectedCloudList) {
                    if (obj instanceof CloudDiskFile1) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add((CloudDiskFile1) obj);
                        ChatRoomFragment.this.m34872ub(arrayList);
                    } else if (obj instanceof Resource) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add((Resource) obj);
                        ChatRoomFragment.this.m34808Gb(arrayList2);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$b1 */
    public class C8893b1 implements InterfaceC8101b {
        public C8893b1() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8101b
        /* renamed from: J3 */
        public void mo27068J3(Activity activity, int i11, Bundle bundle) {
            if (i11 != 14720 || bundle == null) {
                return;
            }
            ArrayList<CloudDiskFile1> arrayListM39480g = C10355f0.m39480g(bundle.getString("value"), AccountManager.m97946E().m97969F());
            if ((arrayListM39480g == null ? 0 : arrayListM39480g.size()) > 10) {
                C6518a.m23606k(ChatRoomFragment.this.getContext(), "选择电脑文件数最多为10").m23623s();
            } else if (arrayListM39480g != null) {
                ChatRoomFragment.this.m34872ub(arrayListM39480g);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$c */
    public class C8894c implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ String f30045a;

        /* renamed from: b */
        public final /* synthetic */ EMMessage f30046b;

        public C8894c(final String val$contentStr, final EMMessage val$message) {
            this.f30045a = val$contentStr;
            this.f30046b = val$message;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                List<AtToInfo> listM34155c = ChatRoomFragment.this.f30002E.m34155c(this.f30045a);
                if (listM34155c != null && !listM34155c.isEmpty()) {
                    this.f30046b.setAttribute("atToInfo", new JSONArray(C41243d.m166798a().m107913D(listM34155c)));
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$c0 */
    public class C8895c0 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f30048a;

        public C8895c0(final String val$url) {
            this.f30048a = val$url;
        }

        /* renamed from: a */
        public Void m34933a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C33627c.m135959g(this.f30048a);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM34933a = m34933a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM34933a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$c1 */
    public class C8896c1 implements C9874d4.b {
        public C8896c1() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9874d4.b
        /* renamed from: a */
        public void mo29809a(String imagePath) {
            ChatRoomFragment.this.m34883zb(imagePath);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$d */
    public class ViewOnClickListenerC8897d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30051a;

        public ViewOnClickListenerC8897d(final EMMessage val$emMessage) {
            this.f30051a = val$emMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChatRoomFragment.this.m34871ua(((EMTextMessageBody) this.f30051a.getBody()).getMessage());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$d0 */
    public class DialogInterfaceOnClickListenerC8898d0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC8898d0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$d1 */
    public class C8899d1 implements EMValueCallBack<EMChatRoom> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$d1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C6518a.m23606k(ChatRoomFragment.this.getContext(), "移出成功").m23623s();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$d1$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C6518a.m23606k(ChatRoomFragment.this.getContext(), "移出失败").m23623s();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C8899d1() {
        }

        @Override // com.hyphenate.EMValueCallBack
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(EMChatRoom value) {
            ChatRoomFragment.this.f30007J.post(new a());
        }

        @Override // com.hyphenate.EMValueCallBack
        public void onError(int error, String errorMsg) {
            ChatRoomFragment.this.f30007J.post(new b());
        }

        @Override // com.hyphenate.EMValueCallBack
        public /* synthetic */ void onProgress(int i11, String str) {
            C33722g.m136587a(this, i11, str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$e */
    public class ViewOnClickListenerC8900e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30055a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f30056b;

        public ViewOnClickListenerC8900e(final EMMessage val$emMessage, final Attachment val$attachment) {
            this.f30055a = val$emMessage;
            this.f30056b = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChatRoomFragment.this.m34862ob(this.f30055a, this.f30056b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$e0 */
    public class RunnableC8901e0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ ChatLiveInfo2 val$chatLiveInfo;

        public RunnableC8901e0(final ChatLiveInfo2 val$chatLiveInfo) {
            this.val$chatLiveInfo = val$chatLiveInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatRoomFragment.this.m34911eb(this.val$chatLiveInfo);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$e1 */
    public class C8902e1 implements InterfaceC40499d<Void> {
        public C8902e1() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            ChatRoomFragment.this.m34909Za();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChatRoomFragment.this.f30010M = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$f */
    public class ViewOnClickListenerC8903f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30059a;

        /* renamed from: b */
        public final /* synthetic */ Attachment f30060b;

        public ViewOnClickListenerC8903f(final EMMessage val$emMessage, final Attachment val$attachment) {
            this.f30059a = val$emMessage;
            this.f30060b = val$attachment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChatRoomFragment.this.m34842bb(this.f30059a, this.f30060b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$f0 */
    public class C8904f0 implements InterfaceC40499d<Integer> {
        public C8904f0() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChatRoomFragment.this.f30010M = false;
            ChatRoomFragment.this.f30015R = false;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Integer members) {
            boolean z11;
            int iIntValue;
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("getMembers..onComplete = ");
            if (ChatRoomFragment.this.f30024m == null) {
                z11 = true;
            } else {
                z11 = false;
            }
            sb2.append(z11);
            abstractC6346oM23008u.mo22909i("ChatRoomFragment", sb2.toString());
            ChatRoomFragment chatRoomFragment = ChatRoomFragment.this;
            if (members == null) {
                iIntValue = 0;
            } else {
                iIntValue = members.intValue();
            }
            chatRoomFragment.m34894Kb(iIntValue);
            ChatRoomFragment chatRoomFragment2 = ChatRoomFragment.this;
            chatRoomFragment2.f30015R = false;
            chatRoomFragment2.f30010M = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$f1 */
    public class C8905f1 implements InterfaceC40498c<Void> {
        public C8905f1() {
        }

        /* renamed from: a */
        public Void m34937a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!TextUtils.isEmpty(ChatRoomFragment.this.f30036y)) {
                try {
                    EMCursorResult<String> eMCursorResult = new EMCursorResult<>();
                    do {
                        eMCursorResult = EMClient.getInstance().chatroomManager().fetchChatRoomMembers(ChatRoomFragment.this.f30036y, eMCursorResult.getCursor(), 1000);
                        if (eMCursorResult.getCursor() == null) {
                            break;
                        }
                    } while (!eMCursorResult.getCursor().isEmpty());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM34937a = m34937a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM34937a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$g */
    public class ViewOnClickListenerC8906g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30064a;

        public ViewOnClickListenerC8906g(final EMMessage val$emMessage) {
            this.f30064a = val$emMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChatRoomFragment.this.m34816Lb(this.f30064a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$g0 */
    public class ViewOnTouchListenerC8907g0 implements View.OnTouchListener {
        public ViewOnTouchListenerC8907g0() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getAction() == 0) {
                ChatRoomFragment.this.f30025n.m34520R9();
                C10245a.m39087b().m39088a(new SelectTextEvent("dismissAllIns"));
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$h */
    public class ViewOnClickListenerC8909h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30068a;

        public ViewOnClickListenerC8909h(final EMMessage val$emMessage) {
            this.f30068a = val$emMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChatRoomFragment.this.m34819Mb(this.f30068a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$h0 */
    public class C8910h0 implements ChatRecordListView.InterfaceC10091a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$h0$a */
        public class a implements InterfaceC40499d<Boolean> {
            public a() {
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(Boolean aBoolean) {
                ChatRoomFragment.this.f30021j.m38501j();
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable throwable) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$h0$b */
        public class b implements InterfaceC40498c<Boolean> {
            public b() {
            }

            /* renamed from: a */
            public Boolean m34939a() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SystemClock.sleep(200L);
                ChatRoomFragment.this.f29998A.m32678Z0();
                ChatRoomFragment.this.f29998A.m32681a1();
                SystemClock.sleep(500L);
                Boolean bool = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }

            @Override // p985ud.InterfaceC40498c
            public /* bridge */ /* synthetic */ Boolean doInBackground() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Boolean boolM34939a = m34939a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return boolM34939a;
            }
        }

        public C8910h0() {
        }

        @Override // com.chaoxing.mobile.chat.widget.ChatRecordListView.InterfaceC10091a
        public void onRefresh() {
            C40496a.m164887c().m31224b(new b(), ChatRoomFragment.this.f30035x).mo31205b(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$h1 */
    public class RunnableC8911h1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ View val$viewLoading2;

        public RunnableC8911h1(final View val$viewLoading2) {
            this.val$viewLoading2 = val$viewLoading2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(ChatRoomFragment.this.getContext())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            ChatRoomFragment.this.f30021j.setVisibility(0);
            this.val$viewLoading2.setVisibility(8);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$i */
    public class ViewOnClickListenerC8912i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30073a;

        public ViewOnClickListenerC8912i(final EMMessage val$emMessage) {
            this.f30073a = val$emMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChatRoomFragment.this.mo32481Y7(this.f30073a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$i0 */
    public class C8913i0 implements InterfaceC40498c<Integer> {
        public C8913i0() {
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0096  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Integer m34940a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = null;
            try {
                if (ChatRoomFragment.this.f30037z != null) {
                    ArrayList arrayList2 = new ArrayList(ChatRoomFragment.this.f30037z.getMemberList());
                    try {
                        if (!TextUtils.isEmpty(ChatRoomFragment.this.f30037z.getOwner())) {
                            if (arrayList2.contains(ChatRoomFragment.this.f30037z.getOwner())) {
                                arrayList2.remove(ChatRoomFragment.this.f30037z.getOwner());
                            }
                            arrayList2.add(0, ChatRoomFragment.this.f30037z.getOwner());
                        }
                        if (arrayList2.contains("系统管理员")) {
                            arrayList2.remove("系统管理员");
                        }
                        if (arrayList2.contains("admin")) {
                            arrayList2.remove("admin");
                        }
                        arrayList = arrayList2;
                    } catch (Exception e11) {
                        e = e11;
                        arrayList = arrayList2;
                        C6335d.m22919d().m23008u().mo22908e("ChatRoomFragment", "getMembers..e = ", e);
                        e.printStackTrace();
                        if (arrayList != null) {
                        }
                        C6335d.m22919d().m23008u().mo22909i("ChatRoomFragment", "getMembers..members = " + size);
                        Integer numValueOf = Integer.valueOf(size);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return numValueOf;
                    }
                }
            } catch (Exception e12) {
                e = e12;
            }
            int size = (arrayList != null || arrayList.isEmpty()) ? 1 : arrayList.size();
            C6335d.m22919d().m23008u().mo22909i("ChatRoomFragment", "getMembers..members = " + size);
            Integer numValueOf2 = Integer.valueOf(size);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numValueOf2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Integer doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM34940a = m34940a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM34940a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$i1 */
    public class C8914i1 implements InterfaceC40499d<List> {

        /* renamed from: a */
        public final /* synthetic */ List f30076a;

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f30077b;

        public C8914i1(final List val$listAllPerson, final MutableLiveData val$liveData) {
            this.f30076a = val$listAllPerson;
            this.f30077b = val$liveData;
        }

        /* renamed from: a */
        public static /* synthetic */ void m34941a(List list, MutableLiveData mutableLiveData, List list2) {
            if (list2 == null || list == null) {
                return;
            }
            list.addAll(list2);
            C6335d.m22919d().m23008u().mo22909i("ChatRoomFragment", "updateMembers.onChanged.listAllPerson = " + list.size());
            if (mutableLiveData != null) {
                mutableLiveData.postValue(list);
            }
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onComplete(List uids) {
            C6335d.m22919d().m23008u().mo22909i("ChatRoomFragment", "onComplete.." + uids);
            LiveData<List<ContactPersonInfo>> liveDataM98533n = C24192k.m98527i(ChatRoomFragment.this.getContext()).m98533n(InterfaceC24198n.f91170y, uids);
            ChatRoomFragment chatRoomFragment = ChatRoomFragment.this;
            final List list = this.f30076a;
            final MutableLiveData mutableLiveData = this.f30077b;
            liveDataM98533n.observe(chatRoomFragment, new Observer() { // from class: com.chaoxing.mobile.chat.ui.d0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ChatRoomFragment.C8914i1.m34941a(list, mutableLiveData, (List) obj);
                }
            });
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$j */
    public class ViewOnClickListenerC8915j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30079a;

        public ViewOnClickListenerC8915j(final EMMessage val$emMessage) {
            this.f30079a = val$emMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChatRoomFragment.this.m34908Xa(this.f30079a.getFrom(), false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$j0 */
    public class C8916j0 implements InterfaceC8926m1 {
        public C8916j0() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ChatRoomFragment.InterfaceC8926m1
        /* renamed from: a */
        public void mo34944a() {
            ChatRoomFragment.this.m34903Sb().observe(ChatRoomFragment.this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.c0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ChatRoomFragment.C8916j0.m34943b(this.f32978a, (List) obj);
                }
            });
        }

        /* renamed from: b */
        public static /* synthetic */ void m34943b(C8916j0 c8916j0, List list) {
            c8916j0.getClass();
            C6335d.m22919d().m23008u().mo22909i("ChatRoomFragment", "updateMemberData..onChanged");
            if (ChatRoomFragment.this.f30025n != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ContactPersonInfo contactPersonInfo = (ContactPersonInfo) it.next();
                    if (contactPersonInfo != null) {
                        contactPersonInfo.setManager(-1);
                    }
                }
                ChatRoomFragment.this.f30025n.m34548wa(list);
                ChatRoomFragment.this.f30025n.m34510M9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$j1 */
    public class C8917j1 implements EMValueCallBack<EMChatRoom> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$j1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (ChatRoomFragment.this.f30037z != null) {
                    ChatRoomFragment chatRoomFragment = ChatRoomFragment.this;
                    chatRoomFragment.m34896Oa(chatRoomFragment.f30037z.isAllMemberMuted());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C8917j1() {
        }

        @Override // com.hyphenate.EMValueCallBack
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(EMChatRoom chatRoom) {
            C6335d.m22919d().m23008u().mo22909i("ChatRoomFragment", "updateChatRoomInfo onSuccess");
            ChatRoomFragment.this.m34901Rb();
            ChatRoomFragment.this.f30037z = chatRoom;
            ChatRoomFragment.this.f30007J.post(new a());
            ChatRoomFragment.this.m34905Tb(chatRoom);
        }

        @Override // com.hyphenate.EMValueCallBack
        public /* synthetic */ void onProgress(int i11, String str) {
            C33722g.m136587a(this, i11, str);
        }

        @Override // com.hyphenate.EMValueCallBack
        public void onError(int i11, String s11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$k */
    public class HandlerC8918k extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC8918k() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatRoomFragment.this.f30028q.setVoiceLevel(msg.what / 2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$k0 */
    public class C8919k0 implements EMMessageListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$k0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$list;

            public a(final List val$list) {
                this.val$list = val$list;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Iterator it = this.val$list.iterator();
                while (it.hasNext()) {
                    ChatRoomFragment.this.m34898Pa((EMMessage) it.next());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C8919k0() {
        }

        @Override // com.hyphenate.EMMessageListener
        public void onCmdMessageReceived(final List<EMMessage> list) {
            ChatRoomFragment.this.f30007J.postDelayed(new a(list), 100L);
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onGroupMessageRead(List list) {
            C33720e.m136574b(this, list);
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onMessageContentChanged(EMMessage eMMessage, String str, long j11) {
            C33720e.m136576d(this, eMMessage, str, j11);
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onMessagePinChanged(String str, String str2, EMMessagePinInfo.PinOperation pinOperation, EMMessagePinInfo eMMessagePinInfo) {
            C33720e.m136578f(this, str, str2, pinOperation, eMMessagePinInfo);
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageRead(List<EMMessage> list) {
            boolean z11 = false;
            for (EMMessage eMMessage : list) {
                if (eMMessage != null && eMMessage.getTo().equals(ChatRoomFragment.this.f30036y)) {
                    z11 = true;
                }
            }
            if (z11) {
                ChatRoomFragment.this.f29998A.m32692h1();
            }
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onMessageRecalledWithExt(List list) {
            C33720e.m136581i(this, list);
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageReceived(List<EMMessage> list) {
            for (EMMessage eMMessage : list) {
                if (ChatRoomFragment.this.m34904Ta(eMMessage)) {
                    eMMessage.setUnread(false);
                    EMClient.getInstance().chatManager().updateMessage(eMMessage);
                }
            }
            ChatRoomFragment.this.m34914ib();
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onReactionChanged(List list) {
            C33720e.m136582j(this, list);
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onReadAckForGroupMessageUpdated() {
            C33720e.m136583k(this);
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageDelivered(List<EMMessage> list) {
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageRecalled(List<EMMessage> list) {
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageChanged(EMMessage emMessage, Object o11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$k1 */
    public class RunnableC8920k1 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8920k1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ChatRoomFragment.this.f30001D != null && ChatRoomFragment.this.f30001D.isShowing()) {
                ChatRoomFragment.this.f30001D.dismiss();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$l */
    public class ViewOnClickListenerC8921l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f30084a;

        public ViewOnClickListenerC8921l(final String val$text) {
            this.f30084a = val$text;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChatRoomFragment.this.m34871ua(this.f30084a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$l0 */
    public class C8922l0 implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ Attachment f30086a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$l0$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(ChatRoomFragment.this.getContext(), message).m23623s();
            }
        }

        public C8922l0(final Attachment val$attachment) {
            this.f30086a = val$attachment;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s.m39658n(ChatRoomFragment.this.getContext()).m39680s(ChatRoomFragment.this.getContext(), this.f30086a, chooseFolder, rootFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$l1 */
    public class C8923l1 extends AbstractC9982w2 {
        public C8923l1() {
        }

        public /* synthetic */ C8923l1(ChatRoomFragment chatRoomFragment, HandlerC8918k handlerC8918k) {
            this();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9982w2, com.hyphenate.EMChatRoomChangeListener
        public void onMemberExited(String roomId, String roomName, String participant) {
            if (!TextUtils.isEmpty(roomId) && ChatRoomFragment.this.f30036y != null && roomId.equals(ChatRoomFragment.this.f30036y)) {
                C6335d.m22919d().m23008u().mo22909i("ChatRoomFragment", "onMemberExited..");
                ChatRoomFragment chatRoomFragment = ChatRoomFragment.this;
                chatRoomFragment.f30016S = true;
                chatRoomFragment.m34891Ja();
            }
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9982w2, com.hyphenate.EMChatRoomChangeListener
        public void onMemberJoined(String roomId, String participant) {
            if (!TextUtils.isEmpty(roomId) && ChatRoomFragment.this.f30036y != null && roomId.equals(ChatRoomFragment.this.f30036y)) {
                C6335d.m22919d().m23008u().mo22909i("ChatRoomFragment", "onMemberJoined.." + participant);
                if (!TextUtils.equals("admin", participant)) {
                    ChatRoomFragment chatRoomFragment = ChatRoomFragment.this;
                    chatRoomFragment.f30016S = true;
                    chatRoomFragment.m34891Ja();
                }
            }
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9982w2, com.hyphenate.EMChatRoomChangeListener
        public void onAdminAdded(String chatRoomId, String admin) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9982w2, com.hyphenate.EMChatRoomChangeListener
        public void onAdminRemoved(String chatRoomId, String admin) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9982w2, com.hyphenate.EMChatRoomChangeListener
        public void onAnnouncementChanged(String chatRoomId, String announcement) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9982w2, com.hyphenate.EMChatRoomChangeListener
        public void onChatRoomDestroyed(String roomId, String roomName) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9982w2, com.hyphenate.EMChatRoomChangeListener
        public void onMuteListRemoved(String chatRoomId, List<String> mutes) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9982w2, com.hyphenate.EMChatRoomChangeListener
        public void onMuteListAdded(String chatRoomId, List<String> mutes, long expireTime) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9982w2, com.hyphenate.EMChatRoomChangeListener
        public void onOwnerChanged(String chatRoomId, String newOwner, String oldOwner) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9982w2, com.hyphenate.EMChatRoomChangeListener
        public void onRemovedFromChatRoom(int reason, String roomId, String roomName, String participant) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$m */
    public class ViewOnClickListenerC8924m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30090a;

        public ViewOnClickListenerC8924m(final EMMessage val$emMessage) {
            this.f30090a = val$emMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChatRoomFragment.this.mo32481Y7(this.f30090a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$m0 */
    public class C8925m0 implements InterfaceC40499d<File> {
        public C8925m0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(File file) {
            ChatRoomFragment.this.f30022k.setVisibility(8);
            if (file == null || !file.isFile()) {
                C6518a.m23606k(ChatRoomFragment.this.getContext(), "保存失败！").m23623s();
            } else {
                ChatRoomFragment.this.m34864pb(file);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChatRoomFragment.this.f30022k.setVisibility(8);
            C6518a.m23606k(ChatRoomFragment.this.getContext(), "保存失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$m1 */
    public interface InterfaceC8926m1 {
        /* renamed from: a */
        void mo34944a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$n */
    public class C8927n implements InterfaceC40499d<Void> {
        public C8927n() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            if (C26119y.m106919e0(ChatRoomFragment.this.getContext())) {
                return;
            }
            ChatRoomFragment.this.f30022k.setVisibility(8);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChatRoomFragment.this.f30022k.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$n0 */
    public class C8928n0 implements InterfaceC40498c<File> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30094a;

        public C8928n0(final EMMessage val$emMessage) {
            this.f30094a = val$emMessage;
        }

        /* renamed from: a */
        public File m34950a() throws ExecutionException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) this.f30094a.getBody();
            if (TextUtils.isEmpty(eMImageMessageBody.getLocalUrl())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            File file = new File(eMImageMessageBody.getLocalUrl());
            if (file.isFile()) {
                File fileM34853jb = ChatRoomFragment.this.m34853jb(file);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return fileM34853jb;
            }
            String remoteUrl = eMImageMessageBody.getRemoteUrl();
            File file2 = new File(C3030c.m4697f(remoteUrl));
            if (file2.isFile()) {
                File fileM34853jb2 = ChatRoomFragment.this.m34853jb(file2);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return fileM34853jb2;
            }
            try {
                File file3 = ComponentCallbacks2C5403c.m17354E(ChatRoomFragment.this.getContext().getApplicationContext()).load(remoteUrl).m17534a1(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
                if (file3 != null && file3.isFile()) {
                    if (file3.renameTo(file2)) {
                        File fileM34853jb3 = ChatRoomFragment.this.m34853jb(file2);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return fileM34853jb3;
                    }
                    File fileM34853jb4 = ChatRoomFragment.this.m34853jb(file3);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return fileM34853jb4;
                }
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            } catch (ExecutionException e12) {
                e12.printStackTrace();
            }
            File fileM34853jb5 = ChatRoomFragment.this.m34853jb(new File(eMImageMessageBody.thumbnailLocalPath()));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return fileM34853jb5;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ File doInBackground() throws ExecutionException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            File fileM34950a = m34950a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return fileM34950a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$n1 */
    public class HandlerC8929n1 extends Handler {
        public static final int HANDLER_DISTANCE_END_RECORD = 10;
        public static final int HANDLER_END_RECORD = 9;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private HandlerC8929n1() {
        }

        public /* synthetic */ HandlerC8929n1(ChatRoomFragment chatRoomFragment, HandlerC8918k handlerC8918k) {
            this();
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) throws IllegalStateException, Resources.NotFoundException, NumberFormatException {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 == 9) {
                if (ChatRoomFragment.this.f30025n.m34532fa()) {
                    ChatRoomFragment.this.m34881ya();
                }
            } else if (i11 == 10) {
                ChatRoomFragment.this.f30028q.m38933a(msg.arg1);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$o */
    public class C8930o implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30096a;

        /* renamed from: b */
        public final /* synthetic */ boolean f30097b;

        /* renamed from: c */
        public final /* synthetic */ boolean f30098c;

        public C8930o(final EMMessage val$curMessage, final boolean val$edit, final boolean val$isReplay) {
            this.f30096a = val$curMessage;
            this.f30097b = val$edit;
            this.f30098c = val$isReplay;
        }

        /* renamed from: a */
        public Void m34951a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatRoomFragment.this.f29998A.m32654Q1(this.f30096a, this.f30097b, this.f30098c);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM34951a = m34951a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM34951a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$o0 */
    public class C8931o0 implements InterfaceC40499d<File> {
        public C8931o0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(File file) {
            ChatRoomFragment.this.f30022k.setVisibility(8);
            if (file == null || !file.isFile()) {
                C6518a.m23606k(ChatRoomFragment.this.getContext(), "保存失败！").m23623s();
            } else {
                ChatRoomFragment.this.m34864pb(file);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChatRoomFragment.this.f30022k.setVisibility(8);
            C6518a.m23606k(ChatRoomFragment.this.getContext(), "保存失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$p */
    public class C8932p extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ String f30101a;

        /* renamed from: b */
        public final /* synthetic */ EMMessage f30102b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$p$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C9927n c9927n = ChatRoomFragment.this.f30027p;
                if (c9927n == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    c9927n.notifyDataSetChanged();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        public C8932p(final String val$msgId, final EMMessage val$emMessage) {
            this.f30101a = val$msgId;
            this.f30102b = val$emMessage;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            C10026l0.m38287g().m153794f(this.f30101a);
            if (!C26119y.m106919e0(ChatRoomFragment.this.getContext())) {
                if (obj != null) {
                    TData tData = (TData) obj;
                    String msgId = this.f30102b.getMsgId();
                    VoiceToTextCacheBean voiceToTextCacheBean = new VoiceToTextCacheBean();
                    voiceToTextCacheBean.setId(msgId);
                    if (tData.getResult() == 1) {
                        VoiceToTextResult voiceToTextResult = (VoiceToTextResult) tData.getData();
                        voiceToTextCacheBean.setText(voiceToTextResult.getResult());
                        voiceToTextCacheBean.setShowStatus(1);
                        this.f30102b.setAttribute("voiceToTextShowIfValid", "RESET");
                        this.f30102b.setAttribute("voiceToTextShow", voiceToTextResult.getResult());
                        EMClient.getInstance().chatManager().updateMessage(this.f30102b);
                    } else {
                        voiceToTextCacheBean.setShowStatus(1);
                        this.f30102b.setAttribute("voiceToTextShowIfValid", "NO_VALID");
                        C6518a.m23606k(ChatRoomFragment.this.getContext(), tData.getErrorMsg()).m23623s();
                    }
                    C10026l0.m38287g().mo38185a(msgId, voiceToTextCacheBean);
                }
                if (ChatRoomFragment.this.getActivity() == null) {
                    return;
                }
                ChatRoomFragment.this.getActivity().runOnUiThread(new a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$p0 */
    public class C8933p0 implements InterfaceC40498c<File> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30104a;

        public C8933p0(final EMMessage val$emMessage) {
            this.f30104a = val$emMessage;
        }

        /* renamed from: a */
        public File m34953a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMVoiceMessageBody eMVoiceMessageBody = (EMVoiceMessageBody) this.f30104a.getBody();
            if (this.f30104a.direct() == EMMessage.Direct.SEND) {
                File fileM34855kb = ChatRoomFragment.this.m34855kb(new File(eMVoiceMessageBody.getLocalUrl()));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return fileM34855kb;
            }
            if (this.f30104a.status() == EMMessage.Status.SUCCESS) {
                File file = new File(eMVoiceMessageBody.getLocalUrl());
                if (file.exists() && file.isFile()) {
                    File fileM34855kb2 = ChatRoomFragment.this.m34855kb(new File(eMVoiceMessageBody.getLocalUrl()));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return fileM34855kb2;
                }
                System.err.println("file not exist");
            } else {
                if (this.f30104a.status() == EMMessage.Status.FAIL) {
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            C10209f.m38994b(this.f30104a);
            File file2 = new File(eMVoiceMessageBody.getLocalUrl());
            if (file2.exists() && file2.isFile()) {
                File fileM34855kb3 = ChatRoomFragment.this.m34855kb(new File(eMVoiceMessageBody.getLocalUrl()));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return fileM34855kb3;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ File doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            File fileM34953a = m34953a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return fileM34953a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$q */
    public class C8934q implements InterfaceC40499d<Void> {
        public C8934q() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            EventBus.getDefault().post(new C32559k0());
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$q0 */
    public class C8935q0 implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ File f30107a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$q0$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(ChatRoomFragment.this.getContext(), message).m23623s();
            }
        }

        public C8935q0(final File val$file) {
            this.f30107a = val$file;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s.m39658n(ChatRoomFragment.this.getContext()).m39687z(ChatRoomFragment.this.getContext(), Uri.fromFile(this.f30107a), chooseFolder, rootFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$r */
    public class C8936r implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30110a;

        public C8936r(final EMMessage val$emMessage) {
            this.f30110a = val$emMessage;
        }

        /* renamed from: a */
        public Void m34955a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C10209f.m38994b(this.f30110a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM34955a = m34955a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM34955a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$r0 */
    public class C8937r0 implements InterfaceC40499d<File> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30112a;

        public C8937r0(final EMMessage val$emMessage) {
            this.f30112a = val$emMessage;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(File file) {
            ChatRoomFragment.this.f30022k.setVisibility(8);
            if (file != null && file.exists() && file.isFile()) {
                new EMImageMessageBody(file).setSendOriginalImage(true);
                ((EMImageMessageBody) this.f30112a.getBody()).getRemoteUrl();
                ChatRoomFragment.this.m34797Ca(file.getPath(), "");
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChatRoomFragment.this.f30022k.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$s */
    public class C8938s implements InterfaceC40499d<Void> {
        public C8938s() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            ChatRoomFragment.this.f30027p.notifyDataSetChanged();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$s0 */
    public class C8939s0 implements InterfaceC40498c<File> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30115a;

        public C8939s0(final EMMessage val$emMessage) {
            this.f30115a = val$emMessage;
        }

        /* renamed from: a */
        public File m34958a() throws ExecutionException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) this.f30115a.getBody();
            if (TextUtils.isEmpty(eMImageMessageBody.getLocalUrl())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            File file = new File(eMImageMessageBody.getLocalUrl());
            if (file.exists() && file.isFile()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return file;
            }
            String remoteUrl = eMImageMessageBody.getRemoteUrl();
            File file2 = new File(C3030c.m4697f(remoteUrl));
            if (file.exists() && file2.isFile()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return file2;
            }
            try {
                File file3 = ComponentCallbacks2C5403c.m17354E(ChatRoomFragment.this.getContext().getApplicationContext()).load(remoteUrl).m17534a1(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
                if (file3 != null && file3.exists() && file3.isFile()) {
                    if (file3.renameTo(file2)) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return file2;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return file3;
                }
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            } catch (ExecutionException e12) {
                e12.printStackTrace();
            }
            File file4 = new File(eMImageMessageBody.thumbnailLocalPath());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return file4;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ File doInBackground() throws ExecutionException, InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            File fileM34958a = m34958a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return fileM34958a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$t */
    public class C8940t implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ EMChatRoom f30117a;

        public C8940t(final EMChatRoom val$group) {
            this.f30117a = val$group;
        }

        /* renamed from: a */
        public Void m34959a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatRoomFragment.this.f30002E.m34159g(this.f30117a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM34959a = m34959a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM34959a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$t0 */
    public class C8941t0 implements InterfaceC40499d<Attachment> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30119a;

        public C8941t0(final EMMessage val$emMessage) {
            this.f30119a = val$emMessage;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Attachment attachment) {
            if (C26119y.m106919e0(ChatRoomFragment.this.getContext())) {
                return;
            }
            if (attachment != null) {
                ChatRoomFragment.this.m34805Fa(this.f30119a, attachment);
            } else {
                ChatRoomFragment.this.f30022k.setVisibility(8);
                C6518a.m23606k(ChatRoomFragment.this.getContext(), "转发失败！").m23623s();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChatRoomFragment.this.f30022k.setVisibility(8);
            C6518a.m23606k(ChatRoomFragment.this.getContext(), "转发失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$u */
    public class RunnableC8942u implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8942u() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatRoomFragment chatRoomFragment = ChatRoomFragment.this;
            chatRoomFragment.f30033v.showAsDropDown(chatRoomFragment.f30021j, (int) (-C6514d.m23592a(chatRoomFragment.getContext(), 12.0f)), (int) (-C6514d.m23592a(ChatRoomFragment.this.getContext(), 136.0f)), GravityCompat.END);
            C6778g.m24682d().m24684b(ChatRoomFragment.this.f30033v);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$u0 */
    public class C8943u0 implements InterfaceC40498c<Attachment> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30121a;

        public C8943u0(final EMMessage val$emMessage) {
            this.f30121a = val$emMessage;
        }

        /* renamed from: a */
        public Attachment m34961a() {
            File fileM34855kb;
            String name;
            NBSRunnableInstrumentation.preRunMethod(this);
            EMVoiceMessageBody eMVoiceMessageBody = (EMVoiceMessageBody) this.f30121a.getBody();
            ContactPersonInfo contactPersonInfoM139874Q = null;
            if (this.f30121a.direct() == EMMessage.Direct.SEND) {
                fileM34855kb = ChatRoomFragment.this.m34855kb(new File(eMVoiceMessageBody.getLocalUrl()));
            } else {
                boolean z11 = true;
                if (this.f30121a.status() == EMMessage.Status.SUCCESS) {
                    File file = new File(eMVoiceMessageBody.getLocalUrl());
                    if (file.exists() && file.isFile()) {
                        fileM34855kb = ChatRoomFragment.this.m34855kb(new File(eMVoiceMessageBody.getLocalUrl()));
                        z11 = false;
                    } else {
                        System.err.println("file not exist");
                        fileM34855kb = null;
                    }
                } else {
                    if (this.f30121a.status() != EMMessage.Status.FAIL) {
                        fileM34855kb = null;
                        z11 = false;
                    }
                    fileM34855kb = null;
                }
                if (z11) {
                    C10209f.m38994b(this.f30121a);
                    File file2 = new File(eMVoiceMessageBody.getLocalUrl());
                    if (file2.exists() && file2.isFile()) {
                        fileM34855kb = ChatRoomFragment.this.m34855kb(new File(eMVoiceMessageBody.getLocalUrl()));
                    }
                }
            }
            if (fileM34855kb != null) {
                try {
                    contactPersonInfoM139874Q = C35189c.m139842N(ChatRoomFragment.this.getContext().getApplicationContext()).m139874Q(this.f30121a.getFrom());
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                if (contactPersonInfoM139874Q != null) {
                    name = contactPersonInfoM139874Q.getName();
                } else {
                    name = "未命名";
                }
                Attachment attachmentM34234k = C8799w2.m34224r().m34234k(fileM34855kb, eMVoiceMessageBody.getLength(), name + "的语音消息");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return attachmentM34234k;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Attachment doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Attachment attachmentM34961a = m34961a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return attachmentM34961a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$v */
    public class ViewOnClickListenerC8944v implements View.OnClickListener {
        public ViewOnClickListenerC8944v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChatRoomFragment.this.f30010M = false;
            Intent intent = new Intent(ChatRoomFragment.this.getContext(), (Class<?>) ChatRoomDetailActivity.class);
            intent.putExtra("chatRoomId", ChatRoomFragment.this.f30036y);
            ChatRoomFragment.this.startActivityForResult(intent, 65316);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$v0 */
    public class C8945v0 implements InterfaceC37924t {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30124a;

        public C8945v0(final EMMessage val$emMessage) {
            this.f30124a = val$emMessage;
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: e0 */
        public void mo29573e0(UploadAttachment uAttachment) {
            if (C26119y.m106919e0(ChatRoomFragment.this.getContext())) {
                return;
            }
            ChatRoomFragment.this.f30022k.setVisibility(8);
            C6518a.m23606k(ChatRoomFragment.this.getContext(), "转发失败！").m23623s();
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: n1 */
        public void mo29611n1(UploadAttachment uAttachment) {
            if (C26119y.m106919e0(ChatRoomFragment.this.getContext())) {
                return;
            }
            ChatRoomFragment.this.f30022k.setVisibility(8);
            ChatRoomFragment.this.m34793Aa(this.f30124a, uAttachment.getAttachment());
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: t1 */
        public void mo29639t1(UploadAttachment uAttachment) {
            if (C26119y.m106919e0(ChatRoomFragment.this.getContext())) {
                return;
            }
            ChatRoomFragment.this.f30022k.setVisibility(8);
            C6518a.m23606k(ChatRoomFragment.this.getContext(), "转发失败！").m23623s();
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: v1 */
        public void mo29650v1(UploadAttachment uAttachment) {
        }

        @Override // ne.InterfaceC37924t
        /* renamed from: l0 */
        public void mo29602l0(UploadAttachment uAttachment, int upload, int total) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$w */
    public class RunnableC8946w implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8946w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ChatRoomFragment.this.f30033v.dismiss();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$w0 */
    public class DialogInterfaceOnClickListenerC8947w0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30126a;

        public DialogInterfaceOnClickListenerC8947w0(final EMMessage val$emMessage) {
            this.f30126a = val$emMessage;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChatRoomFragment.this.m34877wa(this.f30126a);
            ChatRoomFragment.this.f29998A.m32692h1();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$x */
    public class C8948x implements C21592x.a {
        public C8948x() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> selectedResource) {
            if ((selectedResource == null ? 0 : selectedResource.size()) > 10) {
                C6518a.m23606k(ChatRoomFragment.this.getContext(), "选择数量最多为10").m23623s();
            } else {
                ChatRoomFragment.this.m34808Gb(selectedResource);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$x0 */
    public class DialogInterfaceOnClickListenerC8949x0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30129a;

        public DialogInterfaceOnClickListenerC8949x0(final EMMessage val$emMessage) {
            this.f30129a = val$emMessage;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChatRoomFragment.this.m34833Vb(this.f30129a);
            ChatRoomFragment.this.f29998A.m32692h1();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$y */
    public class C8950y implements C14123t.a {
        public C8950y() {
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: a */
        public void mo34962a(List<Group> selectedGroup) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(selectedGroup);
            selectedGroup.clear();
            ChatRoomFragment.this.m34879xb(arrayList);
        }

        @Override // com.chaoxing.mobile.group.branch.C14123t.a
        /* renamed from: b */
        public void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup) {
            if (selectedGroup == null || selectedGroup.size() <= 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(selectedGroup);
            selectedGroup.clear();
            ChatRoomFragment.this.m34879xb(arrayList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$y0 */
    public class C8951y0 implements EMCallBack {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f30132a;

        /* renamed from: b */
        public final /* synthetic */ EMMessage f30133b;

        /* renamed from: c */
        public final /* synthetic */ boolean f30134c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$y0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ChatRoomFragment.this.m34914ib();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$y0$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C6518a.m23606k(ChatRoomFragment.this.getContext(), "撤回失败").m23623s();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C8951y0(final EMMessage val$emMessage, final EMMessage val$cmdMsg, final boolean val$isMyGourp) {
            this.f30132a = val$emMessage;
            this.f30133b = val$cmdMsg;
            this.f30134c = val$isMyGourp;
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
            ChatRoomFragment.this.f30007J.post(new b());
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            ChatRoomFragment.this.m34877wa(this.f30132a);
            ChatRoomFragment.this.f29998A.m32692h1();
            ChattingActivity.m35007Ea(ChatRoomFragment.this.getContext(), this.f30133b);
            C8794v2.m34189q(ChatRoomFragment.this.getContext()).m34199t(this.f30132a);
            if (this.f30134c && this.f30132a.direct() != EMMessage.Direct.SEND) {
                C10011e.m38206j(this.f30132a, ChatRoomFragment.this.getString(C8207R.string.withdrew_a_member_message), this.f30132a.getMsgTime() + 1);
            }
            ChatRoomFragment.this.f30007J.post(new a());
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int progress, String status) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$z */
    public class C8952z implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ List f30136a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$z$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;

            public a(final Attachment val$attachment) {
                this.val$attachment = val$attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ChatRoomFragment.this.m34922rb(this.val$attachment);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C8952z(final List val$list) {
            this.f30136a = val$list;
        }

        /* renamed from: a */
        public Void m34964a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator it = this.f30136a.iterator();
            while (it.hasNext()) {
                ChatRoomFragment.this.f30007J.post(new a((Attachment) it.next()));
                SystemClock.sleep(360L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM34964a = m34964a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM34964a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$z0 */
    public class ViewOnTouchListenerC8953z0 implements View.OnTouchListener {
        public ViewOnTouchListenerC8953z0() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) throws IllegalStateException, Resources.NotFoundException, NumberFormatException {
            if (!ChatRoomFragment.this.f30025n.m34532fa()) {
                return false;
            }
            if (event.getAction() == 2) {
                if (ChatRoomFragment.this.f30028q.getVisibility() == 8) {
                    return true;
                }
                if (ChatRoomFragment.this.m34907Va((int) event.getY())) {
                    ChatRoomFragment.this.f30028q.setCancelRecord(false);
                } else {
                    ChatRoomFragment.this.f30028q.setCancelRecord(true);
                }
            } else if (event.getAction() == 1 || event.getAction() == 3) {
                ChatRoomFragment.this.m34881ya();
            }
            return true;
        }
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: A7 */
    public boolean mo32469A7() {
        return false;
    }

    /* renamed from: Ab */
    public boolean m34884Ab(final EMMessage message) {
        return mo32473I6(message, false);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: I6 */
    public boolean mo32473I6(final EMMessage message, boolean original) {
        return m34885Bb(message, null, original);
    }

    /* renamed from: Ja */
    public final synchronized void m34891Ja() {
        if (this.f30037z == null) {
            this.f30010M = false;
        } else {
            if (this.f30015R) {
                return;
            }
            C6335d.m22919d().m23008u().mo22909i("ChatRoomFragment", "getMembers..");
            this.f30015R = true;
            C40496a.m164887c().mo31222a(new C8913i0()).mo31205b(new C8904f0());
        }
    }

    /* renamed from: Oa */
    public final void m34896Oa(boolean isMute) {
        if (isMute && !m34906Ua()) {
            this.f30034w.setVisibility(0);
            this.f30025n.m34521S9(true);
            this.f30025n.m34520R9();
            this.f30025n.m34518P9();
            return;
        }
        this.f30034w.setVisibility(8);
        this.f30025n.m34521S9(false);
        if (isMute) {
            this.f30025n.m34542qa(getString(C8207R.string.message_group_has_silent));
        } else {
            this.f30025n.m34542qa("");
        }
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: Q5 */
    public boolean mo32476Q5() {
        return false;
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: e3 */
    public String mo32486e3() {
        return null;
    }

    /* renamed from: fb */
    public void m34912fb(String data) {
        m34913gb(data, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomFragment$g1 */
    public static /* synthetic */ class C8908g1 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f30067a;

        static {
            int[] iArr = new int[PopupItemButton.values().length];
            f30067a = iArr;
            try {
                iArr[PopupItemButton.BUTTON_COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30067a[PopupItemButton.BUTTON_SAVE_TO_CLOUD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30067a[PopupItemButton.BUTTON_FORWARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30067a[PopupItemButton.BUTTON_DELETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30067a[PopupItemButton.BUTTON_WITHDRAW.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f30067a[PopupItemButton.BUTTON_TO_TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f30067a[PopupItemButton.BUTTON_MUTE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Aa */
    public void m34793Aa(EMMessage emMessage, Attachment attachment) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(attachment);
        Account account = new Account();
        account.setUid(emMessage.getFrom());
        sourceData.setUser(account);
        C13449m.m51823M(getContext(), sourceData);
    }

    /* renamed from: Ba */
    private void m34795Ba(EMMessage.Type type, EMMessageBody messageBody) {
        ChatMessageBody chatMessageBody = new ChatMessageBody();
        chatMessageBody.setType(type);
        chatMessageBody.setMessageBody(messageBody);
        m34886Da(chatMessageBody);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ca */
    public void m34797Ca(String filePath, String url) {
        ArrayList arrayList = new ArrayList();
        ForwardPictureInfo forwardPictureInfo = new ForwardPictureInfo();
        forwardPictureInfo.setLocalPath(filePath);
        forwardPictureInfo.setImgUrl(url);
        arrayList.add(forwardPictureInfo);
        SourceData sourceData = new SourceData();
        sourceData.setPictureInfoList(arrayList);
        m34930za(2, sourceData, null, 16539);
    }

    /* renamed from: Cb */
    private void m34798Cb(Note note) {
        if (note == null) {
            return;
        }
        ArrayList<Note> arrayList = new ArrayList<>();
        arrayList.add(note);
        m34803Eb(arrayList);
    }

    /* renamed from: Db */
    private void m34800Db(final ArrayList<NoteBook> listSelectedNoteBook) {
        if (listSelectedNoteBook == null || listSelectedNoteBook.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<NoteBook> it = listSelectedNoteBook.iterator();
        while (it.hasNext()) {
            List<Attachment> listM54310f = C14130c.m54310f(getContext(), it.next());
            if (listM54310f != null && !listM54310f.isEmpty()) {
                arrayList.addAll(listM54310f);
            }
        }
        m34926tb(arrayList);
    }

    /* renamed from: Ea */
    private void m34802Ea(final EMMessage emMessage) {
        this.f30022k.setVisibility(0);
        C40496a.m164887c().m31224b(new C8943u0(emMessage), this.f30035x).mo31205b(new C8941t0(emMessage));
    }

    /* renamed from: Eb */
    private void m34803Eb(final ArrayList<Note> listSelectedNote) {
        if (listSelectedNote == null || listSelectedNote.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Note> it = listSelectedNote.iterator();
        while (it.hasNext()) {
            Attachment attachmentM51837a = C13449m.m51837a(getContext(), it.next(), AccountManager.m97946E().m97969F());
            if (attachmentM51837a != null) {
                arrayList.add(attachmentM51837a);
            }
        }
        m34926tb(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fa */
    public void m34805Fa(EMMessage emMessage, Attachment attachment) {
        UploadAttachment uploadAttachment = new UploadAttachment();
        uploadAttachment.setAttachment(attachment);
        uploadAttachment.setAttachmentType(26);
        uploadAttachment.setFrom(C10883e.f36879s);
        uploadAttachment.setId(this.f30036y);
        C8700c4.m33018k(getContext()).m33023h(uploadAttachment, new C8945v0(emMessage));
    }

    /* renamed from: Ga */
    private List<String> m34807Ga() {
        ArrayList arrayList = new ArrayList();
        if (!C39327a.f143039q) {
            arrayList.add(this.f26984e.getResources().getString(C8207R.string.pc_file));
        }
        arrayList.add(this.f26984e.getResources().getString(C8207R.string.pupop_window_local_file));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Gb */
    public void m34808Gb(final List<Resource> listSelected) {
        if (listSelected == null || listSelected.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Resource> it = listSelected.iterator();
        while (it.hasNext()) {
            Attachment attachmentM51860u = C13449m.m51860u(it.next(), AccountManager.m97946E().m97969F());
            if (attachmentM51860u != null) {
                arrayList.add(attachmentM51860u);
            }
        }
        m34926tb(arrayList);
    }

    /* renamed from: Ia */
    private ArrayList<ContactPersonInfo> m34811Ia() {
        ArrayList<String> arrayList = new ArrayList();
        boolean z11 = false;
        if (this.f30037z != null) {
            arrayList = new ArrayList(this.f30037z.getMemberList());
            if (!arrayList.isEmpty()) {
                arrayList.remove(this.f30037z.getOwner());
                arrayList.add(0, this.f30037z.getOwner());
                z11 = true;
            }
        }
        if (!z11) {
            C6518a.m23606k(getContext(), "获取聊天室信息失败！请稍后重试！").m23623s();
            return null;
        }
        ArrayList<ContactPersonInfo> arrayList2 = new ArrayList<>();
        for (String str : arrayList) {
            ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
            contactPersonInfo.setUid(str);
            arrayList2.add(contactPersonInfo);
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Lb */
    public void m34816Lb(final EMMessage emMessage) {
        new CustomerDialog(getContext()).m24883z(C8207R.string.del_chat_message_tip).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC8947w0(emMessage)).m24862G(C8207R.string.cancel, null).show();
    }

    /* renamed from: Ma */
    private void m34818Ma() {
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(10);
        cloudSelectRules.setSupportExp(new ArrayList());
        cloudSelectRules.setChooseResource(1);
        cloudSelectRules.setChooseSuKe(1);
        cloudSelectRules.setResourceFolderSelectable(true);
        cloudSelectRules.setSubscribeSupportExp(ResourceSelectorFragment.m84856Fa());
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39758a(this, cloudSelectRules).observe(this, new C8892b0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Mb */
    public void m34819Mb(final EMMessage emMessage) {
        new CustomerDialog(getContext()).m24883z(C8207R.string.withdraw_chat_message_tip).m24867L(C8207R.string.message_notice_recall, new DialogInterfaceOnClickListenerC8949x0(emMessage)).m24862G(C8207R.string.cancel, null).show();
    }

    /* renamed from: Nb */
    public static void m34821Nb(Context context, String chatRoomId, Clazz clazz) {
        Intent intent = new Intent(context, (Class<?>) ChatRoomFragment.class);
        intent.putExtra("chatRoomId", chatRoomId);
        intent.putExtra("clazz", (Parcelable) clazz);
        C37442g.m153804b(context, intent);
    }

    /* renamed from: Pb */
    private void m34824Pb() {
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(9).m52632g(10100);
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52641p(257);
            c13697b.m52640o("正在语音通话，请稍后再试");
        }
        JCameraActivity.m58701k6(this, c13697b.m52626a(), 65313);
    }

    /* renamed from: Ya */
    public static ChatRoomFragment m34838Ya(String chatRoomId, Clazz clazz) {
        Bundle bundle = new Bundle();
        bundle.putString("chatRoomId", chatRoomId);
        bundle.putParcelable("clazz", clazz);
        ChatRoomFragment chatRoomFragment = new ChatRoomFragment();
        chatRoomFragment.setArguments(bundle);
        return chatRoomFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bb */
    public void m34842bb(EMMessage emMessage, Attachment attachment) {
        if (attachment != null) {
            m34793Aa(emMessage, attachment);
        } else {
            m34844cb(emMessage);
        }
    }

    /* renamed from: ha */
    private boolean m34850ha(EMMessage emMessage, Attachment attachment) {
        if (attachment == null) {
            return false;
        }
        int attachmentType = attachment.getAttachmentType();
        return attachmentType == 8 || attachmentType == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hb */
    public void m34851hb() {
        PickOptions pickOptionsM22691d = new PickOptions.C6268b().m22691d();
        Intent intent = new Intent(requireContext(), (Class<?>) FilePickerActivity.class);
        intent.putExtra("options", pickOptionsM22691d);
        startActivityForResult(intent, 65353);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jb */
    public File m34853jb(File file) {
        if (file == null || !file.isFile()) {
            return null;
        }
        File directory = C39258a.m159705g(getContext(), C39258a.f142641e, new String[0]).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
        }
        File file2 = new File(directory, C0096f.f297g + new SimpleDateFormat(C37316a.f137891a).format(new Date()) + C19747o.f72588d);
        C26119y.m106922g(file, file2);
        return file2;
    }

    /* renamed from: ka */
    private void m34854ka() {
        C40279a c40279a = new C40279a();
        c40279a.m163559i(this.f26984e, m34807Ga());
        c40279a.m163576z(this.f30021j);
        c40279a.m163574x(new C8889a0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: kb */
    public File m34855kb(File file) {
        if (file == null || !file.isFile()) {
            return null;
        }
        File directory = C39258a.m159705g(getContext(), C39258a.f142641e, new String[0]).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
        }
        File file2 = new File(directory, "语音" + new SimpleDateFormat(C37316a.f137891a).format(new Date()) + C23912c.f89897h);
        C26119y.m106922g(file, file2);
        return file2;
    }

    /* renamed from: lb */
    private void m34856lb(final EMMessage emMessage) {
        this.f30022k.setVisibility(0);
        C40496a.m164887c().m31224b(new C8928n0(emMessage), this.f30035x).mo31205b(new C8925m0());
    }

    /* renamed from: oa */
    private void m34861oa() {
        Intent intent = new Intent(getContext(), (Class<?>) MyClassListFragment.class);
        intent.putExtra("choiceModel", true);
        intent.putExtra("mSelectedFixedItemList", new ArrayList());
        intent.putExtra("selectedItems", new ArrayList());
        C37442g.m153806d(this, intent, 65362);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ob */
    public void m34862ob(EMMessage emMessage, Attachment attachment) {
        if (attachment != null) {
            m34857mb(attachment);
        } else {
            m34859nb(emMessage);
        }
    }

    /* renamed from: q9 */
    public static /* synthetic */ void m34865q9(ChatRoomFragment chatRoomFragment, List list) {
        chatRoomFragment.f29999B.clear();
        if (list != null) {
            chatRoomFragment.f29999B.addAll(list);
        }
        chatRoomFragment.notifyDataSetChanged();
        chatRoomFragment.mo32498z1(chatRoomFragment.f29999B.isEmpty());
    }

    /* renamed from: qb */
    private void m34866qb(final EMMessage emMessage) {
        this.f30022k.setVisibility(0);
        C40496a.m164887c().m31224b(new C8933p0(emMessage), this.f30035x).mo31205b(new C8931o0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ub */
    public void m34872ub(final List<CloudDiskFile1> listSelected) {
        if (listSelected == null || listSelected.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<CloudDiskFile1> it = listSelected.iterator();
        while (it.hasNext()) {
            arrayList.add(C13449m.m51851l(it.next()));
        }
        m34926tb(arrayList);
    }

    /* renamed from: va */
    private EMMessage m34874va(Attachment attachment) {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        EMTextMessageBody eMTextMessageBody = new EMTextMessageBody("欢迎使用");
        try {
            eMMessageCreateSendMessage.setAttribute("attachment", new JSONObject(C41243d.m166798a().m107913D(attachment)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        eMMessageCreateSendMessage.addBody(eMTextMessageBody);
        eMMessageCreateSendMessage.setFrom(AccountManager.m97946E().m97969F().getUid());
        eMMessageCreateSendMessage.setTo(this.f30036y);
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.ChatRoom);
        eMMessageCreateSendMessage.setMsgTime(System.currentTimeMillis());
        return eMMessageCreateSendMessage;
    }

    /* renamed from: vb */
    private void m34875vb(final ArrayList<ConversationInfo> listSelectedChatGroup) {
        if (listSelectedChatGroup == null || listSelectedChatGroup.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ConversationInfo> it = listSelectedChatGroup.iterator();
        while (it.hasNext()) {
            Attachment attachmentM51850k = C13449m.m51850k(it.next());
            if (attachmentM51850k != null) {
                arrayList.add(attachmentM51850k);
            }
        }
        m34926tb(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: wa */
    public void m34877wa(EMMessage emMessage) {
        this.f30000C.removeMessage(emMessage.getMsgId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xb */
    public void m34879xb(final ArrayList<Group> listSelectedGroup) {
        if (listSelectedGroup == null || listSelectedGroup.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = listSelectedGroup.iterator();
        while (it.hasNext()) {
            Attachment attachmentM51852m = C13449m.m51852m(it.next());
            if (attachmentM51852m != null) {
                arrayList.add(attachmentM51852m);
            }
        }
        m34926tb(arrayList);
    }

    /* renamed from: Bb */
    public boolean m34885Bb(EMMessage message, Attachment attachment, boolean original) {
        message.setChatType(EMMessage.ChatType.ChatRoom);
        message.setTo(this.f30036y);
        this.f29998A.m32708x1(message, attachment, original);
        MobclickAgent.onEvent(getContext(), "sendMessage");
        return true;
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: D2 */
    public void mo32471D2(View anchor, EMMessage emMessage, Attachment attachment) {
        boolean booleanAttribute;
        String stringAttribute;
        this.f30025n.m34531ca();
        this.f30025n.m34529aa();
        C10217h c10217h = new C10217h(getContext());
        C10217h c10217h2 = this.f30001D;
        if (c10217h2 != null && c10217h2.isShowing() && TextUtils.equals(emMessage.getMsgId(), this.f30001D.m39037d())) {
            C6335d.m22919d().mo22935D("popupToobar..isShow");
            return;
        }
        this.f30001D = c10217h;
        c10217h.m39042i(emMessage);
        c10217h.setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.transparent)));
        c10217h.setOutsideTouchable(true);
        EMMessage.Type type = emMessage.getType();
        ArrayList arrayList = new ArrayList();
        if (m34906Ua() && emMessage.direct() == EMMessage.Direct.RECEIVE) {
            arrayList.add(PopupItemButton.BUTTON_MUTE);
        }
        if (!C39327a.f143039q && ((attachment != null && (attachment.getAtt_clouddisk() != null || attachment.getAtt_video() != null || attachment.getAtt_voice() != null)) || type == EMMessage.Type.IMAGE || type == EMMessage.Type.VOICE)) {
            arrayList.add(PopupItemButton.BUTTON_SAVE_TO_CLOUD);
        }
        int iM34815La = m34815La(emMessage.getMsgId());
        if (type == EMMessage.Type.VOICE && emMessage.status() == EMMessage.Status.SUCCESS && iM34815La == 0) {
            arrayList.add(PopupItemButton.BUTTON_TO_TEXT);
        }
        if (type == EMMessage.Type.TXT && attachment == null) {
            try {
                stringAttribute = emMessage.getStringAttribute("expression_id");
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                stringAttribute = null;
            }
            booleanAttribute = emMessage.getBooleanAttribute(C8560b.f28094c, false);
            if (TextUtils.isEmpty(stringAttribute) && !booleanAttribute) {
                arrayList.add(PopupItemButton.BUTTON_COPY);
                arrayList.add(PopupItemButton.BUTTON_FORWARD);
            }
        } else {
            if (m34852ia(emMessage, attachment)) {
                arrayList.add(PopupItemButton.BUTTON_FORWARD);
            }
            booleanAttribute = false;
        }
        if ((emMessage.direct() == EMMessage.Direct.SEND || m34906Ua()) && !booleanAttribute && emMessage.status() == EMMessage.Status.SUCCESS && (attachment == null || attachment.getAttachmentType() != 19)) {
            arrayList.add(PopupItemButton.BUTTON_WITHDRAW);
        }
        arrayList.add(PopupItemButton.BUTTON_DELETE);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            switch (C8908g1.f30067a[((PopupItemButton) arrayList.get(i11)).ordinal()]) {
                case 1:
                    c10217h.m39036c(C8207R.string.topiclist_code_Copy, new ViewOnClickListenerC8897d(emMessage));
                    break;
                case 2:
                    c10217h.m39036c(C8207R.string.save_to_cloud, new ViewOnClickListenerC8900e(emMessage, attachment));
                    break;
                case 3:
                    c10217h.m39036c(C8207R.string.grouplist_forward, new ViewOnClickListenerC8903f(emMessage, attachment));
                    break;
                case 4:
                    c10217h.m39036c(C8207R.string.common_menu_delete, new ViewOnClickListenerC8906g(emMessage));
                    break;
                case 5:
                    c10217h.m39036c(C8207R.string.message_notice_recall, new ViewOnClickListenerC8909h(emMessage));
                    break;
                case 6:
                    c10217h.m39036c(iM34815La == 1 ? C8207R.string.convert_to_text_hide : C8207R.string.convert_to_text, new ViewOnClickListenerC8912i(emMessage));
                    break;
                case 7:
                    c10217h.m39036c(C8207R.string.chat_room_text_remove, new ViewOnClickListenerC8915j(emMessage));
                    break;
            }
        }
        c10217h.m39046m();
        c10217h.m39043j(anchor, emMessage.direct() == EMMessage.Direct.RECEIVE);
        C6778g.m24682d().m24684b(c10217h);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: D4 */
    public C9922m mo29751D4() {
        return new C9922m(PageType.DEFAULT, null);
    }

    /* renamed from: Da */
    public void m34886Da(ChatMessageBody chatMessageBody) {
        Intent intent = new Intent(getContext(), (Class<?>) SelectChatFragment.class);
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36861j);
        bundle.putInt(C10883e.f36845b, C10883e.f36861j);
        bundle.putInt(C10883e.f36847c, C10883e.f36844a0);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.add(chatMessageBody);
        bundle.putParcelableArrayList("chatMessageBodyList", arrayList);
        bundle.putParcelable("EMMessageBody", chatMessageBody);
        bundle.putBoolean("choiceModel", false);
        intent.putExtras(bundle);
        C37442g.m153804b(getContext(), intent);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: F1 */
    public void mo29754F1(int operation) {
        if (operation == C8207R.string.attach_video) {
            C22784o.m91417q(getActivity());
        }
        if (operation == -1) {
            m34910ab();
            return;
        }
        if (operation == C8207R.string.attach_take_pic) {
            m34824Pb();
            return;
        }
        if (operation == C8207R.string.album_title) {
            m34917ma();
            return;
        }
        if (operation == C8207R.string.attach_red_packet) {
            m34887Fb();
            return;
        }
        if (operation == C8207R.string.attach_note) {
            m34919pa();
            return;
        }
        if (operation == C8207R.string.attach_my) {
            m34921ra();
            return;
        }
        if (operation == C8207R.string.attach_yun_pan) {
            m34818Ma();
            return;
        }
        if (operation == C8207R.string.attach_topic) {
            m34925ta();
            return;
        }
        if (operation == C8207R.string.attach_sync_ppt) {
            m34923sa();
            return;
        }
        if (operation == C8207R.string.attach_group) {
            m34916la();
            return;
        }
        if (operation == C8207R.string.attach_chat_group) {
            m34915ja();
            return;
        }
        if (operation == C8207R.string.attach_location) {
            m34918na();
            return;
        }
        if (operation == C8207R.string.attach_local_file) {
            m34854ka();
            return;
        }
        if (operation == C8207R.string.attach_meeting) {
            return;
        }
        if (operation == C8207R.string.attach_note_discuss) {
            m34920qa();
        } else if (operation == C8207R.string.attach_microcourse) {
            m34861oa();
        }
    }

    /* renamed from: Fb */
    public void m34887Fb() {
        Intent intent = new Intent(getContext(), (Class<?>) CreateRedPacketFragment.class);
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setStype("10");
        Clazz clazz = this.f30005H;
        if (clazz != null) {
            redPaperParam.setSid(clazz.f23564id);
            redPaperParam.setName(this.f30005H.name);
        }
        intent.putExtra(C10883e.f36843a, C10883e.f36852e0);
        intent.putExtra("attachs", redPaperParam);
        C37442g.m153808f(this, intent, 65346);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: G2 */
    public HashMap<String, String> mo32472G2(EMMessage emMessage, String url) {
        return new HashMap<>();
    }

    /* renamed from: Ib */
    public void m34890Ib(String filePath, String fileName, String length, boolean isResend) throws NumberFormatException {
        if (new File(filePath).exists()) {
            EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.VOICE);
            eMMessageCreateSendMessage.setTo(this.f30036y);
            eMMessageCreateSendMessage.addBody(new EMVoiceMessageBody(new File(filePath), Integer.parseInt(length)));
            m34884Ab(eMMessageCreateSendMessage);
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: K */
    public void mo29763K() {
        for (int i11 = 51; i11 < 60; i11++) {
            Message message = new Message();
            message.what = 10;
            message.arg1 = 60 - i11;
            this.f30008K.sendMessageDelayed(message, i11 * 1000);
        }
        this.f30008K.sendEmptyMessageDelayed(9, 60200L);
    }

    /* renamed from: Ka */
    public String m34893Ka() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(CameraActivity.f86722A, 0);
            jSONObject.put(ChatTableChatsProperty.CHAT_ID, this.f30036y);
            return jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: Kb */
    public final void m34894Kb(final int members) {
        if (this.f30024m != null) {
            getActivity().runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.chat.ui.w
                @Override // java.lang.Runnable
                public final void run() {
                    ChatRoomFragment.m34858n9(this.f33365a, members);
                }
            });
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: N3 */
    public void mo29768N3(SmileUtils.C10002a smileData) {
        this.f30025n.m34512N3(smileData);
    }

    /* renamed from: Na */
    public final void m34895Na() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C35305a.m140481l());
        webViewerParams.setUseClientTool(0);
        webViewerParams.setToolbarType(0);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, f29978b1);
    }

    /* renamed from: Rb */
    public final void m34901Rb() {
        if (this.f30010M) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("ChatRoomFragment", "updateChatRoomMembers..");
        this.f30010M = true;
        C40496a.m164887c().mo31222a(new C8905f1()).mo31205b(new C8902e1());
    }

    /* renamed from: Sa */
    public boolean m34902Sa(String id2) {
        synchronized (this.f30012O) {
            if (id2 != null) {
                try {
                    if (!id2.isEmpty()) {
                        Iterator<String> it = this.f30012O.iterator();
                        while (it.hasNext()) {
                            if (id2.equals(it.next())) {
                                return true;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return false;
        }
    }

    /* renamed from: Ua */
    public boolean m34906Ua() {
        EMChatRoom eMChatRoom = this.f30037z;
        if (eMChatRoom == null) {
            return false;
        }
        return eMChatRoom.getOwner().equals(AccountManager.m97946E().m97969F().getUid());
    }

    /* renamed from: Va */
    public boolean m34907Va(int y11) {
        if (this.f30030s == 0) {
            int height = getView().getHeight();
            this.f30030s = height;
            this.f30031t = height / 5;
        }
        return y11 >= this.f30030s - this.f30031t;
    }

    /* renamed from: Xa */
    public void m34908Xa(String username, boolean inMuteList) {
        String str;
        if (username == null || username.isEmpty() || (str = this.f30036y) == null || str.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(username);
        EMClient.getInstance().chatroomManager().asyncMuteChatRoomMembers(this.f30036y, arrayList, 86400000L, new C8899d1());
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: Y4 */
    public void mo32480Y4(Object data) {
        if (data instanceof String) {
            m34889Hb((String) data, null);
            return;
        }
        if (data instanceof ExpressionInfo) {
            mo29784i3((ExpressionInfo) data);
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("ChatRoomFragment", "data = " + data);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: Y7 */
    public void mo32481Y7(final EMMessage emMessage) {
        if (emMessage == null) {
            return;
        }
        String msgId = emMessage.getMsgId();
        VoiceToTextCacheBean voiceToTextCacheBeanM153793e = C10026l0.m38287g().m153793e(msgId);
        if (voiceToTextCacheBeanM153793e != null) {
            voiceToTextCacheBeanM153793e.setShowStatus(voiceToTextCacheBeanM153793e.getShowStatus() == 1 ? 0 : 1);
            this.f30027p.notifyDataSetChanged();
            return;
        }
        String stringAttribute = emMessage.getStringAttribute("voiceToTextShow", null);
        if (TextUtils.isEmpty(stringAttribute)) {
            m34835Wa(emMessage);
            return;
        }
        VoiceToTextCacheBean voiceToTextCacheBean = new VoiceToTextCacheBean();
        voiceToTextCacheBean.setId(msgId);
        voiceToTextCacheBean.setText(stringAttribute);
        voiceToTextCacheBean.setShowStatus(1);
        emMessage.setAttribute("voiceToTextShowIfValid", "RESET");
        C10026l0.m38287g().mo38185a(msgId, voiceToTextCacheBean);
        this.f30027p.notifyDataSetChanged();
    }

    /* renamed from: ab */
    public void m34910ab() {
        AlbumItem albumItemM91292e;
        C22758b c22758b = this.f30004G;
        if (c22758b == null || (albumItemM91292e = c22758b.m91292e(getActivity())) == null) {
            return;
        }
        if (albumItemM91292e.getTokenTime() > m34888Ha() && System.currentTimeMillis() - albumItemM91292e.getTokenTime() <= 600000) {
            m34892Jb(albumItemM91292e.getTokenTime());
            String mediaPath = albumItemM91292e.getMediaPath();
            if (C26117w.m106867s(mediaPath)) {
                mediaPath = albumItemM91292e.getMediaPath();
            }
            if (C26117w.m106867s(mediaPath)) {
                return;
            }
            ComponentCallbacks2C5403c.m17356G(this).load(mediaPath).m17547m1(this.f30033v.f33024a);
            this.f30033v.m37962c(mediaPath);
            this.f30007J.postDelayed(new RunnableC8942u(), 300L);
            this.f30007J.postDelayed(new RunnableC8946w(), 5300L);
        }
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: b4 */
    public void mo32484b4(Uri uri, EMMessage message, boolean isOriginal) {
        if (message == null || this.f29998A == null) {
            C6335d.m22919d().m23008u().mo22907e("ChatRoomFragment", "reSendMedia error");
            return;
        }
        if (message.getType() == EMMessage.Type.IMAGE) {
            this.f29998A.m32655R(message, isOriginal);
        } else {
            this.f29998A.m32679Z1(uri, message);
        }
        this.f29998A.m32692h1();
    }

    /* renamed from: eb */
    public void m34911eb(ChatLiveInfo2 chatLiveInfo) {
        LiveParams liveParams = new LiveParams();
        liveParams.setPuid(Integer.parseInt(chatLiveInfo.getPuid()));
        liveParams.setStreamName(chatLiveInfo.getStreamName());
        liveParams.setVdoid(chatLiveInfo.getVdoid());
        liveParams.setPushUrl(chatLiveInfo.getPushUrl());
        liveParams.setViewerName(chatLiveInfo.getViewerName());
        liveParams.setPullUrl(chatLiveInfo.getPullUrl());
        liveParams.setChatRoomId(chatLiveInfo.getChatRoomId());
        liveParams.setLiveTitle(chatLiveInfo.getLiveTitle());
        liveParams.setLiveIntroduce(chatLiveInfo.getLiveIntroduce());
        liveParams.setIconUrl(chatLiveInfo.getIconUrl());
        liveParams.setUserName(chatLiveInfo.getUserName());
        String strM107913D = C41243d.m166798a().m107913D(liveParams);
        if (!C16689r1.m64771c()) {
            m34913gb(strM107913D, null);
            ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
            contactPersonInfo.setName(chatLiveInfo.getUserName());
            contactPersonInfo.setPic(chatLiveInfo.getIconUrl());
            return;
        }
        if (C16689r1.m64770b() != 1) {
            C16689r1.m64774f(getContext());
            return;
        }
        if (liveParams.equals(C16622e.m64612a().m64616c().getLiveParams())) {
            CustomerDialog customerDialog = new CustomerDialog(getContext());
            customerDialog.m24879v("此直播正在观看").m24869N(C7649b.f24733I, new DialogInterfaceOnClickListenerC8898d0());
            customerDialog.show();
        } else {
            try {
                C16622e.m64612a().m64616c().m63987C(liveParams, liveParams.getLiveTitle());
            } catch (LiveException e11) {
                C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
            }
        }
    }

    /* renamed from: gb */
    public void m34913gb(String data, String subTitle) {
        try {
            LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(data).toString(), LiveParams.class);
            if (liveParams == null) {
                return;
            }
            if (liveParams.getIsYunShi() == 1) {
                C21727k1.m86033i(getContext(), liveParams, liveParams.getLiveTitle());
            } else {
                C16651j3.m64722p(getContext(), data, subTitle);
                m34928xa();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: ib */
    public void m34914ib() {
        if (this.f30021j.m38498g()) {
            this.f30007J.post(new RunnableC8920k1());
        }
        this.f29998A.m32692h1();
    }

    /* renamed from: ja */
    public void m34915ja() {
        Intent intent = new Intent(getContext(), (Class<?>) MyChatGroupsActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36879s);
        intent.putExtra("choiceModel", true);
        startActivityForResult(intent, 65350);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: n4 */
    public void mo32489n4() {
        new C18585c(getActivity(), 10).m73060i(System.currentTimeMillis());
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: n8 */
    public void mo32490n8(String uid) {
        this.f30002E.m34160h(uid);
    }

    /* renamed from: na */
    public void m34918na() {
        startActivityForResult(new Intent(getContext(), (Class<?>) MyLocationMapActivity.class), 65360);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    public void notifyDataSetChanged() {
        this.f30027p.notifyDataSetChanged();
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: o5 */
    public ChatRecordManager mo32492o5() {
        return this.f29998A;
    }

    /* renamed from: pa */
    public void m34919pa() {
        if (C33960f.m137134j(1000L)) {
            return;
        }
        C18599q.m73210N(getActivity(), this, 65363, 65317, null, 0, 10);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: r4 */
    public EMConversation mo32493r4() {
        return this.f30000C;
    }

    /* renamed from: rb */
    public void m34922rb(Attachment attachment) {
        if (attachment == null) {
            return;
        }
        if (attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            if (att_chat_course == null) {
                return;
            }
            if (att_chat_course.getMsgStatus() == 1) {
                C8717g0.m33237I0(m34874va(attachment));
                this.f29998A.m32692h1();
                return;
            }
        } else if (attachment.getAttachmentType() == 19) {
            C40496a.m164887c().m31224b(new C8895c0(C21883s.m86809O6(C8280a.m31746a(attachment))), this.f30035x).execute();
        }
        m34924sb(attachment, C41243d.m166798a().m107913D(attachment), C8280a.m31748c(attachment));
    }

    /* renamed from: sb */
    public void m34924sb(Attachment attachment, String attachmentStr, String attType) {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.ChatRoom);
        eMMessageCreateSendMessage.addBody(new EMTextMessageBody("[" + attType + "]"));
        try {
            eMMessageCreateSendMessage.setAttribute("attachment", new JSONObject(attachmentStr));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        m34885Bb(eMMessageCreateSendMessage, attachment, false);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: t4 */
    public String mo32494t4(EMMessage emMessage) {
        return "";
    }

    /* renamed from: tb */
    public void m34926tb(final List<Attachment> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C40496a.m164887c().mo31222a(new C8952z(list)).execute();
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: u8 */
    public void mo32496u8(EMMessage curMessage, boolean edit, boolean isReplay) {
        this.f30022k.setVisibility(0);
        C40496a.m164887c().m31224b(new C8930o(curMessage, edit, isReplay), this.f30035x).mo31205b(new C8927n());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updateChatList(C32559k0 event) {
        this.f30027p.notifyDataSetChanged();
    }

    /* renamed from: wb */
    public void m34927wb(ExpressionInfo expressionInfo) {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        EMTextMessageBody eMTextMessageBody = new EMTextMessageBody("[" + expressionInfo.getDescription() + "]");
        eMMessageCreateSendMessage.setAttribute("expression_id", expressionInfo.getResName());
        eMMessageCreateSendMessage.addBody(eMTextMessageBody);
        m34884Ab(eMMessageCreateSendMessage);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: x4 */
    public void mo32497x4(View anchor, EMMessage emMessage, String text) {
        C10217h c10217h = new C10217h(getContext());
        c10217h.m39036c(C8207R.string.topiclist_code_Copy, new ViewOnClickListenerC8921l(text));
        c10217h.m39036c(C8207R.string.convert_to_text_hide, new ViewOnClickListenerC8924m(emMessage));
        c10217h.m39046m();
        c10217h.m39043j(anchor, emMessage.direct() == EMMessage.Direct.RECEIVE);
        C6778g.m24682d().m24684b(c10217h);
    }

    /* renamed from: za */
    public void m34930za(int forwardMode, SourceData data, ArrayList<Attachment> attachmentList, int requestCode) {
        Intent intent = new Intent(getContext(), (Class<?>) ForwardActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(ForwardActivity.f45700A1, data);
        bundle.putInt(ForwardActivity.f45753z1, forwardMode);
        bundle.putParcelableArrayList("attachments", attachmentList);
        intent.putExtras(bundle);
        startActivityForResult(intent, requestCode);
    }

    /* renamed from: La */
    private int m34815La(String msgId) {
        VoiceToTextCacheBean voiceToTextCacheBeanM153793e = C10026l0.m38287g().m153793e(msgId);
        if (voiceToTextCacheBeanM153793e != null) {
            return voiceToTextCacheBeanM153793e.getShowStatus();
        }
        return 0;
    }

    /* renamed from: Ra */
    private void m34827Ra(View view) {
        C6335d.m22919d().mo22909i("ChatRoomFragment", "injectViews");
        this.f30020i = (TextView) view.findViewById(C8207R.id.tv_no_message_tip);
        this.f30023l = (TextView) view.findViewById(C8207R.id.tvAtMe);
        this.f30024m = (TextView) view.findViewById(C8207R.id.tvChatRoomMembersCount);
        this.f30021j = (ChatRecordListView) view.findViewById(C8207R.id.lv_chat_his);
        this.f30028q = (VoiceRcdWindow) view.findViewById(C8207R.id.window_voice_rcd);
        this.f30034w = view.findViewById(C8207R.id.vMask);
        this.f30026o = (ViewGroup) view.findViewById(C8207R.id.fl_footer);
        this.f30022k = view.findViewById(C8207R.id.viewLoading);
        this.f30024m.setOnClickListener(new ViewOnClickListenerC8944v());
        this.f30021j.setOnTouchListener(new ViewOnTouchListenerC8907g0());
        this.f30021j.m38492a();
        this.f30021j.setOnRefreshListener(new C8910h0());
        C9874d4 c9874d4 = new C9874d4(getContext());
        this.f30033v = c9874d4;
        c9874d4.m37963d(new C8896c1());
        this.f30007J.postDelayed(new RunnableC8911h1(view.findViewById(C8207R.id.viewLoading2)), 800L);
    }

    /* renamed from: Ub */
    private void m34831Ub(Uri uri) {
        C8775r3.m33954v(getContext()).m33959E(getActivity(), uri, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Vb */
    public void m34833Vb(final EMMessage emMessage) {
        boolean zM34906Ua = m34906Ua();
        if (!zM34906Ua && emMessage.direct() == EMMessage.Direct.SEND) {
            if (System.currentTimeMillis() - emMessage.getMsgTime() > 86400000) {
                C6518a.m23605j(getContext(), C8207R.string.can_recall_messages).m23623s();
                return;
            }
        }
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.ChatRoom);
        eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28098e));
        eMMessageCreateSendMessage.setTo(this.f30036y);
        eMMessageCreateSendMessage.setAttribute(RemoteMessageConst.MSGID, emMessage.getMsgId());
        if (zM34906Ua && emMessage.direct() != EMMessage.Direct.SEND) {
            eMMessageCreateSendMessage.setAttribute("msgId_from", emMessage.getFrom());
            eMMessageCreateSendMessage.setAttribute("msgId_time", emMessage.getMsgTime());
        }
        eMMessageCreateSendMessage.setMessageStatusCallback(new C8951y0(emMessage, eMMessageCreateSendMessage, zM34906Ua));
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
    }

    /* renamed from: Wa */
    private void m34835Wa(final EMMessage emMessage) {
        String localUrl = ((EMVoiceMessageBody) emMessage.getBody()).getLocalUrl();
        File file = new File(localUrl);
        if (file.exists() && file.isFile()) {
            String msgId = emMessage.getMsgId();
            VoiceToTextCacheBean voiceToTextCacheBean = new VoiceToTextCacheBean();
            voiceToTextCacheBean.setId(msgId);
            voiceToTextCacheBean.setShowStatus(2);
            this.f30027p.notifyDataSetChanged();
            C10026l0.m38287g().mo38185a(msgId, voiceToTextCacheBean);
            C8815z3.m34330o(this, getContext(), localUrl, new C8932p(msgId, emMessage));
            return;
        }
        C6518a.m23606k(getContext(), "操作失败,请稍候重试").m23623s();
        C40496a.m164887c().m31224b(new C8936r(emMessage), this.f30035x).mo31205b(new C8934q());
    }

    /* renamed from: cb */
    private void m34844cb(final EMMessage emMessage) {
        if (emMessage.getType() == EMMessage.Type.VOICE) {
            m34802Ea(emMessage);
            return;
        }
        if (emMessage.getType() == EMMessage.Type.IMAGE) {
            this.f30022k.setVisibility(0);
            C40496a.m164887c().m31224b(new C8939s0(emMessage), this.f30035x).mo31205b(new C8937r0(emMessage));
        } else {
            if (emMessage.getType() == EMMessage.Type.TXT) {
                String message = ((EMTextMessageBody) emMessage.getBody()).getMessage();
                SourceData sourceData = new SourceData();
                ArrayList arrayList = new ArrayList();
                arrayList.add(new SourceData.ContentInfo(message));
                sourceData.setTextContent(arrayList);
                m34930za(4, sourceData, null, 65365);
                return;
            }
            m34795Ba(emMessage.getType(), emMessage.getBody());
        }
    }

    /* renamed from: db */
    private void m34846db(final AlbumResult result) {
        if (result.getSelectedList() == null) {
            return;
        }
        UriFile.factory().mo22841d().mo22829b(getContext(), result.getSelectedList()).observe(this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChatRoomFragment.m34860o9(this.f33401a, result, (List) obj);
            }
        });
    }

    /* renamed from: ia */
    private boolean m34852ia(EMMessage emMessage, Attachment attachment) {
        EMMessage.Type type = emMessage.getType();
        if (type == EMMessage.Type.IMAGE || type == EMMessage.Type.VOICE) {
            return true;
        }
        if (type != EMMessage.Type.TXT) {
            return false;
        }
        if (attachment == null) {
            return true;
        }
        if (attachment.getAttachmentType() == 19) {
            return false;
        }
        if (attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            if (att_chat_course != null && (att_chat_course.getType() == 4 || att_chat_course.getAtype() == 14)) {
                return true;
            }
            return false;
        }
        if (attachment.getAtt_notice() == null || !"homework".equals(attachment.getAtt_notice().getTag())) {
            return true;
        }
        return false;
    }

    /* renamed from: mb */
    private void m34857mb(final Attachment attachment) {
        C10365p.m39541a(getContext(), new C8922l0(attachment));
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m34858n9(ChatRoomFragment chatRoomFragment, int i11) {
        chatRoomFragment.getClass();
        chatRoomFragment.f30024m.setText(String.format("%d人", Integer.valueOf(i11)));
        C6784m.m24779o(chatRoomFragment.f30024m, chatRoomFragment.m34906Ua());
    }

    /* renamed from: nb */
    private void m34859nb(EMMessage emMessage) {
        if (emMessage.getType() == EMMessage.Type.IMAGE) {
            m34856lb(emMessage);
        } else if (emMessage.getType() == EMMessage.Type.VOICE) {
            m34866qb(emMessage);
        }
    }

    /* renamed from: o9 */
    public static /* synthetic */ void m34860o9(final ChatRoomFragment chatRoomFragment, final AlbumResult albumResult, List list) {
        chatRoomFragment.getClass();
        if (list == null) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        final ArrayList arrayList3 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UriFile uriFile = (UriFile) it.next();
            if (uriFile.getUri() != null) {
                if (C39260c.m159722o(C39260c.m159710c(uriFile.getName()))) {
                    arrayList.add(uriFile.getUri());
                } else {
                    String strM38217a = C10013f.m38217a(chatRoomFragment.f30000C, uriFile.getUri().getPath());
                    if (!TextUtils.isEmpty(strM38217a)) {
                        arrayList2.add(uriFile.getUri());
                        arrayList3.add(strM38217a);
                    }
                }
            }
        }
        C40506e.m164892a(chatRoomFragment.getContext(), arrayList2, arrayList3).observe(chatRoomFragment, new Observer() { // from class: com.chaoxing.mobile.chat.ui.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChatRoomFragment.m34868s9(this.f32966a, arrayList3, albumResult, arrayList, (Boolean) obj);
            }
        });
    }

    /* renamed from: p9 */
    public static /* synthetic */ void m34863p9(ChatRoomFragment chatRoomFragment, List list) {
        chatRoomFragment.getClass();
        C6335d.m22919d().m23008u().mo22909i("ChatRoomFragment", "setListAllPerson..onChanged");
        if (chatRoomFragment.f30025n != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) it.next();
                if (contactPersonInfo != null) {
                    contactPersonInfo.setManager(-1);
                }
            }
            chatRoomFragment.f30025n.m34548wa(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pb */
    public void m34864pb(final File file) {
        C10365p.m39541a(getContext(), new C8935q0(file));
    }

    /* renamed from: r9 */
    public static /* synthetic */ List m34867r9(ChatRoomFragment chatRoomFragment, List list, MutableLiveData mutableLiveData) {
        chatRoomFragment.getClass();
        C6335d.m22919d().m23008u().mo22909i("ChatRoomFragment", "newJob..");
        C35189c c35189cM139842N = C35189c.m139842N(chatRoomFragment.getContext());
        ArrayList<String> arrayList = new ArrayList(chatRoomFragment.f30037z.getAdminList());
        arrayList.addAll(chatRoomFragment.f30037z.getMemberList());
        String owner = chatRoomFragment.f30037z.getOwner();
        arrayList.remove(owner);
        arrayList.add(0, owner);
        arrayList.remove("admin");
        arrayList.remove("系统管理员");
        ArrayList arrayList2 = new ArrayList();
        for (String str : arrayList) {
            ContactPersonInfo contactPersonInfoM139874Q = c35189cM139842N.m139874Q(str);
            if (!list.contains(contactPersonInfoM139874Q)) {
                if (contactPersonInfoM139874Q != null) {
                    list.add(contactPersonInfoM139874Q);
                } else {
                    arrayList2.add(str);
                }
            }
        }
        C6335d.m22919d().m23008u().mo22909i("ChatRoomFragment", arrayList.size() + " = updateMembers..listAllPerson = " + list.size() + "uids = " + arrayList2.size());
        mutableLiveData.postValue(list);
        chatRoomFragment.f30016S = false;
        chatRoomFragment.m34894Kb(arrayList.size());
        return arrayList2;
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m34868s9(ChatRoomFragment chatRoomFragment, List list, AlbumResult albumResult, List list2, Boolean bool) {
        chatRoomFragment.getClass();
        if (bool == Boolean.TRUE) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!TextUtils.isEmpty(str)) {
                    chatRoomFragment.m34929yb(new File(str), albumResult.isChooseOriginal());
                }
            }
        }
        if (!C33960f.m137131g(list2)) {
            C8775r3.m33954v(chatRoomFragment.getContext()).m33960F(chatRoomFragment.getActivity(), list2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ua */
    public void m34871ua(String text) {
        C32778a.m133243c(getContext()).m133251i(ClipData.newPlainText(null, text));
        C6518a.m23605j(this.f26984e, C8207R.string.copy_success_tip).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ya */
    public void m34881ya() throws IllegalStateException, Resources.NotFoundException, NumberFormatException {
        int iM97455l;
        C6335d.m22919d().m23008u().mo22909i("ChatRoomFragment", "endRecord..");
        AudioManager audioManager = this.f30011N;
        if (audioManager != null) {
            audioManager.abandonAudioFocus(null);
        }
        this.f30008K.removeMessages(9);
        this.f30008K.removeMessages(10);
        this.f30028q.setVisibility(8);
        this.f30025n.m34523U9();
        if (this.f30028q.m38934b()) {
            this.f30032u.m97448c();
        } else {
            try {
                iM97455l = this.f30032u.m97455l();
            } catch (Exception e11) {
                e11.printStackTrace();
                iM97455l = 0;
            }
            String string = getResources().getString(C8207R.string.recording_without_permission);
            String string2 = getResources().getString(C8207R.string.the_recording_time_is_too_short);
            getResources().getString(C8207R.string.send_failure_please);
            if (iM97455l > 0) {
                m34890Ib(this.f30032u.m97450g(this.f26984e), this.f30032u.m97449f(this.f30036y), Integer.toString(iM97455l), false);
            } else if (iM97455l == 401) {
                C6518a.m23606k(getContext(), string).m23623s();
            } else {
                C6518a.m23606k(getContext(), string2).m23623s();
            }
        }
        this.f30028q.setCancelRecord(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zb */
    public void m34883zb(String filePath) {
        if (TextUtils.isEmpty(filePath)) {
            return;
        }
        m34929yb(new File(filePath), false);
    }

    @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
    /* renamed from: G8 */
    public void mo32722G8(C8775r3.n videoInfo) {
        if (TextUtils.isEmpty(videoInfo.m33997g())) {
            EMMessage eMMessageCreateTxtSendMessage = EMMessage.createTxtSendMessage("[视频]", this.f30036y);
            eMMessageCreateTxtSendMessage.setAttribute("temp_video_path", videoInfo.m33996f());
            C8717g0.m33237I0(eMMessageCreateTxtSendMessage);
            videoInfo.m34009s(eMMessageCreateTxtSendMessage.getMsgId());
            this.f29998A.m32693i1();
        }
    }

    /* renamed from: Ha */
    public long m34888Ha() {
        return getContext().getSharedPreferences("recent_picture", 0).getLong("last_picture_time", 0L);
    }

    /* renamed from: Hb */
    public void m34889Hb(CharSequence content, InterfaceC24110v operable) {
        String string = content.toString();
        if (TextUtils.isEmpty(string.trim())) {
            C6518a.m23606k(getContext(), "不能发送空白消息").m23623s();
            return;
        }
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.ChatRoom);
        eMMessageCreateSendMessage.addBody(new EMTextMessageBody(string));
        C40496a.m164886b().mo31222a(new C8894c(string, eMMessageCreateSendMessage)).mo31205b(new C8891b(eMMessageCreateSendMessage, operable));
    }

    /* renamed from: Jb */
    public void m34892Jb(long time) {
        SharedPreferences.Editor editorEdit = getContext().getSharedPreferences("recent_picture", 0).edit();
        editorEdit.putLong("last_picture_time", time);
        editorEdit.commit();
    }

    @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
    /* renamed from: N5 */
    public void mo32723N5(C8775r3.n videoInfo, String errorMsg) {
        if (!C26119y.m106919e0(getContext()) && !TextUtils.isEmpty(errorMsg)) {
            C6518a.m23606k(getContext(), errorMsg).m23623s();
        }
    }

    /* renamed from: Ob */
    public void m34897Ob() {
        C8815z3.m34313D(getContext());
    }

    /* renamed from: Pa */
    public void m34898Pa(EMMessage message) {
        String strAction = ((EMCmdMessageBody) message.getBody()).action();
        if (C8560b.f28096d.equals(strAction)) {
            try {
                if (this.f30037z != null && message.getChatType() == EMMessage.ChatType.ChatRoom && TextUtils.equals(this.f30037z.getId(), message.getTo())) {
                    boolean z11 = true;
                    if (message.getIntAttribute(NotificationCompat.GROUP_KEY_SILENT) != 1) {
                        z11 = false;
                    }
                    m34896Oa(z11);
                    return;
                }
                return;
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                return;
            }
        }
        if (C8560b.f28100f.equals(strAction)) {
            if (message.getTo().equals(this.f30036y)) {
                m34914ib();
            }
        } else if (message.getTo().equals(this.f30036y)) {
            m34914ib();
        }
    }

    /* renamed from: Qa */
    public void m34899Qa() {
        getView().setOnTouchListener(new ViewOnTouchListenerC8953z0());
    }

    /* renamed from: Qb */
    public final void m34900Qb() {
        EMClient.getInstance().chatroomManager().asyncFetchChatRoomFromServer(this.f30036y, new C8917j1());
    }

    /* renamed from: Sb */
    public final LiveData<List<ContactPersonInfo>> m34903Sb() {
        boolean z11;
        C6335d.m22919d().m23008u().mo22909i("ChatRoomFragment", "updateMembers..");
        final MutableLiveData mutableLiveData = new MutableLiveData();
        final List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("emChatRoom == null = ");
        if (this.f30037z == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        sb2.append(z11);
        sb2.append(" || needUpdateMember = ");
        sb2.append(this.f30016S);
        abstractC6346oM23008u.mo22909i("ChatRoomFragment", sb2.toString());
        if (this.f30037z != null && this.f30016S) {
            C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.ui.y
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return ChatRoomFragment.m34867r9(this.f33408a, listSynchronizedList, mutableLiveData);
                }
            }).mo31205b(new C8914i1(listSynchronizedList, mutableLiveData));
        }
        return mutableLiveData;
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: T2 */
    public Activity mo32479T2() {
        return getActivity();
    }

    /* renamed from: Ta */
    public boolean m34904Ta(EMMessage emMessage) {
        if (TextUtils.equals(this.f30036y, C8717g0.m33271e0(emMessage))) {
            return true;
        }
        return false;
    }

    /* renamed from: Tb */
    public final void m34905Tb(final EMChatRoom group) {
        C40496a.m164887c().m31224b(new C8940t(group), this.f30035x).mo31205b(new C8938s());
    }

    @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
    /* renamed from: W3 */
    public void mo32724W3(C8775r3.n videoInfo, Attachment attachment) {
        if (TextUtils.isEmpty(videoInfo.m33997g())) {
            return;
        }
        EMMessage message = this.f30000C.getMessage(videoInfo.m33997g(), true);
        message.setAttribute("temp_video_path", "");
        try {
            message.setAttribute("attachment", new JSONObject(C41243d.m166798a().m107913D(attachment)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        m34885Bb(message, attachment, false);
    }

    /* renamed from: Za */
    public final void m34909Za() {
        m34903Sb().observe(this, new Observer() { // from class: com.chaoxing.mobile.chat.ui.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChatRoomFragment.m34863p9(this.f32958a, (List) obj);
            }
        });
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: f6 */
    public void mo29781f6(CharSequence text, ChatMsgReply chatMsgReply, InterfaceC24110v operable) {
        m34889Hb(text, operable);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: i3 */
    public void mo29784i3(ExpressionInfo expressionInfo) {
        m34927wb(expressionInfo);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: j8 */
    public void mo32488j8(String userId) {
        startActivity(C24702w.m101055b(getContext(), null, userId));
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatFooterFragment.InterfaceC8843n
    /* renamed from: l2 */
    public void mo34573l2() {
        C6335d.m22919d().m23008u().mo22909i("ChatRoomFragment", "onClickRecordVoice...");
        if (this.f30028q.getVisibility() == 8) {
            m34897Ob();
            this.f30028q.setVisibility(0);
            new C38876c(this).m158743q("android.permission.RECORD_AUDIO").subscribe(new C8888a());
        }
    }

    /* renamed from: la */
    public void m34916la() {
        C14123t.m54263b().m54276n(this.f30014Q);
        C14123t.m54264f(getContext());
    }

    /* renamed from: ma */
    public void m34917ma() {
        AlbumSelector.m27593c().m27601d(2).m27604g(9).m27605h(true).m27606i(AlbumSelector.UriMode.MEDIA).m27610m(this, 65314);
        C41939h.m169691c().m169698j();
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: o3 */
    public void mo32491o3(final List<C8559a> tempListMessage) {
        getActivity().runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.chat.ui.z
            @Override // java.lang.Runnable
            public final void run() {
                ChatRoomFragment.m34865q9(this.f33415a, tempListMessage);
            }
        });
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (getActivity() instanceof InterfaceC8100a) {
            ((InterfaceC8100a) getActivity()).addMessageReceiver(this.f30019V);
        }
        this.f30002E = new C8787u0(getContext());
        this.f30036y = getArguments().getString("chatRoomId");
        this.f30005H = (Clazz) getArguments().getParcelable("clazz");
        this.f30011N = (AudioManager) getContext().getSystemService("audio");
        EMClient.getInstance().chatroomManager().joinChatRoom(this.f30036y, null);
        this.f30037z = EMClient.getInstance().chatroomManager().getChatRoom(this.f30036y);
        this.f30000C = EMClient.getInstance().chatManager().getConversation(this.f30036y, EMConversation.EMConversationType.ChatRoom, true);
        EMLog.m113212i("ChatRoomFragment", "createIfNotExists onActivityCreated = " + this.f30036y);
        ChatRecordManager chatRecordManager = new ChatRecordManager(getActivity(), this.f29999B);
        this.f29998A = chatRecordManager;
        chatRecordManager.m32646K1(true);
        this.f29998A.m32634C1(this.f30000C, true);
        this.f29998A.m32632B1(this);
        C9927n c9927n = new C9927n(getActivity(), this.f29999B);
        this.f30027p = c9927n;
        c9927n.m38012c(this);
        this.f30027p.m38016g(AccountManager.m97946E().m97969F().getPic());
        this.f30027p.m38014e(true);
        this.f30021j.setAdapter((BaseAdapter) this.f30027p);
        this.f29998A.m32645J1(this.f30021j);
        ChatFooterFragment chatFooterFragment = new ChatFooterFragment();
        this.f30025n = chatFooterFragment;
        chatFooterFragment.m34546ua(this);
        this.f30025n.m34539na(this.f30017T);
        getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_footer, this.f30025n).commitAllowingStateLoss();
        this.f30025n.m34540oa(this);
        this.f30032u = new C23912c(this.f30009L);
        m34900Qb();
        this.f30004G = new C22758b(getContext());
        m34899Qa();
        C8775r3.m33954v(getContext()).m33971m(this);
        this.f30003F = new C8923l1(this, null);
        this.f30025n.m34549xa(true);
        EMClient.getInstance().chatroomManager().addChatRoomChangeListener(this.f30003F);
        if (this.f30024m != null) {
            if (m34906Ua()) {
                this.f30024m.setVisibility(0);
            } else {
                this.f30024m.setVisibility(8);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Attachment attachment;
        ArrayList parcelableArrayListExtra;
        Parcelable[] parcelableArrayExtra;
        Attachment attachment2;
        DataHolder dataHolderM31229e;
        SelectNoteData selectNoteData;
        JCameraResult jCameraResult;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65313) {
            m34892Jb(System.currentTimeMillis());
            if (resultCode == -1 && (jCameraResult = (JCameraResult) data.getParcelableExtra("data")) != null) {
                int optMode = jCameraResult.getOptMode();
                if (optMode == 1) {
                    List<Uri> imageUris = jCameraResult.getImageUris();
                    if (imageUris != null && !imageUris.isEmpty()) {
                        Iterator<Uri> it = imageUris.iterator();
                        while (it.hasNext()) {
                            m34883zb(it.next().getSchemeSpecificPart());
                        }
                        return;
                    }
                    return;
                }
                if (optMode == 2) {
                    m34831Ub(jCameraResult.getVideoUri());
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65316) {
            if (resultCode != 1 && resultCode == 2) {
                getActivity().finish();
                return;
            }
            return;
        }
        if (requestCode == 65314) {
            if (resultCode == -1 && data != null) {
                m34846db(AlbumSelector.m27595e(data));
                return;
            }
            return;
        }
        if (requestCode == 65317) {
            if (resultCode == -1 && data != null) {
                String stringExtra = data.getStringExtra("_note_data_holder_id");
                ArrayList arrayList = new ArrayList();
                if (!TextUtils.isEmpty(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SelectNoteData.class)) != null && (selectNoteData = (SelectNoteData) dataHolderM31229e.m31236f()) != null) {
                    arrayList.addAll(selectNoteData);
                }
                if (arrayList.size() > 10) {
                    C6518a.m23606k(getContext(), "选择笔记数最多为10").m23623s();
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Parcelable parcelable = (Parcelable) it2.next();
                        if (parcelable instanceof NoteBook) {
                            List<Attachment> listM54310f = C14130c.m54310f(this.f26984e, (NoteBook) parcelable);
                            if (!arrayList2.isEmpty()) {
                                arrayList2.addAll(listM54310f);
                            }
                        } else if ((parcelable instanceof Note) || (parcelable instanceof NoteInfo)) {
                            Attachment attachmentM51837a = C13449m.m51837a(this.f26984e, (Note) parcelable, AccountManager.m97946E().m97969F());
                            if (attachmentM51837a != null) {
                                arrayList2.add(attachmentM51837a);
                            }
                        }
                    }
                }
                if (!arrayList2.isEmpty()) {
                    m34926tb(arrayList2);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65363) {
            if (resultCode == -1 && data != null && (attachment2 = (Attachment) data.getParcelableExtra("noteAttachment")) != null) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(attachment2);
                m34926tb(arrayList3);
                return;
            }
            return;
        }
        if (requestCode != 65318 && requestCode != 65320 && requestCode != 65321 && requestCode != 65328 && requestCode != 65360 && requestCode != 65362) {
            if (requestCode == 65337) {
                if (resultCode == -1 && data != null) {
                    this.f30007J.postDelayed(new RunnableC8901e0((ChatLiveInfo2) data.getParcelableExtra("chatLiveInfo")), 100L);
                    return;
                }
                return;
            }
            if (requestCode == 65346) {
                if (resultCode == -1 && data != null) {
                    m34922rb((Attachment) data.getParcelableExtra("attachment"));
                    return;
                }
                return;
            }
            int size = 0;
            if (requestCode == 65350 && data != null) {
                if (resultCode == -1) {
                    ArrayList<ConversationInfo> parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedItems");
                    if (parcelableArrayListExtra2 != null) {
                        size = parcelableArrayListExtra2.size();
                    }
                    if (size > 10) {
                        C6518a.m23606k(getContext(), "选择群聊数最多为10").m23623s();
                        return;
                    } else {
                        if (parcelableArrayListExtra2 != null) {
                            m34875vb(parcelableArrayListExtra2);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (requestCode == 65352) {
                if (resultCode == -1 && data != null) {
                    ArrayList<CloudDiskFile1> arrayListM39480g = C10355f0.m39480g(data.getStringExtra("value"), AccountManager.m97946E().m97969F());
                    if (arrayListM39480g != null) {
                        size = arrayListM39480g.size();
                    }
                    if (size > 10) {
                        C6518a.m23606k(getContext(), "选择电脑文件数最多为10").m23623s();
                        return;
                    } else {
                        if (arrayListM39480g != null) {
                            m34872ub(arrayListM39480g);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (requestCode == 65331) {
                if (resultCode == -1) {
                    m34831Ub(data.getData());
                    return;
                }
                return;
            }
            if (requestCode == 65332) {
                if (resultCode == -1) {
                    m34831Ub(Uri.fromFile(new File(data.getStringExtra("video_uri"))));
                    return;
                }
                return;
            }
            if (requestCode == 65353) {
                if (resultCode == -1 && data != null && (parcelableArrayExtra = data.getParcelableArrayExtra("files")) != null && parcelableArrayExtra.length > 0) {
                    CxFile[] cxFileArr = (CxFile[]) Arrays.copyOf(parcelableArrayExtra, parcelableArrayExtra.length, CxFile[].class);
                    ArrayList arrayList4 = new ArrayList();
                    int length = cxFileArr.length;
                    while (size < length) {
                        arrayList4.add(cxFileArr[size].uri());
                        size++;
                    }
                    UploadParams uploadParams = new UploadParams();
                    uploadParams.setDestination("/Upload-Files");
                    uploadParams.setMode(2);
                    startActivityForResult(C10363n.m39540a(getContext(), arrayList4, uploadParams), 65366);
                    return;
                }
                return;
            }
            if (requestCode == 65366) {
                if (resultCode == -1 && data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("data")) != null && !parcelableArrayListExtra.isEmpty()) {
                    m34926tb(C10355f0.m39484i(parcelableArrayListExtra));
                    return;
                }
                return;
            }
            if (requestCode == 65361 && resultCode == -1 && data != null && (attachment = (Attachment) data.getParcelableExtra("noteAttachment")) != null) {
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(attachment);
                m34926tb(arrayList5);
                return;
            }
            return;
        }
        if (resultCode == -1 && data != null) {
            m34926tb(data.getParcelableArrayListExtra("attachmentList"));
        }
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.activity_chat_room, (ViewGroup) null);
        m34827Ra(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if ((getActivity() instanceof InterfaceC8100a) && this.f30019V != null) {
            ((InterfaceC8100a) getActivity()).removeMessageReceiver(this.f30019V);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f30002E.m34157e();
        C8775r3.m33954v(getContext()).m33962H(this);
        EMClient.getInstance().chatroomManager().removeChatRoomListener(this.f30003F);
        this.f30004G.m91288a();
        this.f30004G = null;
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        EMClient.getInstance().chatManager().removeMessageListener(this.f30018U);
        EventBus.getDefault().unregister(this);
        C10245a.m39087b().m39088a(new SelectTextEvent("dismissAllIns"));
        if (this.f30011N != null && !VoiceCallManager.m32820i0() && !LessonOnlineManager.m41792q5() && this.f30011N.getMode() != 0) {
            this.f30011N.setMode(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (this.f30024m != null) {
            if (m34906Ua()) {
                this.f30024m.setVisibility(0);
            } else {
                this.f30024m.setVisibility(8);
            }
        }
        EMClient.getInstance().chatManager().addMessageListener(this.f30018U);
        m34914ib();
        EventBus.getDefault().register(this);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void openRedPacket(C39511a event) {
        if (event.m160345a() == getContext()) {
            C10014f0.m38228g(getContext(), event.m160346b(), C10883e.f36852e0);
        }
    }

    /* renamed from: qa */
    public void m34920qa() {
        C18599q.m73234w(getContext(), this, 8, null, null, false, false, false, false, false, null, true, 65361);
    }

    /* renamed from: ra */
    public void m34921ra() {
        Intent intentM84913ra = ResourceSelectorFragment.m84913ra(getContext(), ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal());
        if (intentM84913ra != null) {
            startActivityForResult(intentM84913ra, 65319);
        }
        C21592x.m85366d().m85374i(this.f30013P);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void refreshChatList(C32545d0 event) {
        if (TextUtils.equals(event.m132447a(), this.f30036y)) {
            this.f30007J.postDelayed(new RunnableC8890a1(), 100L);
        }
    }

    /* renamed from: ta */
    public void m34925ta() {
        ArrayList<ContactPersonInfo> arrayListM34811Ia = m34811Ia();
        if (arrayListM34811Ia != null && !arrayListM34811Ia.isEmpty()) {
            Intent intent = new Intent(getContext(), (Class<?>) TopicDiscussionActivity.class);
            SelPersonInfo selPersonInfo = new SelPersonInfo();
            selPersonInfo.list_person.addAll(arrayListM34811Ia);
            intent.putExtra(C33665n.f128666z, selPersonInfo);
            startActivityForResult(intent, 65321);
        }
    }

    /* renamed from: xa */
    public void m34928xa() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C22775j0.m91372k(getContext(), "sp_live_imgroup_id");
        C22775j0.m91372k(getContext(), "sp_live_chat_id");
        C22775j0.m91372k(getContext(), "sp_live_info");
        C22775j0.m91372k(getContext(), "sp_live_anchor_id");
        C22775j0.m91372k(getContext(), "sp_live_course_info");
    }

    /* renamed from: yb */
    public void m34929yb(File file, boolean original) {
        if (!file.exists()) {
            return;
        }
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.IMAGE);
        eMMessageCreateSendMessage.setTo(this.f30036y);
        EMImageMessageBody eMImageMessageBody = new EMImageMessageBody(file);
        eMMessageCreateSendMessage.addBody(eMImageMessageBody);
        eMImageMessageBody.setSendOriginalImage(true);
        mo32473I6(eMMessageCreateSendMessage, original);
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: B5 */
    public void mo32470B5(String msgId) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatFooterFragment.InterfaceC8843n
    /* renamed from: O8 */
    public void mo34571O8(int status) {
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: P4 */
    public void mo32475P4(ContactPersonInfo personInfo) {
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c, com.chaoxing.mobile.chat.p217ui.ChatFooterFragment.InterfaceC8843n
    /* renamed from: R1 */
    public void mo32477R1(String msgId) {
    }

    @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
    /* renamed from: a9 */
    public void mo32725a9(C8775r3.n videoInfo) {
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: c3 */
    public void mo32485c3(String msgId) {
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: z1 */
    public void mo32498z1(boolean isEmpty) {
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: M5 */
    public void mo32474M5() {
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: R4 */
    public void mo32478R4() {
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: g4 */
    public void mo32487g4() {
    }

    /* renamed from: sa */
    public void m34923sa() {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatFooterFragment.InterfaceC8843n
    /* renamed from: O6 */
    public void mo34570O6(int operation, Object o11) {
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: a8 */
    public void mo32483a8(String uid, InterfaceC24199o loadPersonListener) {
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: t7 */
    public void mo32495t7(EMMessage emMessage, AnswerInfoBean.AnswerItemBean bean) {
    }

    @Override // com.chaoxing.mobile.chat.InterfaceC8612c
    /* renamed from: Z2 */
    public void mo32482Z2(int type, String messageDragonId, String dragonPreviewUrl) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatFooterFragment.InterfaceC8843n
    /* renamed from: d2 */
    public void mo34572d2(int recordMode, File recordFile, String result, long soundLength) {
    }
}
