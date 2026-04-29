package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.FriendGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.widget.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24542n {

    /* renamed from: a */
    public List<FriendGroup> f93408a;

    /* renamed from: b */
    public String f93409b;

    /* renamed from: c */
    public d f93410c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.n$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f93411a;

        public a(final PopupWindow val$pop) {
            this.f93411a = val$pop;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C24542n.this.f93410c != null) {
                C24542n.this.f93410c.m100363a();
            }
            this.f93411a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.n$b */
    public class b implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f93413a;

        public b(final PopupWindow val$pop) {
            this.f93413a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C24542n.this.f93410c != null) {
                C24542n.this.f93410c.m100364b((FriendGroup) C24542n.this.f93408a.get(position));
                this.f93413a.dismiss();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.n$c */
    public class c extends BaseAdapter {
        public c() {
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return null;
        }

        public /* synthetic */ c(C24542n c24542n, a aVar) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C24542n.this.f93408a.size();
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(C24133R.layout.note_list_popupwindow_item, (ViewGroup) null);
            }
            TextView textView = (TextView) convertView.findViewById(C24133R.id.tv_item);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            FriendGroup friendGroup = (FriendGroup) C24542n.this.f93408a.get(position);
            if (TextUtils.isEmpty(friendGroup.getId())) {
                textView.setText("全部");
            } else {
                textView.setText(friendGroup.getName());
            }
            if (friendGroup.getId().equals(C24542n.this.f93409b)) {
                textView.setTextColor(-16737793);
                return convertView;
            }
            textView.setTextColor(-13421773);
            return convertView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.n$d */
    public interface d {
        /* renamed from: a */
        void m100363a();

        /* renamed from: b */
        void m100364b(FriendGroup friendGroup);
    }

    /* renamed from: d */
    public PopupWindow m100361d(Context context, List<FriendGroup> friendGroupList, String selectId) {
        this.f93409b = selectId;
        if (selectId == null) {
            this.f93409b = "";
        }
        this.f93408a = friendGroupList;
        View viewInflate = LayoutInflater.from(context).inflate(C24133R.layout.popupwindow_list, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 150.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C24133R.id.listView);
        View viewInflate2 = LayoutInflater.from(context).inflate(C24133R.layout.popupwindow_friend_group_footer, (ViewGroup) null);
        listView.addFooterView(viewInflate2);
        ((Button) C6783l.m24761k(viewInflate2, C24133R.id.btn_edit_friend_group)).setOnClickListener(new a(popupWindow));
        listView.setAdapter((ListAdapter) new c(this, null));
        listView.setOnItemClickListener(new b(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }

    /* renamed from: e */
    public void m100362e(d listener) {
        this.f93410c = listener;
    }
}
