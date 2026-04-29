package com.chaoxing.mobile.player.danmu;

import ae.C0133a;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.animation.ScaleAnimation;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.chat.manager.C8695c;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.chat.widget.C10256w;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.live.C16605b;
import com.chaoxing.mobile.live.C16612c;
import com.chaoxing.mobile.live.C16617d;
import com.chaoxing.mobile.live.C16636g3;
import com.chaoxing.mobile.live.C16669n1;
import com.chaoxing.mobile.live.DanmakuModel;
import com.chaoxing.mobile.live.voicelive.DanmakuTagModel;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.mobile.player.danmu.model.RoomData;
import com.chaoxing.mobile.player.danmu.view.DialogC20651a;
import com.chaoxing.mobile.player.danmu.view.VideoReportView;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24198n;
import com.chaoxing.study.contacts.manager.C24197p;
import com.chaoxing.videoplayer.danmu.C24974a;
import com.chaoxing.videoplayer.danmu.C24975b;
import com.chaoxing.videoplayer.danmu.DanmuSetting;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.ndk.cxim.CXIMDefines;
import com.ndk.cxim.CXIMException;
import com.ndk.cxim.CXIMMessage;
import com.ndk.cxim.messageBody.CXIMMessageBody;
import com.ndk.cxim.messageBody.CXIMTextMessageBody;
import com.ndk.cxim.room.CXIMChatRoom;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import ie.C33960f;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import j70.InterfaceC35084a;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import k70.C35284c;
import l70.AbstractC37394d;
import l70.InterfaceC37403m;
import o40.C38092b;
import org.json.JSONObject;
import p693js.C35189c;
import p753lz.InterfaceC37575a;
import r40.InterfaceC39432g;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ChatRoomHelper implements LifecycleOwner {

    /* renamed from: w */
    public static final int f75753w = 200;

    /* renamed from: x */
    public static ChatRoomHelper f75754x;

    /* renamed from: b */
    public Context f75756b;

    /* renamed from: c */
    public CXIMChatRoom f75757c;

    /* renamed from: d */
    public C20618w f75758d;

    /* renamed from: e */
    public C20628b f75759e;

    /* renamed from: g */
    public LifecycleRegistry f75761g;

    /* renamed from: h */
    public C20629c f75762h;

    /* renamed from: i */
    public RoomData f75763i;

    /* renamed from: j */
    public DialogC20651a f75764j;

    /* renamed from: l */
    public C24975b f75766l;

    /* renamed from: m */
    public VideoReportView f75767m;

    /* renamed from: n */
    public ScaleAnimation f75768n;

    /* renamed from: v */
    public InterfaceC20619x f75776v;

    /* renamed from: a */
    public final Object f75755a = new Object();

    /* renamed from: f */
    public final C16617d f75760f = new C16617d();

    /* renamed from: k */
    public Handler f75765k = new Handler();

    /* renamed from: o */
    public MutableLiveData<List<DanmakuModel>> f75769o = new MutableLiveData<>();

    /* renamed from: p */
    public boolean f75770p = false;

    /* renamed from: q */
    public boolean f75771q = false;

    /* renamed from: r */
    public boolean f75772r = false;

    /* renamed from: s */
    public boolean f75773s = false;

    /* renamed from: t */
    public InterfaceC37575a f75774t = new C20604i();

    /* renamed from: u */
    public C16617d.c f75775u = new C20605j();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$a */
    public class C20596a implements InterfaceC34336c0<List<CXIMMessage>> {

        /* renamed from: a */
        public final /* synthetic */ Context f75777a;

        /* renamed from: b */
        public final /* synthetic */ String f75778b;

        public C20596a(final Context val$context, final String val$chatRoomId) {
            this.f75777a = val$context;
            this.f75778b = val$chatRoomId;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<List<CXIMMessage>> emitter) throws Exception {
            String messageId;
            int size;
            ArrayList arrayList = new ArrayList();
            String str = "0";
            while (true) {
                ArrayList<CXIMMessage> arrayListLoadNumbersChatroomOfMessagesAfterMessageId = C8695c.m32979h(this.f75777a).m32984f().LoadNumbersChatroomOfMessagesAfterMessageId(this.f75778b, 200, str);
                if (arrayListLoadNumbersChatroomOfMessagesAfterMessageId == null || arrayListLoadNumbersChatroomOfMessagesAfterMessageId.size() <= 0) {
                    messageId = str;
                    size = 0;
                } else {
                    size = arrayListLoadNumbersChatroomOfMessagesAfterMessageId.size();
                    messageId = arrayListLoadNumbersChatroomOfMessagesAfterMessageId.get(size - 1).getMessageId();
                    arrayList.addAll(arrayListLoadNumbersChatroomOfMessagesAfterMessageId);
                }
                C6335d.m22919d().mo22909i("roomHelper", "size:" + size);
                if (size == 0) {
                    emitter.onNext(arrayList);
                    emitter.onComplete();
                    return;
                } else {
                    if (size != 200) {
                        emitter.onNext(arrayList);
                        emitter.onComplete();
                        return;
                    }
                    str = messageId;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$b */
    public class C20597b implements InterfaceC39432g<List<DanmakuModel>> {
        public C20597b() {
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<DanmakuModel> list) throws Exception {
            try {
                ChatRoomHelper.this.f75769o.setValue(list);
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new ByteArrayInputStream(C0133a.m642g(list).getBytes()));
                InterfaceC35084a interfaceC35084aM140435a = C35284c.m140435a(C35284c.f133267b);
                interfaceC35084aM140435a.mo139149a(bufferedInputStream);
                ChatRoomHelper.this.f75759e.m156863e(interfaceC35084aM140435a.getDataSource());
                if (ChatRoomHelper.this.f75776v == null || !ChatRoomHelper.this.m81583S()) {
                    return;
                }
                long jMo80628b = ChatRoomHelper.this.f75776v.mo80628b();
                if (ChatRoomHelper.this.f75776v.mo80632f()) {
                    if (ChatRoomHelper.this.f75766l.m102410h() != null) {
                        ChatRoomHelper.this.f75766l.m102410h().m102388g((int) jMo80628b);
                    }
                    ChatRoomHelper.this.f75766l.m102414l(ChatRoomHelper.this.f75759e);
                    ChatRoomHelper.this.f75766l.m102421s(jMo80628b);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$c */
    public class C20598c implements InterfaceC39440o<List<ContactPersonInfo>, List<DanmakuModel>> {

        /* renamed from: a */
        public final /* synthetic */ List f75781a;

        public C20598c(final List val$messageList) {
            this.f75781a = val$messageList;
        }

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<DanmakuModel> apply(List<ContactPersonInfo> personInfos) throws Exception {
            String sendUid;
            if (personInfos == null || personInfos.isEmpty()) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            for (CXIMMessage cXIMMessage : this.f75781a) {
                Iterator<ContactPersonInfo> it = personInfos.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        sendUid = "";
                        break;
                    }
                    ContactPersonInfo next = it.next();
                    if (C26117w.m106852d(cXIMMessage.getSendUid(), next.getUid())) {
                        sendUid = next.getName();
                        break;
                    }
                }
                if (C26117w.m106865q(sendUid) && !C26117w.m106865q(cXIMMessage.getSendUid())) {
                    sendUid = cXIMMessage.getSendUid();
                }
                CXIMMessageBody[] messageBodys = cXIMMessage.getMessageBodys();
                if (messageBodys != null && messageBodys.length > 0) {
                    String str = sendUid + "：" + ((CXIMTextMessageBody) messageBodys[0]).getTextContent();
                    long jM81543E = ChatRoomHelper.this.m81543E(cXIMMessage);
                    DanmakuModel danmakuModel = new DanmakuModel();
                    danmakuModel.setTime(jM81543E);
                    danmakuModel.setMessage(str);
                    danmakuModel.setMessageId(cXIMMessage.getMessageId());
                    danmakuModel.setSendUid(cXIMMessage.getSendUid());
                    arrayList.add(danmakuModel);
                }
            }
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$d */
    public class C20599d implements InterfaceC34336c0<List<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ List f75783a;

        /* renamed from: b */
        public final /* synthetic */ Context f75784b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$d$a */
        public class a extends C26058b {

            /* renamed from: a */
            public final /* synthetic */ List f75786a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC34334b0 f75787b;

            public a(final List val$personList, final InterfaceC34334b0 val$emitter) {
                this.f75786a = val$personList;
                this.f75787b = val$emitter;
            }

            @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
            public void onPostExecute(Object obj) {
                List list = (List) obj;
                if (list != null && !list.isEmpty()) {
                    this.f75786a.addAll(list);
                }
                this.f75787b.onNext(this.f75786a);
                this.f75787b.onComplete();
            }
        }

        public C20599d(final List val$messageList, final Context val$context) {
            this.f75783a = val$messageList;
            this.f75784b = val$context;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<List<ContactPersonInfo>> emitter) throws Exception {
            List<String> listM81576J = ChatRoomHelper.this.m81576J(this.f75783a);
            ArrayList arrayList = new ArrayList();
            C35189c c35189cM139842N = C35189c.m139842N(this.f75784b);
            ArrayList arrayList2 = new ArrayList();
            for (String str : listM81576J) {
                ContactPersonInfo contactPersonInfoM139874Q = c35189cM139842N.m139874Q(str);
                if (contactPersonInfoM139874Q != null) {
                    arrayList.add(contactPersonInfoM139874Q);
                } else {
                    arrayList2.add(str);
                }
            }
            C24197p.m98584k(this.f75784b).m98591p(InterfaceC24198n.f91162q, arrayList2, new a(arrayList, emitter));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$e */
    public class C20600e implements C24197p.h {

        /* renamed from: a */
        public final /* synthetic */ CXIMMessageBody f75789a;

        /* renamed from: b */
        public final /* synthetic */ Context f75790b;

        /* renamed from: c */
        public final /* synthetic */ CXIMMessage f75791c;

        public C20600e(final CXIMMessageBody val$body, final Context val$context, final CXIMMessage val$cximMessage) {
            this.f75789a = val$body;
            this.f75790b = val$context;
            this.f75791c = val$cximMessage;
        }

        @Override // com.chaoxing.study.contacts.manager.C24197p.h
        /* renamed from: a */
        public void mo40633a() {
            String textContent = ((CXIMTextMessageBody) this.f75789a).getTextContent();
            Spannable spannableM64567d = C16605b.m64568e(textContent) ? C16605b.m64567d(this.f75790b, textContent) : SmileUtils.getSmiledText(this.f75790b, textContent);
            Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(this.f75791c.getSendUid());
            Spannable spannableNewSpannable2 = Spannable.Factory.getInstance().newSpannable("：");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) spannableNewSpannable).append((CharSequence) spannableNewSpannable2).append((CharSequence) spannableM64567d);
            AbstractC37394d abstractC37394dM102407c = ChatRoomHelper.this.f75766l.m102407c(spannableStringBuilder, -1L);
            DanmakuTagModel danmakuTagModel = new DanmakuTagModel();
            danmakuTagModel.setMessageId(this.f75791c.getMessageId());
            danmakuTagModel.setMessage(spannableStringBuilder);
            danmakuTagModel.setSendUid(this.f75791c.getSendUid());
            abstractC37394dM102407c.m153623E(1, danmakuTagModel);
            ChatRoomHelper.this.f75766l.m102406b(abstractC37394dM102407c);
        }

        @Override // com.chaoxing.study.contacts.manager.C24197p.h
        /* renamed from: b */
        public void mo40634b(final ContactPersonInfo personInfo) throws Resources.NotFoundException {
            Spannable smiledText;
            String name = personInfo.getName();
            String textContent = ((CXIMTextMessageBody) this.f75789a).getTextContent();
            if (C16605b.m64568e(textContent)) {
                smiledText = C16605b.m64567d(this.f75790b, textContent);
            } else {
                smiledText = SmileUtils.getSmiledText(this.f75790b, textContent);
            }
            Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(name);
            Spannable spannableNewSpannable2 = Spannable.Factory.getInstance().newSpannable("：");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) spannableNewSpannable).append((CharSequence) spannableNewSpannable2).append((CharSequence) smiledText);
            AbstractC37394d abstractC37394dM102407c = ChatRoomHelper.this.f75766l.m102407c(spannableStringBuilder, -1L);
            DanmakuTagModel danmakuTagModel = new DanmakuTagModel();
            danmakuTagModel.setMessageId(this.f75791c.getMessageId());
            danmakuTagModel.setMessage(spannableStringBuilder);
            danmakuTagModel.setSendUid(this.f75791c.getSendUid());
            abstractC37394dM102407c.m153623E(1, danmakuTagModel);
            ChatRoomHelper.this.f75766l.m102406b(abstractC37394dM102407c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$f */
    public class CallableC20601f implements Callable<Boolean> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ CXIMMessage val$message;

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolCall;
        }

        public CallableC20601f(final Context val$context, final CXIMMessage val$message) {
            this.val$context = val$context;
            this.val$message = val$message;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolValueOf = Boolean.valueOf(C8695c.m32979h(this.val$context).m32983e().sendMessage(this.val$message));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$g */
    public class C20602g implements C16753a.c {

        /* renamed from: a */
        public final /* synthetic */ CharSequence f75793a;

        /* renamed from: b */
        public final /* synthetic */ String f75794b;

        public C20602g(final CharSequence val$content, final String val$time) {
            this.f75793a = val$content;
            this.f75794b = val$time;
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            ChatRoomHelper.this.f75770p = true;
            ChatRoomHelper chatRoomHelper = ChatRoomHelper.this;
            chatRoomHelper.m81597h0(chatRoomHelper.f75756b, this.f75793a, this.f75794b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$h */
    public class CallableC20603h implements Callable<Boolean> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolCall;
        }

        public CallableC20603h(final Context val$context) {
            this.val$context = val$context;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8695c.m32979h(this.val$context.getApplicationContext()).m32989l();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$i */
    public class C20604i implements InterfaceC37575a {
        public C20604i() {
        }

        @Override // p753lz.InterfaceC37575a
        /* renamed from: H5 */
        public void mo63506H5(CXIMMessage message) {
            synchronized (ChatRoomHelper.this.f75755a) {
                if (ChatRoomHelper.this.f75757c != null && message != null && message.getConversationChatter().equals(ChatRoomHelper.this.f75757c.GetChatRoomId())) {
                    try {
                        ChatRoomHelper.this.f75760f.m64603d(message);
                    } catch (InterruptedException e11) {
                        C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
                    }
                }
            }
        }

        @Override // p753lz.InterfaceC37575a
        /* renamed from: L2 */
        public void mo63511L2(CXIMMessage cmdMessage) {
        }

        @Override // p753lz.InterfaceC37575a
        /* renamed from: S3 */
        public void mo63518S3(ArrayList<CXIMMessage> offlineMessages) {
        }

        @Override // p753lz.InterfaceC37575a
        /* renamed from: p2 */
        public void mo63542p2(CXIMMessage message) {
        }

        @Override // p753lz.InterfaceC37575a
        /* renamed from: K5 */
        public void mo63509K5() {
        }

        @Override // p753lz.InterfaceC37575a
        /* renamed from: R7 */
        public void mo63516R7(CXIMMessage message, boolean isSuccess) {
        }

        @Override // p753lz.InterfaceC37575a
        /* renamed from: W2 */
        public void mo63521W2(CXIMMessage message, float progress) {
        }

        @Override // p753lz.InterfaceC37575a
        /* renamed from: Y2 */
        public void mo63524Y2(CXIMMessage message, int state) {
        }

        @Override // p753lz.InterfaceC37575a
        /* renamed from: q5 */
        public void mo63545q5(CXIMMessage message, boolean isSuccess) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$j */
    public class C20605j implements C16617d.c {
        public C20605j() {
        }

        @Override // com.chaoxing.mobile.live.C16617d.c
        /* renamed from: a3 */
        public void mo63527a3(CXIMMessage message) {
            ChatRoomHelper chatRoomHelper = ChatRoomHelper.this;
            chatRoomHelper.m81604w(chatRoomHelper.f75756b, message);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$k */
    public class C20606k implements DialogC20651a.j {

        /* renamed from: a */
        public final /* synthetic */ Context f75798a;

        public C20606k(final Context val$context) {
            this.f75798a = val$context;
        }

        @Override // com.chaoxing.mobile.player.danmu.view.DialogC20651a.j
        /* renamed from: b */
        public void mo81356b() {
            Context context = this.f75798a;
            if (context instanceof Activity) {
                ((Activity) context).finish();
            }
        }

        @Override // com.chaoxing.mobile.player.danmu.view.DialogC20651a.j
        /* renamed from: a */
        public void mo81355a(String message, boolean isBigSmile) {
            long jMo80628b;
            if (!C33960f.m137127c(message)) {
                if (ChatRoomHelper.this.f75776v != null) {
                    jMo80628b = ChatRoomHelper.this.f75776v.mo80628b();
                } else {
                    jMo80628b = 0;
                }
                ChatRoomHelper.this.m81595f0(this.f75798a, jMo80628b, message);
                if (ChatRoomHelper.this.f75776v != null) {
                    ChatRoomHelper.this.f75776v.mo80629c();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$l */
    public class C20607l implements InterfaceC34336c0<Boolean> {
        public C20607l() {
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<Boolean> emitter) throws Exception {
            if (C8695c.m32979h(ChatRoomHelper.this.f75756b).m32987j() && ChatRoomHelper.this.f75757c != null) {
                C8695c.m32979h(ChatRoomHelper.this.f75756b).m32984f().LeaveChatRoom(String.valueOf(ChatRoomHelper.this.f75757c.GetChatRoomDesc()));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$m */
    public class C20608m implements Observer<String> {

        /* renamed from: a */
        public final /* synthetic */ DanmakuTagModel f75801a;

        public C20608m(final DanmakuTagModel val$t) {
            this.f75801a = val$t;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String puid) {
            ChatRoomHelper.this.m81593d0(this.f75801a, puid);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$n */
    public class C20609n extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f75803a;

        public C20609n(final MutableLiveData val$data) {
            this.f75803a = val$data;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            List list = (List) obj;
            if (list == null || list.isEmpty()) {
                this.f75803a.setValue("");
            } else {
                this.f75803a.setValue(((ContactPersonInfo) list.get(0)).getPuid());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$o */
    public class C20610o implements Observer<C32518b<RoomData>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f75805a;

        /* renamed from: b */
        public final /* synthetic */ String f75806b;

        /* renamed from: c */
        public final /* synthetic */ String f75807c;

        public C20610o(final boolean val$isTry, final String val$resId, final String val$objectId) {
            this.f75805a = val$isTry;
            this.f75806b = val$resId;
            this.f75807c = val$objectId;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<RoomData> response) {
            if (response.m132376g()) {
                RoomData roomData = response.f125855c;
                if (roomData != null) {
                    ChatRoomHelper.this.f75763i = roomData;
                }
                if (this.f75805a || ChatRoomHelper.this.m81583S()) {
                    if (roomData != null && roomData.isResult()) {
                        ChatRoomHelper chatRoomHelper = ChatRoomHelper.this;
                        chatRoomHelper.m81606y(chatRoomHelper.f75756b, this.f75806b, this.f75807c);
                        return;
                    } else {
                        if (ChatRoomHelper.this.f75776v != null) {
                            ChatRoomHelper.this.f75776v.mo80627a(false);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (response.m132373d()) {
                if ((this.f75805a || ChatRoomHelper.this.f75772r) && ChatRoomHelper.this.f75776v != null) {
                    ChatRoomHelper.this.f75776v.mo80627a(false);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$p */
    public class C20611p implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f75809a;

        public C20611p(final MutableLiveData val$liveData) {
            this.f75809a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> response) {
            if (response.m132376g()) {
                String str = response.f125855c;
                if (!C33960f.m137127c(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        if (jSONObject.optBoolean("result")) {
                            String strOptString = jSONObject.optJSONObject("data").optString("roomid");
                            if (!C33960f.m137127c(strOptString)) {
                                ChatRoomHelper.this.f75763i = new RoomData();
                                ChatRoomHelper.this.f75763i.setResult(true);
                                ChatRoomHelper.this.f75763i.setRoomid(strOptString);
                                this.f75809a.setValue(strOptString);
                            }
                        } else if (ChatRoomHelper.this.f75776v != null) {
                            ChatRoomHelper.this.f75776v.mo80627a(false);
                        }
                        return;
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        return;
                    }
                }
                if (ChatRoomHelper.this.f75776v != null) {
                    ChatRoomHelper.this.f75776v.mo80627a(false);
                    return;
                }
                return;
            }
            if (response.m132373d() && ChatRoomHelper.this.f75776v != null) {
                ChatRoomHelper.this.f75776v.mo80627a(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$q */
    public class C20612q implements Observer<String> {

        /* renamed from: a */
        public final /* synthetic */ Context f75811a;

        public C20612q(final Context val$context) {
            this.f75811a = val$context;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable String s11) {
            ChatRoomHelper.this.m81580O(this.f75811a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$r */
    public class C20613r implements VideoReportView.InterfaceC20644c {

        /* renamed from: a */
        public final /* synthetic */ AbstractC37394d f75813a;

        public C20613r(final AbstractC37394d val$danmaku) {
            this.f75813a = val$danmaku;
        }

        @Override // com.chaoxing.mobile.player.danmu.view.VideoReportView.InterfaceC20644c
        /* renamed from: a */
        public void mo81358a() {
            ChatRoomHelper.this.m81572C(this.f75813a);
            ChatRoomHelper.this.f75767m.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$s */
    public class C20614s implements C16612c.c {

        /* renamed from: a */
        public final /* synthetic */ Context f75815a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$s$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C20614s c20614s = C20614s.this;
                ChatRoomHelper chatRoomHelper = ChatRoomHelper.this;
                chatRoomHelper.m81584T(c20614s.f75815a, chatRoomHelper.f75763i.getRoomid());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C20614s(final Context val$context) {
            this.f75815a = val$context;
        }

        @Override // com.chaoxing.mobile.live.C16612c.c
        /* renamed from: a */
        public void mo63570a() {
            ChatRoomHelper.this.f75765k.postDelayed(new a(), 300L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$t */
    public class C20615t implements InterfaceC39432g<ResponseResult> {

        /* renamed from: a */
        public final /* synthetic */ Context f75817a;

        /* renamed from: b */
        public final /* synthetic */ String f75818b;

        public C20615t(final Context val$context, final String val$roomId) {
            this.f75817a = val$context;
            this.f75818b = val$roomId;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(ResponseResult result) throws Exception {
            if (result == null || result.getResult() != 1) {
                return;
            }
            CXIMChatRoom cXIMChatRoom = (CXIMChatRoom) result.getData();
            C6335d.m22919d().mo22909i("roomHelper", "chatroom:" + cXIMChatRoom);
            ChatRoomHelper.this.f75757c = cXIMChatRoom;
            if (ChatRoomHelper.this.f75757c != null) {
                ChatRoomHelper.this.m81585V(this.f75817a, this.f75818b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$u */
    public class C20616u implements InterfaceC34336c0<ResponseResult> {

        /* renamed from: a */
        public final /* synthetic */ Context f75820a;

        /* renamed from: b */
        public final /* synthetic */ String f75821b;

        public C20616u(final Context val$context, final String val$roomId) {
            this.f75820a = val$context;
            this.f75821b = val$roomId;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<ResponseResult> interfaceC34334b0) throws Exception {
            boolean zM81582R = ChatRoomHelper.this.m81582R(this.f75820a);
            C6335d.m22919d().mo22909i("roomHelper", "isconnect:" + zM81582R);
            CXIMChatRoom cXIMChatRoomJoinChatRoom = zM81582R ? C8695c.m32979h(this.f75820a).m32984f().JoinChatRoom(this.f75821b) : null;
            ResponseResult responseResult = new ResponseResult();
            responseResult.setResult(zM81582R ? 1 : 0);
            responseResult.setData(cXIMChatRoomJoinChatRoom);
            interfaceC34334b0.onNext(responseResult);
            interfaceC34334b0.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$v */
    public class C20617v implements InterfaceC39432g<List<CXIMMessage>> {

        /* renamed from: a */
        public final /* synthetic */ Context f75823a;

        public C20617v(final Context val$context) {
            this.f75823a = val$context;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<CXIMMessage> messages) throws Exception {
            C6335d.m22919d().mo22909i("roomHelper", "messagesCount:" + messages.size());
            ChatRoomHelper.this.m81586W(this.f75823a, messages);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$w */
    public class C20618w extends BroadcastReceiver {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$w$a */
        public class a implements C16612c.c {
            public a() {
            }

            @Override // com.chaoxing.mobile.live.C16612c.c
            /* renamed from: a */
            public void mo63570a() {
                if (ChatRoomHelper.this.f75757c == null) {
                    ChatRoomHelper chatRoomHelper = ChatRoomHelper.this;
                    chatRoomHelper.m81584T(chatRoomHelper.f75756b, ChatRoomHelper.this.f75763i.getRoomid());
                }
            }
        }

        public C20618w() {
        }

        public /* synthetic */ C20618w(ChatRoomHelper chatRoomHelper, C20606k c20606k) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C6335d.m22919d().mo22909i("onreceive  ***   ", intent.getAction());
            C16612c.m64597d(context, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.ChatRoomHelper$x */
    public interface InterfaceC20619x {
        /* renamed from: a */
        void mo80627a(boolean switchState);

        /* renamed from: b */
        long mo80628b();

        /* renamed from: c */
        void mo80629c();

        /* renamed from: d */
        void mo80630d();

        /* renamed from: e */
        void mo80631e(VideoReportView reportView);

        /* renamed from: f */
        boolean mo80632f();
    }

    /* renamed from: h0 */
    public synchronized void m81597h0(Context context, CharSequence content, String time) {
        if (m81582R(context)) {
            if (this.f75757c == null) {
                return;
            }
            String strM81542D = m81542D(content);
            CXIMMessage cXIMMessage = new CXIMMessage();
            cXIMMessage.setRecvUid(this.f75757c.GetChatRoomId());
            cXIMMessage.setAttribute("BarrageDelay", time);
            cXIMMessage.setConversationType(CXIMDefines.CXIMConversationType.CT_CHATROOM);
            cXIMMessage.setMessageType(CXIMDefines.CXMessagetype.MT_Chat);
            CXIMTextMessageBody cXIMTextMessageBody = new CXIMTextMessageBody();
            cXIMTextMessageBody.setTextContent(strM81542D);
            cXIMMessage.addBody(cXIMTextMessageBody);
            m81604w(context, cXIMMessage);
            m81579N(context, cXIMMessage);
            m81594e0(content, time);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public long m81543E(CXIMMessage cximMessage) {
        String stringAttribute;
        try {
            stringAttribute = cximMessage.getStringAttribute("BarrageDelay");
        } catch (CXIMException e11) {
            C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
            stringAttribute = "";
        }
        if (TextUtils.isEmpty(stringAttribute)) {
            return 0L;
        }
        return (long) (Float.valueOf(stringAttribute).floatValue() * 1000.0f);
    }

    /* renamed from: I */
    public static ChatRoomHelper m81544I(Context context) {
        if (f75754x == null) {
            f75754x = new ChatRoomHelper(context.getApplicationContext());
        }
        return f75754x;
    }

    /* renamed from: M */
    private String m81545M(DanmakuTagModel t11, String puid) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("chatRoomId", this.f75757c.GetChatRoomId());
            JSONObject jSONObject2 = new JSONObject();
            if (t11.getMessage() != null) {
                String[] strArrSplit = t11.getMessage().toString().split("：");
                if (strArrSplit.length == 2) {
                    jSONObject2.put("message", strArrSplit[1]);
                } else {
                    jSONObject2.put("message", t11.getMessage());
                }
            } else {
                jSONObject2.put("message", "");
            }
            jSONObject2.put("messageId", t11.getMessageId());
            jSONObject2.put("sendUid", t11.getSendUid());
            if (!C33960f.m137127c(puid)) {
                jSONObject2.put("sendPuid", puid);
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.putOpt("params", jSONObject);
            jSONObject3.putOpt("message", jSONObject2);
            return jSONObject3.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: Q */
    private void m81546Q() {
        C8695c.m32979h(this.f75756b).m32983e().addDelegate(this.f75774t);
    }

    /* renamed from: U */
    private void m81547U() {
        AbstractC34882z.create(new C20607l()).subscribeOn(C34864b.m138670e()).subscribe();
    }

    /* renamed from: A */
    public void m81570A() {
        DialogC20651a dialogC20651a = this.f75764j;
        if (dialogC20651a == null || !dialogC20651a.isShowing()) {
            return;
        }
        this.f75764j.dismiss();
        InterfaceC20619x interfaceC20619x = this.f75776v;
        if (interfaceC20619x != null) {
            interfaceC20619x.mo80629c();
        }
    }

    /* renamed from: C */
    public final void m81572C(AbstractC37394d d11) {
        if (d11 == null) {
            return;
        }
        Object objM153638j = d11.m153638j(1);
        if (objM153638j instanceof DanmakuTagModel) {
            DanmakuTagModel danmakuTagModel = (DanmakuTagModel) objM153638j;
            if (C33960f.m137127c(danmakuTagModel.getSendUid())) {
                return;
            }
            m81577K(danmakuTagModel.getSendUid()).observe(this, new C20608m(danmakuTagModel));
        }
    }

    /* renamed from: F */
    public LiveData<List<DanmakuModel>> m81573F() {
        return this.f75769o;
    }

    /* renamed from: G */
    public C20628b m81574G() {
        return this.f75759e;
    }

    /* renamed from: J */
    public final List<String> m81576J(List<CXIMMessage> messageList) {
        ArrayList arrayList = new ArrayList();
        if (messageList != null) {
            for (CXIMMessage cXIMMessage : messageList) {
                if (!arrayList.contains(cXIMMessage.getSendUid())) {
                    arrayList.add(cXIMMessage.getSendUid());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: K */
    public final LiveData<String> m81577K(String uid) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(this.f75756b).m139874Q(uid);
        if (contactPersonInfoM139874Q != null) {
            mutableLiveData.setValue(contactPersonInfoM139874Q.getPuid());
            return mutableLiveData;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(uid);
        C24197p.m98584k(this.f75756b).m98591p(InterfaceC24198n.f91163r, arrayList, new C20609n(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: L */
    public VideoReportView m81578L() {
        return this.f75767m;
    }

    /* renamed from: N */
    public final void m81579N(Context context, CXIMMessage message) {
        AbstractC34882z.fromCallable(new CallableC20601f(context, message)).subscribe();
    }

    /* renamed from: O */
    public void m81580O(Context context) {
        if (this.f75773s) {
            return;
        }
        this.f75756b = context;
        m81546Q();
        m81587X(context);
        this.f75760f.m64604e(this.f75775u);
        m81589Z(context);
        this.f75773s = true;
    }

    /* renamed from: P */
    public void m81581P(Context context, C24975b danmuManager, C24974a.a listener) {
        this.f75766l = danmuManager;
        DanmuSetting danmuSetting = new DanmuSetting();
        danmuSetting.m102387f(this.f75759e);
        danmuSetting.m102386e(4);
        danmuSetting.m102388g(-1);
        danmuSetting.m102389h(listener);
        this.f75766l.m102412j(context, danmuSetting);
    }

    /* renamed from: S */
    public boolean m81583S() {
        return this.f75772r;
    }

    /* renamed from: W */
    public final void m81586W(Context context, List<CXIMMessage> messageList) {
        AbstractC34882z.create(new C20599d(messageList, context)).map(new C20598c(messageList)).subscribeOn(C34864b.m138670e()).observeOn(C38092b.m156823c()).subscribe(new C20597b());
    }

    /* renamed from: X */
    public void m81587X(Context context) {
        C16612c.m64597d(context, new C20614s(context));
    }

    /* renamed from: Y */
    public AbstractC34882z<Boolean> m81588Y(Context context) {
        return AbstractC34882z.fromCallable(new CallableC20603h(context));
    }

    /* renamed from: Z */
    public final void m81589Z(Context context) {
        this.f75758d = new C20618w(this, null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("success");
        intentFilter.addAction(C10256w.f34831j);
        LocalBroadcastManager.getInstance(context).registerReceiver(this.f75758d, intentFilter);
        this.f75771q = true;
    }

    /* renamed from: a0 */
    public void m81590a0() {
        this.f75760f.m64606g();
        if (this.f75756b != null) {
            m81591b0();
            m81547U();
            C16612c.m64598e(this.f75756b);
            m81603n0(this.f75756b);
        }
        this.f75761g.markState(Lifecycle.State.DESTROYED);
        C24975b c24975b = this.f75766l;
        if (c24975b != null) {
            c24975b.m102415m();
            this.f75766l = null;
        }
        this.f75773s = false;
        this.f75764j = null;
        this.f75767m = null;
        f75754x = null;
    }

    /* renamed from: b0 */
    public void m81591b0() {
        C8695c.m32979h(this.f75756b).m32983e().removeDelegate(this.f75774t);
    }

    /* renamed from: c0 */
    public void m81592c0(long time) {
        C24975b c24975b = this.f75766l;
        if (c24975b != null) {
            c24975b.m102416n();
            this.f75766l.m102417o(time);
        }
    }

    /* renamed from: d0 */
    public final void m81593d0(DanmakuTagModel t11, String puid) {
        Intent intent = new Intent(this.f75756b, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", "videoBarrage");
        bundle.putString("sourceIdstr", t11.getMessageId());
        String strM81545M = m81545M(t11, puid);
        if (!C33960f.m137127c(strM81545M)) {
            bundle.putString("sourceContent", strM81545M);
        }
        intent.putExtra("args", bundle);
        if (!Activity.class.isInstance(this.f75756b)) {
            intent.addFlags(268435456);
        }
        this.f75756b.startActivity(intent);
    }

    /* renamed from: e0 */
    public final void m81594e0(CharSequence content, String time) {
        DanmakuModel danmakuModel = new DanmakuModel();
        Account accountM97969F = AccountManager.m97946E().m97969F();
        danmakuModel.setMessage(accountM97969F.getName() + "：" + ((Object) content));
        danmakuModel.setSendUid(accountM97969F.getUid());
        danmakuModel.setTime((long) (Double.parseDouble(time) * 1000.0d));
        List<DanmakuModel> value = this.f75769o.getValue();
        value.add(danmakuModel);
        this.f75769o.setValue(value);
    }

    /* renamed from: f0 */
    public void m81595f0(Context context, long time, String message) {
        if (time < 0) {
            time = 0;
        }
        m81596g0(context, message, C16636g3.m64675c(time));
    }

    /* renamed from: g0 */
    public void m81596g0(Context context, CharSequence content, String time) {
        if (this.f75770p) {
            m81597h0(context, content, time);
        } else {
            m81605x(content, time);
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f75761g;
    }

    /* renamed from: i0 */
    public void m81598i0(boolean danmuOpen) {
        this.f75772r = danmuOpen;
    }

    /* renamed from: k0 */
    public void m81600k0(InterfaceC20619x roomCallBack) {
        this.f75776v = roomCallBack;
    }

    /* renamed from: l0 */
    public void m81601l0(long time) {
        this.f75766l.m102420r();
        this.f75766l.m102417o(time);
    }

    /* renamed from: m0 */
    public void m81602m0(Context context) {
        if (this.f75764j == null) {
            DialogC20651a dialogC20651a = new DialogC20651a(context, C25727R.style.myNoteDialogEp);
            this.f75764j = dialogC20651a;
            dialogC20651a.m81708q(new C20606k(context));
        }
        this.f75764j.show();
        InterfaceC20619x interfaceC20619x = this.f75776v;
        if (interfaceC20619x != null) {
            interfaceC20619x.mo80630d();
        }
    }

    /* renamed from: n0 */
    public final void m81603n0(Context context) {
        if (this.f75758d == null || !this.f75771q) {
            return;
        }
        LocalBroadcastManager.getInstance(context).unregisterReceiver(this.f75758d);
        this.f75771q = false;
    }

    /* renamed from: x */
    public final void m81605x(CharSequence content, String time) {
        C16753a.m64942c(this.f75756b, new C20602g(content, time));
    }

    /* renamed from: y */
    public final void m81606y(Context context, String resId, String objectId) {
        if (C33960f.m137127c(this.f75763i.getRoomid())) {
            m81607z(resId, objectId).observe(new C20627a(this), new C20612q(context));
        } else {
            m81580O(context);
        }
    }

    /* renamed from: z */
    public LiveData<String> m81607z(String resid, String objectId) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (C33960f.m137127c(objectId)) {
            return mutableLiveData;
        }
        this.f75762h.m81635a(resid, objectId).observe(new C20627a(this), new C20611p(mutableLiveData));
        return mutableLiveData;
    }

    public ChatRoomHelper(Context context) {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f75761g = lifecycleRegistry;
        lifecycleRegistry.markState(Lifecycle.State.RESUMED);
        this.f75762h = new C20629c();
        this.f75756b = context;
        this.f75759e = new C20628b(context);
    }

    /* renamed from: D */
    private String m81542D(CharSequence text) {
        if (TextUtils.isEmpty(text)) {
            return "";
        }
        String string = text.toString();
        int iLastIndexOf = string.lastIndexOf("[");
        int iLastIndexOf2 = string.lastIndexOf("]");
        if (iLastIndexOf2 > iLastIndexOf || iLastIndexOf2 == iLastIndexOf) {
            return string;
        }
        return string.substring(0, iLastIndexOf);
    }

    /* renamed from: B */
    public final boolean m81571B(InterfaceC37403m danmakus) {
        AbstractC37394d abstractC37394dLast = danmakus.last();
        if (abstractC37394dLast != null) {
            Object objM153638j = abstractC37394dLast.m153638j(1);
            if (!(objM153638j instanceof DanmakuTagModel) || C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), String.valueOf(((DanmakuTagModel) objM153638j).getSendUid()))) {
                return false;
            }
            if (this.f75767m == null) {
                this.f75767m = new VideoReportView(this.f75756b);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(14);
                layoutParams.setMargins(0, (int) (((int) abstractC37394dLast.mo153641m()) + C6514d.m23592a(this.f75756b, 50.0f)), 0, 0);
                this.f75767m.setLayoutParams(layoutParams);
                this.f75767m.setOnReportListener(new C20613r(abstractC37394dLast));
                ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
                this.f75768n = scaleAnimation;
                scaleAnimation.setDuration(500L);
                this.f75767m.setAnimation(this.f75768n);
            }
            this.f75767m.setContent(abstractC37394dLast.f137998c.toString());
            this.f75767m.setVisibility(0);
            this.f75767m.startAnimation(this.f75768n);
            InterfaceC20619x interfaceC20619x = this.f75776v;
            if (interfaceC20619x != null) {
                interfaceC20619x.mo80631e(this.f75767m);
            }
            return true;
        }
        return false;
    }

    /* renamed from: H */
    public void m81575H(String resId, String objectId, boolean isTry) {
        if (C33960f.m137127c(objectId)) {
            return;
        }
        this.f75762h.m81636b(resId, objectId).observe(new C20627a(this), new C20610o(isTry, resId, objectId));
    }

    /* renamed from: R */
    public boolean m81582R(Context context) {
        return C8695c.m32979h(context).m32987j();
    }

    /* renamed from: T */
    public void m81584T(Context context, String roomId) {
        C6335d.m22919d().mo22909i("roomHelper", "joinChatRoom   id" + roomId);
        AbstractC34882z.create(new C20616u(context, roomId)).subscribeOn(C34864b.m138670e()).observeOn(C38092b.m156823c()).subscribe(new C20615t(context, roomId));
    }

    /* renamed from: V */
    public void m81585V(Context context, String chatRoomId) {
        if (C33960f.m137127c(chatRoomId)) {
            return;
        }
        AbstractC34882z.create(new C20596a(context, chatRoomId)).subscribeOn(C34864b.m138670e()).observeOn(C38092b.m156823c()).subscribe(new C20617v(context));
    }

    /* renamed from: j0 */
    public void m81599j0(Context context, String objectId, String resId, boolean switchState) {
        m81598i0(switchState);
        if (switchState) {
            if (this.f75757c != null) {
                this.f75766l.m102420r();
                return;
            }
            RoomData roomData = this.f75763i;
            if (roomData != null && roomData.isResult()) {
                m81606y(context, resId, objectId);
                return;
            } else {
                m81575H(resId, objectId, true);
                return;
            }
        }
        DialogC20651a dialogC20651a = this.f75764j;
        if (dialogC20651a != null && dialogC20651a.isShowing()) {
            this.f75764j.dismiss();
        }
        this.f75766l.m102411i();
    }

    /* renamed from: w */
    public final void m81604w(Context context, CXIMMessage cximMessage) {
        CXIMMessageBody[] messageBodys = cximMessage.getMessageBodys();
        if (messageBodys != null) {
            CXIMMessageBody cXIMMessageBody = messageBodys[0];
            if (cXIMMessageBody instanceof CXIMTextMessageBody) {
                C24197p.m98584k(context).m98588m(InterfaceC24198n.f91161p, cximMessage.getSendUid(), new C20600e(cXIMMessageBody, context, cximMessage));
            }
        }
    }
}
