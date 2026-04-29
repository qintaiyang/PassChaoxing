package com.chaoxing.mobile.forward;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.forward.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13439c extends BaseAdapter {

    /* renamed from: a */
    public Context f46177a;

    /* renamed from: b */
    public LayoutInflater f46178b;

    /* renamed from: c */
    public List<Clazz> f46179c;

    /* renamed from: d */
    public b f46180d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.c$a */
    public class a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Clazz f46181a;

        public a(final Clazz val$clazz) {
            this.f46181a = val$clazz;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            C13439c.this.f46180d.mo51193a(isChecked, this.f46181a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.c$b */
    public interface b {
        /* renamed from: a */
        void mo51193a(boolean selected, Clazz clazz);

        /* renamed from: b */
        boolean mo51194b(Clazz clazz);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.c$c */
    public static class c {

        /* renamed from: a */
        public GroupAvatar f46183a;

        /* renamed from: b */
        public CheckBox f46184b;

        /* renamed from: c */
        public TextView f46185c;

        /* renamed from: d */
        public TextView f46186d;
    }

    /* renamed from: b */
    public final void m51776b(GroupAvatar gaIcon, String iconUrl, int defaultIcon) {
        gaIcon.setVisibility(0);
        gaIcon.mo38551e(1);
        if (C26117w.m106865q(iconUrl)) {
            gaIcon.setImageResource(defaultIcon);
        } else {
            gaIcon.m57357g(ImageUrlBuilder.m98169l(iconUrl).m98180k(120).m98171b(), defaultIcon);
        }
        gaIcon.mo38551e(1);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: c */
    public final void m51777c(c holder, final Clazz clazz) {
        holder.f46184b.setOnCheckedChangeListener(null);
        m51776b(holder.f46183a, clazz.course.imageurl, C25727R.drawable.ic_chaoxing_default);
        holder.f46185c.setText(clazz.name);
        holder.f46185c.setVisibility(0);
        String str = clazz.course.teacherfactor;
        if (!C26117w.m106867s(str)) {
            holder.f46186d.setText(str);
            holder.f46186d.setVisibility(0);
        }
        holder.f46184b.setVisibility(0);
        holder.f46184b.setChecked(this.f46180d.mo51194b(clazz));
        holder.f46184b.setButtonDrawable(C25727R.drawable.checkbox_group_member);
        holder.f46184b.setOnCheckedChangeListener(new a(clazz));
    }

    /* renamed from: d */
    public void m51778d(b onItemSelectedListener) {
        this.f46180d = onItemSelectedListener;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f46179c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f46179c.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        c cVar;
        if (convertView == null) {
            convertView = this.f46178b.inflate(C8207R.layout.item_forward_clazz, (ViewGroup) null);
            cVar = new c();
            cVar.f46184b = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            cVar.f46183a = (GroupAvatar) convertView.findViewById(C8207R.id.ga_icon);
            cVar.f46185c = (TextView) convertView.findViewById(C8207R.id.tv_title);
            cVar.f46186d = (TextView) convertView.findViewById(C8207R.id.tv_content);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        m51777c(cVar, (Clazz) getItem(position));
        return convertView;
    }

    public C13439c(Context context, List<Clazz> clazzList) {
        this.f46179c = clazzList;
        this.f46177a = context;
        this.f46178b = LayoutInflater.from(context);
    }
}
