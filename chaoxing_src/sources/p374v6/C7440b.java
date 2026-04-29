package p374v6;

import android.os.Handler;
import com.baidu.speech.utils.AsrError;
import com.chaoxing.aicore.wakeup.C5415b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v6.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7440b implements InterfaceC7439a {

    /* renamed from: a */
    public final Handler f23142a;

    @Override // p374v6.InterfaceC7439a
    /* renamed from: b */
    public void mo24918b(String word, C5415b result) {
        Handler handler = this.f23142a;
        handler.sendMessage(handler.obtainMessage(AsrError.ERROR_NO_MATCH_RESULT));
    }

    @Override // p374v6.InterfaceC7439a
    /* renamed from: c */
    public void mo24919c(int errorCode, String errorMessage, C5415b result) {
        Handler handler = this.f23142a;
        handler.sendMessage(handler.obtainMessage(7002));
    }

    @Override // p374v6.InterfaceC7439a
    public void onStop() {
        Handler handler = this.f23142a;
        handler.sendMessage(handler.obtainMessage(7003));
    }

    public C7440b(Handler handler) {
        this.f23142a = handler;
    }

    @Override // p374v6.InterfaceC7439a
    /* renamed from: a */
    public void mo24917a(byte[] data, int offset, int length) {
    }
}
