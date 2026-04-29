package com.chaoxing.mobile.conferencesw;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LiveCallApplyAdapter extends BaseArrayRecyclerViewAdapter {

    /* renamed from: f */
    public Context f37825f;

    /* renamed from: g */
    public List<ContactPersonInfo> f37826g;

    /* renamed from: h */
    public InterfaceC11179b f37827h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RelativeLayout f37828a;

        /* renamed from: b */
        public RoundedImageView f37829b;

        /* renamed from: c */
        public TextView f37830c;

        /* renamed from: d */
        public ImageView f37831d;

        /* renamed from: e */
        public TextView f37832e;

        /* renamed from: f */
        public TextView f37833f;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            this.f37828a = (RelativeLayout) itemView.findViewById(C8207R.id.rl_avatar);
            this.f37829b = (RoundedImageView) itemView.findViewById(C8207R.id.iv_avatar);
            this.f37830c = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f37831d = (ImageView) itemView.findViewById(C8207R.id.iv_voice);
            this.f37832e = (TextView) itemView.findViewById(C8207R.id.tv_connecting);
            this.f37833f = (TextView) itemView.findViewById(C8207R.id.tv_connect);
            m42788n(false);
            this.f37832e.setVisibility(8);
        }

        /* renamed from: n */
        public void m42788n(boolean speak) {
            if (speak) {
                this.f37828a.setBackgroundResource(C8207R.drawable.bg_lesson_member_avater);
            } else {
                this.f37828a.setBackground(null);
            }
            C6784m.m24779o(this.f37831d, speak);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LiveCallApplyAdapter$a */
    public class ViewOnClickListenerC11178a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f37835a;

        /* renamed from: b */
        public final /* synthetic */ ContactPersonInfo f37836b;

        public ViewOnClickListenerC11178a(final int val$position, final ContactPersonInfo val$item) {
            this.f37835a = val$position;
            this.f37836b = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (LiveCallApplyAdapter.this.f37827h != null) {
                LiveCallApplyAdapter.this.f37827h.mo42789a(v11, this.f37835a, this.f37836b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LiveCallApplyAdapter$b */
    public interface InterfaceC11179b {
        /* renamed from: a */
        void mo42789a(View view, int position, ContactPersonInfo info);
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: u */
    public int mo26339u(int position) {
        return 0;
    }

    /* renamed from: C */
    public void m42782C(List<ContactPersonInfo> data) {
        this.f37826g = data;
        notifyDataSetChanged();
    }

    /* renamed from: D */
    public void m42783D(InterfaceC11179b mOnItemViewClickListener) {
        this.f37827h = mOnItemViewClickListener;
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: r */
    public int mo26338r() {
        List<ContactPersonInfo> list = this.f37826g;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: x */
    public void mo26340x(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof ViewHolder) {
            ViewHolder viewHolder = (ViewHolder) holder;
            ContactPersonInfo contactPersonInfoM42781B = m42781B(position);
            if (contactPersonInfoM42781B == null) {
                return;
            }
            C26119y.m106942q(this.f37825f, contactPersonInfoM42781B.getPic(), viewHolder.f37829b, C25727R.drawable.ic_group_head_item);
            viewHolder.f37830c.setText(contactPersonInfoM42781B.getShowName());
            C6784m.m24779o(viewHolder.f37833f, true);
            C6784m.m24779o(viewHolder.f37832e, false);
            if (contactPersonInfoM42781B.getStatus() == 0) {
                viewHolder.f37833f.setBackgroundResource(C8207R.drawable.radius_11d989_corners15_stroke1);
                viewHolder.f37833f.setTextColor(this.f37825f.getResources().getColor(C8207R.color.color_11d989));
                viewHolder.f37833f.setText("接通");
            } else if (contactPersonInfoM42781B.getStatus() == 2) {
                viewHolder.f37833f.setBackgroundResource(C8207R.drawable.radius_ff554c_corners15_stroke1);
                viewHolder.f37833f.setTextColor(this.f37825f.getResources().getColor(C8207R.color.color_ff554c));
                viewHolder.f37833f.setText("结束");
            } else {
                C6784m.m24779o(viewHolder.f37833f, false);
                C6784m.m24779o(viewHolder.f37832e, true);
            }
            viewHolder.f37833f.setOnClickListener(new ViewOnClickListenerC11178a(position, contactPersonInfoM42781B));
            viewHolder.m42788n(contactPersonInfoM42781B.getCata() > 0);
        }
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: y */
    public RecyclerView.ViewHolder mo26341y(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(this.f37825f).inflate(C8207R.layout.item_live_call_apply, parent, false));
    }

    public LiveCallApplyAdapter(Context context) {
        this.f37825f = context;
    }

    /* renamed from: B */
    public ContactPersonInfo m42781B(int position) {
        if (mo26338r() > 0 && position < this.f37826g.size()) {
            return this.f37826g.get(position);
        }
        return null;
    }
}
