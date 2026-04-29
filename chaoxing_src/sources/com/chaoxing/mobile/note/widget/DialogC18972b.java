package com.chaoxing.mobile.note.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.note.CommonLog;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.widget.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC18972b extends Dialog {

    /* renamed from: a */
    public Handler f69409a;

    /* renamed from: b */
    public List<CommonLog> f69410b;

    /* renamed from: c */
    public String f69411c;

    /* renamed from: d */
    public c f69412d;

    /* renamed from: e */
    public Context f69413e;

    /* renamed from: f */
    public GridView f69414f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.b$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC18972b.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.b$b */
    public class b extends BaseAdapter {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.widget.b$b$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ CommonLog f69417a;

            public a(final CommonLog val$commonLog) {
                this.f69417a = val$commonLog;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (DialogC18972b.this.f69412d != null) {
                    DialogC18972b.this.f69412d.mo74040a(this.f69417a);
                    DialogC18972b.this.dismiss();
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public b() {
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        public /* synthetic */ b(DialogC18972b dialogC18972b, a aVar) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return DialogC18972b.this.f69410b.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return DialogC18972b.this.f69410b.get(position);
        }

        @Override // android.widget.Adapter
        public View getView(final int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.popupwindow_item_dynamic, (ViewGroup) null);
            }
            TextView textView = (TextView) convertView.findViewById(C8207R.id.tv_item);
            View viewFindViewById = convertView.findViewById(C8207R.id.ll_container);
            textView.setTextColor(C16970h.m65782d(DialogC18972b.this.f69413e, C8207R.color.CommentTextColor));
            CommonLog commonLog = (CommonLog) DialogC18972b.this.f69410b.get(position);
            textView.setText(commonLog.getName());
            viewFindViewById.setBackgroundResource(C8207R.drawable.dynamic_title_item_gray_bg);
            viewFindViewById.setOnClickListener(new a(commonLog));
            if (TextUtils.equals(commonLog.getMark(), DialogC18972b.this.f69411c)) {
                textView.setTextColor(DialogC18972b.this.f69413e.getResources().getColor(C8207R.color.blue_0099ff));
                return convertView;
            }
            textView.setTextColor(DialogC18972b.this.f69413e.getResources().getColor(C8207R.color.color_333333));
            return convertView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.b$c */
    public interface c {
        /* renamed from: a */
        void mo74040a(CommonLog commonLog);
    }

    public DialogC18972b(Context context) {
        super(context);
        this.f69410b = new ArrayList();
        this.f69413e = context;
    }

    /* renamed from: e */
    public void m74654e() {
        this.f69414f.setBackgroundResource(C16970h.m65785g(this.f69413e, C8207R.color.background));
    }

    /* renamed from: f */
    public String m74655f() {
        return this.f69411c;
    }

    /* renamed from: g */
    public void m74656g(List<CommonLog> listGroup) {
        this.f69410b.clear();
        this.f69410b.addAll(listGroup);
    }

    /* renamed from: h */
    public void m74657h(c listener) {
        this.f69412d = listener;
    }

    /* renamed from: i */
    public void m74658i(String selectId) {
        this.f69411c = selectId;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.dialog_note_group);
        findViewById(C8207R.id.rlcontainer).setOnClickListener(new a());
        GridView gridView = (GridView) findViewById(C8207R.id.gridView);
        this.f69414f = gridView;
        gridView.setAdapter((ListAdapter) new b(this, null));
        m74654e();
    }

    public DialogC18972b(Context context, int themeResId) {
        super(context, themeResId);
        this.f69410b = new ArrayList();
        this.f69413e = context;
    }

    public DialogC18972b(Context context, int themeResId, Handler handler) {
        super(context, themeResId);
        this.f69410b = new ArrayList();
        this.f69409a = handler;
        this.f69413e = context;
    }
}
