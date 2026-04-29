package ro;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.data.ListModel;
import com.chaoxing.mobile.study.web.blacklist.model.BlacklistEntity;
import com.chaoxing.mobile.study.web.blacklist.model.WhitelistEntity;
import com.chaoxing.mobile.study.web.blacklist.persistence.C22678b;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.UnitConfigInfo;
import com.chaoxing.study.account.old.C24100a;
import de.C32518b;
import ie.C33960f;
import io.reactivex.schedulers.C34864b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o40.C38092b;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ro.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39590a {

    /* renamed from: f */
    public static volatile C39590a f143660f;

    /* renamed from: g */
    public static List<WhitelistEntity> f143661g;

    /* renamed from: a */
    public C22678b f143662a;

    /* renamed from: b */
    public List<BlacklistEntity> f143663b = new ArrayList();

    /* renamed from: c */
    public List<WhitelistEntity> f143664c = new ArrayList();

    /* renamed from: d */
    public boolean f143665d;

    /* renamed from: e */
    public boolean f143666e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ro.a$a */
    public class a implements Observer<List<BlacklistEntity>> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BlacklistEntity> entities) {
            C39590a.this.f143663b.clear();
            C39590a.this.f143663b.addAll(entities);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ro.a$b */
    public class b implements Observer<C32518b<DataModel<ListModel<BlacklistEntity>>>> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<ListModel<BlacklistEntity>>> apiResponse) {
            try {
                if (apiResponse.m132376g() && apiResponse.f125855c.getResult() == 1) {
                    C39590a.this.m160598r(apiResponse.f125855c.getData().getList());
                }
                if (apiResponse.m132376g() || apiResponse.m132373d()) {
                    C39590a.this.f143665d = false;
                }
            } catch (Throwable th2) {
                try {
                    th2.printStackTrace();
                } finally {
                    if (apiResponse.m132376g() || apiResponse.m132373d()) {
                        C39590a.this.f143665d = false;
                    }
                }
            }
        }

        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ro.a$c */
    public class c implements Observer<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ List f143669a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: ro.a$c$a */
        public class a implements Observer<Boolean> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable Boolean result) {
            }
        }

        public c(final List val$entities) {
            this.f143669a = val$entities;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean success) {
            if (success == Boolean.TRUE) {
                C39590a.this.f143662a.m90885d(this.f143669a).observeForever(new a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ro.a$d */
    public class d implements Observer<List<WhitelistEntity>> {
        public d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<WhitelistEntity> entities) {
            C39590a.this.f143664c.clear();
            C39590a.this.f143664c.addAll(C39590a.f143661g);
            C39590a.this.f143664c.addAll(entities);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ro.a$e */
    public class e implements Observer<C32518b<DataModel<ListModel<WhitelistEntity>>>> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<ListModel<WhitelistEntity>>> apiResponse) {
            try {
                if (apiResponse.m132376g() && apiResponse.f125855c.getResult() == 1) {
                    C39590a.this.m160599s(apiResponse.f125855c.getData().getList());
                }
                if (apiResponse.m132376g() || apiResponse.m132373d()) {
                    C39590a.this.f143666e = false;
                }
            } catch (Throwable th2) {
                try {
                    th2.printStackTrace();
                } finally {
                    if (apiResponse.m132376g() || apiResponse.m132373d()) {
                        C39590a.this.f143666e = false;
                    }
                }
            }
        }

        public e() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ro.a$f */
    public class f implements InterfaceC39432g<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ List f143674a;

        public f(final List val$entities) {
            this.f143674a = val$entities;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean aBoolean) throws Exception {
            C39590a.this.m160591j(this.f143674a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ro.a$g */
    public class g implements Observer<List<WhitelistEntity>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f143676a;

        public g(final MediatorLiveData val$liveData) {
            this.f143676a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<WhitelistEntity> entities) {
            C39590a.this.f143664c.clear();
            C39590a.this.f143664c.addAll(C39590a.f143661g);
            C39590a.this.f143664c.addAll(entities);
            this.f143676a.postValue(C39590a.this.f143664c);
        }
    }

    /* renamed from: t */
    public synchronized void m160600t() {
        if (this.f143665d) {
            return;
        }
        this.f143665d = true;
        this.f143662a.m90890j(1000).observeForever(new b());
    }

    /* renamed from: u */
    public synchronized void m160601u() {
        if (this.f143666e) {
            return;
        }
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        String strM160594m = m160594m();
        if (C33960f.m137127c(strM160594m)) {
            return;
        }
        this.f143666e = true;
        this.f143662a.m90891k(1000, strM160594m).observeForever(new e());
    }

    static {
        ArrayList arrayList = new ArrayList();
        f143661g = arrayList;
        arrayList.add(new WhitelistEntity(2001L, C24100a.f90677c));
        f143661g.add(new WhitelistEntity(2002L, "zhexuezj.cn"));
        f143661g.add(new WhitelistEntity(2003L, "xueyinonline.com"));
        f143661g.add(new WhitelistEntity(2004L, "16q.cn"));
        f143661g.add(new WhitelistEntity(2005L, "gowz.co"));
        f143661g.add(new WhitelistEntity(2006L, "superlib.net"));
        f143661g.add(new WhitelistEntity(2007L, "duxiu.com"));
        f143661g.add(new WhitelistEntity(2008L, "xinyunfuwu.com"));
    }

    /* renamed from: n */
    public static C39590a m160590n(Context context) {
        if (f143660f == null) {
            synchronized (C39590a.class) {
                try {
                    if (f143660f == null) {
                        f143660f = new C39590a(context);
                    }
                } finally {
                }
            }
        }
        return f143660f;
    }

    /* renamed from: j */
    public final void m160591j(List<WhitelistEntity> entities) {
        this.f143662a.m90886e(entities).subscribeOn(C34864b.m138669d()).subscribe();
    }

    /* renamed from: o */
    public LiveData<List<WhitelistEntity>> m160595o() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (this.f143664c.isEmpty()) {
            this.f143662a.m90892l().observeForever(new g(mediatorLiveData));
            return mediatorLiveData;
        }
        mediatorLiveData.postValue(this.f143664c);
        return mediatorLiveData;
    }

    /* renamed from: p */
    public void m160596p() {
        this.f143662a.m90889i().observeForever(new a());
    }

    /* renamed from: q */
    public void m160597q() {
        this.f143662a.m90892l().observeForever(new d());
    }

    /* renamed from: r */
    public final void m160598r(final List<BlacklistEntity> entities) {
        this.f143662a.m90887f().observeForever(new c(entities));
    }

    /* renamed from: s */
    public final void m160599s(List<WhitelistEntity> entities) {
        this.f143662a.m90888g().subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new f(entities));
    }

    public C39590a(Context context) {
        this.f143662a = C22678b.m90884m(context);
    }

    /* renamed from: k */
    public boolean m160592k(String host) {
        if (C33960f.m137127c(host)) {
            return false;
        }
        String lowerCase = host.trim().toLowerCase();
        Iterator<BlacklistEntity> it = this.f143663b.iterator();
        while (it.hasNext()) {
            int iIndexOf = lowerCase.indexOf(it.next().getBlackData());
            if (iIndexOf >= 0 && (iIndexOf == 0 || lowerCase.charAt(iIndexOf - 1) == '.')) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    public boolean m160593l(String host) {
        if (C33960f.m137127c(host)) {
            return false;
        }
        String lowerCase = host.trim().toLowerCase();
        Iterator<WhitelistEntity> it = this.f143664c.iterator();
        while (it.hasNext()) {
            int iIndexOf = lowerCase.indexOf(it.next().getBlackData());
            if (iIndexOf >= 0 && (iIndexOf == 0 || lowerCase.charAt(iIndexOf - 1) == '.')) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public final String m160594m() {
        Iterator<UnitConfigInfo> it = AccountManager.m97946E().m97969F().getUnitConfigInfos().iterator();
        String str = "";
        while (it.hasNext()) {
            str = str + it.next().getFid() + ",";
        }
        if (!C33960f.m137127c(str)) {
            return str.substring(0, str.length() - 1);
        }
        return str;
    }
}
