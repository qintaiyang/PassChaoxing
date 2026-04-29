package p1010v6;

import android.os.Handler;
import com.chaoxing.aicore.wakeup.C5941b;
import p006a5.InterfaceC0097g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v6.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40662b implements InterfaceC40661a {

    /* renamed from: a */
    public final Handler f148288a;

    @Override // p1010v6.InterfaceC40661a
    /* renamed from: b */
    public void mo165530b(String word, C5941b result) {
        Handler handler = this.f148288a;
        handler.sendMessage(handler.obtainMessage(7001));
    }

    @Override // p1010v6.InterfaceC40661a
    /* renamed from: c */
    public void mo165531c(int errorCode, String errorMessage, C5941b result) {
        Handler handler = this.f148288a;
        handler.sendMessage(handler.obtainMessage(InterfaceC0097g.f314l));
    }

    @Override // p1010v6.InterfaceC40661a
    public void onStop() {
        Handler handler = this.f148288a;
        handler.sendMessage(handler.obtainMessage(7003));
    }

    public C40662b(Handler handler) {
        this.f148288a = handler;
    }

    @Override // p1010v6.InterfaceC40661a
    /* renamed from: a */
    public void mo165529a(byte[] data, int offset, int length) {
    }
}
