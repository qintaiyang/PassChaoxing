package p363u5;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.chaoxing.aicore.persistent.message.AiAgent;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageReadState;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.stream.C5303c;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7384m {

    /* renamed from: A */
    public String f22976A;

    /* renamed from: B */
    public String f22977B;

    /* renamed from: C */
    public boolean f22978C;

    /* renamed from: E */
    public C5303c f22980E;

    /* renamed from: G */
    public String f22982G;

    /* renamed from: H */
    public String f22983H;

    /* renamed from: a */
    public String f22984a;

    /* renamed from: b */
    public MessageType f22985b;

    /* renamed from: c */
    public String f22986c;

    /* renamed from: d */
    public String f22987d;

    /* renamed from: e */
    public String f22988e;

    /* renamed from: f */
    public String f22989f;

    /* renamed from: g */
    public String f22990g;

    /* renamed from: h */
    public String f22991h;

    /* renamed from: i */
    public String f22992i;

    /* renamed from: j */
    public String f22993j;

    /* renamed from: k */
    public MessageExtra f22994k;

    /* renamed from: l */
    public String f22995l;

    /* renamed from: n */
    public int f22997n;

    /* renamed from: q */
    public AiAgent f23000q;

    /* renamed from: t */
    public volatile boolean f23003t;

    /* renamed from: v */
    public boolean f23005v;

    /* renamed from: w */
    public boolean f23006w;

    /* renamed from: y */
    public String f23008y;

    /* renamed from: z */
    public String f23009z;

    /* renamed from: m */
    public int f22996m = 1;

    /* renamed from: r */
    public AiPlatform f23001r = AiPlatform.star;

    /* renamed from: s */
    public MessageReadState f23002s = MessageReadState.unread;

    /* renamed from: u */
    public boolean f23004u = true;

    /* renamed from: x */
    public boolean f23007x = true;

    /* renamed from: D */
    public Map<Uri, Boolean> f22979D = new HashMap();

    /* renamed from: F */
    public MessageStreamState f22981F = MessageStreamState.non;

    /* renamed from: o */
    public long f22998o = System.currentTimeMillis();

    /* renamed from: p */
    public long f22999p = System.currentTimeMillis();

    /* renamed from: D */
    public boolean mo16183D(int childPosition) {
        return false;
    }

    /* renamed from: E */
    public abstract boolean mo16144E();

    /* renamed from: H */
    public boolean mo24610H() {
        return false;
    }

    /* renamed from: M */
    public boolean mo16145M() {
        return true;
    }

    /* renamed from: q */
    public String mo24625q() {
        return null;
    }

    /* renamed from: u0 */
    public abstract String mo16146u0();

    /* renamed from: A */
    public String m24661A() {
        return this.f22991h;
    }

    /* renamed from: B */
    public String m24662B() {
        return this.f22990g;
    }

    /* renamed from: C */
    public boolean m24663C(Uri uri) {
        return uri != null && this.f22979D.get(uri) == Boolean.TRUE;
    }

    /* renamed from: F */
    public boolean m24664F() {
        return this.f23006w;
    }

    /* renamed from: G */
    public boolean m24665G() {
        return this.f22978C;
    }

    /* renamed from: I */
    public boolean m24666I() {
        return this.f23005v;
    }

    /* renamed from: J */
    public boolean m24667J() {
        return this.f23007x;
    }

    /* renamed from: K */
    public boolean m24668K() {
        return this.f23003t;
    }

    /* renamed from: L */
    public boolean m24669L() {
        return this.f23004u;
    }

    /* renamed from: N */
    public void m24670N(AiAgent agent) {
        this.f23000q = agent;
    }

    /* renamed from: O */
    public void m24671O(String answerPrefix) {
        this.f22976A = answerPrefix;
    }

    /* renamed from: P */
    public void m24672P(String appId) {
        this.f22988e = appId;
    }

    /* renamed from: Q */
    public void m24673Q(String askContent) {
        this.f23009z = askContent;
    }

    /* renamed from: R */
    public void m24674R(String askId) {
        this.f23008y = askId;
    }

    /* renamed from: S */
    public void m24675S(Uri uri, boolean cloudSaving) {
        if (uri != null) {
            this.f22979D.put(uri, Boolean.valueOf(cloudSaving));
        }
    }

    /* renamed from: U */
    public void m24676U(long createTime) {
        this.f22998o = createTime;
    }

    /* renamed from: V */
    public void m24677V(int deleteState) {
        this.f22997n = deleteState;
    }

    /* renamed from: W */
    public void m24678W(String fromRobot) {
        this.f22995l = fromRobot;
    }

    /* renamed from: X */
    public void m24679X(MessageExtra messageExtra) {
        this.f22994k = messageExtra;
    }

    /* renamed from: Y */
    public void m24680Y(String msgId) {
        this.f22984a = msgId;
    }

    /* renamed from: Z */
    public void m24681Z(int msgState) {
        this.f22996m = msgState;
    }

    /* renamed from: a */
    public AiAgent m24682a() {
        return this.f23000q;
    }

    /* renamed from: a0 */
    public void m24683a0(MessageType msgType) {
        this.f22985b = msgType;
    }

    /* renamed from: b */
    public String m24684b() {
        return this.f22976A;
    }

    /* renamed from: c */
    public String m24686c() {
        return this.f22988e;
    }

    /* renamed from: c0 */
    public void m24687c0(AiPlatform platform) {
        this.f23001r = platform;
    }

    /* renamed from: d */
    public String m24688d() {
        return this.f23009z;
    }

    /* renamed from: d0 */
    public void m24689d0(MessageReadState readState) {
        this.f23002s = readState;
    }

    /* renamed from: e */
    public String m24690e() {
        return this.f23008y;
    }

    /* renamed from: e0 */
    public void m24691e0(boolean relQuesLoading) {
        this.f23006w = relQuesLoading;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AbstractC7384m) {
            return TextUtils.equals(((AbstractC7384m) obj).m24700j(), this.f22984a);
        }
        return false;
    }

    /* renamed from: f */
    public long m24692f() {
        return this.f22998o;
    }

    /* renamed from: f0 */
    public void m24693f0(String robotId) {
        this.f22989f = robotId;
    }

    /* renamed from: g */
    public int m24694g() {
        return this.f22997n;
    }

    /* renamed from: g0 */
    public void m24695g0(boolean selected) {
        this.f22978C = selected;
    }

    /* renamed from: h */
    public String m24696h() {
        return this.f22995l;
    }

    /* renamed from: h0 */
    public void m24697h0(boolean showBottomOption) {
        this.f23005v = showBottomOption;
    }

    /* renamed from: i */
    public MessageExtra m24698i() {
        return this.f22994k;
    }

    /* renamed from: i0 */
    public void m24699i0(boolean showRelQuestions) {
        this.f23007x = showRelQuestions;
    }

    /* renamed from: j */
    public String m24700j() {
        return this.f22984a;
    }

    /* renamed from: j0 */
    public void m24701j0(boolean speechStreaming) {
        this.f23003t = speechStreaming;
    }

    /* renamed from: k */
    public int m24702k() {
        return this.f22996m;
    }

    /* renamed from: k0 */
    public void m24703k0(C5303c stream) {
        this.f22980E = stream;
    }

    /* renamed from: l */
    public MessageType m24704l() {
        return this.f22985b;
    }

    /* renamed from: l0 */
    public void m24705l0(MessageStreamState streamState) {
        this.f22981F = streamState;
    }

    /* renamed from: m */
    public String m24706m() {
        return this.f22982G;
    }

    /* renamed from: m0 */
    public void m24707m0(boolean supportBottomOption) {
        this.f23004u = supportBottomOption;
    }

    /* renamed from: n */
    public String m24708n() {
        return this.f22983H;
    }

    /* renamed from: n0 */
    public void m24709n0(String tag) {
        this.f22977B = tag;
    }

    /* renamed from: o */
    public AiPlatform m24710o() {
        return this.f23001r;
    }

    /* renamed from: o0 */
    public void m24711o0(String taskId) {
        this.f22992i = taskId;
    }

    /* renamed from: p */
    public MessageReadState m24712p() {
        return this.f23002s;
    }

    /* renamed from: p0 */
    public void m24713p0(String taskName) {
        this.f22993j = taskName;
    }

    /* renamed from: q0 */
    public void m24714q0(long updateTime) {
        this.f22999p = updateTime;
    }

    /* renamed from: r */
    public String m24715r() {
        return this.f22989f;
    }

    /* renamed from: r0 */
    public void m24716r0(String sConversationId) {
        this.f22991h = sConversationId;
    }

    /* renamed from: s */
    public C5303c m24717s() {
        return this.f22980E;
    }

    /* renamed from: s0 */
    public void m24718s0(String sMessageId) {
        this.f22990g = sMessageId;
    }

    /* renamed from: t */
    public MessageStreamState m24719t() {
        return this.f22981F;
    }

    /* renamed from: t0 */
    public void m24720t0() {
        this.f22983H = this.f22982G;
    }

    /* renamed from: u */
    public String m24721u() {
        return this.f22977B;
    }

    /* renamed from: v */
    public String m24722v() {
        return this.f22992i;
    }

    /* renamed from: v0 */
    public String mo16174v0() {
        return "";
    }

    /* renamed from: w */
    public String m24723w() {
        return this.f22993j;
    }

    /* renamed from: x */
    public String m24724x() {
        return this.f22987d;
    }

    /* renamed from: y */
    public String m24725y() {
        return this.f22986c;
    }

    /* renamed from: z */
    public long m24726z() {
        return this.f22999p;
    }

    public AbstractC7384m() {
        String string = UUID.randomUUID().toString();
        this.f22983H = string;
        this.f22982G = string;
    }

    /* renamed from: b0 */
    public void m24685b0() {
        this.f22982G = UUID.randomUUID().toString();
    }

    /* renamed from: T */
    public void mo16184T(int childPosition, int state) {
    }
}
