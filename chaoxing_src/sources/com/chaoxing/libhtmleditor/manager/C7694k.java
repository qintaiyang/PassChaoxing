package com.chaoxing.libhtmleditor.manager;

import android.content.Context;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.live.InterfaceC16603a3;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.live.LiveStatus;
import java.util.Iterator;
import java.util.List;
import p740le.AbstractC37441f;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libhtmleditor.manager.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7694k extends AbstractC37441f<String, b> {

    /* renamed from: d */
    public Context f25055d;

    /* renamed from: e */
    public a f25056e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.k$a */
    public interface a {
        /* renamed from: e8 */
        void mo29277e8(String str, LiveStatus liveStatus);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.k$b */
    public class b {

        /* renamed from: a */
        public LiveStatus f25057a;

        /* renamed from: b */
        public InterfaceC16603a3 f25058b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.manager.k$b$a */
        public class a implements InterfaceC16603a3 {

            /* renamed from: a */
            public final /* synthetic */ C7694k f25060a;

            /* renamed from: b */
            public final /* synthetic */ String f25061b;

            public a(C7694k c7694k, String str) {
                this.f25060a = c7694k;
                this.f25061b = str;
            }

            @Override // com.chaoxing.mobile.live.InterfaceC16603a3
            /* renamed from: f */
            public void mo29278f(LiveStatus liveStatus) {
                b bVar = b.this;
                bVar.f25057a = liveStatus;
                C7694k.this.mo38185a(this.f25061b, bVar);
                if (C7694k.this.f25056e == null || liveStatus == null) {
                    return;
                }
                C7694k.this.f25056e.mo29277e8(this.f25061b, liveStatus);
            }
        }

        public b(String str) {
            this.f25058b = new a(C7694k.this, str);
        }
    }

    public C7694k(Context context) {
        this(1000, 800);
        this.f25055d = context;
    }

    /* renamed from: i */
    public void m29274i(Attachment attachment) {
        LiveParams liveParams;
        if (attachment == null || attachment.getAtt_chat_course() == null || (liveParams = (LiveParams) attachment.getAtt_chat_course().getLiveParams(LiveParams.class)) == null) {
            return;
        }
        C40307a.m163720n().mo63324a(liveParams, new b(attachment.getCid()).f25058b);
    }

    /* renamed from: j */
    public void m29275j(List<Attachment> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<Attachment> it = list.iterator();
        while (it.hasNext()) {
            m29274i(it.next());
        }
    }

    /* renamed from: k */
    public void m29276k(a aVar) {
        this.f25056e = aVar;
    }

    public C7694k(int i11, int i12) {
        super(i11, i12);
    }

    @Override // p740le.AbstractC37441f
    /* renamed from: c */
    public void mo29272c() {
        Iterator<b> it = m153792d().iterator();
        while (it.hasNext()) {
            C40307a.m163720n().mo63325b(it.next().f25058b);
        }
        super.mo29272c();
    }

    /* renamed from: h */
    public LiveStatus m29273h(String str) {
        b bVarM153793e = m153793e(str);
        if (bVarM153793e != null) {
            return bVarM153793e.f25057a;
        }
        return null;
    }
}
