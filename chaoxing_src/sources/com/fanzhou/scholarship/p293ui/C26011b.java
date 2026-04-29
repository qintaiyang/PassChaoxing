package com.fanzhou.scholarship.p293ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.fanzhou.C25727R;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.scholarship.ui.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26011b extends BaseExpandableListAdapter {

    /* renamed from: a */
    public ArrayList<String> f99754a;

    /* renamed from: b */
    public ArrayList<List<String>> f99755b;

    /* renamed from: c */
    public int f99756c = C25727R.layout.book_detail_collected_group_item;

    /* renamed from: d */
    public int f99757d = C25727R.layout.book_detail_collected_child_item;

    /* renamed from: e */
    public LayoutInflater f99758e;

    /* renamed from: f */
    public LayoutInflater f99759f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.scholarship.ui.b$a */
    public final class a {

        /* renamed from: a */
        public TextView f99760a;

        /* renamed from: b */
        public ImageView f99761b;

        public a() {
        }
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int groupPosition, int childPosition) {
        return childPosition;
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
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int groupPosition, int childPosition) {
        return this.f99755b.get(groupPosition).get(childPosition);
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int groupPosition, int childPosition, boolean isLastChild, View convertView, ViewGroup parent) {
        a aVar;
        if (convertView == null) {
            aVar = new a();
            convertView = this.f99759f.inflate(this.f99757d, (ViewGroup) null);
            aVar.f99760a = (TextView) convertView.findViewById(C25727R.id.tvSchool);
            convertView.setTag(aVar);
        } else {
            aVar = (a) convertView.getTag();
        }
        if (!this.f99755b.isEmpty()) {
            aVar.f99760a.setText(this.f99755b.get(groupPosition).get(childPosition));
        }
        return convertView;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int groupPosition) {
        return this.f99755b.get(groupPosition).size();
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int groupPosition) {
        return this.f99754a.get(groupPosition);
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.f99754a.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int groupPosition, boolean isExpanded, View convertView, ViewGroup parent) {
        View viewInflate;
        a aVar;
        if (convertView == null) {
            aVar = new a();
            viewInflate = this.f99758e.inflate(this.f99756c, (ViewGroup) null);
            aVar.f99760a = (TextView) viewInflate.findViewById(C25727R.id.tvProvince);
            aVar.f99761b = (ImageView) viewInflate.findViewById(C25727R.id.ivIndicator);
            viewInflate.setTag(aVar);
        } else {
            viewInflate = convertView;
            aVar = (a) convertView.getTag();
        }
        if (this.f99754a.size() > 0) {
            aVar.f99760a.setText(this.f99754a.get(groupPosition));
        }
        aVar.f99761b.setBackgroundResource(C25727R.drawable.group_indicator_down);
        if (isExpanded) {
            aVar.f99761b.setBackgroundResource(C25727R.drawable.group_indicator_up);
        }
        return viewInflate;
    }

    public C26011b(Context context, ArrayList<String> groupList, ArrayList<List<String>> childList) {
        this.f99754a = groupList;
        this.f99755b = childList;
        this.f99758e = LayoutInflater.from(context);
        this.f99759f = LayoutInflater.from(context);
    }
}
