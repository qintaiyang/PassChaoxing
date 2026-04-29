package e10;

import a10.C0052a;
import android.content.Context;
import android.os.Handler;
import com.rkcloud.data.CameraCaptureConfig;
import f10.InterfaceC32946f;
import g10.InterfaceC33209d;
import i10.InterfaceC33776h0;
import j10.InterfaceC35026a;
import java.util.List;
import org.webrtc.CapturerObserver;
import org.webrtc.audio.CaptureCallback;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e10.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface InterfaceC32690f extends InterfaceC33209d, CaptureCallback {
    /* renamed from: a */
    void mo132908a(int i11, int i12, int i13);

    /* renamed from: a */
    void mo132909a(String str);

    /* renamed from: a */
    void mo132910a(boolean z11);

    /* renamed from: b */
    void mo132911b(Context context);

    /* renamed from: b */
    void mo132912b(InterfaceC32686b interfaceC32686b);

    /* renamed from: c */
    int mo132913c(Context context);

    /* renamed from: c */
    void mo132914c(InterfaceC32686b interfaceC32686b);

    /* renamed from: c */
    boolean mo132915c();

    /* renamed from: d */
    void mo132916d(Context context);

    /* renamed from: d */
    boolean mo132917d(Context context, C0052a c0052a, InterfaceC32693i interfaceC32693i);

    /* renamed from: e */
    boolean mo132918e(Context context, CameraCaptureConfig cameraCaptureConfig);

    /* renamed from: f */
    int mo132919f(String str, InterfaceC35026a interfaceC35026a, Handler handler);

    /* renamed from: f */
    List mo132920f();

    /* renamed from: i */
    int mo132921i();

    /* renamed from: i */
    void mo132922i(InterfaceC33776h0 interfaceC33776h0);

    /* renamed from: j */
    void mo132923j(InterfaceC33776h0 interfaceC33776h0);

    /* renamed from: o */
    void mo132924o(Context context, CameraCaptureConfig cameraCaptureConfig, InterfaceC32687c interfaceC32687c);

    /* renamed from: p */
    boolean mo132925p(InterfaceC32693i interfaceC32693i);

    /* renamed from: r */
    void mo132926r(String str, CapturerObserver capturerObserver, InterfaceC32946f interfaceC32946f);

    void release();
}
