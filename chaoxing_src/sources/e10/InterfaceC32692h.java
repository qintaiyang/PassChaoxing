package e10;

import android.content.Context;
import f10.InterfaceC32946f;
import g10.InterfaceC33206a;
import g10.InterfaceC33209d;
import g10.InterfaceC33216k;
import org.webrtc.AudioTrack;
import org.webrtc.MediaStreamTrack;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.VideoTrack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e10.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface InterfaceC32692h extends InterfaceC33216k, InterfaceC33209d, InterfaceC33206a {
    /* renamed from: a */
    PeerConnectionFactory mo132927a();

    /* renamed from: a */
    void mo132928a(Context context);

    /* renamed from: a */
    void mo132929a(boolean z11);

    /* renamed from: b */
    boolean mo132930b();

    void dispose();

    /* renamed from: e */
    boolean mo132931e();

    /* renamed from: h */
    boolean mo132932h();

    /* renamed from: j */
    boolean mo132933j();

    /* renamed from: k */
    void mo132934k(String str, InterfaceC32946f interfaceC32946f);

    /* renamed from: k */
    boolean mo132935k();

    /* renamed from: l */
    VideoTrack mo132936l(String str, InterfaceC32946f interfaceC32946f);

    /* renamed from: l */
    boolean mo132937l();

    /* renamed from: m */
    void mo132938m();

    /* renamed from: m */
    boolean mo132939m(int i11, int i12, int i13);

    /* renamed from: n */
    MediaStreamTrack mo132940n(String str, int i11, int i12, int i13);

    /* renamed from: s */
    AudioTrack mo132941s(String str, InterfaceC32946f interfaceC32946f);
}
