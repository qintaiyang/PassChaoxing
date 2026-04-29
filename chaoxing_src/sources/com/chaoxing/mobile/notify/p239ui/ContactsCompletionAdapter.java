package com.chaoxing.mobile.notify.p239ui;

import android.app.Activity;
import android.database.SQLException;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.common.C10882d;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.notify.C19065e;
import com.chaoxing.mobile.notify.bean.C19062a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.MultipleUnitsInfo;
import com.chaoxing.study.contacts.PersonsDeptsInfo;
import com.chaoxing.study.contacts.bean.AllowConfig;
import com.chaoxing.study.contacts.bean.C24157d;
import com.chaoxing.study.contacts.bean.C24158e;
import com.chaoxing.study.contacts.manager.C24184c;
import com.chaoxing.study.contacts.manager.C24190i;
import com.chaoxing.study.contacts.manager.C24197p;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TList;
import com.fanzhou.p294to.TMsgList2;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p1063wv.C41243d;
import p624he.C33627c;
import p693js.C35187a;
import p693js.C35189c;
import p693js.C35192f;
import p790ns.C38007b;
import sd.C40045b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ContactsCompletionAdapter extends BaseAdapter implements Filterable {

    /* renamed from: r */
    public static final String f69808r = "ContactsCompletionAdapter";

    /* renamed from: a */
    public Activity f69809a;

    /* renamed from: b */
    public C35189c f69810b;

    /* renamed from: c */
    public C35187a f69811c;

    /* renamed from: d */
    public C8768q1 f69812d;

    /* renamed from: e */
    public C24184c f69813e;

    /* renamed from: f */
    public Filter f69814f;

    /* renamed from: h */
    public InterfaceC19081c f69816h;

    /* renamed from: i */
    public String f69817i;

    /* renamed from: j */
    public int f69818j;

    /* renamed from: k */
    public boolean f69819k;

    /* renamed from: l */
    public boolean f69820l;

    /* renamed from: m */
    public View f69821m;

    /* renamed from: n */
    public String f69822n;

    /* renamed from: o */
    public String f69823o;

    /* renamed from: g */
    public List<Parcelable> f69815g = new ArrayList();

    /* renamed from: p */
    public String f69824p = "https://structureyd.chaoxing.com/apis/roster/searchRosterUser?fid=%s&puid=%s&serviceId=%s&deptId=%s&keyword=%s&page=%s&pageSize=%s";

    /* renamed from: q */
    public String f69825q = "https://photo.chaoxing.com/p/%s_80";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class EmptyItem implements Parcelable {
        public static final Parcelable.Creator<EmptyItem> CREATOR = new C19078a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.ContactsCompletionAdapter$EmptyItem$a */
        public class C19078a implements Parcelable.Creator<EmptyItem> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public EmptyItem createFromParcel(Parcel in2) {
                return new EmptyItem(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public EmptyItem[] newArray(int size) {
                return new EmptyItem[size];
            }
        }

        public EmptyItem() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public EmptyItem(Parcel in2) {
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ContactsCompletionAdapter$a */
    public class C19079a extends C2815a<TMsgList2<TList<ContactPersonInfo>>> {
        public C19079a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ContactsCompletionAdapter$b */
    public class C19080b extends Filter {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.ContactsCompletionAdapter$b$a */
        public class a extends C2815a<TMsgList2<TList<ContactPersonInfo>>> {
            public a() {
            }
        }

        public C19080b() {
        }

        @Override // android.widget.Filter
        public Filter.FilterResults performFiltering(CharSequence constraint) {
            List<ContactsDepartmentInfo> listM139825u;
            EmptyItem emptyItem;
            if (constraint == null) {
                return null;
            }
            ContactsCompletionAdapter.this.f69817i = constraint.toString();
            ArrayList arrayList = new ArrayList();
            if (C19062a.m74953a(ContactsCompletionAdapter.this.f69809a).m74954b() == 1) {
                C6335d.m22919d().m23008u().mo22909i(ContactsCompletionAdapter.f69808r, "performFiltering =  if");
                List listSynchronizedList = Collections.synchronizedList(new ArrayList());
                listSynchronizedList.clear();
                try {
                    try {
                        TMsgList2 tMsgList2 = (TMsgList2) C41243d.m166798a().m107936s(C33627c.m135962j(String.format(ContactsCompletionAdapter.this.f69824p, "", AccountManager.m97946E().m97969F().getPuid(), "", "", ContactsCompletionAdapter.this.f69817i, 1, 200), new C40045b().mo132436a()), new a().m2969g());
                        if (tMsgList2.getResult() == 1 && tMsgList2.getData() != null && !((TList) tMsgList2.getData()).getList().isEmpty()) {
                            List list = ((TList) tMsgList2.getData()).getList();
                            ContactsCompletionAdapter.this.m75211K(list);
                            listSynchronizedList.addAll(list);
                            arrayList.addAll(listSynchronizedList);
                        }
                        listM139825u = TextUtils.isEmpty(ContactsCompletionAdapter.this.f69817i) ? null : TextUtils.equals(ContactsCompletionAdapter.this.f69817i, "职能部门") ? ContactsCompletionAdapter.this.f69811c.m139825u("") : ContactsCompletionAdapter.this.f69811c.m139825u(ContactsCompletionAdapter.this.f69817i);
                        List<ContactsDepartmentInfo> listM139804A = ContactsCompletionAdapter.this.f69811c.m139804A(ContactsCompletionAdapter.this.f69817i, false);
                        ContactsCompletionAdapter contactsCompletionAdapter = ContactsCompletionAdapter.this;
                        List listM75205E = contactsCompletionAdapter.m75205E(GroupManager.m53092I(contactsCompletionAdapter.f69809a).m53112F());
                        List<ContactPersonInfo> listM139887d0 = ContactsCompletionAdapter.this.f69810b.m139887d0(ContactsCompletionAdapter.this.f69817i, false);
                        if (!C33960f.m137131g(listM139887d0)) {
                            for (int size = listM139887d0.size() - 1; size >= 0; size--) {
                                ContactPersonInfo contactPersonInfo = listM139887d0.get(size);
                                if (!C33960f.m137131g(arrayList)) {
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= arrayList.size()) {
                                            break;
                                        }
                                        if ((arrayList.get(i11) instanceof ContactPersonInfo) && TextUtils.equals(((ContactPersonInfo) arrayList.get(i11)).getPuid(), contactPersonInfo.getPuid())) {
                                            listM139887d0.remove(size);
                                            break;
                                        }
                                        i11++;
                                    }
                                }
                            }
                            arrayList.addAll(listM139887d0);
                        }
                        if (!C33960f.m137131g(listM139825u)) {
                            arrayList.addAll(listM139825u);
                        }
                        if (!C33960f.m137131g(listM139804A)) {
                            arrayList.addAll(listM139804A);
                        }
                        if (!C33960f.m137131g(listM75205E)) {
                            arrayList.addAll(listM75205E);
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        listM139825u = TextUtils.isEmpty(ContactsCompletionAdapter.this.f69817i) ? null : TextUtils.equals(ContactsCompletionAdapter.this.f69817i, "职能部门") ? ContactsCompletionAdapter.this.f69811c.m139825u("") : ContactsCompletionAdapter.this.f69811c.m139825u(ContactsCompletionAdapter.this.f69817i);
                        List<ContactsDepartmentInfo> listM139804A2 = ContactsCompletionAdapter.this.f69811c.m139804A(ContactsCompletionAdapter.this.f69817i, false);
                        ContactsCompletionAdapter contactsCompletionAdapter2 = ContactsCompletionAdapter.this;
                        List listM75205E2 = contactsCompletionAdapter2.m75205E(GroupManager.m53092I(contactsCompletionAdapter2.f69809a).m53112F());
                        List<ContactPersonInfo> listM139887d02 = ContactsCompletionAdapter.this.f69810b.m139887d0(ContactsCompletionAdapter.this.f69817i, false);
                        if (!C33960f.m137131g(listM139887d02)) {
                            for (int size2 = listM139887d02.size() - 1; size2 >= 0; size2--) {
                                ContactPersonInfo contactPersonInfo2 = listM139887d02.get(size2);
                                if (!C33960f.m137131g(arrayList)) {
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 >= arrayList.size()) {
                                            break;
                                        }
                                        if ((arrayList.get(i12) instanceof ContactPersonInfo) && TextUtils.equals(((ContactPersonInfo) arrayList.get(i12)).getPuid(), contactPersonInfo2.getPuid())) {
                                            listM139887d02.remove(size2);
                                            break;
                                        }
                                        i12++;
                                    }
                                }
                            }
                            arrayList.addAll(listM139887d02);
                        }
                        if (!C33960f.m137131g(listM139825u)) {
                            arrayList.addAll(listM139825u);
                        }
                        if (!C33960f.m137131g(listM139804A2)) {
                            arrayList.addAll(listM139804A2);
                        }
                        if (!C33960f.m137131g(listM75205E2)) {
                            arrayList.addAll(listM75205E2);
                        }
                        if (arrayList.size() == 0) {
                            emptyItem = new EmptyItem();
                        }
                    }
                    if (arrayList.size() == 0) {
                        emptyItem = new EmptyItem();
                        arrayList.add(emptyItem);
                    }
                } catch (Throwable th2) {
                    listM139825u = TextUtils.isEmpty(ContactsCompletionAdapter.this.f69817i) ? null : TextUtils.equals(ContactsCompletionAdapter.this.f69817i, "职能部门") ? ContactsCompletionAdapter.this.f69811c.m139825u("") : ContactsCompletionAdapter.this.f69811c.m139825u(ContactsCompletionAdapter.this.f69817i);
                    List<ContactsDepartmentInfo> listM139804A3 = ContactsCompletionAdapter.this.f69811c.m139804A(ContactsCompletionAdapter.this.f69817i, false);
                    ContactsCompletionAdapter contactsCompletionAdapter3 = ContactsCompletionAdapter.this;
                    List listM75205E3 = contactsCompletionAdapter3.m75205E(GroupManager.m53092I(contactsCompletionAdapter3.f69809a).m53112F());
                    List<ContactPersonInfo> listM139887d03 = ContactsCompletionAdapter.this.f69810b.m139887d0(ContactsCompletionAdapter.this.f69817i, false);
                    if (!C33960f.m137131g(listM139887d03)) {
                        for (int size3 = listM139887d03.size() - 1; size3 >= 0; size3--) {
                            ContactPersonInfo contactPersonInfo3 = listM139887d03.get(size3);
                            if (!C33960f.m137131g(arrayList)) {
                                int i13 = 0;
                                while (true) {
                                    if (i13 >= arrayList.size()) {
                                        break;
                                    }
                                    if ((arrayList.get(i13) instanceof ContactPersonInfo) && TextUtils.equals(((ContactPersonInfo) arrayList.get(i13)).getPuid(), contactPersonInfo3.getPuid())) {
                                        listM139887d03.remove(size3);
                                        break;
                                    }
                                    i13++;
                                }
                            }
                        }
                        arrayList.addAll(listM139887d03);
                    }
                    if (!C33960f.m137131g(listM139825u)) {
                        arrayList.addAll(listM139825u);
                    }
                    if (!C33960f.m137131g(listM139804A3)) {
                        arrayList.addAll(listM139804A3);
                    }
                    if (!C33960f.m137131g(listM75205E3)) {
                        arrayList.addAll(listM75205E3);
                    }
                    if (arrayList.size() == 0) {
                        arrayList.add(new EmptyItem());
                    }
                    throw th2;
                }
            } else {
                C6335d.m22919d().m23008u().mo22909i(ContactsCompletionAdapter.f69808r, "performFiltering =  else");
                List<ContactPersonInfo> listM139892h0 = ContactsCompletionAdapter.this.f69810b.m139892h0(ContactsCompletionAdapter.this.f69817i);
                ContactsCompletionAdapter contactsCompletionAdapter4 = ContactsCompletionAdapter.this;
                List listM75210J = contactsCompletionAdapter4.m75210J(contactsCompletionAdapter4.f69817i, listM139892h0, null);
                if (ContactsCompletionAdapter.this.f69818j == C10883e.f36870n0) {
                    if (!C33960f.m137131g(listM75210J)) {
                        arrayList.addAll(listM75210J);
                    }
                    if (arrayList.size() == 0) {
                        arrayList.add(new EmptyItem());
                    }
                    Filter.FilterResults filterResults = new Filter.FilterResults();
                    filterResults.count = arrayList.size();
                    filterResults.values = arrayList;
                    return filterResults;
                }
                listM139825u = TextUtils.isEmpty(ContactsCompletionAdapter.this.f69817i) ? null : TextUtils.equals(ContactsCompletionAdapter.this.f69817i, "职能部门") ? ContactsCompletionAdapter.this.f69811c.m139825u("") : ContactsCompletionAdapter.this.f69811c.m139825u(ContactsCompletionAdapter.this.f69817i);
                C6335d.m22919d().m23008u().mo22909i(ContactsCompletionAdapter.f69808r, "performFiltering =  else---keyWord" + ContactsCompletionAdapter.this.f69817i + "---职能部门--" + Arrays.toString(ContactsCompletionAdapter.this.m75207G(listM139825u).toArray()) + "搜索结果size为" + listM139825u.size());
                List<ContactsDepartmentInfo> listM139804A4 = ContactsCompletionAdapter.this.f69811c.m139804A(ContactsCompletionAdapter.this.f69817i, false);
                C6335d.m22919d().m23008u().mo22909i(ContactsCompletionAdapter.f69808r, "performFiltering =  else---keyWord" + ContactsCompletionAdapter.this.f69817i + "---团队--" + Arrays.toString(ContactsCompletionAdapter.this.m75207G(listM139804A4).toArray()) + "搜索结果size为" + listM139804A4.size());
                ContactsCompletionAdapter contactsCompletionAdapter5 = ContactsCompletionAdapter.this;
                List listM75205E4 = contactsCompletionAdapter5.m75205E(GroupManager.m53092I(contactsCompletionAdapter5.f69809a).m53112F());
                if (!C33960f.m137131g(listM75210J)) {
                    arrayList.addAll(listM75210J);
                }
                if (!C33960f.m137131g(listM139825u)) {
                    arrayList.addAll(listM139825u);
                }
                if (!C33960f.m137131g(listM139804A4)) {
                    arrayList.addAll(listM139804A4);
                }
                if (!C33960f.m137131g(listM75205E4)) {
                    arrayList.addAll(listM75205E4);
                }
                if (arrayList.size() == 0) {
                    arrayList.add(new EmptyItem());
                }
            }
            Filter.FilterResults filterResults2 = new Filter.FilterResults();
            filterResults2.count = arrayList.size();
            filterResults2.values = arrayList;
            return filterResults2;
        }

        @Override // android.widget.Filter
        public void publishResults(CharSequence constraint, Filter.FilterResults results) {
            if (results == null || TextUtils.isEmpty(constraint)) {
                if (ContactsCompletionAdapter.this.f69816h != null) {
                    ContactsCompletionAdapter.this.f69816h.mo75221a(0);
                    return;
                }
                return;
            }
            ContactsCompletionAdapter.this.f69815g.clear();
            List list = (List) results.values;
            if (!C33960f.m137131g(list)) {
                ContactsCompletionAdapter.this.f69815g.addAll(list);
            }
            if (ContactsCompletionAdapter.this.f69816h != null) {
                ContactsCompletionAdapter.this.f69816h.mo75221a(ContactsCompletionAdapter.this.f69815g.size());
            }
        }

        public /* synthetic */ C19080b(ContactsCompletionAdapter contactsCompletionAdapter, C19079a c19079a) {
            this();
        }

        @Override // android.widget.Filter
        public CharSequence convertResultToString(Object resultValue) {
            return resultValue instanceof EmptyItem ? ContactsCompletionAdapter.this.f69817i : "";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ContactsCompletionAdapter$c */
    public interface InterfaceC19081c {
        /* renamed from: a */
        void mo75221a(int count);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ContactsCompletionAdapter$d */
    public class C19082d extends Filter {
        public C19082d() {
        }

        @Override // android.widget.Filter
        public Filter.FilterResults performFiltering(CharSequence constraint) {
            List listM75204D;
            List listM75204D2;
            List listM75210J;
            if (constraint == null) {
                return null;
            }
            ContactsCompletionAdapter.this.f69817i = constraint.toString();
            ArrayList arrayList = new ArrayList();
            if (ContactsCompletionAdapter.this.f69820l && ContactsCompletionAdapter.this.f69819k) {
                try {
                    try {
                        ContactsCompletionAdapter contactsCompletionAdapter = ContactsCompletionAdapter.this;
                        List listM75203C = contactsCompletionAdapter.m75203C(contactsCompletionAdapter.f69823o);
                        List<ContactPersonInfo> listM139885b0 = ContactsCompletionAdapter.this.f69810b.m139885b0(ContactsCompletionAdapter.this.f69817i, ContactsCompletionAdapter.this.f69822n);
                        ContactsCompletionAdapter contactsCompletionAdapter2 = ContactsCompletionAdapter.this;
                        listM75210J = contactsCompletionAdapter2.m75210J(contactsCompletionAdapter2.f69817i, listM139885b0, listM75203C);
                        listM75204D2 = ContactsCompletionAdapter.this.m75204D(listM75210J);
                    } catch (Exception e11) {
                        C6335d.m22919d().m23008u().mo22907e(ContactsCompletionAdapter.f69808r, "PickFilter CandS --" + e11);
                        List<ContactPersonInfo> listM139885b02 = ContactsCompletionAdapter.this.f69810b.m139885b0(ContactsCompletionAdapter.this.f69817i, ContactsCompletionAdapter.this.f69822n);
                        ContactsCompletionAdapter contactsCompletionAdapter3 = ContactsCompletionAdapter.this;
                        List listM75210J2 = contactsCompletionAdapter3.m75210J(contactsCompletionAdapter3.f69817i, listM139885b02, null);
                        listM75204D2 = ContactsCompletionAdapter.this.m75204D(listM75210J2);
                        if (listM75210J2 != null) {
                        }
                    }
                    if (listM75210J != null) {
                        arrayList.addAll(listM75204D2);
                    }
                } catch (Throwable th2) {
                    List<ContactPersonInfo> listM139885b03 = ContactsCompletionAdapter.this.f69810b.m139885b0(ContactsCompletionAdapter.this.f69817i, ContactsCompletionAdapter.this.f69822n);
                    ContactsCompletionAdapter contactsCompletionAdapter4 = ContactsCompletionAdapter.this;
                    List listM75210J3 = contactsCompletionAdapter4.m75210J(contactsCompletionAdapter4.f69817i, listM139885b03, null);
                    List listM75204D3 = ContactsCompletionAdapter.this.m75204D(listM75210J3);
                    if (listM75210J3 != null) {
                        arrayList.addAll(listM75204D3);
                    }
                    throw th2;
                }
            } else if (ContactsCompletionAdapter.this.f69819k) {
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        ContactsCompletionAdapter contactsCompletionAdapter5 = ContactsCompletionAdapter.this;
                        List listM75203C2 = contactsCompletionAdapter5.m75203C(contactsCompletionAdapter5.f69823o);
                        ContactsCompletionAdapter contactsCompletionAdapter6 = ContactsCompletionAdapter.this;
                        listM75204D = ContactsCompletionAdapter.this.m75204D(contactsCompletionAdapter6.m75210J(contactsCompletionAdapter6.f69817i, null, listM75203C2));
                    } catch (Exception e12) {
                        C6335d.m22919d().m23008u().mo22907e(ContactsCompletionAdapter.f69808r, "PickFilter loadStruct --" + e12);
                        listM75204D = ContactsCompletionAdapter.this.m75204D(arrayList2);
                        if (listM75204D != null) {
                        }
                    }
                    if (listM75204D != null) {
                        arrayList.addAll(listM75204D);
                    }
                } catch (Throwable th3) {
                    List listM75204D4 = ContactsCompletionAdapter.this.m75204D(arrayList2);
                    if (listM75204D4 != null) {
                        arrayList.addAll(listM75204D4);
                    }
                    throw th3;
                }
            } else if (ContactsCompletionAdapter.this.f69820l) {
                List<ContactPersonInfo> listM139885b04 = ContactsCompletionAdapter.this.f69810b.m139885b0(ContactsCompletionAdapter.this.f69817i, ContactsCompletionAdapter.this.f69822n);
                ContactsCompletionAdapter contactsCompletionAdapter7 = ContactsCompletionAdapter.this;
                List listM75210J4 = contactsCompletionAdapter7.m75210J(contactsCompletionAdapter7.f69817i, listM139885b04, null);
                if (!C33960f.m137131g(listM75210J4)) {
                    arrayList.addAll(listM75210J4);
                }
            } else {
                List<ContactPersonInfo> listM139849C = ContactsCompletionAdapter.this.f69810b.m139849C(ContactsCompletionAdapter.this.f69817i);
                ContactsCompletionAdapter contactsCompletionAdapter8 = ContactsCompletionAdapter.this;
                List listM75210J5 = contactsCompletionAdapter8.m75210J(contactsCompletionAdapter8.f69817i, listM139849C, null);
                if (!C33960f.m137131g(listM75210J5)) {
                    arrayList.addAll(listM75210J5);
                }
                C6335d.m22919d().m23008u().mo22911w(ContactsCompletionAdapter.f69808r, " no contact & struct data!!");
            }
            ContactsCompletionAdapter.this.m75202B(arrayList);
            Filter.FilterResults filterResults = new Filter.FilterResults();
            filterResults.count = arrayList.size();
            filterResults.values = arrayList;
            return filterResults;
        }

        @Override // android.widget.Filter
        public void publishResults(CharSequence constraint, Filter.FilterResults results) {
            if (results == null || TextUtils.isEmpty(constraint)) {
                if (ContactsCompletionAdapter.this.f69816h != null) {
                    ContactsCompletionAdapter.this.f69816h.mo75221a(0);
                    return;
                }
                return;
            }
            ContactsCompletionAdapter.this.f69815g.clear();
            List list = (List) results.values;
            if (!C33960f.m137131g(list)) {
                ContactsCompletionAdapter.this.f69815g.addAll(list);
            }
            if (ContactsCompletionAdapter.this.f69816h != null) {
                ContactsCompletionAdapter.this.f69816h.mo75221a(ContactsCompletionAdapter.this.f69815g.size());
            }
        }

        public /* synthetic */ C19082d(ContactsCompletionAdapter contactsCompletionAdapter, C19079a c19079a) {
            this();
        }

        @Override // android.widget.Filter
        public CharSequence convertResultToString(Object resultValue) {
            return resultValue instanceof EmptyItem ? ContactsCompletionAdapter.this.f69817i : "";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ContactsCompletionAdapter$e */
    public static class C19083e {

        /* renamed from: a */
        public CircleImageView f69830a;

        /* renamed from: b */
        public TextView f69831b;

        /* renamed from: c */
        public TextView f69832c;

        /* renamed from: d */
        public TextView f69833d;

        /* renamed from: e */
        public TextView f69834e;

        public /* synthetic */ C19083e(View view, C19079a c19079a) {
            this(view);
        }

        public C19083e(View itemView) {
            this.f69830a = (CircleImageView) itemView.findViewById(C8207R.id.ivPhoto);
            this.f69831b = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f69832c = (TextView) itemView.findViewById(C8207R.id.tv_dept);
            this.f69833d = (TextView) itemView.findViewById(C8207R.id.tv_self_tag);
            this.f69834e = (TextView) itemView.findViewById(C8207R.id.tv_group_tip);
        }
    }

    /* renamed from: I */
    public final void m75209I(TextView tvFrom, ContactPersonInfo conversationInfo) {
        tvFrom.setVisibility(0);
        int type = conversationInfo.getType();
        tvFrom.setClickable(false);
        if (type == 11) {
            tvFrom.setText(C25727R.string.common_all_web);
            return;
        }
        if (type == 14) {
            tvFrom.setText(this.f69809a.getString(C24133R.string.pcenter_contents_contants));
            return;
        }
        if (type == 8) {
            tvFrom.setText(C8207R.string.pcenter_contents_hint_team);
            return;
        }
        if (type == 19) {
            tvFrom.setText(C25727R.string.forward_messages);
        } else if (conversationInfo.getCata() == 2) {
            tvFrom.setText(C8207R.string.pcenter_contents_hint_team);
        } else {
            tvFrom.setText(C24133R.string.pcenter_message_SendWeChat_OrganizationContacts);
        }
    }

    /* renamed from: K */
    public final void m75211K(List<ContactPersonInfo> infoList) {
        for (int i11 = 0; i11 < infoList.size(); i11++) {
            ContactPersonInfo contactPersonInfo = infoList.get(i11);
            if (TextUtils.isEmpty(contactPersonInfo.getPic()) && !TextUtils.isEmpty(contactPersonInfo.getPuid())) {
                contactPersonInfo.setPic(String.format(this.f69825q, contactPersonInfo.getPuid()));
            }
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: z */
    public final void m75218z(int fromPick) {
        boolean zFind;
        if (fromPick == 1) {
            this.f69822n = this.f69813e.m98471q();
            this.f69823o = this.f69813e.m98472r();
        } else if (fromPick == 2) {
            this.f69822n = this.f69813e.m98468n();
            this.f69823o = this.f69813e.m98469o();
        }
        C6335d.m22919d().m23008u().mo22909i(f69808r, "handleFromPick --" + this.f69822n + ";" + this.f69823o);
        if (TextUtils.isEmpty(this.f69823o)) {
            zFind = false;
        } else {
            Matcher matcher = Pattern.compile("(?<!\\d)1385,|,1385(?!\\d)|(?<!\\d)1385(?!\\d)").matcher(this.f69823o);
            zFind = matcher.find();
            String strReplaceAll = matcher.replaceAll("");
            this.f69823o = strReplaceAll;
            if (!TextUtils.isEmpty(strReplaceAll)) {
                this.f69819k = true;
            }
        }
        if (!TextUtils.isEmpty(this.f69822n)) {
            if (!Pattern.compile("(?<!\\d)1385,|,1385(?!\\d)|(?<!\\d)1385(?!\\d)").matcher(this.f69822n).find() && zFind) {
                this.f69822n += ",1385";
            }
            this.f69820l = true;
        } else if (zFind) {
            this.f69822n = C10882d.f36811a;
            this.f69820l = true;
        }
        C6335d.m22919d().m23008u().mo22909i(f69808r, "loadContact=" + this.f69820l + ",loadStructureyd=" + this.f69819k + ",fromPick=" + fromPick);
        this.f69814f = new C19082d(this, null);
    }

    /* renamed from: B */
    public final void m75202B(List<Parcelable> listAllData) {
        List<ContactsDepartmentInfo> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(this.f69817i)) {
            arrayList = TextUtils.equals(this.f69817i, "职能部门") ? this.f69811c.m139825u("") : this.f69811c.m139825u(this.f69817i);
        }
        List<ContactsDepartmentInfo> listM139804A = this.f69811c.m139804A(this.f69817i, false);
        List<Group> listM75205E = m75205E(GroupManager.m53092I(this.f69809a).m53112F());
        List<MultipleUnitsInfo> arrayList2 = new ArrayList<>();
        List<MultipleUnitsInfo> list = (List) C38007b.m156584b().m156587d(C38007b.f140419c);
        int iM98467l = this.f69813e.m98467l();
        if (iM98467l == 1) {
            if (C24158e.f90879c && C24158e.f90886j) {
                C6335d.m22919d().m23008u().mo22935D(" loadOtherData fromPick=1 ");
                arrayList2 = m75206F(list, 1);
            }
        } else if (iM98467l == 2 && C24157d.f90842c && C24157d.f90849j) {
            C6335d.m22919d().m23008u().mo22935D(" loadOtherData fromPick=2 ");
            arrayList2 = m75206F(list, 2);
        }
        C6335d.m22919d().m23008u().mo22909i(f69808r, "loadOtherData listAllData=" + listAllData.size() + ",listFunc=" + arrayList.size() + ",listTeam=" + listM139804A.size() + ",listGroup=" + listM75205E.size() + ",listUnit=" + arrayList2.size());
        if (!C33960f.m137131g(arrayList2)) {
            listAllData.addAll(arrayList2);
        }
        if (!C33960f.m137131g(arrayList)) {
            listAllData.addAll(arrayList);
        }
        if (!C33960f.m137131g(listM139804A)) {
            listAllData.addAll(listM139804A);
        }
        if (!C33960f.m137131g(listM75205E)) {
            listAllData.addAll(listM75205E);
        }
        if (listAllData.size() == 0) {
            listAllData.add(new EmptyItem());
        }
    }

    /* renamed from: C */
    public final List<ContactPersonInfo> m75203C(String fids) throws Exception {
        List<ContactPersonInfo> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        listSynchronizedList.clear();
        TMsgList2 tMsgList2 = (TMsgList2) C41243d.m166798a().m107936s(C33627c.m135962j(C21883s.m86697Gb(this.f69809a, fids, this.f69817i), new C40045b().mo132436a()), new C19079a().m2969g());
        if (tMsgList2.getResult() == 1 && tMsgList2.getData() != null && !((TList) tMsgList2.getData()).getList().isEmpty()) {
            List<ContactPersonInfo> list = ((TList) tMsgList2.getData()).getList();
            m75211K(list);
            listSynchronizedList.addAll(list);
        }
        return listSynchronizedList;
    }

    /* renamed from: D */
    public final List<ContactPersonInfo> m75204D(List<ContactPersonInfo> listAllData) {
        if (listAllData == null) {
            listAllData = new ArrayList<>();
        }
        List<ContactPersonInfo> listM139887d0 = this.f69810b.m139887d0(this.f69817i, false);
        if (!C33960f.m137131g(listM139887d0)) {
            for (int size = listM139887d0.size() - 1; size >= 0; size--) {
                ContactPersonInfo contactPersonInfo = listM139887d0.get(size);
                if (!C33960f.m137131g(listAllData)) {
                    int i11 = 0;
                    while (true) {
                        if (i11 >= listAllData.size()) {
                            break;
                        }
                        if ((listAllData.get(i11) instanceof ContactPersonInfo) && TextUtils.equals(listAllData.get(i11).getPuid(), contactPersonInfo.getPuid())) {
                            listM139887d0.remove(size);
                            break;
                        }
                        i11++;
                    }
                }
            }
            listAllData.addAll(listM139887d0);
        }
        return listAllData;
    }

    /* renamed from: E */
    public final List<Group> m75205E(List<Group> list) {
        ArrayList arrayList = new ArrayList();
        if (!C33960f.m137131g(list)) {
            for (Group group : list) {
                if (group.getIsFolder() == 0 && group.getName().contains(this.f69817i)) {
                    arrayList.add(group);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: F */
    public final List<MultipleUnitsInfo> m75206F(List<MultipleUnitsInfo> list, int fromPick) {
        AllowConfig allowConfigM98474t;
        ArrayList arrayList = new ArrayList();
        if (!C33960f.m137131g(list)) {
            for (MultipleUnitsInfo multipleUnitsInfo : list) {
                if (multipleUnitsInfo.getName().contains(this.f69817i) && (allowConfigM98474t = C24184c.m98451m(this.f69809a).m98474t(multipleUnitsInfo.getFid(), fromPick)) != null) {
                    C6335d.m22919d().m23008u().mo22909i(f69808r, " searchKeywordUnits Contacts= " + allowConfigM98474t.getContacts() + " Structure= " + allowConfigM98474t.getStructure() + " type= " + multipleUnitsInfo.getType());
                    if (allowConfigM98474t.getContacts() == 1 && allowConfigM98474t.getStructure() == 1) {
                        if (TextUtils.equals(multipleUnitsInfo.getType(), "3")) {
                            arrayList.add(multipleUnitsInfo);
                        }
                    } else if (allowConfigM98474t.getContacts() == 1) {
                        if (TextUtils.equals(multipleUnitsInfo.getType(), "3") || TextUtils.equals(multipleUnitsInfo.getType(), "1")) {
                            arrayList.add(multipleUnitsInfo);
                        }
                    } else if (allowConfigM98474t.getStructure() == 1 && (TextUtils.equals(multipleUnitsInfo.getType(), "3") || TextUtils.equals(multipleUnitsInfo.getType(), "2"))) {
                        arrayList.add(multipleUnitsInfo);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: G */
    public final List<String> m75207G(List<ContactsDepartmentInfo> contactsDepartmentInfos) {
        ArrayList arrayList = new ArrayList();
        for (int size = contactsDepartmentInfos.size() - 1; size >= 0; size--) {
            arrayList.add(contactsDepartmentInfos.get(size).toString());
        }
        return arrayList;
    }

    /* renamed from: H */
    public void m75208H(InterfaceC19081c onFilterResultChangedLisenter) {
        this.f69816h = onFilterResultChangedLisenter;
    }

    /* renamed from: J */
    public final List<ContactPersonInfo> m75210J(String kw2, List<ContactPersonInfo> listContact, List<ContactPersonInfo> listSt) {
        int i11;
        if (listContact == null) {
            listContact = new ArrayList<>();
        }
        if (listSt == null) {
            listSt = new ArrayList<>();
        }
        List<ContactPersonInfo> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        List listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        new ArrayList();
        int iM98467l = this.f69813e.m98467l();
        List<ContactPersonInfo> listM98512l = (iM98467l == 1 || iM98467l == 2) ? C24190i.m98503i(this.f69809a).m98512l(listContact) : C24190i.m98503i(this.f69809a).m98509h(listContact);
        ArrayList arrayList = new ArrayList();
        if (listM98512l != null && !listM98512l.isEmpty()) {
            arrayList.addAll(listM98512l);
            listSynchronizedList.addAll(listM98512l);
        }
        for (int i12 = 0; i12 < listSt.size(); i12++) {
            ContactPersonInfo contactPersonInfo = listSt.get(i12);
            int i13 = 0;
            while (true) {
                if (i13 >= arrayList.size()) {
                    listSynchronizedList.add(contactPersonInfo);
                    break;
                }
                if (TextUtils.equals(((ContactPersonInfo) arrayList.get(i13)).getPuid(), contactPersonInfo.getPuid())) {
                    break;
                }
                i13++;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (listM98512l != null) {
            arrayList2.addAll(listSynchronizedList);
        }
        C24197p.m98584k(this.f69809a).m98594u(listSynchronizedList, this.f69817i);
        List<ContactPersonInfo> listM33888j2 = this.f69812d.m33888j2(kw2);
        if (listM33888j2 != null && !listM33888j2.isEmpty()) {
            listSynchronizedList2.addAll(listM33888j2);
        }
        if (listSynchronizedList2 != null && !listSynchronizedList2.isEmpty()) {
            for (int i14 = 0; i14 < listSynchronizedList.size(); i14++) {
                ContactPersonInfo contactPersonInfo2 = listSynchronizedList.get(i14);
                while (true) {
                    if (i11 >= listSynchronizedList2.size()) {
                        listSynchronizedList2.add(listSynchronizedList.get(i14));
                        break;
                    }
                    i11 = ((listSynchronizedList2.get(i11) instanceof ContactPersonInfo) && TextUtils.equals(((ContactPersonInfo) listSynchronizedList2.get(i11)).getPuid(), contactPersonInfo2.getPuid())) ? 0 : i11 + 1;
                }
            }
            listSynchronizedList.clear();
            listSynchronizedList.addAll(listSynchronizedList2);
        }
        return listSynchronizedList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f69815g.size();
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        return this.f69814f;
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f69815g.get(position);
    }

    /* renamed from: u */
    public final void m75213u(C19083e viewHolder) {
        int width = (int) (C6515e.m23596a(this.f69809a).getWidth() - C6514d.m23592a(this.f69809a, 82.0f));
        if (viewHolder.f69833d.getVisibility() == 0) {
            viewHolder.f69833d.measure(0, 0);
            width = (int) (width - (viewHolder.f69833d.getMeasuredWidth() + C6514d.m23592a(this.f69809a, 5.0f)));
        }
        if (viewHolder.f69832c.getVisibility() == 0) {
            viewHolder.f69832c.measure(0, 0);
            width = (int) (width - (viewHolder.f69832c.getMeasuredWidth() + C6514d.m23592a(this.f69809a, 15.0f)));
        }
        viewHolder.f69831b.setMaxWidth(width);
    }

    /* renamed from: w */
    public final View m75215w(int position, View convertView, ViewGroup parent) {
        C19083e c19083e;
        Parcelable parcelable = this.f69815g.get(position);
        if (parcelable instanceof EmptyItem) {
            if (this.f69821m == null) {
                View viewInflate = LayoutInflater.from(this.f69809a).inflate(C8207R.layout.item_notice_person_none, parent, false);
                this.f69821m = viewInflate;
                viewInflate.getLayoutParams().height = C6515e.m23596a(this.f69809a).getHeight();
            }
            return this.f69821m;
        }
        if (convertView == null || convertView.getTag() == null) {
            convertView = LayoutInflater.from(this.f69809a).inflate(C8207R.layout.item_notice_person, parent, false);
            c19083e = new C19083e(convertView, null);
            convertView.setTag(c19083e);
        } else {
            c19083e = (C19083e) convertView.getTag();
        }
        if (parcelable instanceof ContactPersonInfo) {
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parcelable;
            C26119y.m106942q(this.f69809a, contactPersonInfo.getPic(), c19083e.f69830a, C25727R.drawable.icon_user_head_portrait);
            String strM74968c = C19065e.m74966a().m74968c(contactPersonInfo.getPuid());
            if (TextUtils.isEmpty(strM74968c)) {
                strM74968c = contactPersonInfo.getShowName();
            }
            c19083e.f69831b.setText(m75217y(strM74968c));
            m75209I(c19083e.f69832c, contactPersonInfo);
            c19083e.f69833d.setVisibility(8);
            String description = contactPersonInfo.getDescription();
            if (TextUtils.isEmpty(description)) {
                c19083e.f69834e.setVisibility(8);
            } else {
                c19083e.f69834e.setText(description);
                c19083e.f69834e.setVisibility(0);
            }
        } else if (parcelable instanceof ContactsDepartmentInfo) {
            ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) parcelable;
            if (contactsDepartmentInfo.getOpen() == 2) {
                c19083e.f69830a.setImageResource(C8207R.drawable.icon_functional_department);
                c19083e.f69832c.setText(contactsDepartmentInfo.getUnit());
                c19083e.f69832c.setVisibility(0);
                c19083e.f69833d.setVisibility(8);
            } else if (contactsDepartmentInfo.getCustom() == 1) {
                c19083e.f69830a.setImageResource(C8207R.drawable.icon_search_result_team);
                c19083e.f69832c.setVisibility(8);
                if (TextUtils.equals(contactsDepartmentInfo.getCreatorid() + "", AccountManager.m97946E().m97969F().getUid())) {
                    c19083e.f69833d.setVisibility(8);
                } else {
                    c19083e.f69833d.setVisibility(8);
                }
            } else {
                c19083e.f69830a.setImageResource(C8207R.drawable.icon_search_result_dept);
                c19083e.f69832c.setVisibility(8);
                c19083e.f69833d.setVisibility(8);
            }
            c19083e.f69831b.setText(m75217y(contactsDepartmentInfo.getName()));
            c19083e.f69834e.setVisibility(8);
        } else if (parcelable instanceof Group) {
            Group group = (Group) parcelable;
            c19083e.f69830a.setImageResource(C8207R.drawable.icon_search_result_group);
            c19083e.f69831b.setText(m75217y(group.getName()));
            c19083e.f69833d.setVisibility(8);
            c19083e.f69832c.setVisibility(8);
            c19083e.f69834e.setVisibility(0);
            if (group.isShowMemberCount()) {
                c19083e.f69834e.setVisibility(0);
                c19083e.f69834e.setText(this.f69809a.getString(C8207R.string.grouplist_Sharedwith) + group.getS_memCount2() + this.f69809a.getString(C8207R.string.grouplist_people));
            } else {
                c19083e.f69834e.setVisibility(8);
            }
        } else if (parcelable instanceof MultipleUnitsInfo) {
            c19083e.f69830a.setImageResource(C8207R.drawable.icon_search_result_unit);
            c19083e.f69831b.setText(m75217y(((MultipleUnitsInfo) parcelable).getName()));
            c19083e.f69833d.setVisibility(8);
            c19083e.f69832c.setVisibility(8);
            c19083e.f69834e.setVisibility(8);
        }
        m75213u(c19083e);
        return convertView;
    }

    /* renamed from: x */
    public final String m75216x(String contactFids) throws SQLException {
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(contactFids)) {
            List<PersonsDeptsInfo> listM139979r = C35192f.m139960t(this.f69809a).m139979r("", contactFids);
            if (listM139979r != null && listM139979r.size() > 0) {
                for (int i11 = 0; i11 < listM139979r.size(); i11++) {
                    sb2.append(listM139979r.get(i11).getUid() + ",");
                }
            }
            if (!TextUtils.isEmpty(sb2.toString()) && sb2.substring(sb2.length() - 1, sb2.length()).equals(",")) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
        }
        return sb2.toString();
    }

    /* renamed from: y */
    public final SpannableString m75217y(String name) {
        return C26117w.m106862n(new SpannableString(name), this.f69817i, Color.parseColor("#33adff"));
    }

    public ContactsCompletionAdapter(@NonNull Activity activity) {
        this.f69809a = activity;
        if (activity instanceof CreateNoticeEditorActivity) {
            this.f69818j = ((CreateNoticeEditorActivity) activity).m75542L6();
        }
        this.f69810b = C35189c.m139842N(this.f69809a);
        this.f69811c = C35187a.m139803v(this.f69809a);
        this.f69812d = C8768q1.m33733O0(this.f69809a);
        C24184c c24184cM98451m = C24184c.m98451m(this.f69809a);
        this.f69813e = c24184cM98451m;
        int iM98467l = c24184cM98451m.m98467l();
        if (iM98467l != 1 && iM98467l != 2) {
            this.f69814f = new C19080b(this, null);
        } else {
            m75218z(iM98467l);
        }
    }

    /* renamed from: A */
    public final boolean m75201A(ContactPersonInfo personInfo, String kw2) {
        if (m75214v(personInfo.getName(), kw2) || m75214v(personInfo.getFullpinyin(), kw2) || m75214v(personInfo.getSimplepinyin(), kw2)) {
            return true;
        }
        if (kw2.length() > 3) {
            if (m75214v(personInfo.getPhone(), kw2) || m75214v(personInfo.getEmail(), kw2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: L */
    public final boolean m75212L(List<ContactPersonInfo> list0, ContactPersonInfo personInfo) {
        int iIndexOf = list0.indexOf(personInfo);
        if (iIndexOf > -1) {
            ContactPersonInfo contactPersonInfo = list0.get(iIndexOf);
            if (!TextUtils.isEmpty(contactPersonInfo.getPuid())) {
                return true;
            }
            list0.remove(iIndexOf);
            personInfo.setLastReadTime(contactPersonInfo.getLastReadTime());
            personInfo.setType(contactPersonInfo.getType());
            list0.add(iIndexOf, personInfo);
            return true;
        }
        return false;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        return m75215w(position, convertView, parent);
    }

    /* renamed from: v */
    public final boolean m75214v(String value, String kw2) {
        if (TextUtils.isEmpty(value) || !value.replaceAll(" ", "").contains(kw2)) {
            return false;
        }
        return true;
    }
}
