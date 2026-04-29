package com.chaoxing.aicore.coze;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.Observer;
import com.chaoxing.aicommon.file.AiUriFile;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.config.preset.AiCoze;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.ImageGalleryMessage;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.C5909i;
import com.chaoxing.aicore.request.C5929s;
import com.chaoxing.aicore.request.agent.ppt.C5900c;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import p006a5.C0092b;
import p006a5.C0096f;
import p1147z6.C41879b;
import p674j5.C35054f;
import p674j5.C35055g;
import p778n6.C37878a;
import p851p5.C38915d;
import p911r6.AbstractC39461b;
import p911r6.InterfaceC39460a;
import p978u5.AbstractC40454m;
import p978u5.C40444c;
import p978u5.C40446e;
import p978u5.C40457p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.coze.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5709k implements InterfaceC39460a {

    /* renamed from: c */
    public static final String f16974c = "from_ai_ppt";

    /* renamed from: d */
    public static final String f16975d = "from_ai_image";

    /* renamed from: e */
    public static final String f16976e = "from_message_share";

    /* renamed from: f */
    public static volatile C5709k f16977f;

    /* renamed from: a */
    public final Map<AiAnalysisFile, a> f16978a = new ConcurrentHashMap();

    /* renamed from: b */
    public final AbstractC39461b f16979b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.k$a */
    public static class a {

        /* renamed from: a */
        public String f16980a;

        /* renamed from: b */
        public String f16981b;

        /* renamed from: c */
        public String f16982c;

        /* renamed from: d */
        public String f16983d;

        /* renamed from: e */
        public AiPlatform f16984e;
    }

    /* renamed from: h */
    public static C5709k m19148h() {
        if (f16977f == null) {
            synchronized (C5709k.class) {
                try {
                    if (f16977f == null) {
                        f16977f = new C5709k();
                    }
                } finally {
                }
            }
        }
        return f16977f;
    }

    /* renamed from: j */
    public static void m19150j(Context context, AbstractC40454m message, String uri, String summery) {
        ImageGalleryMessage imageGalleryMessage;
        AiAgentImage aiAgentImageM19149i;
        if ((message instanceof ImageGalleryMessage) && (aiAgentImageM19149i = m19149i((imageGalleryMessage = (ImageGalleryMessage) message), uri)) != null) {
            if (!TextUtils.isEmpty(summery)) {
                aiAgentImageM19149i.setSimpleName(summery.trim());
                MessageCenter.m19324q().m19329E(imageGalleryMessage, new MessageSetting(false));
            }
            File fileM158871d = C38915d.m158871d(aiAgentImageM19149i.getUrl());
            if (fileM158871d.exists()) {
                C0096f c0096f = new C0096f(imageGalleryMessage.m19446x0().indexOf(aiAgentImageM19149i));
                c0096f.m434g(C0096f.f297g);
                c0096f.m436i(C38915d.m158870c(context, fileM158871d));
                c0096f.m433f(true);
                if (!TextUtils.isEmpty(summery)) {
                    c0096f.m435h(C38915d.m158869b(aiAgentImageM19149i.getUrl(), summery));
                }
                C41879b.m169325b().mo91614F(context, message, Uri.fromFile(fileM158871d), c0096f);
            }
        }
    }

    /* renamed from: k */
    public static void m19151k(Context context, AbstractC40454m message, String summery) {
        if (message instanceof C40457p) {
            C40457p c40457p = (C40457p) message;
            if (!TextUtils.isEmpty(summery)) {
                c40457p.m164509A0().setSimpleName(summery.trim());
                MessageCenter.m19324q().m19329E(c40457p, new MessageSetting(false));
            }
            File fileM19903j = C5900c.m19903j(c40457p);
            if (fileM19903j == null || !fileM19903j.exists()) {
                return;
            }
            String strM19899f = C5900c.m19899f(c40457p);
            C0096f c0096f = new C0096f(0);
            c0096f.m434g(C0096f.f296f);
            c0096f.m435h(strM19899f);
            C41879b.m169325b().mo91614F(context, c40457p, Uri.fromFile(fileM19903j), c0096f);
        }
    }

    @Override // p911r6.InterfaceC39460a
    /* renamed from: a */
    public void mo19142a(AiAnalysisFile analysisFile, String msg) {
        a aVarRemove = this.f16978a.remove(analysisFile);
        if (aVarRemove != null) {
            C37878a.m155867a0(aVarRemove.f16981b, aVarRemove.f16982c, aVarRemove.f16983d, "", aVarRemove.f16984e);
        }
    }

    @Override // p911r6.InterfaceC39460a
    /* renamed from: b */
    public void mo19143b(AiAnalysisFile analysisFile) {
        a aVarRemove = this.f16978a.remove(analysisFile);
        if (aVarRemove == null) {
            return;
        }
        C40444c c40444cM19397q = C5807m.m19397q(analysisFile.m18930d());
        c40444cM19397q.m164389A0("");
        c40444cM19397q.m164458Y(aVarRemove.f16980a);
        AiCoze aiCoze = AiCoze.summery_extraction;
        c40444cM19397q.m164471f0(aiCoze.getRobotId());
        c40444cM19397q.m164450P(aiCoze.getAppId());
        c40444cM19397q.m164465c0(AiPlatform.star);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(analysisFile);
        C5929s c5929s = new C5929s();
        c5929s.f17397c = aiCoze.config();
        c5929s.f17402h.mo134988d(RequestExtra.f17157h, arrayList);
        c5929s.f17398d = CozeConMode.memory;
        c5929s.f17402h.mo134988d(RequestExtra.f17163n, aVarRemove.f16983d);
        C5909i.m20025k().mo4551e(c40444cM19397q, aVarRemove.f16981b, c5929s);
    }

    /* renamed from: e */
    public void m19152e() {
        this.f16979b.m160247b();
    }

    public C5709k() {
        C35054f c35054f = new C35054f();
        this.f16979b = c35054f;
        c35054f.m160253k(this);
    }

    /* renamed from: d */
    public static /* synthetic */ void m19147d(C5709k c5709k, String str, Uri uri, String str2, AiPlatform aiPlatform, AiUriFile aiUriFile) {
        c5709k.getClass();
        a aVar = new a();
        aVar.f16980a = UUID.randomUUID().toString();
        aVar.f16981b = str;
        String string = uri.toString();
        aVar.f16982c = string;
        aVar.f16983d = str2;
        aVar.f16984e = aiPlatform;
        if (aiUriFile == null) {
            C37878a.m155867a0(aVar.f16981b, string, str2, "", aiPlatform);
            return;
        }
        AiAnalysisFile aiAnalysisFile = new AiAnalysisFile(aiUriFile, AnalysisFileType.image);
        c5709k.f16978a.put(aiAnalysisFile, aVar);
        c5709k.f16979b.m160255m(aiAnalysisFile, new C35055g(AiCoze.summery_extraction.getAppId()));
    }

    /* renamed from: i */
    public static AiAgentImage m19149i(ImageGalleryMessage message, String uri) {
        if (message.m19446x0() == null) {
            return null;
        }
        for (AiAgentImage aiAgentImage : message.m19446x0()) {
            if (Objects.equals(uri, C38915d.m158872e(aiAgentImage.getUrl()).toString())) {
                return aiAgentImage;
            }
        }
        return null;
    }

    /* renamed from: f */
    public void m19153f(final String msgId, final Uri uri, final String from, final AiPlatform platform) {
        AiUriFile.factory().mo18763d().mo18750a(C0092b.m378f().m385g(), uri).observeForever(new Observer() { // from class: com.chaoxing.aicore.coze.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C5709k.m19147d(this.f16969a, msgId, uri, from, platform, (AiUriFile) obj);
            }
        });
    }

    /* renamed from: g */
    public void m19154g(String msgId, String content, String from, AiPlatform platform) {
        C40446e c40446eM19398r = C5807m.m19398r(content);
        C5929s c5929s = new C5929s();
        c5929s.f17397c = AiCoze.summery_extraction.config();
        c5929s.f17398d = CozeConMode.memory;
        c5929s.f17402h.mo134988d(RequestExtra.f17163n, from);
        c5929s.f17404j = platform;
        C5909i.m20025k().mo4551e(c40446eM19398r, msgId, c5929s);
    }

    @Override // p911r6.InterfaceC39460a
    /* renamed from: c */
    public void mo19144c(AiAnalysisFile analysisFile, int progress) {
    }
}
