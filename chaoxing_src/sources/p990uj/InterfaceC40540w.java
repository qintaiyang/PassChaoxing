package p990uj;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.editor.bean.PlayVoiceAttachment;
import fj.InterfaceC33088a;
import fj.InterfaceC33091d;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uj.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC40540w {

    /* renamed from: a */
    public static final InterfaceC40540w f147910a = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: uj.w$b */
    public interface b {
        /* renamed from: a */
        void m164938a(String url);

        /* renamed from: b */
        void m164939b(String msg);
    }

    /* renamed from: a */
    void mo63167a(Attachment attachment);

    /* renamed from: b */
    Attachment mo63168b();

    /* renamed from: c */
    boolean mo63169c();

    /* renamed from: d */
    void mo63170d(@NonNull LifecycleOwner owner, InterfaceC33088a listener);

    /* renamed from: e */
    void mo63171e(InterfaceC33088a listener);

    /* renamed from: f */
    void mo63172f(InterfaceC33091d listener);

    /* renamed from: g */
    int mo63173g(Attachment attachment);

    /* renamed from: h */
    void mo63174h(Attachment attachment, b loadUrlListener);

    /* renamed from: i */
    void mo63175i(Attachment attachment);

    /* renamed from: j */
    void mo63176j(Attachment attachment, long time);

    /* renamed from: k */
    List<PlayVoiceAttachment> mo63177k();

    /* renamed from: l */
    void mo63178l(InterfaceC33091d listener);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: uj.w$a */
    public static class a implements InterfaceC40540w {
        @Override // p990uj.InterfaceC40540w
        /* renamed from: b */
        public Attachment mo63168b() {
            return null;
        }

        @Override // p990uj.InterfaceC40540w
        /* renamed from: c */
        public boolean mo63169c() {
            return true;
        }

        @Override // p990uj.InterfaceC40540w
        /* renamed from: g */
        public int mo63173g(Attachment attachment) {
            return 0;
        }

        @Override // p990uj.InterfaceC40540w
        /* renamed from: k */
        public List<PlayVoiceAttachment> mo63177k() {
            return null;
        }

        @Override // p990uj.InterfaceC40540w
        /* renamed from: a */
        public void mo63167a(Attachment attachment) {
        }

        @Override // p990uj.InterfaceC40540w
        /* renamed from: e */
        public void mo63171e(InterfaceC33088a listener) {
        }

        @Override // p990uj.InterfaceC40540w
        /* renamed from: f */
        public void mo63172f(InterfaceC33091d listener) {
        }

        @Override // p990uj.InterfaceC40540w
        /* renamed from: i */
        public void mo63175i(Attachment attachment) {
        }

        @Override // p990uj.InterfaceC40540w
        /* renamed from: l */
        public void mo63178l(InterfaceC33091d listener) {
        }

        @Override // p990uj.InterfaceC40540w
        /* renamed from: d */
        public void mo63170d(@NonNull LifecycleOwner owner, InterfaceC33088a listener) {
        }

        @Override // p990uj.InterfaceC40540w
        /* renamed from: h */
        public void mo63174h(Attachment attachment, b onLoadUrlListener) {
        }

        @Override // p990uj.InterfaceC40540w
        /* renamed from: j */
        public void mo63176j(Attachment attachment, long time) {
        }
    }
}
