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
/* renamed from: com.chaoxing.study.contacts.widget.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24535g {

    /* renamed from: a */
    public d f93363a;

    /* renamed from: b */
    public String[] f93364b = {"新建分组", "添加个人"};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.g$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f93365a;

        public a(final PopupWindow val$pop) {
            this.f93365a = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C24535g.this.f93363a != null) {
                if (position == 0) {
                    C24535g.this.f93363a.m100328d();
                    this.f93365a.dismiss();
                } else if (position == 1) {
                    C24535g.this.f93363a.m100326b();
                    this.f93365a.dismiss();
                } else if (position == 2) {
                    C24535g.this.f93363a.m100327c();
                    this.f93365a.dismiss();
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.g$b */
    public class b implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f93367a;

        /* renamed from: b */
        public final /* synthetic */ PopupWindow f93368b;

        public b(final boolean val$isSelfCreate, final PopupWindow val$pop) {
            this.f93367a = val$isSelfCreate;
            this.f93368b = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C24535g.this.f93363a != null) {
                if (this.f93367a) {
                    if (position == 0) {
                        C24535g.this.f93363a.m100326b();
                        this.f93368b.dismiss();
                    } else if (position == 1) {
                        C24535g.this.f93363a.m100325a();
                        this.f93368b.dismiss();
                    } else if (position == 2) {
                        C24535g.this.f93363a.m100327c();
                        this.f93368b.dismiss();
                    }
                } else if (position == 0) {
                    C24535g.this.f93363a.m100325a();
                    this.f93368b.dismiss();
                } else if (position == 1) {
                    C24535g.this.f93363a.m100327c();
                    this.f93368b.dismiss();
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.g$c */
    public class c extends BaseAdapter {
        public c() {
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return null;
        }

        public /* synthetic */ c(C24535g c24535g, a aVar) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C24535g.this.f93364b.length;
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
            ((TextView) convertView.findViewById(C24133R.id.tv_item)).setText(C24535g.this.f93364b[position]);
            return convertView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.g$d */
    public interface d {
        /* renamed from: a */
        void m100325a();

        /* renamed from: b */
        void m100326b();

        /* renamed from: c */
        void m100327c();

        /* renamed from: d */
        void m100328d();
    }

    /* renamed from: c */
    public PopupWindow m100322c(Context context) {
        this.f93364b = new String[]{context.getString(C24133R.string.pcenter_new_grrop), context.getString(C24133R.string.myfriend_addmember), context.getString(C25727R.string.inviteCode_title)};
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.note_popupwindow, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 112.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C24133R.id.listView);
        listView.setAdapter((ListAdapter) new c(this, null));
        listView.setOnItemClickListener(new a(popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }

    /* renamed from: d */
    public PopupWindow m100323d(Context context, final boolean isSelfCreate) {
        if (isSelfCreate) {
            this.f93364b = new String[]{context.getString(C24133R.string.myfriend_addmember), context.getString(C24133R.string.pcenter_contents_ApplicationRanks), context.getString(C25727R.string.inviteCode_title)};
        } else {
            this.f93364b = new String[]{context.getString(C24133R.string.pcenter_contents_ApplicationRanks), context.getString(C25727R.string.inviteCode_title)};
        }
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.note_popupwindow, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 112.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C24133R.id.listView);
        listView.setAdapter((ListAdapter) new c(this, null));
        listView.setOnItemClickListener(new b(isSelfCreate, popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }

    /* renamed from: e */
    public void m100324e(d listener) {
        this.f93363a = listener;
    }
}
