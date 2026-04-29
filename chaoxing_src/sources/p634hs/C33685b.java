package p634hs;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.blacklist.model.BlackPersonEntity;
import com.chaoxing.study.contacts.blacklist.model.BlackedPersonEntity;
import com.chaoxing.study.contacts.blacklist.p266db.BlackPersonDatabase;
import com.chaoxing.study.contacts.blacklist.persistence.ListModel;
import de.C32535s;
import io.noties.markwon.image.C34306j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p583fs.C33132a;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hs.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33685b {

    /* renamed from: c */
    public static volatile C33685b f128858c = null;

    /* renamed from: d */
    public static final String f128859d = "PersonBlacklistRepository";

    /* renamed from: a */
    public BlackPersonDatabase f128860a;

    /* renamed from: b */
    public Context f128861b;

    /* renamed from: j */
    public static C33685b m136295j(Context context) {
        if (f128858c == null) {
            synchronized (C33685b.class) {
                try {
                    if (f128858c == null) {
                        f128858c = new C33685b(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f128858c;
    }

    /* renamed from: a */
    public final int m136296a() {
        return this.f128860a.mo98288g().mo135321b();
    }

    /* renamed from: b */
    public final int m136297b() {
        return this.f128860a.mo98289h().mo135338b();
    }

    /* renamed from: c */
    public int m136298c(String puid) {
        return this.f128860a.mo98288g().mo135324e(puid);
    }

    /* renamed from: d */
    public final List<BlackPersonEntity> m136299d(ArrayList<BlackPersonEntity> tempList) {
        ArrayList arrayList = new ArrayList();
        if (tempList != null && tempList.size() > 0) {
            Iterator<BlackPersonEntity> it = tempList.iterator();
            while (it.hasNext()) {
                BlackPersonEntity next = it.next();
                if (next.getDeleted() != 1) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public final List<BlackPersonEntity> m136300e() {
        return this.f128860a.mo98288g().getAll();
    }

    /* renamed from: f */
    public List<BlackedPersonEntity> m136301f() {
        return this.f128860a.mo98289h().getAll();
    }

    /* renamed from: g */
    public BlackPersonEntity m136302g(String puid) {
        return this.f128860a.mo98288g().mo135322c(puid);
    }

    /* renamed from: h */
    public BlackedPersonEntity m136303h(String puid) {
        return this.f128860a.mo98289h().mo135339c(puid);
    }

    /* renamed from: i */
    public List<BlackedPersonEntity> m136304i(String puids) {
        return this.f128860a.mo98289h().mo135340d(puids);
    }

    /* renamed from: k */
    public List<BlackPersonEntity> m136305k(boolean reqNet) {
        if (reqNet) {
            m136308n();
        }
        return m136300e();
    }

    /* renamed from: l */
    public final boolean m136306l(ArrayList<BlackPersonEntity> tempList) {
        this.f128860a.mo98288g().mo135320a(tempList);
        return true;
    }

    /* renamed from: m */
    public final boolean m136307m(ArrayList<BlackedPersonEntity> tempList) {
        this.f128860a.mo98289h().mo135337a(tempList);
        return true;
    }

    /* renamed from: n */
    public final void m136308n() {
        C39533e0<DataModel<ListModel<BlackPersonEntity>>> c39533e0Execute;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String strM134533e = C33132a.m134533e(this.f128861b, false);
        String strM134532d = C33132a.m134532d(this.f128861b, false);
        C6335d.m22919d().m23008u().mo22909i(f128859d, "loadNetMineShieldingUserList lastvalue=" + strM134533e + ",offsetValue=" + strM134532d);
        if (TextUtils.isEmpty(strM134533e)) {
            m136296a();
        }
        int lastPage = 0;
        while (lastPage != 1) {
            try {
                c39533e0Execute = ((InterfaceC33684a) C32535s.m132434f("https://groupyd2.chaoxing.com/").m160426g(InterfaceC33684a.class)).m136293a(puid, strM134533e, strM134532d, 50).execute();
            } catch (IOException e11) {
                C6335d.m22919d().m23008u().mo22907e(f128859d, "loadNetMineShieldingUserList IOException=" + e11);
            }
            if (c39533e0Execute.m160417g() && c39533e0Execute.m160413a() != null) {
                DataModel<ListModel<BlackPersonEntity>> dataModelM160413a = c39533e0Execute.m160413a();
                if (dataModelM160413a.getResult() == 1 && dataModelM160413a.getData() != null) {
                    ListModel<BlackPersonEntity> data = dataModelM160413a.getData();
                    ArrayList<BlackPersonEntity> list = data.getList();
                    if (list != null && !list.isEmpty()) {
                        m136306l(list);
                        strM134533e = data.getLastValue();
                        if (!TextUtils.isEmpty(strM134533e)) {
                            C33132a.m134537i(this.f128861b, false, strM134533e);
                        }
                        strM134532d = data.getOffsetValue();
                        if (!TextUtils.isEmpty(strM134532d)) {
                            C33132a.m134536h(this.f128861b, false, strM134532d);
                        }
                        C6335d.m22919d().m23008u().mo22909i(f128859d, "loadNetMineShieldingUserList =" + strM134533e + "," + strM134532d + "," + list.size());
                        lastPage = data.getLastPage();
                    }
                    C6335d.m22919d().m23008u().mo22909i(f128859d, "loadNetMineShieldingUserList onChanged tempList empty!!");
                    return;
                }
                C6335d.m22919d().m23008u().mo22911w(f128859d, "loadNetMineShieldingUserList ErrorMsg=" + dataModelM160413a.getErrorMsg());
                lastPage = 1;
            }
        }
    }

    /* renamed from: o */
    public void m136309o() {
        C39533e0<DataModel<ListModel<BlackedPersonEntity>>> c39533e0Execute;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String strM134533e = C33132a.m134533e(this.f128861b, true);
        String strM134532d = C33132a.m134532d(this.f128861b, true);
        C6335d.m22919d().m23008u().mo22909i(f128859d, "loadNetShieldingMeUserList lastvalue=" + strM134533e + ",offsetValue=" + strM134532d);
        if (TextUtils.isEmpty(strM134533e)) {
            m136297b();
        }
        int lastPage = 0;
        while (lastPage != 1) {
            try {
                c39533e0Execute = ((InterfaceC33684a) C32535s.m132434f("https://groupyd2.chaoxing.com/").m160426g(InterfaceC33684a.class)).m136294b(puid, strM134533e, strM134532d, 50).execute();
            } catch (IOException e11) {
                C6335d.m22919d().m23008u().mo22907e(f128859d, "loadNetShieldingMeUserList IOException=" + e11);
            }
            if (c39533e0Execute.m160417g() && c39533e0Execute.m160413a() != null) {
                DataModel<ListModel<BlackedPersonEntity>> dataModelM160413a = c39533e0Execute.m160413a();
                if (dataModelM160413a.getResult() == 1 && dataModelM160413a.getData() != null) {
                    ListModel<BlackedPersonEntity> data = dataModelM160413a.getData();
                    ArrayList<BlackedPersonEntity> list = data.getList();
                    if (list != null && !list.isEmpty()) {
                        m136307m(list);
                        strM134533e = data.getLastValue();
                        if (!TextUtils.isEmpty(strM134533e)) {
                            C33132a.m134537i(this.f128861b, true, strM134533e);
                        }
                        strM134532d = data.getOffsetValue();
                        if (!TextUtils.isEmpty(strM134532d)) {
                            C33132a.m134536h(this.f128861b, true, strM134532d);
                        }
                        C6335d.m22919d().m23008u().mo22909i(f128859d, "loadNetShieldingMeUserList =" + strM134533e + "," + strM134532d + "," + list.size());
                        lastPage = data.getLastPage();
                    }
                    C6335d.m22919d().m23008u().mo22909i(f128859d, "loadNetShieldingMeUserList onChanged tempList empty!!");
                    return;
                }
                C6335d.m22919d().m23008u().mo22911w(f128859d, "loadNetShieldingMeUserList ErrorMsg=" + dataModelM160413a.getErrorMsg());
                lastPage = 1;
            }
        }
    }

    /* renamed from: p */
    public List<BlackPersonEntity> m136310p(String keyword) {
        return this.f128860a.mo98288g().mo135326g(C34306j.f129810a + keyword.trim() + C34306j.f129810a);
    }

    public C33685b(Context context) {
        this.f128861b = context;
        this.f128860a = BlackPersonDatabase.m98287j(context);
    }

    /* renamed from: q */
    public void m136311q(String puid, int deleted) {
        m136312r(puid, deleted);
        m136308n();
    }

    /* renamed from: r */
    public final void m136312r(String puid, int deleted) {
        if (TextUtils.isEmpty(puid)) {
            C6335d.m22919d().m23008u().mo22911w(f128859d, "updateDeletedColByPuid puid is empty,return");
            return;
        }
        BlackPersonEntity blackPersonEntityMo135325f = this.f128860a.mo98288g().mo135325f(puid);
        if (blackPersonEntityMo135325f != null) {
            blackPersonEntityMo135325f.setDeleted(deleted);
        } else {
            blackPersonEntityMo135325f = new BlackPersonEntity();
            blackPersonEntityMo135325f.setThePuid(puid);
            blackPersonEntityMo135325f.setDeleted(deleted);
        }
        this.f128860a.mo98288g().mo135323d(blackPersonEntityMo135325f);
    }
}
