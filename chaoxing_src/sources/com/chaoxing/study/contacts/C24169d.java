package com.chaoxing.study.contacts;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.C6759c;
import com.chaoxing.dao.care.SpecialCareDatabase;
import com.chaoxing.dao.care.SpecialCareInfo;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.common.C10882d;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.account.model.UnitConfigInfo;
import com.chaoxing.study.contacts.bean.CataPersons;
import com.chaoxing.study.contacts.bean.IncrementalUpdatePerson;
import com.chaoxing.study.contacts.bean.TPersonList;
import com.chaoxing.study.contacts.bean.UserUnitInfo;
import com.chaoxing.study.contacts.manager.C24190i;
import com.chaoxing.study.contacts.statistic.C24203a;
import com.chaoxing.study.contacts.statistic.ThreadFactoryC24205c;
import com.fanzhou.loader.OffsetData;
import com.fanzhou.loader.OffsetDataList;
import com.fanzhou.p294to.DeptPh;
import com.fanzhou.p294to.DeptUnit;
import com.fanzhou.p294to.PagesOffset;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TList;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.p294to.TMsgList;
import com.fanzhou.p294to.TMsgList2;
import com.fanzhou.p294to.TMsg_New;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26103i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.connect.common.Constants;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import ls.InterfaceC37554b;
import ml.C37777n;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p624he.C33627c;
import p693js.C35187a;
import p693js.C35188b;
import p693js.C35189c;
import p693js.C35191e;
import p693js.C35192f;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import sd.C40045b;
import za.InterfaceC41912a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24169d {

    /* renamed from: A */
    public static final String f90911A = "sp_fix_chaoxing_contact_time";

    /* renamed from: B */
    public static final String f90912B = "sp_key_care_list_";

    /* renamed from: C */
    public static final String f90913C = "sp_tag_unit_config_infos";

    /* renamed from: n */
    public static final String f90914n = "ContactManager";

    /* renamed from: p */
    public static final String f90916p = "sp_key_teamDept_md5";

    /* renamed from: q */
    public static final String f90917q = "sp_key_unitsDept_md5";

    /* renamed from: r */
    public static final int f90918r = 1000;

    /* renamed from: s */
    public static final int f90919s = 300;

    /* renamed from: t */
    public static final int f90920t = 1000;

    /* renamed from: u */
    public static final String f90921u = "-1";

    /* renamed from: w */
    public static C24169d f90923w = null;

    /* renamed from: x */
    public static final String f90924x = "third_syncContact";

    /* renamed from: y */
    public static final String f90925y = "sp_fix_chaoxing_contact";

    /* renamed from: z */
    public static final String f90926z = "sp_fix_chaoxing_contact5";

    /* renamed from: a */
    public Context f90927a;

    /* renamed from: b */
    public C35187a f90928b;

    /* renamed from: c */
    public C35189c f90929c;

    /* renamed from: d */
    public C35188b f90930d;

    /* renamed from: e */
    public C35192f f90931e;

    /* renamed from: g */
    public String f90933g;

    /* renamed from: l */
    public long f90938l;

    /* renamed from: m */
    public String f90939m;

    /* renamed from: o */
    public static Executor f90915o = Executors.newFixedThreadPool(7, new ThreadFactoryC24205c("ChatManager-SyncUnit"));

    /* renamed from: v */
    public static boolean f90922v = false;

    /* renamed from: f */
    public MutableLiveData<Boolean> f90932f = new MutableLiveData<>();

    /* renamed from: h */
    public volatile boolean f90934h = true;

    /* renamed from: i */
    public CopyOnWriteArrayList<SpecialCareInfo> f90935i = new CopyOnWriteArrayList<>();

    /* renamed from: j */
    public boolean f90936j = false;

    /* renamed from: k */
    public List<ContactsDepartmentInfo> f90937k = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.d$a */
    public class a implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f90940a;

        public a(final InterfaceC26057a val$listener) {
            this.f90940a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
            if (pThrowable != null) {
                C6335d.m22919d().m23008u().mo22907e(C24169d.f90914n, "loadContactTeamData e= " + pThrowable);
            }
            InterfaceC26057a interfaceC26057a = this.f90940a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object obj) {
            C6335d.m22919d().m23008u().mo22909i(C24169d.f90914n, "loadContactTeamData end------ ");
            InterfaceC26057a interfaceC26057a = this.f90940a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(obj);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.d$b */
    public class b implements InterfaceC40498c<Object> {
        public b() {
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            TMsg tMsg = new TMsg();
            C24169d.this.m98348O("-1", false);
            tMsg.setResult(1);
            C24169d.this.m98359a0();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tMsg;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.d$c */
    public class c extends C2815a<List<MultipleUnitsInfo>> {
        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.d$d */
    public class d implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f90944a;

        public d(final InterfaceC26057a val$listener) {
            this.f90944a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object obj) {
            InterfaceC26057a interfaceC26057a = this.f90944a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(obj);
            }
            C24169d.f90922v = false;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
            if (pThrowable != null) {
                C6335d.m22919d().m23008u().mo22907e(C24169d.f90914n, "loadContactDataEnd e= " + pThrowable);
            }
            InterfaceC26057a interfaceC26057a = this.f90944a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
            C24169d.f90922v = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.d$e */
    public class e implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ boolean f90946a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.contacts.d$e$a */
        public class a extends C24203a.c {

            /* renamed from: a */
            public final /* synthetic */ String f90948a;

            /* renamed from: b */
            public final /* synthetic */ Object f90949b;

            public a(final String val$unitFid, final Object val$obj) {
                this.f90948a = val$unitFid;
                this.f90949b = val$obj;
            }

            @Override // com.chaoxing.study.contacts.statistic.C24203a.c
            /* renamed from: a */
            public void mo98380a() {
                synchronized (this.f90949b) {
                    C6335d.m22919d().m23008u().mo22905d(C24169d.f90914n, "ChatManager-SyncUnit loadFinished...");
                    this.f90949b.notifyAll();
                }
            }

            @Override // com.chaoxing.study.contacts.statistic.C24203a.c
            /* renamed from: b */
            public void mo98381b() {
                C24169d c24169d = C24169d.this;
                C24169d.m98320l(c24169d, c24169d.m98370m0(this.f90948a) ? 1 : 0);
            }
        }

        public e(final boolean val$firstFlag) {
            this.f90946a = val$firstFlag;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() throws IllegalAccessException, InterruptedException, SQLException, IllegalArgumentException, InvocationTargetException {
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean z11 = true;
            C24169d.f90922v = true;
            MultipleUnitsInfo multipleUnitsInfo = new MultipleUnitsInfo();
            multipleUnitsInfo.setName("");
            multipleUnitsInfo.setFid("-1");
            List listM98359a0 = C24169d.this.m98359a0();
            TMsg tMsg = null;
            if (listM98359a0 == null) {
                C6335d.m22919d().m23008u().mo22907e(C24169d.f90914n, "initUnit req error--,return");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            C6335d.m22919d().m23008u().mo22909i(C24169d.f90914n, "initUnit listMultipUnits =" + listM98359a0.size());
            if (listM98359a0.size() <= 0) {
                C24169d.this.m98339E();
                C24169d.this.m98342H(null);
                if (this.f90946a) {
                    C24169d.this.m98338D("-1");
                }
                listM98359a0.add(multipleUnitsInfo);
            } else {
                tMsg = new TMsg();
                tMsg.setResult(1);
                listM98359a0.add(multipleUnitsInfo);
                C24169d.this.m98341G(listM98359a0);
                if (this.f90946a) {
                    for (int i11 = 0; i11 < listM98359a0.size(); i11++) {
                        String fid = ((MultipleUnitsInfo) listM98359a0.get(i11)).getFid();
                        if (!TextUtils.isEmpty(fid)) {
                            C24169d.this.m98338D(fid);
                        }
                    }
                }
                C24169d.this.m98371o0(listM98359a0);
            }
            if (!listM98359a0.isEmpty()) {
                Object obj = new Object();
                C24203a c24203a = new C24203a(listM98359a0.size());
                for (int i12 = 0; i12 < listM98359a0.size(); i12++) {
                    String fid2 = ((MultipleUnitsInfo) listM98359a0.get(i12)).getFid();
                    if (!TextUtils.isEmpty(fid2)) {
                        c24203a.m98672d(new a(fid2, obj), C24169d.f90915o);
                    }
                }
                synchronized (obj) {
                    try {
                        if (!c24203a.m98674f()) {
                            try {
                                obj.wait();
                            } catch (InterruptedException e11) {
                                e11.printStackTrace();
                            }
                        }
                    } catch (Throwable th2) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
            }
            if (this.f90946a) {
                C22775j0.m91370i(C24169d.this.f90927a, C24169d.this.f90933g + "_" + C24169d.f90924x, Boolean.TRUE);
            }
            C24169d.f90922v = false;
            MutableLiveData mutableLiveData = C24169d.this.f90932f;
            if (tMsg == null || tMsg.getResult() != 1) {
                z11 = false;
            }
            mutableLiveData.postValue(Boolean.valueOf(z11));
            C6335d.m22919d().m23008u().mo22909i(C24169d.f90914n, "loadContactData end firstFlag = " + this.f90946a + " ,isSuccess=" + C24169d.this.f90934h);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tMsg;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.d$f */
    public class f extends C2815a<List<UnitConfigInfo>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.d$g */
    public class g extends C2815a<List<PersonsDeptsInfo>> {
        public g() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.d$h */
    public class h extends C2815a<List<IncrementalUpdatePerson>> {
        public h() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.d$i */
    public class i implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ List f90953a;

        public i(final List val$listMultipUnits) {
            this.f90953a = val$listMultipUnits;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            String str;
            NBSRunnableInstrumentation.preRunMethod(this);
            Map<String, ?> mapM91368g = C22775j0.m91368g(C24169d.this.f90927a);
            if (mapM91368g != null) {
                for (String str2 : mapM91368g.keySet()) {
                    if (!TextUtils.isEmpty(str2)) {
                        if (str2.startsWith(C24169d.this.f90933g + "_") && str2.endsWith("_getAllContactSuccess")) {
                            String[] strArrSplit = str2.split("_");
                            if (strArrSplit.length >= 2) {
                                str = strArrSplit[1];
                            } else {
                                str = "";
                            }
                            if (!TextUtils.equals(str, "-1")) {
                                if (this.f90953a != null) {
                                    for (int i11 = 0; i11 < this.f90953a.size(); i11++) {
                                        MultipleUnitsInfo multipleUnitsInfo = (MultipleUnitsInfo) this.f90953a.get(i11);
                                        if (multipleUnitsInfo == null || !TextUtils.equals(str, multipleUnitsInfo.getFid())) {
                                        }
                                    }
                                }
                                C6335d.m22919d().m23008u().mo22909i(C24169d.f90914n, "deleteNotInFidSP..." + str);
                                C24169d.this.m98338D(str);
                            }
                        }
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.d$j */
    public class j extends C2815a<OffsetDataList<UserUnitInfo>> {
        public j() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.d$k */
    public class k implements InterfaceC26057a {
        public k() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            C6335d.m22919d().m23008u().mo22909i(C24169d.f90914n, "tFix sync end..." + obj);
            if (obj != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C22775j0.m91370i(C24169d.this.f90927a, C24169d.this.f90933g + "_" + C24169d.f90926z, Boolean.TRUE);
                C22775j0.m91370i(C24169d.this.f90927a, C24169d.this.f90933g + "_" + C24169d.f90911A, Long.valueOf(jCurrentTimeMillis));
                C6335d.m22919d().m23008u().mo22909i(C24169d.f90914n, "tFix curTime " + jCurrentTimeMillis);
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            C6335d.m22919d().m23008u().mo22909i(C24169d.f90914n, "tFix sync start...");
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.d$l */
    public class l implements Observer<C32518b<TDataList<SpecialCareInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ List f90957a;

        /* renamed from: b */
        public final /* synthetic */ String f90958b;

        public l(final List val$allData, final String val$uid) {
            this.f90957a = val$allData;
            this.f90958b = val$uid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<SpecialCareInfo>> response) {
            TList<SpecialCareInfo> data;
            if (response.m132376g()) {
                C6335d.m22919d().m23008u().mo22909i(C24169d.f90914n, "getCareListFormService...isSuccessful");
                TDataList<SpecialCareInfo> tDataList = response.f125855c;
                if (tDataList != null && tDataList.getResult() == 1 && (data = tDataList.getData()) != null) {
                    List<SpecialCareInfo> list = data.getList();
                    if (list != null) {
                        this.f90957a.addAll(list);
                        C6335d.m22919d().m23008u().mo22935D("getCareListFormService allData.size list= " + list.size());
                    }
                    C6335d.m22919d().m23008u().mo22935D("getCareListFormService allData.size = " + this.f90957a.size() + ";= getLastPage=" + data.getLastPage());
                    if (data.getLastPage() == 1 || TextUtils.isEmpty(data.getLastValue())) {
                        C24169d.this.m98362d0(this.f90958b, this.f90957a);
                        C24169d.this.m98372p0(this.f90957a);
                    } else {
                        C24169d.this.m98347M(this.f90958b, data.getLastValue(), this.f90957a);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.d$m */
    public class m implements InterfaceC40499d<Object> {
        public m() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            C6335d.m22919d().m23008u().mo22909i(C24169d.f90914n, "loadCareList =allCareList...=onComplete");
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.d$n */
    public class n implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ List f90961a;

        /* renamed from: b */
        public final /* synthetic */ String f90962b;

        public n(final List val$allData, final String val$uid) {
            this.f90961a = val$allData;
            this.f90962b = val$uid;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().m23008u().mo22909i(C24169d.f90914n, "insetCareListToDB=doInBackground = " + this.f90961a.size());
            InterfaceC41912a interfaceC41912aMo25017i = SpecialCareDatabase.m25016h(C6759c.m24570a()).mo25017i();
            try {
                int iMo169492b = interfaceC41912aMo25017i.mo169492b();
                C6335d.m22919d().m23008u().mo22909i(C24169d.f90914n, "insetCareListToDB =deleteAll=" + iMo169492b);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22909i(C24169d.f90914n, "insetCareListToDB =deleteAll=" + e11);
            }
            try {
                long[] jArrMo169491a = interfaceC41912aMo25017i.mo169491a(this.f90961a);
                C22775j0.m91371j(C6759c.m24570a(), C24169d.f90912B + this.f90962b, C24169d.f90912B + this.f90962b);
                C6335d.m22919d().m23008u().mo22909i(C24169d.f90914n, "insetCareListToDB =insertAll=" + jArrMo169491a[0]);
            } catch (Exception e12) {
                C6335d.m22919d().m23008u().mo22909i(C24169d.f90914n, "insetCareListToDB =insertAll=" + e12);
            }
            List<SpecialCareInfo> listMo169494d = interfaceC41912aMo25017i.mo169494d();
            C6335d.m22919d().m23008u().mo22909i(C24169d.f90914n, "insetCareListToDB size = " + listMo169494d.size());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.d$o */
    public class o implements InterfaceC40498c<Object> {
        public o() {
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            int size;
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC41912a interfaceC41912aMo25017i = SpecialCareDatabase.m25016h(C6759c.m24570a()).mo25017i();
            if (interfaceC41912aMo25017i != null && interfaceC41912aMo25017i.mo169494d() != null) {
                C24169d.this.m98372p0(interfaceC41912aMo25017i.mo169494d());
            }
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("initCareList finish size=");
            CopyOnWriteArrayList<SpecialCareInfo> copyOnWriteArrayList = C24169d.this.f90935i;
            if (copyOnWriteArrayList == null) {
                size = 0;
            } else {
                size = copyOnWriteArrayList.size();
            }
            sb2.append(size);
            abstractC6346oM23008u.mo22909i(C24169d.f90914n, sb2.toString());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.d$p */
    public class p implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f90965a;

        public p(final InterfaceC26057a val$listener) {
            this.f90965a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object obj) {
            InterfaceC26057a interfaceC26057a = this.f90965a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(obj);
            }
            C24169d c24169d = C24169d.this;
            c24169d.f90936j = false;
            C24169d.f90922v = false;
            c24169d.f90937k.clear();
            C24169d.this.f90938l = 0L;
            C24169d.this.f90939m = "";
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
            InterfaceC26057a interfaceC26057a = this.f90965a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
            C24169d c24169d = C24169d.this;
            c24169d.f90936j = false;
            C24169d.f90922v = false;
            c24169d.f90937k.clear();
            C24169d.this.f90938l = 0L;
            C24169d.this.f90939m = "";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.d$q */
    public class q implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ String f90967a;

        /* renamed from: b */
        public final /* synthetic */ boolean f90968b;

        public q(final String val$unitFid, final boolean val$needReload) {
            this.f90967a = val$unitFid;
            this.f90968b = val$needReload;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x00aa  */
        @Override // p985ud.InterfaceC40498c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object doInBackground() throws IllegalAccessException, InterruptedException, IllegalArgumentException, UnsupportedEncodingException, InvocationTargetException {
            TMsg tMsg;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C33960f.m137136l(C24169d.this.f90927a) && !TextUtils.isEmpty(this.f90967a)) {
                if (this.f90968b) {
                    C6335d.m22919d().m23008u().mo22909i(C24169d.f90914n, "needReload clearLocalFlags");
                    C24169d.this.m98338D(this.f90967a);
                }
                C24169d.f90922v = true;
                if (C24169d.m98313e0(this.f90967a)) {
                    C24169d.this.m98349P(this.f90967a, true);
                } else {
                    C24169d.this.m98348O(this.f90967a, true);
                }
                boolean zM98378v0 = C24169d.this.m98378v0(this.f90967a);
                C24190i.m98503i(C24169d.this.f90927a).m98505d(this.f90967a, C24169d.this.f90937k, true, C24169d.this.f90938l, C24169d.this.f90939m);
                C6335d.m22919d().m23008u().mo22909i(C24169d.f90914n, "loadContactInteriorData unitFid end = " + this.f90967a + "," + zM98378v0);
                if (zM98378v0) {
                    tMsg = new TMsg();
                    tMsg.setResult(1);
                }
            } else {
                tMsg = null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tMsg;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.d$r */
    public class r extends C2815a<TMsg_New<CataPersons>> {
        public r() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.d$s */
    public class s extends C2815a<TData<TPersonList>> {
        public s() {
        }
    }

    /* renamed from: n0 */
    public static void m98323n0() {
        f90923w = null;
    }

    /* renamed from: e0 */
    public static boolean m98313e0(String unitFid) {
        try {
            ArrayList<UnitConfigInfo> arrayList = new ArrayList();
            String strM91367f = C22775j0.m91367f(C6759c.m24570a(), f90913C, "");
            if (!TextUtils.isEmpty(strM91367f)) {
                List list = (List) C41243d.m166798a().m107936s(strM91367f, new f().m2969g());
                if (list != null) {
                    arrayList.addAll(list);
                }
            }
            for (UnitConfigInfo unitConfigInfo : arrayList) {
                if (unitConfigInfo != null && unitConfigInfo.getFid() == C26103i.m106649t(unitFid) && unitConfigInfo.getAddressbookDataType() == 1) {
                    return true;
                }
            }
            return false;
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22909i(f90914n, "isAddressBookDataType unitFid=" + unitFid + ",e1= " + e11);
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, byte] */
    /* renamed from: l */
    public static /* synthetic */ boolean m98320l(C24169d c24169d, int i11) {
        ?? r22 = (byte) (i11 & (c24169d.f90934h ? 1 : 0));
        c24169d.f90934h = r22;
        return r22;
    }

    /* renamed from: A */
    public final void m98335A(boolean add, SpecialCareInfo info) {
        if (info != null) {
            if (!add) {
                Iterator<SpecialCareInfo> it = this.f90935i.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    SpecialCareInfo next = it.next();
                    if (next != null && TextUtils.equals(next.getFtuid(), info.getFtuid())) {
                        this.f90935i.remove(next);
                        break;
                    }
                }
            } else {
                this.f90935i.add(info);
            }
            AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("addOrDeleteCareToCache...");
            sb2.append(add ? LessonOnlineManager.f37117C2 : "delete");
            sb2.append(" = ");
            sb2.append(info.getFtuid());
            abstractC6346oM23008u.mo22909i(f90914n, sb2.toString());
        }
    }

    /* renamed from: B */
    public final void m98336B(boolean add, SpecialCareInfo info) {
        InterfaceC41912a interfaceC41912aMo25017i;
        if (info == null || (interfaceC41912aMo25017i = SpecialCareDatabase.m25016h(C6759c.m24570a()).mo25017i()) == null) {
            return;
        }
        if (add) {
            interfaceC41912aMo25017i.mo169493c(info);
        } else {
            interfaceC41912aMo25017i.delete(info.getFtuid());
        }
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("addOrDeleteCareToDB...");
        sb2.append(add ? LessonOnlineManager.f37117C2 : "delete");
        sb2.append(" = ");
        sb2.append(info.getFtuid());
        abstractC6346oM23008u.mo22909i(f90914n, sb2.toString());
    }

    /* renamed from: L */
    public List<SpecialCareInfo> m98346L() {
        if (this.f90935i == null) {
            this.f90935i = new CopyOnWriteArrayList<>();
        }
        return this.f90935i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x0238, code lost:
    
        com.chaoxing.android.log.C6335d.m22919d().m23008u().mo22911w(com.chaoxing.study.contacts.C24169d.f90914n, r3 + ",getDeptFromContact tMsgList data or result=" + r5 + "," + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x025f, code lost:
    
        if (r5 != 2) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0261, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0264, code lost:
    
        return r18;
     */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m98348O(String unitFid, boolean isByUnitRefresh) {
        C24177j c24177j;
        CharSequence charSequence;
        boolean z11;
        String strM86825P8;
        long j11;
        ListContactsDepartmentInfo listContactsDepartmentInfo;
        String name;
        DeptPh ph2;
        String str = unitFid;
        int i11 = 1;
        String strM91367f = C22775j0.m91367f(this.f90927a, this.f90933g + "_" + str + f90917q, "");
        int i12 = 1;
        int pageNum = 0;
        while (true) {
            C24177j c24177j2 = new C24177j(this.f90927a);
            if (TextUtils.equals("-1", str)) {
                charSequence = "-1";
                c24177j = c24177j2;
                z11 = false;
                strM86825P8 = C21883s.m86825P8(this.f90933g, "custom", str, i12, 1000, i12 == i11 ? strM91367f : "");
                str = unitFid;
            } else {
                c24177j = c24177j2;
                charSequence = "-1";
                z11 = false;
                str = unitFid;
                strM86825P8 = C21883s.m86825P8(this.f90933g, "unit", str, i12, 1000, i12 == i11 ? strM91367f : "");
            }
            TMsgList2 tMsgList2M98395b = c24177j.m98395b(strM86825P8, ListContactsDepartmentInfo.class);
            if (tMsgList2M98395b == null) {
                C6335d.m22919d().m23008u().mo22911w(f90914n, str + ",getDeptFromContact tMsgList is null" + strM86825P8);
                return z11;
            }
            int result = tMsgList2M98395b.getResult();
            ListContactsDepartmentInfo listContactsDepartmentInfo2 = (ListContactsDepartmentInfo) tMsgList2M98395b.getData();
            if (result != i11 || listContactsDepartmentInfo2 == null) {
                break;
            }
            if (i12 == i11 && (ph2 = listContactsDepartmentInfo2.getPh()) != null) {
                pageNum = ph2.getPageNum();
            }
            List<ContactsDepartmentInfo> depts = listContactsDepartmentInfo2.getDepts();
            ArrayList arrayList = new ArrayList();
            if (depts != null) {
                arrayList.addAll(depts);
            } else {
                C6335d.m22919d().m23008u().mo22911w(f90914n, str + ",此单位下无部门数据..delete" + strM86825P8);
            }
            DeptUnit unit = listContactsDepartmentInfo2.getUnit();
            if (unit != null) {
                int i13 = 0;
                while (i13 < arrayList.size()) {
                    ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) arrayList.get(i13);
                    if (TextUtils.isEmpty(unit.getName())) {
                        listContactsDepartmentInfo = listContactsDepartmentInfo2;
                        name = "";
                    } else {
                        listContactsDepartmentInfo = listContactsDepartmentInfo2;
                        name = unit.getName();
                    }
                    contactsDepartmentInfo.setUnit(name);
                    i13++;
                    listContactsDepartmentInfo2 = listContactsDepartmentInfo;
                }
            }
            ListContactsDepartmentInfo listContactsDepartmentInfo3 = listContactsDepartmentInfo2;
            if (isByUnitRefresh) {
                this.f90937k.addAll(arrayList);
                long lastUpdateTime = listContactsDepartmentInfo3.getLastUpdateTime();
                if (lastUpdateTime > 0) {
                    this.f90938l = lastUpdateTime;
                }
                String mcode = listContactsDepartmentInfo3.getMcode();
                if (!TextUtils.isEmpty(mcode)) {
                    this.f90939m = mcode;
                }
                strM91367f = mcode;
            } else {
                if (i12 == 1) {
                    boolean zM139816l = TextUtils.equals(charSequence, str) ? this.f90928b.m139816l() : this.f90928b.m139819o(str);
                    j11 = 0;
                    C6335d.m22919d().m23008u().mo22905d(f90914n, str + ",getDeptFromContact deleteUnitDept = " + zM139816l);
                } else {
                    j11 = 0;
                }
                if (arrayList.size() > 0) {
                    if (this.f90928b.m139807F(arrayList)) {
                        long lastUpdateTime2 = listContactsDepartmentInfo3.getLastUpdateTime();
                        if (lastUpdateTime2 > j11) {
                            C22775j0.m91371j(this.f90927a, this.f90933g + "_" + str + C37777n.f139419r, String.valueOf(lastUpdateTime2));
                        }
                        if (!TextUtils.isEmpty(listContactsDepartmentInfo3.getMcode())) {
                            strM91367f = listContactsDepartmentInfo3.getMcode();
                            C22775j0.m91371j(this.f90927a, this.f90933g + "_" + str + f90917q, strM91367f);
                        }
                    } else {
                        C6335d.m22919d().m23008u().mo22911w(f90914n, str + ",getDeptFromContact insertfail = " + arrayList.size() + "," + strM86825P8);
                    }
                }
            }
            i12++;
            if (i12 > pageNum) {
                C6335d.m22919d().m23008u().mo22909i(f90914n, "getDeptFromContact----end ....id=" + str);
                return true;
            }
            i11 = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x01c5, code lost:
    
        com.chaoxing.android.log.C6335d.m22919d().m23008u().mo22911w(com.chaoxing.study.contacts.C24169d.f90914n, r21 + ",getDeptFromStructure tMsgList data or result=" + r13 + "," + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r13 != 2) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01ee, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01f1, code lost:
    
        return false;
     */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m98349P(String unitFid, boolean isByUnitRefresh) {
        long j11;
        String strM91367f = C22775j0.m91367f(this.f90927a, this.f90933g + "_" + unitFid + f90917q, "");
        long lastValue = 0;
        while (true) {
            C24177j c24177j = new C24177j(this.f90927a);
            String strM86839Q8 = C21883s.m86839Q8(this.f90933g, "unit", unitFid, lastValue, 1000, strM91367f);
            TMsgList2 tMsgList2M98395b = c24177j.m98395b(strM86839Q8, ContactDepartmentInfo.class);
            if (tMsgList2M98395b == null) {
                C6335d.m22919d().m23008u().mo22911w(f90914n, unitFid + ",getDeptFromStructure tMsgList is null," + strM86839Q8);
                return false;
            }
            int result = tMsgList2M98395b.getResult();
            ContactDepartmentInfo contactDepartmentInfo = (ContactDepartmentInfo) tMsgList2M98395b.getData();
            if (result != 1 || contactDepartmentInfo == null) {
                break;
            }
            List<ContactsDepartmentInfo> depts = contactDepartmentInfo.getDepts();
            ArrayList arrayList = new ArrayList();
            if (depts != null) {
                arrayList.addAll(depts);
                j11 = 0;
            } else {
                j11 = 0;
                C6335d.m22919d().m23008u().mo22911w(f90914n, unitFid + ",getDeptFromStructure 此单位下无部门数据..delete," + strM86839Q8);
            }
            DeptUnit unit = contactDepartmentInfo.getUnit();
            if (unit != null) {
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    ((ContactsDepartmentInfo) arrayList.get(i11)).setUnit(TextUtils.isEmpty(unit.getName()) ? "" : unit.getName());
                }
            }
            if (isByUnitRefresh) {
                this.f90937k.addAll(arrayList);
                long lastUpdateTime = contactDepartmentInfo.getLastUpdateTime();
                if (lastUpdateTime > j11) {
                    this.f90938l = lastUpdateTime;
                }
                String mcode = contactDepartmentInfo.getMcode();
                if (!TextUtils.isEmpty(mcode)) {
                    this.f90939m = mcode;
                }
            } else {
                if (lastValue == j11) {
                    this.f90928b.m139819o(unitFid);
                }
                if (arrayList.size() > 0) {
                    if (this.f90928b.m139807F(arrayList)) {
                        long lastUpdateTime2 = contactDepartmentInfo.getLastUpdateTime();
                        if (lastUpdateTime2 > j11) {
                            C22775j0.m91371j(this.f90927a, this.f90933g + "_" + unitFid + C37777n.f139419r, String.valueOf(lastUpdateTime2));
                        }
                        if (!TextUtils.isEmpty(contactDepartmentInfo.getMcode())) {
                            String mcode2 = contactDepartmentInfo.getMcode();
                            C22775j0.m91371j(this.f90927a, this.f90933g + "_" + unitFid + f90917q, mcode2);
                        }
                    } else {
                        C6335d.m22919d().m23008u().mo22911w(f90914n, unitFid + "getDeptFromStructure insertfail =" + arrayList.size() + "," + strM86839Q8);
                    }
                }
            }
            lastValue = contactDepartmentInfo.getLastValue();
            if (contactDepartmentInfo.getLastPage() == 1) {
                C6335d.m22919d().m23008u().mo22909i(f90914n, "getDeptFromStructure-------End unitFid = " + unitFid);
                return true;
            }
            strM91367f = "";
        }
    }

    /* renamed from: Q */
    public final String m98350Q(List<ContactsDepartmentInfo> list_t) {
        C35192f c35192f;
        List<PersonsDeptsInfo> listM139984x;
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list_t.size(); i11++) {
            ContactsDepartmentInfo contactsDepartmentInfo = list_t.get(i11);
            if (contactsDepartmentInfo != null && !TextUtils.isEmpty(contactsDepartmentInfo.getId()) && (c35192f = this.f90931e) != null && (listM139984x = c35192f.m139984x(contactsDepartmentInfo.getId())) != null && listM139984x.size() > 0) {
                for (int i12 = 0; i12 < listM139984x.size(); i12++) {
                    sb2.append(listM139984x.get(i12).getUid() + ",");
                }
            }
        }
        if (!TextUtils.isEmpty(sb2.toString()) && sb2.substring(sb2.length() - 1, sb2.length()).equals(",")) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    /* renamed from: U */
    public final String m98353U(String fid_mu) throws SQLException {
        StringBuilder sb2 = new StringBuilder();
        List<PersonsDeptsInfo> listM139979r = this.f90931e.m139979r("", fid_mu);
        if (listM139979r != null && listM139979r.size() > 0) {
            for (int i11 = 0; i11 < listM139979r.size(); i11++) {
                sb2.append(listM139979r.get(i11).getUid() + ",");
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x015e  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m98354V(String fid, int pageSize, long offsetValue, String offsetAuxValue) throws IllegalAccessException, InterruptedException, IllegalArgumentException, UnsupportedEncodingException, InvocationTargetException {
        boolean z11;
        JSONObject jSONObject;
        int iOptInt;
        boolean zM139963C;
        String strM98352T = m98352T(this.f90933g, fid, pageSize, offsetValue, offsetAuxValue);
        try {
            String strM135959g = C33627c.m135959g(strM98352T);
            if (TextUtils.isEmpty(strM135959g)) {
                C6335d.m22919d().m23008u().mo22907e(f90914n, fid + ",getPersonsDeptsData response is null," + strM98352T);
                return false;
            }
            try {
                jSONObject = new JSONObject(strM135959g);
                iOptInt = jSONObject.optInt("result");
            } catch (JSONException e11) {
                e = e11;
                z11 = false;
            }
            if (iOptInt != 1) {
                String strOptString = jSONObject.optString("errorMsg", "");
                C6335d.m22919d().m23008u().mo22907e(f90914n, fid + ",getPersonsDeptsData errorMsg = " + strOptString + ",result=" + iOptInt + "," + strM98352T);
                C24136a.m98221d().m98223b(strM98352T, strOptString);
                return false;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                C6335d.m22919d().m23008u().mo22911w(f90914n, fid + ",getPersonsDeptsData joData is null," + strM98352T);
                return false;
            }
            int iOptInt2 = jSONObjectOptJSONObject.optInt("lastPage");
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list");
            if (jSONArrayOptJSONArray != null) {
                List<PersonsDeptsInfo> list = (List) C41243d.m166798a().m107936s(jSONArrayOptJSONArray.toString(), new g().m2969g());
                if (offsetValue == 0) {
                    boolean zM139974m = this.f90931e.m139974m(Integer.parseInt(fid));
                    C6335d.m22919d().m23008u().mo22909i(f90914n, "getPersonsDeptsData...delete=" + zM139974m + ",fid=" + fid);
                }
                if (list == null || list.size() <= 0) {
                    zM139963C = iOptInt2 == 1;
                } else {
                    zM139963C = this.f90931e.m139963C(list, fid, true);
                    if (!zM139963C) {
                        C6335d.m22919d().m23008u().mo22911w(f90914n, fid + ",getPersonsDeptsData.insertfail size = " + list.size() + "," + strM98352T);
                    }
                }
                if (!zM139963C) {
                    return false;
                }
                String strOptString2 = jSONObjectOptJSONObject.optString("lastAuxValue");
                long jOptLong = jSONObjectOptJSONObject.optLong("lastValue");
                long jOptLong2 = jSONObjectOptJSONObject.optLong("lastGetTime");
                if (jOptLong2 > 0) {
                    Context context = this.f90927a;
                    StringBuilder sb2 = new StringBuilder();
                    z11 = false;
                    try {
                        sb2.append(this.f90933g);
                        sb2.append("_");
                        sb2.append(fid);
                        sb2.append("relation_lastGetTime");
                        C22775j0.m91370i(context, sb2.toString(), Long.valueOf(jOptLong2));
                    } catch (JSONException e12) {
                        e = e12;
                    }
                } else {
                    z11 = false;
                }
                C22775j0.m91370i(this.f90927a, this.f90933g + "_" + fid + "relation_lastValue", Long.valueOf(jOptLong));
                C22775j0.m91371j(this.f90927a, this.f90933g + "_" + fid + "relation_offsetAuxValue", strOptString2);
                if (iOptInt2 == 1 || TextUtils.isEmpty(strOptString2) || jOptLong <= 0) {
                    return true;
                }
                return m98354V(fid, 1000, jOptLong, strOptString2);
            }
            C6335d.m22919d().m23008u().mo22909i(f90914n, fid + ",getPersonsDeptsData e = " + e + "," + strM98352T);
            return z11;
        } catch (Exception e13) {
            C6335d.m22919d().m23008u().mo22907e(f90914n, fid + ",getPersonsDeptsData ex= " + e13 + "," + strM98352T);
            C24136a c24136aM98221d = C24136a.m98221d();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(e13.getMessage());
            sb3.append("");
            c24136aM98221d.m98223b(strM98352T, sb3.toString());
            return false;
        }
    }

    /* renamed from: Y */
    public final boolean m98357Y(String md5Code, String fid, String offsetValue, String offsetAuxValue_t) throws IllegalAccessException, InterruptedException, IllegalArgumentException, UnsupportedEncodingException, InvocationTargetException {
        String strM86990b4 = C21883s.m86990b4(this.f90933g, "byunit", null, null, md5Code, fid, null, Constants.DEFAULT_UIN, offsetValue, "");
        try {
            String strM135959g = C33627c.m135959g(strM86990b4);
            TData tData = !TextUtils.isEmpty(strM135959g) ? (TData) C41243d.m166798a().m107936s(strM135959g, new s().m2969g()) : null;
            if (tData == null) {
                C6335d.m22919d().m23008u().mo22907e(f90914n, fid + "getUnitPersonByStruct tMsgNew null," + strM86990b4);
                return false;
            }
            if (tData.getResult() != 1) {
                C24136a.m98221d().m98223b(strM86990b4, tData.getErrorMsg());
                C6335d.m22919d().m23008u().mo22911w(f90914n, fid + "getUnitPersonByStruct tMsgNew.getResult=" + tData.getResult() + "," + strM86990b4);
                return false;
            }
            TPersonList tPersonList = (TPersonList) tData.getData();
            if (tPersonList == null) {
                C6335d.m22919d().m23008u().mo22911w(f90914n, fid + "getUnitPersonByStruct tList null," + strM86990b4);
                return false;
            }
            List<ContactPersonInfo> list = tPersonList.getList();
            if (list == null) {
                C6335d.m22919d().m23008u().mo22911w(f90914n, fid + "getUnitPersonByStruct --list null," + strM86990b4);
                return false;
            }
            if (TextUtils.isEmpty(offsetValue)) {
                this.f90929c.m139918v(fid, 1);
            }
            for (ContactPersonInfo contactPersonInfo : list) {
                if (contactPersonInfo != null) {
                    contactPersonInfo.setCata(1);
                }
            }
            if (!this.f90929c.m139911r0(list, fid, 1)) {
                C6335d.m22919d().m23008u().mo22911w(f90914n, fid + "getUnitPersonByStruct insertfail," + strM86990b4);
                return false;
            }
            long lastGetTime = tPersonList.getLastGetTime();
            if (lastGetTime > 0) {
                C22775j0.m91370i(this.f90927a, this.f90933g + "_" + fid + "_lastGetTime", Long.valueOf(lastGetTime));
            }
            String str = tPersonList.getLastValue() + "";
            String str2 = tPersonList.getLastAuxValue() + "";
            C22775j0.m91371j(this.f90927a, this.f90933g + "_" + fid + "person_offsetValue", str);
            C22775j0.m91371j(this.f90927a, this.f90933g + "_" + fid + "person_offsetAuxValue", str2);
            if (tPersonList.getLastPage() == 1) {
                return true;
            }
            if (TextUtils.equals(this.f90933g, AccountManager.m97946E().m97969F().getPuid())) {
                return m98358Z(md5Code, fid, str, str2);
            }
            return false;
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22907e(f90914n, fid + "getUnitPersonByStruct  tMsgNew= " + e11 + "," + strM86990b4);
            C24136a c24136aM98221d = C24136a.m98221d();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(e11.getMessage());
            sb2.append("");
            c24136aM98221d.m98223b(strM86990b4, sb2.toString());
            return false;
        }
    }

    /* renamed from: Z */
    public final boolean m98358Z(String md5Code, String fid, String offsetValue, String offsetAuxValue_t) throws IllegalAccessException, InterruptedException, IllegalArgumentException, UnsupportedEncodingException, InvocationTargetException {
        String str;
        String strM86975a4;
        if (m98313e0(fid)) {
            return m98357Y(md5Code, fid, offsetValue, offsetAuxValue_t);
        }
        if (TextUtils.equals("-1", fid)) {
            strM86975a4 = C21883s.m86975a4(this.f90933g, "bycustom", null, null, md5Code, fid, null, Constants.DEFAULT_UIN, offsetValue, offsetAuxValue_t);
            str = fid;
        } else {
            str = fid;
            strM86975a4 = C21883s.m86975a4(this.f90933g, "byunit", null, null, md5Code, str, null, Constants.DEFAULT_UIN, offsetValue, "");
        }
        try {
            String strM135959g = C33627c.m135959g(strM86975a4);
            TMsg_New tMsg_New = !TextUtils.isEmpty(strM135959g) ? (TMsg_New) C41243d.m166798a().m107936s(strM135959g, new r().m2969g()) : null;
            if (tMsg_New == null) {
                C6335d.m22919d().m23008u().mo22911w(f90914n, str + ",getUnitPersonByCont tMsgNew null," + strM86975a4);
                return false;
            }
            if (tMsg_New.getResult() != 1) {
                String errorMsg = tMsg_New.getErrorMsg();
                C24136a.m98221d().m98223b(strM86975a4, errorMsg);
                C6335d.m22919d().m23008u().mo22911w(f90914n, str + ",getUnitPersonByCont tMsgNew result= " + tMsg_New.getResult() + " ,errorMsg= " + errorMsg + "," + strM86975a4);
                return false;
            }
            CataPersons cataPersons = (CataPersons) tMsg_New.getMsg();
            if (cataPersons == null) {
                C6335d.m22919d().m23008u().mo22911w(f90914n, str + ",getUnitPersonByCont cataPersons is null," + strM86975a4);
                return false;
            }
            int i11 = TextUtils.equals(str, "-1") ? 2 : 1;
            if (TextUtils.isEmpty(offsetValue)) {
                boolean zM139918v = this.f90929c.m139918v(str, i11);
                C6335d.m22919d().m23008u().mo22909i(f90914n, str + ",getUnitPersonByCont delete = " + zM139918v);
            }
            cataPersons.updateCata(str);
            List<ContactPersonInfo> allUserList = cataPersons.getAllUserList();
            if (!this.f90929c.m139911r0(allUserList, str, i11)) {
                C6335d.m22919d().m23008u().mo22911w(f90914n, str + ",getUnitPersonByCont insertfail,size=" + allUserList.size() + "," + strM86975a4);
                return false;
            }
            if (TextUtils.isEmpty(offsetValue)) {
                long lastGetTime = tMsg_New.getLastGetTime();
                if (lastGetTime > 0) {
                    C22775j0.m91370i(this.f90927a, this.f90933g + "_" + str + "_lastGetTime", Long.valueOf(lastGetTime));
                }
            }
            PagesOffset pagesOffset = tMsg_New.getPagesOffset();
            if (pagesOffset != null) {
                String str2 = pagesOffset.getLastValue() + "";
                String str3 = pagesOffset.getLastAuxValue() + "";
                C22775j0.m91371j(this.f90927a, this.f90933g + "_" + str + "person_offsetValue", str2);
                C22775j0.m91371j(this.f90927a, this.f90933g + "_" + str + "person_offsetAuxValue", str3);
                if (pagesOffset.getLastPage() != 1) {
                    if (TextUtils.equals(this.f90933g, AccountManager.m97946E().m97969F().getPuid())) {
                        return m98358Z(md5Code, str, str2, str3);
                    }
                    C6335d.m22919d().m23008u().mo22911w(f90914n, "getUnitPersonByCont account is change");
                    return false;
                }
            }
            return true;
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22907e(f90914n, str + ",getUnitPersonByCont tMsgNew = " + e11 + "," + strM86975a4);
            C24136a c24136aM98221d = C24136a.m98221d();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(e11.getMessage());
            sb2.append("");
            c24136aM98221d.m98223b(strM86975a4, sb2.toString());
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b0 */
    public final boolean m98360b0(String str, int i11, long j11, String str2, boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String strM135959g;
        boolean z12;
        boolean z13;
        boolean z14;
        String strM98356X = m98356X(this.f90933g, str, i11, j11, str2);
        try {
            strM135959g = C33627c.m135959g(strM98356X);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22907e(f90914n, str + ",incrementalUpdateByUnit e = " + e11);
            strM135959g = null;
        }
        if (TextUtils.isEmpty(strM135959g)) {
            C6335d.m22919d().m23008u().mo22911w(f90914n, str + ",incrementalUpdateByUnit res empty,return," + strM98356X);
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM135959g);
            int iOptInt = jSONObject.optInt("result");
            if (iOptInt != 1) {
                C6335d.m22919d().m23008u().mo22911w(f90914n, str + ",incrementalUpdateByUnit !=1 = " + iOptInt + "," + strM98356X);
                return false;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                C6335d.m22919d().m23008u().mo22911w(f90914n, str + ",incrementalUpdateByUnit !data = " + strM98356X);
                return false;
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list");
            if (jSONArrayOptJSONArray == null) {
                C6335d.m22919d().m23008u().mo22911w(f90914n, str + ",incrementalUpdateByUnit now nolistdata !!!," + strM98356X);
                return false;
            }
            List<IncrementalUpdatePerson> list = (List) C41243d.m166798a().m107936s(jSONArrayOptJSONArray.toString(), new h().m2969g());
            try {
                if (list == null || list.isEmpty()) {
                    C6335d.m22919d().m23008u().mo22911w(f90914n, str + ",incrementalUpdateByUnit listPerson = " + strM98356X);
                    return false;
                }
                loop0: while (true) {
                    z13 = true;
                    for (IncrementalUpdatePerson incrementalUpdatePerson : list) {
                        if (incrementalUpdatePerson != null) {
                            if (TextUtils.equals(incrementalUpdatePerson.getType(), "1")) {
                                if (z13 && m98337C(incrementalUpdatePerson, str)) {
                                    break;
                                }
                                z13 = false;
                            } else if (TextUtils.equals(incrementalUpdatePerson.getType(), "2")) {
                                if (z13 && m98345K(incrementalUpdatePerson, str)) {
                                    break;
                                }
                                z13 = false;
                            } else {
                                continue;
                            }
                        }
                    }
                }
                if (!z13) {
                    return false;
                }
                int iOptInt2 = jSONObjectOptJSONObject.optInt("lastPage");
                String strOptString = jSONObjectOptJSONObject.optString("lastAuxValue");
                long jOptLong = jSONObjectOptJSONObject.optLong("lastValue");
                if (jOptLong > 0) {
                    Context context = this.f90927a;
                    StringBuilder sb2 = new StringBuilder();
                    z14 = false;
                    sb2.append(this.f90933g);
                    sb2.append("_");
                    sb2.append(str);
                    sb2.append("inc_lastValue");
                    C22775j0.m91370i(context, sb2.toString(), Long.valueOf(jOptLong));
                } else {
                    z14 = false;
                }
                if (!TextUtils.isEmpty(strOptString)) {
                    C22775j0.m91371j(this.f90927a, this.f90933g + "_" + str + "_lastAuxValue", strOptString);
                }
                return (iOptInt2 == 1 || TextUtils.isEmpty(strOptString) || jOptLong <= 0) ? z13 : !TextUtils.equals(this.f90933g, AccountManager.m97946E().m97969F().getPuid()) ? z14 : m98360b0(str, 300, jOptLong, strOptString, z11);
            } catch (JSONException e12) {
                e = e12;
                z12 = i11;
                C6335d.m22919d().m23008u().mo22909i(f90914n, str + ",incrementalUpdateByUnit JSONException = " + e + "," + strM98356X);
                return z12;
            }
        } catch (JSONException e13) {
            e = e13;
            z12 = 0;
        }
    }

    /* renamed from: f0 */
    public final List<ContactsDepartmentInfo> m98363f0(List<ContactsDepartmentInfo> menuOneList, List<ContactsDepartmentInfo> resourceList) {
        ArrayList arrayList = new ArrayList();
        for (ContactsDepartmentInfo contactsDepartmentInfo : resourceList) {
            if (!menuOneList.contains(contactsDepartmentInfo)) {
                arrayList.add(contactsDepartmentInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: h0 */
    public void m98365h0(final InterfaceC26057a listener) {
        if (C33960f.m137136l(this.f90927a)) {
            m98366i0(listener, false);
            return;
        }
        C6335d.m22919d().m23008u().mo22911w(f90914n, "loadContactData...net error return");
        if (listener != null) {
            listener.onPostExecute(null);
        }
    }

    /* renamed from: i0 */
    public final void m98366i0(final InterfaceC26057a listener, boolean firstFlag) {
        if (f90922v) {
            C6335d.m22919d().m23008u().mo22911w(f90914n, "initUnitAndDeptData--return--同步状态：" + f90922v);
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f90914n, "loadContactData Start firstFlag = " + firstFlag);
        if (listener != null) {
            listener.onPreExecute();
        }
        C40496a.m164887c().mo31222a(new e(firstFlag)).mo31205b(new d(listener));
    }

    /* renamed from: k0 */
    public void m98368k0(final InterfaceC26057a listener) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (f90922v) {
            C6335d.m22919d().m23008u().mo22911w(f90914n, "loadContactTeamData isLoading ,return...");
            if (listener != null) {
                listener.onPostExecute(null);
                return;
            }
            return;
        }
        C22775j0.m91372k(this.f90927a, this.f90933g + "_-1" + f90917q);
        m98369l0(false, listener);
    }

    /* renamed from: o0 */
    public final void m98371o0(List<MultipleUnitsInfo> unitConfigInfos) {
        if (unitConfigInfos == null) {
            C6335d.m22919d().m23008u().mo22911w(f90914n, "saveAddressbook is empty ");
            return;
        }
        ArrayList<MultipleUnitsInfo> arrayList = new ArrayList();
        try {
            String strM91367f = C22775j0.m91367f(this.f90927a, f90913C, "");
            if (!TextUtils.isEmpty(strM91367f)) {
                List list = (List) C41243d.m166798a().m107936s(strM91367f, new c().m2969g());
                if (list != null) {
                    arrayList.addAll(list);
                }
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22907e(f90914n, "saveAddressbook e1= " + e11);
        }
        C6335d.m22919d().m23008u().mo22909i(f90914n, "saveAddressbook is size== " + arrayList.size());
        if (arrayList.size() == 0) {
            for (MultipleUnitsInfo multipleUnitsInfo : unitConfigInfos) {
                if (multipleUnitsInfo != null && multipleUnitsInfo.getAddressbookDataType() == 1) {
                    m98338D(String.valueOf(multipleUnitsInfo.getFid()));
                }
            }
        } else {
            for (MultipleUnitsInfo multipleUnitsInfo2 : unitConfigInfos) {
                if (multipleUnitsInfo2 != null) {
                    for (MultipleUnitsInfo multipleUnitsInfo3 : arrayList) {
                        if (multipleUnitsInfo3 != null && multipleUnitsInfo3.getFid() == multipleUnitsInfo2.getFid() && multipleUnitsInfo2.getAddressbookDataType() != multipleUnitsInfo3.getAddressbookDataType()) {
                            m98338D(String.valueOf(multipleUnitsInfo2.getFid()));
                        }
                    }
                }
            }
        }
        C22775j0.m91371j(this.f90927a, f90913C, C41243d.m166798a().m107913D(unitConfigInfos));
        C6335d.m22919d().m23008u().mo22905d(f90914n, "saveAddressbook is end...");
    }

    /* renamed from: p0 */
    public final void m98372p0(List<SpecialCareInfo> allData) {
        if (allData == null) {
            return;
        }
        if (this.f90935i == null) {
            this.f90935i = new CopyOnWriteArrayList<>();
        }
        this.f90935i.clear();
        this.f90935i.addAll(allData);
    }

    /* renamed from: q0 */
    public void m98373q0() {
        if (!C33960f.m137136l(this.f90927a)) {
            C6335d.m22919d().m23008u().mo22911w(f90914n, "syncContactData Network is error..,return");
            return;
        }
        if (AccountManager.m97946E().m98013d0()) {
            m98377u0();
            if (((Boolean) C22775j0.m91366e(this.f90927a, this.f90933g + "_" + f90924x, Boolean.FALSE)).booleanValue()) {
                m98374r0();
            } else {
                m98366i0(null, true);
            }
        }
    }

    /* renamed from: r0 */
    public final void m98374r0() {
        C22775j0.m91373l(this.f90927a, this.f90933g + "_" + f90925y);
        boolean zBooleanValue = ((Boolean) C22775j0.m91366e(this.f90927a, this.f90933g + "_" + f90926z, Boolean.FALSE)).booleanValue();
        String fid = AccountManager.m97946E().m97969F().getFid();
        if (TextUtils.equals(fid, C10882d.f36811a) && !zBooleanValue) {
            m98367j0(new k(), fid, true);
        }
        if (TextUtils.equals(fid, C10882d.f36811a)) {
            long jM91365d = C22775j0.m91365d(this.f90927a, this.f90933g + "_" + f90911A, 0L);
            C6335d.m22919d().m23008u().mo22909i(f90914n, "tFix updateTime1385 " + jM91365d + " isSynced " + zBooleanValue);
        }
    }

    /* renamed from: s0 */
    public LiveData<Boolean> m98375s0() {
        if (!C33960f.m137136l(this.f90927a)) {
            this.f90932f.postValue(Boolean.FALSE);
        } else if (!f90922v) {
            m98366i0(null, false);
        }
        return this.f90932f;
    }

    /* renamed from: t0 */
    public void m98376t0(LifecycleOwner owner, Observer<Boolean> observer) {
        if (owner == null || observer == null) {
            return;
        }
        this.f90932f.observe(owner, observer);
        m98375s0();
    }

    /* renamed from: v0 */
    public final boolean m98378v0(String unitFid) throws IllegalAccessException, InterruptedException, IllegalArgumentException, UnsupportedEncodingException, InvocationTargetException {
        int iM91364c = C22775j0.m91364c(this.f90927a, this.f90933g + "_" + unitFid + "_getAllContactSuccess", 0);
        C6335d.m22919d().m23008u().mo22909i(f90914n, "updatePersonDeptRelation=" + iM91364c + ",=" + unitFid);
        if (iM91364c == 1) {
            long jM91365d = C22775j0.m91365d(this.f90927a, this.f90933g + "_" + unitFid + "inc_lastValue", 0L);
            if (jM91365d <= 0) {
                long jM91365d2 = C22775j0.m91365d(this.f90927a, this.f90933g + "_" + unitFid + "_lastGetTime", 0L);
                long jM91365d3 = C22775j0.m91365d(this.f90927a, this.f90933g + "_" + unitFid + "relation_lastGetTime", 0L);
                long jMin = Math.min(jM91365d2, jM91365d3);
                C6335d.m22919d().m23008u().mo22905d(f90914n, "增量更新 updatePersonDeptRelation lastGetTime=" + jM91365d2 + ",relation=" + jM91365d3);
                jM91365d = jMin;
            }
            m98360b0(unitFid, 300, jM91365d, C22775j0.m91367f(this.f90927a, this.f90933g + "_" + unitFid + "_lastAuxValue", ""), true);
            return true;
        }
        boolean zM98358Z = m98358Z("", unitFid, C22775j0.m91367f(this.f90927a, this.f90933g + "_" + unitFid + "person_offsetValue", ""), C22775j0.m91367f(this.f90927a, this.f90933g + "_" + unitFid + "person_offsetAuxValue", ""));
        long jM91365d4 = C22775j0.m91365d(this.f90927a, this.f90933g + "_" + unitFid + "relation_lastValue", 0L);
        String strM91367f = C22775j0.m91367f(this.f90927a, this.f90933g + "_" + unitFid + "relation_offsetAuxValue", "");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        sb2.append(strM91367f);
        boolean zM98354V = m98354V(unitFid, 1000, jM91365d4, sb2.toString()) & zM98358Z;
        C6335d.m22919d().m23008u().mo22909i(f90914n, "结束全量更新 isSuccess= " + zM98354V + ",unitFid=" + unitFid);
        if (zM98354V) {
            C22775j0.m91369h(this.f90927a, this.f90933g + "_" + unitFid + "_getAllContactSuccess", 1);
            return zM98354V;
        }
        C22775j0.m91369h(this.f90927a, this.f90933g + "_" + unitFid + "_getAllContactSuccess", 0);
        return zM98354V;
    }

    public C24169d(Context mContext, String puid) {
        this.f90927a = mContext;
        this.f90933g = puid;
        this.f90928b = C35187a.m139803v(mContext);
        this.f90929c = C35189c.m139842N(mContext);
        this.f90930d = C35188b.m139832k(mContext);
        this.f90931e = C35192f.m139960t(mContext);
        m98361c0();
    }

    /* renamed from: N */
    public static List<ContactPersonInfo> m98306N(String uid) throws Throwable {
        List<ContactPersonInfo> listM139859H = C35189c.m139842N(C6759c.m24570a()).m139859H(uid);
        if (!C33960f.m137131g(listM139859H)) {
            for (ContactPersonInfo contactPersonInfo : listM139859H) {
                if (contactPersonInfo != null) {
                    C6335d.m22919d().m23008u().mo22911w(f90914n, "getErrorUserData uid = " + uid + ",name=" + contactPersonInfo.getName() + ",fid=" + contactPersonInfo.getFid() + ",cata=" + contactPersonInfo.getCata() + ",unitFid=" + contactPersonInfo.getUnitFid() + ",nick=" + contactPersonInfo.getNick() + ",alias=" + contactPersonInfo.getAlias() + ",dept=" + contactPersonInfo.getDeptDesc() + ",pic=" + contactPersonInfo.getPic());
                }
            }
        }
        ContactPersonInfo contactPersonInfoM98629e = C24201q.m98625c().m98629e(uid);
        if (contactPersonInfoM98629e != null) {
            C6335d.m22919d().m23008u().mo22911w(f90914n, "getErrorUserData from cache uid = " + uid + ",name=" + contactPersonInfoM98629e.getName() + ",fid=" + contactPersonInfoM98629e.getFid() + ",cata=" + contactPersonInfoM98629e.getCata() + ",unitFid=" + contactPersonInfoM98629e.getUnitFid() + ",nick=" + contactPersonInfoM98629e.getNick() + ",alias=" + contactPersonInfoM98629e.getAlias() + ",dept=" + contactPersonInfoM98629e.getDeptDesc() + ",pic=" + contactPersonInfoM98629e.getPic());
        }
        return listM139859H;
    }

    /* renamed from: S */
    public static C24169d m98307S(Context mContext) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        C24169d c24169d = f90923w;
        if (c24169d == null || !TextUtils.equals(c24169d.f90933g, puid)) {
            f90923w = new C24169d(mContext.getApplicationContext(), puid);
            C6335d.m22919d().m23008u().mo22909i(f90914n, "instance.mPuid = " + f90923w.f90933g + " ;p=" + puid);
        }
        return f90923w;
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m98308a(C24169d c24169d) throws InterruptedException {
        OffsetDataList offsetDataList;
        c24169d.getClass();
        C6335d.m22919d().m23008u().mo22905d(f90914n, "start getSchoolPrivacyConfig....");
        try {
            offsetDataList = (OffsetDataList) C41243d.m166798a().m107936s(C33627c.m135962j(String.format("https://useryd.chaoxing.com/apis/school/getSchoolPrivacyConfig?puid=%s", c24169d.f90933g), new C40045b().mo132436a()), c24169d.new j().m2969g());
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22907e(f90914n, "getSchoolPrivacyConfig e=" + e11);
            offsetDataList = null;
        }
        if (offsetDataList != null && offsetDataList.getResult() == 1) {
            OffsetData data = offsetDataList.getData();
            if (data != null && data.getList() != null) {
                List list = data.getList();
                List<MultipleUnitsInfo> listM139835j = c24169d.f90930d.m139835j();
                if (listM139835j != null && !listM139835j.isEmpty()) {
                    for (int i11 = 0; i11 < listM139835j.size(); i11++) {
                        MultipleUnitsInfo multipleUnitsInfo = listM139835j.get(i11);
                        String fid = multipleUnitsInfo.getFid();
                        int i12 = 0;
                        while (true) {
                            if (i12 < list.size()) {
                                if (TextUtils.equals(fid, ((UserUnitInfo) list.get(i12)).getFid() + "")) {
                                    multipleUnitsInfo.setIsOpenUnit("1");
                                    c24169d.f90930d.m139840p(multipleUnitsInfo);
                                    break;
                                }
                                i12++;
                            }
                        }
                    }
                    C6335d.m22919d().m23008u().mo22905d(f90914n, "end getSchoolPrivacyConfig....");
                    return Boolean.TRUE;
                }
                C6335d.m22919d().m23008u().mo22911w(f90914n, "getSchoolPrivacyConfig multipleUnitsInfos is empty");
                return Boolean.FALSE;
            }
            C6335d.m22919d().m23008u().mo22907e(f90914n, "getSchoolPrivacyConfig data.getData is empty");
            return Boolean.FALSE;
        }
        C6335d.m22919d().m23008u().mo22907e(f90914n, "getSchoolPrivacyConfig data.getResult is error");
        return Boolean.FALSE;
    }

    /* renamed from: b */
    public static /* synthetic */ Object m98309b(C24169d c24169d) throws InterruptedException {
        c24169d.getClass();
        Account accountM97969F = AccountManager.m97946E().m97969F();
        String uid = accountM97969F.getUid();
        if (!TextUtils.isEmpty(uid)) {
            ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(c24169d.f90927a).m139874Q(uid);
            if (contactPersonInfoM139874Q != null) {
                contactPersonInfoM139874Q.setName(accountM97969F.getName());
                contactPersonInfoM139874Q.setNick(accountM97969F.getNick());
                contactPersonInfoM139874Q.setPic(accountM97969F.getPic());
                contactPersonInfoM139874Q.setFullpinyin(accountM97969F.getFullpinyin());
                contactPersonInfoM139874Q.setSimplepinyin(accountM97969F.getSimplepinyin());
                contactPersonInfoM139874Q.setDept(accountM97969F.getDept());
                contactPersonInfoM139874Q.setFid(accountM97969F.getFid());
                contactPersonInfoM139874Q.setSex(accountM97969F.getSex());
                C35189c.m139842N(c24169d.f90927a).m139862I0(contactPersonInfoM139874Q, "");
            }
            ContactPersonInfo contactPersonInfoM139950o = C35191e.m139942m(c24169d.f90927a).m139950o(uid);
            if (contactPersonInfoM139950o != null) {
                contactPersonInfoM139950o.setName(accountM97969F.getName());
                contactPersonInfoM139950o.setNick(accountM97969F.getNick());
                contactPersonInfoM139950o.setPic(accountM97969F.getPic());
                contactPersonInfoM139950o.setFullpinyin(accountM97969F.getFullpinyin());
                contactPersonInfoM139950o.setSimplepinyin(accountM97969F.getSimplepinyin());
                contactPersonInfoM139950o.setDept(accountM97969F.getDept());
                contactPersonInfoM139950o.setFid(accountM97969F.getFid());
                contactPersonInfoM139950o.setSex(accountM97969F.getSex());
                C35189c.m139842N(c24169d.f90927a).m139862I0(contactPersonInfoM139950o, "");
            }
        }
        return null;
    }

    /* renamed from: C */
    public final boolean m98337C(IncrementalUpdatePerson incrementalUpdatePerson, String unitFid) {
        boolean zIsEmpty = TextUtils.isEmpty(incrementalUpdatePerson.getUid());
        boolean zIsEmpty2 = TextUtils.isEmpty(incrementalUpdatePerson.getPuid());
        boolean z11 = false;
        if (zIsEmpty && zIsEmpty2) {
            C6335d.m22919d().m23008u().mo22907e(f90914n, unitFid + ",addPerson2Unit itemPuidEmpty,UidEmpty,return..");
            return false;
        }
        ContactPersonInfo user = incrementalUpdatePerson.getUser();
        if (user == null) {
            return true;
        }
        if (TextUtils.equals(unitFid, "-1")) {
            user.setCata(2);
        } else {
            user.setCata(1);
        }
        boolean zM139923x0 = this.f90929c.m139923x0(user, unitFid, "addPerson2Unit");
        PersonsDeptsInfo personsDeptsInfo = new PersonsDeptsInfo();
        personsDeptsInfo.setFid(incrementalUpdatePerson.getFid());
        personsDeptsInfo.setUid(incrementalUpdatePerson.getUid());
        personsDeptsInfo.setDeptid(incrementalUpdatePerson.getDeptid());
        personsDeptsInfo.setRootDeptid(incrementalUpdatePerson.getRootDeptid());
        if (!TextUtils.isEmpty(incrementalUpdatePerson.getPpath())) {
            personsDeptsInfo.setPpath(incrementalUpdatePerson.getPpath());
        }
        if (!TextUtils.isEmpty(incrementalUpdatePerson.getCategory())) {
            personsDeptsInfo.setCategory(incrementalUpdatePerson.getCategory());
        }
        if (zM139923x0 && this.f90931e.m139964D(personsDeptsInfo, unitFid)) {
            z11 = true;
        }
        if (!z11) {
            C6335d.m22919d().m23008u().mo22911w(f90914n, unitFid + ",addPerson2Unit fail ,return false =" + incrementalUpdatePerson.getDeptid());
        }
        return z11;
    }

    /* renamed from: D */
    public void m98338D(String fid) {
        C6335d.m22919d().m23008u().mo22909i(f90914n, "clearLocalFlags fid = " + fid);
        C22775j0.m91373l(this.f90927a, this.f90933g + "_" + fid + "inc_lastValue");
        C22775j0.m91373l(this.f90927a, this.f90933g + "_" + fid + "_lastAuxValue");
        C22775j0.m91373l(this.f90927a, this.f90933g + "_" + fid + "_getAllContactSuccess");
        C22775j0.m91373l(this.f90927a, this.f90933g + "_" + fid + f90917q);
        C22775j0.m91373l(this.f90927a, this.f90933g + "_" + fid + "_lastGetTime");
        C22775j0.m91373l(this.f90927a, this.f90933g + "_" + fid + "person_offsetValue");
        C22775j0.m91373l(this.f90927a, this.f90933g + "_" + fid + "dept_offsetValue");
        C22775j0.m91373l(this.f90927a, this.f90933g + "_" + fid + "person_offsetAuxValue");
        C22775j0.m91373l(this.f90927a, this.f90933g + "_" + fid + "relation_lastGetTime");
        C22775j0.m91373l(this.f90927a, this.f90933g + "_" + fid + "relation_lastValue");
        C22775j0.m91373l(this.f90927a, this.f90933g + "_" + fid + "relation_offsetAuxValue");
    }

    /* renamed from: E */
    public final void m98339E() throws IllegalAccessException, InterruptedException, SQLException, IllegalArgumentException, InvocationTargetException {
        C6335d.m22919d().m23008u().mo22909i(f90914n, "------clearUserAllDao---------startTime-------");
        C35188b c35188b = this.f90930d;
        if (c35188b != null) {
            boolean zM139834i = c35188b.m139834i();
            C6335d.m22919d().m23008u().mo22909i(f90914n, "clearUserAllDao multipUnitsDao.deleteAll..." + zM139834i);
        }
        List<ContactsDepartmentInfo> listM139826w = this.f90928b.m139826w(false);
        if (listM139826w != null && !listM139826w.isEmpty()) {
            if (this.f90928b != null) {
                C6335d.m22919d().m23008u().mo22909i(f90914n, "clearUserAllDao...departmentInfoDao.deleteUnitAllDept");
                this.f90928b.m139818n();
            }
            if (this.f90929c != null) {
                C6335d.m22919d().m23008u().mo22909i(f90914n, "clearUserAllDao...personInfoDao.deleteUnitContactPerson");
                this.f90929c.m139916u();
            }
            C35192f c35192f = this.f90931e;
            if (c35192f != null) {
                List<PersonsDeptsInfo> listM139980s = c35192f.m139980s(listM139826w);
                this.f90931e.m139975n(listM139826w);
                if (listM139980s != null && !listM139980s.isEmpty()) {
                    Iterator<PersonsDeptsInfo> it = listM139980s.iterator();
                    while (it.hasNext()) {
                        String uid = it.next().getUid();
                        if (!TextUtils.isEmpty(uid) && this.f90931e.m139983w(uid) == 0) {
                            this.f90929c.m139912s(uid, "-1");
                            C6335d.m22919d().m23008u().mo22909i(f90914n, "deleteTeamPerson -1 uid = " + uid);
                        }
                    }
                }
            }
        } else {
            if (this.f90928b != null) {
                C6335d.m22919d().m23008u().mo22909i(f90914n, "clearUserAllDao...departmentInfoDao.deleteAll");
                this.f90928b.m139813i();
            }
            if (this.f90931e != null) {
                C6335d.m22919d().m23008u().mo22909i(f90914n, "clearUserAllDao...personsDeptsDao.deleteAll");
                this.f90931e.m139972k();
            }
            if (this.f90929c != null) {
                C6335d.m22919d().m23008u().mo22909i(f90914n, "clearUserAllDao...personInfoDao.deleteAllContactPerson");
                this.f90929c.m139905o();
            }
        }
        C6335d.m22919d().m23008u().mo22909i(f90914n, "------clearUserAllDao---------endTime-------");
    }

    /* renamed from: F */
    public final void m98340F(String unitfid) {
        if (TextUtils.isEmpty(unitfid)) {
            return;
        }
        C24190i.m98503i(this.f90927a).m98506e(unitfid, this.f90931e.m139969h(unitfid), true);
    }

    /* renamed from: G */
    public final void m98341G(List<MultipleUnitsInfo> listMultipUnits) throws SQLiteException, InterruptedException {
        C6335d.m22919d().m23008u().mo22909i(f90914n, "deleteNotFidsData startTime....");
        m98342H(listMultipUnits);
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < listMultipUnits.size(); i11++) {
            stringBuffer.append(listMultipUnits.get(i11).getFid());
            stringBuffer.append(",");
        }
        C6335d.m22919d().m23008u().mo22909i(f90914n, "deleteNotfidPerson..." + ((Object) stringBuffer));
        this.f90928b.m139814j(stringBuffer.toString());
        this.f90931e.m139976o(stringBuffer.toString());
        this.f90929c.m139914t(stringBuffer.toString());
        C6335d.m22919d().m23008u().mo22909i(f90914n, "deleteNotFidsData endTime....");
    }

    /* renamed from: H */
    public final void m98342H(List<MultipleUnitsInfo> listMultipUnits) {
        C40496a.m164886b().mo31222a(new i(listMultipUnits)).execute();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m98343I(String puid, String unitfid, int deptid, ContactPersonInfo incUpdatePerson) {
        boolean zM139971j;
        List<PersonsDeptsInfo> listM139981u;
        boolean z11 = false;
        if (TextUtils.isEmpty(puid)) {
            C6335d.m22919d().m23008u().mo22911w(f90914n, "deleteOnePerson per nul return");
            return false;
        }
        PersonsDeptsInfo personsDeptsInfo = new PersonsDeptsInfo();
        personsDeptsInfo.setUnitFid(unitfid);
        personsDeptsInfo.setPuid(puid);
        personsDeptsInfo.setDeptid(deptid);
        try {
            if (this.f90931e.m139966F(puid, deptid, unitfid)) {
                zM139971j = this.f90931e.m139971j(personsDeptsInfo, unitfid);
                if (!zM139971j) {
                    try {
                        C6335d.m22919d().m23008u().mo22911w(f90914n, zM139971j + " =deleteOnePerson delete = " + unitfid + "; deptid = " + deptid + "; puid = " + puid);
                    } catch (Exception e11) {
                        e = e11;
                        C6335d.m22919d().m23008u().mo22908e(f90914n, "deleteOnePersonByPuid e = ", e);
                        listM139981u = this.f90931e.m139981u(puid, unitfid);
                        if (listM139981u == null) {
                            if (!this.f90929c.m139846A0(puid, unitfid)) {
                            }
                        }
                        return z11;
                    }
                }
            } else {
                zM139971j = true;
            }
        } catch (Exception e12) {
            e = e12;
            zM139971j = true;
        }
        listM139981u = this.f90931e.m139981u(puid, unitfid);
        if (listM139981u == null && !listM139981u.isEmpty()) {
            if (incUpdatePerson != null) {
                if (TextUtils.equals(unitfid, "-1")) {
                    incUpdatePerson.setCata(2);
                } else {
                    incUpdatePerson.setCata(1);
                }
                if (zM139971j && this.f90929c.m139923x0(incUpdatePerson, unitfid, "deleteOnePersonByPuid")) {
                    z11 = true;
                }
                if (!z11) {
                    C6335d.m22919d().m23008u().mo22911w(f90914n, "deleteOnePerson...ii=" + unitfid + ";deptid = " + deptid + ";puid =" + puid);
                }
            } else {
                return zM139971j;
            }
        } else if (!this.f90929c.m139846A0(puid, unitfid)) {
            if (zM139971j && this.f90929c.m139922x(puid, unitfid)) {
                z11 = true;
            }
            if (!z11) {
                C6335d.m22919d().m23008u().mo22911w(f90914n, "deleteOnePerson...ffff=" + unitfid + ";deptid = " + deptid + ";puid =" + puid);
            }
        } else {
            return zM139971j;
        }
        return z11;
    }

    /* renamed from: J */
    public final boolean m98344J(String uid, String unitfid, int deptid, ContactPersonInfo incUpdatePerson) throws InterruptedException {
        boolean zM139971j;
        boolean z11 = false;
        if (TextUtils.isEmpty(uid)) {
            C6335d.m22919d().m23008u().mo22911w(f90914n, "deleteOnePerson per nul return");
            return false;
        }
        PersonsDeptsInfo personsDeptsInfo = new PersonsDeptsInfo();
        personsDeptsInfo.setUnitFid(unitfid);
        personsDeptsInfo.setUid(uid);
        personsDeptsInfo.setDeptid(deptid);
        if (this.f90931e.m139965E(uid, deptid, unitfid)) {
            zM139971j = this.f90931e.m139971j(personsDeptsInfo, unitfid);
            if (!zM139971j) {
                C6335d.m22919d().m23008u().mo22911w(f90914n, zM139971j + " =deleteOnePerson delete = " + unitfid + "; deptid = " + deptid + "; uid = " + uid);
            }
        } else {
            zM139971j = true;
        }
        List<PersonsDeptsInfo> listM139982v = this.f90931e.m139982v(uid, unitfid);
        if (listM139982v != null && !listM139982v.isEmpty()) {
            if (incUpdatePerson != null) {
                if (TextUtils.equals(unitfid, "-1")) {
                    incUpdatePerson.setCata(2);
                } else {
                    incUpdatePerson.setCata(1);
                }
                if (zM139971j && this.f90929c.m139923x0(incUpdatePerson, unitfid, "deleteOnePersonByUid")) {
                    z11 = true;
                }
                if (!z11) {
                    C6335d.m22919d().m23008u().mo22911w(f90914n, "deleteOnePerson...ii=" + unitfid + ";deptid = " + deptid + ";uid =" + uid);
                }
                return z11;
            }
        } else if (this.f90929c.m139927z0(uid, unitfid)) {
            if (zM139971j && this.f90929c.m139924y(uid, unitfid)) {
                z11 = true;
            }
            if (!z11) {
                C6335d.m22919d().m23008u().mo22911w(f90914n, "deleteOnePerson...ffff=" + unitfid + ";deptid = " + deptid + ";uid =" + uid);
            }
            return z11;
        }
        return zM139971j;
    }

    /* renamed from: K */
    public final boolean m98345K(IncrementalUpdatePerson incrementalUpdatePerson, String unitFid) throws InterruptedException {
        boolean z11;
        String uids = incrementalUpdatePerson.getUids();
        String uid = incrementalUpdatePerson.getUid();
        String puids = incrementalUpdatePerson.getPuids();
        String puid = incrementalUpdatePerson.getPuid();
        boolean zM98343I = true;
        if (!TextUtils.isEmpty(uids)) {
            String[] strArrSplit = uids.split(",");
            if (strArrSplit != null && strArrSplit.length > 0) {
                z11 = true;
                for (String str : strArrSplit) {
                    if (!TextUtils.isEmpty(str)) {
                        ContactPersonInfo contactPersonInfoM98351R = m98351R(incrementalUpdatePerson, str);
                        if (z11 && m98344J(str, unitFid, incrementalUpdatePerson.getDeptid(), contactPersonInfoM98351R)) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    }
                }
                zM98343I = z11;
            }
        } else if (!TextUtils.isEmpty(uid)) {
            zM98343I = m98344J(uid, unitFid, incrementalUpdatePerson.getDeptid(), incrementalUpdatePerson.getUser());
        } else if (!TextUtils.isEmpty(puids)) {
            String[] strArrSplit2 = puids.split(",");
            if (strArrSplit2.length > 0) {
                z11 = true;
                for (String str2 : strArrSplit2) {
                    if (!TextUtils.isEmpty(str2)) {
                        ContactPersonInfo contactPersonInfoM98351R2 = m98351R(incrementalUpdatePerson, str2);
                        if (z11 && m98343I(str2, unitFid, incrementalUpdatePerson.getDeptid(), contactPersonInfoM98351R2)) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    }
                }
                zM98343I = z11;
            }
        } else if (!TextUtils.isEmpty(puid)) {
            zM98343I = m98343I(puid, unitFid, incrementalUpdatePerson.getDeptid(), incrementalUpdatePerson.getUser());
        }
        if (!zM98343I) {
            C6335d.m22919d().m23008u().mo22911w(f90914n, unitFid + ",deletePersonFromUnit uids==" + TextUtils.isEmpty(uids) + ",dept=" + incrementalUpdatePerson.getDeptid());
        }
        return zM98343I;
    }

    /* renamed from: M */
    public final void m98347M(String uid, String lastValue, List<SpecialCareInfo> allData) {
        C6335d.m22919d().m23008u().mo22909i(f90914n, uid + "=getCareListFormService=" + lastValue);
        ((InterfaceC37554b) C32535s.m132434f("https://im.chaoxing.com/").m160426g(InterfaceC37554b.class)).m154423c(uid, lastValue).observeForever(new l(allData, uid));
    }

    /* renamed from: R */
    public final ContactPersonInfo m98351R(IncrementalUpdatePerson incrementalUpdatePerson, String id2) {
        Map<String, ContactPersonInfo> users = incrementalUpdatePerson.getUsers();
        if (users != null && !users.isEmpty()) {
            return users.get(id2);
        }
        return null;
    }

    /* renamed from: T */
    public final String m98352T(String mPuid, String fid, int pageSize, long offsetValue, String offsetAuxValue) {
        if (m98313e0(fid)) {
            return C21883s.m86907V6(mPuid, fid, pageSize, offsetValue, offsetAuxValue);
        }
        return C21883s.m86893U6(mPuid, fid, pageSize, offsetValue, offsetAuxValue);
    }

    /* renamed from: W */
    public final void m98355W() {
        C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.study.contacts.b
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C24169d.m98308a(this.f90741a);
            }
        }).execute();
    }

    /* renamed from: X */
    public final String m98356X(String puid, String unitFid, int pageSize, long offsetValue, String offsetAuxValue) {
        if (m98313e0(unitFid)) {
            return C21883s.m86867S8(puid, unitFid, pageSize, offsetValue, offsetAuxValue);
        }
        return C21883s.m86853R8(puid, unitFid, pageSize, offsetValue, offsetAuxValue);
    }

    /* renamed from: a0 */
    public final List<MultipleUnitsInfo> m98359a0() throws InterruptedException {
        C6335d.m22919d().m23008u().mo22909i(f90914n, "getUserUnitList start----- ");
        TMsgList tMsgListM98392b = new C24176i(this.f90927a).m98392b(C21883s.m86808O5(this.f90933g, "contacts"), MultipleUnitsInfo.class);
        if (tMsgListM98392b != null && tMsgListM98392b.getResult() == 1) {
            ArrayList arrayList = new ArrayList();
            List msg = tMsgListM98392b.getMsg();
            if (msg != null && msg.size() != 0) {
                arrayList.addAll(msg);
                boolean zM139834i = this.f90930d.m139834i();
                boolean zM139838n = this.f90930d.m139838n(arrayList);
                C6335d.m22919d().m23008u().mo22909i(f90914n, "getUserUnitList deleteAll=" + zM139834i + ",insertAll=" + zM139838n + ",size=" + arrayList.size());
                m98355W();
                return arrayList;
            }
            C6335d.m22919d().m23008u().mo22911w(f90914n, "getUserUnitList list_mu is empty,return");
            return arrayList;
        }
        C6335d.m22919d().m23008u().mo22907e(f90914n, "getUserUnitList rep is error,return");
        return null;
    }

    /* renamed from: c0 */
    public final void m98361c0() {
        C6335d.m22919d().m23008u().mo22909i(f90914n, "initCareList...");
        C40496a.m164887c().mo31222a(new o()).execute();
    }

    /* renamed from: d0 */
    public final void m98362d0(String uid, List<SpecialCareInfo> allData) {
        C40496a.m164887c().mo31222a(new n(allData, uid)).mo31205b(new m());
    }

    /* renamed from: g0 */
    public void m98364g0(boolean force) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (TextUtils.isEmpty(uid)) {
            C6335d.m22919d().m23008u().mo22909i(f90914n, "loadCareList = isEmpty(uid)");
            return;
        }
        String strM91367f = C22775j0.m91367f(C6759c.m24570a(), f90912B + uid, "");
        if (!force && !TextUtils.isEmpty(strM91367f)) {
            return;
        }
        m98347M(uid, "", new ArrayList());
    }

    /* renamed from: j0 */
    public void m98367j0(final InterfaceC26057a listener, final String unitFid, final boolean needReload) {
        C6335d.m22919d().m23008u().mo22909i(f90914n, "loadContactInteriorData needReload = " + needReload);
        if (this.f90936j) {
            return;
        }
        this.f90936j = true;
        if (listener != null) {
            listener.onPreExecute();
        }
        C40496a.m164887c().mo31222a(new q(unitFid, needReload)).mo31205b(new p(listener));
    }

    /* renamed from: l0 */
    public final void m98369l0(final boolean reload, final InterfaceC26057a listener) {
        C6335d.m22919d().m23008u().mo22909i(f90914n, "loadContactTeamData ...");
        if (listener != null) {
            listener.onPreExecute();
        }
        C40496a.m164887c().mo31222a(new b()).mo31205b(new a(listener));
    }

    /* renamed from: m0 */
    public final boolean m98370m0(String unitFid) throws IllegalAccessException, InterruptedException, IllegalArgumentException, UnsupportedEncodingException, InvocationTargetException {
        C6335d.m22919d().m23008u().mo22909i(f90914n, "loadUnitAllData unitFid start = " + unitFid);
        if (m98313e0(unitFid)) {
            m98349P(unitFid, false);
        } else {
            m98348O(unitFid, false);
        }
        boolean zM98378v0 = m98378v0(unitFid);
        if (!TextUtils.equals("-1", unitFid)) {
            if (!TextUtils.equals(this.f90933g, AccountManager.m97946E().m97969F().getPuid())) {
                return false;
            }
            m98340F(unitFid);
        }
        C6335d.m22919d().m23008u().mo22909i(f90914n, "loadUnitAllData unitFid end = " + unitFid + "," + zM98378v0);
        return zM98378v0;
    }

    /* renamed from: u0 */
    public final void m98377u0() {
        C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.study.contacts.c
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C24169d.m98309b(this.f90910a);
            }
        }).execute();
    }

    /* renamed from: z */
    public void m98379z(boolean add, SpecialCareInfo info) {
        C6335d.m22919d().m23008u().mo22909i(f90914n, "addOrDeleteCare...");
        m98335A(add, info);
        m98336B(add, info);
    }
}
