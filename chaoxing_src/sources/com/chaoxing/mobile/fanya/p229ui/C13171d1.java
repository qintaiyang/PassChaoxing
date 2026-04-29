package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.fanya.common.model.MissionGroup;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.MissionListData;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.ui.d1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13171d1 extends BaseAdapter {

    /* renamed from: a */
    public Context f45161a;

    /* renamed from: b */
    public List<MissionListData> f45162b;

    /* renamed from: c */
    public int f45163c;

    /* renamed from: d */
    public LayoutInflater f45164d;

    /* renamed from: e */
    public b f45165e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.d1$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ MissionGroup f45166a;

        /* renamed from: b */
        public final /* synthetic */ int f45167b;

        public a(final MissionGroup val$group, final int val$position) {
            this.f45166a = val$group;
            this.f45167b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C13171d1.this.f45165e != null) {
                C13171d1.this.f45165e.mo49887a(this.f45166a, this.f45167b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.d1$b */
    public interface b {
        /* renamed from: a */
        void mo49887a(MissionGroup group, int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.d1$c */
    public class c {

        /* renamed from: a */
        public View f45169a;

        /* renamed from: b */
        public TextView f45170b;

        /* renamed from: c */
        public ImageView f45171c;

        /* renamed from: d */
        public TextView f45172d;

        public c(View convertView) {
            this.f45169a = convertView.findViewById(C8207R.id.item_container);
            this.f45170b = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f45171c = (ImageView) convertView.findViewById(C8207R.id.iv_delete);
            this.f45172d = (TextView) convertView.findViewById(C8207R.id.tv_move);
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: b */
    public void m50793b(b itemListener) {
        this.f45165e = itemListener;
    }

    /* renamed from: c */
    public final void m50794c(c holder, View convertView, final MissionGroup group, final int position) {
        holder.f45169a.setVisibility(0);
        holder.f45170b.setText(group.getName());
        if (this.f45163c == 3) {
            holder.f45172d.setVisibility(8);
            holder.f45171c.setVisibility(8);
        } else {
            holder.f45172d.setVisibility(0);
            holder.f45171c.setVisibility(0);
        }
        holder.f45171c.setOnClickListener(new a(group, position));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f45162b.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f45162b.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        c cVar;
        if (convertView == null) {
            convertView = this.f45164d.inflate(C8207R.layout.misson_group_item, (ViewGroup) null);
            cVar = new c(convertView);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        m50794c(cVar, convertView, this.f45162b.get(position).getMissionGroup(), position);
        return convertView;
    }

    public C13171d1(Context context, List<MissionListData> missionGroups, int mode) {
        this.f45161a = context;
        this.f45162b = missionGroups;
        this.f45163c = mode;
        this.f45164d = LayoutInflater.from(context);
    }
}
