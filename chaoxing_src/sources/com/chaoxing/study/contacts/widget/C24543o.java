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
/* renamed from: com.chaoxing.study.contacts.widget.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24543o {

    /* renamed from: a */
    public c f93416a;

    /* renamed from: b */
    public Context f93417b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.o$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ String[] f93418a;

        /* renamed from: b */
        public final /* synthetic */ PopupWindow f93419b;

        public a(final String[] val$items, final PopupWindow val$pop) {
            this.f93418a = val$items;
            this.f93419b = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C24543o.this.f93416a != null) {
                String str = this.f93418a[position];
                if (str.equals(C24543o.this.f93417b.getString(C24133R.string.myfriend_createGroup))) {
                    C24543o.this.f93416a.mo99547a();
                    this.f93419b.dismiss();
                } else if (str.equals(C24543o.this.f93417b.getString(C24133R.string.myfriend_addfriend))) {
                    C24543o.this.f93416a.mo99550d();
                    this.f93419b.dismiss();
                } else if (str.equals(C24543o.this.f93417b.getString(C25727R.string.common_batch_edit))) {
                    C24543o.this.f93416a.mo99551e();
                    this.f93419b.dismiss();
                } else if (str.equals(C24543o.this.f93417b.getString(C25727R.string.sort))) {
                    C24543o.this.f93416a.mo99549c();
                    this.f93419b.dismiss();
                } else if (str.equals(C24543o.this.f93417b.getString(C24133R.string.myfriend_addmember))) {
                    C24543o.this.f93416a.mo99548b();
                    this.f93419b.dismiss();
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.o$b */
    public class b extends BaseAdapter {

        /* renamed from: a */
        public String[] f93421a;

        public b(String[] items) {
            this.f93421a = items;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            String[] strArr = this.f93421a;
            if (strArr == null) {
                return 0;
            }
            return strArr.length;
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            String[] strArr = this.f93421a;
            if (strArr == null) {
                return null;
            }
            return strArr[position];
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
            ((TextView) convertView.findViewById(C24133R.id.tv_item)).setText(this.f93421a[position]);
            return convertView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.o$c */
    public interface c {
        /* renamed from: a */
        void mo99547a();

        /* renamed from: b */
        void mo99548b();

        /* renamed from: c */
        void mo99549c();

        /* renamed from: d */
        void mo99550d();

        /* renamed from: e */
        void mo99551e();
    }

    /* renamed from: c */
    public PopupWindow m100367c(Context context, final String[] items) {
        this.f93417b = context;
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.note_popupwindow, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 112.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C24133R.id.listView);
        listView.setAdapter((ListAdapter) new b(items));
        listView.setOnItemClickListener(new a(items, popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }

    /* renamed from: d */
    public void m100368d(c listener) {
        this.f93416a = listener;
    }
}
