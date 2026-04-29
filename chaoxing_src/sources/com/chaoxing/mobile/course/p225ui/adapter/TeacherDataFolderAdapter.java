package com.chaoxing.mobile.course.p225ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.DataFolderTeamResponse;
import com.chaoxing.mobile.course.bean.TeacherFolderResource;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherDataFolderAdapter extends RecyclerView.Adapter {

    /* renamed from: d */
    public static final int f40830d = 1;

    /* renamed from: e */
    public static final int f40831e = 2;

    /* renamed from: f */
    public static final int f40832f = 3;

    /* renamed from: g */
    public static final int f40833g = 4;

    /* renamed from: a */
    public Context f40834a;

    /* renamed from: b */
    public List<TeacherFolderResource> f40835b;

    /* renamed from: c */
    public InterfaceC11896b f40836c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherDataFolderAdapter$a */
    public class C11895a extends RecyclerView.ViewHolder {
        public C11895a(View itemView) {
            super(itemView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherDataFolderAdapter$b */
    public interface InterfaceC11896b {
        /* renamed from: a */
        void mo45575a(int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherDataFolderAdapter$c */
    public class ViewOnClickListenerC11897c extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* renamed from: a */
        public ImageView f40838a;

        /* renamed from: b */
        public TextView f40839b;

        /* renamed from: c */
        public ImageView f40840c;

        public ViewOnClickListenerC11897c(View itemView) {
            super(itemView);
            m45821l();
        }

        /* renamed from: l */
        private void m45821l() {
            this.f40838a = (ImageView) this.itemView.findViewById(C8207R.id.iv_icon);
            this.f40839b = (TextView) this.itemView.findViewById(C8207R.id.tv_title);
            ImageView imageView = (ImageView) this.itemView.findViewById(C8207R.id.iv_option);
            this.f40840c = imageView;
            imageView.setOnClickListener(this);
        }

        /* renamed from: k */
        public final void m45822k(TeacherFolderResource folder) {
            Object data = folder.getData();
            if (data instanceof DataFolderTeamResponse.Clazz) {
                this.f40839b.setText(((DataFolderTeamResponse.Clazz) data).getClassName());
                this.f40840c.setVisibility(0);
                ComponentCallbacks2C5403c.m17354E(TeacherDataFolderAdapter.this.f40834a).mo17512p(Integer.valueOf(C8207R.drawable.img_clazz)).m17547m1(this.f40838a);
            }
            if (data instanceof DataFolderTeamResponse.TeacherTeam) {
                DataFolderTeamResponse.TeacherTeam teacherTeam = (DataFolderTeamResponse.TeacherTeam) data;
                this.f40839b.setText(teacherTeam.getUserName());
                if (teacherTeam.isFolderCreator()) {
                    this.f40840c.setVisibility(8);
                } else {
                    this.f40840c.setVisibility(0);
                }
                ComponentCallbacks2C5403c.m17354E(TeacherDataFolderAdapter.this.f40834a).load(teacherTeam.getPhoneAvatar()).m17547m1(this.f40838a);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherDataFolderAdapter.this.f40836c == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (v11.getId() == C8207R.id.iv_option) {
                TeacherDataFolderAdapter.this.f40836c.mo45575a(getAdapterPosition());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == 3 ? new ViewOnClickListenerC11897c(LayoutInflater.from(this.f40834a).inflate(C8207R.layout.item_teacher_data_folder_sub, parent, false)) : new C11895a(new View(this.f40834a));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<TeacherFolderResource> list = this.f40835b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        Object data = this.f40835b.get(position).getData();
        if ((data instanceof DataFolderTeamResponse.Clazz) && ((DataFolderTeamResponse.Clazz) data).isSelected()) {
            return 3;
        }
        return ((data instanceof DataFolderTeamResponse.TeacherTeam) && ((DataFolderTeamResponse.TeacherTeam) data).isSelected()) ? 3 : 4;
    }

    /* renamed from: p */
    public void m45819p(InterfaceC11896b onTeacherDataFolderListener) {
        this.f40836c = onTeacherDataFolderListener;
    }

    public TeacherDataFolderAdapter(Context context, List<TeacherFolderResource> list) {
        this.f40834a = context;
        this.f40835b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof ViewOnClickListenerC11897c) {
            ((ViewOnClickListenerC11897c) holder).m45822k(this.f40835b.get(position));
        }
    }
}
