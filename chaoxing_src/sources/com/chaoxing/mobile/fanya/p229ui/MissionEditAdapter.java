package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.fanya.common.model.MissionGroup;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.fanya.MissionListData;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.mobeta.android.dslv.C29080a;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MissionEditAdapter extends C29080a {

    /* renamed from: a */
    public Context f44201a;

    /* renamed from: b */
    public List<MissionListData> f44202b;

    /* renamed from: c */
    public LayoutInflater f44203c;

    /* renamed from: d */
    public int f44204d;

    /* renamed from: e */
    public InterfaceC12895d f44205e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        GROUP,
        MISSION
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionEditAdapter$a */
    public class C12892a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f44206a;

        public C12892a(final Attachment val$attachment) {
            this.f44206a = val$attachment;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            MissionEditAdapter.this.f44205e.mo49826a(isChecked, this.f44206a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionEditAdapter$b */
    public class C12893b {

        /* renamed from: a */
        public TextView f44208a;

        /* renamed from: b */
        public TextView f44209b;

        public C12893b(View convertView) {
            this.f44208a = (TextView) convertView.findViewById(C8207R.id.tv_group);
            this.f44209b = (TextView) convertView.findViewById(C8207R.id.tv_right_arrow);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionEditAdapter$d */
    public interface InterfaceC12895d {
        /* renamed from: a */
        void mo49826a(boolean selected, Attachment attachment);

        /* renamed from: b */
        boolean mo49827b(Attachment attachment);
    }

    @Override // com.mobeta.android.dslv.C29080a, android.widget.Adapter
    public int getCount() {
        int size = 0;
        for (int i11 = 0; i11 < this.f44202b.size(); i11++) {
            size++;
            List<Attachment> missionList = this.f44202b.get(i11).getMissionList();
            if (missionList != null) {
                size += missionList.size();
            }
        }
        return size;
    }

    @Override // com.mobeta.android.dslv.C29080a, android.widget.Adapter
    public Object getItem(int position) {
        int i11 = 0;
        for (int i12 = 0; i12 < this.f44202b.size(); i12++) {
            if (i11 == position) {
                return this.f44202b.get(i12).getMissionGroup();
            }
            i11++;
            List<Attachment> missionList = this.f44202b.get(i12).getMissionList();
            if (missionList != null) {
                for (int i13 = 0; i13 < missionList.size(); i13++) {
                    if (i11 == position) {
                        return missionList.get(i13);
                    }
                    i11++;
                }
            }
        }
        return null;
    }

    @Override // com.mobeta.android.dslv.C29080a, android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.MissionEditAdapter$c */
    public static class C12894c {

        /* renamed from: a */
        public TextView f44211a;

        /* renamed from: b */
        public TextView f44212b;

        /* renamed from: c */
        public RoundedImageView f44213c;

        /* renamed from: d */
        public ImageView f44214d;

        /* renamed from: e */
        public TextView f44215e;

        /* renamed from: f */
        public CheckBox f44216f;

        public C12894c(View convertView) {
            this.f44212b = (TextView) convertView.findViewById(C8207R.id.tv_mission_content);
            this.f44211a = (TextView) convertView.findViewById(C8207R.id.tv_mission_name);
            this.f44215e = (TextView) convertView.findViewById(C8207R.id.tv_mission_time);
            this.f44213c = (RoundedImageView) convertView.findViewById(C8207R.id.iv_mission);
            this.f44214d = (ImageView) convertView.findViewById(C8207R.id.iv_sort);
            this.f44216f = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
        }
    }

    /* renamed from: d */
    public final void m49831d(View convertView, C12893b holder, MissionGroup missionGroup) {
        holder.f44208a.setText(missionGroup.getName());
    }

    /* renamed from: f */
    public void m49833f(InterfaceC12895d onItemSelectedListener) {
        this.f44205e = onItemSelectedListener;
    }

    public MissionEditAdapter(Context context, List<MissionListData> missionListDatas, int status) {
        this.f44201a = context;
        this.f44202b = missionListDatas;
        this.f44203c = LayoutInflater.from(context);
        this.f44204d = status;
    }

    @Override // com.mobeta.android.dslv.C29080a
    /* renamed from: b */
    public boolean mo49830b(int position) {
        if (getItem(position) instanceof MissionGroup) {
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public final void m49832e(View convertView, C12894c holder, final Attachment attachment) {
        if (attachment.getAttachmentType() == 15) {
            AttChatCourse att_chat_course = attachment.getAtt_chat_course();
            holder.f44211a.setText(att_chat_course.getTypeTitle());
            C26119y.m106940p(this.f44201a, att_chat_course.getLogo(), holder.f44213c);
            holder.f44214d.setImageDrawable(this.f44201a.getResources().getDrawable(C8207R.drawable.home_menu_left));
            holder.f44216f.setOnCheckedChangeListener(null);
            holder.f44216f.setChecked(this.f44205e.mo49827b(attachment));
            holder.f44216f.setEnabled(true);
            holder.f44216f.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            holder.f44216f.setOnCheckedChangeListener(new C12892a(attachment));
            int i11 = this.f44204d;
            if (i11 == 0) {
                holder.f44212b.setVisibility(8);
                holder.f44215e.setVisibility(8);
                return;
            }
            if (i11 == 1) {
                holder.f44212b.setVisibility(0);
                holder.f44212b.setText(att_chat_course.getTjTitle());
                holder.f44215e.setVisibility(8);
                return;
            }
            holder.f44212b.setVisibility(0);
            holder.f44212b.setText(att_chat_course.getTjTitle());
            holder.f44215e.setVisibility(0);
            holder.f44215e.setText(att_chat_course.getStartends());
            if (this.f44204d == 3) {
                holder.f44212b.setVisibility(8);
                holder.f44215e.setVisibility(8);
            }
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        if (getItem(position) instanceof MissionGroup) {
            return ItemType.GROUP.ordinal();
        }
        return ItemType.MISSION.ordinal();
    }

    @Override // com.mobeta.android.dslv.C29080a, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        C12894c c12894c;
        C12893b c12893b;
        Object item = getItem(position);
        if (item instanceof MissionGroup) {
            if (convertView == null) {
                convertView = this.f44203c.inflate(C8207R.layout.mission_item_group, (ViewGroup) null);
                c12893b = new C12893b(convertView);
                convertView.setTag(c12893b);
            } else {
                c12893b = (C12893b) convertView.getTag();
            }
            m49831d(convertView, c12893b, (MissionGroup) item);
            return convertView;
        }
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f44201a).inflate(C8207R.layout.mission_edit_item, (ViewGroup) null);
            c12894c = new C12894c(convertView);
            convertView.setTag(c12894c);
        } else {
            c12894c = (C12894c) convertView.getTag();
        }
        m49832e(convertView, c12894c, (Attachment) item);
        return convertView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ItemType.values().length;
    }
}
