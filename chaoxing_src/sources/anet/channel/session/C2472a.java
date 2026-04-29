package anet.channel.session;

import java.util.List;
import java.util.Map;
import org.android.spdy.SpdyByteArray;
import org.android.spdy.SpdySession;
import org.android.spdy.Spdycb;
import org.android.spdy.SuperviseData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.session.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2472a implements Spdycb {
    public void spdyRequestRecvCallback(SpdySession spdySession, long j9, Object obj) {
    }

    public void spdyOnStreamResponse(SpdySession spdySession, long j9, Map<String, List<String>> map, Object obj) {
    }

    public void spdyDataChunkRecvCB(SpdySession spdySession, boolean z9, long j9, SpdyByteArray spdyByteArray, Object obj) {
    }

    public void spdyDataRecvCallback(SpdySession spdySession, boolean z9, long j9, int i9, Object obj) {
    }

    public void spdyDataSendCallback(SpdySession spdySession, boolean z9, long j9, int i9, Object obj) {
    }

    public void spdyStreamCloseCallback(SpdySession spdySession, long j9, int i9, Object obj, SuperviseData superviseData) {
    }
}
