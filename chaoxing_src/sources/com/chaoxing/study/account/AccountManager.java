package com.chaoxing.study.account;

import ae.C0133a;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.SystemClock;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.study.account.PassportParams;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.account.model.AccountInfo;
import com.chaoxing.study.account.model.AccountInfoMerge;
import com.chaoxing.study.account.model.AccountPublic;
import com.chaoxing.study.account.model.Controlinfo;
import com.chaoxing.study.account.model.CxFanya;
import com.chaoxing.study.account.model.CxOpac;
import com.chaoxing.study.account.model.Mirror;
import com.chaoxing.study.account.model.MsAccount;
import com.chaoxing.study.account.model.MsInfo;
import com.chaoxing.study.account.model.UnitConfigInfo;
import com.chaoxing.study.account.model.UnitConfigInfoPublic;
import com.chaoxing.study.account.old.C24100a;
import com.chaoxing.study.account.old.CookieResetInfo;
import com.google.gson.Gson;
import de.C32517a;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33958d;
import ie.InterfaceC33966l;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import mt.C37812b;
import okhttp3.Cookie;
import okhttp3.HttpUrl;
import p045b9.C2920c;
import p045b9.InterfaceC2925h;
import p540e9.SharedPreferencesC32779b;
import p624he.C33625a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"RestrictedApi"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AccountManager {

    /* renamed from: A */
    public static final int f90550A = 0;

    /* renamed from: B */
    public static final int f90551B = 1;

    /* renamed from: C */
    public static final int f90552C = 2;

    /* renamed from: D */
    public static final int f90553D = 3;

    /* renamed from: E */
    public static final String f90554E = "guest";

    /* renamed from: F */
    public static final String f90555F = "";

    /* renamed from: G */
    public static final String f90556G = "";

    /* renamed from: H */
    public static final String f90557H = "";

    /* renamed from: I */
    public static AccountManager f90558I = null;

    /* renamed from: J */
    public static final String f90559J = "clearOldAccountData";

    /* renamed from: K */
    public static final String f90560K = "clean5";

    /* renamed from: L */
    public static final String f90561L = "deleteCookies";

    /* renamed from: z */
    public static final String f90562z = "AccountManager";

    /* renamed from: a */
    public Account f90563a;

    /* renamed from: b */
    public Account f90564b;

    /* renamed from: c */
    public MsAccount f90565c;

    /* renamed from: d */
    public Application f90566d;

    /* renamed from: e */
    public InterfaceC24059b f90567e;

    /* renamed from: f */
    public InterfaceC24073j f90568f;

    /* renamed from: j */
    public InterfaceC24075l f90572j;

    /* renamed from: l */
    public C24097n f90574l;

    /* renamed from: m */
    public boolean f90575m;

    /* renamed from: n */
    public boolean f90576n;

    /* renamed from: p */
    public InterfaceC24113y f90578p;

    /* renamed from: q */
    public InterfaceC24110v f90579q;

    /* renamed from: u */
    public boolean f90583u;

    /* renamed from: x */
    public Intent[] f90586x;

    /* renamed from: y */
    public PendingIntent f90587y;

    /* renamed from: o */
    public CopyOnWriteArrayList<InterfaceC24057a> f90577o = new CopyOnWriteArrayList<>();

    /* renamed from: r */
    public LinkedHashMap<LifecycleOwner, InterfaceC24101p> f90580r = new LinkedHashMap<>();

    /* renamed from: s */
    public LinkedHashMap<LifecycleOwner, InterfaceC24063d> f90581s = new LinkedHashMap<>();

    /* renamed from: t */
    public List<String> f90582t = new ArrayList();

    /* renamed from: v */
    public String f90584v = "1.0";

    /* renamed from: w */
    public final AtomicBoolean f90585w = new AtomicBoolean(false);

    /* renamed from: g */
    public C24108t f90569g = new C24108t();

    /* renamed from: h */
    public C24114z f90570h = new C24114z();

    /* renamed from: i */
    public C24076m f90571i = new C24076m();

    /* renamed from: k */
    public C24065e f90573k = new C24065e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.AccountManager$a */
    public class C24034a implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24101p f90604a;

        public C24034a(InterfaceC24101p interfaceC24101p) {
            this.f90604a = interfaceC24101p;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            this.f90604a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.AccountManager$b */
    public class C24035b implements InterfaceC33958d {
        public C24035b() {
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            AccountManager.this.m97963B0();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.AccountManager$c */
    public class C24036c implements InterfaceC33958d {
        public C24036c() {
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            AccountManager.this.m98041w();
            C24061c.m98072a(AccountManager.this.f90566d);
            AccountManager.this.m97990P0();
            C33625a.m135945c(null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.AccountManager$d */
    public class C24037d implements InterfaceC33958d {
        public C24037d() {
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            AccountManager.this.m97965C0();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.AccountManager$e */
    public class C24038e implements InterfaceC2925h {

        /* renamed from: a */
        public final /* synthetic */ Intent[] f90609a;

        @Override // p045b9.InterfaceC2925h
        /* renamed from: a */
        public void mo4110a(Activity activity) {
            try {
                if (AccountManager.this.f90586x != null && AccountManager.this.f90586x.length > 0) {
                    activity.startActivities(this.f90609a);
                }
            } finally {
                AccountManager.this.f90586x = null;
            }
        }

        public C24038e(Intent[] intentArr) {
            this.f90609a = intentArr;
        }

        @Override // p045b9.InterfaceC2925h
        /* renamed from: b */
        public void mo4111b(Activity activity) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.AccountManager$f */
    public class C24039f implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24070g0 f90611a;

        public C24039f(InterfaceC24070g0 interfaceC24070g0) {
            this.f90611a = interfaceC24070g0;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            InterfaceC24070g0 interfaceC24070g0 = this.f90611a;
            if (interfaceC24070g0 == null || !interfaceC24070g0.mo65079a(AccountManager.this.m97969F()) || AccountManager.this.m98012c0()) {
                return;
            }
            C24061c.m98082k(AccountManager.this.f90566d, new Gson().m107913D(AccountManager.this.m97969F()));
            AccountManager.this.m98046y0();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.AccountManager$g */
    public class C24040g implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24068f0 f90613a;

        public C24040g(InterfaceC24068f0 interfaceC24068f0) {
            this.f90613a = interfaceC24068f0;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            MsAccount msAccountM97999U;
            if (this.f90613a == null || (msAccountM97999U = AccountManager.this.m97999U()) == null || !this.f90613a.mo83585a(msAccountM97999U)) {
                return;
            }
            MsInfo msInfo = new MsInfo();
            msInfo.setWfwfid(msAccountM97999U.getWfwfid());
            C24061c.m98085n(AccountManager.this.f90566d, msAccountM97999U.getPuid(), C0133a.m642g(msInfo));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.AccountManager$h */
    public class C24041h implements InterfaceC33966l<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f90615a;

        public C24041h(String str) {
            this.f90615a = str;
        }

        @Override // ie.InterfaceC33966l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean run() throws Throwable {
            String[] strArrSplit = this.f90615a.split("\\.");
            if (strArrSplit.length >= 2) {
                if (Integer.parseInt(strArrSplit[0]) < 4) {
                    return Boolean.TRUE;
                }
                if (Integer.parseInt(strArrSplit[0]) == 4 && Integer.parseInt(strArrSplit[1]) < 1) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.AccountManager$i */
    public class C24042i implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24063d f90617a;

        public C24042i(InterfaceC24063d interfaceC24063d) {
            this.f90617a = interfaceC24063d;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            this.f90617a.mo89188a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.AccountManager$j */
    public class C24043j implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24057a f90619a;

        public C24043j(InterfaceC24057a interfaceC24057a) {
            this.f90619a = interfaceC24057a;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            this.f90619a.mo25592a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.AccountManager$k */
    public class C24044k implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24057a f90621a;

        public C24044k(InterfaceC24057a interfaceC24057a) {
            this.f90621a = interfaceC24057a;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            this.f90621a.mo31479d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.AccountManager$l */
    public class C24045l implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24057a f90623a;

        public C24045l(InterfaceC24057a interfaceC24057a) {
            this.f90623a = interfaceC24057a;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            this.f90623a.mo25594c();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.AccountManager$m */
    public class C24046m implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24057a f90625a;

        public C24046m(InterfaceC24057a interfaceC24057a) {
            this.f90625a = interfaceC24057a;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            this.f90625a.mo25593b();
        }
    }

    /* renamed from: o */
    public static AccountManager m97958o(Application application, InterfaceC24059b interfaceC24059b) {
        return m97959p(application, interfaceC24059b, null);
    }

    /* renamed from: A */
    public void m97960A(boolean z11) {
        m97962B(z11, null);
    }

    /* renamed from: I */
    public AccountInfoMerge m97975I(int i11) {
        return i11 == 1 ? m97973H(Account.ACCOUNT_KEY_OPAC) : i11 == 2 ? m97973H(Account.ACCOUNT_KEY_FANYA) : m97973H("");
    }

    /* renamed from: J */
    public String m97977J(int i11) {
        return i11 == 1 ? Account.ACCOUNT_KEY_OPAC : i11 == 2 ? Account.ACCOUNT_KEY_FANYA : "";
    }

    /* renamed from: J0 */
    public void m97978J0(String str) {
        this.f90579q = null;
        if (C33960f.m137137m(str)) {
            this.f90567e.mo98069i(str);
        }
    }

    /* renamed from: K0 */
    public void m97980K0(String str, int i11) {
        this.f90579q = null;
        if (C33960f.m137137m(str)) {
            this.f90567e.mo98068h(str, i11);
        }
    }

    /* renamed from: M0 */
    public void m97984M0(String str, LifecycleOwner lifecycleOwner, InterfaceC24110v interfaceC24110v) {
        m97982L0(str, 2, lifecycleOwner, interfaceC24110v);
    }

    @MainThread
    /* renamed from: O0 */
    public void m97988O0() {
        InterfaceC24059b interfaceC24059b;
        this.f90579q = null;
        if (m98013d0() || (interfaceC24059b = this.f90567e) == null) {
            return;
        }
        interfaceC24059b.mo98070l();
    }

    /* renamed from: P0 */
    public final void m97990P0() {
        this.f90564b = null;
        this.f90565c = null;
        this.f90564b = m97969F();
    }

    /* renamed from: U */
    public synchronized MsAccount m97999U() {
        Account accountM97969F;
        try {
            if (this.f90565c == null && (accountM97969F = m97969F()) != null) {
                MsInfo msInfoM98080i = C24061c.m98080i(this.f90566d, accountM97969F.getPuid());
                MsAccount msAccount = new MsAccount();
                this.f90565c = msAccount;
                msAccount.setWfwfid(msInfoM98080i.getWfwfid());
                this.f90565c.setFid(accountM97969F.getFid());
                this.f90565c.setPuid(accountM97969F.getPuid());
                this.f90565c.setNick(accountM97969F.getNick());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f90565c;
    }

    /* renamed from: Y */
    public synchronized void m98007Y() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f90582t);
        this.f90582t.clear();
        if (!arrayList.isEmpty()) {
            C33625a.m135947e("https://sso.chaoxing.com/", arrayList);
        }
    }

    /* renamed from: a0 */
    public boolean m98010a0() {
        return m98009Z(2);
    }

    /* renamed from: b0 */
    public boolean m98011b0() {
        return m98009Z(1);
    }

    /* renamed from: f0 */
    public boolean m98015f0() {
        return m98014e0(2);
    }

    /* renamed from: g0 */
    public boolean m98016g0() {
        return m98014e0(1);
    }

    /* renamed from: j0 */
    public boolean m98019j0(UnitConfigInfo unitConfigInfo) {
        Mirror mirror;
        if (unitConfigInfo == null || (mirror = unitConfigInfo.getMirror()) == null) {
            return false;
        }
        return C33960f.m137138n(mirror.getStatisticalWebDomain(), mirror.getPassport2Domain(), mirror.getCourseDomain(), mirror.getFanyaAppDomain(), mirror.getStudyStatisticalDomain(), mirror.getMoocDomain());
    }

    /* renamed from: l0 */
    public boolean m98022l0(UnitConfigInfo unitConfigInfo) {
        Mirror mirror;
        return (unitConfigInfo == null || (mirror = unitConfigInfo.getMirror()) == null || ((mirror.getMirroredDomain_mooc() != -1 || !m98019j0(unitConfigInfo)) && mirror.getMirroredDomain_mooc() != 1)) ? false : true;
    }

    /* renamed from: m0 */
    public boolean m98024m0(UnitConfigInfo unitConfigInfo) {
        Mirror mirror;
        if (unitConfigInfo == null || (mirror = unitConfigInfo.getMirror()) == null) {
            return false;
        }
        return mirror.getMirroredDomain_yunpan() == -1 || mirror.getMirroredDomain_yunpan() == 1;
    }

    /* renamed from: n0 */
    public boolean m98026n0(UnitConfigInfo unitConfigInfo) {
        Mirror mirror;
        return (unitConfigInfo == null || (mirror = unitConfigInfo.getMirror()) == null || mirror.getOpenPublicCourse() != 1) ? false : true;
    }

    /* renamed from: q */
    public void m98029q(int i11) {
        if (i11 == 1) {
            m98033s();
        } else if (i11 == 2) {
            m98031r();
        }
    }

    @MainThread
    /* renamed from: q0 */
    public void m98030q0(LifecycleOwner lifecycleOwner, String str, String str2, String str3, InterfaceC24103s interfaceC24103s) {
        m98032r0(lifecycleOwner, null, str, str2, str3, interfaceC24103s);
    }

    @MainThread
    /* renamed from: v0 */
    public void m98040v0(LifecycleOwner lifecycleOwner, String str, String str2, String str3, InterfaceC24103s interfaceC24103s) {
        m98042w0(lifecycleOwner, null, str, str2, str3, interfaceC24103s);
    }

    /* renamed from: x */
    public void m98043x() {
        this.f90579q = null;
    }

    /* renamed from: y */
    public final synchronized void m98045y() {
        SharedPreferencesC32779b.a aVarM133263g;
        String str;
        String strM642g;
        try {
            InterfaceC24073j interfaceC24073j = this.f90568f;
            if (interfaceC24073j != null) {
                this.f90584v = interfaceC24073j.mo65370a();
            }
            if (m98039v(this.f90584v)) {
                boolean z11 = false;
                if (!SharedPreferencesC32779b.m133260k(this.f90566d, f90559J).getBoolean(f90560K, false)) {
                    boolean z12 = true;
                    SharedPreferencesC32779b.m133260k(this.f90566d, f90559J).edit().putBoolean(f90560K, true).apply();
                    this.f90582t.clear();
                    this.f90583u = false;
                    if (C24061c.m98076e(this.f90566d) != null) {
                        if (C33625a.m135944b("https://sso.chaoxing.com/").size() <= 3) {
                            C24061c.m98073b(this.f90566d);
                            C24061c.m98072a(this.f90566d);
                            z11 = true;
                        }
                        z12 = z11;
                    } else {
                        List<String> listM98156b = C24100a.m98156b(this.f90566d);
                        if (listM98156b.size() > 3) {
                            this.f90582t.addAll(listM98156b);
                            this.f90583u = true;
                        }
                    }
                    C24100a.m98155a(this.f90566d);
                    if (!z12) {
                        return;
                    }
                    CookieResetInfo cookieResetInfo = new CookieResetInfo();
                    try {
                        File file = new File("/data/data/com.chaoxing.mobile/app_webview/Cookies");
                        boolean zExists = file.exists();
                        cookieResetInfo.setCookiesExist(zExists);
                        cookieResetInfo.setCookiesCanRead(file.canRead());
                        cookieResetInfo.setCookiesCanWrite(file.canWrite());
                        File file2 = new File("/data/data/com.chaoxing.mobile/app_webview/Cookies-journal");
                        boolean zExists2 = file2.exists();
                        cookieResetInfo.setCookiesJournalExist(zExists2);
                        if (zExists) {
                            cookieResetInfo.setCookiesDeleted(file.delete());
                        }
                        if (zExists2) {
                            cookieResetInfo.setCookiesJournalDeleted(file2.delete());
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        cookieResetInfo.setTime(jCurrentTimeMillis);
                        cookieResetInfo.setDate(new SimpleDateFormat("yyyy/MM/dd HH:mm:ss").format(new Date(jCurrentTimeMillis)));
                        aVarM133263g = SharedPreferencesC32779b.m133260k(this.f90566d, f90559J).edit();
                        str = f90561L;
                        strM642g = C0133a.m642g(cookieResetInfo);
                    } catch (Throwable th2) {
                        try {
                            th2.printStackTrace();
                            aVarM133263g = SharedPreferencesC32779b.m133260k(this.f90566d, f90559J).edit();
                            str = f90561L;
                            strM642g = C0133a.m642g(cookieResetInfo);
                        } catch (Throwable th3) {
                            SharedPreferencesC32779b.m133260k(this.f90566d, f90559J).edit().putString(f90561L, C0133a.m642g(cookieResetInfo)).apply();
                            throw th3;
                        }
                    }
                    aVarM133263g.putString(str, strM642g).apply();
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: z */
    public void m98047z() {
        m97960A(true);
    }

    /* renamed from: E */
    public static AccountManager m97946E() {
        return f90558I;
    }

    /* renamed from: p */
    public static AccountManager m97959p(Application application, InterfaceC24059b interfaceC24059b, InterfaceC24073j interfaceC24073j) {
        if (f90558I == null) {
            synchronized (AccountManager.class) {
                try {
                    if (f90558I == null) {
                        AccountManager accountManager = new AccountManager(application, interfaceC24059b, interfaceC24073j);
                        f90558I = accountManager;
                        accountManager.m98045y();
                    }
                } finally {
                }
            }
        }
        return f90558I;
    }

    @MainThread
    /* renamed from: A0 */
    public void m97961A0() {
        Iterator<InterfaceC24057a> it = this.f90577o.iterator();
        while (it.hasNext()) {
            InterfaceC24057a next = it.next();
            if (next != null) {
                SystemClock.elapsedRealtime();
                C33968n.m137221b(new C24043j(next));
            }
        }
    }

    /* renamed from: B */
    public void m97962B(boolean z11, String str) {
        if (C24061c.m98076e(this.f90566d) != null || this.f90583u) {
            this.f90583u = false;
            if (this.f90568f != null && m98039v(this.f90584v) && C33625a.m135944b("https://sso.chaoxing.com/").size() <= 3) {
                this.f90567e.mo88058c();
                return;
            }
            this.f90571i.mo88059d();
            if (!m98017h0()) {
                synchronized (AccountManager.class) {
                    try {
                        if (!m98017h0()) {
                            m97994R0(true);
                            C24097n c24097n = new C24097n(this.f90566d, this.f90571i, 1);
                            this.f90574l = c24097n;
                            c24097n.m98150b(z11);
                            this.f90573k.m98088b(this.f90574l, this.f90567e.getDeviceInfo(), str);
                        }
                    } finally {
                    }
                }
            }
            C24097n c24097n2 = this.f90574l;
            if (c24097n2 == null || !z11) {
                return;
            }
            c24097n2.m98150b(true);
        }
    }

    @MainThread
    /* renamed from: B0 */
    public void m97963B0() {
        Iterator<InterfaceC24057a> it = this.f90577o.iterator();
        while (it.hasNext()) {
            InterfaceC24057a next = it.next();
            if (next != null) {
                C33968n.m137221b(new C24045l(next));
            }
        }
    }

    /* renamed from: C */
    public void m97964C() {
        for (InterfaceC24101p interfaceC24101p : this.f90580r.values()) {
            if (interfaceC24101p != null) {
                C33968n.m137221b(new C24034a(interfaceC24101p));
            }
        }
        this.f90580r.clear();
    }

    @MainThread
    /* renamed from: C0 */
    public void m97965C0() {
        Iterator<InterfaceC24057a> it = this.f90577o.iterator();
        while (it.hasNext()) {
            InterfaceC24057a next = it.next();
            if (next != null) {
                C33968n.m137221b(new C24046m(next));
            }
        }
    }

    /* renamed from: F */
    public Account m97969F() {
        if (this.f90564b == null) {
            this.f90564b = C24061c.m98076e(this.f90566d);
        }
        if (this.f90564b == null) {
            this.f90564b = m97987O();
        }
        return this.f90564b;
    }

    /* renamed from: G */
    public AccountPublic m97971G() {
        AccountPublic accountPublic = new AccountPublic();
        if (!m98012c0()) {
            Account accountM97969F = m97969F();
            accountPublic.setName(accountM97969F.getName());
            accountPublic.setNick(accountM97969F.getNick());
            accountPublic.setDept(accountM97969F.getDept());
            accountPublic.setPic(accountM97969F.getPic());
            accountPublic.setSex(accountM97969F.getSex());
            accountPublic.setSchoolname(accountM97969F.getSchoolname());
            accountPublic.setRoleid(accountM97969F.getRoleid());
            accountPublic.setDxfid(accountM97969F.getDxfid());
            accountPublic.setFid(accountM97969F.getFid());
            accountPublic.setInvitecode(accountM97969F.getInvitecode());
            accountPublic.setPuid(accountM97969F.getPuid());
            accountPublic.setUid(accountM97969F.getUid());
            accountPublic.setUname(accountM97969F.getUname());
            accountPublic.setOpenid4(accountM97969F.getOpenid4());
            accountPublic.setOpenid4dxfid(accountM97969F.getOpenid4dxfid());
            accountPublic.setOpenid4fid(accountM97969F.getOpenid4fid());
            ArrayList arrayList = new ArrayList();
            List<UnitConfigInfo> unitConfigInfos = accountM97969F.getUnitConfigInfos();
            if (unitConfigInfos != null) {
                for (UnitConfigInfo unitConfigInfo : unitConfigInfos) {
                    UnitConfigInfoPublic unitConfigInfoPublic = new UnitConfigInfoPublic();
                    unitConfigInfoPublic.setFid(unitConfigInfo.getFid());
                    unitConfigInfoPublic.setSchoolname(unitConfigInfo.getSchoolname());
                    unitConfigInfoPublic.setUname(unitConfigInfo.getUname());
                    arrayList.add(unitConfigInfoPublic);
                }
            }
            accountPublic.setUnitConfigInfos(arrayList);
        }
        return accountPublic;
    }

    @MainThread
    /* renamed from: G0 */
    public void m97972G0(InterfaceC24057a interfaceC24057a) {
        this.f90577o.remove(interfaceC24057a);
    }

    /* renamed from: H */
    public AccountInfoMerge m97973H(String str) {
        AccountInfo accountInfo;
        CxFanya cx_fanya;
        CxOpac cx_opac;
        AccountInfoMerge accountInfoMerge = new AccountInfoMerge();
        if (!m98012c0()) {
            if (C33960f.m137127c(str)) {
                accountInfoMerge.setJsonString(new Gson().m107913D(m97969F()));
                return accountInfoMerge;
            }
            if (Objects.equals(str, Account.ACCOUNT_KEY_OPAC)) {
                AccountInfo accountInfo2 = m97969F().getAccountInfo();
                if (accountInfo2 != null && (cx_opac = accountInfo2.getCx_opac()) != null) {
                    accountInfoMerge.setId(cx_opac.getLoginId());
                    accountInfoMerge.setBoundUrl(cx_opac.getBoundUrl());
                    accountInfoMerge.setLoginUrl(cx_opac.getLoginUrl());
                    accountInfoMerge.setTipTitle(cx_opac.getTiptitle());
                    accountInfoMerge.setTipUname(cx_opac.getTipuname());
                    accountInfoMerge.setTipPwd(cx_opac.getTippwd());
                    accountInfoMerge.setJsonString(C0133a.m642g(cx_opac));
                    return accountInfoMerge;
                }
            } else if (Objects.equals(str, Account.ACCOUNT_KEY_FANYA) && (accountInfo = m97969F().getAccountInfo()) != null && (cx_fanya = accountInfo.getCx_fanya()) != null) {
                accountInfoMerge.setId(cx_fanya.getLoginId());
                accountInfoMerge.setBoundUrl(cx_fanya.getBoundUrl());
                accountInfoMerge.setLoginUrl(cx_fanya.getLoginUrl());
                accountInfoMerge.setTipTitle(cx_fanya.getTiptitle());
                accountInfoMerge.setTipUname(cx_fanya.getTipuname());
                accountInfoMerge.setTipPwd(cx_fanya.getTippwd());
                accountInfoMerge.setJsonString(new Gson().m107913D(cx_fanya));
            }
        }
        return accountInfoMerge;
    }

    @MainThread
    /* renamed from: H0 */
    public void m97974H0(LifecycleOwner lifecycleOwner) {
        this.f90581s.remove(lifecycleOwner);
    }

    /* renamed from: I0 */
    public void m97976I0() {
        String deviceInfo = this.f90567e.getDeviceInfo();
        if (deviceInfo == null) {
            deviceInfo = "";
        }
        m97962B(false, HttpUrl.parse(InterfaceC24071h.f90660e).newBuilder().addQueryParameter("puid", m97969F().getPuid()).addQueryParameter("hddInfo", deviceInfo).addQueryParameter(C37812b.f139587j, deviceInfo.length() + "").build().toString());
    }

    /* renamed from: K */
    public InterfaceC24059b m97979K() {
        return this.f90567e;
    }

    /* renamed from: L */
    public int m97981L(String str) {
        if (Objects.equals(str, Account.ACCOUNT_KEY_OPAC)) {
            return 1;
        }
        return Objects.equals(str, Account.ACCOUNT_KEY_FANYA) ? 2 : 0;
    }

    /* renamed from: L0 */
    public void m97982L0(String str, int i11, LifecycleOwner lifecycleOwner, final InterfaceC24110v interfaceC24110v) {
        if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED || C33960f.m137127c(str)) {
            return;
        }
        this.f90579q = interfaceC24110v;
        lifecycleOwner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.study.account.AccountManager.11
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    if (AccountManager.this.f90579q == interfaceC24110v) {
                        AccountManager.this.f90579q = null;
                    }
                    lifecycleOwner2.getLifecycle().removeObserver(this);
                }
            }
        });
        this.f90567e.mo98068h(str, i11);
    }

    /* renamed from: M */
    public InterfaceC24075l m97983M() {
        return this.f90572j;
    }

    /* renamed from: N0 */
    public void m97986N0(LifecycleOwner lifecycleOwner, String str, String str2, String str3, final InterfaceC24113y interfaceC24113y) {
        if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        this.f90578p = interfaceC24113y;
        lifecycleOwner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.study.account.AccountManager.8
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    if (AccountManager.this.f90578p == interfaceC24113y) {
                        AccountManager.this.f90578p = null;
                    }
                    lifecycleOwner2.getLifecycle().removeObserver(this);
                }
            }
        });
        this.f90570h.mo65116a();
        this.f90573k.m98092f(str, str2, str3, new C24058a0(this.f90566d, this.f90570h));
    }

    /* renamed from: O */
    public final Account m97987O() {
        if (this.f90563a == null) {
            Account account = new Account();
            this.f90563a = account;
            account.setUid("");
            this.f90563a.setPuid("");
            this.f90563a.setFid("");
            this.f90563a.setName("guest");
        }
        return this.f90563a;
    }

    /* renamed from: Q */
    public long m97991Q() {
        return C24061c.m98081j(this.f90566d);
    }

    /* renamed from: Q0 */
    public void m97992Q0(long j11) {
        AlarmManager alarmManager = (AlarmManager) this.f90566d.getSystemService(NotificationCompat.CATEGORY_ALARM);
        PendingIntent pendingIntent = this.f90587y;
        if (pendingIntent != null) {
            alarmManager.cancel(pendingIntent);
            this.f90587y = null;
        }
        this.f90587y = PendingIntent.getBroadcast(this.f90566d, 0, new Intent(this.f90566d, (Class<?>) LoginAlarmReceiver.class), 0);
        alarmManager.set(3, SystemClock.elapsedRealtime() + j11, this.f90587y);
    }

    /* renamed from: R */
    public C24108t m97993R() {
        return this.f90569g;
    }

    /* renamed from: R0 */
    public void m97994R0(boolean z11) {
        this.f90575m = z11;
    }

    /* renamed from: S */
    public Intent m97995S() {
        InterfaceC24059b interfaceC24059b = this.f90567e;
        if (interfaceC24059b != null) {
            return interfaceC24059b.mo88065m();
        }
        return null;
    }

    /* renamed from: S0 */
    public void m97996S0(@NonNull String str) {
        this.f90573k.m98089c(str, this.f90567e.getDeviceInfo(), new C24109u(this.f90566d, this.f90569g));
    }

    /* renamed from: T0 */
    public void m97998T0(LifecycleOwner lifecycleOwner, String str, InterfaceC24103s interfaceC24103s) {
        PassportParams passportParams = new PassportParams();
        passportParams.loginBy = 1;
        PassportParams.Params2 params2 = new PassportParams.Params2();
        params2.cookies = str;
        passportParams.params2 = params2;
        m98028p0(lifecycleOwner, passportParams, interfaceC24103s);
    }

    /* renamed from: U0 */
    public void m98000U0(LifecycleOwner lifecycleOwner, String str, InterfaceC24103s interfaceC24103s) {
        PassportParams passportParams = new PassportParams();
        passportParams.loginBy = 2;
        PassportParams.Params3 params3 = new PassportParams.Params3();
        params3.switchInfo = str;
        passportParams.params3 = params3;
        m98028p0(lifecycleOwner, passportParams, interfaceC24103s);
    }

    /* renamed from: V */
    public InterfaceC24113y m98001V() {
        return this.f90578p;
    }

    /* renamed from: V0 */
    public void m98002V0(LifecycleOwner lifecycleOwner, Map<String, String> map, InterfaceC24103s interfaceC24103s) {
        if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED || m98017h0()) {
            return;
        }
        this.f90579q = null;
        lifecycleOwner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.study.account.AccountManager.9
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    lifecycleOwner2.getLifecycle().removeObserver(this);
                }
            }
        });
        if (m98017h0()) {
            return;
        }
        synchronized (AccountManager.class) {
            try {
                if (!m98017h0()) {
                    this.f90569g.mo66600d();
                    m97994R0(true);
                    C33625a.m135945c(null);
                    this.f90569g.m98165i(interfaceC24103s);
                    this.f90573k.m98093g(map, this.f90567e.getDeviceInfo(), new C24112x(this.f90566d, this.f90569g));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: W */
    public final String m98003W() {
        StringBuilder sb2 = new StringBuilder();
        try {
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                sb2.append(stackTraceElement.toString());
                sb2.append("\n");
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return sb2.toString();
    }

    /* renamed from: W0 */
    public void m98004W0(InterfaceC24068f0 interfaceC24068f0) {
        C33968n.m137221b(new C24040g(interfaceC24068f0));
    }

    /* renamed from: X */
    public void m98005X(LifecycleOwner lifecycleOwner, final InterfaceC24075l interfaceC24075l) {
        if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        this.f90572j = interfaceC24075l;
        lifecycleOwner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.study.account.AccountManager.22
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    AccountManager accountManager = AccountManager.this;
                    if (accountManager.f90572j == interfaceC24075l) {
                        accountManager.f90572j = null;
                        lifecycleOwner2.getLifecycle().removeObserver(this);
                    }
                }
            }
        });
    }

    /* renamed from: X0 */
    public void m98006X0(InterfaceC24070g0 interfaceC24070g0) {
        C33968n.m137221b(new C24039f(interfaceC24070g0));
    }

    @MainThread
    /* renamed from: Y0 */
    public void m98008Y0(LifecycleOwner lifecycleOwner, final InterfaceC24110v interfaceC24110v) {
        if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        if (!m98013d0()) {
            this.f90579q = interfaceC24110v;
            lifecycleOwner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.study.account.AccountManager.10
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        if (AccountManager.this.f90579q == interfaceC24110v) {
                            AccountManager.this.f90579q = null;
                        }
                        lifecycleOwner2.getLifecycle().removeObserver(this);
                    }
                }
            });
            this.f90567e.mo98070l();
        } else {
            this.f90579q = null;
            if (interfaceC24110v != null) {
                interfaceC24110v.mo30046a();
            }
        }
    }

    /* renamed from: d0 */
    public boolean m98013d0() {
        Account accountM98076e;
        if (this.f90576n) {
            return true;
        }
        String strM98079h = C24061c.m98079h(this.f90566d);
        if (C33960f.m137137m(strM98079h) && (accountM98076e = C24061c.m98076e(this.f90566d)) != null && Objects.equals(accountM98076e.getPuid(), strM98079h)) {
            this.f90576n = true;
        }
        return this.f90576n;
    }

    /* renamed from: h0 */
    public boolean m98017h0() {
        return this.f90575m;
    }

    @MainThread
    /* renamed from: l */
    public void m98021l(@Nullable final LifecycleOwner lifecycleOwner, final InterfaceC24057a interfaceC24057a) {
        if (interfaceC24057a == null) {
            return;
        }
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.study.account.AccountManager.2
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        AccountManager.this.m97972G0(interfaceC24057a);
                        lifecycleOwner.getLifecycle().removeObserver(this);
                    }
                }
            });
        }
        this.f90577o.add(interfaceC24057a);
    }

    @MainThread
    /* renamed from: m */
    public void m98023m(final LifecycleOwner lifecycleOwner, InterfaceC24063d interfaceC24063d) {
        if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED || interfaceC24063d == null) {
            return;
        }
        if (!this.f90581s.containsKey(lifecycleOwner)) {
            lifecycleOwner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.study.account.AccountManager.20
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        AccountManager.this.m97974H0(lifecycleOwner);
                        lifecycleOwner.getLifecycle().removeObserver(this);
                    }
                }
            });
        }
        this.f90581s.put(lifecycleOwner, interfaceC24063d);
    }

    /* renamed from: n */
    public void m98025n(LifecycleOwner lifecycleOwner, InterfaceC24101p interfaceC24101p) {
        if (lifecycleOwner == null || interfaceC24101p == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        this.f90580r.put(lifecycleOwner, interfaceC24101p);
        lifecycleOwner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.study.account.AccountManager.12
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    AccountManager.this.f90580r.remove(lifecycleOwner2);
                    lifecycleOwner2.getLifecycle().removeObserver(this);
                }
            }
        });
    }

    /* renamed from: p0 */
    public final void m98028p0(LifecycleOwner lifecycleOwner, PassportParams passportParams, InterfaceC24103s interfaceC24103s) {
        if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED || m98017h0()) {
            return;
        }
        lifecycleOwner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.study.account.AccountManager.7
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    lifecycleOwner2.getLifecycle().removeObserver(this);
                    AccountManager.this.f90569g.m98165i(null);
                }
            }
        });
        if (m98017h0()) {
            return;
        }
        synchronized (AccountManager.class) {
            try {
                if (!m98017h0()) {
                    m97994R0(true);
                    C33625a.m135945c(null);
                    this.f90569g.m98165i(interfaceC24103s);
                    this.f90569g.mo66600d();
                    int i11 = passportParams.loginBy;
                    if (i11 == 0) {
                        C24065e c24065e = this.f90573k;
                        String str = passportParams.fid;
                        String str2 = passportParams.account;
                        c24065e.m98090d(str, str2, passportParams.countryCode, passportParams.password, passportParams.loginType, new C24112x(this.f90566d, this.f90569g, str2));
                    } else if (i11 == 1) {
                        ArrayList arrayList = new ArrayList();
                        String str3 = passportParams.params2.cookies;
                        String[] strArrSplit = str3 != null ? str3.split(";") : null;
                        HttpUrl httpUrl = HttpUrl.parse("https://sso.chaoxing.com/");
                        if (strArrSplit != null) {
                            for (String str4 : strArrSplit) {
                                arrayList.add(Cookie.parse(httpUrl, str4));
                            }
                        }
                        new C32517a().mo132363a(httpUrl, arrayList);
                        PassportResult passportResult = new PassportResult();
                        passportResult.setUrl(InterfaceC24071h.f90660e);
                        m98034s0(passportResult);
                    } else if (i11 == 2) {
                        this.f90573k.m98091e(passportParams.params3.switchInfo, new C24111w(this.f90566d, this.f90569g));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: r */
    public void m98031r() {
        InterfaceC24059b interfaceC24059b = this.f90567e;
        if (interfaceC24059b != null) {
            interfaceC24059b.mo88063j(null, C24072i.m98104a());
        }
    }

    @MainThread
    /* renamed from: r0 */
    public void m98032r0(LifecycleOwner lifecycleOwner, @Nullable String str, String str2, String str3, String str4, InterfaceC24103s interfaceC24103s) {
        PassportParams passportParams = new PassportParams();
        passportParams.fid = str;
        passportParams.account = str2;
        passportParams.countryCode = str3;
        passportParams.password = str4;
        passportParams.loginType = 1;
        m98028p0(lifecycleOwner, passportParams, interfaceC24103s);
    }

    /* renamed from: s */
    public void m98033s() {
        InterfaceC24059b interfaceC24059b = this.f90567e;
        if (interfaceC24059b != null) {
            interfaceC24059b.mo88063j(null, C24072i.m98105b(m97969F().getFid()));
        }
    }

    /* renamed from: s0 */
    public void m98034s0(PassportResult passportResult) {
        this.f90573k.m98089c(passportResult.getUrl(), this.f90567e.getDeviceInfo(), new C24109u(this.f90566d, this.f90569g));
    }

    /* renamed from: t */
    public void m98035t() {
        AlarmManager alarmManager = (AlarmManager) this.f90566d.getSystemService(NotificationCompat.CATEGORY_ALARM);
        PendingIntent pendingIntent = this.f90587y;
        if (pendingIntent != null) {
            alarmManager.cancel(pendingIntent);
            this.f90587y = null;
        }
    }

    /* renamed from: u */
    public void m98037u(String str, int i11) {
        this.f90571i.mo88059d();
        if (m98017h0()) {
            return;
        }
        synchronized (AccountManager.class) {
            try {
                if (!m98017h0()) {
                    m97994R0(true);
                    this.f90573k.m98087a(str, this.f90567e.getDeviceInfo(), new C24098o(this.f90566d, this.f90571i, i11));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: w */
    public void m98041w() {
        C24061c.m98073b(this.f90566d);
        this.f90576n = false;
    }

    @MainThread
    /* renamed from: w0 */
    public void m98042w0(LifecycleOwner lifecycleOwner, @Nullable String str, String str2, String str3, String str4, InterfaceC24103s interfaceC24103s) {
        PassportParams passportParams = new PassportParams();
        passportParams.account = str2;
        passportParams.countryCode = str3;
        passportParams.password = str4;
        passportParams.loginType = 2;
        m98028p0(lifecycleOwner, passportParams, interfaceC24103s);
    }

    @MainThread
    /* renamed from: y0 */
    public final void m98046y0() {
        Iterator it = new LinkedHashMap(this.f90581s).entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC24063d interfaceC24063d = (InterfaceC24063d) ((Map.Entry) it.next()).getValue();
            if (interfaceC24063d != null) {
                C33968n.m137221b(new C24042i(interfaceC24063d));
            }
        }
    }

    @MainThread
    /* renamed from: z0 */
    public void m98048z0() {
        Iterator<InterfaceC24057a> it = this.f90577o.iterator();
        while (it.hasNext()) {
            InterfaceC24057a next = it.next();
            if (next != null) {
                SystemClock.elapsedRealtime();
                C33968n.m137221b(new C24044k(next));
            }
        }
    }

    public AccountManager(Application application, InterfaceC24059b interfaceC24059b, InterfaceC24073j interfaceC24073j) {
        this.f90566d = application;
        this.f90567e = interfaceC24059b;
        this.f90568f = interfaceC24073j;
    }

    /* renamed from: D */
    public void m97966D(Intent[] intentArr) {
        Activity activityM4106q;
        m98044x0();
        if (new C2920c().m4107r()) {
            this.f90586x = intentArr;
            if (this.f90585w.compareAndSet(false, true)) {
                C2920c.m4101o(null, new C24038e(intentArr));
                return;
            }
            return;
        }
        if (intentArr != null && intentArr.length > 0 && (activityM4106q = new C2920c().m4106q()) != null) {
            activityM4106q.startActivities(intentArr);
        }
    }

    /* renamed from: D0 */
    public void m97967D0(Account account) {
        C6335d.m22919d().mo22905d(f90562z, "login success");
        m97946E().m97964C();
        if (account.getUnitConfigInfo() == null) {
            account.setUnitConfigInfo(new UnitConfigInfo());
        }
        if (account.getAccountInfo() == null) {
            account.setAccountInfo(new AccountInfo());
        }
        if (account.getAccountInfo().getCx_fanya() == null) {
            account.getAccountInfo().setCx_fanya(new CxFanya());
        }
        if (account.getControlinfo() == null) {
            account.setControlinfo(new Controlinfo());
        }
        C24061c.m98082k(this.f90566d, C0133a.m642g(account));
        C24061c.m98083l(this.f90566d, account.getPuid());
        m97990P0();
        m97946E().m97994R0(false);
        m98048z0();
        C6335d.m22919d().mo22905d(f90562z, "login completed");
        InterfaceC24110v interfaceC24110v = this.f90579q;
        if (interfaceC24110v != null) {
            interfaceC24110v.mo30046a();
        }
        this.f90579q = null;
    }

    /* renamed from: E0 */
    public void m97968E0(Account account) {
        Account account2;
        C6335d.m22919d().mo22905d(f90562z, "login success");
        m97946E().m97964C();
        if (account.getUnitConfigInfo() == null) {
            account.setUnitConfigInfo(new UnitConfigInfo());
        }
        if (account.getAccountInfo() == null) {
            account.setAccountInfo(new AccountInfo());
        }
        if (account.getAccountInfo().getCx_fanya() == null) {
            account.getAccountInfo().setCx_fanya(new CxFanya());
        }
        if (account.getControlinfo() == null) {
            account.setControlinfo(new Controlinfo());
        }
        if (account.getClientId() == null && (account2 = this.f90564b) != null) {
            account.setClientId(account2.getClientId());
        }
        C24061c.m98082k(this.f90566d, C0133a.m642g(account));
        C24061c.m98083l(this.f90566d, account.getPuid());
        m97990P0();
        m97946E().m97994R0(false);
        m97961A0();
        C6335d.m22919d().mo22905d(f90562z, "login completed");
        InterfaceC24110v interfaceC24110v = this.f90579q;
        if (interfaceC24110v != null) {
            interfaceC24110v.mo30046a();
        }
        this.f90579q = null;
    }

    /* renamed from: F0 */
    public boolean m97970F0(String str) {
        List<UnitConfigInfo> unitConfigInfos = m97969F().getUnitConfigInfos();
        if (unitConfigInfos != null && !unitConfigInfos.isEmpty()) {
            for (UnitConfigInfo unitConfigInfo : unitConfigInfos) {
                if (Objects.equals(str, unitConfigInfo.getFid() + "") && m98026n0(unitConfigInfo)) {
                    return true;
                }
            }
            return false;
        }
        return m98026n0(m97969F().getUnitConfigInfo());
    }

    /* renamed from: N */
    public String m97985N(String str) {
        if (C33960f.m137127c(str)) {
            return "";
        }
        List<UnitConfigInfo> unitConfigInfos = m97969F().getUnitConfigInfos();
        if (unitConfigInfos != null && !unitConfigInfos.isEmpty()) {
            for (UnitConfigInfo unitConfigInfo : unitConfigInfos) {
                if (Objects.equals(str, unitConfigInfo.getFid() + "")) {
                    String webCourseUrl = unitConfigInfo.getWebCourseUrl();
                    if (C33960f.m137137m(webCourseUrl)) {
                        return webCourseUrl;
                    }
                }
            }
            return "";
        }
        return m97969F().getUnitConfigInfo().getWebCourseUrl();
    }

    /* renamed from: P */
    public String m97989P() {
        if (!m98012c0()) {
            Account accountM97969F = m97969F();
            if (accountM97969F.getMaintype() == 1) {
                return accountM97969F.getEmail();
            }
            if (accountM97969F.getMaintype() == 2) {
                return accountM97969F.getPhone();
            }
            if (C33960f.m137137m(accountM97969F.getUname())) {
                return accountM97969F.getUname();
            }
            if (C33960f.m137137m(accountM97969F.getEmail())) {
                return accountM97969F.getEmail();
            }
            if (C33960f.m137137m(accountM97969F.getPhone())) {
                return accountM97969F.getPhone();
            }
            return "";
        }
        return "";
    }

    /* renamed from: T */
    public UnitConfigInfo m97997T() {
        List<UnitConfigInfo> unitConfigInfos = m97969F().getUnitConfigInfos();
        if (unitConfigInfos != null && !unitConfigInfos.isEmpty()) {
            for (UnitConfigInfo unitConfigInfo : unitConfigInfos) {
                if (m98019j0(unitConfigInfo)) {
                    return unitConfigInfo;
                }
            }
            return null;
        }
        UnitConfigInfo unitConfigInfo2 = m97969F().getUnitConfigInfo();
        if (m98019j0(unitConfigInfo2)) {
            return unitConfigInfo2;
        }
        return null;
    }

    /* renamed from: Z */
    public boolean m98009Z(int i11) {
        if (!m98012c0() && (m97969F().getBoundaccount() & i11) == i11) {
            return true;
        }
        return false;
    }

    /* renamed from: c0 */
    public boolean m98012c0() {
        Account accountM97969F = m97969F();
        if (accountM97969F.getUid() != null && accountM97969F.getPuid() != null && !Objects.equals(accountM97969F.getUid(), "") && !Objects.equals(accountM97969F.getPuid(), "")) {
            return false;
        }
        return true;
    }

    /* renamed from: e0 */
    public boolean m98014e0(int i11) {
        if (!m98012c0() && (m97969F().getLoginId() & i11) == i11) {
            return true;
        }
        return false;
    }

    /* renamed from: i0 */
    public boolean m98018i0() {
        List<UnitConfigInfo> unitConfigInfos = m97969F().getUnitConfigInfos();
        if (unitConfigInfos != null && !unitConfigInfos.isEmpty()) {
            Iterator<UnitConfigInfo> it = unitConfigInfos.iterator();
            while (it.hasNext()) {
                if (m98019j0(it.next())) {
                    return true;
                }
            }
            return false;
        }
        return m98019j0(m97969F().getUnitConfigInfo());
    }

    /* renamed from: k0 */
    public boolean m98020k0() {
        List<UnitConfigInfo> unitConfigInfos = m97969F().getUnitConfigInfos();
        if (unitConfigInfos != null && !unitConfigInfos.isEmpty()) {
            Iterator<UnitConfigInfo> it = unitConfigInfos.iterator();
            while (it.hasNext()) {
                if (m98022l0(it.next())) {
                    return true;
                }
            }
            return false;
        }
        return m98022l0(m97969F().getUnitConfigInfo());
    }

    /* renamed from: o0 */
    public boolean m98027o0() {
        List<UnitConfigInfo> unitConfigInfos = m97969F().getUnitConfigInfos();
        if (unitConfigInfos != null && !unitConfigInfos.isEmpty()) {
            Iterator<UnitConfigInfo> it = unitConfigInfos.iterator();
            while (it.hasNext()) {
                if (m98024m0(it.next())) {
                    return true;
                }
            }
            return false;
        }
        return m98024m0(m97969F().getUnitConfigInfo());
    }

    /* renamed from: t0 */
    public void m98036t0(int i11) {
        if (!m98014e0(i11)) {
            String loginUrl = m97975I(i11).getLoginUrl();
            if (C33960f.m137137m(loginUrl)) {
                if (i11 == 1) {
                    m97980K0(loginUrl, 2);
                } else {
                    m97980K0(loginUrl, 3);
                }
            }
        }
    }

    /* renamed from: u0 */
    public void m98038u0(int i11, LifecycleOwner lifecycleOwner, InterfaceC24110v interfaceC24110v) {
        if (m98014e0(i11)) {
            interfaceC24110v.mo30046a();
            return;
        }
        String loginUrl = m97975I(i11).getLoginUrl();
        if (C33960f.m137137m(loginUrl)) {
            if (i11 == 1) {
                m97982L0(loginUrl, 2, lifecycleOwner, interfaceC24110v);
            } else {
                m97982L0(loginUrl, 3, lifecycleOwner, interfaceC24110v);
            }
        }
    }

    /* renamed from: v */
    public final boolean m98039v(String str) {
        if (C33960f.m137127c(str)) {
            return false;
        }
        return ((Boolean) C33968n.m137220a(Boolean.FALSE, new C24041h(str))).booleanValue();
    }

    /* renamed from: x0 */
    public void m98044x0() {
        C6335d.m22919d().m23008u().m22986L().mo22905d(f90562z, "logout\n" + m98003W());
        this.f90579q = null;
        C33968n.m137221b(new C24035b());
        C33968n.m137221b(new C24036c());
        C33968n.m137221b(new C24037d());
    }
}
