package com.chaoxing.mobile.conferencesw;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.bean.LessonGroup;
import com.chaoxing.mobile.conferencesw.bean.LessonGroupData;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class OnlineCourseGroupAdapter extends RecyclerView.Adapter<C11182b> {

    /* renamed from: a */
    public Context f37839a;

    /* renamed from: b */
    public ArrayList<LessonGroup> f37840b = new ArrayList<>();

    /* renamed from: c */
    public InterfaceC11183c f37841c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseGroupAdapter$a */
    public class C11181a implements Observer<LessonGroupData> {
        public C11181a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LessonGroupData lessonGroupData) {
            LessonGroup next;
            int i11;
            int i12;
            OnlineCourseGroupAdapter.this.f37840b.clear();
            if (lessonGroupData != null && lessonGroupData.getGroups() != null) {
                ArrayList<LessonGroup> groups = lessonGroupData.getGroups();
                ArrayList arrayList = new ArrayList(groups);
                Iterator<LessonGroup> it = groups.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (next.getMoocGroupId() == -1) {
                            break;
                        }
                    }
                }
                if (next != null) {
                    arrayList.remove(next);
                }
                if (C11350s1.m43545A().m43573L() != null) {
                    List list = Collections.EMPTY_LIST;
                    if (next != null) {
                        list = next.puids;
                    }
                    if (list != null) {
                        Iterator it2 = list.iterator();
                        i11 = 0;
                        i12 = 0;
                        while (it2.hasNext()) {
                            UserStatusData userStatusDataM43570I = C11350s1.m43545A().m43570I(Integer.parseInt((String) it2.next()));
                            if (userStatusDataM43570I != null) {
                                if (C11350s1.m43557a0(userStatusDataM43570I.getRole())) {
                                    i11++;
                                } else if (!C11350s1.m43561g0(userStatusDataM43570I.getRole())) {
                                    i12++;
                                }
                            }
                        }
                    } else {
                        i11 = 0;
                        i12 = 0;
                    }
                    if (i11 > 0) {
                        LessonGroup lessonGroup = new LessonGroup(-100L, "助教未进组", i11);
                        lessonGroup.setMoocGroupId(-100L);
                        arrayList.add(lessonGroup);
                    }
                    if (i12 > 0) {
                        LessonGroup lessonGroup2 = new LessonGroup(-101L, "学生未进组", i12);
                        lessonGroup2.setMoocGroupId(-101L);
                        arrayList.add(lessonGroup2);
                    }
                }
                OnlineCourseGroupAdapter.this.f37840b.addAll(arrayList);
            }
            OnlineCourseGroupAdapter.this.notifyDataSetChanged();
            if (OnlineCourseGroupAdapter.this.f37841c != null) {
                OnlineCourseGroupAdapter.this.f37841c.mo42800b0(OnlineCourseGroupAdapter.this.f37840b.isEmpty() ? 8 : 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseGroupAdapter$b */
    public class C11182b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f37843a;

        /* renamed from: b */
        public TextView f37844b;

        /* renamed from: c */
        public LessonGroup f37845c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseGroupAdapter$b$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ LessonGroup f37847a;

            public a(final LessonGroup val$lessonGroup) {
                this.f37847a = val$lessonGroup;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (OnlineCourseGroupAdapter.this.f37841c != null) {
                    OnlineCourseGroupAdapter.this.f37841c.mo42799a0(this.f37847a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C11182b(View view) {
            super(view);
            this.f37843a = (TextView) this.itemView.findViewById(C8207R.id.tv_GroupName);
            this.f37844b = (TextView) this.itemView.findViewById(C8207R.id.tv_num);
        }

        /* renamed from: j */
        public void m42798j(LessonGroup lessonGroup) {
            this.f37845c = lessonGroup;
            this.f37843a.setText(lessonGroup.getGroupName());
            this.f37844b.setText(lessonGroup.getStuNum() + "");
            if (lessonGroup.getGroupId() == 0 || lessonGroup.getMoocGroupId() <= -1) {
                this.itemView.setOnClickListener(null);
                ((RelativeLayout.LayoutParams) this.f37844b.getLayoutParams()).rightMargin = (int) C6514d.m23592a(OnlineCourseGroupAdapter.this.f37839a, 20.0f);
                this.f37844b.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                return;
            }
            ((RelativeLayout.LayoutParams) this.f37844b.getLayoutParams()).rightMargin = (int) C6514d.m23592a(OnlineCourseGroupAdapter.this.f37839a, 0.0f);
            this.f37844b.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.icon_lesson_group_rigth_arrow, 0);
            this.itemView.setOnClickListener(new a(lessonGroup));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.OnlineCourseGroupAdapter$c */
    public interface InterfaceC11183c {
        /* renamed from: a0 */
        void mo42799a0(LessonGroup lessonGroup);

        /* renamed from: b0 */
        void mo42800b0(int visible);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        ArrayList<LessonGroup> arrayList = this.f37840b;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    /* renamed from: q */
    public LessonGroup m42793q(int position) {
        ArrayList<LessonGroup> arrayList = this.f37840b;
        if (arrayList == null) {
            return null;
        }
        return arrayList.get(position);
    }

    /* renamed from: r */
    public void m42794r(@NonNull C11182b holder, int position) {
        holder.m42798j(this.f37840b.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public C11182b onCreateViewHolder(ViewGroup parent, int viewType) {
        return new C11182b(LayoutInflater.from(this.f37839a).inflate(C8207R.layout.activity_lesson_group_item, (ViewGroup) null));
    }

    /* renamed from: t */
    public void m42796t(InterfaceC11183c onGroupAdapterListener) {
        this.f37841c = onGroupAdapterListener;
    }

    public OnlineCourseGroupAdapter(Context context) {
        this.f37839a = context;
        LessonOnlineManager.m41732W3(context).m42044b4().observe((LifecycleOwner) this.f37839a, new C11181a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m42794r((C11182b) holder, position);
    }
}
