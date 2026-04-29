package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15846b extends BaseAdapter {

    /* renamed from: a */
    public Context f55738a;

    /* renamed from: b */
    public List<Group> f55739b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.b$a */
    public class a {

        /* renamed from: a */
        public GroupAvatar f55740a;

        /* renamed from: b */
        public TextView f55741b;

        /* renamed from: c */
        public TextView f55742c;

        /* renamed from: d */
        public TextView f55743d;

        public a(View convertView) {
            this.f55740a = (GroupAvatar) convertView.findViewById(C8207R.id.ivAvatar);
            this.f55741b = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f55742c = (TextView) convertView.findViewById(C8207R.id.tv_content);
            this.f55743d = (TextView) convertView.findViewById(C8207R.id.tv_topic_count);
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f55739b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f55739b.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        a aVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f55738a).inflate(C8207R.layout.item_added_group, (ViewGroup) null);
            aVar = new a(convertView);
            convertView.setTag(aVar);
        } else {
            aVar = (a) convertView.getTag();
        }
        aVar.f55742c.setVisibility(0);
        Group group = (Group) getItem(position);
        if (group.getLogo_img() != null) {
            aVar.f55740a.setImage(group.getLogo_img().getLitimg());
        } else {
            aVar.f55740a.setImage(group.getPhotoList());
        }
        aVar.f55741b.setText(group.getName());
        if (group.isShowMemberCount()) {
            aVar.f55742c.setText("共享给" + group.getS_memCount2() + "人");
        }
        if (group.isShowTopicCount()) {
            aVar.f55743d.setText(group.getS_topicCount2() + "");
        }
        return convertView;
    }

    public C15846b(Context mContext, List<Group> list) {
        this.f55738a = mContext;
        this.f55739b = list;
    }
}
