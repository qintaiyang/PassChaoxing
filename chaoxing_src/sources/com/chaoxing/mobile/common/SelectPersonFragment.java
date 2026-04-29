package com.chaoxing.mobile.common;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.p217ui.MyChatGroupsActivity;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.notify.p239ui.SelGroupReceiverActivity;
import com.chaoxing.mobile.notify.p239ui.SelMyCoursesActivity;
import com.chaoxing.mobile.util.C22799v0;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p790ns.C38006a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SelectPersonFragment extends DefaultListFragment implements AdapterView.OnItemClickListener {

    /* renamed from: D */
    public static final String f36768D = "SelectPersonFragment";

    /* renamed from: E */
    public static final String f36769E = "_data_holder_id_sel_person";

    /* renamed from: F */
    public static final int f36770F = 1;

    /* renamed from: G */
    public static final int f36771G = 2;

    /* renamed from: H */
    public static final int f36772H = 3;

    /* renamed from: I */
    public static final int f36773I = 6;

    /* renamed from: J */
    public static final int f36774J = 7;

    /* renamed from: K */
    public static String f36775K = "selectmaxCount";

    /* renamed from: L */
    public static String f36776L = "selectmaxCountTips";

    /* renamed from: M */
    public static final String f36777M = "contrast";

    /* renamed from: N */
    public static final int f36778N = 65299;

    /* renamed from: A */
    public String f36779A;

    /* renamed from: B */
    public int f36780B;

    /* renamed from: C */
    public String f36781C;

    /* renamed from: o */
    public JSONObject f36782o;

    /* renamed from: r */
    public String f36785r;

    /* renamed from: s */
    public int f36786s;

    /* renamed from: z */
    public String f36793z;

    /* renamed from: p */
    public List<Integer> f36783p = new ArrayList();

    /* renamed from: q */
    public SelPersonInfo f36784q = new SelPersonInfo();

    /* renamed from: t */
    public int f36787t = 1;

    /* renamed from: u */
    public int f36788u = 1;

    /* renamed from: v */
    public int f36789v = 1;

    /* renamed from: w */
    public int f36790w = 1;

    /* renamed from: x */
    public int f36791x = 1;

    /* renamed from: y */
    public int f36792y = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.common.SelectPersonFragment$a */
    public class ViewOnClickListenerC10876a implements View.OnClickListener {
        public ViewOnClickListenerC10876a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C22799v0.m91519a(SelectPersonFragment.this.f36745n, String.format(LessonOnlineManager.f37157o2, LessonOnlineManager.m41732W3(SelectPersonFragment.this.getActivity()).m41976T4()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.SelectPersonFragment$b */
    public class C10877b extends BaseAdapter {
        public C10877b() {
        }

        public /* synthetic */ C10877b(SelectPersonFragment selectPersonFragment, ViewOnClickListenerC10876a viewOnClickListenerC10876a) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return SelectPersonFragment.this.f36783p.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return SelectPersonFragment.this.f36783p.get(position);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return ((Integer) SelectPersonFragment.this.f36783p.get(position)).intValue();
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(SelectPersonFragment.this.getContext()).inflate(C8207R.layout.sel_receiver_item, (ViewGroup) null);
                convertView.findViewById(C8207R.id.iv_icon).setVisibility(8);
            }
            ((TextView) convertView.findViewById(C8207R.id.tvName)).setText(((Integer) SelectPersonFragment.this.f36783p.get(position)).intValue());
            return convertView;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: y9 */
    public static void m41472y9(Activity ac2, JSONObject jsonObject) {
        DataHolder dataHolderM31235r = DataHolder.m31235r((LifecycleOwner) ac2, JSONObject.class);
        Bundle bundle = new Bundle();
        dataHolderM31235r.m31239k(jsonObject).m31238j(true);
        bundle.putString(f36769E, dataHolderM31235r.m31237g());
        C8107h.m31048c(ac2, SelectPersonFragment.class, bundle, 65299);
    }

    /* renamed from: q9 */
    private void m41467q9() {
        Intent intent = new Intent(this.f36745n, (Class<?>) MyChatGroupsActivity.class);
        intent.putExtra("choiceModel", true);
        if (this.f36791x == 1) {
            intent.putExtra("onlyChoicePerson", false);
        } else {
            intent.putExtra("onlyChoicePerson", true);
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        if (!this.f36784q.list_chat_group.isEmpty()) {
            for (int i11 = 0; i11 < this.f36784q.list_chat_group.size(); i11++) {
                ConversationInfo conversationInfo = new ConversationInfo();
                conversationInfo.setId(this.f36784q.list_chat_group.get(i11).getGroupId());
                conversationInfo.setTitle(this.f36784q.list_chat_group.get(i11).getGroupName());
                arrayList.add(conversationInfo);
            }
        }
        intent.putParcelableArrayListExtra("selectedItems", arrayList);
        intent.putParcelableArrayListExtra("selectedPersonItems", this.f36784q.getPersonList(0));
        intent.putExtra(C10883e.f36843a, C10883e.f36822F);
        intent.putExtra(f36775K, this.f36792y);
        intent.putExtra(f36776L, this.f36793z);
        intent.putExtra("contrastFrom", this.f36779A);
        intent.putExtra("maxPerson", this.f36780B);
        startActivityForResult(intent, 7);
    }

    /* renamed from: r9 */
    private void m41468r9() {
        Intent intent = new Intent(this.f36745n, (Class<?>) SelGroupReceiverActivity.class);
        if (this.f36790w == 1) {
            intent.putExtra("choiceModel", true);
        } else {
            intent.putExtra("choiceModel", false);
            intent.putExtra(C10883e.f36845b, C10883e.f36872o0);
        }
        intent.putParcelableArrayListExtra("selectedGroupItems", this.f36784q.list_group);
        intent.putParcelableArrayListExtra("selectedItems", this.f36784q.getPersonList(0));
        intent.putExtra(C10883e.f36843a, C10883e.f36822F);
        intent.putExtra(f36775K, this.f36792y);
        intent.putExtra(f36776L, this.f36793z);
        intent.putExtra("contrastFrom", this.f36779A);
        intent.putExtra("maxPerson", this.f36780B);
        startActivityForResult(intent, 1);
    }

    /* renamed from: t9 */
    private void m41469t9() {
        Intent intent = new Intent(this.f36745n, (Class<?>) SelMyCoursesActivity.class);
        intent.putExtra("showCheckAll", 1);
        intent.putExtra("selectedClazzItems", this.f36784q.list_clazz);
        intent.putParcelableArrayListExtra("selectedItems", this.f36784q.getPersonList(0));
        intent.putExtra(f36775K, this.f36792y);
        intent.putExtra(f36776L, this.f36793z);
        if (this.f36789v == 1) {
            intent.putExtra("choiceModel", true);
        } else {
            intent.putExtra("choiceModel", false);
        }
        intent.putExtra("contrastFrom", this.f36779A);
        intent.putExtra("maxPerson", this.f36780B);
        startActivityForResult(intent, 3);
    }

    /* renamed from: u9 */
    private void m41470u9() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        C38006a.m156581c(this.f36784q.getPersonList(0));
        bundle.putParcelableArrayList("selectedDeptItems", this.f36784q.list_dept);
        if (this.f36788u == 1) {
            bundle.putBoolean("onlyChoicePerson", false);
        } else {
            bundle.putBoolean("onlyChoicePerson", true);
        }
        bundle.putInt("fromNotice", 1);
        bundle.putInt("functionalDept", 1);
        bundle.putInt("fromType", 0);
        bundle.putInt(f36775K, this.f36792y);
        bundle.putString(f36776L, this.f36793z);
        bundle.putString("contrastFrom", this.f36779A);
        bundle.putInt("maxPerson", this.f36780B);
        C8107h.m31050e(this, AllContactNewFragment.class, bundle, 2);
    }

    /* renamed from: v9 */
    private void m41471v9() {
        int iOptInt;
        int iOptInt2;
        int iOptInt3;
        int iOptInt4;
        JSONObject jSONObject = this.f36782o;
        if (jSONObject == null) {
            return;
        }
        this.f36786s = jSONObject.optInt("multiple", 1);
        this.f36785r = this.f36782o.optString("title", "");
        this.f36792y = this.f36782o.optInt("maxCountWithoutPerson", -1);
        this.f36793z = this.f36782o.optString("maxCountWithoutPersonTips", "");
        JSONObject jSONObjectOptJSONObject = this.f36782o.optJSONObject("showItem");
        if (jSONObjectOptJSONObject != null) {
            iOptInt2 = jSONObjectOptJSONObject.optInt("showContact", 1);
            iOptInt3 = jSONObjectOptJSONObject.optInt("showCourse", 1);
            iOptInt4 = jSONObjectOptJSONObject.optInt("showGroup", 1);
            iOptInt = jSONObjectOptJSONObject.optInt("showChatGroup", 1);
        } else {
            iOptInt = 1;
            iOptInt2 = 1;
            iOptInt3 = 1;
            iOptInt4 = 1;
        }
        if (iOptInt2 == 1) {
            this.f36783p.add(Integer.valueOf(C8207R.string.pcenter_message_root_contacts));
        }
        if (iOptInt3 == 1) {
            this.f36783p.add(Integer.valueOf(C8207R.string.pcenter_contents_myCourse));
        }
        if (iOptInt4 == 1) {
            this.f36783p.add(Integer.valueOf(C8207R.string.pcenter_contents_myGroup));
        }
        if (iOptInt == 1) {
            this.f36783p.add(Integer.valueOf(C8207R.string.pcenter_contents_myChat));
        }
        m41477x9();
        m41476w9();
        this.f36779A = this.f36782o.optString("from", "");
        this.f36780B = this.f36782o.optInt("maxPerson", 0);
        this.f36781C = this.f36782o.optString("channel", "");
    }

    /* renamed from: o9 */
    public final void m41473o9(List<Clazz> selectedItem) {
        SelPersonInfo selPersonInfo;
        if (selectedItem == null || (selPersonInfo = this.f36784q) == null || selPersonInfo.list_clazz == null) {
            return;
        }
        ArrayList<Clazz> arrayList = new ArrayList(this.f36784q.list_clazz);
        this.f36784q.list_clazz.clear();
        this.f36784q.list_clazz.addAll(selectedItem);
        for (Clazz clazz : selectedItem) {
            if (clazz != null) {
                for (Clazz clazz2 : arrayList) {
                    if (clazz2 != null && C26117w.m106852d(clazz2.getId(), clazz.getId())) {
                        this.f36784q.list_clazz.remove(clazz);
                    }
                }
            }
        }
        C6335d.m22919d().m23008u().mo22909i(f36768D, "addClazzToResult..." + this.f36784q.list_clazz.size());
    }

    /* renamed from: p9 */
    public final void m41474p9(List<ContactsDepartmentInfo> selectedItem) {
        SelPersonInfo selPersonInfo;
        if (selectedItem == null || (selPersonInfo = this.f36784q) == null || selPersonInfo.list_dept == null) {
            return;
        }
        ArrayList<ContactsDepartmentInfo> arrayList = new ArrayList(this.f36784q.list_dept);
        this.f36784q.list_dept.clear();
        this.f36784q.list_dept.addAll(selectedItem);
        for (ContactsDepartmentInfo contactsDepartmentInfo : selectedItem) {
            if (contactsDepartmentInfo != null) {
                for (ContactsDepartmentInfo contactsDepartmentInfo2 : arrayList) {
                    if (contactsDepartmentInfo2 != null && C26117w.m106852d(contactsDepartmentInfo2.getId(), contactsDepartmentInfo.getId())) {
                        this.f36784q.list_dept.remove(contactsDepartmentInfo);
                    }
                }
            }
        }
        C6335d.m22919d().m23008u().mo22909i(f36768D, "addDeptToResult..." + this.f36784q.list_dept.size());
    }

    /* renamed from: s9 */
    public final void m41475s9(List<Group> selectedItem) {
        SelPersonInfo selPersonInfo;
        if (selectedItem == null || (selPersonInfo = this.f36784q) == null || selPersonInfo.list_group == null) {
            return;
        }
        ArrayList<Group> arrayList = new ArrayList(this.f36784q.list_group);
        this.f36784q.list_group.clear();
        this.f36784q.list_group.addAll(selectedItem);
        for (Group group : selectedItem) {
            if (group != null) {
                for (Group group2 : arrayList) {
                    if (group2 != null && C26117w.m106852d(group2.getId(), group.getId())) {
                        this.f36784q.list_group.remove(group);
                    }
                }
            }
        }
        C6335d.m22919d().m23008u().mo22909i(f36768D, "addGroupToResult..." + this.f36784q.list_group.size());
    }

    /* renamed from: w9 */
    public final void m41476w9() {
        JSONObject jSONObjectOptJSONObject = this.f36782o.optJSONObject("currentSelected");
        if (jSONObjectOptJSONObject != null) {
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("selectedChatGroup");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    try {
                        JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i11);
                        AttChatGroup attChatGroup = new AttChatGroup();
                        attChatGroup.setGroupName(jSONObject.optString("name"));
                        attChatGroup.setGroupId(jSONObject.optString("id"));
                        arrayList.add(attChatGroup);
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
            }
            this.f36784q.list_chat_group.addAll(arrayList);
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("selectedClazz");
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray2 != null) {
                for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                    try {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i12);
                        Clazz clazz = new Clazz();
                        clazz.setId(jSONObject2.optString("id"));
                        clazz.name = jSONObject2.optString("name");
                        arrayList2.add(clazz);
                    } catch (JSONException e12) {
                        e12.printStackTrace();
                    }
                }
            }
            this.f36784q.list_clazz.addAll(arrayList2);
            JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("selectedDept");
            ArrayList arrayList3 = new ArrayList();
            if (jSONArrayOptJSONArray3 != null) {
                for (int i13 = 0; i13 < jSONArrayOptJSONArray3.length(); i13++) {
                    try {
                        JSONObject jSONObject3 = jSONArrayOptJSONArray3.getJSONObject(i13);
                        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
                        contactsDepartmentInfo.setId(jSONObject3.optString("id"));
                        contactsDepartmentInfo.setName(jSONObject3.optString("name"));
                        contactsDepartmentInfo.setCustom(jSONObject3.optInt("custom"));
                        arrayList3.add(contactsDepartmentInfo);
                    } catch (JSONException e13) {
                        e13.printStackTrace();
                    }
                }
            }
            this.f36784q.list_dept.addAll(arrayList3);
            JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject.optJSONArray("selectedGroup");
            ArrayList arrayList4 = new ArrayList();
            if (jSONArrayOptJSONArray4 != null) {
                for (int i14 = 0; i14 < jSONArrayOptJSONArray4.length(); i14++) {
                    try {
                        JSONObject jSONObject4 = jSONArrayOptJSONArray4.getJSONObject(i14);
                        Group group = new Group();
                        group.setId(jSONObject4.optString("id"));
                        group.setName(jSONObject4.optString("name"));
                        group.setBbsid(jSONObject4.optString("bbsid"));
                        arrayList4.add(group);
                    } catch (JSONException e14) {
                        e14.printStackTrace();
                    }
                }
            }
            this.f36784q.list_group.addAll(arrayList4);
            JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject.optJSONArray("selectedPerson");
            ArrayList arrayList5 = new ArrayList();
            if (jSONArrayOptJSONArray5 != null) {
                for (int i15 = 0; i15 < jSONArrayOptJSONArray5.length(); i15++) {
                    try {
                        JSONObject jSONObject5 = jSONArrayOptJSONArray5.getJSONObject(i15);
                        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                        contactPersonInfo.setName(jSONObject5.optString("name"));
                        contactPersonInfo.setPic(jSONObject5.optString("pic"));
                        contactPersonInfo.setPuid(jSONObject5.optString("puid"));
                        arrayList5.add(contactPersonInfo);
                    } catch (JSONException e15) {
                        e15.printStackTrace();
                    }
                }
            }
            this.f36784q.addPersonList(arrayList5);
        }
    }

    /* renamed from: x9 */
    public final void m41477x9() {
        JSONObject jSONObjectOptJSONObject = this.f36782o.optJSONObject("canChooseItem");
        if (jSONObjectOptJSONObject != null) {
            this.f36787t = jSONObjectOptJSONObject.optInt("choosePerson", 1);
            this.f36788u = jSONObjectOptJSONObject.optInt("chooseDept", 1);
            this.f36789v = jSONObjectOptJSONObject.optInt("chooseClazz", 1);
            this.f36790w = jSONObjectOptJSONObject.optInt("chooseGroup", 1);
            this.f36791x = jSONObjectOptJSONObject.optInt("chooseChatGroup", 1);
        }
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (!TextUtils.isEmpty(this.f36785r)) {
            this.f36736e.f36798c.setText(this.f36785r + "");
        } else {
            this.f36736e.f36798c.setText(getString(C8207R.string.pcenter_contents_selBasice));
        }
        if (this.f36779A.equals("contrast")) {
            ViewGroup.LayoutParams layoutParams = this.f36736e.f36802g.getLayoutParams();
            layoutParams.width = (int) C6514d.m23592a(this.f36745n, 75.0f);
            layoutParams.height = -2;
            this.f36736e.f36802g.setLayoutParams(layoutParams);
            this.f36736e.f36802g.setText(getString(C8207R.string.pcenter_contents_historyhint));
            this.f36736e.f36802g.setVisibility(0);
        } else {
            this.f36736e.f36802g.setVisibility(8);
        }
        this.f36738g.setVisibility(8);
        this.f36737f.setAdapter((BaseAdapter) new C10877b(this, null));
        this.f36737f.setOnItemClickListener(this);
        this.f36736e.f36802g.setOnClickListener(new ViewOnClickListenerC10876a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        int size;
        int size2;
        int size3;
        super.onActivityResult(requestCode, resultCode, data);
        int size4 = 0;
        if (requestCode == 2 && data != null && resultCode == -1) {
            ArrayList<ContactPersonInfo> parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra == null) {
                parcelableArrayListExtra = C38006a.m156580b(true);
            }
            ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedDeptItems");
            if (parcelableArrayListExtra != null || parcelableArrayListExtra2 != null) {
                if (parcelableArrayListExtra != null) {
                    this.f36784q.setPersonList(parcelableArrayListExtra, 0);
                    size4 = parcelableArrayListExtra.size();
                }
                if (parcelableArrayListExtra2 != null) {
                    m41474p9(parcelableArrayListExtra2);
                    size4 += parcelableArrayListExtra2.size();
                }
            } else {
                return;
            }
        } else if (requestCode == 1 && data != null && resultCode == -1) {
            ArrayList<ContactPersonInfo> parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra3 == null) {
                parcelableArrayListExtra3 = C38006a.m156580b(true);
            }
            ArrayList parcelableArrayListExtra4 = data.getParcelableArrayListExtra("selectedGroupItems");
            if (parcelableArrayListExtra4 != null) {
                m41475s9(parcelableArrayListExtra4);
                size2 = parcelableArrayListExtra4.size();
            } else {
                size2 = 0;
            }
            if (parcelableArrayListExtra3 != null) {
                this.f36784q.setPersonList(parcelableArrayListExtra3, 0);
                size3 = parcelableArrayListExtra3.size();
                size2 += size3;
            }
            size4 = size2;
        } else if (requestCode == 3 && data != null) {
            ArrayList parcelableArrayListExtra5 = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra6 = data.getParcelableArrayListExtra("selectedClazzItems");
            if (parcelableArrayListExtra6 != null) {
                m41473o9(parcelableArrayListExtra6);
                size2 = parcelableArrayListExtra6.size();
            } else {
                size2 = 0;
            }
            if (parcelableArrayListExtra5 != null) {
                this.f36784q.setPersonList(parcelableArrayListExtra5, 0);
                size3 = parcelableArrayListExtra5.size();
                size2 += size3;
            }
            size4 = size2;
        } else if (requestCode == 6 && data != null && resultCode == -1) {
            ArrayList parcelableArrayListExtra7 = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra8 = data.getParcelableArrayListExtra("selectedDeptItems");
            ArrayList parcelableArrayListExtra9 = data.getParcelableArrayListExtra("selectedGroupItems");
            if (parcelableArrayListExtra7 != null || parcelableArrayListExtra9 != null) {
                if (parcelableArrayListExtra7 != null) {
                    this.f36784q.setPersonList(parcelableArrayListExtra7, 0);
                    size = parcelableArrayListExtra7.size();
                } else {
                    size = 0;
                }
                if (parcelableArrayListExtra8 != null) {
                    this.f36784q.setDepartmentInfoList(parcelableArrayListExtra8, false);
                    size += parcelableArrayListExtra8.size();
                }
                if (parcelableArrayListExtra9 != null) {
                    this.f36784q.list_group.clear();
                    this.f36784q.list_group.addAll(parcelableArrayListExtra9);
                    size += parcelableArrayListExtra9.size();
                }
                size4 = size;
            } else {
                return;
            }
        } else if (requestCode == 7 && resultCode == -1 && data != null) {
            ArrayList parcelableArrayListExtra10 = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra11 = data.getParcelableArrayListExtra("selectedPersonItems");
            if (parcelableArrayListExtra11 != null && parcelableArrayListExtra11.size() > 0) {
                this.f36784q.setPersonList(parcelableArrayListExtra11, 0);
                size4 = parcelableArrayListExtra11.size();
            }
            if (parcelableArrayListExtra10 != null && parcelableArrayListExtra10.size() > 0) {
                size4 = parcelableArrayListExtra10.size();
                Iterator it = parcelableArrayListExtra10.iterator();
                while (it.hasNext()) {
                    ConversationInfo conversationInfo = (ConversationInfo) it.next();
                    AttChatGroup attChatGroup = new AttChatGroup();
                    if (conversationInfo.getId() != null && conversationInfo.getId().length() != 0) {
                        attChatGroup.setGroupId(conversationInfo.getId());
                    }
                    if (conversationInfo.getTitle() != null && conversationInfo.getTitle().length() != 0) {
                        attChatGroup.setGroupName(conversationInfo.getTitle());
                    }
                    if (conversationInfo.getListPic() != null && !conversationInfo.getListPic().isEmpty()) {
                        attChatGroup.setListPic(new ArrayList<>(conversationInfo.getListPic()));
                    }
                    this.f36784q.addItem(attChatGroup);
                }
            }
        }
        if (size4 != 0) {
            DataHolder dataHolderM31238j = DataHolder.m31235r(this.f36745n, SelPersonInfo.class).m31239k(this.f36784q).m31238j(true);
            Intent intent = new Intent();
            intent.putExtra(f36769E, dataHolderM31238j.m31237g());
            this.f36745n.setResult(-1, intent);
            this.f36745n.finish();
        }
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        String string = getArguments().getString(f36769E);
        if (C26117w.m106867s(string)) {
            getActivity().finish();
            return;
        }
        DataHolder dataHolderM31229e = DataHolder.m31229e(string, JSONObject.class);
        if (dataHolderM31229e != null) {
            this.f36782o = (JSONObject) dataHolderM31229e.m31236f();
        }
        m41471v9();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (id2 == C8207R.string.pcenter_message_root_contacts) {
            m41470u9();
        } else if (id2 == C8207R.string.pcenter_contents_myCourse) {
            m41469t9();
        } else if (id2 == C8207R.string.pcenter_contents_myGroup) {
            m41468r9();
        } else if (id2 == C8207R.string.pcenter_contents_myChat) {
            m41467q9();
        }
        NBSActionInstrumentation.onItemClickExit();
    }
}
