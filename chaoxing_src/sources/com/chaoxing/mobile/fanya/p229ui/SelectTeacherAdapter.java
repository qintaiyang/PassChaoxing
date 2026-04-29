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
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.DataFolderTeamResponse;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SelectTeacherAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f44562a;

    /* renamed from: b */
    public List<DataFolderTeamResponse.TeacherTeam> f44563b;

    /* renamed from: c */
    public InterfaceC12977b f44564c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.SelectTeacherAdapter$a */
    public class ViewOnClickListenerC12976a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f44565a;

        /* renamed from: b */
        public final /* synthetic */ DataFolderTeamResponse.TeacherTeam f44566b;

        public ViewOnClickListenerC12976a(final int val$position, final DataFolderTeamResponse.TeacherTeam val$teacherData) {
            this.f44565a = val$position;
            this.f44566b = val$teacherData;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (SelectTeacherAdapter.this.f44564c != null) {
                SelectTeacherAdapter.this.f44564c.mo50130a(this.f44565a, this.f44566b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.SelectTeacherAdapter$b */
    public interface InterfaceC12977b {
        /* renamed from: a */
        void mo50130a(int position, DataFolderTeamResponse.TeacherTeam teacherData);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.SelectTeacherAdapter$c */
    public class C12978c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public CheckBox f44568a;

        /* renamed from: b */
        public TextView f44569b;

        /* renamed from: c */
        public ImageView f44570c;

        public C12978c(View itemView) {
            super(itemView);
            m50134m();
        }

        /* renamed from: m */
        private void m50134m() {
            this.f44570c = (ImageView) this.itemView.findViewById(C8207R.id.iv_icon);
            this.f44569b = (TextView) this.itemView.findViewById(C8207R.id.tv_name);
            this.f44568a = (CheckBox) this.itemView.findViewById(C8207R.id.cbSelected);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<DataFolderTeamResponse.TeacherTeam> list = this.f44563b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public void m50129o(InterfaceC12977b clickListener) {
        this.f44564c = clickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C12978c(LayoutInflater.from(this.f44562a).inflate(C8207R.layout.item_select_person, (ViewGroup) null));
    }

    public SelectTeacherAdapter(Context context, List<DataFolderTeamResponse.TeacherTeam> teaDataList) {
        this.f44562a = context;
        this.f44563b = teaDataList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C12978c c12978c = (C12978c) holder;
        DataFolderTeamResponse.TeacherTeam teacherTeam = this.f44563b.get(position);
        c12978c.f44569b.setText(teacherTeam.getUserName());
        if (teacherTeam.isSelected()) {
            c12978c.f44568a.setChecked(true);
            if (teacherTeam.isFolderCreator()) {
                c12978c.f44568a.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
            } else {
                c12978c.f44568a.setButtonDrawable(C25727R.drawable.group_member_checked);
            }
        } else {
            c12978c.f44568a.setChecked(false);
            c12978c.f44568a.setButtonDrawable(C25727R.drawable.state_unchecked);
        }
        ComponentCallbacks2C5403c.m17354E(this.f44562a).load(teacherTeam.getPhoneAvatar()).m17547m1(c12978c.f44570c);
        c12978c.itemView.setOnClickListener(new ViewOnClickListenerC12976a(position, teacherTeam));
    }
}
