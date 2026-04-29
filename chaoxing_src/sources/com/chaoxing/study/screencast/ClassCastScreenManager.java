package com.chaoxing.study.screencast;

import ae.C0133a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.network.Status;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.bean.ScreenCastStatusResponseResult;
import com.chaoxing.study.screencast.controllerpanel.C24774e;
import com.chaoxing.study.screencast.controllerpanel.MediaData;
import com.chaoxing.webkit.WebLink;
import com.google.gson.C26863f;
import cu.C32300a;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import ie.C33967m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p961t9.C40262a;
import p968ts.C40349c;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import rs.C39607a;
import rs.C39608b;
import rs.InterfaceC39609c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ClassCastScreenManager {

    /* renamed from: d */
    public static final String f94007d = "screen_cast_url";

    /* renamed from: e */
    public static final String f94008e = "screenManager";

    /* renamed from: f */
    public static ClassCastScreenManager f94009f = null;

    /* renamed from: g */
    public static final int f94010g = -1;

    /* renamed from: h */
    public static final int f94011h = 0;

    /* renamed from: i */
    public static final int f94012i = 1;

    /* renamed from: a */
    public int f94013a = -1;

    /* renamed from: b */
    public CopyOnWriteArraySet<InterfaceC24745b> f94014b = new CopyOnWriteArraySet<>();

    /* renamed from: c */
    public boolean f94015c = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$a */
    public class C24716a implements InterfaceC39534f<String> {
        public C24716a() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
            C6335d.m22919d().mo22905d(ClassCastScreenManager.class.getName(), th2.getMessage());
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$a0 */
    public class C24717a0 implements InterfaceC39534f<String> {
        public C24717a0() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
            C6335d.m22919d().mo22905d(ClassCastScreenManager.class.getName(), th2.getMessage());
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
            C6335d.m22919d().mo22905d(ClassCastScreenManager.class.getName(), c39533e0.m160413a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$b */
    public class C24718b implements InterfaceC39534f<String> {
        public C24718b() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$b0 */
    public class C24719b0 implements InterfaceC39534f<String> {
        public C24719b0() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
            C6335d.m22919d().mo22905d(ClassCastScreenManager.class.getName(), th2.getMessage());
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
            C6335d.m22919d().mo22905d(ClassCastScreenManager.class.getName(), c39533e0.m160413a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$c */
    public class C24720c implements InterfaceC39534f<String> {
        public C24720c() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$d */
    public class C24721d implements InterfaceC39534f<String> {
        public C24721d() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$e */
    public class C24722e implements InterfaceC39534f<String> {
        public C24722e() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$f */
    public class C24723f implements InterfaceC39534f<String> {
        public C24723f() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$g */
    public class C24724g implements InterfaceC39534f<String> {
        public C24724g() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$h */
    public class C24725h implements InterfaceC39534f<String> {
        public C24725h() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$i */
    public class C24726i implements InterfaceC39534f<String> {
        public C24726i() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$j */
    public class C24727j implements InterfaceC39534f<String> {
        public C24727j() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$k */
    public class C24728k implements InterfaceC39534f<String> {
        public C24728k() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$l */
    public class C24729l implements InterfaceC39534f<String> {
        public C24729l() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$m */
    public class C24730m implements InterfaceC39534f<String> {
        public C24730m() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$n */
    public class C24731n implements InterfaceC39534f<String> {
        public C24731n() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$o */
    public class C24732o implements InterfaceC39534f<String> {
        public C24732o() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$p */
    public class C24733p implements InterfaceC39534f<String> {
        public C24733p() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$q */
    public class C24734q implements InterfaceC39534f<String> {
        public C24734q() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$r */
    public class C24735r implements InterfaceC39534f<String> {
        public C24735r() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$s */
    public class C24736s implements InterfaceC39534f<String> {
        public C24736s() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$t */
    public class C24737t implements InterfaceC39534f<String> {
        public C24737t() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$u */
    public class C24738u implements InterfaceC39534f<String> {
        public C24738u() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$v */
    public class C24739v implements InterfaceC39534f<String> {
        public C24739v() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$w */
    public class C24740w implements InterfaceC39534f<String> {
        public C24740w() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$x */
    public class C24741x implements InterfaceC39534f<String> {
        public C24741x() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> interfaceC39530d, Throwable th2) {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> interfaceC39530d, C39533e0<String> c39533e0) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$y */
    public class C24742y extends AbstractC33340c<ScreenCastStatusResponseResult> {
        public C24742y() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ScreenCastStatusResponseResult mo879a(ResponseBody responseBody) throws IOException {
            return (ScreenCastStatusResponseResult) C0133a.m637b(responseBody.string(), ScreenCastStatusResponseResult.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.ClassCastScreenManager$z */
    public class C24743z implements InterfaceC39534f {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24744a f94045a;

        /* renamed from: b */
        public final /* synthetic */ Context f94046b;

        public C24743z(InterfaceC24744a interfaceC24744a, Context context) {
            this.f94045a = interfaceC24744a;
            this.f94046b = context;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d interfaceC39530d, Throwable th2) {
            InterfaceC24744a interfaceC24744a = this.f94045a;
            if (interfaceC24744a != null) {
                interfaceC24744a.mo33693a(ClassCastScreenManager.this.f94013a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d interfaceC39530d, C39533e0 c39533e0) {
            InterfaceC24744a interfaceC24744a;
            if (c39533e0.m160417g()) {
                C32518b c32518b = new C32518b(Status.SUCCESS, 200, c39533e0.m160413a(), new Throwable());
                if (c32518b.m132375f()) {
                    InterfaceC24744a interfaceC24744a2 = this.f94045a;
                    if (interfaceC24744a2 != null) {
                        interfaceC24744a2.mo33694f();
                        return;
                    }
                    return;
                }
                if (c32518b.m132376g()) {
                    T t11 = c32518b.f125855c;
                    if (t11 != 0) {
                        ClassCastScreenManager.this.f94013a = ((ScreenCastStatusResponseResult) t11).getData();
                        ClassCastScreenManager.this.m101135s(this.f94046b);
                        if (ClassCastScreenManager.this.f94013a == 1) {
                            C40349c.m163836b().m163843i(this.f94046b);
                        }
                        InterfaceC24744a interfaceC24744a3 = this.f94045a;
                        if (interfaceC24744a3 != null) {
                            interfaceC24744a3.mo33693a(ClassCastScreenManager.this.f94013a);
                            return;
                        }
                        return;
                    }
                    InterfaceC24744a interfaceC24744a4 = this.f94045a;
                    if (interfaceC24744a4 != null) {
                        interfaceC24744a4.mo33693a(ClassCastScreenManager.this.f94013a);
                        return;
                    }
                    return;
                }
                if (c32518b.m132373d() && (interfaceC24744a = this.f94045a) != null) {
                    interfaceC24744a.onError(c32518b.f125856d.getMessage());
                    return;
                }
                return;
            }
            InterfaceC24744a interfaceC24744a5 = this.f94045a;
            if (interfaceC24744a5 != null) {
                interfaceC24744a5.mo33693a(ClassCastScreenManager.this.f94013a);
            }
        }
    }

    /* renamed from: D */
    public void m101099D(String str, int i11) {
        m101100E(str, i11, 0);
    }

    /* renamed from: P */
    public void m101111P(String str, long j11, int i11, int i12) {
        m101112Q(str, j11, i11, i12, 0, "");
    }

    /* renamed from: g */
    public static String m101092g(int i11, int i12, String str) {
        JSONObject jSONObject = new JSONObject();
        if (i11 != -1) {
            try {
                jSONObject.put("type", i11);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        if (!C33960f.m137129e(str)) {
            jSONObject.put("url", str);
        }
        jSONObject.put("opt", i12);
        return jSONObject.toString();
    }

    /* renamed from: h */
    public static ClassCastScreenManager m101093h() {
        if (f94009f == null) {
            synchronized (ClassCastScreenManager.class) {
                try {
                    if (f94009f == null) {
                        f94009f = new ClassCastScreenManager();
                    }
                } finally {
                }
            }
        }
        return f94009f;
    }

    /* renamed from: j */
    public static String m101095j(String str, int i11, boolean z11, int i12, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", i11);
            jSONObject.put("opt", 1);
            jSONObject.put("isoUnit", i12);
            jSONObject.put("isoFid", str2);
            C26863f c26863f = new C26863f();
            if (!C33960f.m137127c(str)) {
                if (i11 == 2 && z11) {
                    jSONObject.put("openInCurrent", 1);
                }
                c26863f.m108005G(str);
                jSONObject.put("urls", c26863f);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: A */
    public void m101096A(String str, int i11, int i12) {
        int i13 = this.f94013a;
        if (i13 == -1 || i13 != 1) {
            return;
        }
        String strM160793b = C39608b.m160793b();
        try {
            HashMap map = new HashMap();
            map.put("resType", "8");
            map.put("direction", i11 + "");
            map.put("courseId", str);
            if (i12 == 2) {
                map.put("controlMoveType", "1");
            }
            ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160803g(strM160793b, map).mo160392i(new C24736s());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: B */
    public void m101097B(String str, int i11) {
        int i12 = this.f94013a;
        if (i12 == -1 || i12 != 1) {
            return;
        }
        ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160807k(str, i11).mo160392i(new C24735r());
    }

    /* renamed from: C */
    public void m101098C(String str, int i11, int i12) {
        int i13 = this.f94013a;
        if (i13 == -1 || i13 != 1) {
            return;
        }
        String strM160793b = C39608b.m160793b();
        try {
            HashMap map = new HashMap();
            map.put("resType", "3");
            map.put("direction", i11 + "");
            map.put("uuid", str + "");
            if (i12 == 2) {
                map.put("controlMoveType", "1");
            }
            ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160803g(strM160793b, map).mo160392i(new C24730m());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: F */
    public void m101101F(String str, int i11, int i12) {
        int i13 = this.f94013a;
        if (i13 == -1 || i13 != 1) {
            return;
        }
        String strM160793b = C39608b.m160793b();
        try {
            HashMap map = new HashMap();
            map.put("resType", "9");
            map.put("direction", i11 + "");
            map.put("idCode", str);
            if (i12 == 2) {
                map.put("controlMoveType", "1");
            }
            ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160803g(strM160793b, map).mo160392i(new C24733p());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: H */
    public void m101103H(String str, String str2, int i11, int i12, int i13) {
        int i14 = this.f94013a;
        if (i14 == -1 || i14 != 1) {
            return;
        }
        ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160806j(C39608b.m160796e(str, str2, i11, i12, i13)).mo160392i(new C24739v());
    }

    /* renamed from: I */
    public void m101104I(String str) {
        int i11 = this.f94013a;
        if (i11 == -1 || i11 != 1) {
            return;
        }
        try {
            if (C33960f.m137127c(str)) {
                return;
            }
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("toScreen", 0);
            String strOptString = jSONObject.optString("toScreenUrl");
            if (iOptInt == 0) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject2.put("cmd", "toScreen");
            jSONObject3.put("opt", 1);
            jSONObject3.put("url", strOptString);
            jSONObject2.put("content", jSONObject3);
            map.put("data", jSONObject2.toString());
            ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160804h(map).mo160392i(new C24741x());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: J */
    public void m101105J(int i11, int i12, String str, String str2, int i13) {
        int i14 = this.f94013a;
        if (i14 == -1 || i14 != 1) {
            return;
        }
        String strM160793b = C39608b.m160793b();
        HashMap map = new HashMap();
        map.put("direction", i12 + "");
        map.put("resType", i11 + "");
        if (!C33960f.m137129e(str)) {
            map.put("percent", str);
        }
        if (i13 == 2) {
            map.put("controlMoveType", "1");
        }
        map.put("screenUrl", str2);
        ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160803g(strM160793b, map).mo160392i(new C24727j());
    }

    /* renamed from: N */
    public void m101109N(String str, int i11, int i12) {
        int i13 = this.f94013a;
        if (i13 == -1 || i13 != 1) {
            return;
        }
        String strM160793b = C39608b.m160793b();
        try {
            HashMap map = new HashMap();
            map.put("resType", 100);
            map.put("direction", i11 + "");
            map.put("teachingPlanId", str + "");
            if (i12 == 2) {
                map.put("controlMoveType", "1");
            }
            ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160803g(strM160793b, map).mo160392i(new C24731n());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: O */
    public void m101110O(HashMap<String, String> map) {
        int i11;
        if (map == null || map.isEmpty() || (i11 = this.f94013a) == -1 || i11 != 1) {
            return;
        }
        ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160802f(map).mo160392i(new C24724g());
    }

    /* renamed from: Q */
    public void m101112Q(String str, long j11, int i11, int i12, int i13, String str2) {
        int i14 = this.f94013a;
        if (i14 == -1 || i14 != 1) {
            return;
        }
        String strM160793b = C39608b.m160793b();
        try {
            HashMap map = new HashMap();
            map.put("resType", "6");
            map.put("direction", i11 + "");
            map.put("uuid", str);
            map.put("topicId", Long.valueOf(j11));
            map.put("isoUnit", Integer.valueOf(i13));
            map.put("isoFid", str2);
            if (i12 == 2) {
                map.put("controlMoveType", "1");
            }
            ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160803g(strM160793b, map).mo160392i(new C24732o());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: T */
    public void m101115T(Context context, String str, String str2, String str3, String str4, String str5) {
        try {
            int i11 = this.f94013a;
            if (i11 == -1 || i11 != 1) {
                return;
            }
            C24774e.m101290s().m101294o();
            String strM160794c = C39608b.m160794c();
            WebLink webLink = new WebLink();
            webLink.setUrl(strM160794c);
            webLink.setPostFields(m101130n(str, str2, str3, str4, str5, 3));
            webLink.setToolbarType(2);
            C32300a.m131644a().m131646b().mo4595a(context, webLink);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: U */
    public void m101116U(int i11, String str, String str2) {
        int i12 = this.f94013a;
        if (i12 == -1 || i12 != 1) {
            return;
        }
        String strM160793b = C39608b.m160793b();
        HashMap map = new HashMap();
        map.put("direction", i11 + "");
        if (!C33960f.m137129e(str)) {
            map.put("percent", str);
        }
        map.put("screenUrl", str2);
        ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160803g(strM160793b, map).mo160392i(new C24726i());
    }

    /* renamed from: V */
    public void m101117V(String str, int i11, int i12) {
        int i13 = this.f94013a;
        if (i13 == -1 || i13 != 1) {
            return;
        }
        String strM160793b = C39608b.m160793b();
        try {
            HashMap map = new HashMap();
            map.put("direction", i11 + "");
            if (i12 == 2) {
                map.put("controlMoveType", "1");
            }
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("data");
            Iterator itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String str2 = (String) itKeys.next();
                map.put(str2, jSONObjectOptJSONObject.optString(str2));
            }
            ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160803g(strM160793b, map).mo160392i(new C24729l());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: W */
    public void m101118W(InterfaceC24745b interfaceC24745b) {
        CopyOnWriteArraySet<InterfaceC24745b> copyOnWriteArraySet;
        if (interfaceC24745b == null || (copyOnWriteArraySet = this.f94014b) == null || copyOnWriteArraySet.isEmpty()) {
            return;
        }
        this.f94014b.remove(interfaceC24745b);
    }

    /* renamed from: Y */
    public void m101120Y(HashMap<String, Object> map) {
        try {
            int i11 = this.f94013a;
            if (i11 == -1 || i11 != 1) {
                return;
            }
            ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160804h(map).mo160392i(new C24738u());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Z */
    public void m101121Z(int i11) {
        this.f94013a = i11;
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: c */
    public void m101123c(LifecycleOwner lifecycleOwner, final InterfaceC24745b interfaceC24745b) {
        if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED || this.f94014b.contains(interfaceC24745b)) {
            return;
        }
        this.f94014b.add(interfaceC24745b);
        lifecycleOwner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.study.screencast.ClassCastScreenManager.29
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    ClassCastScreenManager.this.m101118W(interfaceC24745b);
                }
            }
        });
    }

    /* renamed from: d */
    public void m101124d(InterfaceC24745b interfaceC24745b) {
        if (this.f94014b.contains(interfaceC24745b)) {
            return;
        }
        this.f94014b.add(interfaceC24745b);
    }

    /* renamed from: e */
    public void m101125e() {
        CopyOnWriteArraySet<InterfaceC24745b> copyOnWriteArraySet = this.f94014b;
        if (copyOnWriteArraySet == null || copyOnWriteArraySet.isEmpty()) {
            return;
        }
        this.f94014b.clear();
    }

    /* renamed from: f */
    public void m101126f(Context context, String str) {
        if (this.f94013a == 0) {
            C33967m.m137196c(context.getApplicationContext(), f94008e);
        }
    }

    /* renamed from: k */
    public String m101127k(Context context) {
        String strM137208o = C33967m.m137208o(context.getApplicationContext(), f94008e, AccountManager.m97946E().m97969F().getPuid() + f94007d, "");
        if (TextUtils.isEmpty(strM137208o)) {
            return "";
        }
        try {
            Map map = (Map) C40262a.m163448a(strM137208o, Map.class);
            return (map == null || !map.containsKey("logoUrl")) ? "" : (String) map.get("logoUrl");
        } catch (Exception unused) {
            return strM137208o;
        }
    }

    /* renamed from: l */
    public final HashMap<String, String> m101128l(String str, String str2, int i11) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (C33960f.m137129e(str2)) {
            linkedHashMap.put("videoURL", str);
            linkedHashMap.put("mimeType", i11 + "");
            return linkedHashMap;
        }
        linkedHashMap.put("videoURL", str);
        linkedHashMap.put("name", str2);
        linkedHashMap.put("mimeType", i11 + "");
        return linkedHashMap;
    }

    /* renamed from: m */
    public int m101129m() {
        return this.f94013a;
    }

    /* renamed from: n */
    public final HashMap<String, String> m101130n(String str, String str2, String str3, String str4, String str5, int i11) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (C33960f.m137129e(str5)) {
            linkedHashMap.put("videoURL", str);
            linkedHashMap.put("mimeType", i11 + "");
            return linkedHashMap;
        }
        linkedHashMap.put("videoURL", str);
        linkedHashMap.put("hd", str2);
        linkedHashMap.put("sd", str3);
        linkedHashMap.put("md", str4);
        linkedHashMap.put("name", str5);
        linkedHashMap.put("mimeType", i11 + "");
        return linkedHashMap;
    }

    /* renamed from: p */
    public String m101132p(Context context) {
        String strM137208o = C33967m.m137208o(context.getApplicationContext(), f94008e, AccountManager.m97946E().m97969F().getPuid() + f94007d, "");
        if (TextUtils.isEmpty(strM137208o)) {
            return "";
        }
        try {
            Map map = (Map) C40262a.m163448a(strM137208o, Map.class);
            if (map != null && map.containsKey("url")) {
                return (String) map.get("url");
            }
        } catch (Exception unused) {
        }
        return strM137208o;
    }

    /* renamed from: q */
    public void m101133q(Context context, String str, String str2) {
        try {
            int i11 = this.f94013a;
            if (i11 == -1 || i11 != 1) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new MediaData(str, str2));
            C24774e.m101290s().m101301w(context, arrayList, 0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: r */
    public void m101134r(String str, String str2) {
        int i11 = this.f94013a;
        if (i11 == -1 || i11 != 1) {
            return;
        }
        try {
            ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160801e(str2, str).mo160392i(new C24737t());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: s */
    public void m101135s(Context context) {
        if (this.f94015c) {
            return;
        }
        this.f94015c = true;
        CopyOnWriteArraySet<InterfaceC24745b> copyOnWriteArraySet = this.f94014b;
        if (copyOnWriteArraySet != null && !copyOnWriteArraySet.isEmpty()) {
            Iterator<InterfaceC24745b> it = this.f94014b.iterator();
            while (it.hasNext()) {
                it.next().mo25595a(this.f94013a);
            }
        }
        if (this.f94013a == 0) {
            C33967m.m137196c(context.getApplicationContext(), f94008e);
        }
        this.f94015c = false;
    }

    /* renamed from: t */
    public void m101136t(int i11, String str, long j11, long j12, int i12, int i13) {
        int i14 = this.f94013a;
        if (i14 == -1 || i14 != 1) {
            return;
        }
        String strM160793b = C39608b.m160793b();
        HashMap map = new HashMap();
        map.put("resType", "10");
        map.put("direction", i12 + "");
        map.put("messageType", i11 + "");
        map.put("panelid", str);
        map.put("timeLong", j11 + "");
        map.put("atime", j12 + "");
        if (i13 == 2) {
            map.put("controlMoveType", "1");
        }
        ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160803g(strM160793b, map).mo160392i(new C24718b());
    }

    /* renamed from: u */
    public void m101137u(Context context, String str, int i11, String str2, long j11, long j12, int i12) {
        int i13 = this.f94013a;
        if (i13 == -1 || i13 != 1) {
            return;
        }
        HashMap map = new HashMap();
        map.put("panelid", str);
        map.put("messageType", i11 + "");
        map.put("puid", str2);
        map.put("timeLong", j11 + "");
        map.put("atime", j12 + "");
        map.put("opt", Integer.valueOf(i12));
        ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160797a(str, i11, str2, j11, j12, i12).mo160392i(new C24716a());
    }

    /* renamed from: v */
    public void m101138v(int i11) {
        int i12 = this.f94013a;
        if (i12 == -1 || i12 != 1) {
            return;
        }
        ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160806j(C39608b.m160795d(i11)).mo160392i(new C24740w());
    }

    /* renamed from: w */
    public void m101139w() {
        try {
            int i11 = this.f94013a;
            if (i11 == -1 || i11 != 1) {
                return;
            }
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cmd", "colsePPTLiveScreen");
            map.put("data", jSONObject.toString());
            ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160804h(map).mo160392i(new C24728k());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: x */
    public void m101140x(int i11) {
        int i12 = this.f94013a;
        if (i12 == -1 || i12 != 1) {
            return;
        }
        String strM160792a = C39608b.m160792a();
        HashMap map = new HashMap();
        map.put("jsonData", m101092g(i11, 0, ""));
        ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160803g(strM160792a, map).mo160392i(new C24720c());
    }

    /* renamed from: y */
    public void m101141y(int i11, String str) {
        int i12 = this.f94013a;
        if (i12 != -1 && i12 == 1 && i11 == 2) {
            try {
                if (C33960f.m137129e(str)) {
                    return;
                }
                String strM160792a = C39608b.m160792a();
                HashMap map = new HashMap();
                map.put("jsonData", m101092g(i11, 0, str));
                ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160803g(strM160792a, map).mo160392i(new C24721d());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: z */
    public void m101142z(String str, String str2, int i11, int i12, int i13) {
        int i14 = this.f94013a;
        if (i14 == -1 || i14 != 1) {
            return;
        }
        String strM160793b = C39608b.m160793b();
        try {
            HashMap map = new HashMap();
            map.put("resType", "4");
            map.put("direction", i12 + "");
            map.put("courseId", str);
            map.put("chapterId", str2);
            map.put("num", Integer.valueOf(i11));
            if (i13 == 2) {
                map.put("controlMoveType", "1");
            }
            ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160803g(strM160793b, map).mo160392i(new C24734q());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: i */
    public static String m101094i(String str, int i11, boolean z11) {
        return m101095j(str, i11, z11, 0, AccountManager.m97946E().m97969F().getFid());
    }

    /* renamed from: E */
    public void m101100E(String str, int i11, int i12) {
        int i13;
        if (!C33960f.m137127c(str) && (i13 = this.f94013a) != -1 && i13 == 1) {
            ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160798b(str, i11, i12).mo160392i(new C24723f());
        }
    }

    /* renamed from: G */
    public void m101102G(String str, int i11) {
        int i12;
        if (!C33960f.m137127c(str) && (i12 = this.f94013a) != -1 && i12 == 1) {
            ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160805i(str, i11).mo160392i(new C24725h());
        }
    }

    /* renamed from: K */
    public void m101106K(String str, int i11) {
        int i12;
        if (!C33960f.m137127c(str) && (i12 = this.f94013a) != -1 && i12 == 1) {
            HashMap map = new HashMap();
            map.put("jsonData", m101094i(str, i11, false));
            ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160803g(C39608b.m160792a(), map).mo160392i(new C24719b0());
        }
    }

    /* renamed from: L */
    public void m101107L(String str, int i11, boolean z11) {
        m101108M(str, i11, z11, 0, AccountManager.m97946E().m97969F().getFid());
    }

    /* renamed from: M */
    public void m101108M(String str, int i11, boolean z11, int i12, String str2) {
        int i13;
        if (!C33960f.m137127c(str) && (i13 = this.f94013a) != -1 && i13 == 1) {
            HashMap map = new HashMap();
            map.put("jsonData", m101095j(str, i11, z11, i12, str2));
            ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160803g(C39608b.m160792a(), map).mo160392i(new C24717a0());
        }
    }

    /* renamed from: R */
    public void m101113R(String str, long j11, int i11) {
        m101114S(str, j11, i11, 0, AccountManager.m97946E().m97969F().getFid());
    }

    /* renamed from: S */
    public void m101114S(String str, long j11, int i11, int i12, String str2) {
        int i13;
        if (!C33960f.m137127c(str) && (i13 = this.f94013a) != -1 && i13 == 1) {
            ((InterfaceC39609c) C32535s.m132431c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160808l(str, j11 + "", i11, i12, str2).mo160392i(new C24722e());
        }
    }

    /* renamed from: X */
    public void m101119X(Context context, String str) {
        C33967m.m137187A(context.getApplicationContext(), f94008e, AccountManager.m97946E().m97969F().getPuid() + f94007d, str);
    }

    /* renamed from: a0 */
    public void m101122a0(Context context, String str, boolean z11, int i11, InterfaceC24744a interfaceC24744a) {
        if (!C33960f.m137129e(str)) {
            C6518a.m23606k(context, str).m23623s();
        }
        HashMap map = new HashMap();
        if (!z11) {
            if (i11 == 1) {
                map.put("status", 0);
            } else {
                map.put("status", 1);
            }
        }
        ((InterfaceC39609c) C32535s.m132429a().m135176k(new C24742y()).m135168c(C39607a.m160788p(null)).m160426g(InterfaceC39609c.class)).m160800d(map).mo160392i(new C24743z(interfaceC24744a, context));
    }

    /* renamed from: o */
    public String m101131o(Context context) {
        return C33967m.m137208o(context.getApplicationContext(), f94008e, AccountManager.m97946E().m97969F().getPuid() + f94007d, "");
    }
}
