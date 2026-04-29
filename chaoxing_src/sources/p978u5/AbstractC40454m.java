package p978u5;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.chaoxing.aicore.persistent.message.AiAgent;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageReadState;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.stream.C5829c;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC40454m {

    /* renamed from: A */
    public String f147675A;

    /* renamed from: B */
    public String f147676B;

    /* renamed from: C */
    public boolean f147677C;

    /* renamed from: E */
    public C5829c f147679E;

    /* renamed from: G */
    public String f147681G;

    /* renamed from: H */
    public String f147682H;

    /* renamed from: a */
    public String f147683a;

    /* renamed from: b */
    public MessageType f147684b;

    /* renamed from: c */
    public String f147685c;

    /* renamed from: d */
    public String f147686d;

    /* renamed from: e */
    public String f147687e;

    /* renamed from: f */
    public String f147688f;

    /* renamed from: g */
    public String f147689g;

    /* renamed from: h */
    public String f147690h;

    /* renamed from: i */
    public String f147691i;

    /* renamed from: j */
    public String f147692j;

    /* renamed from: k */
    public MessageExtra f147693k;

    /* renamed from: l */
    public String f147694l;

    /* renamed from: n */
    public int f147696n;

    /* renamed from: q */
    public AiAgent f147699q;

    /* renamed from: t */
    public volatile boolean f147702t;

    /* renamed from: v */
    public boolean f147704v;

    /* renamed from: w */
    public boolean f147705w;

    /* renamed from: y */
    public String f147707y;

    /* renamed from: z */
    public String f147708z;

    /* renamed from: m */
    public int f147695m = 1;

    /* renamed from: r */
    public AiPlatform f147700r = AiPlatform.star;

    /* renamed from: s */
    public MessageReadState f147701s = MessageReadState.unread;

    /* renamed from: u */
    public boolean f147703u = true;

    /* renamed from: x */
    public boolean f147706x = true;

    /* renamed from: D */
    public Map<Uri, Boolean> f147678D = new HashMap();

    /* renamed from: F */
    public MessageStreamState f147680F = MessageStreamState.non;

    /* renamed from: o */
    public long f147697o = System.currentTimeMillis();

    /* renamed from: p */
    public long f147698p = System.currentTimeMillis();

    /* renamed from: D */
    public boolean mo19443D(int childPosition) {
        return false;
    }

    /* renamed from: E */
    public abstract boolean mo19404E();

    /* renamed from: H */
    public boolean mo164388H() {
        return false;
    }

    /* renamed from: M */
    public boolean mo19405M() {
        return true;
    }

    /* renamed from: q */
    public String mo164403q() {
        return null;
    }

    /* renamed from: u0 */
    public abstract String mo19406u0();

    /* renamed from: A */
    public String m164439A() {
        return this.f147690h;
    }

    /* renamed from: B */
    public String m164440B() {
        return this.f147689g;
    }

    /* renamed from: C */
    public boolean m164441C(Uri uri) {
        return uri != null && this.f147678D.get(uri) == Boolean.TRUE;
    }

    /* renamed from: F */
    public boolean m164442F() {
        return this.f147705w;
    }

    /* renamed from: G */
    public boolean m164443G() {
        return this.f147677C;
    }

    /* renamed from: I */
    public boolean m164444I() {
        return this.f147704v;
    }

    /* renamed from: J */
    public boolean m164445J() {
        return this.f147706x;
    }

    /* renamed from: K */
    public boolean m164446K() {
        return this.f147702t;
    }

    /* renamed from: L */
    public boolean m164447L() {
        return this.f147703u;
    }

    /* renamed from: N */
    public void m164448N(AiAgent agent) {
        this.f147699q = agent;
    }

    /* renamed from: O */
    public void m164449O(String answerPrefix) {
        this.f147675A = answerPrefix;
    }

    /* renamed from: P */
    public void m164450P(String appId) {
        this.f147687e = appId;
    }

    /* renamed from: Q */
    public void m164451Q(String askContent) {
        this.f147708z = askContent;
    }

    /* renamed from: R */
    public void m164452R(String askId) {
        this.f147707y = askId;
    }

    /* renamed from: S */
    public void m164453S(Uri uri, boolean cloudSaving) {
        if (uri != null) {
            this.f147678D.put(uri, Boolean.valueOf(cloudSaving));
        }
    }

    /* renamed from: U */
    public void m164454U(long createTime) {
        this.f147697o = createTime;
    }

    /* renamed from: V */
    public void m164455V(int deleteState) {
        this.f147696n = deleteState;
    }

    /* renamed from: W */
    public void m164456W(String fromRobot) {
        this.f147694l = fromRobot;
    }

    /* renamed from: X */
    public void m164457X(MessageExtra messageExtra) {
        this.f147693k = messageExtra;
    }

    /* renamed from: Y */
    public void m164458Y(String msgId) {
        this.f147683a = msgId;
    }

    /* renamed from: Z */
    public void m164459Z(int msgState) {
        this.f147695m = msgState;
    }

    /* renamed from: a */
    public AiAgent m164460a() {
        return this.f147699q;
    }

    /* renamed from: a0 */
    public void m164461a0(MessageType msgType) {
        this.f147684b = msgType;
    }

    /* renamed from: b */
    public String m164462b() {
        return this.f147675A;
    }

    /* renamed from: c */
    public String m164464c() {
        return this.f147687e;
    }

    /* renamed from: c0 */
    public void m164465c0(AiPlatform platform) {
        this.f147700r = platform;
    }

    /* renamed from: d */
    public String m164466d() {
        return this.f147708z;
    }

    /* renamed from: d0 */
    public void m164467d0(MessageReadState readState) {
        this.f147701s = readState;
    }

    /* renamed from: e */
    public String m164468e() {
        return this.f147707y;
    }

    /* renamed from: e0 */
    public void m164469e0(boolean relQuesLoading) {
        this.f147705w = relQuesLoading;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AbstractC40454m) {
            return TextUtils.equals(((AbstractC40454m) obj).m164478j(), this.f147683a);
        }
        return false;
    }

    /* renamed from: f */
    public long m164470f() {
        return this.f147697o;
    }

    /* renamed from: f0 */
    public void m164471f0(String robotId) {
        this.f147688f = robotId;
    }

    /* renamed from: g */
    public int m164472g() {
        return this.f147696n;
    }

    /* renamed from: g0 */
    public void m164473g0(boolean selected) {
        this.f147677C = selected;
    }

    /* renamed from: h */
    public String m164474h() {
        return this.f147694l;
    }

    /* renamed from: h0 */
    public void m164475h0(boolean showBottomOption) {
        this.f147704v = showBottomOption;
    }

    /* renamed from: i */
    public MessageExtra m164476i() {
        return this.f147693k;
    }

    /* renamed from: i0 */
    public void m164477i0(boolean showRelQuestions) {
        this.f147706x = showRelQuestions;
    }

    /* renamed from: j */
    public String m164478j() {
        return this.f147683a;
    }

    /* renamed from: j0 */
    public void m164479j0(boolean speechStreaming) {
        this.f147702t = speechStreaming;
    }

    /* renamed from: k */
    public int m164480k() {
        return this.f147695m;
    }

    /* renamed from: k0 */
    public void m164481k0(C5829c stream) {
        this.f147679E = stream;
    }

    /* renamed from: l */
    public MessageType m164482l() {
        return this.f147684b;
    }

    /* renamed from: l0 */
    public void m164483l0(MessageStreamState streamState) {
        this.f147680F = streamState;
    }

    /* renamed from: m */
    public String m164484m() {
        return this.f147681G;
    }

    /* renamed from: m0 */
    public void m164485m0(boolean supportBottomOption) {
        this.f147703u = supportBottomOption;
    }

    /* renamed from: n */
    public String m164486n() {
        return this.f147682H;
    }

    /* renamed from: n0 */
    public void m164487n0(String tag) {
        this.f147676B = tag;
    }

    /* renamed from: o */
    public AiPlatform m164488o() {
        return this.f147700r;
    }

    /* renamed from: o0 */
    public void m164489o0(String taskId) {
        this.f147691i = taskId;
    }

    /* renamed from: p */
    public MessageReadState m164490p() {
        return this.f147701s;
    }

    /* renamed from: p0 */
    public void m164491p0(String taskName) {
        this.f147692j = taskName;
    }

    /* renamed from: q0 */
    public void m164492q0(long updateTime) {
        this.f147698p = updateTime;
    }

    /* renamed from: r */
    public String m164493r() {
        return this.f147688f;
    }

    /* renamed from: r0 */
    public void m164494r0(String sConversationId) {
        this.f147690h = sConversationId;
    }

    /* renamed from: s */
    public C5829c m164495s() {
        return this.f147679E;
    }

    /* renamed from: s0 */
    public void m164496s0(String sMessageId) {
        this.f147689g = sMessageId;
    }

    /* renamed from: t */
    public MessageStreamState m164497t() {
        return this.f147680F;
    }

    /* renamed from: t0 */
    public void m164498t0() {
        this.f147682H = this.f147681G;
    }

    /* renamed from: u */
    public String m164499u() {
        return this.f147676B;
    }

    /* renamed from: v */
    public String m164500v() {
        return this.f147691i;
    }

    /* renamed from: v0 */
    public String mo19434v0() {
        return "";
    }

    /* renamed from: w */
    public String m164501w() {
        return this.f147692j;
    }

    /* renamed from: x */
    public String m164502x() {
        return this.f147686d;
    }

    /* renamed from: y */
    public String m164503y() {
        return this.f147685c;
    }

    /* renamed from: z */
    public long m164504z() {
        return this.f147698p;
    }

    public AbstractC40454m() {
        String string = UUID.randomUUID().toString();
        this.f147682H = string;
        this.f147681G = string;
    }

    /* renamed from: b0 */
    public void m164463b0() {
        this.f147681G = UUID.randomUUID().toString();
    }

    /* renamed from: T */
    public void mo19444T(int childPosition, int state) {
    }
}
