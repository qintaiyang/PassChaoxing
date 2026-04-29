package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FaceToFacePersonAdapter extends RecyclerView.Adapter<C9661a> {

    /* renamed from: a */
    public Context f32247a;

    /* renamed from: b */
    public List<ContactPersonInfo> f32248b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFacePersonAdapter$a */
    public static class C9661a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RoundedImageView f32249a;

        /* renamed from: b */
        public TextView f32250b;

        public C9661a(View itemView) {
            super(itemView);
            this.f32249a = (RoundedImageView) itemView.findViewById(C8207R.id.ivPhoto);
            this.f32250b = (TextView) itemView.findViewById(C8207R.id.tvPersonName);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ContactPersonInfo> list = this.f32248b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: n */
    public void m37191n(C9661a holder, int position) {
        ContactPersonInfo contactPersonInfo = this.f32248b.get(position);
        C26119y.m106942q(this.f32247a, contactPersonInfo.getPic(), holder.f32249a, C25727R.drawable.icon_user_head_portrait);
        holder.f32250b.setText(contactPersonInfo.getShowName());
    }

    public FaceToFacePersonAdapter(Context mContext, List<ContactPersonInfo> listPerson) {
        this.f32247a = mContext;
        this.f32248b = listPerson;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public C9661a onCreateViewHolder(ViewGroup parent, int viewType) {
        return new C9661a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_face_to_face_person, (ViewGroup) null));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m37191n((C9661a) holder, position);
    }
}
