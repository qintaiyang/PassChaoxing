package p616h6;

import android.util.Log;
import com.chaoxing.aicore.recognize.C5874c;
import com.chaoxing.aicore.wakeup.C5941b;
import p006a5.InterfaceC0097g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h6.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33557c implements InterfaceC33555a, InterfaceC0097g {

    /* renamed from: q */
    public static final String f128380q = "SimpleRegListener";

    /* renamed from: p */
    public int f128381p = 2;

    @Override // p616h6.InterfaceC33555a
    /* renamed from: b */
    public void mo135815b() {
        this.f128381p = 7;
    }

    @Override // p616h6.InterfaceC33555a
    /* renamed from: f */
    public void mo135819f() {
        this.f128381p = 2;
    }

    @Override // p616h6.InterfaceC33555a
    /* renamed from: g */
    public void mo135820g(C5874c RegResult) {
        this.f128381p = 6;
    }

    @Override // p616h6.InterfaceC33555a
    /* renamed from: h */
    public void mo135821h(String[] results, C5874c RegResult) {
        this.f128381p = 5;
    }

    @Override // p616h6.InterfaceC33555a
    /* renamed from: l */
    public void mo135825l() {
        this.f128381p = 4;
    }

    @Override // p616h6.InterfaceC33555a
    /* renamed from: n */
    public void mo135827n(String[] results, C5874c RegResult) {
        this.f128381p = 6;
    }

    @Override // p616h6.InterfaceC33555a
    /* renamed from: p */
    public void mo135829p(String nluResult) {
        this.f128381p = 6;
    }

    @Override // p616h6.InterfaceC33555a
    /* renamed from: r */
    public void mo135831r() {
        this.f128381p = 3;
    }

    @Override // p616h6.InterfaceC33555a
    /* renamed from: a */
    public void mo135814a(byte[] data, int offset, int length) {
        if (offset != 0 || data.length != length) {
            byte[] bArr = new byte[length];
            System.arraycopy(data, 0, bArr, 0, length);
            data = bArr;
        }
        Log.i(f128380q, "音频数据回调, length:" + data.length);
    }

    @Override // p616h6.InterfaceC33555a
    /* renamed from: d */
    public void mo135817d(int volumePercent, int volume) {
        Log.i(f128380q, "音量百分比" + volumePercent + " ; 音量" + volume);
    }

    @Override // p616h6.InterfaceC33555a
    /* renamed from: e */
    public void mo135818e(String word, C5941b result) {
        this.f128381p = 7001;
    }

    @Override // p616h6.InterfaceC33555a
    /* renamed from: i */
    public void mo135822i(int errorCode, String s11, C5941b result) {
        this.f128381p = InterfaceC0097g.f314l;
    }

    @Override // p616h6.InterfaceC33555a
    /* renamed from: k */
    public void mo135824k(int errorCode, String s11, C5874c result) {
        this.f128381p = 6001;
    }

    @Override // p616h6.InterfaceC33555a
    /* renamed from: m */
    public void mo135826m() {
        this.f128381p = 6002;
    }

    @Override // p616h6.InterfaceC33555a
    /* renamed from: s */
    public void mo135832s() {
        this.f128381p = 7003;
    }

    @Override // p616h6.InterfaceC33555a
    /* renamed from: j */
    public void mo135823j() {
    }

    @Override // p616h6.InterfaceC33555a
    /* renamed from: o */
    public void mo135828o() {
    }

    @Override // p616h6.InterfaceC33555a
    /* renamed from: c */
    public void mo135816c(byte[] data, int offset, int length) {
    }

    @Override // p616h6.InterfaceC33555a
    /* renamed from: q */
    public void mo135830q(int errorCode, int subErrorCode, String descMessage, C5874c RegResult) {
    }
}
