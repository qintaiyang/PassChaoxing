package com.chaoxing.bookshelf.imports;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.bookshelf.wifi.WifiSendActivity;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.bookshelf.imports.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6643a extends PopupWindow {

    /* renamed from: a */
    public Context f20608a;

    /* renamed from: b */
    public ListView f20609b;

    /* renamed from: c */
    public List<Map<String, String>> f20610c;

    /* renamed from: d */
    public String[] f20611d;

    /* renamed from: e */
    public b f20612e;

    /* renamed from: f */
    public AdapterView.OnItemClickListener f20613f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.imports.a$a */
    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (position == 0) {
                C6643a.this.f20608a.startActivity(new Intent(C6643a.this.f20608a, (Class<?>) WifiSendActivity.class));
            } else if (position == 1) {
                C6643a.this.f20608a.startActivity(new Intent(C6643a.this.f20608a, (Class<?>) ImportLocalBooksActivity.class));
            } else if (position == 2) {
                C6643a.this.f20608a.startActivity(new Intent("com.fanzhou.cloud.CloudDisk"));
            }
            C6643a.this.dismiss();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.a$b */
    public class b extends BaseAdapter {

        /* renamed from: a */
        public LayoutInflater f20615a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.bookshelf.imports.a$b$a */
        public class a {

            /* renamed from: a */
            public TextView f20617a;

            /* renamed from: b */
            public ImageView f20618b;

            public a() {
            }
        }

        @Override // android.widget.Adapter
        public long getItemId(int arg0) {
            return arg0;
        }

        public b() {
            this.f20615a = (LayoutInflater) C6643a.this.f20608a.getSystemService("layout_inflater");
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C6643a.this.f20611d.length;
        }

        @Override // android.widget.Adapter
        public Object getItem(int arg0) {
            return C6643a.this.f20611d[arg0];
        }

        @Override // android.widget.Adapter
        public View getView(int arg0, View arg1, ViewGroup arg2) {
            if (arg1 == null) {
                arg1 = this.f20615a.inflate(C25727R.layout.add_book_menu_item, (ViewGroup) null);
                a aVar = new a();
                aVar.f20618b = (ImageView) arg1.findViewById(C25727R.id.opicon);
                TextView textView = (TextView) arg1.findViewById(C25727R.id.text);
                aVar.f20617a = textView;
                if (arg0 == 0) {
                    aVar.f20618b.setImageResource(C25727R.drawable.shelf_wifi);
                    aVar.f20617a.setText(C6643a.this.f20611d[arg0]);
                } else if (arg0 == 1) {
                    aVar.f20618b.setImageResource(C25727R.drawable.add_book_online);
                    aVar.f20617a.setText(C6643a.this.f20611d[arg0]);
                } else if (arg0 == 2) {
                    aVar.f20618b.setImageResource(C25727R.drawable.shelf_local_import);
                    aVar.f20617a.setText(C6643a.this.f20611d[arg0]);
                } else if (arg0 == 3) {
                    textView.setText(C6643a.this.f20611d[arg0]);
                }
                arg1.setTag(aVar);
            }
            return arg1;
        }
    }

    public C6643a(Context context) {
        super(context);
        this.f20611d = new String[]{"wifi传书", "本地导入"};
        this.f20613f = new a();
        this.f20608a = context;
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(C25727R.layout.add_book_menu, (ViewGroup) null);
        setContentView(viewGroup);
        setWidth(-1);
        setHeight(-2);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        setOutsideTouchable(true);
        setAnimationStyle(C25727R.style.popupwindow_bottom_anmation);
        this.f20609b = (ListView) viewGroup.findViewById(C25727R.id.lvMenu);
        b bVar = new b();
        this.f20612e = bVar;
        this.f20609b.setAdapter((ListAdapter) bVar);
        this.f20609b.setOnItemClickListener(this.f20613f);
    }
}
