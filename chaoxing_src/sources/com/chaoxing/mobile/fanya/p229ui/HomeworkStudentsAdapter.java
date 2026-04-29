package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class HomeworkStudentsAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f44096a;

    /* renamed from: b */
    public List<ContactPersonInfo> f44097b;

    /* renamed from: e */
    public boolean f44100e;

    /* renamed from: c */
    public ArrayList<ContactPersonInfo> f44098c = new ArrayList<>();

    /* renamed from: d */
    public ArrayList<ContactPersonInfo> f44099d = new ArrayList<>();

    /* renamed from: f */
    public C25836a f44101f = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public CheckBox f44102a;

        /* renamed from: b */
        public ImageView f44103b;

        /* renamed from: c */
        public TextView f44104c;

        /* renamed from: d */
        public TextView f44105d;

        /* renamed from: e */
        public TextView f44106e;

        /* renamed from: f */
        public TextView f44107f;

        /* renamed from: g */
        public ImageView f44108g;

        /* renamed from: h */
        public TextView f44109h;

        public ViewHolder(View convertView) {
            super(convertView);
            this.f44102a = (CheckBox) convertView.findViewById(C8207R.id.cb_selected);
            this.f44103b = (ImageView) convertView.findViewById(C8207R.id.iv_icon);
            this.f44104c = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f44106e = (TextView) convertView.findViewById(C8207R.id.tvDelete);
            this.f44105d = (TextView) convertView.findViewById(C8207R.id.tv_unit);
            this.f44107f = (TextView) convertView.findViewById(C8207R.id.tv_time);
            this.f44108g = (ImageView) convertView.findViewById(C8207R.id.ivRightArrow);
            this.f44109h = (TextView) convertView.findViewById(C8207R.id.tvCount);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    public Object getItem(int position) {
        return this.f44097b.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ContactPersonInfo> list = this.f44097b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: n */
    public final boolean m49739n(ContactPersonInfo personInfo) {
        Iterator<ContactPersonInfo> it = this.f44098c.iterator();
        while (it.hasNext()) {
            if (it.next().getPuid().equals(personInfo.getPuid())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: o */
    public ArrayList<ContactPersonInfo> m49740o() {
        return this.f44098c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(this.f44096a).inflate(C8207R.layout.item_notice_reader, (ViewGroup) null));
    }

    /* renamed from: p */
    public boolean m49741p() {
        return this.f44100e;
    }

    /* renamed from: q */
    public boolean m49742q(ContactPersonInfo pContactPersonInfo) {
        ArrayList<ContactPersonInfo> arrayList = this.f44099d;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Iterator<ContactPersonInfo> it = this.f44099d.iterator();
        while (it.hasNext()) {
            if (it.next().getPuid().equals(pContactPersonInfo.getPuid())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: r */
    public void m49743r(boolean choiceMode) {
        this.f44100e = choiceMode;
    }

    /* renamed from: s */
    public void m49744s(ArrayList<ContactPersonInfo> pSelectedfixedItemList) {
        this.f44099d = pSelectedfixedItemList;
    }

    /* renamed from: t */
    public final void m49745t(ContactPersonInfo personInfo, ViewHolder viewHolder) {
        if (this.f44100e) {
            viewHolder.f44102a.setVisibility(0);
            if (m49742q(personInfo)) {
                viewHolder.f44102a.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
            } else if (m49739n(personInfo)) {
                viewHolder.f44102a.setButtonDrawable(C25727R.drawable.group_member_checked);
                viewHolder.f44102a.setChecked(m49739n(personInfo));
            } else {
                viewHolder.f44102a.setButtonDrawable(C25727R.drawable.state_unchecked);
                viewHolder.f44102a.setChecked(m49739n(personInfo));
            }
        } else {
            viewHolder.f44102a.setVisibility(8);
        }
        viewHolder.f44104c.setText(personInfo.getShowName());
        if (C26117w.m106867s(personInfo.getSchoolname())) {
            viewHolder.f44105d.setVisibility(8);
        } else {
            viewHolder.f44105d.setVisibility(0);
            viewHolder.f44105d.setText(personInfo.getSchoolname());
        }
        viewHolder.f44107f.setText(m49747v(personInfo.getReaderTime()));
        String pic = personInfo.getPic();
        Context context = this.f44096a;
        ImageView imageView = viewHolder.f44103b;
        int i11 = C25727R.drawable.icon_user_head_portrait;
        C26119y.m106944r(context, pic, imageView, i11, i11);
    }

    /* renamed from: u */
    public void m49746u(ArrayList<ContactPersonInfo> mSelectedItemList) {
        this.f44098c = mSelectedItemList;
    }

    /* renamed from: v */
    public String m49747v(long time) {
        return time == 0 ? "" : new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    public HomeworkStudentsAdapter(Context mContext, List<ContactPersonInfo> list) {
        this.f44096a = mContext;
        this.f44097b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ContactPersonInfo contactPersonInfo = this.f44097b.get(position);
        if (holder instanceof ViewHolder) {
            m49745t(contactPersonInfo, (ViewHolder) holder);
        }
    }
}
