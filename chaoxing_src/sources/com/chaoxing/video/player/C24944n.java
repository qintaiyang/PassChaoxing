package com.chaoxing.video.player;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.video.database.SSVideoPlayListBean;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.video.player.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24944n extends BaseAdapter {

    /* renamed from: a */
    public Context f95051a;

    /* renamed from: b */
    public List<SSVideoPlayListBean> f95052b;

    /* renamed from: c */
    public int f95053c;

    /* renamed from: d */
    public LayoutInflater f95054d;

    /* renamed from: e */
    public int f95055e;

    /* renamed from: f */
    public int f95056f;

    /* renamed from: g */
    public b f95057g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.video.player.n$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f95058a;

        public a(final int val$position) {
            this.f95058a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            b bVar = C24944n.this.f95057g;
            if (bVar != null && bVar.mo101852a(this.f95058a)) {
                C24944n.this.f95055e = this.f95058a;
                C24944n.this.notifyDataSetChanged();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.n$b */
    public interface b {
        /* renamed from: a */
        boolean mo101852a(int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.n$c */
    public class c {

        /* renamed from: a */
        public TextView f95060a;

        public c() {
        }
    }

    public C24944n(Context context, List<SSVideoPlayListBean> list) {
        this.f95055e = -1;
        this.f95056f = 1;
        this.f95051a = context;
        this.f95052b = list;
        this.f95054d = LayoutInflater.from(context);
        this.f95053c = C25727R.layout.video_play_list_item;
    }

    /* renamed from: b */
    public b m102186b() {
        return this.f95057g;
    }

    /* renamed from: c */
    public int m102187c() {
        return this.f95055e;
    }

    /* renamed from: d */
    public int m102188d() {
        return this.f95056f;
    }

    /* renamed from: e */
    public void m102189e(b btnClickListener) {
        this.f95057g = btnClickListener;
    }

    /* renamed from: f */
    public void m102190f(int currentPlay) {
        this.f95055e = currentPlay;
    }

    /* renamed from: g */
    public void m102191g(int type) {
        this.f95056f = type;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f95052b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f95052b.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        View viewInflate;
        c cVar;
        if (convertView == null) {
            cVar = new c();
            viewInflate = this.f95054d.inflate(this.f95053c, (ViewGroup) null);
            cVar.f95060a = (TextView) viewInflate.findViewById(C25727R.id.tvNum);
            viewInflate.setTag(cVar);
        } else {
            viewInflate = convertView;
            cVar = (c) convertView.getTag();
        }
        if (this.f95055e == position) {
            cVar.f95060a.setBackgroundResource(C25727R.drawable.video_list_btn_selected_bg);
            cVar.f95060a.setTextColor(Color.rgb(14, 111, 231));
        } else {
            cVar.f95060a.setBackgroundResource(C25727R.drawable.video_list_btn_normal_bg);
            cVar.f95060a.setTextColor(-1);
        }
        SSVideoPlayListBean sSVideoPlayListBean = this.f95052b.get(position);
        int i11 = this.f95056f;
        if (i11 == 2) {
            cVar.f95060a.setText(sSVideoPlayListBean.getStrVideoFileName());
        } else if (i11 == 1) {
            cVar.f95060a.setText(String.format("第%d集", Integer.valueOf(Integer.parseInt(sSVideoPlayListBean.getStrVideoName()))));
        }
        cVar.f95060a.setOnClickListener(new a(position));
        return viewInflate;
    }

    public C24944n(Context context, List<SSVideoPlayListBean> list, int layout) {
        this.f95055e = -1;
        this.f95056f = 1;
        this.f95051a = context;
        this.f95052b = list;
        this.f95054d = LayoutInflater.from(context);
        this.f95053c = layout;
    }
}
