package com.chaoxing.mobile.conferencesw.barrage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.barrage.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11235a extends PopupWindow {

    /* renamed from: g */
    public static final String f38073g = "LessonBarrageEmojiDialog";

    /* renamed from: a */
    public Context f38074a;

    /* renamed from: b */
    public GridView f38075b;

    /* renamed from: c */
    public c f38076c;

    /* renamed from: d */
    public b f38077d;

    /* renamed from: e */
    public RelativeLayout f38078e;

    /* renamed from: f */
    public View f38079f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.barrage.a$a */
    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            SmileUtils.C10002a item = C11235a.this.f38077d.getItem(position);
            if (C11235a.this.f38076c != null) {
                C11235a.this.f38076c.mo42995a(item);
            }
            C11235a.this.dismiss();
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.barrage.a$b */
    public class b extends BaseAdapter {

        /* renamed from: a */
        public List<SmileUtils.C10002a> f38081a;

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        public b(List<SmileUtils.C10002a> listPanelSmile) {
            this.f38081a = listPanelSmile;
        }

        @Override // android.widget.Adapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SmileUtils.C10002a getItem(int position) {
            List<SmileUtils.C10002a> list = this.f38081a;
            if (list == null) {
                return null;
            }
            return list.get(position);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<SmileUtils.C10002a> list = this.f38081a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            View viewInflate;
            d dVar;
            if (convertView == null) {
                dVar = new d(null);
                viewInflate = LayoutInflater.from(C11235a.this.f38074a).inflate(C8207R.layout.lesson_barrage_emoji_dialog_item, parent, false);
                dVar.f38083a = (ImageView) viewInflate.findViewById(C8207R.id.icon);
                viewInflate.setTag(dVar);
            } else {
                viewInflate = convertView;
                dVar = (d) convertView.getTag();
            }
            dVar.f38083a.setImageResource(this.f38081a.get(position).f33456b);
            return viewInflate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.barrage.a$c */
    public interface c {
        /* renamed from: a */
        void mo42995a(SmileUtils.C10002a smileData);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.barrage.a$d */
    public static class d {

        /* renamed from: a */
        public ImageView f38083a;

        public d() {
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    public C11235a(@NonNull Context context) {
        super((View) null, -2, -2, true);
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.lesson_barrage_emoji_dialog, (ViewGroup) null);
        this.f38079f = viewInflate;
        setContentView(viewInflate);
        this.f38074a = context;
        m42991d();
    }

    /* renamed from: d */
    public final void m42991d() {
        this.f38078e = (RelativeLayout) this.f38079f.findViewById(C8207R.id.ll_container);
        GridView gridView = (GridView) this.f38079f.findViewById(C8207R.id.gv_emoji);
        this.f38075b = gridView;
        gridView.setNumColumns(7);
        b bVar = new b(SmileUtils.listPanelSmile);
        this.f38077d = bVar;
        this.f38075b.setAdapter((ListAdapter) bVar);
        this.f38075b.setOnItemClickListener(new a());
    }

    /* renamed from: e */
    public void m42992e(c listener) {
        this.f38076c = listener;
    }

    /* renamed from: f */
    public void m42993f(View anchor) {
        int height = anchor.getHeight();
        this.f38079f.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        showAsDropDown(anchor, 0, (int) (((-height) - this.f38079f.getMeasuredHeight()) - C6514d.m23592a(this.f38074a, 5.0f)));
    }
}
