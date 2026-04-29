package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.C6759c;
import com.chaoxing.record.C23912c;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMImageMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMVoiceMessageBody;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.widget.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10209f {

    /* renamed from: c */
    public static final String f34501c = "ChatMessageFileDownloadManager";

    /* renamed from: d */
    public static C10209f f34502d;

    /* renamed from: a */
    public Map<String, String> f34503a = Collections.synchronizedMap(new HashMap());

    /* renamed from: b */
    public Map<String, String> f34504b = Collections.synchronizedMap(new HashMap());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.f$a */
    public class a implements InterfaceC40499d<Void> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f34505a;

        public a(final EMMessage val$message) {
            this.f34505a = val$message;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C10209f.this.f34503a.remove(this.f34505a.getMsgId());
            C6335d.m22919d().m23008u().mo22935D("onError =" + tr2);
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.f$b */
    public class b implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f34507a;

        public b(final EMMessage val$message) {
            this.f34507a = val$message;
        }

        /* renamed from: a */
        public Void m39002a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().m23008u().mo22909i(C10209f.f34501c, "handlerDownload doInBackground = " + this.f34507a.getMsgId());
            C10209f.m38994b(this.f34507a);
            this.f34507a.setStatus(EMMessage.Status.SUCCESS);
            EMClient.getInstance().chatManager().updateMessage(this.f34507a);
            C6335d.m22919d().m23008u().mo22909i(C10209f.f34501c, "handlerDownload size = " + C10209f.this.f34503a.size());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM39002a = m39002a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM39002a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a A[Catch: all -> 0x0038, TRY_LEAVE, TryCatch #0 {all -> 0x0038, blocks: (B:4:0x0003, B:7:0x000d, B:9:0x0019, B:11:0x0028, B:13:0x002e, B:16:0x003a, B:20:0x004e), top: B:27:0x0003 }] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void m38998f(EMMessage message) {
        if (message != null) {
            try {
                if (message.getBody() instanceof EMImageMessageBody) {
                    EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) message.getBody();
                    if (eMImageMessageBody.thumbnailLocalPath() != null) {
                        File file = new File(eMImageMessageBody.thumbnailLocalPath());
                        if (file.exists() && file.isFile()) {
                            this.f34504b.remove(message.getMsgId());
                        } else {
                            if (!C26117w.m106867s(this.f34504b.get(message.getMsgId()))) {
                                return;
                            }
                            this.f34504b.put(message.getMsgId(), message.getMsgId());
                            C6335d.m22919d().m23008u().mo22909i(f34501c, "downloadThumbnail doInBackground = " + message.getMsgId() + " size = " + this.f34504b.size());
                            m38997c(message);
                        }
                    }
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006e A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0070 A[Catch: all -> 0x0049, TRY_ENTER, TryCatch #0 {all -> 0x0049, blocks: (B:4:0x0003, B:7:0x000d, B:11:0x0025, B:13:0x0033, B:15:0x0042, B:30:0x00a4, B:25:0x005c, B:29:0x0070, B:20:0x004b, B:23:0x0054), top: B:37:0x0003 }] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void m38999g(EMMessage message) {
        if (message != null) {
            try {
                if (message.getBody() instanceof EMVoiceMessageBody) {
                    if (C26117w.m106852d(message.getFrom(), AccountManager.m97946E().m97969F().getUid())) {
                        return;
                    }
                    EMVoiceMessageBody eMVoiceMessageBody = (EMVoiceMessageBody) message.getBody();
                    if (message.status() == EMMessage.Status.SUCCESS) {
                        File file = new File(eMVoiceMessageBody.getLocalUrl());
                        if (file.exists() && file.isFile()) {
                            this.f34503a.remove(message.getMsgId());
                        }
                        if (C26117w.m106867s(this.f34503a.get(message.getMsgId()))) {
                            return;
                        }
                        this.f34503a.put(message.getMsgId(), message.getMsgId());
                        C6335d.m22919d().m23008u().mo22909i(f34501c, " handlerVoiceDownload...");
                        C40496a.m164887c().mo31222a(new b(message)).mo31205b(new a(message));
                    } else if (message.status() == EMMessage.Status.INPROGRESS || message.status() != EMMessage.Status.FAIL) {
                        this.f34503a.remove(message.getMsgId());
                    } else if (C26117w.m106867s(this.f34503a.get(message.getMsgId()))) {
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: b */
    public static void m38994b(EMMessage message) {
        if (message == null || !(message.getBody() instanceof EMVoiceMessageBody)) {
            return;
        }
        EMVoiceMessageBody eMVoiceMessageBody = (EMVoiceMessageBody) message.getBody();
        eMVoiceMessageBody.setFileName(m38996e(eMVoiceMessageBody.getRemoteUrl()));
        EMClient.getInstance().chatManager().downloadAttachment(message);
    }

    /* renamed from: d */
    public static synchronized C10209f m38995d() {
        try {
            if (f34502d == null) {
                f34502d = new C10209f(C6759c.m24570a());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f34502d;
    }

    /* renamed from: e */
    public static String m38996e(String filePath) {
        if (filePath == null) {
            return "audio_" + System.currentTimeMillis() + C23912c.f89897h;
        }
        return filePath.substring(filePath.lastIndexOf(47) + 1) + C23912c.f89897h;
    }

    /* renamed from: c */
    public final void m38997c(EMMessage message) {
        if (message == null || !(message.getBody() instanceof EMImageMessageBody)) {
            return;
        }
        EMClient.getInstance().chatManager().downloadThumbnail(message);
    }

    /* renamed from: h */
    public void m39000h(String key) {
        if (key == null) {
            return;
        }
        this.f34504b.remove(key);
    }

    public C10209f(Context context) {
    }
}
