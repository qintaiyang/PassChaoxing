package com.chaoxing.mobile.chat.manager;

import ae.C0133a;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import ax.C2815a;
import bf.C2961n;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.chat.bean.MessageFileInfo;
import com.chaoxing.mobile.chat.util.C10006b0;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.InterfaceC26057a;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.hyphenate.chat.EMMessage;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import ne.C37914j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p624he.C33627c;
import p693js.C35189c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.v2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8794v2 extends C10880b {

    /* renamed from: c */
    public static C8794v2 f29412c = null;

    /* renamed from: d */
    public static Executor f29413d = C10881c.m41487g();

    /* renamed from: e */
    public static final int f29414e = 1;

    /* renamed from: b */
    public Handler f29415b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.v2$a */
    public class a implements InterfaceC40498c<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f29416a;

        /* renamed from: b */
        public final /* synthetic */ HashMap f29417b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.v2$a$a, reason: collision with other inner class name */
        public class C42071a extends C2815a<TData<String>> {
            public C42071a() {
            }
        }

        public a(final String val$url, final HashMap val$queries) {
            this.f29416a = val$url;
            this.f29417b = val$queries;
        }

        /* renamed from: a */
        public TData<String> m34203a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData<String> tData = (TData) C0133a.m638c(C33627c.m135960h(this.f29416a, this.f29417b), new C42071a().m2969g());
                if (tData != null) {
                    tData.getResult();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<String> tDataM34203a = m34203a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM34203a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.v2$b */
    public class b implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f29420a;

        public b(final EMMessage val$emMessage) {
            this.f29420a = val$emMessage;
        }

        /* renamed from: a */
        public Void m34204a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C2961n.m4346m(C8794v2.this.f36805a).m4359s(this.f29420a.getMsgId())) {
                C8794v2.this.f29415b.removeMessages(1);
                C8794v2.this.f29415b.sendEmptyMessageDelayed(1, C23470c.f86893b);
            } else {
                MessageFileInfo messageFileInfoM34192l = C8794v2.this.m34192l(this.f29420a);
                if (messageFileInfoM34192l != null) {
                    messageFileInfoM34192l.setStatus(3);
                    C2961n.m4346m(C8794v2.this.f36805a).m4357q(messageFileInfoM34192l);
                    C8794v2.this.f29415b.removeMessages(1);
                    C8794v2.this.f29415b.sendEmptyMessageDelayed(1, C23470c.f86893b);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM34204a = m34204a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM34204a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.v2$c */
    public class c implements InterfaceC40499d<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f29422a;

        public c(final InterfaceC26057a val$listener) {
            this.f29422a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<String> tData) {
            InterfaceC26057a interfaceC26057a = this.f29422a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(tData);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC26057a interfaceC26057a = this.f29422a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.v2$d */
    public class d implements InterfaceC40498c<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f29424a;

        /* renamed from: b */
        public final /* synthetic */ HashMap f29425b;

        /* renamed from: c */
        public final /* synthetic */ String f29426c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.v2$d$a */
        public class a extends C2815a<TData<String>> {
            public a() {
            }
        }

        public d(final String val$url, final HashMap val$queries, final String val$chatid) {
            this.f29424a = val$url;
            this.f29425b = val$queries;
            this.f29426c = val$chatid;
        }

        /* renamed from: a */
        public TData<String> m34206a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData<String> tData = (TData) C0133a.m638c(C33627c.m135960h(this.f29424a, this.f29425b), new a().m2969g());
                if (tData != null && tData.getResult() == 1) {
                    C2961n.m4346m(C8794v2.this.f36805a).m4361u(this.f29426c);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<String> tDataM34206a = m34206a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM34206a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.v2$e */
    public class e extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1) {
                C8794v2.this.m34190j();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.v2$f */
    public class f implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f29429a;

        public f(final EMMessage val$emMessage) {
            this.f29429a = val$emMessage;
        }

        /* renamed from: a */
        public Void m34207a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MessageFileInfo messageFileInfoM34192l = C8794v2.this.m34192l(this.f29429a);
            if (messageFileInfoM34192l != null) {
                C8794v2.this.m34201v(messageFileInfoM34192l);
                C8794v2.this.f29415b.removeMessages(1);
                C8794v2.this.f29415b.sendEmptyMessageDelayed(1, C23470c.f86893b);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM34207a = m34207a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM34207a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.v2$g */
    public class g implements InterfaceC40498c<List<MessageFileInfo>> {
        public g() {
        }

        /* renamed from: a */
        public List<MessageFileInfo> m34208a() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<MessageFileInfo> listM4356n = C2961n.m4346m(C8794v2.this.f36805a).m4356n();
            if (listM4356n != null && !listM4356n.isEmpty()) {
                Iterator it = C8794v2.this.m34197r(listM4356n).iterator();
                while (it.hasNext()) {
                    C8794v2.this.m34193m((n) it.next());
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM4356n;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<MessageFileInfo> doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<MessageFileInfo> listM34208a = m34208a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM34208a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.v2$h */
    public class h implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ n f29432a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.v2$h$a */
        public class a extends C2815a<TData<String>> {
            public a() {
            }
        }

        public h(final n val$messageFileGroup) {
            this.f29432a = val$messageFileGroup;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Void m34209a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData tData = (TData) C0133a.m638c(C33627c.m135960h(this.f29432a.f29453c, this.f29432a.f29454d), new a().m2969g());
                C2961n c2961nM4346m = C2961n.m4346m(C8794v2.this.f36805a);
                if (tData != null) {
                    boolean z11 = true;
                    if (tData.getResult() != 1) {
                        z11 = false;
                    }
                    c2961nM4346m.m4349A(z11, this.f29432a.f29452b);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM34209a = m34209a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM34209a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.v2$i */
    public class i implements InterfaceC40499d<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f29435a;

        public i(final InterfaceC26057a val$listener) {
            this.f29435a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<String> tData) {
            InterfaceC26057a interfaceC26057a = this.f29435a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(tData);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC26057a interfaceC26057a = this.f29435a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.v2$j */
    public class j implements InterfaceC40498c<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f29437a;

        /* renamed from: b */
        public final /* synthetic */ HashMap f29438b;

        /* renamed from: c */
        public final /* synthetic */ String[] f29439c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.v2$j$a */
        public class a extends C2815a<TData<String>> {
            public a() {
            }
        }

        public j(final String val$url, final HashMap val$queries, final String[] val$msgIds) {
            this.f29437a = val$url;
            this.f29438b = val$queries;
            this.f29439c = val$msgIds;
        }

        /* renamed from: a */
        public TData<String> m34211a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData<String> tData = (TData) C0133a.m638c(C33627c.m135960h(this.f29437a, this.f29438b), new a().m2969g());
                if (tData != null && tData.getResult() == 1) {
                    C2961n.m4346m(C8794v2.this.f36805a).m4362v(this.f29439c);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<String> tDataM34211a = m34211a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM34211a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.v2$k */
    public class k implements InterfaceC40499d<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f29442a;

        public k(final InterfaceC26057a val$listener) {
            this.f29442a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<String> tData) {
            InterfaceC26057a interfaceC26057a = this.f29442a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(tData);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC26057a interfaceC26057a = this.f29442a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.v2$l */
    public class l implements InterfaceC40498c<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f29444a;

        /* renamed from: b */
        public final /* synthetic */ HashMap f29445b;

        /* renamed from: c */
        public final /* synthetic */ String[] f29446c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.v2$l$a */
        public class a extends C2815a<TData<String>> {
            public a() {
            }
        }

        public l(final String val$url, final HashMap val$queries, final String[] val$msgIds) {
            this.f29444a = val$url;
            this.f29445b = val$queries;
            this.f29446c = val$msgIds;
        }

        /* renamed from: a */
        public TData<String> m34213a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData<String> tData = (TData) C0133a.m638c(C33627c.m135960h(this.f29444a, this.f29445b), new a().m2969g());
                if (tData != null && tData.getResult() == 1) {
                    C2961n.m4346m(C8794v2.this.f36805a).m4362v(this.f29446c);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<String> tDataM34213a = m34213a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM34213a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.v2$m */
    public class m implements InterfaceC40499d<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f29449a;

        public m(final InterfaceC26057a val$listener) {
            this.f29449a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<String> tData) {
            InterfaceC26057a interfaceC26057a = this.f29449a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(tData);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC26057a interfaceC26057a = this.f29449a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.v2$n */
    public static class n {

        /* renamed from: a */
        public String f29451a;

        /* renamed from: b */
        public List<MessageFileInfo> f29452b;

        /* renamed from: c */
        public String f29453c;

        /* renamed from: d */
        public Map<String, String> f29454d;

        public n() {
            this.f29452b = new ArrayList();
        }

        public /* synthetic */ n(e eVar) {
            this();
        }
    }

    /* renamed from: r */
    public final List<n> m34197r(List<MessageFileInfo> list) {
        n nVar;
        e eVar = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (MessageFileInfo messageFileInfo : list) {
            messageFileInfo.getAttachment();
            messageFileInfo.clearAttachStr();
            String conversationId = messageFileInfo.getConversationId();
            messageFileInfo.setConversationId(null);
            int i11 = 0;
            while (true) {
                if (i11 >= arrayList.size()) {
                    nVar = null;
                    break;
                }
                nVar = (n) arrayList.get(i11);
                if (TextUtils.equals(nVar.f29451a, conversationId)) {
                    break;
                }
                i11++;
            }
            if (nVar == null) {
                nVar = new n(eVar);
                nVar.f29451a = conversationId;
                arrayList.add(nVar);
            }
            nVar.f29452b.add(messageFileInfo);
        }
        return arrayList;
    }

    /* renamed from: s */
    public boolean m34198s(Attachment attachment) {
        if (attachment == null) {
            return false;
        }
        int attachmentType = attachment.getAttachmentType();
        return attachmentType == 18 || attachmentType == 38 || attachmentType == 3 || attachmentType == 2 || attachmentType == 10 || attachmentType == 11 || attachmentType == 41 || attachmentType == 39 || attachmentType == 8 || attachmentType == 1 || attachmentType == 4 || attachmentType == 6 || attachmentType == 37;
    }

    /* renamed from: v */
    public void m34201v(MessageFileInfo messageFileInfo) {
        messageFileInfo.setStatus(1);
        C2961n.m4346m(this.f36805a).m4357q(messageFileInfo);
    }

    /* renamed from: q */
    public static C8794v2 m34189q(Context context) {
        if (f29412c == null) {
            f29412c = new C8794v2(context.getApplicationContext());
        }
        return f29412c;
    }

    /* renamed from: m */
    public void m34193m(n messageFileGroup) throws InterruptedException {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList(messageFileGroup.f29452b);
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            MessageFileInfo messageFileInfo = (MessageFileInfo) arrayList.get(size);
            if (messageFileInfo.getStatus() == 3) {
                arrayList.remove(size);
                HashMap map2 = new HashMap();
                map2.put(RemoteMessageConst.MSGID, messageFileInfo.getMsgId());
                arrayList2.add(map2);
            }
        }
        if (arrayList2.size() > 0) {
            map.put("delete", arrayList2);
        }
        if (arrayList.size() > 0) {
            map.put(LessonOnlineManager.f37117C2, arrayList);
        }
        String strM107913D = C41243d.m166798a().m107913D(map);
        HashMap map3 = new HashMap();
        map3.put("attach_info", strM107913D);
        messageFileGroup.f29453c = C21883s.m86787Mc(messageFileGroup.f29451a);
        messageFileGroup.f29454d = map3;
        m34191k(messageFileGroup);
        C2961n.m4346m(this.f36805a).m4366z(messageFileGroup.f29452b, 2);
    }

    /* renamed from: p */
    public void m34196p(String chatid, InterfaceC26057a listener, String... msgIds) {
        if (msgIds == null || msgIds.length == 0 || TextUtils.isEmpty(chatid)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (String str : msgIds) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(RemoteMessageConst.MSGID, str);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("delete", jSONArray);
            HashMap map = new HashMap();
            map.put("attach_info", jSONObject.toString());
            C40496a.m164887c().m31224b(new l(C21883s.m86787Mc(chatid), map, msgIds), f29413d).mo31205b(new k(listener));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: w */
    public void m34202w(String chatid, int top2, InterfaceC26057a listener, String... msgIds) {
        if (msgIds == null || msgIds.length == 0 || TextUtils.isEmpty(chatid)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (String str : msgIds) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(RemoteMessageConst.MSGID, str);
                jSONObject2.put("top", top2);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("top", jSONArray);
            HashMap map = new HashMap();
            map.put("attach_info", jSONObject.toString());
            C40496a.m164887c().m31224b(new j(C21883s.m86787Mc(chatid), map, msgIds), f29413d).mo31205b(new i(listener));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C8794v2(Context mContext) {
        super(mContext);
        this.f29415b = new e(Looper.getMainLooper());
    }

    /* renamed from: j */
    public void m34190j() {
        C40496a.m164887c().m31224b(new g(), f29413d).execute();
    }

    /* renamed from: k */
    public final void m34191k(n messageFileGroup) {
        C40496a.m164887c().m31224b(new h(messageFileGroup), f29413d).execute();
    }

    /* renamed from: l */
    public MessageFileInfo m34192l(EMMessage emMessage) {
        String msgId = emMessage.getMsgId();
        Attachment attachmentM38168d = C10006b0.m38164f().m38168d(msgId);
        ContactPersonInfo contactPersonInfoM139874Q = null;
        if (attachmentM38168d == null) {
            String stringAttribute = emMessage.getStringAttribute("attachment", null);
            if (TextUtils.isEmpty(stringAttribute) || (attachmentM38168d = C37914j.m156009a(stringAttribute)) == null) {
                return null;
            }
        }
        if (!m34198s(attachmentM38168d)) {
            return null;
        }
        MessageFileInfo messageFileInfo = new MessageFileInfo();
        messageFileInfo.setConversationId(emMessage.getTo());
        messageFileInfo.setAttachment(attachmentM38168d);
        messageFileInfo.setTitle(C8280a.m31747b(attachmentM38168d));
        messageFileInfo.setSend_time(emMessage.getMsgTime());
        String from = emMessage.getFrom();
        messageFileInfo.setTuid(from);
        messageFileInfo.setMsgId(msgId);
        try {
            contactPersonInfoM139874Q = C35189c.m139842N(this.f36805a).m139874Q(from);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (contactPersonInfoM139874Q != null) {
            messageFileInfo.setName(contactPersonInfoM139874Q.getName());
        }
        return messageFileInfo;
    }

    /* renamed from: n */
    public void m34194n(String chatid, InterfaceC26057a listener) {
        if (TextUtils.isEmpty(chatid)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("deleteAll", true);
            HashMap map = new HashMap();
            map.put("attach_info", jSONObject.toString());
            C40496a.m164887c().m31224b(new d(C21883s.m86787Mc(chatid), map, chatid), f29413d).mo31205b(new c(listener));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: o */
    public void m34195o(String chatid, InterfaceC26057a listener) {
        if (TextUtils.isEmpty(chatid)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("deleteAll", true);
            HashMap map = new HashMap();
            map.put("attach_info", jSONObject.toString());
            C40496a.m164887c().m31224b(new a(C21883s.m86787Mc(chatid), map), f29413d).mo31205b(new m(listener));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: t */
    public void m34199t(EMMessage emMessage) {
        C40496a.m164887c().m31224b(new b(emMessage), f29413d).execute();
    }

    /* renamed from: u */
    public void m34200u(EMMessage emMessage) {
        C40496a.m164887c().m31224b(new f(emMessage), f29413d).execute();
    }
}
