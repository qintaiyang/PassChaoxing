package com.chaoxing.mobile.chat.manager;

import af.C0138e;
import af.C0139f;
import android.app.Activity;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.widget.AbsListView;
import android.widget.ListView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import ax.C2815a;
import bf.C2970w;
import bw.C3030c;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.AttOnlineFileBean;
import com.chaoxing.mobile.chat.C8559a;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.ChatMessageTip;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.InterfaceC8612c;
import com.chaoxing.mobile.chat.bean.ChatRecord;
import com.chaoxing.mobile.chat.bean.CustomerServiceInfo;
import com.chaoxing.mobile.chat.bean.DataChatRecord;
import com.chaoxing.mobile.chat.bean.EmMessage;
import com.chaoxing.mobile.chat.bean.MessageLimiteEntity;
import com.chaoxing.mobile.chat.dao.MessageLimiteDatabase;
import com.chaoxing.mobile.chat.manager.C8750m3;
import com.chaoxing.mobile.chat.manager.C8775r3;
import com.chaoxing.mobile.chat.manager.ChatRecordManager;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.chat.util.C10006b0;
import com.chaoxing.mobile.chat.util.C10008c0;
import com.chaoxing.mobile.chat.util.C10011e;
import com.chaoxing.mobile.chat.util.C10013f;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.chat.util.C10041z;
import com.chaoxing.mobile.chat.widget.textview.C10245a;
import com.chaoxing.mobile.chat.widget.textview.SelectTextEvent;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeSettingsActivity;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.chaoxing.study.contacts.C24201q;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24198n;
import com.chaoxing.study.contacts.manager.C24197p;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26099e;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.util.C26120z;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.hyphenate.EMCallBack;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.EMChatManager;
import com.hyphenate.chat.EMChatRoom;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMImageMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMMessageBody;
import com.hyphenate.chat.EMTextMessageBody;
import com.hyphenate.chat.EMVoiceMessageBody;
import com.hyphenate.exceptions.HyphenateException;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.open.SocialConstants;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import ne.C37914j;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.InterfaceC0113c;
import p052bx.C3031a;
import p1062wu.C41237b;
import p1063wv.C41243d;
import p501d1.InterfaceC32369r;
import p514df.C32545d0;
import p514df.C32549f0;
import p514df.C32561l0;
import p544ef.C32810a;
import p638hy.C33722g;
import p678j9.C35109t;
import p693js.C35189c;
import p849p3.C38883g;
import p878q9.C39260c;
import p951t.C40111a;
import p961t9.C40262a;
import p978u5.AbstractC40454m;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatRecordManager extends C10880b {

    /* renamed from: F */
    public static final String f28219F = "ChatRecordManager";

    /* renamed from: G */
    public static final int f28220G = 0;

    /* renamed from: H */
    public static final int f28221H = 1;

    /* renamed from: I */
    public static final int f28222I = 2;

    /* renamed from: J */
    public static final int f28223J = 3;

    /* renamed from: K */
    public static final int f28224K = 4;

    /* renamed from: L */
    public static final int f28225L = 5;

    /* renamed from: M */
    public static final long f28226M = 60000;

    /* renamed from: P */
    public static final String f28229P = "QuestionRobotMessageId";

    /* renamed from: Q */
    public static final String f28230Q = "RobotAnswerTempMessageId";

    /* renamed from: R */
    public static final String f28231R = "RobotAnswerTempMessageBean";

    /* renamed from: S */
    public static final String f28232S = "IsRobotAnswerTempMessageId";

    /* renamed from: A */
    public CopyOnWriteArrayList<String> f28236A;

    /* renamed from: B */
    public boolean f28237B;

    /* renamed from: C */
    public Map<String, EMMessage> f28238C;

    /* renamed from: D */
    public List<C8648x> f28239D;

    /* renamed from: E */
    public boolean f28240E;

    /* renamed from: b */
    public EMConversation f28241b;

    /* renamed from: c */
    public ListView f28242c;

    /* renamed from: d */
    public boolean f28243d;

    /* renamed from: e */
    public int f28244e;

    /* renamed from: f */
    public long f28245f;

    /* renamed from: g */
    public EMCallBack f28246g;

    /* renamed from: h */
    public Activity f28247h;

    /* renamed from: i */
    public InterfaceC8612c f28248i;

    /* renamed from: j */
    public List<C8559a> f28249j;

    /* renamed from: k */
    public boolean f28250k;

    /* renamed from: l */
    public int f28251l;

    /* renamed from: m */
    public boolean f28252m;

    /* renamed from: n */
    public boolean f28253n;

    /* renamed from: o */
    public String f28254o;

    /* renamed from: p */
    public long f28255p;

    /* renamed from: q */
    public String f28256q;

    /* renamed from: r */
    public Handler f28257r;

    /* renamed from: s */
    public boolean f28258s;

    /* renamed from: t */
    public boolean f28259t;

    /* renamed from: u */
    public int f28260u;

    /* renamed from: v */
    public long f28261v;

    /* renamed from: w */
    public long f28262w;

    /* renamed from: x */
    public boolean f28263x;

    /* renamed from: y */
    public CopyOnWriteArrayList<String> f28264y;

    /* renamed from: z */
    public boolean f28265z;

    /* renamed from: N */
    public static Executor f28227N = C10881c.m41487g();

    /* renamed from: O */
    public static Executor f28228O = C10881c.m41487g();

    /* renamed from: T */
    public static int f28233T = 100;

    /* renamed from: U */
    public static ConcurrentHashMap<String, List<ChatMessageTip>> f28234U = new ConcurrentHashMap<>();

    /* renamed from: V */
    public static ConcurrentHashMap<String, ChatMessageTip> f28235V = new ConcurrentHashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MediaType {
        IMAGE,
        VIDEO
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$a */
    public class RunnableC8625a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$msgId;

        public RunnableC8625a(final String val$msgId) {
            this.val$msgId = val$msgId;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatRecordManager chatRecordManager = ChatRecordManager.this;
            ChatRecordManager.this.f28257r.sendMessage(ChatRecordManager.this.f28257r.obtainMessage(0, chatRecordManager.m32703t0(chatRecordManager.f28241b.getAllMessages())));
            Message message = new Message();
            message.what = 4;
            message.obj = this.val$msgId;
            ChatRecordManager.this.f28257r.sendMessage(message);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$b */
    public class C8626b extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f28266a;

        public C8626b(final List val$listContactid) {
            this.f28266a = val$listContactid;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ChatRecordManager.this.f28237B = false;
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("loadUserFormWeb . onPostExecute obj is null ? ");
            sb2.append(obj == null);
            abstractC6346oM23008u.mo22909i(ChatRecordManager.f28219F, sb2.toString());
            ChatRecordManager.this.m32696l1(this.f28266a);
            C6335d.m22919d().m23008u().mo22909i(ChatRecordManager.f28219F, "loadDataQueue . waitLoadData remove = " + ChatRecordManager.this.f28236A.size());
            if (obj != null) {
                ChatRecordManager.this.f28257r.sendEmptyMessage(5);
            }
            ChatRecordManager.this.m32669W0();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$c */
    public class C8627c implements C8750m3.n {

        /* renamed from: a */
        public final /* synthetic */ Context f28268a;

        /* renamed from: b */
        public final /* synthetic */ EMMessage f28269b;

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: c */
        public void mo32715c(boolean isLimite, int canSendCount, String msg) {
            if (isLimite) {
                if (TextUtils.isEmpty(msg)) {
                    return;
                }
                C6518a.m23606k(this.f28268a, msg).m23618n(17, 0, 0).m23623s();
            } else {
                if (this.f28269b.getChatType() == EMMessage.ChatType.Chat) {
                    ChatRecordManager.m32579N0(this.f28268a, this.f28269b.getTo(), 0);
                } else if (this.f28269b.getChatType() == EMMessage.ChatType.GroupChat) {
                    ChatRecordManager.m32579N0(this.f28268a, this.f28269b.getTo(), 1);
                }
                ChatRecordManager.m32612q1(this.f28268a, this.f28269b);
            }
        }

        public C8627c(final Context val$context, final EMMessage val$emMessage) {
            this.f28268a = val$context;
            this.f28269b = val$emMessage;
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: a */
        public void mo32713a(boolean isLimite, String msg) {
            if (!isLimite || TextUtils.isEmpty(msg)) {
                return;
            }
            C6518a.m23606k(this.f28268a, msg).m23618n(17, 0, 0).m23623s();
        }

        @Override // com.chaoxing.mobile.chat.manager.C8750m3.n
        /* renamed from: b */
        public void mo32714b(boolean isLimite, String msg) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$d */
    public class C8628d implements EMCallBack {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f28270a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$d$a */
        public class a implements EMValueCallBack<EMChatRoom> {
            public a() {
            }

            @Override // com.hyphenate.EMValueCallBack
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(EMChatRoom emChatRoom) {
                ChatRecordManager.m32593g0(C8628d.this.f28270a);
            }

            @Override // com.hyphenate.EMValueCallBack
            public void onError(int i11, String s11) {
                ChatRecordManager.m32593g0(C8628d.this.f28270a);
            }

            @Override // com.hyphenate.EMValueCallBack
            public /* synthetic */ void onProgress(int i11, String str) {
                C33722g.m136587a(this, i11, str);
            }
        }

        public C8628d(final EMMessage val$emMessage) {
            this.f28270a = val$emMessage;
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            EMConversation conversation = EMClient.getInstance().chatManager().getConversation(this.f28270a.conversationId());
            if (conversation != null) {
                conversation.loadMoreMsgFromDB(null, 20);
            }
            this.f28270a.setFrom(EMClient.getInstance().getCurrentUser());
            if (this.f28270a.getChatType() != EMMessage.ChatType.ChatRoom || TextUtils.isEmpty(this.f28270a.getTo())) {
                ChatRecordManager.m32593g0(this.f28270a);
            } else {
                EMClient.getInstance().chatroomManager().joinChatRoom(this.f28270a.getTo(), new a());
            }
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int progress, String status) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$e */
    public class C8629e implements Comparator<EmMessage> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(EmMessage lhs, EmMessage rhs) {
            try {
                long msgTime = lhs.getMsgTime();
                long msgTime2 = rhs.getMsgTime();
                if (ChatRecordManager.this.f28238C.containsKey(lhs.getMsgId())) {
                    msgTime = lhs.getEMMessage().localTime();
                }
                if (ChatRecordManager.this.f28238C.containsKey(rhs.getMsgId())) {
                    msgTime2 = rhs.getEMMessage().localTime();
                }
                if (msgTime == msgTime2) {
                    return 0;
                }
                return msgTime < msgTime2 ? -1 : 1;
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(ChatRecordManager.f28219F, "sortMessage e", e11);
                return 0;
            }
        }

        public C8629e() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$f */
    public class RunnableC8630f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ EMMessage val$curMessage;
        final /* synthetic */ int val$fOffset;
        final /* synthetic */ ArrayList val$imageUrlList;

        public RunnableC8630f(final EMMessage val$curMessage, final int val$fOffset, final ArrayList val$imageUrlList) {
            this.val$curMessage = val$curMessage;
            this.val$fOffset = val$fOffset;
            this.val$imageUrlList = val$imageUrlList;
        }

        @Override // java.lang.Runnable
        public void run() {
            String puid;
            NBSRunnableInstrumentation.preRunMethod(this);
            String msgId = this.val$curMessage.getMsgId();
            String from = this.val$curMessage.getFrom();
            ContactPersonInfo contactPersonInfoM32635D0 = ChatRecordManager.this.m32635D0(from);
            String to2 = "";
            if (contactPersonInfoM32635D0 == null) {
                puid = "";
            } else {
                puid = contactPersonInfoM32635D0.getPuid();
            }
            if (this.val$curMessage.getChatType() == EMMessage.ChatType.GroupChat) {
                to2 = this.val$curMessage.getTo();
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(RemoteMessageConst.MSGID, msgId);
                jSONObject.put("groupids", to2);
                jSONObject.put("puid", puid);
                jSONObject.put(C2970w.f3128i, from);
                jSONObject.put("conversationId", ChatRecordManager.this.f28241b.conversationId());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            ChatRecordManager.m32582O1(ChatRecordManager.this.f28247h, this.val$fOffset, this.val$imageUrlList, jSONObject.toString());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$g */
    public class C8631g implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f28273a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC0113c f28274b;

        public C8631g(final EMMessage val$message, final InterfaceC0113c val$callBack) {
            this.f28273a = val$message;
            this.f28274b = val$callBack;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean bigImage) {
            try {
            } catch (Exception e11) {
                e11.printStackTrace();
                this.f28273a.setStatus(EMMessage.Status.FAIL);
            }
            if (bigImage.booleanValue()) {
                ChatRecordManager.this.m32701o1(this.f28273a);
                ChatRecordManager.this.m32693i1();
                return;
            }
            this.f28273a.setMessageStatusCallback(ChatRecordManager.this.new C8649y(this.f28273a, null, this.f28274b));
            ChatRecordManager.m32615r1(ChatRecordManager.this.f36805a, this.f28273a);
            C10008c0.m38184i().m38191n(this.f28273a);
            ChatRecordManager.this.m32693i1();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$h */
    public class C8632h implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f28276a;

        /* renamed from: b */
        public final /* synthetic */ boolean f28277b;

        public C8632h(final EMMessage val$message, final boolean val$original) {
            this.f28276a = val$message;
            this.f28277b = val$original;
        }

        /* renamed from: a */
        public Boolean m32719a() {
            String localUrl;
            NBSRunnableInstrumentation.preRunMethod(this);
            EMClient.getInstance().chatManager().updateMessage(this.f28276a);
            EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) this.f28276a.getBody();
            eMImageMessageBody.setSendOriginalImage(true);
            File file = new File(eMImageMessageBody.getLocalUrl());
            if (C26099e.m106609g(file)) {
                this.f28276a.setAttribute("gifFileSize", file.length());
            } else if (!this.f28277b) {
                try {
                    localUrl = C10013f.m38220d(ChatRecordManager.this.f28241b, eMImageMessageBody.getLocalUrl());
                } catch (Exception e11) {
                    e11.printStackTrace();
                    localUrl = eMImageMessageBody.getLocalUrl();
                }
                eMImageMessageBody.setLocalUrl(localUrl);
            }
            int iM32677Z = ChatRecordManager.this.m32677Z(file);
            if (iM32677Z > 0) {
                C6335d.m22919d().m23008u().mo22909i(ChatRecordManager.f28219F, "thumbnailSize = " + iM32677Z);
                eMImageMessageBody.setThumbnailSize(iM32677Z, iM32677Z);
            }
            Boolean boolValueOf = Boolean.valueOf(ChatRecordManager.this.m32650P0(eMImageMessageBody.getLocalUrl()));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM32719a = m32719a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM32719a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$i */
    public class C8633i implements EMCallBack {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f28279a;

        public C8633i(final EMMessage val$message) {
            this.f28279a = val$message;
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            EventBus.getDefault().post(new C32545d0(this.f28279a.getTo()));
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int progress, String status) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$j */
    public class C8634j implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ Runnable f28280a;

        public C8634j(final Runnable val$runnable) {
            this.f28280a = val$runnable;
        }

        /* renamed from: a */
        public Void m32720a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f28280a.run();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM32720a = m32720a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM32720a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$k */
    public class HandlerC8635k extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC8635k() {
        }

        private void refreshList(List<C8559a> tempListMessage) {
            ChatRecordManager.this.f28252m = false;
            if (tempListMessage == null || ChatRecordManager.this.f28248i == null) {
                return;
            }
            ChatRecordManager chatRecordManager = ChatRecordManager.this;
            chatRecordManager.f28244e = chatRecordManager.f28249j.size();
            ChatRecordManager.this.f28249j.clear();
            ChatRecordManager.this.f28249j.addAll(tempListMessage);
            ChatRecordManager.this.f28248i.notifyDataSetChanged();
            ChatRecordManager.this.f28248i.mo32498z1(ChatRecordManager.this.f28249j.isEmpty());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = message.what;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 != 4) {
                                if (i11 == 5) {
                                    ChatRecordManager.this.m32692h1();
                                }
                            } else {
                                ChatRecordManager.this.m32661T1((String) message.obj);
                            }
                        } else {
                            C6518a.m23606k(ChatRecordManager.this.f28242c.getContext(), (String) message.obj).m23623s();
                        }
                    } else {
                        int count = message.arg1;
                        int i12 = 0;
                        if (count <= 0) {
                            if (ChatRecordManager.this.f28244e == 0) {
                                count = 0;
                            } else {
                                count = (ChatRecordManager.this.f28242c.getCount() - 2) - ChatRecordManager.this.f28244e;
                            }
                        }
                        if (count >= 0) {
                            i12 = count;
                        }
                        int iM23592a = (int) C6514d.m23592a(ChatRecordManager.this.f36805a, 40.0f);
                        int size = ChatRecordManager.this.f28249j.size() - ChatRecordManager.this.f28244e;
                        if (size > 0 && size < ChatRecordManager.this.f28249j.size() && !((C8559a) ChatRecordManager.this.f28249j.get(size)).f28058c) {
                            iM23592a = (int) (iM23592a + C6514d.m23592a(ChatRecordManager.this.f36805a, 36.0f));
                        }
                        ChatRecordManager.this.f28242c.setSelectionFromTop(i12, iM23592a);
                    }
                } else if (ChatRecordManager.this.f28249j.size() > 0) {
                    ChatRecordManager.this.f28242c.setSelection(ChatRecordManager.this.f28242c.getAdapter().getCount());
                }
            } else {
                refreshList((List) message.obj);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$l */
    public class C8636l extends C2815a<List<ChatMessageTip>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$m */
    public class C8637m extends C2815a<ChatMessageTip> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$n */
    public class C8638n implements InterfaceC0113c {

        /* renamed from: a */
        public final /* synthetic */ C8648x f28282a;

        public C8638n(final C8648x val$remove) {
            this.f28282a = val$remove;
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
            C6335d.m22919d().m23008u().mo22909i(ChatRecordManager.f28219F, code + " = sendMessage...onFailed = " + msg);
            ChatRecordManager.this.f28240E = false;
            ChatRecordManager.this.m32685c1();
        }

        @Override // p010a9.InterfaceC0113c
        public void onSuccess(Object data) {
            C6335d.m22919d().m23008u().mo22909i(ChatRecordManager.f28219F, this.f28282a.f28293a + "sendMessage...onSuccess");
            ChatRecordManager.this.f28240E = false;
            ChatRecordManager.this.m32685c1();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$o */
    public class C8639o implements C8775r3.m {

        /* renamed from: a */
        public final /* synthetic */ C8648x f28284a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$o$a */
        public class a implements InterfaceC0113c {
            public a() {
            }

            @Override // p010a9.InterfaceC0113c
            /* renamed from: a */
            public void mo575a(int code, String msg) {
                C8639o c8639o = C8639o.this;
                c8639o.m32726b(c8639o.f28284a);
            }

            @Override // p010a9.InterfaceC0113c
            public void onSuccess(Object data) {
                C8639o c8639o = C8639o.this;
                c8639o.m32726b(c8639o.f28284a);
            }
        }

        public C8639o(final C8648x val$remove) {
            this.f28284a = val$remove;
        }

        @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
        /* renamed from: N5 */
        public void mo32723N5(C8775r3.n videoInfo, String errorMsg) {
            if (videoInfo == null || !TextUtils.equals(videoInfo.m33997g(), this.f28284a.f28293a)) {
                return;
            }
            ChatRecordManager.this.f28240E = false;
            ChatRecordManager.this.m32693i1();
            ChatRecordManager.this.m32685c1();
        }

        @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
        /* renamed from: W3 */
        public void mo32724W3(C8775r3.n videoInfo, Attachment attachment) {
            if (videoInfo == null || !TextUtils.equals(videoInfo.m33997g(), this.f28284a.f28293a)) {
                return;
            }
            String strM33997g = videoInfo.m33997g();
            C6335d.m22919d().m23008u().mo22909i(ChatRecordManager.f28219F, "onUploadSuccess..." + strM33997g);
            EMMessage message = ChatRecordManager.this.f28241b.getMessage(strM33997g, true);
            if (message == null) {
                return;
            }
            if (ChatRecordManager.this.f28241b.isGroup()) {
                message.setChatType(EMMessage.ChatType.GroupChat);
            }
            String stringAttribute = message.getStringAttribute("to_chat", null);
            if (!TextUtils.isEmpty(stringAttribute) && TextUtils.equals(stringAttribute, ChatRecordManager.this.f28241b.conversationId())) {
                message.setAttribute("to_chat", "");
                message.setAttribute("temp_video_path", "");
                try {
                    message.setAttribute("attachment", new JSONObject(C41243d.m166798a().m107913D(attachment)));
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
                ChatRecordManager.this.m32710y1(message, attachment, false, new a());
            }
        }

        /* renamed from: b */
        public final void m32726b(C8648x remove) {
            if (remove != null) {
                ChatRecordManager.this.m32658S(remove.f28296d);
            }
            ChatRecordManager.this.f28240E = false;
            ChatRecordManager.this.m32685c1();
        }

        @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
        /* renamed from: G8 */
        public void mo32722G8(C8775r3.n videoInfo) {
        }

        @Override // com.chaoxing.mobile.chat.manager.C8775r3.m
        /* renamed from: a9 */
        public void mo32725a9(C8775r3.n videoInfo) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$p */
    public class C8640p implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int first, int visibleCount, int total) {
            if (total == first + visibleCount || total - ChatRecordManager.this.f28242c.getLastVisiblePosition() <= 1) {
                ChatRecordManager.this.f28259t = true;
                ChatRecordManager.this.f28261v = System.currentTimeMillis();
            } else if (System.currentTimeMillis() - ChatRecordManager.this.f28261v > 500) {
                ChatRecordManager.this.f28259t = false;
            }
        }

        public C8640p() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int state) {
            ChatRecordManager.this.f28260u = state;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$q */
    public class RunnableC8641q implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$finalPosition;

        public RunnableC8641q(final int val$finalPosition) {
            this.val$finalPosition = val$finalPosition;
        }

        /* renamed from: a */
        public static /* synthetic */ void m32727a(RunnableC8641q runnableC8641q, int i11) {
            ListView listView = ChatRecordManager.this.f28242c;
            if (i11 != 0) {
                i11++;
            }
            listView.setSelection(i11);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ListView listView = ChatRecordManager.this.f28242c;
                final int i11 = this.val$finalPosition;
                listView.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.r0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ChatRecordManager.RunnableC8641q.m32727a(this.f29237a, i11);
                    }
                });
            } catch (Exception unused) {
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$r */
    public class C8642r implements EMCallBack {

        /* renamed from: a */
        public final /* synthetic */ boolean f28288a;

        public C8642r(final boolean val$refreshToLast) {
            this.f28288a = val$refreshToLast;
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            if (this.f28288a) {
                ChatRecordManager.this.m32693i1();
            } else {
                ChatRecordManager.this.m32692h1();
            }
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
            C6335d.m22919d().m23008u().mo22909i(ChatRecordManager.f28219F, "checkLogin onError " + code);
            if (ChatRecordManager.this.f28249j != null) {
                ChatRecordManager.this.f28249j.clear();
            }
            if (ChatRecordManager.this.f28248i != null) {
                ChatRecordManager.this.f28248i.notifyDataSetChanged();
                ChatRecordManager.this.f28248i.mo32498z1(true);
            }
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int progress, String status) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$s */
    public class RunnableC8643s implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8643s() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatRecordManager chatRecordManager = ChatRecordManager.this;
            ChatRecordManager.this.f28248i.mo32491o3(chatRecordManager.m32703t0(chatRecordManager.f28241b.getAllMessages()));
            ChatRecordManager.this.f28252m = false;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$t */
    public class RunnableC8644t implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8644t() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ChatRecordManager.this.f28241b != null) {
                ChatRecordManager chatRecordManager = ChatRecordManager.this;
                List<C8559a> listM32703t0 = chatRecordManager.m32703t0(chatRecordManager.f28241b.getAllMessages());
                C6335d.m22919d().m23008u().mo22905d(ChatRecordManager.f28219F, "refreshSelectLast..onComplete." + listM32703t0.size() + " = " + (System.currentTimeMillis() - ChatRecordManager.this.f28262w));
                ChatRecordManager.this.f28248i.mo32491o3(listM32703t0);
                ChatRecordManager.this.f28252m = false;
                ChatRecordManager.this.f28257r.sendEmptyMessage(1);
                ChatRecordManager.this.f28257r.sendEmptyMessageDelayed(1, 200L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$u */
    public class RunnableC8645u implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8645u() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatRecordManager chatRecordManager = ChatRecordManager.this;
            ChatRecordManager.this.f28257r.sendMessage(ChatRecordManager.this.f28257r.obtainMessage(0, chatRecordManager.m32703t0(chatRecordManager.f28241b.getAllMessages())));
            ChatRecordManager.this.f28257r.sendEmptyMessage(2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$v */
    public class C8646v implements Observer<C32518b<DataChatRecord>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f28290a;

        public C8646v(final Observer val$observer) {
            this.f28290a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataChatRecord> apiResponse) {
            Observer observer;
            if (apiResponse.m132376g() && (observer = this.f28290a) != null) {
                observer.onChanged(apiResponse.f125855c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$w */
    public class C8647w extends AbstractC33340c<DataChatRecord> {
        public C8647w() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public DataChatRecord mo879a(ResponseBody responseBody) throws IOException {
            DataChatRecord dataChatRecordM32690f1 = ChatRecordManager.this.m32690f1(responseBody.string());
            if (dataChatRecordM32690f1 != null) {
                ChatRecordManager.this.m32649P(dataChatRecordM32690f1);
                ChatRecordManager.this.m32681a1();
            }
            return dataChatRecordM32690f1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$x */
    public static class C8648x {

        /* renamed from: a */
        public String f28293a;

        /* renamed from: b */
        public MediaType f28294b;

        /* renamed from: c */
        public boolean f28295c;

        /* renamed from: d */
        public EMMessage f28296d;

        /* renamed from: e */
        public Uri f28297e;

        /* renamed from: f */
        public C8775r3.n f28298f;

        /* renamed from: g */
        public C8775r3.n f28299g;

        public boolean equals(@Nullable Object obj) {
            String str;
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass() || (str = ((C8648x) obj).f28293a) == null) {
                return false;
            }
            return TextUtils.equals(str, this.f28293a);
        }

        public C8648x(MediaType mediaType, EMMessage emMessage, boolean original, Uri uri, C8775r3.n finalVideoInfo, C8775r3.n newInfo) {
            this.f28294b = mediaType;
            this.f28296d = emMessage;
            this.f28295c = original;
            this.f28297e = uri;
            this.f28293a = emMessage.getMsgId();
            this.f28298f = finalVideoInfo;
            this.f28299g = newInfo;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$y */
    public class C8649y implements EMCallBack {

        /* renamed from: a */
        public EMMessage f28300a;

        /* renamed from: b */
        public Attachment f28301b;

        /* renamed from: c */
        public InterfaceC0113c f28302c;

        /* renamed from: d */
        public long f28303d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$y$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (ChatRecordManager.this.f28248i != null) {
                    ChatRecordManager.this.f28248i.notifyDataSetChanged();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.manager.ChatRecordManager$y$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ChatRecordManager.this.m32692h1();
                EventBus.getDefault().post(new C32561l0());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C8649y(EMMessage emMessage, Attachment attachment) {
            this.f28300a = emMessage;
            this.f28301b = attachment;
            this.f28303d = emMessage.getMsgTime();
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String message) {
            C6335d.m22919d().m23008u().mo22909i(ChatRecordManager.f28219F, "send message error!code=" + code + ";message:" + message);
            ChatRecordManager.this.f28257r.postDelayed(new b(), 800L);
            if (ChatRecordManager.this.f28246g != null) {
                if (code == 602) {
                    ChatRecordManager.this.f28246g.onError(code, message);
                    return;
                }
                if (code == 215) {
                    if (!this.f28300a.getBooleanAttribute("isReSend", false)) {
                        C10011e.m38207k(this.f28300a, "你已被禁言", 0L, -499359);
                    }
                    ChatRecordManager.this.m32692h1();
                    return;
                }
                if (code == 210) {
                    if (!this.f28300a.getBooleanAttribute("isReSend", false)) {
                        C10011e.m38207k(this.f28300a, "对方拒收了你的消息", 0L, -499359);
                    }
                    ChatRecordManager.this.m32692h1();
                    return;
                }
                if (code == 405) {
                    if (this.f28300a.getType() == EMMessage.Type.IMAGE && !this.f28300a.getBooleanAttribute("isReSend", false)) {
                        C10011e.m38207k(this.f28300a, "图片超过最大限制20M", 0L, -499359);
                    }
                    ChatRecordManager.this.m32692h1();
                    return;
                }
                if (code == 501) {
                    if (!this.f28300a.getBooleanAttribute("isReSend", false)) {
                        ChatMessageTip chatMessageTip = new ChatMessageTip();
                        chatMessageTip.setType(8);
                        if (this.f28300a.getType() == EMMessage.Type.TXT) {
                            chatMessageTip.setDescription(((EMTextMessageBody) this.f28300a.getBody()).getMessage());
                        }
                        C10011e.m38203g(this.f28300a, chatMessageTip);
                    }
                    ChatRecordManager.this.m32692h1();
                    return;
                }
                if (code != 300 && code != 301 && code != 302) {
                    ChatRecordManager.this.f28246g.onError(21, message);
                    return;
                }
                if (!this.f28300a.getBooleanAttribute("isReSend", false)) {
                    C10011e.m38207k(this.f28300a, "消息发送超时，请检查网络状态", 0L, -499359);
                }
                ChatRecordManager.this.m32692h1();
                return;
            }
            if (this.f28300a.getChatType() == EMMessage.ChatType.ChatRoom && code == 602) {
                if (!this.f28300a.getBooleanAttribute("isReSend", false)) {
                    C10011e.m38207k(this.f28300a, "加入聊天室失败", 0L, -499359);
                }
                ChatRecordManager.this.m32692h1();
            }
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            C6335d.m22919d().m23008u().mo22909i(ChatRecordManager.f28219F, "onSuccess = " + this.f28300a.getMsgId());
            if (this.f28301b != null) {
                C10006b0.m38164f().m38170g(this.f28300a.getMsgId(), this.f28301b);
            }
            C8717g0.m33310t0().m33340O1(this.f28300a);
            if (this.f28300a.getBody() instanceof EMImageMessageBody) {
                ChatRecordManager.this.m32658S(this.f28300a);
            }
            ChatRecordManager.this.f28257r.post(new a());
            ChattingActivity.m35007Ea(ChatRecordManager.this.f36805a, this.f28300a);
            EventBus.getDefault().post(new C32561l0());
            InterfaceC0113c interfaceC0113c = this.f28302c;
            if (interfaceC0113c != null) {
                interfaceC0113c.onSuccess(this.f28300a);
            }
            if (this.f28300a.getChatType() == EMMessage.ChatType.GroupChat && LessonOnlineManager.m41729V3().m42169p5(this.f28300a)) {
                ChatRecordManager.this.f28257r.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.s0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ChatRecordManager.this.m32692h1();
                    }
                }, 100L);
            }
        }

        public C8649y(EMMessage emMessage, Attachment attachment, InterfaceC0113c callBack) {
            this.f28300a = emMessage;
            this.f28301b = attachment;
            this.f28302c = callBack;
            this.f28303d = emMessage.getMsgTime();
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int i11, String s11) {
        }
    }

    /* renamed from: S0 */
    public static boolean m32583S0(EMMessage emMessage) {
        if (emMessage == null) {
            return false;
        }
        boolean booleanAttribute = emMessage.getBooleanAttribute(C8734j2.f28901b, false);
        if (booleanAttribute) {
            C8734j2.m33479e().m33480c(emMessage);
        }
        return booleanAttribute;
    }

    /* renamed from: j0 */
    public static void m32599j0(final EMMessage emMessage, final String currentUser, String puid, File file, final String msgType, String audioLength, String ext) {
        C32810a.m133397e().m133404h(file, puid, msgType, audioLength, ext, new Observer() { // from class: com.chaoxing.mobile.chat.manager.l0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChatRecordManager.m32586b(emMessage, currentUser, msgType, (C35109t) obj);
            }
        });
    }

    /* renamed from: o0 */
    public static AbstractC40454m m32607o0(EMMessage emMessage) {
        if (emMessage == null || !emMessage.getBooleanAttribute(f28232S, false)) {
            return null;
        }
        AbstractC40454m abstractC40454mM166779a = C41237b.m166779a(emMessage.getStringAttribute(f28231R, ""));
        C8782t0.m34083d().m34087g(emMessage.getMsgId(), abstractC40454mM166779a);
        return abstractC40454mM166779a;
    }

    /* renamed from: q0 */
    public static Attachment m32611q0(EMMessage emMessage, String onlineFileInfo) {
        AttOnlineFileBean attOnlineFileBean;
        Attachment attachment;
        Attachment attachment2 = null;
        try {
            attOnlineFileBean = (AttOnlineFileBean) C40262a.m163448a(onlineFileInfo, AttOnlineFileBean.class);
            attachment = new Attachment();
        } catch (Exception e11) {
            e = e11;
        }
        try {
            attachment.setAttachmentType(101);
            if (attOnlineFileBean != null) {
                attOnlineFileBean.setIcon(C10355f0.m39448H(C8104e.m30969l().m30979m(), attOnlineFileBean.getName()));
                attOnlineFileBean.setConversationId(emMessage.conversationId());
                attOnlineFileBean.setMessageId(emMessage.getMsgId());
            }
            attachment.setAttOnlineFileBean(attOnlineFileBean);
            return attachment;
        } catch (Exception e12) {
            e = e12;
            attachment2 = attachment;
            e.printStackTrace();
            return attachment2;
        }
    }

    /* renamed from: s0 */
    public static Attachment m32617s0(EMMessage emMessage) {
        if (emMessage == null) {
            return null;
        }
        String stringAttribute = emMessage.getStringAttribute("attachment", null);
        if (TextUtils.isEmpty(stringAttribute)) {
            if (emMessage.getBooleanAttribute("sendOnlineFile2", false)) {
                Attachment attachmentM38168d = C10006b0.m38164f().m38168d(emMessage.getMsgId());
                if (attachmentM38168d != null) {
                    return attachmentM38168d;
                }
                Attachment attachmentM32611q0 = m32611q0(emMessage, emMessage.getStringAttribute("onlineFileInfo", ""));
                if (attachmentM32611q0 != null) {
                    C10006b0.m38164f().m38170g(emMessage.getMsgId(), attachmentM32611q0);
                    return attachmentM32611q0;
                }
            }
            return null;
        }
        Attachment attachmentM38168d2 = C10006b0.m38164f().m38168d(emMessage.getMsgId());
        if (attachmentM38168d2 != null) {
            return attachmentM38168d2;
        }
        Attachment attachmentM156009a = C37914j.m156009a(stringAttribute);
        if (attachmentM156009a == null) {
            return null;
        }
        if (attachmentM156009a.getAtt_voice() != null) {
            attachmentM156009a.getAtt_voice().setSourceId(emMessage.getMsgId());
        }
        C10006b0.m38164f().m38170g(emMessage.getMsgId(), attachmentM156009a);
        return attachmentM156009a;
    }

    /* renamed from: v0 */
    public static ChatMessageTip m32624v0(EMMessage lastMessage) {
        if (lastMessage == null) {
            return null;
        }
        ChatMessageTip chatMessageTip = f28235V.get(lastMessage.getMsgId());
        if (chatMessageTip != null) {
            return chatMessageTip;
        }
        String stringAttribute = lastMessage.getStringAttribute(LessonOnlineManager.f37126J2, "");
        if (TextUtils.isEmpty(stringAttribute)) {
            return null;
        }
        try {
            ChatMessageTip chatMessageTip2 = (ChatMessageTip) C41243d.m166798a().m107936s(stringAttribute, new C8637m().m2969g());
            f28235V.put(lastMessage.getMsgId(), chatMessageTip2);
            return chatMessageTip2;
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22907e(f28219F, "getFeedbackTip e = " + e11);
            return null;
        }
    }

    /* renamed from: D0 */
    public ContactPersonInfo m32635D0(String uid) {
        return m32637E0(uid, false);
    }

    /* renamed from: G0 */
    public final String m32640G0(C8559a last) {
        EMMessage eMMessage;
        if (last == null || (eMMessage = last.f28056a) == null) {
            return null;
        }
        return eMMessage.getStringAttribute("replyInfo", null);
    }

    /* renamed from: H0 */
    public final String m32642H0(C8559a last) {
        EMMessage eMMessage;
        if (last == null || (eMMessage = last.f28056a) == null || eMMessage.getBody() == null || !TextUtils.isEmpty(last.f28056a.getStringAttribute(C8560b.f28090a, null)) || !(last.f28056a.getBody() instanceof EMTextMessageBody)) {
            return null;
        }
        return ((EMTextMessageBody) last.f28056a.getBody()).getMessage();
    }

    /* renamed from: P1 */
    public void m32651P1(EMMessage curMessage) {
        m32654Q1(curMessage, false, false);
    }

    /* renamed from: S */
    public synchronized void m32658S(EMMessage emMessage) {
        if (emMessage != null) {
            C6335d.m22919d().mo22905d(f28219F, "addLocalTimeMessage = " + emMessage.getMsgId() + " " + emMessage.localTime());
            this.f28238C.put(emMessage.getMsgId(), emMessage);
        }
    }

    /* renamed from: U0 */
    public final boolean m32663U0(C8559a chatMessage) {
        EMMessage eMMessage;
        if (chatMessage == null || (eMMessage = chatMessage.f28056a) == null || eMMessage.getBooleanAttribute("groupChain", false)) {
            return false;
        }
        return m32666V0(chatMessage);
    }

    /* renamed from: Z */
    public final int m32677Z(File file) {
        if (file != null && file.isFile()) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            NBSBitmapFactoryInstrumentation.decodeFile(file.getPath(), options);
            int iMax = Math.max(options.outWidth, options.outHeight);
            int i11 = options.outWidth;
            if (i11 < 170 && options.outHeight < 170) {
                return 0;
            }
            if (Math.min(options.outHeight, i11) < 80) {
                return Math.max(options.outHeight, options.outWidth);
            }
            float fMax = Math.max(options.outHeight, options.outWidth) / InterfaceC32369r.f125177W0;
            if (fMax > 0.0f && Math.min(options.outHeight, options.outWidth) / fMax < 80) {
                float fMin = Math.min(options.outHeight, options.outWidth) / 80;
                if (fMin > 0.0f) {
                    return (int) (Math.max(options.outHeight, options.outWidth) / fMin);
                }
            }
            if (iMax > 5000) {
                int i12 = iMax / 10;
                if (i12 > 1500) {
                    return 1500;
                }
                return i12;
            }
        }
        return 0;
    }

    /* renamed from: c1 */
    public synchronized void m32685c1() {
        try {
            try {
                if (this.f28239D.size() > 0 && !this.f28240E) {
                    C8648x c8648xRemove = this.f28239D.remove(0);
                    MediaType mediaType = c8648xRemove.f28294b;
                    if (mediaType == MediaType.IMAGE) {
                        this.f28240E = true;
                        m32673X1(c8648xRemove);
                    } else if (mediaType == MediaType.VIDEO) {
                        this.f28240E = true;
                        m32676Y1(c8648xRemove);
                    } else {
                        C6335d.m22919d().m23008u().mo22907e(f28219F, "error mediaType = " + c8648xRemove.f28294b);
                        this.f28240E = false;
                        m32685c1();
                    }
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(f28219F, "loopSendMedia error", e11);
                this.f28240E = false;
                m32685c1();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: d0 */
    public final EMMessage m32686d0(ChatRecord chatRecord) {
        EMMessageBody eMTextMessageBody = null;
        if (chatRecord == null) {
            return null;
        }
        String uid = AccountManager.m97946E().m97969F().getUid();
        EMMessage.Type type = EMMessage.Type.TXT;
        if (!TextUtils.isEmpty(chatRecord.getImgUrl())) {
            type = EMMessage.Type.IMAGE;
            File fileM32695l0 = m32695l0(chatRecord.getImgUrl());
            if (fileM32695l0 != null && fileM32695l0.isFile()) {
                eMTextMessageBody = new EMImageMessageBody(fileM32695l0);
            }
        } else if (TextUtils.isEmpty(chatRecord.getVoiceUrl())) {
            eMTextMessageBody = new EMTextMessageBody(chatRecord.getContent());
        } else {
            type = EMMessage.Type.VOICE;
            File fileM32695l02 = m32695l0(chatRecord.getVoiceUrl());
            if (fileM32695l02 != null && fileM32695l02.isFile()) {
                eMTextMessageBody = new EMVoiceMessageBody(fileM32695l02, ((int) C26120z.m106960a(fileM32695l02)) / 1000);
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(chatRecord.getTuid());
        sb2.append("");
        EMMessage eMMessageCreateSendMessage = TextUtils.equals(uid, sb2.toString()) ? EMMessage.createSendMessage(type) : EMMessage.createReceiveMessage(type);
        if (!TextUtils.isEmpty(chatRecord.getExt())) {
            m32638E1(eMMessageCreateSendMessage, chatRecord.getExt());
        }
        eMMessageCreateSendMessage.addBody(eMTextMessageBody);
        eMMessageCreateSendMessage.setMsgTime(chatRecord.getMsgTime());
        eMMessageCreateSendMessage.setFrom(chatRecord.getTuid() + "");
        eMMessageCreateSendMessage.setTo(this.f28241b.conversationId());
        return eMMessageCreateSendMessage;
    }

    /* renamed from: h1 */
    public void m32692h1() {
        if (m32680a0(false) && !this.f28257r.hasMessages(0)) {
            C10245a.m39087b().m39088a(new SelectTextEvent("dismissAllIns"));
            this.f28252m = true;
            C6335d.m22919d().m23008u().mo22905d(f28219F, "refresh...");
            m32700n1(new RunnableC8643s());
        }
    }

    /* renamed from: i1 */
    public void m32693i1() {
        if (m32680a0(true)) {
            C6335d.m22919d().m23008u().mo22905d(f28219F, "refreshSelectLast..." + (System.currentTimeMillis() - this.f28262w));
            m32700n1(new RunnableC8644t());
        }
    }

    /* renamed from: l1 */
    public final synchronized void m32696l1(List<String> listContactid) {
        if (this.f28236A != null && listContactid != null) {
            C6335d.m22919d().m23008u().mo22909i(f28219F, "removeWaitLoad..." + this.f28236A.size());
            for (String str : listContactid) {
                this.f28236A.remove(str);
                CopyOnWriteArrayList<String> copyOnWriteArrayList = this.f28264y;
                if (copyOnWriteArrayList != null) {
                    copyOnWriteArrayList.remove(str);
                }
            }
        }
    }

    /* renamed from: o1 */
    public final void m32701o1(EMMessage message) {
        C10011e.m38208l(0, message, "图片超过最大限制20M");
    }

    /* renamed from: x1 */
    public void m32708x1(final EMMessage message, final Attachment attachment, final boolean original) {
        m32710y1(message, attachment, original, null);
    }

    /* renamed from: z1 */
    public void m32712z1(final EMMessage message, final boolean original) {
        m32708x1(message, null, original);
    }

    /* renamed from: A1 */
    public static void m32558A1(final Context context, final EMMessage message, final Attachment attachment) {
        message.setStatus(EMMessage.Status.INPROGRESS);
        try {
            message.setMessageStatusCallback(new C8633i(message));
            m32615r1(context, message);
            C10008c0.m38184i().m38191n(message);
            if (attachment != null) {
                C10006b0.m38164f().m38170g(message.getMsgId(), attachment);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            message.setStatus(EMMessage.Status.FAIL);
        }
    }

    /* renamed from: F0 */
    public static List<ChatMessageTip> m32564F0(EMMessage lastMessage) {
        if (lastMessage == null) {
            return new ArrayList();
        }
        List<ChatMessageTip> list = f28234U.get(lastMessage.getMsgId());
        if (list != null) {
            C6335d.m22919d().m23008u().mo22909i(f28219F, "getReadStatusList tipCache  = " + list.size());
            return list;
        }
        String stringAttribute = lastMessage.getStringAttribute(ChatMessageTip.TYPE_READ_STATUS, "");
        if (TextUtils.isEmpty(stringAttribute)) {
            return new ArrayList();
        }
        C6335d.m22919d().m23008u().mo22909i(f28219F, "getReadStatusList  = " + stringAttribute);
        try {
            List<ChatMessageTip> list2 = (List) C41243d.m166798a().m107936s(stringAttribute, new C8636l().m2969g());
            f28234U.put(lastMessage.getMsgId(), list2);
            return list2;
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22907e(f28219F, "getReadStatusList e = " + e11);
            return new ArrayList();
        }
    }

    /* renamed from: J0 */
    public static C8648x m32570J0(EMMessage emMessage, Uri uri, C8775r3.n finalVideoInfo, C8775r3.n newInfo) {
        return new C8648x(MediaType.VIDEO, emMessage, false, uri, finalVideoInfo, newInfo);
    }

    /* renamed from: K0 */
    public static EMMessage m32572K0(Uri uri, String toChatUsername) {
        EMMessage eMMessageCreateTextSendMessage = EMMessage.createTextSendMessage("[视频]", toChatUsername);
        eMMessageCreateTextSendMessage.setAttribute("temp_video_path", uri.toString());
        eMMessageCreateTextSendMessage.setAttribute("to_chat", toChatUsername);
        eMMessageCreateTextSendMessage.setTo(toChatUsername);
        eMMessageCreateTextSendMessage.setStatus(EMMessage.Status.INPROGRESS);
        return eMMessageCreateTextSendMessage;
    }

    /* renamed from: M0 */
    public static void m32576M0(EMMessage lastMessage, ChatMessageTip tip) {
        if (lastMessage != null) {
            try {
                lastMessage.setAttribute(LessonOnlineManager.f37126J2, C41243d.m166798a().m107913D(tip));
                EMClient.getInstance().chatManager().updateMessage(lastMessage);
                f28235V.put(lastMessage.getMsgId(), tip);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22907e(f28219F, "insertFeedbackTip e = " + e11);
            }
        }
    }

    /* renamed from: M1 */
    public static void m32577M1(SpannableStringBuilder spannableContent, int color, String content) {
        if (spannableContent == null || TextUtils.isEmpty(content) || color == 0) {
            return;
        }
        spannableContent.setSpan(new ForegroundColorSpan(color), 0, content.length(), 33);
    }

    /* renamed from: N0 */
    public static void m32579N0(Context context, String conversationId, int type) {
        MessageLimiteEntity messageLimiteEntity = new MessageLimiteEntity();
        messageLimiteEntity.setUid(AccountManager.m97946E().m97969F().getUid());
        messageLimiteEntity.setSendTime(System.currentTimeMillis());
        messageLimiteEntity.setConversationId(conversationId);
        messageLimiteEntity.setType(type);
        MessageLimiteDatabase.m32512h(context).mo32513i().mo4238i(messageLimiteEntity);
    }

    /* renamed from: O0 */
    public static void m32581O0(String chatId, ChatMessageTip tip) {
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(chatId, EMConversation.EMConversationType.GroupChat);
        if (conversation != null) {
            try {
                EMMessage lastMessage = conversation.getLastMessage();
                List<ChatMessageTip> listM32564F0 = m32564F0(lastMessage);
                if (listM32564F0 == null) {
                    listM32564F0 = new ArrayList<>();
                }
                listM32564F0.add(tip);
                f28234U.put(lastMessage.getMsgId(), listM32564F0);
                lastMessage.setAttribute(ChatMessageTip.TYPE_READ_STATUS, C41243d.m166798a().m107913D(listM32564F0));
                EMClient.getInstance().chatManager().updateMessage(lastMessage);
                C6335d.m22919d().m23008u().mo22909i(f28219F, "insertReadStatusTip  = " + tip);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22907e(f28219F, "insertReadStatusTip e = " + e11);
            }
        }
    }

    /* renamed from: T0 */
    public static boolean m32584T0(EMMessage emMessage) {
        if (emMessage == null) {
            return false;
        }
        return !TextUtils.isEmpty(emMessage.getStringAttribute("robotMessageInfo", ""));
    }

    /* renamed from: e1 */
    public static boolean m32590e1(EMMessage localMessage) {
        return (localMessage.getBooleanAttribute("replyAcked", false) || C10025l.m38280m(localMessage.getLongAttribute("checkTime", 0L), System.currentTimeMillis())) ? false : true;
    }

    /* renamed from: g0 */
    public static void m32593g0(EMMessage emMessage) {
        if (emMessage == null) {
            return;
        }
        String currentUser = EMClient.getInstance().getCurrentUser();
        String from = emMessage.getFrom();
        String to2 = emMessage.getTo();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.equals(currentUser, from) || !TextUtils.equals(currentUser, to2)) {
            m32595h0(emMessage);
            return;
        }
        try {
            m32597i0(emMessage, currentUser, puid);
        } catch (Exception unused) {
            m32595h0(emMessage);
        }
    }

    /* renamed from: r0 */
    public static Attachment m32614r0(EmMessage emMessage) {
        if (emMessage != null) {
            return m32617s0(emMessage.getEMMessage());
        }
        return null;
    }

    /* renamed from: r1 */
    public static void m32615r1(Context context, EMMessage emMessage) {
        C0139f c0139fM33295m0;
        ChatCourseInfo chatCourseInfoM32999h;
        if (emMessage == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("em_huawei_push_badge_class", "com.chaoxing.mobile.activity.SplashActivity");
            if (emMessage.getChatType() == EMMessage.ChatType.GroupChat && (c0139fM33295m0 = C8717g0.m33295m0(emMessage.getTo())) != null) {
                String strM33799E0 = C8768q1.m33733O0(context).m33799E0(c0139fM33295m0);
                if (C8768q1.m33755k1(c0139fM33295m0) && !C8717g0.m33258X0(c0139fM33295m0)) {
                    strM33799E0 = c0139fM33295m0.m694f();
                } else if (C8768q1.m33765o1(c0139fM33295m0) && (chatCourseInfoM32999h = C8698c2.m32992l(context).m32999h(emMessage.getTo())) != null && !C26117w.m106867s(chatCourseInfoM32999h.coursename)) {
                    strM33799E0 = chatCourseInfoM32999h.coursename;
                }
                jSONObject.put("em_push_title", strM33799E0);
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f28219F, "sendEmMessage e", e11);
        }
        emMessage.setAttribute("em_apns_ext", jSONObject);
        emMessage.setAttribute("fromPuid", AccountManager.m97946E().m97969F().getPuid());
        if (emMessage.getChatType() == EMMessage.ChatType.Chat) {
            ChatCourseInfo chatCourseInfoM33717a = C8761p.m33716b(context).m33717a(emMessage.getTo());
            if (chatCourseInfoM33717a != null) {
                try {
                    emMessage.setAttribute("classInfo", new JSONObject(C41243d.m166798a().m107913D(chatCourseInfoM33717a)));
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
        } else if (emMessage.getChatType() == EMMessage.ChatType.GroupChat) {
            EMGroup eMGroupM33298n0 = C8717g0.m33298n0(emMessage.conversationId());
            int iM33229C0 = C8717g0.m33229C0(eMGroupM33298n0);
            boolean zM33763n1 = C8768q1.m33763n1(eMGroupM33298n0);
            if (iM33229C0 == 1 || zM33763n1) {
                emMessage.setAttribute(NoticeSettingsActivity.f70937C0, "1");
                emMessage.setIsNeedGroupAck(true);
            }
        }
        if (emMessage.getType() == EMMessage.Type.CMD) {
            m32612q1(context, emMessage);
        } else {
            C8750m3.m33574y(context).m33586n(emMessage.getTo(), new C8627c(context, emMessage));
        }
    }

    /* renamed from: s1 */
    public static void m32618s1(EMMessage message) {
        if (message == null || message.isAcked() || EMClient.getInstance().getCurrentUser().equalsIgnoreCase(message.getFrom())) {
            return;
        }
        try {
            if (!message.isNeedGroupAck() || message.isUnread()) {
                return;
            }
            EMClient.getInstance().chatManager().ackGroupMessageRead(message.conversationId(), message.getMsgId(), ((EMTextMessageBody) message.getBody()).getMessage());
            message.setUnread(false);
            C6335d.m22919d().m23008u().mo22909i(f28219F, "Send the group ack cmd-type message.");
        } catch (Exception e11) {
            C6335d.m22919d().mo22952m(e11.getMessage());
        }
    }

    /* renamed from: u1 */
    public static void m32622u1(Context context, EMMessage message) {
        m32620t1(context, new EmMessage(message));
    }

    /* renamed from: w1 */
    public static void m32626w1(Context context, EmMessage message) {
        if (message == null || message.getChatType() != EMMessage.ChatType.GroupChat || message.direct() == EMMessage.Direct.SEND || message.isAcked() || !(context instanceof ChattingActivity)) {
            return;
        }
        ChattingActivity chattingActivity = (ChattingActivity) context;
        int intAttribute = 0;
        try {
            intAttribute = message.getEMMessage().getIntAttribute(NoticeSettingsActivity.f70937C0, 0);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22905d(f28219F, "attribute showRead = " + e11.getMessage());
        }
        if (chattingActivity.mo32469A7() || intAttribute == 1) {
            EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
            EMCmdMessageBody eMCmdMessageBody = new EMCmdMessageBody(C8560b.f28118o);
            eMMessageCreateSendMessage.setAttribute("groupId", message.getTo());
            eMMessageCreateSendMessage.setAttribute(RemoteMessageConst.MSGID, message.getMsgId());
            eMMessageCreateSendMessage.setAttribute("time", System.currentTimeMillis());
            eMMessageCreateSendMessage.setAttribute("fromUid", AccountManager.m97946E().m97969F().getUid());
            eMMessageCreateSendMessage.addBody(eMCmdMessageBody);
            eMMessageCreateSendMessage.setTo(message.getFrom());
            m32615r1(context, eMMessageCreateSendMessage);
            message.setAcked(true);
            EMClient.getInstance().chatManager().updateMessage(eMMessageCreateSendMessage);
        }
    }

    /* renamed from: A0 */
    public final EMMessage m32630A0() {
        List<C8559a> list = this.f28249j;
        if (list != null && !list.isEmpty()) {
            EMMessage eMMessage = this.f28249j.get(r0.size() - 1).f28056a;
            if (eMMessage != null) {
                return eMMessage;
            }
        }
        List<EMMessage> allMessages = this.f28241b.getAllMessages();
        if (allMessages.size() > 0) {
            return allMessages.get(allMessages.size() - 1);
        }
        return null;
    }

    /* renamed from: B0 */
    public List<C8559a> m32631B0() {
        return this.f28249j;
    }

    /* renamed from: B1 */
    public void m32632B1(InterfaceC8612c chatRecordCallback) {
        this.f28248i = chatRecordCallback;
    }

    /* renamed from: C0 */
    public final void m32633C0() {
        if (this.f28264y == null) {
            this.f28264y = new CopyOnWriteArrayList<>();
        }
        if (this.f28265z || this.f28264y.size() == 0) {
            return;
        }
        this.f28265z = true;
        final List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Iterator<String> it = this.f28264y.iterator();
        while (it.hasNext()) {
            listSynchronizedList.add(it.next());
            if (listSynchronizedList.size() >= f28233T) {
                break;
            }
        }
        if (listSynchronizedList.size() <= 0) {
            this.f28265z = false;
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f28219F, "needLoadDB = " + listSynchronizedList.size());
        C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.k0
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return ChatRecordManager.m32591f(this.f28912a, listSynchronizedList);
            }
        }).execute();
    }

    /* renamed from: C1 */
    public void m32634C1(EMConversation conversation, boolean onCreate) {
        this.f28241b = conversation;
        if (this.f28251l == C10883e.f36829M) {
            this.f28263x = false;
            return;
        }
        if (onCreate) {
            return;
        }
        if (this.f28249j.size() != 0) {
            m32692h1();
        } else {
            C6335d.m22919d().m23008u().mo22909i(f28219F, "setConversation 0");
            m32693i1();
        }
    }

    /* renamed from: D1 */
    public void m32636D1(EMCallBack activityEMCallBack) {
        this.f28246g = activityEMCallBack;
    }

    /* renamed from: E1 */
    public final void m32638E1(EMMessage emMessage, String ext) {
        if (emMessage == null || TextUtils.isEmpty(ext)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(ext);
            Iterator itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String str = (String) itKeys.next();
                try {
                    emMessage.setAttribute(str, jSONObject.getBoolean(str));
                } catch (JSONException e11) {
                    e11.printStackTrace();
                    try {
                        emMessage.setAttribute(str, jSONObject.getInt(str));
                    } catch (JSONException e12) {
                        e12.printStackTrace();
                        try {
                            emMessage.setAttribute(str, jSONObject.getLong(str));
                        } catch (JSONException e13) {
                            e13.printStackTrace();
                            try {
                                emMessage.setAttribute(str, jSONObject.getJSONArray(str));
                            } catch (JSONException e14) {
                                e14.printStackTrace();
                                try {
                                    emMessage.setAttribute(str, jSONObject.getJSONObject(str));
                                } catch (JSONException e15) {
                                    e15.printStackTrace();
                                    try {
                                        emMessage.setAttribute(str, jSONObject.getString(str));
                                    } catch (JSONException e16) {
                                        e16.printStackTrace();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e17) {
            e17.printStackTrace();
        }
    }

    /* renamed from: F1 */
    public void m32639F1(int from) {
        this.f28251l = from;
    }

    /* renamed from: G1 */
    public void m32641G1(boolean hasMoreDown) {
        this.f28250k = hasMoreDown;
    }

    /* renamed from: H1 */
    public void m32643H1(boolean isMeet) {
        this.f28253n = isMeet;
    }

    /* renamed from: J1 */
    public void m32645J1(ListView mListView) {
        this.f28242c = mListView;
    }

    /* renamed from: K1 */
    public void m32646K1(boolean loadUserFromWeb) {
        this.f28243d = loadUserFromWeb;
    }

    /* renamed from: L0 */
    public final void m32647L0() {
        if (this.f28258s) {
            return;
        }
        this.f28258s = true;
        this.f28242c.setOnScrollListener(new C8640p());
    }

    /* renamed from: N1 */
    public void m32648N1(long time) {
        this.f28262w = time;
    }

    /* renamed from: P */
    public final void m32649P(DataChatRecord dataChatRecord) {
        if (dataChatRecord == null || dataChatRecord.getList() == null || dataChatRecord.getList().isEmpty()) {
            return;
        }
        Iterator<ChatRecord> it = dataChatRecord.getList().iterator();
        while (it.hasNext()) {
            ChatRecord next = it.next();
            if (this.f28241b.getMessage(next.getHxMsgId(), true) != null) {
                return;
            }
            EMMessage eMMessageM32686d0 = m32686d0(next);
            if (eMMessageM32686d0 != null) {
                this.f28241b.insertMessage(eMMessageM32686d0);
            }
        }
    }

    /* renamed from: P0 */
    public final boolean m32650P0(String filePath) {
        try {
            return (((double) new File(filePath).length()) / 1024.0d) / 1024.0d > 20.0d;
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22903b(f28219F, "isBigImage e", e11);
            return false;
        }
    }

    /* renamed from: Q0 */
    public final boolean m32653Q0(EMMessage emMessage) {
        if (emMessage == null) {
            return false;
        }
        return !TextUtils.isEmpty(emMessage.getStringAttribute(LessonOnlineManager.f37126J2, ""));
    }

    /* renamed from: Q1 */
    public void m32654Q1(EMMessage eMMessage, boolean z11, boolean z12) {
        int size;
        TopicImage topicImageM32711z0;
        TopicImage topicImageM32711z02;
        if (eMMessage == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        C6335d.m22919d().m23008u().mo22909i(f28219F, " edit= " + z11 + " isReplay= " + z12);
        if (z12) {
            if (eMMessage.getType() == EMMessage.Type.IMAGE && (topicImageM32711z0 = m32711z0(eMMessage)) != null && (!TextUtils.isEmpty(topicImageM32711z0.getImgUrl()) || !TextUtils.isEmpty(topicImageM32711z0.getLocalPath()))) {
                topicImageM32711z0.getConfig().setImmediatelyEdit(z11 ? 1 : 0);
                arrayList.add(topicImageM32711z0);
            }
            size = 0;
        } else {
            Iterator it = new ArrayList(this.f28249j).iterator();
            size = 0;
            boolean z13 = false;
            while (it.hasNext()) {
                EMMessage eMMessage2 = ((C8559a) it.next()).f28056a;
                if (eMMessage2 != null && eMMessage2.getType() == EMMessage.Type.IMAGE && (topicImageM32711z02 = m32711z0(eMMessage2)) != null && (!TextUtils.isEmpty(topicImageM32711z02.getImgUrl()) || !TextUtils.isEmpty(topicImageM32711z02.getLocalPath()))) {
                    if (eMMessage.getMsgId().equals(eMMessage2.getMsgId())) {
                        size = arrayList.size();
                        topicImageM32711z02.getConfig().setImmediatelyEdit(z11 ? 1 : 0);
                        z13 = true;
                    }
                    arrayList.add(topicImageM32711z02);
                    if (z13 && arrayList.size() >= 200) {
                        C6335d.m22919d().m23008u().mo22909i(f28219F, size + "=showImage initImageList..." + arrayList.size());
                    }
                }
            }
        }
        ConversationInfo conversationInfoM33493c = C8738k1.m33490d().m33493c(this.f28241b.conversationId(), false);
        if (conversationInfoM33493c == null) {
            conversationInfoM33493c = new ConversationInfo();
        }
        conversationInfoM33493c.setEmConversation(new C0138e(this.f28241b));
        C8738k1.m33490d().m33491a(conversationInfoM33493c);
        this.f28257r.post(new RunnableC8630f(eMMessage, size, arrayList));
    }

    /* renamed from: R */
    public void m32655R(EMMessage message, boolean original) {
        if (message == null) {
            return;
        }
        message.setStatus(EMMessage.Status.INPROGRESS);
        this.f28241b.insertMessage(message);
        m32574L1(message);
        m32658S(message);
        m32662U(new C8648x(MediaType.IMAGE, message, original, null, null, null));
    }

    /* renamed from: R0 */
    public boolean m32656R0() {
        return this.f28250k;
    }

    /* renamed from: R1 */
    public void m32657R1() {
        m32659S1(this.f28254o);
    }

    /* renamed from: U */
    public final void m32662U(C8648x uri) {
        if (uri == null) {
            return;
        }
        if (!this.f28239D.contains(uri)) {
            C6335d.m22919d().m23008u().mo22909i(f28219F, "addToLoopSendMedia = " + uri.f28293a);
            this.f28239D.add(uri);
        }
        m32685c1();
    }

    /* renamed from: U1 */
    public void m32664U1(int finalPosition) {
        m32700n1(new RunnableC8641q(finalPosition));
    }

    /* renamed from: V0 */
    public final boolean m32666V0(C8559a chatMessage) {
        EMMessage eMMessage;
        if (chatMessage == null || (eMMessage = chatMessage.f28056a) == null || eMMessage.getBody() == null) {
            return false;
        }
        return chatMessage.f28056a.getBody() instanceof EMTextMessageBody;
    }

    /* renamed from: V1 */
    public final void m32667V1(List<EmMessage> emMessageList) {
        C8629e c8629e = new C8629e();
        System.setProperty("java.util.Arrays.useLegacyMergeSort", C40111a.f146200j);
        Collections.sort(emMessageList, c8629e);
    }

    /* renamed from: W0 */
    public final void m32669W0() {
        if (this.f28237B || this.f28236A.size() <= 0) {
            return;
        }
        this.f28237B = true;
        final List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Iterator<String> it = this.f28236A.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!TextUtils.isEmpty(next)) {
                listSynchronizedList.add(next);
            }
            if (listSynchronizedList.size() >= f28233T) {
                break;
            }
        }
        if (listSynchronizedList == null || listSynchronizedList.size() <= 0) {
            this.f28237B = false;
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f28219F, "loadDataQueue . waitLoadData  = " + this.f28236A.size() + " listContactid  = " + listSynchronizedList.size());
        C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.o0
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return ChatRecordManager.m32594h(this.f29081a, listSynchronizedList);
            }
        }).execute();
    }

    /* renamed from: X */
    public void m32671X(C8648x videoMediaUri) {
        this.f28241b.insertMessage(videoMediaUri.f28296d);
        m32574L1(videoMediaUri.f28296d);
        m32658S(videoMediaUri.f28296d);
        m32662U(videoMediaUri);
    }

    /* renamed from: X0 */
    public void m32672X0() {
        EMMessage eMMessageM32630A0;
        if (!this.f28250k || this.f28252m || (eMMessageM32630A0 = m32630A0()) == null) {
            return;
        }
        List<EMMessage> listSearchMsgFromDB = this.f28241b.searchMsgFromDB(eMMessageM32630A0.getMsgTime() + 1, 20, EMConversation.EMSearchDirection.DOWN);
        Iterator<EMMessage> it = listSearchMsgFromDB.iterator();
        while (it.hasNext()) {
            this.f28241b.insertMessage(it.next());
        }
        if (listSearchMsgFromDB.isEmpty()) {
            this.f28250k = false;
        }
        m32692h1();
    }

    /* renamed from: Y */
    public void m32674Y(String msgId) {
        boolean z11 = this.f28258s && !TextUtils.isEmpty(C8782t0.m34083d().f29352a);
        if (this.f28259t && this.f28260u == 0 && z11) {
            C6335d.m22919d().mo22905d(C8782t0.f29350d, "autoSmoothToLast...end");
            m32664U1(this.f28242c.getAdapter().getCount());
        }
    }

    /* renamed from: Y1 */
    public final void m32676Y1(final C8648x remove) {
        C8775r3.m33954v(this.f36805a).m33971m(new C8639o(remove));
        this.f28257r.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.m0
            @Override // java.lang.Runnable
            public final void run() {
                ChatRecordManager.m32589e(this.f28987a, remove);
            }
        });
    }

    /* renamed from: Z1 */
    public void m32679Z1(final Uri uri, EMMessage message) {
        HashMap map = new HashMap();
        map.put(uri, message);
        C8775r3.m33954v(this.f36805a).m33973o(map).observeForever(new Observer() { // from class: com.chaoxing.mobile.chat.manager.q0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChatRecordManager.m32585a(this.f29100a, uri, (Map) obj);
            }
        });
    }

    /* renamed from: b0 */
    public final void m32682b0(List<EMMessage> messages) {
        if (messages == null || messages.isEmpty()) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            String strConversationId = this.f28241b.conversationId();
            for (EMMessage eMMessage : messages) {
                jSONArray.put(eMMessage.getMsgId());
                String to2 = eMMessage.getTo();
                eMMessage.setAttribute("checkTime", System.currentTimeMillis());
                strConversationId = to2;
            }
            m32702p1(strConversationId, jSONArray);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22903b(f28219F, " = checkMessagesAck = ", e11);
        }
    }

    /* renamed from: b1 */
    public final void m32683b1(final List<EMMessage> emMessageList1) {
        EMConversation eMConversation;
        if (!this.f28243d || (eMConversation = this.f28241b) == null || !eMConversation.isGroup() || emMessageList1 == null) {
            return;
        }
        C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.j0
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return ChatRecordManager.m32587c(this.f28896a, emMessageList1);
            }
        }).execute();
    }

    /* renamed from: c0 */
    public void m32684c0(final boolean isChooseOriginal, final List<UriFile> uriFiles, final Boolean complete) {
        HashMap map = new HashMap();
        for (UriFile uriFile : uriFiles) {
            if (uriFile.getUri() != null && C39260c.m159722o(C39260c.m159710c(uriFile.getName()))) {
                Uri uri = uriFile.getUri();
                map.put(uri, m32572K0(uri, this.f28241b.conversationId()));
            }
        }
        C8775r3.m33954v(this.f36805a).m33973o(map).observeForever(new Observer() { // from class: com.chaoxing.mobile.chat.manager.n0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChatRecordManager.m32592g(this.f29059a, uriFiles, complete, isChooseOriginal, (Map) obj);
            }
        });
    }

    /* renamed from: d1 */
    public final void m32687d1(List<EmMessage> emMessageList) {
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        for (int size = emMessageList.size() - 1; size >= 0; size--) {
            EmMessage emMessage = emMessageList.get(size);
            if (emMessage.getChatType() == EMMessage.ChatType.Chat) {
                if (emMessage.direct() == EMMessage.Direct.SEND) {
                    if (!z11 || emMessage.getType() == EMMessage.Type.VOICE) {
                        if (emMessage.isAcked()) {
                        }
                    } else if (!emMessage.isAcked()) {
                        if (C10025l.m38268a(emMessage.getMsgTime()) <= 7.0d) {
                            emMessage.setAcked(true);
                        } else if (m32590e1(emMessage.getEMMessage())) {
                            arrayList.add(emMessage.getEMMessage());
                        }
                    }
                } else if (!emMessage.isAcked()) {
                    try {
                        if (emMessage.getType() != EMMessage.Type.VOICE || emMessage.getEMMessage().getStringAttribute("voiceToText", null) != null) {
                            EMClient.getInstance().chatManager().ackMessageRead(emMessage.getFrom(), emMessage.getMsgId());
                        }
                    } catch (HyphenateException e11) {
                        e11.printStackTrace();
                    }
                }
                z11 = true;
            } else if (emMessage.direct() != EMMessage.Direct.SEND) {
                if (!emMessage.isAcked() && (emMessage.getType() != EMMessage.Type.VOICE || emMessage.getEMMessage().getStringAttribute("voiceToText", null) != null)) {
                    m32705v1(emMessage);
                }
                z11 = true;
            }
        }
        m32682b0(arrayList);
    }

    /* renamed from: e0 */
    public final EMMessage m32688e0(EMMessage message, ChatMessageTip tipMsg) {
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        EMTextMessageBody eMTextMessageBody = new EMTextMessageBody(" ");
        eMMessageCreateSendMessage.setAttribute(C8560b.f28090a, C41243d.m166798a().m107913D(tipMsg));
        eMMessageCreateSendMessage.addBody(eMTextMessageBody);
        eMMessageCreateSendMessage.setTo(message.getTo());
        eMMessageCreateSendMessage.setChatType(message.getChatType());
        eMMessageCreateSendMessage.setMsgTime(message.getMsgTime());
        return eMMessageCreateSendMessage;
    }

    /* renamed from: f0 */
    public void m32689f0() {
        Handler handler = this.f28257r;
        if (handler != null) {
            handler.removeMessages(0);
            this.f28257r.removeMessages(1);
            this.f28257r.removeMessages(2);
            this.f28257r.removeMessages(3);
            this.f28257r.removeMessages(4);
            this.f28257r.removeMessages(5);
        }
        this.f28238C.clear();
    }

    /* renamed from: g1 */
    public void m32691g1(String msgId) {
        if (this.f28249j == null || TextUtils.isEmpty(msgId)) {
            return;
        }
        Iterator<C8559a> it = this.f28249j.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            EMMessage eMMessage = it.next().f28056a;
            if (eMMessage != null) {
                if (z11) {
                    if (eMMessage.getType() == EMMessage.Type.VOICE && eMMessage.direct() == EMMessage.Direct.RECEIVE && !eMMessage.isListened()) {
                        C8815z3.m34339x(this.f28247h, eMMessage);
                        return;
                    }
                } else if (msgId.equals(eMMessage.getMsgId())) {
                    z11 = true;
                }
            }
        }
    }

    /* renamed from: j1 */
    public void m32694j1() {
        this.f28241b.clear();
        this.f28241b.loadMoreMsgFromDB(null, 20);
        m32693i1();
    }

    /* renamed from: m0 */
    public final void m32697m0(String url, String path) throws Exception {
        int iIndexOf = url.indexOf("/", 9);
        String strSubstring = url.substring(0, iIndexOf + 1);
        C39533e0<ResponseBody> c39533e0Execute = ((InterfaceC41629a) C32535s.m132431c(strSubstring).m160426g(InterfaceC41629a.class)).m168564a(url.substring(iIndexOf)).execute();
        if (c39533e0Execute != null) {
            C26099e.m106612j(path, c39533e0Execute.m160413a().byteStream(), null);
        }
    }

    /* renamed from: n0 */
    public LiveData<File> m32699n0(String url, String path) {
        return C22802x.m91551p(this.f36805a, path, new C38883g(url));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onSendMessageToSelfEvent(C32549f0 event) {
        EMConversation eMConversation;
        if (event == null || (eMConversation = this.f28241b) == null || !TextUtils.equals(eMConversation.conversationId(), event.f125903a)) {
            return;
        }
        this.f28240E = false;
        m32685c1();
        m32692h1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0196, code lost:
    
        if (r3 == null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x019c, code lost:
    
        if (android.text.TextUtils.equals(r6, r2) == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x019e, code lost:
    
        r3.f28063h = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01a0, code lost:
    
        return r5;
     */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<C8559a> m32703t0(List<EMMessage> emMessageList1) {
        if (emMessageList1 == null) {
            return null;
        }
        m32683b1(emMessageList1);
        long j11 = 0;
        this.f28245f = 0L;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < emMessageList1.size(); i11++) {
            EMMessage eMMessage = emMessageList1.get(i11);
            arrayList2.add(new EmMessage(eMMessage));
            m32583S0(eMMessage);
        }
        m32667V1(arrayList2);
        m32687d1(arrayList2);
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        boolean z11 = LessonOnlineManager.m41792q5() && TextUtils.equals(LessonOnlineManager.m41729V3().m42167p3(), this.f28241b.conversationId());
        Iterator it = arrayList2.iterator();
        boolean z12 = false;
        while (it.hasNext()) {
            EmMessage emMessage = (EmMessage) it.next();
            if (!C10041z.m38348c(emMessage.getEMMessage())) {
                C8559a c8559a = new C8559a();
                c8559a.f28056a = emMessage.getEMMessage();
                if (z12 || emMessage.getMsgTime() <= timeInMillis) {
                    long j12 = this.f28245f;
                    if (j12 == j11 || j12 > emMessage.getMsgTime() || emMessage.getMsgTime() - this.f28245f > 60000) {
                        c8559a.f28058c = true;
                    } else {
                        c8559a.f28058c = false;
                    }
                } else {
                    c8559a.f28058c = true;
                    c8559a.f28059d = true;
                    z12 = true;
                }
                c8559a.f28062g = emMessage.getMsgTime();
                if (emMessage.getMsgId().equals(this.f28254o)) {
                    c8559a.f28061f = "--------------  以下为新消息  --------------";
                }
                String msgId = emMessage.getMsgId();
                c8559a.f28057b = m32614r0(emMessage);
                int i12 = 0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    i12++;
                    if (i12 > 5) {
                        break;
                    }
                    if (TextUtils.equals(((C8559a) arrayList.get(size)).f28056a.getMsgId(), msgId)) {
                        break;
                    }
                }
                if (emMessage.getType() != EMMessage.Type.FILE || emMessage.direct() == EMMessage.Direct.RECEIVE) {
                    arrayList.add(c8559a);
                    m32660T(emMessage.getEMMessage(), arrayList);
                    if (this.f28253n && m32653Q0(emMessage.getEMMessage()) && z11) {
                        m32652Q(emMessage.getEMMessage(), arrayList);
                    }
                    this.f28245f = emMessage.getMsgTime();
                }
                j11 = 0;
            }
        }
        this.f28245f = j11;
        try {
            int size2 = arrayList.size() - 1;
            String str = null;
            C8559a c8559a2 = null;
            while (true) {
                if (size2 < 0) {
                    break;
                }
                C8559a c8559a3 = (C8559a) arrayList.get(size2);
                if (m32663U0(c8559a3) && TextUtils.isEmpty(m32640G0(c8559a3))) {
                    String strM32642H0 = m32642H0(c8559a3);
                    if (!TextUtils.isEmpty(strM32642H0)) {
                        if (!TextUtils.isEmpty(str)) {
                            break;
                        }
                        if (System.currentTimeMillis() - c8559a3.f28062g > 86400000) {
                            return arrayList;
                        }
                        c8559a2 = c8559a3;
                        str = strM32642H0;
                    }
                    size2--;
                }
            }
            return arrayList;
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f28219F, "error", e11);
            return arrayList;
        }
    }

    /* renamed from: u0 */
    public EMConversation m32704u0() {
        return this.f28241b;
    }

    /* renamed from: v1 */
    public void m32705v1(EmMessage emMessage) {
        m32620t1(this.f36805a, emMessage);
    }

    /* renamed from: w0 */
    public EMMessage m32706w0() {
        EMMessage eMMessage;
        List<C8559a> list = this.f28249j;
        if (list != null && !list.isEmpty() && (eMMessage = this.f28249j.get(0).f28056a) != null) {
            return eMMessage;
        }
        List<EMMessage> allMessages = this.f28241b.getAllMessages();
        if (allMessages.size() > 0) {
            return allMessages.get(0);
        }
        return null;
    }

    /* renamed from: x0 */
    public String m32707x0() {
        return this.f28254o;
    }

    /* renamed from: y1 */
    public void m32710y1(final EMMessage message, final Attachment attachment, final boolean original, InterfaceC0113c callBack) {
        message.setStatus(EMMessage.Status.INPROGRESS);
        if (C8717g0.m33293l1()) {
            message.setStatus(EMMessage.Status.FAIL);
            this.f28241b.insertMessage(message);
            C10011e.m38208l(31, message, C6759c.m24571b(C8207R.string.message_error_user_type_0));
            m32693i1();
            return;
        }
        if (message.getBody() instanceof EMImageMessageBody) {
            C40496a.m164887c().mo31222a(new C8632h(message, original)).mo31205b(new C8631g(message, callBack));
            return;
        }
        try {
            message.setMessageStatusCallback(new C8649y(message, attachment, callBack));
            m32615r1(this.f36805a, message);
            C10008c0.m38184i().m38191n(message);
            if (attachment != null) {
                C10006b0.m38164f().m38170g(message.getMsgId(), attachment);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            message.setStatus(EMMessage.Status.FAIL);
        }
        m32693i1();
    }

    public ChatRecordManager(Activity mActivity, List<C8559a> list_message) {
        super(mActivity);
        this.f28244e = 0;
        this.f28245f = 0L;
        this.f28250k = false;
        this.f28252m = false;
        this.f28253n = false;
        this.f28255p = 0L;
        this.f28256q = InterfaceC24198n.f91146a;
        this.f28257r = new HandlerC8635k();
        this.f28259t = true;
        this.f28263x = true;
        this.f28264y = new CopyOnWriteArrayList<>();
        this.f28236A = new CopyOnWriteArrayList<>();
        this.f28237B = false;
        this.f28238C = new ConcurrentHashMap();
        this.f28239D = new CopyOnWriteArrayList();
        this.f28247h = mActivity;
        this.f28249j = list_message;
        EventBus.getDefault().register(this);
    }

    /* renamed from: I1 */
    public static SpannableStringBuilder m32568I1(Context context, String content, int paragraphSpacing, float lineHeight, float lineSpacingExtra) {
        if (TextUtils.isEmpty(content)) {
            return new SpannableStringBuilder();
        }
        if (!content.contains("\n")) {
            content = content + "\n";
        }
        String strReplace = content.replace("\n", "\n\r");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strReplace);
        int iIndexOf = strReplace.indexOf("\n\r");
        Drawable drawable = ContextCompat.getDrawable(context, C8207R.drawable.paragraph_space);
        float f11 = context.getResources().getDisplayMetrics().density;
        drawable.setBounds(0, 0, 1, (int) (((lineHeight - (lineSpacingExtra * f11)) / 1.2d) + ((paragraphSpacing - lineSpacingExtra) * f11)));
        spannableStringBuilder.setSpan(new ImageSpan(drawable), iIndexOf + 1, iIndexOf + 2, 33);
        return spannableStringBuilder;
    }

    /* renamed from: L1 */
    public static void m32574L1(EMMessage message) {
        if (C8717g0.m33284i1(message)) {
            message.setAttribute("selfMessageLocalTime", message.localTime());
            message.setAttribute("selfMessageLocalId", message.getMsgId());
        }
    }

    /* renamed from: O1 */
    public static void m32582O1(Activity mActivity, int offset, ArrayList<TopicImage> imageUrlList, String jsonStr) {
        if (!C26119y.m106919e0(mActivity) && imageUrlList != null) {
            C6335d.m22919d().m23008u().mo22909i(f28219F, offset + " = 打开大图 数据=" + imageUrlList.size());
            if (mActivity instanceof ChattingActivity) {
                TopicImageViewerActivity.m60141O5(mActivity, imageUrlList, offset, false, C10883e.f36879s, 65366, jsonStr);
            } else {
                TopicImageViewerActivity.m60142P5(mActivity, imageUrlList, offset, false, C10883e.f36852e0, jsonStr);
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m32585a(ChatRecordManager chatRecordManager, Uri uri, Map map) {
        chatRecordManager.getClass();
        chatRecordManager.m32671X((C8648x) map.get(uri.toString()));
        chatRecordManager.m32693i1();
    }

    /* renamed from: b */
    public static /* synthetic */ void m32586b(EMMessage eMMessage, String str, String str2, C35109t c35109t) {
        EMMessage.Type type;
        if (c35109t.isSuccessful()) {
            ResponseData2 responseData2 = (ResponseData2) c35109t.m139286g();
            if (responseData2.getResult() == 1) {
                eMMessage.setStatus(EMMessage.Status.SUCCESS);
                C6335d.m22919d().m23008u().mo22909i(f28219F, "doSendToSelfImage = " + responseData2.getMsg());
            } else {
                eMMessage.setStatus(EMMessage.Status.FAIL);
                C6335d.m22919d().m23008u().mo22907e(f28219F, "doSendToSelfImage 2=" + responseData2.getErrorMsg());
            }
        } else {
            eMMessage.setStatus(EMMessage.Status.FAIL);
            C6335d.m22919d().m23008u().mo22907e(f28219F, " = doSendToSelfImage = " + c35109t);
        }
        EventBus eventBus = EventBus.getDefault();
        if (TextUtils.equals(SocialConstants.PARAM_IMG_URL, str2)) {
            type = EMMessage.Type.IMAGE;
        } else {
            type = EMMessage.Type.VOICE;
        }
        eventBus.post(new C32549f0(str, type));
    }

    /* renamed from: c */
    public static /* synthetic */ Void m32587c(ChatRecordManager chatRecordManager, List list) {
        chatRecordManager.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            EMMessage eMMessage = (EMMessage) list.get(i11);
            if (eMMessage != null && C24201q.m98625c().m98629e(eMMessage.getFrom()) == null) {
                chatRecordManager.m32668W(String.valueOf(eMMessage.getFrom()));
            }
            chatRecordManager.m32633C0();
        }
        return null;
    }

    /* renamed from: d */
    public static /* synthetic */ void m32588d(EMMessage eMMessage, String str, C35109t c35109t) {
        if (c35109t.isSuccessful()) {
            ResponseData2 responseData2 = (ResponseData2) c35109t.m139286g();
            if (responseData2.getResult() == 1) {
                eMMessage.setStatus(EMMessage.Status.SUCCESS);
                C6335d.m22919d().m23008u().mo22909i(f28219F, "doSendToSelfText = " + responseData2.getMsg());
            } else {
                eMMessage.setStatus(EMMessage.Status.FAIL);
                C6335d.m22919d().m23008u().mo22907e(f28219F, "doSendToSelfText2= " + responseData2.getErrorMsg());
            }
        } else {
            eMMessage.setStatus(EMMessage.Status.FAIL);
            C6335d.m22919d().m23008u().mo22907e(f28219F, "doSendToSelfText error= " + c35109t);
        }
        EventBus.getDefault().post(new C32549f0(str, EMMessage.Type.TXT));
    }

    /* renamed from: e */
    public static /* synthetic */ void m32589e(ChatRecordManager chatRecordManager, C8648x c8648x) {
        chatRecordManager.getClass();
        C6335d.m22919d().m23008u().mo22909i(f28219F, c8648x.f28293a + " VIDEO = sendMessage = ");
        C8775r3.m33954v(chatRecordManager.f36805a).m33969O(c8648x.f28297e, c8648x.f28298f, c8648x.f28299g);
    }

    /* renamed from: f */
    public static /* synthetic */ Void m32591f(ChatRecordManager chatRecordManager, List list) {
        Handler handler;
        chatRecordManager.getClass();
        Map<String, ContactPersonInfo> mapM139880W = C35189c.m139842N(C8104e.m30969l().m30979m()).m139880W(list);
        Iterator it = list.iterator();
        while (true) {
            boolean zContainsKey = false;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            if (mapM139880W != null) {
                zContainsKey = mapM139880W.containsKey(str);
            }
            if (!zContainsKey) {
                chatRecordManager.m32665V(str);
            } else {
                C24201q.m98625c().m98633i(mapM139880W.get(str));
            }
            chatRecordManager.f28264y.remove(str);
        }
        if (mapM139880W != null && mapM139880W.size() > 0 && (handler = chatRecordManager.f28257r) != null) {
            handler.removeMessages(5);
            chatRecordManager.f28257r.sendEmptyMessage(5);
        }
        chatRecordManager.f28265z = false;
        chatRecordManager.m32669W0();
        chatRecordManager.m32633C0();
        return null;
    }

    /* renamed from: g */
    public static /* synthetic */ void m32592g(ChatRecordManager chatRecordManager, List list, Boolean bool, boolean z11, Map map) {
        chatRecordManager.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UriFile uriFile = (UriFile) it.next();
            if (uriFile.getUri() != null) {
                try {
                    if (C39260c.m159722o(C39260c.m159710c(uriFile.getName()))) {
                        C8648x c8648x = (C8648x) map.get(uriFile.getUri().toString());
                        c8648x.f28296d.setLocalTime(System.currentTimeMillis());
                        chatRecordManager.m32671X(c8648x);
                    } else {
                        String strM38217a = C10013f.m38217a(chatRecordManager.f28241b, uriFile.getUri().getPath());
                        if (!TextUtils.isEmpty(strM38217a) && bool == Boolean.TRUE) {
                            chatRecordManager.m32655R(chatRecordManager.m32709y0(new File(strM38217a), chatRecordManager.f28241b.conversationId()), z11);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        chatRecordManager.m32693i1();
    }

    /* renamed from: h */
    public static /* synthetic */ Void m32594h(ChatRecordManager chatRecordManager, List list) {
        chatRecordManager.getClass();
        C24197p.m98584k(C8104e.m30969l().m30979m()).m98591p(chatRecordManager.f28256q, list, chatRecordManager.new C8626b(list));
        return null;
    }

    /* renamed from: h0 */
    public static void m32595h0(EMMessage emMessage) {
        EMClient.getInstance().chatManager().sendMessage(emMessage);
        EventBus.getDefault().post(new C32545d0(emMessage.conversationId()));
    }

    /* renamed from: i0 */
    public static void m32597i0(EMMessage emMessage, String currentUser, String puid) {
        EMMessageBody body = emMessage.getBody();
        emMessage.setAttribute("selfMessageLocalTime", emMessage.localTime());
        emMessage.setAttribute("selfMessageLocalId", emMessage.getMsgId());
        if (body instanceof EMImageMessageBody) {
            File file = new File(((EMImageMessageBody) body).getLocalUrl());
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject = new JSONObject((Map) emMessage.ext());
            } catch (Exception unused) {
            }
            m32599j0(emMessage, currentUser, puid, file, SocialConstants.PARAM_IMG_URL, "0", jSONObject.toString());
            return;
        }
        if (body instanceof EMVoiceMessageBody) {
            EMClient.getInstance().chatManager().saveMessage(emMessage);
            EMVoiceMessageBody eMVoiceMessageBody = (EMVoiceMessageBody) body;
            File file2 = new File(eMVoiceMessageBody.getLocalUrl());
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2 = new JSONObject((Map) emMessage.ext());
            } catch (Exception unused2) {
            }
            m32599j0(emMessage, currentUser, puid, file2, "audio", eMVoiceMessageBody.getLength() + "", jSONObject2.toString());
            return;
        }
        if (body instanceof EMTextMessageBody) {
            EMClient.getInstance().chatManager().saveMessage(emMessage);
            EMTextMessageBody eMTextMessageBody = (EMTextMessageBody) body;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("type", "txt");
                jSONObject3.put("msg", eMTextMessageBody.getMessage());
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4 = new JSONObject((Map) emMessage.ext());
                } catch (Exception unused3) {
                }
                m32601k0(emMessage, currentUser, jSONObject4.toString(), jSONObject3.toString());
                return;
            } catch (JSONException unused4) {
                return;
            }
        }
        C6335d.m22919d().mo22909i(f28219F, "doSendToSelf error = " + body);
        m32595h0(emMessage);
    }

    /* renamed from: k0 */
    public static void m32601k0(final EMMessage emMessage, final String currentUser, String ext, String msg) {
        C32810a.m133397e().m133405i(msg, ext, new Observer() { // from class: com.chaoxing.mobile.chat.manager.p0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChatRecordManager.m32588d(emMessage, currentUser, (C35109t) obj);
            }
        });
    }

    /* renamed from: k1 */
    public static void m32602k1(EMMessage emMessage) {
        String stringAttribute;
        EMChatManager eMChatManagerChatManager;
        EMMessage message;
        EMConversation.EMConversationType eMConversationType;
        if (m32584T0(emMessage) && (message = (eMChatManagerChatManager = EMClient.getInstance().chatManager()).getMessage((stringAttribute = emMessage.getStringAttribute("tempMessageId", "")))) != null) {
            if (message.getChatType() == EMMessage.ChatType.Chat) {
                eMConversationType = EMConversation.EMConversationType.Chat;
            } else {
                eMConversationType = EMConversation.EMConversationType.GroupChat;
            }
            EMConversation conversation = eMChatManagerChatManager.getConversation(message.conversationId(), eMConversationType, false);
            if (conversation != null) {
                conversation.removeMessage(stringAttribute);
            }
        }
    }

    /* renamed from: p0 */
    public static AbstractC40454m m32609p0(EMMessage emMessage) {
        if (!m32584T0(emMessage)) {
            return null;
        }
        String stringAttribute = emMessage.getStringAttribute("robotMessageInfo", "");
        C6335d.m22919d().mo22909i(f28219F, "getAnswerForServiceMessage = " + stringAttribute);
        try {
            if (new JSONObject(stringAttribute).optInt("option", 0) == 12) {
                AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(AiErrorMessage.ErrorType.force_stop);
                C8782t0.m34083d().m34087g(emMessage.getMsgId(), aiErrorMessageM19383c);
                return aiErrorMessageM19383c;
            }
        } catch (JSONException unused) {
        }
        AbstractC40454m abstractC40454mM166780b = C41237b.m166780b(emMessage.getMsgId(), stringAttribute);
        C8782t0.m34083d().m34087g(emMessage.getMsgId(), abstractC40454mM166780b);
        return abstractC40454mM166780b;
    }

    /* renamed from: q1 */
    public static void m32612q1(Context context, EMMessage emMessage) {
        if (EMClient.getInstance().isLoggedInBefore()) {
            m32593g0(emMessage);
        } else {
            C8717g0.m33312u0(context).m33364r1(new C8628d(emMessage));
        }
    }

    /* renamed from: t1 */
    public static void m32620t1(Context context, EmMessage message) {
        m32626w1(context, message);
    }

    /* renamed from: E0 */
    public ContactPersonInfo m32637E0(String uid, boolean isSynchronized) {
        ContactPersonInfo contactPersonInfoM98629e = C24201q.m98625c().m98629e(uid);
        if (contactPersonInfoM98629e == null) {
            if (isSynchronized && Looper.myLooper() != Looper.getMainLooper()) {
                return C35189c.m139842N(this.f36805a).m139874Q(uid);
            }
            m32668W(uid);
        }
        return contactPersonInfoM98629e;
    }

    /* renamed from: I0 */
    public String m32644I0(String msgId, int beforeCount) {
        if (TextUtils.isEmpty(msgId)) {
            return null;
        }
        List<EMMessage> allMessages = this.f28241b.getAllMessages();
        if (allMessages.isEmpty()) {
            return null;
        }
        int i11 = -1;
        String msgId2 = null;
        for (int i12 = 0; i12 < (beforeCount / 20) + 2 && !allMessages.isEmpty(); i12++) {
            int size = allMessages.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                EMMessage eMMessage = allMessages.get(size);
                if (eMMessage != null) {
                    if (i11 >= 0) {
                        i11++;
                        if (i11 == beforeCount) {
                            msgId2 = eMMessage.getMsgId();
                            break;
                        }
                    } else if (msgId.equals(eMMessage.getMsgId())) {
                        i11 = 1;
                    }
                }
                size--;
            }
            if (!TextUtils.isEmpty(msgId2)) {
                this.f28254o = msgId2;
                return msgId2;
            }
            allMessages = this.f28241b.loadMoreMsgFromDB(allMessages.get(0).getMsgId(), 20);
        }
        return null;
    }

    /* renamed from: Q */
    public final void m32652Q(EMMessage emMessage, List<C8559a> messageList) {
        ChatMessageTip chatMessageTipM32624v0 = m32624v0(emMessage);
        if (chatMessageTipM32624v0 != null) {
            C8559a c8559a = new C8559a();
            c8559a.f28056a = m32688e0(emMessage, chatMessageTipM32624v0);
            messageList.add(c8559a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b9, code lost:
    
        if (r3 < 50) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bb, code lost:
    
        com.chaoxing.android.log.C6335d.m22919d().m23008u().mo22909i(com.chaoxing.mobile.chat.manager.ChatRecordManager.f28219F, "smoothToItem 1000 break");
     */
    /* renamed from: S1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m32659S1(final String msgId) {
        if (TextUtils.isEmpty(msgId)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f28219F, "smoothToItem msgId = " + msgId);
        int i11 = 0;
        while (true) {
            if (i11 < this.f28249j.size()) {
                EMMessage eMMessage = this.f28249j.get(i11).f28056a;
                if (eMMessage != null && msgId.equals(eMMessage.getMsgId())) {
                    break;
                } else {
                    i11++;
                }
            } else {
                i11 = -1;
                break;
            }
        }
        if (i11 >= 0) {
            C6335d.m22919d().m23008u().mo22909i(f28219F, "smoothToItem run...");
            m32664U1(i11);
            return;
        }
        String msgId2 = null;
        int i12 = 0;
        loop1: while (true) {
            EMMessage eMMessageM32706w0 = m32706w0();
            if (eMMessageM32706w0 == null) {
                break;
            }
            if (TextUtils.equals(msgId2, eMMessageM32706w0.getMsgId())) {
                C6335d.m22919d().m23008u().mo22909i(f28219F, "smoothToItem equals break");
                break;
            }
            msgId2 = eMMessageM32706w0.getMsgId();
            List<EMMessage> listLoadMoreMsgFromDB = this.f28241b.loadMoreMsgFromDB(eMMessageM32706w0.getMsgId(), 20);
            if (listLoadMoreMsgFromDB != null && !listLoadMoreMsgFromDB.isEmpty()) {
                int i13 = 0;
                while (true) {
                    if (i13 >= listLoadMoreMsgFromDB.size()) {
                        break;
                    } else if (msgId.equals(listLoadMoreMsgFromDB.get(i13).getMsgId())) {
                        break loop1;
                    } else {
                        i13++;
                    }
                }
            } else {
                break;
            }
            i12++;
        }
        C6335d.m22919d().m23008u().mo22909i(f28219F, "smoothToItem else run...");
        m32700n1(new RunnableC8625a(msgId));
    }

    /* renamed from: T */
    public final void m32660T(EMMessage emMessage, List<C8559a> messageList) {
        List<ChatMessageTip> listM32564F0 = m32564F0(emMessage);
        if (listM32564F0 != null && listM32564F0.size() > 0) {
            for (ChatMessageTip chatMessageTip : listM32564F0) {
                C8559a c8559a = new C8559a();
                c8559a.f28056a = m32688e0(emMessage, chatMessageTip);
                messageList.add(c8559a);
            }
            C6335d.m22919d().mo22909i(f28219F, emMessage.getMsgId() + " = addMessageTipToList = " + listM32564F0.size());
        }
    }

    /* renamed from: T1 */
    public final void m32661T1(String msgId) {
        if (!TextUtils.isEmpty(msgId)) {
            for (int i11 = 0; i11 < this.f28249j.size(); i11++) {
                if (msgId.equals(this.f28249j.get(i11).f28056a.getMsgId())) {
                    this.f28242c.smoothScrollToPosition(i11);
                    return;
                }
            }
        }
    }

    /* renamed from: V */
    public final void m32665V(String uid) {
        if (!TextUtils.isEmpty(uid)) {
            if (this.f28236A == null) {
                this.f28236A = new CopyOnWriteArrayList<>();
            }
            if (!this.f28236A.contains(String.valueOf(uid))) {
                C6335d.m22919d().m23008u().mo22909i(f28219F, "addToWaitLoad id = " + uid);
                this.f28236A.add(String.valueOf(uid));
            }
        }
    }

    /* renamed from: W */
    public final void m32668W(String uid) {
        if (TextUtils.isEmpty(uid)) {
            return;
        }
        if (this.f28264y == null) {
            this.f28264y = new CopyOnWriteArrayList<>();
        }
        if (this.f28236A == null) {
            this.f28236A = new CopyOnWriteArrayList<>();
        }
        boolean zContains = this.f28264y.contains(String.valueOf(uid));
        boolean zContains2 = this.f28236A.contains(String.valueOf(uid));
        if (!zContains && !zContains2) {
            this.f28264y.add(String.valueOf(uid));
            C6335d.m22919d().m23008u().mo22909i(f28219F, "addToWaitLoadDB = " + uid);
        }
        m32633C0();
    }

    /* renamed from: W1 */
    public void m32670W1() {
        EventBus.getDefault().unregister(this);
    }

    /* renamed from: X1 */
    public final void m32673X1(C8648x remove) {
        C6335d.m22919d().m23008u().mo22909i(f28219F, remove.f28293a + " IMAGE = sendMessage = " + remove.f28296d.localTime());
        m32710y1(remove.f28296d, null, remove.f28295c, new C8638n(remove));
    }

    /* renamed from: Y0 */
    public void m32675Y0(long lastMsgTime, Observer<DataChatRecord> observer) {
        ((InterfaceC41629a) C32535s.m132430b().m135176k(new C8647w()).m135168c("https://im.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168558U(this.f28241b.conversationId(), lastMsgTime, 20).observe((FragmentActivity) this.f28247h, new C8646v(observer));
    }

    /* renamed from: Z0 */
    public void m32678Z0() {
        String msgId;
        EMMessage eMMessageM32706w0 = m32706w0();
        if (eMMessageM32706w0 == null) {
            msgId = "";
        } else {
            try {
                msgId = eMMessageM32706w0.getMsgId();
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22909i(f28219F, "loadMoreInThread e = " + e11);
                return;
            }
        }
        if (this.f28263x) {
            msgId = null;
        }
        List<EMMessage> listLoadMoreMsgFromDB = this.f28241b.loadMoreMsgFromDB(msgId, 20);
        C6335d.m22919d().m23008u().mo22909i(f28219F, this.f28263x + " = loadMoreInThread = " + this.f28241b.conversationId() + ";emMessage loadID = " + msgId + " ; size = " + listLoadMoreMsgFromDB.size());
        this.f28263x = false;
    }

    /* renamed from: a0 */
    public boolean m32680a0(boolean refreshToLast) {
        if (!EMClient.getInstance().isLoggedInBefore()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f28255p > 30000) {
                C8717g0.m33312u0(this.f36805a).m33364r1(new C8642r(refreshToLast));
                this.f28255p = jCurrentTimeMillis;
                return false;
            }
            return false;
        }
        return true;
    }

    /* renamed from: a1 */
    public void m32681a1() {
        C6335d.m22919d().m23008u().mo22909i(f28219F, "loadMoreRefresh...");
        m32700n1(new RunnableC8645u());
    }

    /* renamed from: f1 */
    public final DataChatRecord m32690f1(String value) throws IOException {
        if (TextUtils.isEmpty(value)) {
            return null;
        }
        DataChatRecord dataChatRecord = new DataChatRecord();
        C3031a c3031a = new C3031a(new StringReader(value));
        c3031a.mo4721h();
        while (c3031a.mo4723i0()) {
            String strMo4734s0 = c3031a.mo4734s0();
            if (TextUtils.equals(strMo4734s0, "result")) {
                dataChatRecord.setResult(c3031a.mo4732q0());
            } else if (TextUtils.equals(strMo4734s0, "msg")) {
                dataChatRecord.setMsg(c3031a.mo4739w0());
            } else if (TextUtils.equals(strMo4734s0, "errorMsg")) {
                dataChatRecord.setErrorMsg(c3031a.mo4739w0());
            } else if (TextUtils.equals(strMo4734s0, "data")) {
                c3031a.mo4721h();
                while (c3031a.mo4723i0()) {
                    if (TextUtils.equals(c3031a.mo4734s0(), "list")) {
                        DataChatRecord dataChatRecord2 = (DataChatRecord) C41243d.m166798a().m107927j(c3031a, DataChatRecord.class);
                        if (dataChatRecord2 != null) {
                            dataChatRecord.setLastTime(dataChatRecord2.getLastTime());
                            dataChatRecord.setList(dataChatRecord2.getList());
                        }
                    } else {
                        c3031a.mo4717I0();
                    }
                }
                c3031a.mo4737v();
            } else {
                c3031a.mo4717I0();
            }
        }
        c3031a.mo4737v();
        return dataChatRecord;
    }

    /* renamed from: l0 */
    public final File m32695l0(String url) {
        if (TextUtils.isEmpty(url)) {
            return null;
        }
        String strM4697f = C3030c.m4697f(url);
        File file = new File(strM4697f);
        if (!file.isFile()) {
            try {
                m32697m0(url, strM4697f);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (!file.isFile()) {
                return null;
            }
        }
        return file;
    }

    /* renamed from: m1 */
    public void m32698m1(EMConversation conversation, EMGroup emGroup, EMMessage msg, String robotPuid, String robotTuid, String question, String contentStr) {
        String groupId;
        CustomerServiceInfo customerServiceInfoM33227B0 = C8717g0.m33227B0(emGroup, robotPuid);
        if (customerServiceInfoM33227B0 != null && !TextUtils.isEmpty(customerServiceInfoM33227B0.getRobotId()) && !TextUtils.equals(customerServiceInfoM33227B0.getRobotId(), "null")) {
            m32647L0();
            C8782t0.m34083d().m34090j(conversation, msg, customerServiceInfoM33227B0.getRobotId(), robotPuid, robotTuid, question);
        } else {
            if (emGroup == null) {
                groupId = "";
            } else {
                groupId = emGroup.getGroupId();
            }
            C8782t0.m34083d().m34091k(contentStr, robotPuid, groupId);
        }
    }

    /* renamed from: n1 */
    public final void m32700n1(final Runnable runnable) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            runnable.run();
        } else {
            C40496a.m164887c().m31224b(new C8634j(runnable), f28227N).execute();
        }
    }

    /* renamed from: p1 */
    public final void m32702p1(String to2, JSONArray array) {
        if (!TextUtils.isEmpty(to2) && array != null) {
            C6335d.m22919d().m23008u().mo22909i(f28219F, to2 + " = sendCMDCheckMessageRead = " + array);
            EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
            eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28122q));
            eMMessageCreateSendMessage.setTo(to2);
            eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
            eMMessageCreateSendMessage.setAttribute("list", array);
            EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
        }
    }

    /* renamed from: y0 */
    public final EMMessage m32709y0(File file, String toChatUsername) {
        if (!file.exists()) {
            return null;
        }
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.IMAGE);
        eMMessageCreateSendMessage.setTo(toChatUsername);
        eMMessageCreateSendMessage.addBody(new EMImageMessageBody(file));
        eMMessageCreateSendMessage.setStatus(EMMessage.Status.INPROGRESS);
        if (this.f28241b.isGroup()) {
            eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
        }
        return eMMessageCreateSendMessage;
    }

    /* renamed from: z0 */
    public final TopicImage m32711z0(EMMessage message) {
        if (message.getType() != EMMessage.Type.IMAGE) {
            return null;
        }
        EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) message.getBody();
        String localUrl = eMImageMessageBody.getLocalUrl();
        TopicImage topicImage = new TopicImage();
        if (!TextUtils.isEmpty(localUrl) && new File(localUrl).exists()) {
            topicImage.setLocalPath(localUrl);
        }
        topicImage.setImgUrl(eMImageMessageBody.getRemoteUrl());
        PreviewConfig previewConfig = new PreviewConfig();
        previewConfig.setEdit(1);
        previewConfig.setShowOpt(1);
        previewConfig.setJustShowOriginImg(0);
        topicImage.setConfig(previewConfig);
        String strThumbnailLocalPath = eMImageMessageBody.thumbnailLocalPath();
        if (!TextUtils.isEmpty(strThumbnailLocalPath)) {
            if (new File(strThumbnailLocalPath).exists()) {
                topicImage.setLitimg(strThumbnailLocalPath);
                return topicImage;
            }
            topicImage.setLitimg(eMImageMessageBody.getThumbnailUrl());
            return topicImage;
        }
        topicImage.setLitimg(eMImageMessageBody.getThumbnailUrl());
        return topicImage;
    }
}
