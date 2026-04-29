package p228h6;

import a5.g;
import android.util.Log;
import com.baidu.platform.comapi.map.NodeType;
import com.baidu.speech.utils.AsrError;
import com.chaoxing.aicore.recognize.C5348c;
import com.chaoxing.aicore.wakeup.C5415b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h6.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5988c implements InterfaceC5986a, g {

    /* renamed from: q */
    public static final String f18682q = "SimpleRegListener";

    /* renamed from: p */
    public int f18683p = 2;

    @Override // p228h6.InterfaceC5986a
    /* renamed from: b */
    public void mo20147b() {
        this.f18683p = 7;
    }

    @Override // p228h6.InterfaceC5986a
    /* renamed from: f */
    public void mo20151f() {
        this.f18683p = 2;
    }

    @Override // p228h6.InterfaceC5986a
    /* renamed from: g */
    public void mo20152g(C5348c RegResult) {
        this.f18683p = 6;
    }

    @Override // p228h6.InterfaceC5986a
    /* renamed from: h */
    public void mo20153h(String[] results, C5348c RegResult) {
        this.f18683p = 5;
    }

    @Override // p228h6.InterfaceC5986a
    /* renamed from: l */
    public void mo20157l() {
        this.f18683p = 4;
    }

    @Override // p228h6.InterfaceC5986a
    /* renamed from: n */
    public void mo20159n(String[] results, C5348c RegResult) {
        this.f18683p = 6;
    }

    @Override // p228h6.InterfaceC5986a
    /* renamed from: p */
    public void mo20161p(String nluResult) {
        this.f18683p = 6;
    }

    @Override // p228h6.InterfaceC5986a
    /* renamed from: r */
    public void mo20163r() {
        this.f18683p = 3;
    }

    @Override // p228h6.InterfaceC5986a
    /* renamed from: a */
    public void mo20146a(byte[] data, int offset, int length) {
        if (offset != 0 || data.length != length) {
            byte[] bArr = new byte[length];
            System.arraycopy(data, 0, bArr, 0, length);
            data = bArr;
        }
        Log.i(f18682q, "音频数据回调, length:" + data.length);
    }

    @Override // p228h6.InterfaceC5986a
    /* renamed from: d */
    public void mo20149d(int volumePercent, int volume) {
        Log.i(f18682q, "音量百分比" + volumePercent + " ; 音量" + volume);
    }

    @Override // p228h6.InterfaceC5986a
    /* renamed from: e */
    public void mo20150e(String word, C5415b result) {
        this.f18683p = AsrError.ERROR_NO_MATCH_RESULT;
    }

    @Override // p228h6.InterfaceC5986a
    /* renamed from: i */
    public void mo20154i(int errorCode, String s9, C5415b result) {
        this.f18683p = 7002;
    }

    @Override // p228h6.InterfaceC5986a
    /* renamed from: k */
    public void mo20156k(int errorCode, String s9, C5348c result) {
        this.f18683p = AsrError.ERROR_SPEECH_TOO_LONG;
    }

    @Override // p228h6.InterfaceC5986a
    /* renamed from: m */
    public void mo20158m() {
        this.f18683p = NodeType.E_TRAFFIC_UGC;
    }

    @Override // p228h6.InterfaceC5986a
    /* renamed from: s */
    public void mo20164s() {
        this.f18683p = 7003;
    }

    @Override // p228h6.InterfaceC5986a
    /* renamed from: j */
    public void mo20155j() {
    }

    @Override // p228h6.InterfaceC5986a
    /* renamed from: o */
    public void mo20160o() {
    }

    @Override // p228h6.InterfaceC5986a
    /* renamed from: c */
    public void mo20148c(byte[] data, int offset, int length) {
    }

    @Override // p228h6.InterfaceC5986a
    /* renamed from: q */
    public void mo20162q(int errorCode, int subErrorCode, String descMessage, C5348c RegResult) {
    }
}
