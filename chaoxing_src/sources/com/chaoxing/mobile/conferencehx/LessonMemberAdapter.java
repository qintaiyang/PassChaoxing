package com.chaoxing.mobile.conferencehx;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.C11350s1;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LessonMemberAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f36939a;

    /* renamed from: b */
    public List<LessonMember> f36940b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencehx.LessonMemberAdapter$a */
    public class C10901a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f36941a;

        /* renamed from: b */
        public TextView f36942b;

        /* renamed from: c */
        public View f36943c;

        /* renamed from: d */
        public RoundedImageView f36944d;

        /* renamed from: e */
        public ImageView f36945e;

        /* renamed from: f */
        public ImageView f36946f;

        public C10901a(View view) {
            super(view);
            this.f36941a = (TextView) this.itemView.findViewById(C8207R.id.tv_name);
            this.f36942b = (TextView) this.itemView.findViewById(C8207R.id.tv_role);
            this.f36943c = this.itemView.findViewById(C8207R.id.rl_avatar);
            this.f36944d = (RoundedImageView) this.itemView.findViewById(C8207R.id.iv_avatar);
            this.f36945e = (ImageView) this.itemView.findViewById(C8207R.id.iv_screen_share);
            this.f36946f = (ImageView) this.itemView.findViewById(C8207R.id.iv_voice);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f36940b.size();
    }

    /* renamed from: n */
    public LessonMember m41534n(int position) {
        List<LessonMember> list = this.f36940b;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new C10901a(LayoutInflater.from(this.f36939a).inflate(C8207R.layout.fragment_lesson_member_item, (ViewGroup) null));
    }

    public LessonMemberAdapter(Context context, List<LessonMember> lessonMembers) {
        this.f36939a = context;
        this.f36940b = lessonMembers;
    }

    /* renamed from: o */
    public final void m41535o(C10901a holder, LessonMember lessonMember, int position) {
        if (!C26117w.m106867s(lessonMember.getPic())) {
            C26119y.m106942q(this.f36939a, lessonMember.getPic(), holder.f36944d, C25727R.drawable.icon_user_head_portrait);
        }
        holder.f36941a.setText(lessonMember.getUsername());
        if (C11350s1.m43563i0(lessonMember.getRole())) {
            holder.f36942b.setText("主持人");
            holder.f36942b.setVisibility(0);
        } else {
            holder.f36942b.setVisibility(8);
        }
        if (C11350s1.m43563i0(lessonMember.getRole())) {
            holder.f36945e.setVisibility(0);
        } else {
            holder.f36945e.setVisibility(8);
        }
        if (lessonMember.getAudioOff() == 2) {
            holder.f36943c.setBackgroundResource(C8207R.drawable.bg_lesson_member_avater);
            holder.f36946f.setImageResource(C8207R.drawable.ic_lesson_member_voice);
        } else {
            holder.f36943c.setBackgroundResource(0);
            holder.f36946f.setImageResource(C8207R.drawable.ic_lesson_member_voice_limited);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m41535o((C10901a) holder, this.f36940b.get(position), position);
    }
}
