package com.chaoxing.aicore.request.agent.ppt;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.chaoxing.aicommon.async.AiCallData;
import com.chaoxing.aicommon.utils.C5668m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.request.agent.bean.AgentResponse;
import com.chaoxing.aicore.request.agent.bean.PPTSaveResult;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.ResponseBody;
import p735l6.C37335c;
import p776n4.C37868a;
import p776n4.InterfaceC37869b;
import p776n4.InterfaceC37870c;
import p776n4.InterfaceC37871d;
import p802o5.C38095b;
import p802o5.C38098e;
import p978u5.C40457p;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.agent.ppt.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5900c {

    /* renamed from: a */
    public static final String f17279a = "ppt_create";

    /* renamed from: b */
    public static final Map<String, C40457p> f17280b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final Map<String, InterfaceC37869b<?>> f17281c = new ConcurrentHashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.ppt.c$a */
    public class a implements InterfaceC37871d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ C40457p f17282a;

        public a(final C40457p val$message) {
            this.f17282a = val$message;
        }

        @Override // p776n4.InterfaceC37871d
        /* renamed from: a */
        public void mo3996a(AiCallData<Boolean> data) {
            C5900c.f17280b.remove(this.f17282a.m164478j());
            C5900c.f17281c.remove(this.f17282a.m164478j());
            if (data.isSuccess() && data.getData() == Boolean.TRUE) {
                C5901d.m19918g().m19920d(this.f17282a.m164509A0().getId(), this.f17282a);
            } else {
                C5900c.m19907n(this.f17282a);
            }
        }

        @Override // p776n4.InterfaceC37871d
        public void onCancel() {
            C5900c.f17280b.remove(this.f17282a.m164478j());
            C5900c.f17281c.remove(this.f17282a.m164478j());
            C5900c.m19907n(this.f17282a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.ppt.c$b */
    public class b implements InterfaceC37871d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ C40457p f17283a;

        public b(final C40457p val$message) {
            this.f17283a = val$message;
        }

        @Override // p776n4.InterfaceC37871d
        /* renamed from: a */
        public void mo3996a(AiCallData<Boolean> data) {
            C5900c.f17280b.remove(this.f17283a.m164478j());
            C5900c.f17281c.remove(this.f17283a.m164478j());
            if (data.isSuccess() && data.getData() == Boolean.TRUE) {
                C5901d.m19918g().m19920d(this.f17283a.m164509A0().getId(), this.f17283a);
            } else {
                C5900c.m19907n(this.f17283a);
            }
        }

        @Override // p776n4.InterfaceC37871d
        public void onCancel() {
            C5900c.f17280b.remove(this.f17283a.m164478j());
            C5900c.f17281c.remove(this.f17283a.m164478j());
            C5900c.m19907n(this.f17283a);
        }
    }

    /* renamed from: e */
    public static void m19898e() {
        Map<String, InterfaceC37869b<?>> map = f17281c;
        if (map.isEmpty()) {
            return;
        }
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            InterfaceC37869b<?> interfaceC37869bRemove = f17281c.remove(it.next());
            if (interfaceC37869bRemove != null) {
                interfaceC37869bRemove.cancel();
            }
        }
    }

    @SuppressLint({"SimpleDateFormat"})
    /* renamed from: i */
    public static String m19902i(long time) {
        return new SimpleDateFormat("yyyyMMdd").format(Long.valueOf(time));
    }

    /* renamed from: k */
    public static C40457p m19904k(String msgId) {
        return f17280b.get(msgId);
    }

    /* renamed from: l */
    public static boolean m19905l(long createTime) {
        if (createTime == 0) {
            return true;
        }
        return !TextUtils.equals(m19902i(createTime), m19902i(new Date().getTime()));
    }

    /* renamed from: p */
    public static void m19909p(final C40457p message) {
        f17280b.put(message.m164478j(), message);
        Map<String, InterfaceC37869b<?>> map = f17281c;
        if (map.containsKey(message.m164478j())) {
            return;
        }
        message.m164509A0().setCreateState(0);
        MessageCenter.m19324q().m19329E(message, new MessageSetting(true));
        InterfaceC37869b<?> interfaceC37869bM155840a = C37868a.m155840a(new InterfaceC37870c() { // from class: com.chaoxing.aicore.request.agent.ppt.a
            @Override // p776n4.InterfaceC37870c
            public final Object doInBackground() {
                return Boolean.valueOf(C5900c.m19901h(message));
            }
        });
        interfaceC37869bM155840a.mo155842a(new b(message));
        map.put(message.m164478j(), interfaceC37869bM155840a);
    }

    /* renamed from: r */
    public static void m19911r() {
        f17280b.clear();
        m19898e();
    }

    /* renamed from: s */
    public static void m19912s(final C40457p message) {
        f17280b.put(message.m164478j(), message);
        Map<String, InterfaceC37869b<?>> map = f17281c;
        if (map.containsKey(message.m164478j())) {
            return;
        }
        InterfaceC37869b<?> interfaceC37869bM155840a = C37868a.m155840a(new InterfaceC37870c() { // from class: com.chaoxing.aicore.request.agent.ppt.b
            @Override // p776n4.InterfaceC37870c
            public final Object doInBackground() {
                return Boolean.valueOf(C5900c.m19913t(message));
            }
        });
        interfaceC37869bM155840a.mo155842a(new a(message));
        map.put(message.m164478j(), interfaceC37869bM155840a);
    }

    @NonNull
    /* renamed from: f */
    public static String m19899f(C40457p message) throws NoSuchAlgorithmException {
        String downloadUrl = message.m164509A0().getDownloadUrl();
        if (TextUtils.isEmpty(downloadUrl)) {
            return "";
        }
        String name = message.m164509A0().getName();
        String simpleName = message.m164509A0().getSimpleName();
        if (!TextUtils.isEmpty(simpleName)) {
            name = simpleName;
        } else if (TextUtils.isEmpty(name)) {
            name = C5668m.m18904c(downloadUrl);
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
    public static void m19900g(C40457p pptMessage) throws NoSuchAlgorithmException {
        File fileM19903j = m19903j(pptMessage);
        if (fileM19903j != null && !fileM19903j.exists()) {
            C38095b.m156824e().m156828d(pptMessage.m164509A0().getDownloadUrl(), fileM19903j.getParent(), fileM19903j.getName());
        }
    }

    @WorkerThread
    /* renamed from: h */
    public static boolean m19901h(C40457p message) throws Exception {
        String message2;
        String pptId = message.m164509A0().getPptId();
        C6335d.m22919d().m23008u().mo22905d(f17279a, "export pptId:" + pptId);
        C39533e0<AgentResponse<String>> c39533e0Execute = C37335c.m153598a(pptId).execute();
        if (!c39533e0Execute.m160417g()) {
            m19906m("export failed", c39533e0Execute);
            return false;
        }
        AgentResponse<String> agentResponseM160413a = c39533e0Execute.m160413a();
        if (agentResponseM160413a != null && agentResponseM160413a.getCode() == 1) {
            message.m164509A0().setExportTaskKey(c39533e0Execute.m160413a().getData());
            message.m164509A0().setTaskKeyTime(System.currentTimeMillis());
            MessageCenter.m19324q().m19329E(message, new MessageSetting(false));
            return true;
        }
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("export failed:");
        sb2.append(pptId);
        sb2.append(" ");
        if (agentResponseM160413a != null) {
            message2 = agentResponseM160413a.getMessage();
        } else {
            message2 = "";
        }
        sb2.append(message2);
        abstractC6346oM23008u.mo22905d(f17279a, sb2.toString());
        return false;
    }

    @Nullable
    /* renamed from: j */
    public static File m19903j(C40457p message) throws NoSuchAlgorithmException {
        String downloadUrl = message.m164509A0().getDownloadUrl();
        if (TextUtils.isEmpty(downloadUrl)) {
            return null;
        }
        String strM18904c = C5668m.m18904c(downloadUrl);
        String str = ".ppt";
        if (!downloadUrl.endsWith(".ppt")) {
            str = ".pptx";
        }
        return new File(C38098e.m156849a(C38098e.m156850b(), downloadUrl), strM18904c + str);
    }

    /* renamed from: m */
    public static void m19906m(String msgTag, C39533e0<?> response) {
        try {
            ResponseBody responseBodyM160415e = response.m160415e();
            try {
                C6335d.m22919d().m23008u().mo22905d(f17279a, msgTag + Constants.COLON_SEPARATOR + responseBodyM160415e.string());
                responseBodyM160415e.close();
            } finally {
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: n */
    public static void m19907n(C40457p message) {
        message.m164509A0().setCreateState(2);
        MessageCenter.m19324q().m19329E(message, new MessageSetting());
    }

    /* renamed from: o */
    public static void m19908o(C40457p message) {
        if (TextUtils.isEmpty(message.m164509A0().getPptId())) {
            C6335d.m22919d().m23008u().mo22905d(f17279a, "recreate on save");
            m19912s(message);
        } else {
            if (!TextUtils.isEmpty(message.m164509A0().getExportTaskKey()) && !m19905l(message.m164509A0().getTaskKeyTime())) {
                C6335d.m22919d().m23008u().mo22905d(f17279a, "recreate add task");
                message.m164509A0().setCreateState(0);
                MessageCenter.m19324q().m19329E(message, new MessageSetting(true));
                C5901d.m19918g().m19920d(message.m164478j(), message);
                return;
            }
            C6335d.m22919d().m23008u().mo22905d(f17279a, "recreate on expired");
            m19909p(message);
        }
    }

    /* renamed from: q */
    public static void m19910q(C40457p pptMessage) {
        String id2 = pptMessage.m164509A0().getId();
        if (!C5901d.m19918g().m19921f(id2)) {
            C5901d.m19918g().m19922h(id2, pptMessage);
        }
    }

    @WorkerThread
    /* renamed from: t */
    public static boolean m19913t(C40457p message) throws Exception {
        String message2;
        message.m164509A0().setCreateState(0);
        MessageCenter.m19324q().m19329E(message, new MessageSetting(true));
        String id2 = message.m164509A0().getId();
        String templateId = message.m164509A0().getTemplateId();
        C6335d.m22919d().m23008u().mo22905d(f17279a, "save taskId:" + id2);
        C39533e0<AgentResponse<PPTSaveResult>> c39533e0Execute = C37335c.m153600c(id2, templateId).execute();
        if (!c39533e0Execute.m160417g()) {
            m19906m("save failed", c39533e0Execute);
            return false;
        }
        AgentResponse<PPTSaveResult> agentResponseM160413a = c39533e0Execute.m160413a();
        if (agentResponseM160413a != null && agentResponseM160413a.getCode() == 1) {
            PPTSaveResult data = c39533e0Execute.m160413a().getData();
            message.m164509A0().setPptId(data.getId());
            message.m164509A0().setName(data.getName());
            message.m164509A0().setCoverUrl(data.getCover_url());
            MessageCenter.m19324q().m19329E(message, new MessageSetting(true));
            return m19901h(message);
        }
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("save failed:");
        sb2.append(id2);
        sb2.append(" ");
        if (agentResponseM160413a != null) {
            message2 = agentResponseM160413a.getMessage();
        } else {
            message2 = "";
        }
        sb2.append(message2);
        abstractC6346oM23008u.mo22905d(f17279a, sb2.toString());
        return false;
    }
}
