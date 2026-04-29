package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import com.chaoxing.aivoiceui.C5947R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PrologueRobotItemViewHolder extends ItemBaseViewHolder<StudentAffairsRobot> {

    /* renamed from: b */
    public final ImageView f18044b;

    /* renamed from: c */
    public final TextView f18045c;

    /* renamed from: d */
    public final TextView f18046d;

    public PrologueRobotItemViewHolder(@NonNull View view) {
        super(view);
        this.f18044b = (ImageView) view.findViewById(C5947R.id.iv_avatar);
        this.f18045c = (TextView) view.findViewById(C5947R.id.tv_name);
        this.f18046d = (TextView) view.findViewById(C5947R.id.tv_recommend);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo21030j(StudentAffairsRobot studentAffairsRobot) {
        String avatar;
        int i11;
        if (studentAffairsRobot.getAvatar() == null) {
            avatar = "";
        } else {
            avatar = studentAffairsRobot.getAvatar();
        }
        ComponentCallbacks2C5403c.m17354E(this.itemView.getContext()).mo17592t().load(avatar).mo18336x0(C5947R.drawable.cxai_ic_image_placeholder).mo18337y(C5947R.drawable.cxai_ic_image_placeholder).m17547m1(this.f18044b);
        this.f18045c.setText(studentAffairsRobot.getRobotName());
        TextView textView = this.f18046d;
        if (studentAffairsRobot.getFocusFlag() == 1) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        textView.setVisibility(i11);
    }
}
