package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.study.contacts.C24133R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.widget.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24537i {

    /* renamed from: a */
    public c f93384a;

    /* renamed from: b */
    public boolean f93385b;

    /* renamed from: c */
    public String[] f93386c;

    /* renamed from: d */
    public String[] f93387d;

    /* renamed from: e */
    public String[] f93388e;

    /* renamed from: f */
    public Context f93389f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.i$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f93390a;

        public a(final PopupWindow val$pop) {
            this.f93390a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C24537i.this.f93384a != null) {
                if (position == 0) {
                    C24537i.this.f93384a.m100338a();
                    this.f93390a.dismiss();
                } else if (position == 1) {
                    C24537i.this.f93384a.m100340c();
                    this.f93390a.dismiss();
                } else if (position == 2) {
                    C24537i.this.f93384a.m100339b();
                    this.f93390a.dismiss();
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.i$b */
    public class b extends BaseAdapter {
        public b() {
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return null;
        }

        public /* synthetic */ b(C24537i c24537i, a aVar) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C24537i.this.f93386c.length;
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(C25727R.layout.note_popupwindow_item, (ViewGroup) null);
            }
            ((TextView) convertView.findViewById(C24133R.id.tv_item)).setText(C24537i.this.f93386c[position]);
            return convertView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.i$c */
    public interface c {
        /* renamed from: a */
        void m100338a();

        /* renamed from: b */
        void m100339b();

        /* renamed from: c */
        void m100340c();
    }

    /* renamed from: d */
    public void m100337d(c listener) {
        this.f93384a = listener;
    }

    public C24537i(boolean isRootDept, Context context) {
        this.f93387d = new String[]{"使用排序", "一键群聊", "一键成组"};
        this.f93388e = new String[]{"使用排序"};
        this.f93385b = isRootDept;
        this.f93389f = context;
        this.f93387d = new String[]{context.getString(C24133R.string.pcenter_contents_ApplicationRanks), "一键群聊"};
        String[] strArr = {this.f93389f.getString(C24133R.string.pcenter_contents_ApplicationRanks)};
        this.f93388e = strArr;
        if (isRootDept) {
            this.f93386c = strArr;
        } else {
            this.f93386c = this.f93387d;
        }
    }

    /* renamed from: c */
    public PopupWindow m100336c(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.note_popupwindow, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 112.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C24133R.id.listView);
        listView.setAdapter((ListAdapter) new b(this, null));
        listView.setOnItemClickListener(new a(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }
}
