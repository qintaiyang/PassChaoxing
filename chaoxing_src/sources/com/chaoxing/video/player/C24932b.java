package com.chaoxing.video.player;

import android.content.Context;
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
/* renamed from: com.chaoxing.video.player.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24932b extends BaseAdapter {

    /* renamed from: a */
    public Context f94960a;

    /* renamed from: b */
    public List<SSVideoPlayListBean> f94961b;

    /* renamed from: c */
    public int f94962c;

    /* renamed from: d */
    public LayoutInflater f94963d;

    /* renamed from: e */
    public int f94964e;

    /* renamed from: f */
    public int f94965f;

    /* renamed from: g */
    public b f94966g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.video.player.b$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f94967a;

        public a(final int val$position) {
            this.f94967a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            b bVar = C24932b.this.f94966g;
            if (bVar != null && bVar.mo101876a(this.f94967a)) {
                C24932b.this.f94964e = this.f94967a;
                C24932b.this.notifyDataSetChanged();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.b$b */
    public interface b {
        /* renamed from: a */
        boolean mo101876a(int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.video.player.b$c */
    public class c {

        /* renamed from: a */
        public TextView f94969a;

        public c() {
        }
    }

    public C24932b(Context context, List<SSVideoPlayListBean> list) {
        this.f94964e = -1;
        this.f94965f = 1;
        this.f94960a = context;
        this.f94961b = list;
        this.f94963d = LayoutInflater.from(context);
        this.f94962c = C25727R.layout.audio_play_list_item;
    }

    /* renamed from: b */
    public b m102063b() {
        return this.f94966g;
    }

    /* renamed from: c */
    public int m102064c() {
        return this.f94964e;
    }

    /* renamed from: d */
    public int m102065d() {
        return this.f94965f;
    }

    /* renamed from: e */
    public void m102066e(b btnClickListener) {
        this.f94966g = btnClickListener;
    }

    /* renamed from: f */
    public void m102067f(int currentPlay) {
        this.f94964e = currentPlay;
    }

    /* renamed from: g */
    public void m102068g(int type) {
        this.f94965f = type;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f94961b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f94961b.get(position);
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
            viewInflate = this.f94963d.inflate(this.f94962c, (ViewGroup) null);
            cVar.f94969a = (TextView) viewInflate.findViewById(C25727R.id.tvNum);
            viewInflate.setTag(cVar);
        } else {
            viewInflate = convertView;
            cVar = (c) convertView.getTag();
        }
        if (this.f94964e == position) {
            cVar.f94969a.setBackgroundResource(C25727R.drawable.video_list_btn_selected_bg);
            cVar.f94969a.setTextColor(this.f94960a.getResources().getColor(C25727R.color.normal_blue));
        } else {
            cVar.f94969a.setBackgroundResource(C25727R.drawable.video_list_btn_normal_bg);
            cVar.f94969a.setTextColor(-1);
        }
        SSVideoPlayListBean sSVideoPlayListBean = this.f94961b.get(position);
        int i11 = this.f94965f;
        if (i11 == 2) {
            cVar.f94969a.setText(String.format("第%d集", Integer.valueOf(position + 1)));
        } else if (i11 == 1) {
            cVar.f94969a.setText(String.format("第%d集", Integer.valueOf(Integer.parseInt(sSVideoPlayListBean.getStrVideoName()))));
        }
        cVar.f94969a.setOnClickListener(new a(position));
        return viewInflate;
    }

    public C24932b(Context context, List<SSVideoPlayListBean> list, int layout) {
        this.f94964e = -1;
        this.f94965f = 1;
        this.f94960a = context;
        this.f94961b = list;
        this.f94963d = LayoutInflater.from(context);
        this.f94962c = layout;
    }
}
