package com.chaoxing.mobile.chat.widget;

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
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.widget.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10206d0 {

    /* renamed from: a */
    public c f34473a;

    /* renamed from: b */
    public String[] f34474b = {"课程目录", "作业", "考试", "讨论", "成员", "管理"};

    /* renamed from: c */
    public String[] f34475c = {"课程目录", "作业", "讨论", "资料", "通知", "课程信息"};

    /* renamed from: d */
    public String[] f34476d = {"课程目录", "作业", "考试", "讨论", "答疑", "成员", "课程信息"};

    /* renamed from: e */
    public String[] f34477e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.d0$a */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f34478a;

        /* renamed from: b */
        public final /* synthetic */ PopupWindow f34479b;

        public a(final int val$type, final PopupWindow val$pop) {
            this.f34478a = val$type;
            this.f34479b = val$pop;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C10206d0.this.f34473a != null) {
                int i11 = this.f34478a;
                if (i11 == 1) {
                    if (position == 0) {
                        C10206d0.this.f34473a.mo36721a();
                    } else if (position == 1) {
                        C10206d0.this.f34473a.mo36723c();
                    } else if (position == 2) {
                        C10206d0.this.f34473a.mo36729i();
                    } else if (position == 3) {
                        C10206d0.this.f34473a.mo36728h();
                    } else if (position == 4) {
                        C10206d0.this.f34473a.mo36730j();
                    } else if (position == 5) {
                        C10206d0.this.f34473a.mo36726f();
                    }
                } else if (i11 == 2) {
                    if (position == 0) {
                        C10206d0.this.f34473a.mo36721a();
                    } else if (position == 1) {
                        C10206d0.this.f34473a.mo36723c();
                    } else if (position == 2) {
                        C10206d0.this.f34473a.mo36728h();
                    } else if (position == 3) {
                        C10206d0.this.f34473a.mo36725e();
                    } else if (position == 4) {
                        C10206d0.this.f34473a.mo36727g();
                    } else if (position == 5) {
                        C10206d0.this.f34473a.mo36726f();
                    }
                } else if (i11 == 3) {
                    if (position == 0) {
                        C10206d0.this.f34473a.mo36721a();
                    } else if (position == 1) {
                        C10206d0.this.f34473a.mo36723c();
                    } else if (position == 2) {
                        C10206d0.this.f34473a.mo36729i();
                    } else if (position == 3) {
                        C10206d0.this.f34473a.mo36728h();
                    } else if (position == 4) {
                        C10206d0.this.f34473a.mo36722b();
                    } else if (position == 5) {
                        C10206d0.this.f34473a.mo36730j();
                    } else if (position == 6) {
                        C10206d0.this.f34473a.mo36724d();
                    }
                }
            }
            this.f34479b.dismiss();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.d0$b */
    public class b extends BaseAdapter {
        public b() {
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        public /* synthetic */ b(C10206d0 c10206d0, a aVar) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C10206d0.this.f34477e.length;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(C25727R.layout.note_popupwindow_item, (ViewGroup) null);
            }
            ((TextView) convertView.findViewById(C8207R.id.tv_item)).setText(C10206d0.this.f34477e[position]);
            return convertView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.d0$c */
    public interface c {
        /* renamed from: a */
        void mo36721a();

        /* renamed from: b */
        void mo36722b();

        /* renamed from: c */
        void mo36723c();

        /* renamed from: d */
        void mo36724d();

        /* renamed from: e */
        void mo36725e();

        /* renamed from: f */
        void mo36726f();

        /* renamed from: g */
        void mo36727g();

        /* renamed from: h */
        void mo36728h();

        /* renamed from: i */
        void mo36729i();

        /* renamed from: j */
        void mo36730j();
    }

    /* renamed from: c */
    public PopupWindow m38961c(Context context, final int type) {
        if (type == 3) {
            this.f34477e = this.f34476d;
        } else if (type == 2) {
            this.f34477e = this.f34475c;
        } else {
            this.f34477e = this.f34474b;
        }
        View viewInflate = LayoutInflater.from(context).inflate(C25727R.layout.note_popupwindow, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, (int) C6514d.m23592a(context, 112.0f), -2);
        ListView listView = (ListView) viewInflate.findViewById(C8207R.id.listView);
        listView.setAdapter((ListAdapter) new b(this, null));
        listView.setOnItemClickListener(new a(type, popupWindow));
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(true);
        return popupWindow;
    }

    /* renamed from: d */
    public void m38962d(c listener) {
        this.f34473a = listener;
    }
}
