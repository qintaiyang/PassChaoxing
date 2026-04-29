package com.chaoxing.aicore.request.agent.ppt;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.chaoxing.aicommon.async.AiCallData;
import com.chaoxing.aicommon.utils.C5142m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.request.agent.bean.AgentResponse;
import com.chaoxing.aicore.request.agent.bean.PPTSaveResult;
import com.chaoxing.android.log.o;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.ResponseBody;
import p268l6.C6139c;
import p286n4.C6284a;
import p286n4.InterfaceC6285b;
import p286n4.InterfaceC6286c;
import p286n4.InterfaceC6287d;
import p297o5.C6334b;
import p297o5.C6337e;
import p363u5.C7387p;
import retrofit2.C6807e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.agent.ppt.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5374c {

    /* renamed from: a */
    public static final String f15552a = "ppt_create";

    /* renamed from: b */
    public static final Map<String, C7387p> f15553b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final Map<String, InterfaceC6285b<?>> f15554c = new ConcurrentHashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.ppt.c$a */
    public class a implements InterfaceC6287d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ C7387p f15555a;

        public a(final C7387p val$message) {
            this.f15555a = val$message;
        }

        @Override // p286n4.InterfaceC6287d
        /* renamed from: a */
        public void mo1967a(AiCallData<Boolean> data) {
            C5374c.f15553b.remove(this.f15555a.m24700j());
            C5374c.f15554c.remove(this.f15555a.m24700j());
            if (data.isSuccess() && data.getData() == Boolean.TRUE) {
                C5375d.m16659g().m16661d(this.f15555a.m24731A0().getId(), this.f15555a);
            } else {
                C5374c.m16648n(this.f15555a);
            }
        }

        @Override // p286n4.InterfaceC6287d
        public void onCancel() {
            C5374c.f15553b.remove(this.f15555a.m24700j());
            C5374c.f15554c.remove(this.f15555a.m24700j());
            C5374c.m16648n(this.f15555a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.ppt.c$b */
    public class b implements InterfaceC6287d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ C7387p f15556a;

        public b(final C7387p val$message) {
            this.f15556a = val$message;
        }

        @Override // p286n4.InterfaceC6287d
        /* renamed from: a */
        public void mo1967a(AiCallData<Boolean> data) {
            C5374c.f15553b.remove(this.f15556a.m24700j());
            C5374c.f15554c.remove(this.f15556a.m24700j());
            if (data.isSuccess() && data.getData() == Boolean.TRUE) {
                C5375d.m16659g().m16661d(this.f15556a.m24731A0().getId(), this.f15556a);
            } else {
                C5374c.m16648n(this.f15556a);
            }
        }

        @Override // p286n4.InterfaceC6287d
        public void onCancel() {
            C5374c.f15553b.remove(this.f15556a.m24700j());
            C5374c.f15554c.remove(this.f15556a.m24700j());
            C5374c.m16648n(this.f15556a);
        }
    }

    /* renamed from: e */
    public static void m16639e() {
        Map<String, InterfaceC6285b<?>> map = f15554c;
        if (map.isEmpty()) {
            return;
        }
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            InterfaceC6285b<?> interfaceC6285bRemove = f15554c.remove(it.next());
            if (interfaceC6285bRemove != null) {
                interfaceC6285bRemove.cancel();
            }
        }
    }

    @SuppressLint({"SimpleDateFormat"})
    /* renamed from: i */
    public static String m16643i(long time) {
        return new SimpleDateFormat("yyyyMMdd").format(Long.valueOf(time));
    }

    /* renamed from: k */
    public static C7387p m16645k(String msgId) {
        return f15553b.get(msgId);
    }

    /* renamed from: l */
    public static boolean m16646l(long createTime) {
        if (createTime == 0) {
            return true;
        }
        return !TextUtils.equals(m16643i(createTime), m16643i(new Date().getTime()));
    }

    /* renamed from: p */
    public static void m16650p(final C7387p message) {
        f15553b.put(message.m24700j(), message);
        Map<String, InterfaceC6285b<?>> map = f15554c;
        if (map.containsKey(message.m24700j())) {
            return;
        }
        message.m24731A0().setCreateState(0);
        MessageCenter.m16064q().m16069E(message, new MessageSetting(true));
        InterfaceC6285b<?> interfaceC6285bM20988a = C6284a.m20988a(new InterfaceC6286c() { // from class: com.chaoxing.aicore.request.agent.ppt.a
            @Override // p286n4.InterfaceC6286c
            public final Object doInBackground() {
                return Boolean.valueOf(C5374c.m16642h(message));
            }
        });
        interfaceC6285bM20988a.mo20990a(new b(message));
        map.put(message.m24700j(), interfaceC6285bM20988a);
    }

    /* renamed from: r */
    public static void m16652r() {
        f15553b.clear();
        m16639e();
    }

    /* renamed from: s */
    public static void m16653s(final C7387p message) {
        f15553b.put(message.m24700j(), message);
        Map<String, InterfaceC6285b<?>> map = f15554c;
        if (map.containsKey(message.m24700j())) {
            return;
        }
        InterfaceC6285b<?> interfaceC6285bM20988a = C6284a.m20988a(new InterfaceC6286c() { // from class: com.chaoxing.aicore.request.agent.ppt.b
            @Override // p286n4.InterfaceC6286c
            public final Object doInBackground() {
                return Boolean.valueOf(C5374c.m16654t(message));
            }
        });
        interfaceC6285bM20988a.mo20990a(new a(message));
        map.put(message.m24700j(), interfaceC6285bM20988a);
    }

    @NonNull
    /* renamed from: f */
    public static String m16640f(C7387p message) throws NoSuchAlgorithmException {
        String downloadUrl = message.m24731A0().getDownloadUrl();
        if (TextUtils.isEmpty(downloadUrl)) {
            return "";
        }
        String name = message.m24731A0().getName();
        String simpleName = message.m24731A0().getSimpleName();
        if (!TextUtils.isEmpty(simpleName)) {
            name = simpleName;
        } else if (TextUtils.isEmpty(name)) {
            name = C5142m.m15644c(downloadUrl);
        } else if (name.length() >= 10) {
            name = name.substring(0, 10);
        }
        String str = ".ppt";
        if (!downloadUrl.endsWith(".ppt")) {
            str = ".pptx";
        }
        return name + str;
    }

    /* renamed from: g */
    public static void m16641g(C7387p pptMessage) throws NoSuchAlgorithmException {
        File fileM16644j = m16644j(pptMessage);
        if (fileM16644j != null && !fileM16644j.exists()) {
            C6334b.m21117e().m21121d(pptMessage.m24731A0().getDownloadUrl(), fileM16644j.getParent(), fileM16644j.getName());
        }
    }

    @WorkerThread
    /* renamed from: h */
    public static boolean m16642h(C7387p message) throws Exception {
        String message2;
        String pptId = message.m24731A0().getPptId();
        com.chaoxing.android.log.d.d().u().d(f15552a, "export pptId:" + pptId);
        C6807e0<AgentResponse<String>> c6807e0Execute = C6139c.m20619a(pptId).execute();
        if (!c6807e0Execute.m22286g()) {
            m16647m("export failed", c6807e0Execute);
            return false;
        }
        AgentResponse<String> agentResponseM22282a = c6807e0Execute.m22282a();
        if (agentResponseM22282a != null && agentResponseM22282a.getCode() == 1) {
            message.m24731A0().setExportTaskKey(c6807e0Execute.m22282a().getData());
            message.m24731A0().setTaskKeyTime(System.currentTimeMillis());
            MessageCenter.m16064q().m16069E(message, new MessageSetting(false));
            return true;
        }
        o oVarU = com.chaoxing.android.log.d.d().u();
        StringBuilder sb = new StringBuilder();
        sb.append("export failed:");
        sb.append(pptId);
        sb.append(" ");
        if (agentResponseM22282a != null) {
            message2 = agentResponseM22282a.getMessage();
        } else {
            message2 = "";
        }
        sb.append(message2);
        oVarU.d(f15552a, sb.toString());
        return false;
    }

    @Nullable
    /* renamed from: j */
    public static File m16644j(C7387p message) throws NoSuchAlgorithmException {
        String downloadUrl = message.m24731A0().getDownloadUrl();
        if (TextUtils.isEmpty(downloadUrl)) {
            return null;
        }
        String strM15644c = C5142m.m15644c(downloadUrl);
        String str = ".ppt";
        if (!downloadUrl.endsWith(".ppt")) {
            str = ".pptx";
        }
        return new File(C6337e.m21147a(C6337e.m21148b(), downloadUrl), strM15644c + str);
    }

    /* renamed from: m */
    public static void m16647m(String msgTag, C6807e0<?> response) {
        try {
            ResponseBody responseBodyM22284e = response.m22284e();
            try {
                com.chaoxing.android.log.d.d().u().d(f15552a, msgTag + ":" + responseBodyM22284e.string());
                responseBodyM22284e.close();
            } finally {
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: n */
    public static void m16648n(C7387p message) {
        message.m24731A0().setCreateState(2);
        MessageCenter.m16064q().m16069E(message, new MessageSetting());
    }

    /* renamed from: o */
    public static void m16649o(C7387p message) {
        if (TextUtils.isEmpty(message.m24731A0().getPptId())) {
            com.chaoxing.android.log.d.d().u().d(f15552a, "recreate on save");
            m16653s(message);
        } else {
            if (!TextUtils.isEmpty(message.m24731A0().getExportTaskKey()) && !m16646l(message.m24731A0().getTaskKeyTime())) {
                com.chaoxing.android.log.d.d().u().d(f15552a, "recreate add task");
                message.m24731A0().setCreateState(0);
                MessageCenter.m16064q().m16069E(message, new MessageSetting(true));
                C5375d.m16659g().m16661d(message.m24700j(), message);
                return;
            }
            com.chaoxing.android.log.d.d().u().d(f15552a, "recreate on expired");
            m16650p(message);
        }
    }

    /* renamed from: q */
    public static void m16651q(C7387p pptMessage) {
        String id = pptMessage.m24731A0().getId();
        if (!C5375d.m16659g().m16662f(id)) {
            C5375d.m16659g().m16663h(id, pptMessage);
        }
    }

    @WorkerThread
    /* renamed from: t */
    public static boolean m16654t(C7387p message) throws Exception {
        String message2;
        message.m24731A0().setCreateState(0);
        MessageCenter.m16064q().m16069E(message, new MessageSetting(true));
        String id = message.m24731A0().getId();
        String templateId = message.m24731A0().getTemplateId();
        com.chaoxing.android.log.d.d().u().d(f15552a, "save taskId:" + id);
        C6807e0<AgentResponse<PPTSaveResult>> c6807e0Execute = C6139c.m20621c(id, templateId).execute();
        if (!c6807e0Execute.m22286g()) {
            m16647m("save failed", c6807e0Execute);
            return false;
        }
        AgentResponse<PPTSaveResult> agentResponseM22282a = c6807e0Execute.m22282a();
        if (agentResponseM22282a != null && agentResponseM22282a.getCode() == 1) {
            PPTSaveResult data = c6807e0Execute.m22282a().getData();
            message.m24731A0().setPptId(data.getId());
            message.m24731A0().setName(data.getName());
            message.m24731A0().setCoverUrl(data.getCover_url());
            MessageCenter.m16064q().m16069E(message, new MessageSetting(true));
            return m16642h(message);
        }
        o oVarU = com.chaoxing.android.log.d.d().u();
        StringBuilder sb = new StringBuilder();
        sb.append("save failed:");
        sb.append(id);
        sb.append(" ");
        if (agentResponseM22282a != null) {
            message2 = agentResponseM22282a.getMessage();
        } else {
            message2 = "";
        }
        sb.append(message2);
        oVarU.d(f15552a, sb.toString());
        return false;
    }
}
