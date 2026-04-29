package p968ts;

import com.chaoxing.android.log.C6335d;
import com.chaoxing.study.screencast.view.ScreenCastController;
import com.chaoxing.study.screencast.websocket.core.C24805e;
import com.chaoxing.study.screencast.websocket.message.LaserBody;
import com.chaoxing.study.screencast.websocket.message.NoticeBody;
import com.chaoxing.study.screencast.websocket.message.SpotLightBody;
import com.chaoxing.study.screencast.websocket.message.WSBody;
import com.chaoxing.study.screencast.websocket.message.WSMessage;
import com.google.gson.C26941k;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import io.reactivex.disposables.InterfaceC34340b;
import p1026vs.C40803i;
import p1133ys.C41761b;
import p1133ys.C41762c;
import r40.InterfaceC39432g;
import us.C40562a;
import ws.InterfaceC41232b;
import ws.InterfaceC41233c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ts.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40348b {

    /* renamed from: h */
    public static final String f147006h = ScreenCastController.class.getSimpleName();

    /* renamed from: i */
    public static final String f147007i = "/websocketMessageSender/sendMessage";

    /* renamed from: j */
    public static final String f147008j = "/topic/teacher/";

    /* renamed from: a */
    public C40562a f147009a;

    /* renamed from: b */
    public String f147010b;

    /* renamed from: c */
    public String f147011c;

    /* renamed from: d */
    public InterfaceC34340b f147012d;

    /* renamed from: e */
    public int f147013e;

    /* renamed from: f */
    public InterfaceC41233c f147014f = new a();

    /* renamed from: g */
    public InterfaceC41232b f147015g = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ts.b$a */
    public class a implements InterfaceC41233c {
        public a() {
        }

        @Override // ws.InterfaceC41233c
        /* renamed from: a */
        public void mo101305a(C24805e c24805e) {
            if (c24805e.m101453j()) {
                C40348b.this.m163824k();
                C40348b.this.m163823j();
            } else if (c24805e.m101455l()) {
                C40348b.this.m163834u();
                C40348b.this.m163833t();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ts.b$b */
    public class b implements InterfaceC41232b {
        public b() {
        }

        @Override // ws.InterfaceC41232b
        /* renamed from: a */
        public void mo101275a(C41762c c41762c) {
            C6335d.m22919d().mo22905d(C40348b.f147006h, "receive message");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ts.b$c */
    public class c implements InterfaceC39432g<Object> {
        public c() {
        }

        @Override // r40.InterfaceC39432g
        public void accept(Object obj) throws Exception {
            if (obj instanceof Integer) {
                C40348b.this.m163830q(((Integer) obj).intValue());
            } else if (obj instanceof NoticeBody) {
                C40348b.this.m163829p((NoticeBody) obj);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ts.b$d */
    public class d implements C40562a.b {
        public d() {
        }

        @Override // us.C40562a.b
        /* renamed from: a */
        public void mo92164a(double d11, double d12, double d13) {
            if (Math.abs(d11) >= 0.15d || Math.abs(d13) >= 0.15d) {
                C40348b.this.m163827n(-d13, -d11);
            }
        }
    }

    /* renamed from: j */
    public final void m163823j() {
        InterfaceC34340b interfaceC34340b = this.f147012d;
        if (interfaceC34340b == null || interfaceC34340b.isDisposed()) {
            this.f147012d = C40349c.m163836b().m163839e().subscribe(new c());
        }
    }

    /* renamed from: k */
    public final void m163824k() {
        if (this.f147009a == null) {
            this.f147009a = new C40562a();
        }
        this.f147009a.m165039b(new d());
    }

    /* renamed from: l */
    public final void m163825l(boolean z11) {
        if (z11) {
            m163826m(f147007i, WSMessage.create("/topic/teacher/" + this.f147010b, new LaserBody(LaserBody.LaserType.END)));
            return;
        }
        m163826m(f147007i, WSMessage.create("/topic/teacher/" + this.f147010b, new SpotLightBody(SpotLightBody.SpotType.END)));
    }

    /* renamed from: m */
    public final void m163826m(String str, WSMessage<WSBody> wSMessage) {
        C26941k c26941k = new C26941k();
        c26941k.m108260G(C41761b.f151458f, wSMessage.getDestination());
        c26941k.m108256B(ConfigurationName.PING_PAYLOAD, wSMessage.getPayload().json());
        C40803i.m165725f().m165730h(new C41762c(str, c26941k.toString()));
    }

    /* renamed from: n */
    public final void m163827n(double d11, double d12) {
        int i11 = this.f147013e;
        if (i11 == 1) {
            m163826m(f147007i, WSMessage.create("/topic/teacher/" + this.f147010b, new LaserBody(LaserBody.LaserType.MOVE, -d11, -d12)));
            return;
        }
        if (i11 == 2) {
            m163826m(f147007i, WSMessage.create("/topic/teacher/" + this.f147010b, new SpotLightBody(SpotLightBody.SpotType.MOVE, -d11, -d12)));
        }
    }

    /* renamed from: o */
    public final void m163828o(boolean z11) {
        if (z11) {
            m163826m(f147007i, WSMessage.create("/topic/teacher/" + this.f147010b, new LaserBody(LaserBody.LaserType.START)));
            return;
        }
        m163826m(f147007i, WSMessage.create("/topic/teacher/" + this.f147010b, new SpotLightBody(SpotLightBody.SpotType.START)));
    }

    /* renamed from: p */
    public final void m163829p(NoticeBody noticeBody) {
        if (noticeBody == null || noticeBody.getMsgType() != NoticeBody.MsgType.TEACH_PLAN.ordinal()) {
            return;
        }
        m163831r(noticeBody.getMsg());
    }

    /* renamed from: q */
    public final void m163830q(int i11) {
        int i12 = this.f147013e;
        if (i12 != i11) {
            if (i12 == 1 || i12 == 2) {
                m163825l(i12 == 1);
            } else if (i11 == 1 || i11 == 2) {
                m163828o(i11 == 1);
            }
        }
        this.f147013e = i11;
    }

    /* renamed from: r */
    public final void m163831r(WSBody wSBody) {
        m163826m(f147007i, WSMessage.create("/topic/teacher/" + this.f147010b, wSBody));
    }

    /* renamed from: t */
    public final void m163833t() {
        InterfaceC34340b interfaceC34340b = this.f147012d;
        if (interfaceC34340b != null && !interfaceC34340b.isDisposed()) {
            this.f147012d.dispose();
        }
        this.f147012d = null;
    }

    /* renamed from: u */
    public final void m163834u() {
        C40562a c40562a = this.f147009a;
        if (c40562a != null) {
            c40562a.m165040c();
        }
    }

    public C40348b(String str) {
        this.f147010b = str;
        this.f147011c = "/topic/teacher/" + str;
    }

    /* renamed from: i */
    public void m163822i() {
        C40803i.m165725f().m165726c(this.f147014f);
        C40803i.m165725f().m165732j(this.f147011c, this.f147015g);
    }

    /* renamed from: s */
    public void m163832s() {
        m163834u();
        m163833t();
        C40803i.m165725f().m165733k(this.f147011c, this.f147015g);
        C40803i.m165725f().m165729g(this.f147014f);
        this.f147009a = null;
        this.f147013e = 0;
    }
}
