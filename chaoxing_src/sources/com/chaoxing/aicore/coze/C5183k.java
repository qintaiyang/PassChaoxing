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
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.ImageGalleryMessage;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.C5383i;
import com.chaoxing.aicore.request.C5403s;
import com.chaoxing.aicore.request.agent.ppt.C5374c;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import p247j5.C6080f;
import p247j5.C6081g;
import p288n6.C6292a;
import p312p5.C6616d;
import p333r6.AbstractC6767b;
import p333r6.InterfaceC6766a;
import p363u5.AbstractC7384m;
import p363u5.C7374c;
import p363u5.C7376e;
import p363u5.C7387p;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.coze.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5183k implements InterfaceC6766a {

    /* renamed from: c */
    public static final String f15247c = "from_ai_ppt";

    /* renamed from: d */
    public static final String f15248d = "from_ai_image";

    /* renamed from: e */
    public static final String f15249e = "from_message_share";

    /* renamed from: f */
    public static volatile C5183k f15250f;

    /* renamed from: a */
    public final Map<AiAnalysisFile, a> f15251a = new ConcurrentHashMap();

    /* renamed from: b */
    public final AbstractC6767b f15252b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.k$a */
    public static class a {

        /* renamed from: a */
        public String f15253a;

        /* renamed from: b */
        public String f15254b;

        /* renamed from: c */
        public String f15255c;

        /* renamed from: d */
        public String f15256d;

        /* renamed from: e */
        public AiPlatform f15257e;
    }

    /* renamed from: h */
    public static C5183k m15888h() {
        if (f15250f == null) {
            synchronized (C5183k.class) {
                try {
                    if (f15250f == null) {
                        f15250f = new C5183k();
                    }
                } finally {
                }
            }
        }
        return f15250f;
    }

    /* renamed from: j */
    public static void m15890j(Context context, AbstractC7384m message, String uri, String summery) {
        ImageGalleryMessage imageGalleryMessage;
        AiAgentImage aiAgentImageM15889i;
        if ((message instanceof ImageGalleryMessage) && (aiAgentImageM15889i = m15889i((imageGalleryMessage = (ImageGalleryMessage) message), uri)) != null) {
            if (!TextUtils.isEmpty(summery)) {
                aiAgentImageM15889i.setSimpleName(summery.trim());
                MessageCenter.m16064q().m16069E(imageGalleryMessage, new MessageSetting(false));
            }
            File fileM21764d = C6616d.m21764d(aiAgentImageM15889i.getUrl());
            if (fileM21764d.exists()) {
                a5.f fVar = new a5.f(imageGalleryMessage.m16186x0().indexOf(aiAgentImageM15889i));
                fVar.g("图片");
                fVar.i(C6616d.m21763c(context, fileM21764d));
                fVar.f(true);
                if (!TextUtils.isEmpty(summery)) {
                    fVar.h(C6616d.m21762b(aiAgentImageM15889i.getUrl(), summery));
                }
                C7910b.m26178b().mo26138F(context, message, Uri.fromFile(fileM21764d), fVar);
            }
        }
    }

    /* renamed from: k */
    public static void m15891k(Context context, AbstractC7384m message, String summery) {
        if (message instanceof C7387p) {
            C7387p c7387p = (C7387p) message;
            if (!TextUtils.isEmpty(summery)) {
                c7387p.m24731A0().setSimpleName(summery.trim());
                MessageCenter.m16064q().m16069E(c7387p, new MessageSetting(false));
            }
            File fileM16644j = C5374c.m16644j(c7387p);
            if (fileM16644j == null || !fileM16644j.exists()) {
                return;
            }
            String strM16640f = C5374c.m16640f(c7387p);
            a5.f fVar = new a5.f(0);
            fVar.g("PPT");
            fVar.h(strM16640f);
            C7910b.m26178b().mo26138F(context, c7387p, Uri.fromFile(fileM16644j), fVar);
        }
    }

    @Override // p333r6.InterfaceC6766a
    /* renamed from: a */
    public void mo15882a(AiAnalysisFile analysisFile, String msg) {
        a aVarRemove = this.f15251a.remove(analysisFile);
        if (aVarRemove != null) {
            C6292a.m21001a0(aVarRemove.f15254b, aVarRemove.f15255c, aVarRemove.f15256d, "", aVarRemove.f15257e);
        }
    }

    @Override // p333r6.InterfaceC6766a
    /* renamed from: b */
    public void mo15883b(AiAnalysisFile analysisFile) {
        a aVarRemove = this.f15251a.remove(analysisFile);
        if (aVarRemove == null) {
            return;
        }
        C7374c c7374cM16137q = C5281m.m16137q(analysisFile.m15670d());
        c7374cM16137q.m24611A0("");
        c7374cM16137q.m24680Y(aVarRemove.f15253a);
        AiCoze aiCoze = AiCoze.summery_extraction;
        c7374cM16137q.m24693f0(aiCoze.getRobotId());
        c7374cM16137q.m24672P(aiCoze.getAppId());
        c7374cM16137q.m24687c0(AiPlatform.star);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(analysisFile);
        C5403s c5403s = new C5403s();
        c5403s.f15670c = aiCoze.config();
        c5403s.f15675h.mo19909d(RequestExtra.f15430h, arrayList);
        c5403s.f15671d = CozeConMode.memory;
        c5403s.f15675h.mo19909d(RequestExtra.f15436n, aVarRemove.f15256d);
        C5383i.m16766k().mo16520e(c7374cM16137q, aVarRemove.f15254b, c5403s);
    }

    /* renamed from: e */
    public void m15892e() {
        this.f15252b.m22192b();
    }

    public C5183k() {
        C6080f c6080f = new C6080f();
        this.f15252b = c6080f;
        c6080f.m22198k(this);
    }

    /* renamed from: d */
    public static /* synthetic */ void m15887d(C5183k c5183k, String str, Uri uri, String str2, AiPlatform aiPlatform, AiUriFile aiUriFile) {
        c5183k.getClass();
        a aVar = new a();
        aVar.f15253a = UUID.randomUUID().toString();
        aVar.f15254b = str;
        String string = uri.toString();
        aVar.f15255c = string;
        aVar.f15256d = str2;
        aVar.f15257e = aiPlatform;
        if (aiUriFile == null) {
            C6292a.m21001a0(aVar.f15254b, string, str2, "", aiPlatform);
            return;
        }
        AiAnalysisFile aiAnalysisFile = new AiAnalysisFile(aiUriFile, AnalysisFileType.image);
        c5183k.f15251a.put(aiAnalysisFile, aVar);
        c5183k.f15252b.m22200m(aiAnalysisFile, new C6081g(AiCoze.summery_extraction.getAppId()));
    }

    /* renamed from: i */
    public static AiAgentImage m15889i(ImageGalleryMessage message, String uri) {
        if (message.m16186x0() == null) {
            return null;
        }
        for (AiAgentImage aiAgentImage : message.m16186x0()) {
            if (Objects.equals(uri, C6616d.m21765e(aiAgentImage.getUrl()).toString())) {
                return aiAgentImage;
            }
        }
        return null;
    }

    /* renamed from: f */
    public void m15893f(final String msgId, final Uri uri, final String from, final AiPlatform platform) {
        AiUriFile.factory().mo15493d().mo15480a(a5.b.f().g(), uri).observeForever(new Observer() { // from class: com.chaoxing.aicore.coze.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C5183k.m15887d(this.f15242a, msgId, uri, from, platform, (AiUriFile) obj);
            }
        });
    }

    /* renamed from: g */
    public void m15894g(String msgId, String content, String from, AiPlatform platform) {
        C7376e c7376eM16138r = C5281m.m16138r(content);
        C5403s c5403s = new C5403s();
        c5403s.f15670c = AiCoze.summery_extraction.config();
        c5403s.f15671d = CozeConMode.memory;
        c5403s.f15675h.mo19909d(RequestExtra.f15436n, from);
        c5403s.f15677j = platform;
        C5383i.m16766k().mo16520e(c7376eM16138r, msgId, c5403s);
    }

    @Override // p333r6.InterfaceC6766a
    /* renamed from: c */
    public void mo15884c(AiAnalysisFile analysisFile, int progress) {
    }
}
