package com.chaoxing.mobile.settings.blacklist.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.settings.blacklist.view.C21986a;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonGroup;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.widget.PersonItemView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.settings.blacklist.view.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C21986a extends BaseExpandableListAdapter {

    /* renamed from: e */
    public static final String f81219e = "BlacklistManagerAdapter";

    /* renamed from: a */
    public Context f81220a;

    /* renamed from: b */
    public List<ContactPersonGroup> f81221b;

    /* renamed from: c */
    public a f81222c;

    /* renamed from: d */
    public boolean f81223d = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.blacklist.view.a$a */
    public interface a {
        /* renamed from: a */
        void mo87771a(ContactPersonInfo departmentInfo);
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int groupPosition) {
        return groupPosition;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int groupPosition, int childPosition) {
        return true;
    }

    @Override // android.widget.ExpandableListAdapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ContactPersonInfo getChild(int groupPosition, int childPosition) {
        ArrayList<ContactPersonInfo> personList;
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        ContactPersonGroup contactPersonGroup = this.f81221b.get(groupPosition);
        return (contactPersonGroup == null || (personList = contactPersonGroup.getPersonList()) == null || personList.isEmpty()) ? contactPersonInfo : personList.get(childPosition);
    }

    @Override // android.widget.ExpandableListAdapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ContactPersonGroup getGroup(int groupPosition) {
        return this.f81221b.get(groupPosition);
    }

    /* renamed from: d */
    public void m87780d(a itemMenuListener) {
        this.f81222c = itemMenuListener;
    }

    /* renamed from: e */
    public void m87781e(boolean pHasSearch) {
        this.f81223d = pHasSearch;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int groupPosition, int childPosition) {
        return (groupPosition * 1000) + childPosition;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int groupPosition) {
        ArrayList<ContactPersonInfo> personList;
        ContactPersonGroup contactPersonGroup = this.f81221b.get(groupPosition);
        if (contactPersonGroup == null || (personList = contactPersonGroup.getPersonList()) == null) {
            return 0;
        }
        return personList.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.f81221b.size();
    }

    public C21986a(Context mContext, List<ContactPersonGroup> personGroups) {
        this.f81220a = mContext;
        this.f81221b = personGroups;
    }

    /* renamed from: a */
    public static /* synthetic */ void m87777a(C21986a c21986a, ContactPersonInfo contactPersonInfo, View view) {
        c21986a.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        a aVar = c21986a.f81222c;
        if (aVar != null) {
            aVar.mo87771a(contactPersonInfo);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int groupPosition, int childPosition, boolean isLastChild, View convertView, ViewGroup parent) {
        final ContactPersonInfo child = getChild(groupPosition, childPosition);
        if (!(convertView instanceof PersonItemView)) {
            convertView = LayoutInflater.from(this.f81220a).inflate(C24133R.layout.item_person, (ViewGroup) null);
        }
        PersonItemView personItemView = (PersonItemView) convertView;
        personItemView.f93323v.setText(C8207R.string.move_out);
        personItemView.m100297i(false, !this.f81223d);
        personItemView.m100295g(child, 0);
        personItemView.f93306e.setVisibility(8);
        personItemView.f93317p.setVisibility(8);
        personItemView.f93309h.setVisibility(8);
        personItemView.f93314m.setVisibility(8);
        personItemView.setSelect(false);
        personItemView.f93323v.setOnClickListener(new View.OnClickListener() { // from class: gm.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C21986a.m87777a(this.f127955a, child, view);
            }
        });
        return personItemView;
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int groupPosition, boolean isExpanded, View convertView, ViewGroup parent) {
        ContactPersonGroup group = getGroup(groupPosition);
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C24133R.layout.item_person_group, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.itemContainer);
        if (group.getPersonList() != null && group.getPersonList().isEmpty()) {
            viewFindViewById.setVisibility(8);
            return viewInflate;
        }
        if (!TextUtils.isEmpty(group.getHeadPinyin()) && !this.f81223d) {
            viewFindViewById.setVisibility(0);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_label);
            textView.setFocusable(false);
            textView.setFocusableInTouchMode(false);
            textView.setImportantForAccessibility(2);
            textView.setText(group.getHeadPinyin());
            return viewInflate;
        }
        viewFindViewById.setVisibility(8);
        return viewInflate;
    }
}
