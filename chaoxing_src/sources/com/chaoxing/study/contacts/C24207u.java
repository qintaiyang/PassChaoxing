package com.chaoxing.study.contacts;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.widget.DialogC24541m;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TList;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import junit.framework.C35212b;
import ms.C37809d;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import p693js.C35189c;
import p693js.C35190d;
import p693js.C35191e;
import p723ks.C37258c;
import p723ks.C37260e;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24207u {

    /* renamed from: d */
    public static final String f91214d = "PersonGroupDataManager";

    /* renamed from: e */
    public static final String f91215e = "sp_key_friend_md5";

    /* renamed from: k */
    public static C24207u f91221k = null;

    /* renamed from: n */
    public static Handler f91224n = null;

    /* renamed from: o */
    public static Map<String, ContactPersonInfo> f91225o = null;

    /* renamed from: p */
    public static Map<String, ContactPersonInfo> f91226p = null;

    /* renamed from: q */
    public static final int f91227q = 20;

    /* renamed from: a */
    public Context f91228a;

    /* renamed from: b */
    public C35190d f91229b;

    /* renamed from: c */
    public C35191e f91230c;

    /* renamed from: f */
    public static List<ContactPersonInfo> f91216f = new ArrayList();

    /* renamed from: g */
    public static TList<ContactPersonInfo> f91217g = new TList<>();

    /* renamed from: h */
    public static List<PersonGroup> f91218h = new ArrayList();

    /* renamed from: i */
    public static List<ContactPersonInfo> f91219i = new ArrayList();

    /* renamed from: j */
    public static boolean f91220j = false;

    /* renamed from: l */
    public static boolean f91222l = false;

    /* renamed from: m */
    public static boolean f91223m = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DialogC24541m f91231a;

        public a(final DialogC24541m val$personGroupDialog) {
            this.f91231a = val$personGroupDialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f91231a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$a0 */
    public class a0 implements Observer<C32518b<TDataList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f91233a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC26057a f91234b;

        public a0(final boolean val$reload, final InterfaceC26057a val$listener) {
            this.f91233a = val$reload;
            this.f91234b = val$listener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<ContactPersonInfo>> tDataListApiResponse) {
            InterfaceC26057a interfaceC26057a;
            if (tDataListApiResponse.m132376g()) {
                TDataList<ContactPersonInfo> tDataList = tDataListApiResponse.f125855c;
                if (tDataList != null && tDataList.getResult() == 1) {
                    if (this.f91233a) {
                        TList unused = C24207u.f91217g = tDataList.getData();
                    } else {
                        C24207u.this.m98832s(tDataList.getData().getList());
                        C24207u.f91217g.setAllCount(tDataList.getData().getAllCount());
                        C24207u.f91217g.setPage(tDataList.getData().getPage());
                        C24207u.f91217g.setPageCount(tDataList.getData().getPageCount());
                    }
                    EventBus.getDefault().post(new C37260e());
                }
                InterfaceC26057a interfaceC26057a2 = this.f91234b;
                if (interfaceC26057a2 != null) {
                    interfaceC26057a2.onPostExecute(tDataList);
                    return;
                }
                return;
            }
            if (tDataListApiResponse.m132373d() && (interfaceC26057a = this.f91234b) != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DialogC24541m f91236a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC26057a f91237b;

        public b(final DialogC24541m val$personGroupDialog, final InterfaceC26057a val$listener) {
            this.f91236a = val$personGroupDialog;
            this.f91237b = val$listener;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f91236a.dismiss();
            String strM100347g = this.f91236a.m100347g();
            if (TextUtils.isEmpty(strM100347g)) {
                return;
            }
            C24207u.this.m98774D(strM100347g, this.f91237b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$b0 */
    public class b0 implements Observer<C32518b<TDataList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f91239a;

        public b0(final InterfaceC26057a val$listener) {
            this.f91239a = val$listener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<ContactPersonInfo>> tDataListApiResponse) {
            if (tDataListApiResponse.m132376g()) {
                C6335d.m22919d().m23008u().mo22909i(C24207u.f91214d, "loadMyAttentionUserFormServer isSuccessful");
                boolean unused = C24207u.f91222l = false;
                TDataList<ContactPersonInfo> tDataList = tDataListApiResponse.f125855c;
                if (tDataList != null && tDataList.getResult() == 1) {
                    if (tDataList.getData() != null && tDataList.getData().getList() != null) {
                        C24207u.this.m98777E0(tDataList.getData().getList());
                    }
                    boolean unused2 = C24207u.f91220j = true;
                    EventBus.getDefault().post(new C37260e());
                    if (C24207u.f91216f != null) {
                        C24207u.this.m98798Q0(new ArrayList(C24207u.f91216f));
                    }
                }
                InterfaceC26057a interfaceC26057a = this.f91239a;
                if (interfaceC26057a != null) {
                    interfaceC26057a.onPostExecute(tDataList);
                    return;
                }
                return;
            }
            if (tDataListApiResponse.m132373d()) {
                boolean unused3 = C24207u.f91222l = false;
                InterfaceC26057a interfaceC26057a2 = this.f91239a;
                if (interfaceC26057a2 != null) {
                    interfaceC26057a2.onPostExecute(null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$c */
    public class c implements Observer<C32518b<TData<PersonGroup>>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f91241a;

        public c(final InterfaceC26057a val$listener) {
            this.f91241a = val$listener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<PersonGroup>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<PersonGroup> tData = tDataApiResponse.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        PersonGroup data = tData.getData();
                        if (data != null) {
                            C24207u.this.m98840w(data);
                        }
                        EventBus.getDefault().post(new C37258c());
                    }
                    if (this.f91241a != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                        this.f91241a.onPostExecute(tData);
                        return;
                    }
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d() && this.f91241a != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                this.f91241a.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$c0 */
    public class c0 implements Observer<C32518b<TDataList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f91243a;

        public c0(final InterfaceC26057a val$listener) {
            this.f91243a = val$listener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<ContactPersonInfo>> tDataListApiResponse) {
            if (tDataListApiResponse.m132376g()) {
                boolean unused = C24207u.f91222l = false;
                TDataList<ContactPersonInfo> tDataList = tDataListApiResponse.f125855c;
                if (tDataList != null && tDataList.getResult() == 1) {
                    if (tDataList.getData() != null && tDataList.getData().getList() != null) {
                        C24207u.this.m98777E0(tDataList.getData().getList());
                    }
                    boolean unused2 = C24207u.f91220j = true;
                    EventBus.getDefault().post(new C37260e());
                    if (C24207u.f91216f != null) {
                        C24207u.this.m98798Q0(new ArrayList(C24207u.f91216f));
                    }
                }
                InterfaceC26057a interfaceC26057a = this.f91243a;
                if (interfaceC26057a != null) {
                    interfaceC26057a.onPostExecute(tDataList);
                    return;
                }
                return;
            }
            if (tDataListApiResponse.m132373d()) {
                boolean unused3 = C24207u.f91222l = false;
                InterfaceC26057a interfaceC26057a2 = this.f91243a;
                if (interfaceC26057a2 != null) {
                    interfaceC26057a2.onPostExecute(null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.u$d */
    public class d implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ PersonGroup f91245a;

        public d(final PersonGroup val$personGroup) {
            this.f91245a = val$personGroup;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C24207u.this.f91229b.delete(this.f91245a.getId() + "");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$d0 */
    public class d0 implements Observer<C32518b<TDataList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ String f91247a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC26057a f91248b;

        public d0(final String val$fuid, final InterfaceC26057a val$listener) {
            this.f91247a = val$fuid;
            this.f91248b = val$listener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<ContactPersonInfo>> apiResponse) {
            if (apiResponse.m132376g()) {
                TDataList<ContactPersonInfo> tDataList = apiResponse.f125855c;
                if (tDataList != null && tDataList.getResult() == 1) {
                    List<ContactPersonInfo> list = tDataList.getData().getList();
                    if (!list.isEmpty()) {
                        C24207u.this.m98843y(list);
                        C24207u.this.m98836u(list.get(0));
                    } else {
                        C24207u.this.m98838v(this.f91247a, false);
                    }
                    EventBus.getDefault().post(new C37258c());
                }
                if (this.f91248b != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                    this.f91248b.onPostExecute(tDataList);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d() && this.f91248b != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                this.f91248b.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.u$e */
    public class e implements InterfaceC40498c<Object> {
        public e() {
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C24207u.this.f91230c.m139957v(new ArrayList(C24207u.f91219i));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$e0 */
    public class e0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f91251a;

        /* renamed from: b */
        public final /* synthetic */ String f91252b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC26057a f91253c;

        public e0(final String val$fuid, final String val$fpuid, final InterfaceC26057a val$listener) {
            this.f91251a = val$fuid;
            this.f91252b = val$fpuid;
            this.f91253c = val$listener;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C24207u.this.m98778F(this.f91251a, this.f91252b, this.f91253c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$f */
    public class f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f91255a;

        /* renamed from: b */
        public final /* synthetic */ List f91256b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC26057a f91257c;

        public f(final String val$gid, final List val$lists, final InterfaceC26057a val$listener) {
            this.f91255a = val$gid;
            this.f91256b = val$lists;
            this.f91257c = val$listener;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C24207u.this.m98776E(this.f91255a, this.f91256b, this.f91257c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$f0 */
    public class f0 implements DialogInterface.OnClickListener {
        public f0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$g */
    public class g implements DialogInterface.OnClickListener {
        public g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$g0 */
    public class g0 extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f91261a;

        public g0(final InterfaceC26057a val$listener) {
            this.f91261a = val$listener;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (this.f91261a != null) {
                if (C24207u.f91218h == null) {
                    this.f91261a.onPostExecute(null);
                    return;
                }
                TDataList tDataList = new TDataList();
                tDataList.setResult(1);
                TList tList = new TList();
                tList.setList(new ArrayList(C24207u.f91218h));
                tDataList.setData(tList);
                this.f91261a.onPostExecute(tDataList);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$h */
    public class h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f91263a;

        /* renamed from: b */
        public final /* synthetic */ List f91264b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC26057a f91265c;

        public h(final String val$gid, final List val$lists, final InterfaceC26057a val$listener) {
            this.f91263a = val$gid;
            this.f91264b = val$lists;
            this.f91265c = val$listener;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C24207u.this.m98776E(this.f91263a, this.f91264b, this.f91265c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$h0 */
    public class h0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f91267a;

        /* renamed from: b */
        public final /* synthetic */ String f91268b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC26057a f91269c;

        public h0(final String val$fuid, final String val$fpuid, final InterfaceC26057a val$listener) {
            this.f91267a = val$fuid;
            this.f91268b = val$fpuid;
            this.f91269c = val$listener;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C24207u.this.m98778F(this.f91267a, this.f91268b, this.f91269c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$i */
    public class i implements DialogInterface.OnClickListener {
        public i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$i0 */
    public class i0 implements DialogInterface.OnClickListener {
        public i0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$j */
    public class j implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ String f91273a;

        /* renamed from: b */
        public final /* synthetic */ List f91274b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC26057a f91275c;

        public j(final String val$cgid, final List val$lists, final InterfaceC26057a val$listener) {
            this.f91273a = val$cgid;
            this.f91274b = val$lists;
            this.f91275c = val$listener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<String> tData = tDataApiResponse.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    if (!TextUtils.isEmpty(this.f91273a)) {
                        C24207u.this.m98771B0(this.f91273a);
                        C24207u.this.m98769A0(this.f91273a);
                        EventBus.getDefault().post(new C37258c());
                    }
                    List list = this.f91274b;
                    if (list != null && !list.isEmpty()) {
                        for (int i11 = 0; i11 < this.f91274b.size(); i11++) {
                            PersonGroup personGroup = (PersonGroup) this.f91274b.get(i11);
                            if (personGroup != null) {
                                String str = personGroup.getId() + "";
                                C24207u.this.m98771B0(str);
                                C24207u.this.m98769A0(str);
                                EventBus.getDefault().post(new C37258c());
                            }
                        }
                    }
                }
                if (this.f91275c != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                    this.f91275c.onPostExecute(tData);
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d() && this.f91275c != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                this.f91275c.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$j0 */
    public class j0 implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ String f91277a;

        /* renamed from: b */
        public final /* synthetic */ String f91278b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC26057a f91279c;

        public j0(final String val$fuid, final String val$fpuid, final InterfaceC26057a val$listener) {
            this.f91277a = val$fuid;
            this.f91278b = val$fpuid;
            this.f91279c = val$listener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<String> tData = tDataApiResponse.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    C24207u.this.m98846z0(this.f91277a, this.f91278b);
                    C24207u.this.m98844y0(this.f91277a);
                    C24207u.this.m98810W0(this.f91278b);
                    EventBus.getDefault().post(new C37258c());
                }
                if (this.f91279c != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                    this.f91279c.onPostExecute(tData);
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d() && this.f91279c != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                this.f91279c.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$k */
    public class k implements InterfaceC40499d<List<PersonGroup>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC40499d f91281a;

        public k(final InterfaceC40499d val$jobCallback) {
            this.f91281a = val$jobCallback;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC40499d interfaceC40499d = this.f91281a;
            if (interfaceC40499d != null) {
                interfaceC40499d.onError(throwable);
            }
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<PersonGroup> personGroups) {
            C24207u.f91218h.clear();
            C24207u.f91218h.addAll(personGroups);
            C24207u.this.m98837u0(null);
            InterfaceC40499d interfaceC40499d = this.f91281a;
            if (interfaceC40499d != null) {
                interfaceC40499d.onComplete(personGroups);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.u$k0 */
    public class k0 implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ String f91283a;

        public k0(final String val$puid) {
            this.f91283a = val$puid;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C35189c.m139842N(C24207u.this.f91228a).m139870M0(this.f91283a, "");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$l */
    public class l implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f91285a;

        /* renamed from: b */
        public final /* synthetic */ List f91286b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC26057a f91287c;

        public l(final String val$gid, final List val$list_person, final InterfaceC26057a val$listener) {
            this.f91285a = val$gid;
            this.f91286b = val$list_person;
            this.f91287c = val$listener;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C24207u.this.m98780G(this.f91285a, this.f91286b, this.f91287c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.u$l0 */
    public class l0 implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f91289a;

        public l0(final ContactPersonInfo val$personInfo) {
            this.f91289a = val$personInfo;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C24207u.this.f91230c.m139953r(this.f91289a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$m */
    public class m implements DialogInterface.OnClickListener {
        public m() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.u$m0 */
    public class m0 implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f91292a;

        public m0(final ContactPersonInfo val$personInfo) {
            this.f91292a = val$personInfo;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C24207u.this.f91230c.m139944h(this.f91292a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$n */
    public class n implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f91294a;

        /* renamed from: b */
        public final /* synthetic */ List f91295b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC26057a f91296c;

        public n(final String val$gid, final List val$list_person, final InterfaceC26057a val$listener) {
            this.f91294a = val$gid;
            this.f91295b = val$list_person;
            this.f91296c = val$listener;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C24207u.this.m98780G(this.f91294a, this.f91295b, this.f91296c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.u$n0 */
    public class n0 implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ List f91298a;

        public n0(final List val$list) {
            this.f91298a = val$list;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C24207u.this.f91229b.m139934h();
            C24207u.this.f91229b.m139938m(this.f91298a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$o */
    public class o implements DialogInterface.OnClickListener {
        public o() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.u$o0 */
    public class o0 implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ List f91301a;

        public o0(final List val$personInfoList) {
            this.f91301a = val$personInfoList;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C24207u.this.f91230c.m139947k(true);
            C24207u.this.f91230c.m139952q(this.f91301a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$p */
    public class p implements Observer<C32518b<TDataList<String>>> {

        /* renamed from: a */
        public final /* synthetic */ List f91303a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC26057a f91304b;

        public p(final List val$list_person, final InterfaceC26057a val$listener) {
            this.f91303a = val$list_person;
            this.f91304b = val$listener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<String>> tDataListApiResponse) {
            if (tDataListApiResponse.m132376g()) {
                TDataList<String> tDataList = tDataListApiResponse.f125855c;
                if (tDataList != null && tDataList.getResult() == 1) {
                    C24207u.this.m98773C0(this.f91303a);
                    EventBus.getDefault().post(new C37258c());
                }
                if (this.f91304b != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                    this.f91304b.onPostExecute(tDataList);
                    return;
                }
                return;
            }
            if (tDataListApiResponse.m132373d() && this.f91304b != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                this.f91304b.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.u$p0 */
    public class p0 implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ List f91306a;

        public p0(final List val$list) {
            this.f91306a = val$list;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C24207u.this.f91230c.m139947k(false);
            C24207u.this.f91230c.m139952q(this.f91306a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$q */
    public class q implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DialogC24541m f91308a;

        public q(final DialogC24541m val$personGroupDialog) {
            this.f91308a = val$personGroupDialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f91308a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$q0 */
    public class q0 implements Observer<C32518b<TDataList<PersonGroup>>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f91310a;

        public q0(final InterfaceC26057a val$listener) {
            this.f91310a = val$listener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<PersonGroup>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                C6335d.m22919d().m23008u().mo22905d(C24207u.f91214d, "loadOnlyPersonGroupFromServer onChanged isSuccessful..");
                boolean unused = C24207u.f91223m = false;
                TDataList<PersonGroup> tDataList = tDataApiResponse.f125855c;
                if (tDataList != null && tDataList.getResult() == 1) {
                    if (AccountManager.m97946E().m98012c0()) {
                        C6335d.m22919d().m23008u().mo22911w(C24207u.f91214d, "loadOnlyPersonGroupFromServer isGuestAccount..");
                        return;
                    }
                    C24207u.f91218h.clear();
                    C24207u.f91218h.addAll(tDataList.getData().getList());
                    EventBus.getDefault().post(new C37258c());
                    C24207u.this.m98806U0(new ArrayList(C24207u.f91218h));
                }
                if (this.f91310a != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                    this.f91310a.onPostExecute(tDataList);
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d()) {
                C6335d.m22919d().m23008u().mo22911w(C24207u.f91214d, "loadOnlyPersonGroupFromServer isError..");
                boolean unused2 = C24207u.f91223m = false;
                if (this.f91310a != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                    this.f91310a.onPostExecute(null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$r */
    public class r implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DialogC24541m f91312a;

        /* renamed from: b */
        public final /* synthetic */ String f91313b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC26057a f91314c;

        public r(final DialogC24541m val$personGroupDialog, final String val$gid, final InterfaceC26057a val$listener) {
            this.f91312a = val$personGroupDialog;
            this.f91313b = val$gid;
            this.f91314c = val$listener;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f91312a.dismiss();
            String strM100347g = this.f91312a.m100347g();
            if (TextUtils.isEmpty(strM100347g)) {
                return;
            }
            C24207u.this.m98842x0(this.f91313b, strM100347g, this.f91314c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$r0 */
    public class r0 implements Observer<C32518b<TDataList<PersonGroup>>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f91316a;

        public r0(final InterfaceC26057a val$listener) {
            this.f91316a = val$listener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<PersonGroup>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                C6335d.m22919d().m23008u().mo22905d(C24207u.f91214d, "loadPersonGroupFromServer isSuccessful..");
                boolean unused = C24207u.f91223m = false;
                TDataList<PersonGroup> tDataList = tDataApiResponse.f125855c;
                if (tDataList.getResult() == 1) {
                    if (AccountManager.m97946E().m98012c0()) {
                        C6335d.m22919d().m23008u().mo22911w(C24207u.f91214d, "loadPersonGroupFromServer isGuestAccount..");
                        return;
                    }
                    C24207u.f91218h.clear();
                    C24207u.f91218h.addAll(tDataList.getData().getList());
                    EventBus.getDefault().post(new C37258c());
                    C24207u.this.m98806U0(new ArrayList(C24207u.f91218h));
                }
                if (this.f91316a != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                    this.f91316a.onPostExecute(tDataList);
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d()) {
                C6335d.m22919d().m23008u().mo22905d(C24207u.f91214d, "loadPersonGroupFromServer isError..");
                boolean unused2 = C24207u.f91223m = false;
                if (this.f91316a != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                    this.f91316a.onPostExecute(null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$s */
    public class s implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ String f91318a;

        /* renamed from: b */
        public final /* synthetic */ String f91319b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC26057a f91320c;

        public s(final String val$gid, final String val$name, final InterfaceC26057a val$listener) {
            this.f91318a = val$gid;
            this.f91319b = val$name;
            this.f91320c = val$listener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<String> tData = tDataApiResponse.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    C24207u.this.m98804T0(this.f91318a, this.f91319b);
                    EventBus.getDefault().post(new C37258c());
                }
                if (this.f91320c != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                    this.f91320c.onPostExecute(tData);
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d() && this.f91320c != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                this.f91320c.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$s0 */
    public class s0 implements Observer<C32518b<TDataList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f91322a;

        public s0(final InterfaceC26057a val$listener) {
            this.f91322a = val$listener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<ContactPersonInfo>> tDataListApiResponse) {
            if (tDataListApiResponse.m132376g()) {
                TDataList<ContactPersonInfo> tDataList = tDataListApiResponse.f125855c;
                if (tDataList != null && tDataList.getResult() == 1) {
                    C24207u.f91219i.clear();
                    C24207u.f91219i.addAll(tDataList.getData().getList());
                    C24207u.this.m98808V0(new ArrayList(C24207u.f91219i));
                }
                if (this.f91322a != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                    this.f91322a.onPostExecute(tDataList);
                    return;
                }
                return;
            }
            if (tDataListApiResponse.m132373d() && this.f91322a != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                this.f91322a.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$t */
    public class t implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ List f91324a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC26057a f91325b;

        public t(final List val$lists, final InterfaceC26057a val$listener) {
            this.f91324a = val$lists;
            this.f91325b = val$listener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<String> tData = tDataApiResponse.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    C24207u.f91218h.clear();
                    C24207u.f91218h.addAll(this.f91324a);
                    EventBus.getDefault().post(new C37258c());
                    C24207u.this.m98806U0(C24207u.f91218h);
                }
                if (this.f91325b != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                    this.f91325b.onPostExecute(tData);
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d() && this.f91325b != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                this.f91325b.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$t0 */
    public class t0 implements Observer<C32518b<TDataList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f91327a;

        public t0(final InterfaceC26057a val$listener) {
            this.f91327a = val$listener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<ContactPersonInfo>> tDataListApiResponse) {
            String str = "分组失败";
            if (tDataListApiResponse.m132376g()) {
                TDataList<ContactPersonInfo> tDataList = tDataListApiResponse.f125855c;
                if (tDataList == null) {
                    if (this.f91327a != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                        this.f91327a.onPostExecute(null);
                        return;
                    }
                    return;
                }
                if (tDataList.getResult() == 1) {
                    List<ContactPersonInfo> list = tDataList.getData().getList();
                    if (list != null && !list.isEmpty()) {
                        C24207u.this.m98843y(list);
                        C24207u.this.m98830r(list);
                    }
                    String msg = tDataList.getMsg();
                    if (!TextUtils.isEmpty(msg)) {
                        C6518a.m23606k(C24207u.this.f91228a, msg).m23623s();
                    }
                    EventBus.getDefault().post(new C37258c());
                    EventBus.getDefault().post(new C37260e());
                } else {
                    String errorMsg = tDataList.getErrorMsg();
                    if (!TextUtils.isEmpty(errorMsg)) {
                        str = errorMsg;
                    }
                    C6518a.m23606k(C24207u.this.f91228a, str).m23623s();
                }
                if (this.f91327a != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                    this.f91327a.onPostExecute(tDataList);
                    return;
                }
                return;
            }
            if (tDataListApiResponse.m132373d()) {
                String message = tDataListApiResponse.f125856d.getMessage();
                if (!TextUtils.isEmpty(message)) {
                    str = message;
                }
                C6518a.m23606k(C24207u.this.f91228a, str).m23623s();
                if (this.f91327a != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                    this.f91327a.onPostExecute(null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$u */
    public class u implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ List f91329a;

        /* renamed from: b */
        public final /* synthetic */ String f91330b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC26057a f91331c;

        public u(final List val$lists, final String val$new_id, final InterfaceC26057a val$listener) {
            this.f91329a = val$lists;
            this.f91330b = val$new_id;
            this.f91331c = val$listener;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<String> tData = tDataApiResponse.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    C24207u.this.m98816c0(this.f91329a, Integer.parseInt(this.f91330b));
                }
                if (this.f91331c != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                    this.f91331c.onPostExecute(tData);
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d() && this.f91331c != null && !C26119y.m106919e0(C24207u.this.f91228a)) {
                this.f91331c.onPostExecute(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$u0 */
    public class u0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DialogC24541m f91333a;

        public u0(final DialogC24541m val$personGroupDialog) {
            this.f91333a = val$personGroupDialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f91333a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.u$v */
    public class v implements InterfaceC40498c<List<PersonGroup>> {
        public v() {
        }

        /* renamed from: a */
        public List<PersonGroup> m98863a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<PersonGroup> listM139935i = C24207u.this.f91229b.m139935i();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM139935i;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<PersonGroup> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<PersonGroup> listM98863a = m98863a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM98863a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$v0 */
    public class v0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DialogC24541m f91336a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC26057a f91337b;

        public v0(final DialogC24541m val$personGroupDialog, final InterfaceC26057a val$listener) {
            this.f91336a = val$personGroupDialog;
            this.f91337b = val$listener;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f91336a.dismiss();
            String strM100347g = this.f91336a.m100347g();
            if (TextUtils.isEmpty(strM100347g)) {
                return;
            }
            C24207u.this.m98774D(strM100347g, this.f91337b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$w */
    public class w implements InterfaceC40499d<Object[]> {
        public w() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Object[] objects) {
            C24207u.this.m98777E0((Collection) objects[0]);
            C24207u.f91219i.clear();
            C24207u.f91219i.addAll((Collection) objects[1]);
            C24207u.this.m98826n0(null);
            C24207u.this.m98837u0(null);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.u$x */
    public class x implements InterfaceC40498c<Object[]> {
        public x() {
        }

        /* renamed from: a */
        public Object[] m98865a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Object[] objArr = {C24207u.this.f91230c.m139948l(true), C24207u.this.f91230c.m139948l(false)};
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objArr;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Object[] doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Object[] objArrM98865a = m98865a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objArrM98865a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.u$y */
    public class y implements InterfaceC40499d<Object[]> {
        public y() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Object[] objects) {
            C24207u.this.m98777E0((Collection) objects[0]);
            C6335d.m22919d().m23008u().mo22909i(C24207u.f91214d, "updateMyAttention onComplete..");
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.u$z */
    public class z implements InterfaceC40498c<Object[]> {
        public z() {
        }

        /* renamed from: a */
        public Object[] m98867a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Object[] objArr = {C24207u.this.f91230c.m139948l(true), C24207u.this.f91230c.m139948l(false)};
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objArr;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Object[] doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Object[] objArrM98867a = m98867a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objArrM98867a;
        }
    }

    /* renamed from: L */
    public ContactPersonInfo m98790L(String puid, int gid) {
        for (int i11 = 0; i11 < f91219i.size(); i11++) {
            ContactPersonInfo contactPersonInfo = f91219i.get(i11);
            if (TextUtils.equals(contactPersonInfo.getPuid(), puid) && contactPersonInfo.getGid() == gid) {
                return contactPersonInfo;
            }
        }
        return null;
    }

    /* renamed from: e0 */
    public boolean m98818e0(ContactPersonInfo contactPersonInfo) {
        for (int i11 = 0; i11 < f91219i.size(); i11++) {
            ContactPersonInfo contactPersonInfo2 = f91219i.get(i11);
            if (TextUtils.equals(contactPersonInfo.getPuid(), contactPersonInfo2.getPuid()) && contactPersonInfo.getGid() == contactPersonInfo2.getGid()) {
                return true;
            }
        }
        return false;
    }

    static {
        f91217g.setList(new ArrayList());
        f91225o = new ConcurrentHashMap();
        f91226p = new ConcurrentHashMap();
    }

    /* renamed from: M */
    public static C24207u m98746M(Context mContext) {
        if (f91221k == null) {
            f91221k = new C24207u(mContext.getApplicationContext());
        }
        return f91221k;
    }

    /* renamed from: O */
    public static List<PersonGroup> m98747O() {
        return new ArrayList(f91218h);
    }

    /* renamed from: P */
    public static List<ContactPersonInfo> m98748P() {
        return new ArrayList(f91219i);
    }

    /* renamed from: f0 */
    public static boolean m98755f0() {
        return f91220j;
    }

    /* renamed from: w0 */
    public static void m98767w0() {
        f91216f.clear();
        TList<ContactPersonInfo> tList = new TList<>();
        f91217g = tList;
        tList.setList(new ArrayList());
        f91218h.clear();
        f91219i.clear();
        f91220j = false;
        f91223m = false;
        f91221k = null;
    }

    /* renamed from: A */
    public void m98768A(final String fuid, String fpuid, String gids, final InterfaceC26057a listener) {
        if (listener != null) {
            listener.onPreExecute();
        }
        C37809d.m155486f(AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), fuid, fpuid, gids, "", new d0(fuid, listener));
    }

    /* renamed from: B */
    public void m98770B() {
        for (PersonGroup personGroup : f91218h) {
            Iterator<ContactPersonInfo> it = f91219i.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                if (it.next().getGid() == personGroup.getId()) {
                    i11++;
                }
            }
            personGroup.setCnt(i11);
        }
        m98796P0();
    }

    /* renamed from: C */
    public void m98772C(String old_id, final String new_id, final List<ContactPersonInfo> lists, final InterfaceC26057a listener) {
        if (lists == null || lists.isEmpty() || TextUtils.isEmpty(old_id) || TextUtils.isEmpty(new_id)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<ContactPersonInfo> it = lists.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().getPuid());
            sb2.append(",");
        }
        if (listener != null) {
            listener.onPreExecute();
        }
        C37809d.m155487g(AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), old_id, new_id, "", sb2.toString(), new u(lists, new_id, listener));
    }

    /* renamed from: E0 */
    public final void m98777E0(Collection<? extends ContactPersonInfo> data) {
        if (f91216f == null) {
            f91216f = new ArrayList();
        }
        f91216f.clear();
        if (data != null) {
            f91216f.addAll(data);
            for (ContactPersonInfo contactPersonInfo : data) {
                if (contactPersonInfo != null && !TextUtils.isEmpty(contactPersonInfo.getUid())) {
                    f91225o.put(contactPersonInfo.getUid(), contactPersonInfo);
                }
                if (contactPersonInfo != null && !TextUtils.isEmpty(contactPersonInfo.getPuid())) {
                    f91226p.put(contactPersonInfo.getPuid(), contactPersonInfo);
                }
            }
        }
    }

    /* renamed from: F */
    public void m98778F(final String fuid, final String fpuid, final InterfaceC26057a listener) {
        if (listener != null) {
            listener.onPreExecute();
        }
        C37809d.m155488h(AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), fuid, fpuid, new j0(fuid, fpuid, listener));
    }

    /* renamed from: F0 */
    public void m98779F0(Context context, final InterfaceC26057a listener) {
        DialogC24541m dialogC24541m = new DialogC24541m(context);
        Context context2 = this.f91228a;
        dialogC24541m.m100350j(context2 != null ? context2.getString(C24133R.string.pcenter_new_grrop) : "新建分组");
        Context context3 = this.f91228a;
        dialogC24541m.m100354n(context3 != null ? context3.getString(C25727R.string.comment_cancle) : EditorForHtmlFragment.f41743O1, new a(dialogC24541m));
        Context context4 = this.f91228a;
        dialogC24541m.m100357q(context4 != null ? context4.getString(C24133R.string.comment_sure) : C7649b.f24733I, new b(dialogC24541m, listener));
        dialogC24541m.show();
    }

    /* renamed from: G0 */
    public void m98781G0(final InterfaceC26057a listener) {
        DialogC24541m dialogC24541m = new DialogC24541m(this.f91228a);
        Context context = this.f91228a;
        dialogC24541m.m100350j(context != null ? context.getString(C24133R.string.pcenter_new_grrop) : "新建分组");
        Context context2 = this.f91228a;
        dialogC24541m.m100354n(context2 != null ? context2.getString(C25727R.string.comment_cancle) : EditorForHtmlFragment.f41743O1, new u0(dialogC24541m));
        Context context3 = this.f91228a;
        dialogC24541m.m100357q(context3 != null ? context3.getString(C24133R.string.comment_sure) : C7649b.f24733I, new v0(dialogC24541m, listener));
        dialogC24541m.show();
    }

    /* renamed from: H */
    public int m98782H() {
        return f91217g.getAllCount();
    }

    /* renamed from: H0 */
    public void m98783H0(Context ct2, final String gid, final List<PersonGroup> lists, final InterfaceC26057a listener) {
        new CustomerDialog(ct2).m24858C(C6759c.m24571b(C24133R.string.comment__delete_message2)).m24864I(C6759c.m24571b(C25727R.string.comment_cancle), new i()).m24869N(C6759c.m24571b(C24133R.string.pcenter_contents_button_hint2), new h(gid, lists, listener)).show();
    }

    /* renamed from: I0 */
    public void m98785I0(final String gid, final List<PersonGroup> lists, final InterfaceC26057a listener) {
        new CustomerDialog(this.f91228a).m24858C("确定要删除吗？").m24864I(EditorForHtmlFragment.f41743O1, new g()).m24869N(C7649b.f24733I, new f(gid, lists, listener)).show();
    }

    /* renamed from: J0 */
    public void m98787J0(Context ct2, final String gid, final List<ContactPersonInfo> list_person, final InterfaceC26057a listener) {
        new CustomerDialog(ct2).m24858C(C6759c.m24571b(C24133R.string.comment__delete_message3)).m24864I(C6759c.m24571b(C25727R.string.comment_cancle), new o()).m24869N(C6759c.m24571b(C24133R.string.pcenter_contents_button_hint2), new n(gid, list_person, listener)).show();
    }

    /* renamed from: K */
    public List<ContactPersonInfo> m98788K(String alias) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(alias)) {
            try {
                for (ContactPersonInfo contactPersonInfo : f91226p.values()) {
                    if (contactPersonInfo != null && !TextUtils.isEmpty(contactPersonInfo.getAlias()) && contactPersonInfo.getAlias().contains(alias)) {
                        arrayList.add(contactPersonInfo);
                    }
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22955z("AttentionManager", e11);
                return arrayList;
            }
        }
        return arrayList;
    }

    /* renamed from: K0 */
    public void m98789K0(final String gid, final List<ContactPersonInfo> list_person, final InterfaceC26057a listener) {
        new CustomerDialog(this.f91228a).m24858C("确定要删除吗？").m24864I(EditorForHtmlFragment.f41743O1, new m()).m24869N(C7649b.f24733I, new l(gid, list_person, listener)).show();
    }

    /* renamed from: L0 */
    public void m98791L0(Context ct2, final String fuid, final String fpuid, final InterfaceC26057a listener) {
        new CustomerDialog(ct2).m24858C(C6759c.m24571b(C24133R.string.comment__delete_message)).m24864I(C6759c.m24571b(C25727R.string.comment_cancle), new i0()).m24869N(C6759c.m24571b(C24133R.string.comment_sure), new h0(fuid, fpuid, listener)).show();
    }

    /* renamed from: M0 */
    public void m98792M0(final String fuid, final String fpuid, final InterfaceC26057a listener) {
        new CustomerDialog(this.f91228a).m24858C("确定要删除吗？").m24864I(EditorForHtmlFragment.f41743O1, new f0()).m24869N(C7649b.f24733I, new e0(fuid, fpuid, listener)).show();
    }

    /* renamed from: N */
    public List<ContactPersonInfo> m98793N(int isfollower) {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        if (isfollower == 1) {
            if (!f91220j) {
                m98826n0(null);
            }
            while (i11 < f91216f.size()) {
                ContactPersonInfo contactPersonInfo = f91216f.get(i11);
                if (!TextUtils.isEmpty(contactPersonInfo.getName())) {
                    arrayList.add(contactPersonInfo);
                }
                i11++;
            }
        } else {
            while (i11 < f91217g.getList().size()) {
                ContactPersonInfo contactPersonInfo2 = f91217g.getList().get(i11);
                if (!TextUtils.isEmpty(contactPersonInfo2.getName())) {
                    arrayList.add(contactPersonInfo2);
                }
                i11++;
            }
        }
        return arrayList;
    }

    /* renamed from: N0 */
    public void m98794N0(final String gid, final InterfaceC26057a listener) {
        DialogC24541m dialogC24541m = new DialogC24541m(this.f91228a);
        dialogC24541m.m100350j("修改分组");
        dialogC24541m.m100354n(EditorForHtmlFragment.f41743O1, new q(dialogC24541m));
        dialogC24541m.m100357q(C7649b.f24733I, new r(dialogC24541m, gid, listener));
        dialogC24541m.show();
    }

    /* renamed from: O0 */
    public void m98795O0(final List<PersonGroup> lists, final InterfaceC26057a listener) {
        if (lists == null || lists.isEmpty()) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        int size = f91218h.size();
        if (size != lists.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList(lists);
        for (int i11 = 0; i11 < size; i11++) {
            PersonGroup personGroup = f91218h.get(i11);
            PersonGroup personGroup2 = lists.get(i11);
            if (personGroup.getId() != personGroup2.getId()) {
                break;
            }
            arrayList.remove(personGroup2);
        }
        while (size > 0) {
            int i12 = size - 1;
            PersonGroup personGroup3 = f91218h.get(i12);
            PersonGroup personGroup4 = lists.get(i12);
            if (personGroup3.getId() != personGroup4.getId()) {
                break;
            }
            arrayList.remove(personGroup4);
            size--;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb2.append(((PersonGroup) it.next()).getId());
            sb2.append(",");
        }
        if (!TextUtils.isEmpty(sb2)) {
            if (listener != null) {
                listener.onPreExecute();
            }
            C37809d.m155501u(AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), sb2.toString(), new t(lists, listener));
        } else {
            if (listener == null || C26119y.m106919e0(this.f91228a)) {
                return;
            }
            listener.onPostExecute(null);
        }
    }

    /* renamed from: Q */
    public int m98797Q() {
        return f91216f.size();
    }

    /* renamed from: Q0 */
    public void m98798Q0(final List<ContactPersonInfo> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        C40496a.m164887c().mo31222a(new o0(arrayList)).execute();
    }

    /* renamed from: S0 */
    public void m98802S0(List<ContactPersonInfo> listMyAttention) {
        f91216f = listMyAttention;
        EventBus.getDefault().post(new C37260e());
        if (f91216f != null) {
            m98798Q0(new ArrayList(f91216f));
        }
    }

    /* renamed from: U */
    public List<ContactPersonInfo> m98805U(String gid) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(gid)) {
            for (ContactPersonInfo contactPersonInfo : new ArrayList(f91219i)) {
                if (gid.equals(contactPersonInfo.getGid() + "")) {
                    arrayList.add(contactPersonInfo);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: V */
    public String m98807V(int id2) {
        for (PersonGroup personGroup : f91218h) {
            if (personGroup.getId() == id2) {
                return personGroup.getName();
            }
        }
        return "";
    }

    /* renamed from: W */
    public List<PersonGroup> m98809W(String puid) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(puid)) {
            for (ContactPersonInfo contactPersonInfo : f91219i) {
                if (TextUtils.equals(contactPersonInfo.getPuid(), puid)) {
                    PersonGroup personGroupM98803T = m98803T(contactPersonInfo.getGid() + "");
                    if (personGroupM98803T != null) {
                        arrayList.add(personGroupM98803T);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: X */
    public List<PersonGroup> m98811X(String uid) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(uid)) {
            for (ContactPersonInfo contactPersonInfo : f91219i) {
                if (TextUtils.equals(contactPersonInfo.getUid(), uid)) {
                    PersonGroup personGroupM98803T = m98803T(contactPersonInfo.getGid() + "");
                    if (personGroupM98803T != null) {
                        arrayList.add(personGroupM98803T);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d0 */
    public boolean m98817d0() {
        return f91217g.getPageCount() > f91217g.getPage();
    }

    /* renamed from: l0 */
    public void m98824l0(final InterfaceC26057a listener, final boolean reload) {
        if (listener != null) {
            listener.onPreExecute();
        }
        f91224n.post(new Runnable() { // from class: com.chaoxing.study.contacts.s
            @Override // java.lang.Runnable
            public final void run() {
                C24207u.m98750b(this.f91200a, reload, listener);
            }
        });
    }

    /* renamed from: o0 */
    public void m98827o0(final InterfaceC26057a listener) {
        if (f91222l) {
            return;
        }
        f91222l = true;
        if (listener != null) {
            listener.onPreExecute();
        }
        f91224n.post(new Runnable() { // from class: com.chaoxing.study.contacts.t
            @Override // java.lang.Runnable
            public final void run() {
                C24207u.m98749a(this.f91212a, listener);
            }
        });
    }

    /* renamed from: p0 */
    public void m98828p0(final InterfaceC26057a listener) {
        if (f91222l) {
            return;
        }
        f91222l = true;
        if (listener != null) {
            listener.onPreExecute();
        }
        C37809d.m155492l(1, -1, 1, 9000, new c0(listener));
    }

    /* renamed from: r0 */
    public void m98831r0(final InterfaceC26057a listener) {
        if (f91223m) {
            C6335d.m22919d().m23008u().mo22911w(f91214d, "loadOnlyPersonGroupFromServer return..");
            return;
        }
        f91223m = true;
        if (listener != null) {
            listener.onPreExecute();
        }
        C37809d.m155497q(AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), 1, 9999, new q0(listener));
    }

    /* renamed from: s */
    public final void m98832s(List<ContactPersonInfo> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        List<ContactPersonInfo> list2 = f91217g.getList();
        for (int i11 = 0; i11 < list2.size(); i11++) {
            ContactPersonInfo contactPersonInfo = list2.get(i11);
            int i12 = 0;
            while (true) {
                if (i12 >= list.size()) {
                    break;
                }
                if (contactPersonInfo.equals(list.get(i12))) {
                    list.remove(i12);
                    break;
                }
                i12++;
            }
        }
        list2.addAll(list);
    }

    /* renamed from: s0 */
    public void m98833s0(final InterfaceC26057a listener) {
        List<PersonGroup> list = f91218h;
        if (list == null || list.isEmpty()) {
            m98837u0(new g0(listener));
            return;
        }
        if (listener != null) {
            TDataList tDataList = new TDataList();
            tDataList.setResult(1);
            TList tList = new TList();
            tList.setList(new ArrayList(f91218h));
            tDataList.setData(tList);
            listener.onPostExecute(tDataList);
        }
    }

    /* renamed from: t */
    public final void m98834t(ContactPersonInfo data) {
        if (data == null) {
            return;
        }
        if (f91216f == null) {
            f91216f = new ArrayList();
        }
        f91216f.add(data);
        if (TextUtils.isEmpty(data.getUid())) {
            return;
        }
        f91225o.put(data.getUid(), data);
        f91226p.put(data.getPuid(), data);
    }

    /* renamed from: v0 */
    public void m98839v0(final InterfaceC26057a listener) {
        if (listener != null) {
            listener.onPreExecute();
        }
        C37809d.m155498r(AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), 1, 9999, new s0(listener));
    }

    /* renamed from: w */
    public void m98840w(PersonGroup personGroup) {
        f91218h.add(0, personGroup);
        this.f91229b.m139937l(personGroup);
    }

    public C24207u(Context mContext) {
        this.f91228a = mContext;
        this.f91229b = C35190d.m139932j(mContext);
        this.f91230c = C35191e.m139942m(mContext);
        f91224n = new Handler(Looper.getMainLooper());
    }

    /* renamed from: a */
    public static /* synthetic */ void m98749a(C24207u c24207u, InterfaceC26057a interfaceC26057a) {
        c24207u.getClass();
        C37809d.m155491k(1, -1, 1, 9000, c24207u.new b0(interfaceC26057a));
    }

    /* renamed from: b */
    public static /* synthetic */ void m98750b(C24207u c24207u, boolean z11, InterfaceC26057a interfaceC26057a) {
        c24207u.getClass();
        int page = 1;
        if (!z11) {
            page = 1 + f91217g.getPage();
        }
        C37809d.m155491k(0, -1, page, 20, c24207u.new a0(z11, interfaceC26057a));
    }

    /* renamed from: A0 */
    public void m98769A0(String id2) {
        if (TextUtils.isEmpty(id2)) {
            return;
        }
        for (int i11 = 0; i11 < f91219i.size(); i11++) {
            ContactPersonInfo contactPersonInfo = f91219i.get(i11);
            if (id2.equals(contactPersonInfo.getGid() + "")) {
                f91219i.remove(contactPersonInfo);
            }
        }
        m98796P0();
    }

    /* renamed from: B0 */
    public void m98771B0(String id2) {
        if (!TextUtils.isEmpty(id2)) {
            for (int i11 = 0; i11 < f91218h.size(); i11++) {
                PersonGroup personGroup = f91218h.get(i11);
                if (id2.equals(personGroup.getId() + "")) {
                    f91218h.remove(personGroup);
                    C40496a.m164886b().mo31222a(new d(personGroup)).execute();
                    return;
                }
            }
        }
    }

    /* renamed from: C0 */
    public void m98773C0(List<ContactPersonInfo> list_person) {
        for (ContactPersonInfo contactPersonInfo : list_person) {
            for (int i11 = 0; i11 < f91219i.size(); i11++) {
                ContactPersonInfo contactPersonInfo2 = f91219i.get(i11);
                if (contactPersonInfo2.equals(contactPersonInfo) && contactPersonInfo2.getGid() == contactPersonInfo.getGid()) {
                    f91219i.remove(i11);
                }
            }
        }
        m98770B();
    }

    /* renamed from: D */
    public void m98774D(String name, final InterfaceC26057a listener) {
        if (TextUtils.isEmpty(name)) {
            return;
        }
        if (!C33960f.m137136l(this.f91228a)) {
            C6518a.m23606k(this.f91228a, "亲，请检查你的网络连接…").m23623s();
            return;
        }
        if (listener != null) {
            listener.onPreExecute();
        }
        C37809d.m155484d(AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), name, new c(listener));
    }

    /* renamed from: D0 */
    public void m98775D0(String uid) {
        if (!TextUtils.isEmpty(uid)) {
            if (f91216f == null) {
                m98826n0(null);
            }
            for (ContactPersonInfo contactPersonInfo : f91216f) {
                if (TextUtils.equals(uid, contactPersonInfo.getUid())) {
                    contactPersonInfo.setTopsign(0);
                    return;
                }
            }
        }
    }

    /* renamed from: E */
    public void m98776E(final String cgid, final List<PersonGroup> lists, final InterfaceC26057a listener) {
        String string;
        if (TextUtils.isEmpty(cgid) && (lists == null || lists.isEmpty())) {
            return;
        }
        if (lists != null && !lists.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            for (int i11 = 0; i11 < lists.size(); i11++) {
                PersonGroup personGroup = lists.get(i11);
                if (personGroup != null) {
                    jSONArray.put(personGroup.getId());
                }
            }
            string = jSONArray.toString();
        } else {
            string = "";
        }
        if (listener != null) {
            listener.onPreExecute();
        }
        C37809d.m155490j(AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), cgid, string, new j(cgid, lists, listener));
    }

    /* renamed from: G */
    public void m98780G(String gid, final List<ContactPersonInfo> list_person, final InterfaceC26057a listener) {
        if (TextUtils.isEmpty(gid)) {
            return;
        }
        String uid = AccountManager.m97946E().m97969F().getUid();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        StringBuilder sb2 = new StringBuilder();
        Iterator<ContactPersonInfo> it = list_person.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().getPuid());
            sb2.append(",");
        }
        if (listener != null) {
            listener.onPreExecute();
        }
        C37809d.m155489i(uid, puid, gid, "", sb2.toString(), new p(list_person, listener));
    }

    /* renamed from: I */
    public ContactPersonInfo m98784I(String puid) {
        if (TextUtils.isEmpty(puid)) {
            return null;
        }
        return f91226p.get(puid);
    }

    /* renamed from: J */
    public ContactPersonInfo m98786J(String uid) {
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        return f91225o.get(uid);
    }

    /* renamed from: P0 */
    public void m98796P0() {
        C40496a.m164886b().mo31222a(new e()).execute();
    }

    /* renamed from: R */
    public String m98799R(String[] strs) {
        List<PersonGroup> listM98747O = m98747O();
        String str = "";
        for (int i11 = 0; i11 < strs.length && !TextUtils.isEmpty(strs[i11]); i11++) {
            if (i11 == 1) {
                str = str + "、";
            }
            if (i11 >= 2) {
                return str + C35212b.f133044f;
            }
            Iterator<PersonGroup> it = listM98747O.iterator();
            while (true) {
                if (it.hasNext()) {
                    PersonGroup next = it.next();
                    if ((next.getId() + "").equals(strs[i11])) {
                        str = str + next.getName();
                        break;
                    }
                }
            }
        }
        return str;
    }

    /* renamed from: R0 */
    public void m98800R0() {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        C40496a.m164887c().mo31222a(new z()).mo31205b(new y());
    }

    /* renamed from: S */
    public String m98801S(String[] strs, List<Group> list) {
        List<PersonGroup> listM98747O = m98747O();
        String str = "";
        if (strs != null) {
            String str2 = "";
            for (int i11 = 0; i11 < strs.length && !TextUtils.isEmpty(strs[i11]); i11++) {
                Iterator<PersonGroup> it = listM98747O.iterator();
                while (true) {
                    if (it.hasNext()) {
                        PersonGroup next = it.next();
                        if ((next.getId() + "").equals(strs[i11])) {
                            str2 = str2 + next.getName() + "、";
                            break;
                        }
                    }
                }
            }
            str = str2;
        }
        if (list != null && !list.isEmpty()) {
            Iterator<Group> it2 = list.iterator();
            while (it2.hasNext()) {
                str = str + it2.next().getName() + "、";
            }
        }
        if (!TextUtils.isEmpty(str) && str.contains("、")) {
            return str.substring(0, str.length() - 1);
        }
        return str;
    }

    /* renamed from: T */
    public PersonGroup m98803T(String id2) {
        if (TextUtils.isEmpty(id2)) {
            return null;
        }
        for (PersonGroup personGroup : new ArrayList(f91218h)) {
            if (id2.equals(personGroup.getId() + "")) {
                return personGroup;
            }
        }
        return null;
    }

    /* renamed from: T0 */
    public void m98804T0(String gid, String name) {
        if (!TextUtils.isEmpty(gid)) {
            for (PersonGroup personGroup : f91218h) {
                if (gid.equals(personGroup.getId() + "")) {
                    personGroup.setName(name);
                    this.f91229b.m139940o(personGroup);
                    return;
                }
            }
        }
    }

    /* renamed from: U0 */
    public void m98806U0(final List<PersonGroup> list) {
        C40496a.m164887c().mo31222a(new n0(list)).execute();
    }

    /* renamed from: V0 */
    public void m98808V0(final List<ContactPersonInfo> list) {
        C40496a.m164887c().mo31222a(new p0(list)).execute();
    }

    /* renamed from: W0 */
    public void m98810W0(final String puid) {
        C40496a.m164886b().mo31222a(new k0(puid)).execute();
    }

    /* renamed from: Y */
    public String m98812Y(String puid) {
        if (!AccountManager.m97946E().m98012c0() && TextUtils.equals(puid, AccountManager.m97946E().m97969F().getPuid())) {
            return "";
        }
        if (!f91220j) {
            m98826n0(null);
        }
        TextUtils.isEmpty(puid);
        return "";
    }

    /* renamed from: Z */
    public String m98813Z(String puid, String defaultName) {
        String strM98812Y = m98812Y(puid);
        if (!TextUtils.isEmpty(strM98812Y)) {
            return strM98812Y;
        }
        return defaultName;
    }

    /* renamed from: a0 */
    public String m98814a0(String uid) {
        if (!AccountManager.m97946E().m98012c0() && TextUtils.equals(uid, AccountManager.m97946E().m97969F().getUid())) {
            return "";
        }
        if (!f91220j) {
            m98826n0(null);
        }
        TextUtils.isEmpty(uid);
        return "";
    }

    /* renamed from: b0 */
    public String m98815b0(String uid, String defaultName) {
        String strM98814a0 = m98814a0(uid);
        if (!TextUtils.isEmpty(strM98814a0)) {
            return strM98814a0;
        }
        return defaultName;
    }

    /* renamed from: c0 */
    public final void m98816c0(List<ContactPersonInfo> lists, int id2) {
        for (ContactPersonInfo contactPersonInfo : lists) {
            for (int i11 = 0; i11 < f91219i.size(); i11++) {
                ContactPersonInfo contactPersonInfo2 = f91219i.get(i11);
                if (contactPersonInfo.getGid() == contactPersonInfo2.getGid() && TextUtils.equals(contactPersonInfo.getPuid(), contactPersonInfo2.getPuid())) {
                    ContactPersonInfo contactPersonInfoM98790L = m98790L(contactPersonInfo.getPuid(), id2);
                    if (contactPersonInfoM98790L != null) {
                        f91219i.remove(contactPersonInfoM98790L);
                    }
                    contactPersonInfo2.setGid(id2);
                }
            }
        }
        m98770B();
    }

    /* renamed from: g0 */
    public int m98819g0(String uid) {
        if (!AccountManager.m97946E().m98012c0() && TextUtils.equals(uid, AccountManager.m97946E().m97969F().getUid())) {
            return 0;
        }
        if (!f91220j) {
            m98826n0(null);
        }
        if (TextUtils.isEmpty(uid)) {
            return 0;
        }
        for (ContactPersonInfo contactPersonInfo : f91216f) {
            if (TextUtils.equals(uid, contactPersonInfo.getUid())) {
                if (contactPersonInfo.getEachother() != 1) {
                    return 1;
                }
                return 2;
            }
        }
        return 0;
    }

    /* renamed from: h0 */
    public int m98820h0(String puid) {
        if (!AccountManager.m97946E().m98012c0() && TextUtils.equals(puid, AccountManager.m97946E().m97969F().getPuid())) {
            return 0;
        }
        if (!f91220j) {
            m98826n0(null);
        }
        if (TextUtils.isEmpty(puid)) {
            return 0;
        }
        for (ContactPersonInfo contactPersonInfo : f91216f) {
            if (TextUtils.equals(puid, contactPersonInfo.getPuid())) {
                if (contactPersonInfo.getEachother() != 1) {
                    return 1;
                }
                return 2;
            }
        }
        return 0;
    }

    /* renamed from: i0 */
    public boolean m98821i0(String uid) {
        if (m98819g0(uid) != 0) {
            return true;
        }
        return false;
    }

    /* renamed from: j0 */
    public boolean m98822j0(String puid) {
        if (m98820h0(puid) != 0) {
            return true;
        }
        return false;
    }

    /* renamed from: k0 */
    public boolean m98823k0(String uid) {
        if (!AccountManager.m97946E().m98012c0() && TextUtils.equals(uid, AccountManager.m97946E().m97969F().getUid())) {
            return true;
        }
        if (f91216f == null) {
            m98826n0(null);
        }
        if (TextUtils.isEmpty(uid)) {
            return false;
        }
        Iterator<ContactPersonInfo> it = f91216f.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ContactPersonInfo next = it.next();
            if (TextUtils.equals(uid, next.getUid())) {
                if (next.getTopsign() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: m0 */
    public void m98825m0() {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        C40496a.m164887c().mo31222a(new x()).mo31205b(new w());
    }

    /* renamed from: n0 */
    public void m98826n0(final InterfaceC26057a listener) {
        m98827o0(listener);
    }

    /* renamed from: q0 */
    public void m98829q0(InterfaceC40499d<List<PersonGroup>> jobCallback) {
        m98825m0();
        m98835t0(jobCallback);
    }

    /* renamed from: r */
    public void m98830r(List<ContactPersonInfo> contactPersonInfoList) {
        for (ContactPersonInfo contactPersonInfo : contactPersonInfoList) {
            boolean z11 = true;
            for (int i11 = 0; i11 < f91216f.size(); i11++) {
                if (f91216f.get(i11).equals(contactPersonInfo)) {
                    z11 = false;
                }
            }
            if (z11) {
                m98834t(contactPersonInfo);
            }
        }
    }

    /* renamed from: t0 */
    public void m98835t0(InterfaceC40499d<List<PersonGroup>> jobCallback) {
        C40496a.m164887c().mo31222a(new v()).mo31205b(new k(jobCallback));
    }

    /* renamed from: u */
    public final void m98836u(final ContactPersonInfo personInfo) {
        m98834t(personInfo);
        C24183b.m98425j(this.f91228a).m98441t(personInfo.getUid(), personInfo.getPuid(), true);
        EventBus.getDefault().post(new C37260e());
        C40496a.m164887c().mo31222a(new l0(personInfo)).execute();
    }

    /* renamed from: u0 */
    public void m98837u0(final InterfaceC26057a listener) {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        if (f91223m) {
            C6335d.m22919d().m23008u().mo22911w(f91214d, "loadPersonGroupFromServer return..");
            return;
        }
        f91223m = true;
        if (listener != null) {
            listener.onPreExecute();
        }
        C37809d.m155497q(AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), 1, 9999, new r0(listener));
        m98839v0(null);
    }

    /* renamed from: v */
    public void m98838v(String str, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (int i11 = 0; i11 < f91216f.size(); i11++) {
            ContactPersonInfo contactPersonInfo = f91216f.get(i11);
            if (TextUtils.equals(contactPersonInfo.getUid(), str)) {
                contactPersonInfo.setEachother(z11 ? 1 : 0);
                return;
            }
        }
        ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(this.f91228a).m139874Q(str);
        if (contactPersonInfoM139874Q == null) {
            contactPersonInfoM139874Q = new ContactPersonInfo();
            contactPersonInfoM139874Q.setUid(str);
        }
        contactPersonInfoM139874Q.setEachother(z11 ? 1 : 0);
        m98836u(contactPersonInfoM139874Q);
    }

    /* renamed from: x */
    public void m98841x(String name, String gid, List<ContactPersonInfo> list_person, final InterfaceC26057a listener) {
        if ((TextUtils.isEmpty(name) && TextUtils.isEmpty(gid)) || list_person.isEmpty()) {
            return;
        }
        String uid = AccountManager.m97946E().m97969F().getUid();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        for (ContactPersonInfo contactPersonInfo : list_person) {
            if (!TextUtils.isEmpty(contactPersonInfo.getPuid())) {
                sb2.append(contactPersonInfo.getPuid());
                sb2.append(",");
            } else {
                sb3.append(contactPersonInfo.getUid());
                sb3.append(",");
            }
        }
        if (listener != null) {
            listener.onPreExecute();
        }
        C37809d.m155485e(uid, puid, gid, sb2.toString(), sb3.toString(), new t0(listener));
    }

    /* renamed from: x0 */
    public void m98842x0(final String gid, final String name, final InterfaceC26057a listener) {
        if (TextUtils.isEmpty(name) && TextUtils.isEmpty(gid)) {
            return;
        }
        if (listener != null) {
            listener.onPreExecute();
        }
        C37809d.m155499s(AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getPuid(), gid, name, new s(gid, name, listener));
    }

    /* renamed from: y */
    public void m98843y(List<ContactPersonInfo> contactPersonInfoList) {
        for (ContactPersonInfo contactPersonInfo : contactPersonInfoList) {
            if (contactPersonInfo.getGid() != 0) {
                boolean z11 = true;
                for (int i11 = 0; i11 < f91219i.size(); i11++) {
                    ContactPersonInfo contactPersonInfo2 = f91219i.get(i11);
                    if (contactPersonInfo2.equals(contactPersonInfo) && contactPersonInfo.getGid() == contactPersonInfo2.getGid()) {
                        z11 = false;
                    }
                }
                if (z11) {
                    f91219i.add(contactPersonInfo);
                }
            }
        }
        m98770B();
    }

    /* renamed from: y0 */
    public void m98844y0(String uid) {
        if (TextUtils.isEmpty(uid)) {
            return;
        }
        for (int i11 = 0; i11 < f91219i.size(); i11++) {
            if (TextUtils.equals(uid, f91219i.get(i11).getUid())) {
                f91219i.remove(i11);
            }
        }
        m98770B();
    }

    /* renamed from: z */
    public void m98845z(String uid) {
        if (TextUtils.isEmpty(uid)) {
            return;
        }
        if (f91216f == null) {
            m98826n0(null);
        }
        for (ContactPersonInfo contactPersonInfo : f91216f) {
            if (TextUtils.equals(uid, contactPersonInfo.getUid()) && contactPersonInfo.getTopsign() != 1) {
                contactPersonInfo.setAttentionTime(System.currentTimeMillis());
                contactPersonInfo.setTopsign(1);
                return;
            }
        }
        ContactPersonInfo contactPersonInfo2 = new ContactPersonInfo();
        contactPersonInfo2.setUid(uid);
        contactPersonInfo2.setTopsign(1);
        m98834t(contactPersonInfo2);
    }

    /* renamed from: z0 */
    public void m98846z0(String uid, String puid) {
        if (!TextUtils.isEmpty(uid) || !TextUtils.isEmpty(puid)) {
            C24183b.m98425j(this.f91228a).m98441t(uid, puid, false);
            for (int i11 = 0; i11 < f91216f.size(); i11++) {
                ContactPersonInfo contactPersonInfo = f91216f.get(i11);
                if (TextUtils.equals(puid, contactPersonInfo.getPuid()) || TextUtils.equals(uid, contactPersonInfo.getUid())) {
                    f91216f.remove(i11);
                    EventBus.getDefault().post(new C37260e());
                    C40496a.m164886b().mo31222a(new m0(contactPersonInfo)).execute();
                    return;
                }
            }
        }
    }
}
