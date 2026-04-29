package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import com.chaoxing.aivoiceui.C5421R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PrologueRobotItemViewHolder extends ItemBaseViewHolder<StudentAffairsRobot> {

    /* renamed from: b */
    public final ImageView f16317b;

    /* renamed from: c */
    public final TextView f16318c;

    /* renamed from: d */
    public final TextView f16319d;

    public PrologueRobotItemViewHolder(@NonNull View view) {
        super(view);
        this.f16317b = (ImageView) view.findViewById(C5421R.id.iv_avatar);
        this.f16318c = (TextView) view.findViewById(C5421R.id.tv_name);
        this.f16319d = (TextView) view.findViewById(C5421R.id.tv_recommend);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo17779j(StudentAffairsRobot studentAffairsRobot) {
        String avatar;
        int i9;
        if (studentAffairsRobot.getAvatar() == null) {
            avatar = "";
        } else {
            avatar = studentAffairsRobot.getAvatar();
        }
        ComponentCallbacks2C4877c.m14084E(this.itemView.getContext()).m14322t().load(avatar).m15066x0(C5421R.drawable.cxai_ic_image_placeholder).m15067y(C5421R.drawable.cxai_ic_image_placeholder).m14277m1(this.f16317b);
        this.f16318c.setText(studentAffairsRobot.getRobotName());
        TextView textView = this.f16319d;
        if (studentAffairsRobot.getFocusFlag() == 1) {
            i9 = 0;
        } else {
            i9 = 8;
        }
        textView.setVisibility(i9);
    }
}
