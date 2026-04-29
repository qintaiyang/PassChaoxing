package com.chaoxing.mobile.live;

import ae.C0133a;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.manager.C8695c;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24198n;
import com.chaoxing.study.contacts.manager.C24197p;
import com.fanzhou.task.C26058b;
import com.ndk.cxim.CXIMException;
import com.ndk.cxim.CXIMMessage;
import com.ndk.cxim.messageBody.CXIMMessageBody;
import com.ndk.cxim.messageBody.CXIMTextMessageBody;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import j70.InterfaceC35084a;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import k70.C35284c;
import master.flame.danmaku.danmaku.loader.IllegalDataException;
import o70.AbstractC38110a;
import o70.InterfaceC38111b;
import p693js.C35189c;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveDanmakuService extends Service {

    /* renamed from: c */
    public static final int f58736c = 100;

    /* renamed from: a */
    public final ExecutorService f58737a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    public BinderC16461a f58738b = new BinderC16461a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveDanmakuService$a */
    public class BinderC16461a extends Binder {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.live.LiveDanmakuService$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ LiveParams val$liveParams;
            final /* synthetic */ AbstractC38110a val$parser;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.live.LiveDanmakuService$a$a$a, reason: collision with other inner class name */
            public class C42106a extends C26058b {

                /* renamed from: a */
                public final /* synthetic */ Map f58740a;

                /* renamed from: b */
                public final /* synthetic */ List f58741b;

                /* renamed from: c */
                public final /* synthetic */ ArrayList f58742c;

                public C42106a(final Map val$personInfoMap, final List val$danmakuModelList, final ArrayList val$messageList) {
                    this.f58740a = val$personInfoMap;
                    this.f58741b = val$danmakuModelList;
                    this.f58742c = val$messageList;
                }

                @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
                public void onPostExecute(Object obj) {
                    super.onPostExecute(obj);
                    List<ContactPersonInfo> list = (List) obj;
                    if (list != null && !list.isEmpty()) {
                        for (ContactPersonInfo contactPersonInfo : list) {
                            this.f58740a.put(contactPersonInfo.getUid(), contactPersonInfo);
                        }
                    }
                    BinderC16461a.this.m63765c(this.f58741b, this.f58742c, this.f58740a);
                    a aVar = a.this;
                    BinderC16461a.this.m63767e(aVar.val$parser, this.f58741b);
                }
            }

            public a(final LiveParams val$liveParams, final AbstractC38110a val$parser) {
                this.val$liveParams = val$liveParams;
                this.val$parser = val$parser;
            }

            @Override // java.lang.Runnable
            public void run() {
                String messageId;
                int size;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (LiveDanmakuService.this.f58737a.isShutdown()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                String str = "0";
                while (!LiveDanmakuService.this.f58737a.isShutdown()) {
                    ArrayList<CXIMMessage> arrayListLoadNumbersChatroomOfMessagesAfterMessageId = C8695c.m32979h(LiveDanmakuService.this.getApplicationContext()).m32984f().LoadNumbersChatroomOfMessagesAfterMessageId(this.val$liveParams.getChatRoomId() + "", 100, str);
                    if (LiveDanmakuService.this.f58737a.isShutdown()) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (arrayListLoadNumbersChatroomOfMessagesAfterMessageId != null && arrayListLoadNumbersChatroomOfMessagesAfterMessageId.size() > 0) {
                        size = arrayListLoadNumbersChatroomOfMessagesAfterMessageId.size();
                        messageId = arrayListLoadNumbersChatroomOfMessagesAfterMessageId.get(size - 1).getMessageId();
                        arrayList.addAll(arrayListLoadNumbersChatroomOfMessagesAfterMessageId);
                    } else {
                        messageId = str;
                        size = 0;
                    }
                    if (size == 0) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (LiveDanmakuService.this.f58737a.isShutdown()) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (size != 100) {
                        if (arrayList.size() == 0) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        if (LiveDanmakuService.this.f58737a.isShutdown()) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        HashMap map = new HashMap();
                        HashSet<String> hashSet = new HashSet();
                        try {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                CXIMMessage cXIMMessage = (CXIMMessage) it.next();
                                String stringAttribute = cXIMMessage.getStringAttribute(C41199a.f149530c);
                                if (TextUtils.isEmpty(stringAttribute)) {
                                    hashSet.add(cXIMMessage.getSendUid());
                                } else {
                                    ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                                    contactPersonInfo.setName(stringAttribute);
                                    map.put(cXIMMessage.getSendUid(), contactPersonInfo);
                                }
                            }
                        } catch (CXIMException e11) {
                            e11.printStackTrace();
                        }
                        HashSet hashSet2 = new HashSet();
                        C35189c c35189cM139842N = C35189c.m139842N(LiveDanmakuService.this.getApplicationContext());
                        for (String str2 : hashSet) {
                            ContactPersonInfo contactPersonInfoM139874Q = c35189cM139842N.m139874Q(str2);
                            if (contactPersonInfoM139874Q != null) {
                                map.put(str2, contactPersonInfoM139874Q);
                            } else {
                                hashSet2.add(str2);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        if (hashSet2.isEmpty()) {
                            BinderC16461a.this.m63765c(arrayList2, arrayList, map);
                            BinderC16461a.this.m63767e(this.val$parser, arrayList2);
                        } else {
                            C24197p.m98584k(LiveDanmakuService.this.getApplicationContext()).m98591p(InterfaceC24198n.f91157l, hashSet2, new C42106a(map, arrayList2, arrayList));
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    str = messageId;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public BinderC16461a() {
        }

        /* renamed from: d */
        public final long m63766d(CXIMMessage cximMessage) {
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
            return (long) (Float.parseFloat(stringAttribute) * 1000.0f);
        }

        /* renamed from: e */
        public final void m63767e(AbstractC38110a parser, List<DanmakuModel> danmakuModels) {
            String strM642g;
            if (LiveDanmakuService.this.f58737a.isShutdown()) {
                return;
            }
            try {
                strM642g = C0133a.m642g(danmakuModels);
            } catch (Exception e11) {
                e11.printStackTrace();
                strM642g = "";
            }
            if (TextUtils.isEmpty(strM642g) || LiveDanmakuService.this.f58737a.isShutdown()) {
                return;
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new ByteArrayInputStream(strM642g.getBytes()));
            if (LiveDanmakuService.this.f58737a.isShutdown()) {
                return;
            }
            InterfaceC35084a interfaceC35084aM140435a = C35284c.m140435a(C35284c.f133267b);
            try {
                interfaceC35084aM140435a.mo139149a(bufferedInputStream);
            } catch (IllegalDataException e12) {
                e12.printStackTrace();
            }
            InterfaceC38111b<?> dataSource = interfaceC35084aM140435a.getDataSource();
            if (LiveDanmakuService.this.f58737a.isShutdown()) {
                return;
            }
            parser.m156863e(dataSource);
        }

        /* renamed from: f */
        public void m63768f(AbstractC38110a parser, final LiveParams liveParams) {
            LiveDanmakuService.this.f58737a.execute(new a(liveParams, parser));
        }

        /* renamed from: c */
        public final void m63765c(List<DanmakuModel> danmakuModelList, List<CXIMMessage> messages, Map<String, ContactPersonInfo> personInfoMap) {
            ContactPersonInfo contactPersonInfo;
            for (CXIMMessage cXIMMessage : messages) {
                CXIMMessageBody[] messageBodys = cXIMMessage.getMessageBodys();
                String sendUid = cXIMMessage.getSendUid();
                if (personInfoMap.containsKey(sendUid) && (contactPersonInfo = personInfoMap.get(sendUid)) != null) {
                    sendUid = contactPersonInfo.getName();
                }
                if (messageBodys != null && messageBodys.length > 0) {
                    String str = sendUid + "：" + ((CXIMTextMessageBody) messageBodys[0]).getTextContent();
                    long jM63766d = m63766d(cXIMMessage);
                    DanmakuModel danmakuModel = new DanmakuModel();
                    danmakuModel.setTime(jM63766d);
                    danmakuModel.setMessage(str);
                    danmakuModel.setMessageId(cXIMMessage.getMessageId());
                    danmakuModel.setSendUid(cXIMMessage.getSendUid());
                    danmakuModelList.add(danmakuModel);
                }
            }
        }
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return this.f58738b;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        this.f58737a.shutdown();
        return super.onUnbind(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return super.onStartCommand(intent, flags, startId);
    }
}
