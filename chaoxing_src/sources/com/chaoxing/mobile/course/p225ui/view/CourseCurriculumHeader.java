package com.chaoxing.mobile.course.p225ui.view;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.StringUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.Curriculum;
import com.chaoxing.mobile.course.p225ui.adapter.CurriculumListAdapter;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import es.C32898p;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import ne.C37913i;
import org.json.JSONObject;
import p011aa.C0117a;
import p678j9.C35095f;
import p678j9.C35109t;
import p684jg.InterfaceC35144c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseCurriculumHeader extends ConstraintLayout {

    /* renamed from: A */
    public TextView f40972A;

    /* renamed from: B */
    public TextView f40973B;

    /* renamed from: C */
    public Curriculum f40974C;

    /* renamed from: D */
    public boolean f40975D;

    /* renamed from: E */
    public View f40976E;

    /* renamed from: F */
    public View f40977F;

    /* renamed from: G */
    public View f40978G;

    /* renamed from: H */
    public TextView f40979H;

    /* renamed from: I */
    public TextView f40980I;

    /* renamed from: J */
    public TextView f40981J;

    /* renamed from: K */
    public TextView f40982K;

    /* renamed from: L */
    public View f40983L;

    /* renamed from: M */
    public View f40984M;

    /* renamed from: N */
    public TextView f40985N;

    /* renamed from: O */
    public TextView f40986O;

    /* renamed from: P */
    public TextView f40987P;

    /* renamed from: Q */
    public TextView f40988Q;

    /* renamed from: R */
    public RecyclerView f40989R;

    /* renamed from: S */
    public List<Curriculum.CustomItem> f40990S;

    /* renamed from: T */
    public CurriculumListAdapter f40991T;

    /* renamed from: U */
    public CurriculumListAdapter.InterfaceC11878h f40992U;

    /* renamed from: V */
    public View.OnClickListener f40993V;

    /* renamed from: a */
    public View f40994a;

    /* renamed from: b */
    public InterfaceC11941d f40995b;

    /* renamed from: c */
    public View f40996c;

    /* renamed from: d */
    public TextView f40997d;

    /* renamed from: e */
    public View f40998e;

    /* renamed from: f */
    public TextView f40999f;

    /* renamed from: g */
    public View f41000g;

    /* renamed from: h */
    public TextView f41001h;

    /* renamed from: i */
    public View f41002i;

    /* renamed from: j */
    public TextView f41003j;

    /* renamed from: k */
    public TextView f41004k;

    /* renamed from: l */
    public View f41005l;

    /* renamed from: m */
    public TextView f41006m;

    /* renamed from: n */
    public View f41007n;

    /* renamed from: o */
    public TextView f41008o;

    /* renamed from: p */
    public TextView f41009p;

    /* renamed from: q */
    public TextView f41010q;

    /* renamed from: r */
    public View f41011r;

    /* renamed from: s */
    public TextView f41012s;

    /* renamed from: t */
    public View f41013t;

    /* renamed from: u */
    public TextView f41014u;

    /* renamed from: v */
    public TextView f41015v;

    /* renamed from: w */
    public TextView f41016w;

    /* renamed from: x */
    public TextView f41017x;

    /* renamed from: y */
    public View f41018y;

    /* renamed from: z */
    public View f41019z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.view.CourseCurriculumHeader$a */
    public class C11938a implements CurriculumListAdapter.InterfaceC11878h {
        public C11938a() {
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.CurriculumListAdapter.InterfaceC11878h
        /* renamed from: a */
        public void mo45775a(Curriculum.CustomItem item, boolean isChecked) {
            if (item.getRightContent().getAccessory() != null && !StringUtils.isEmpty(item.getRightContent().getAccessory().getAction())) {
                CourseCurriculumHeader.this.m45880d(isChecked, item, item.getRightContent().getAccessory().getAction(), item.getRightContent().getAccessory().getExtraData());
            }
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.CurriculumListAdapter.InterfaceC11878h
        /* renamed from: b */
        public void mo45776b(Curriculum.CustomItem item) {
            if (item.getRightContent().getAccessory() != null && item.getRightContent().getAccessory().getOpenState() == 1) {
                C37913i.m155997r(CourseCurriculumHeader.this.getContext(), item.getRightContent().getAccessory().getAttachment());
            }
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.CurriculumListAdapter.InterfaceC11878h
        /* renamed from: c */
        public void mo45777c(Curriculum.CustomItem item) {
            if (item.getRightContent().getClick() == 1 && item.getRightContent().getAttachment() != null) {
                C37913i.m155997r(CourseCurriculumHeader.this.getContext(), item.getRightContent().getAttachment());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.view.CourseCurriculumHeader$b */
    public class C11939b implements Observer<C35109t<ResponseData2>> {

        /* renamed from: a */
        public final /* synthetic */ Curriculum.CustomItem f41021a;

        /* renamed from: b */
        public final /* synthetic */ boolean f41022b;

        public C11939b(final Curriculum.CustomItem val$item, final boolean val$isChecked) {
            this.f41021a = val$item;
            this.f41022b = val$isChecked;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<ResponseData2> c35109t) {
            if (c35109t.isSuccessful() && c35109t.m139286g().getResult() == 1) {
                C6518a.m23606k(CourseCurriculumHeader.this.getContext(), c35109t.m139286g().getMsg()).m23623s();
                this.f41021a.getRightContent().getAccessory().setOpenState(this.f41022b ? 1 : 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.view.CourseCurriculumHeader$c */
    public class ViewOnClickListenerC11940c implements View.OnClickListener {
        public ViewOnClickListenerC11940c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33960f.m137134j(1000L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            int id2 = v11.getId();
            if (id2 == C8207R.id.teacher_tv_course) {
                if (!C33960f.m137127c(CourseCurriculumHeader.this.f40974C.getCourseId()) && CourseCurriculumHeader.this.f40995b != null) {
                    CourseCurriculumHeader.this.f40995b.mo26806e();
                }
            } else if (id2 == C8207R.id.teacher_tv_class) {
                if (CourseCurriculumHeader.this.f40974C != null && !C33960f.m137127c(CourseCurriculumHeader.this.f40974C.getClassId()) && CourseCurriculumHeader.this.f40995b != null) {
                    CourseCurriculumHeader.this.f40995b.mo26809h();
                }
            } else if (id2 == C8207R.id.teacher_tv_teach_plan) {
                if (CourseCurriculumHeader.this.f40974C != null) {
                    if (C33960f.m137127c(CourseCurriculumHeader.this.f40974C.getTeachPlanPPT()) && C33960f.m137127c(CourseCurriculumHeader.this.f40974C.getTeachPlanId())) {
                        if (CourseCurriculumHeader.this.f40995b != null) {
                            CourseCurriculumHeader.this.f40995b.mo26816o();
                        }
                    } else if (CourseCurriculumHeader.this.f40995b != null) {
                        CourseCurriculumHeader.this.f40995b.mo26815n();
                    }
                }
            } else if (id2 == C8207R.id.teacher_tv_location_room) {
                if (CourseCurriculumHeader.this.f40974C != null && C33960f.m137127c(CourseCurriculumHeader.this.f40974C.getLocation()) && C33960f.m137127c(CourseCurriculumHeader.this.f40974C.getOnlineLocation()) && C33960f.m137127c(CourseCurriculumHeader.this.f40974C.getOnlineLocationUrl()) && CourseCurriculumHeader.this.f40995b != null) {
                    CourseCurriculumHeader.this.f40995b.mo26811j();
                }
            } else if (id2 == C8207R.id.teacher_tv_location_room_online) {
                if (CourseCurriculumHeader.this.f40974C != null && !C33960f.m137127c(CourseCurriculumHeader.this.f40974C.getOnlineLocation()) && CourseCurriculumHeader.this.f40995b != null) {
                    CourseCurriculumHeader.this.f40995b.mo26808g();
                }
            } else if (id2 == C8207R.id.teacher_tv_teacher_note) {
                if (CourseCurriculumHeader.this.f40974C != null) {
                    if (C0117a.m582d(CourseCurriculumHeader.this.f40974C.getCourseNoteCid()) && C0117a.m582d(CourseCurriculumHeader.this.f40974C.getUnitNoteUrl())) {
                        if (CourseCurriculumHeader.this.f40995b != null) {
                            CourseCurriculumHeader.this.f40995b.mo26817p();
                        }
                    } else if (CourseCurriculumHeader.this.f40995b != null) {
                        CourseCurriculumHeader.this.f40995b.mo26812k();
                    }
                }
            } else if (id2 == C8207R.id.student_tv_location_room) {
                if (CourseCurriculumHeader.this.f40974C != null && C33960f.m137127c(CourseCurriculumHeader.this.f40974C.getLocation()) && C33960f.m137127c(CourseCurriculumHeader.this.f40974C.getOnlineLocation()) && C33960f.m137127c(CourseCurriculumHeader.this.f40974C.getOnlineLocationUrl()) && CourseCurriculumHeader.this.f40995b != null) {
                    CourseCurriculumHeader.this.f40995b.mo26811j();
                }
            } else if (id2 == C8207R.id.student_tv_location_room_online) {
                if (CourseCurriculumHeader.this.f40974C != null && CourseCurriculumHeader.this.f40995b != null) {
                    CourseCurriculumHeader.this.f40995b.mo26808g();
                }
            } else if (id2 == C8207R.id.student_tv_study_note) {
                if (CourseCurriculumHeader.this.f40974C != null) {
                    if (C33960f.m137127c(CourseCurriculumHeader.this.f40974C.getCourseNoteCid()) && C33960f.m137127c(CourseCurriculumHeader.this.f40974C.getUnitNoteUrl())) {
                        if (CourseCurriculumHeader.this.f40995b != null) {
                            CourseCurriculumHeader.this.f40995b.mo26805d();
                        }
                    } else if (CourseCurriculumHeader.this.f40995b != null) {
                        CourseCurriculumHeader.this.f40995b.mo26812k();
                    }
                }
            } else if (id2 == C8207R.id.attend_view) {
                if (CourseCurriculumHeader.this.f40995b != null) {
                    CourseCurriculumHeader.this.f40995b.mo26803b();
                }
            } else if (id2 != C8207R.id.button_punch && id2 != C8207R.id.button_punch_stu) {
                if (id2 != C8207R.id.student_tv_zhibo && id2 != C8207R.id.teacher_tv_zhibo) {
                    if (id2 != C8207R.id.student_tv_zhibo_live_description && id2 != C8207R.id.teacher_tv_zhibo_live_description) {
                        if ((id2 == C8207R.id.student_tv_platform_description || id2 == C8207R.id.teacher_tv_platform_description) && CourseCurriculumHeader.this.f40995b != null) {
                            CourseCurriculumHeader.this.f40995b.mo26807f();
                        }
                    } else if (CourseCurriculumHeader.this.f40995b != null) {
                        CourseCurriculumHeader.this.f40995b.mo26814m();
                    }
                } else if (CourseCurriculumHeader.this.f40995b != null) {
                    CourseCurriculumHeader.this.f40995b.mo26810i();
                }
            } else if (CourseCurriculumHeader.this.f40995b != null) {
                CourseCurriculumHeader.this.f40995b.mo26813l();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.view.CourseCurriculumHeader$d */
    public interface InterfaceC11941d {
        /* renamed from: a */
        void mo26802a();

        /* renamed from: b */
        void mo26803b();

        /* renamed from: c */
        void mo26804c();

        /* renamed from: d */
        void mo26805d();

        /* renamed from: e */
        void mo26806e();

        /* renamed from: f */
        void mo26807f();

        /* renamed from: g */
        void mo26808g();

        /* renamed from: h */
        void mo26809h();

        /* renamed from: i */
        void mo26810i();

        /* renamed from: j */
        void mo26811j();

        /* renamed from: k */
        void mo26812k();

        /* renamed from: l */
        void mo26813l();

        /* renamed from: m */
        void mo26814m();

        /* renamed from: n */
        void mo26815n();

        /* renamed from: o */
        void mo26816o();

        /* renamed from: p */
        void mo26817p();
    }

    public CourseCurriculumHeader(Context context) {
        this(context, null);
    }

    public CourseCurriculumHeader(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: d */
    public final void m45880d(boolean isChecked, Curriculum.CustomItem item, String action, String extraData) {
        try {
            HashMap<String, String> map = new HashMap<>();
            map.put("action", action);
            map.put("openState", isChecked ? "1" : "0");
            JSONObject jSONObject = new JSONObject(extraData);
            if (jSONObject.keys().hasNext()) {
                map.put((String) jSONObject.keys().next(), jSONObject.optString((String) jSONObject.keys().next()));
            }
            ((InterfaceC35144c) C35095f.m139223e("https://ke.chaoxing.com/").m140461n(C32898p.m133724f()).m140462o(InterfaceC35144c.class)).m139433t(map).observe((LifecycleOwner) getContext(), new C11939b(item, isChecked));
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: f */
    public void m45881f(Curriculum curriculum, boolean isTeacher) {
        Curriculum curriculum2;
        if (curriculum == null) {
            return;
        }
        if (C33960f.m137127c(curriculum.getEditUrl()) && (curriculum2 = this.f40974C) != null) {
            curriculum.setEditUrl(curriculum2.getEditUrl());
        }
        this.f40974C = curriculum;
        this.f40975D = isTeacher;
        if (curriculum.getCustomList() != null) {
            this.f40990S.clear();
            this.f40990S.addAll(curriculum.getCustomList());
            this.f40991T.notifyDataSetChanged();
        }
        this.f40996c.setVisibility(isTeacher ? 8 : 0);
        this.f41007n.setVisibility(isTeacher ? 0 : 8);
        if (!isTeacher) {
            this.f40997d.setText(curriculum.getCourseName());
            this.f40999f.setText(curriculum.getTeacherName());
            this.f41001h.setText(curriculum.getWeeks());
            if (C33960f.m137127c(curriculum.getWeeks())) {
                this.f41000g.setVisibility(8);
            } else {
                this.f41000g.setVisibility(0);
            }
            this.f41000g.setVisibility(8);
            if (curriculum.getClassRoomLive() != null) {
                if (curriculum.getClassRoomLive().getLiveButton() == null || C33960f.m137127c(curriculum.getClassRoomLive().getLiveButton().getTitle())) {
                    this.f40977F.setVisibility(8);
                } else {
                    this.f40977F.setVisibility(0);
                    this.f40979H.setText(curriculum.getClassRoomLive().getLiveButton().getTitle());
                    if (!C33960f.m137127c(curriculum.getClassRoomLive().getLiveButton().getDescription())) {
                        this.f40980I.setText(curriculum.getClassRoomLive().getLiveButton().getDescription());
                    }
                }
                if (curriculum.getClassRoomLive().getLivePlatform() == null || C33960f.m137127c(curriculum.getClassRoomLive().getLivePlatform().getTitle())) {
                    this.f40982K.setVisibility(8);
                    this.f40981J.setVisibility(8);
                    this.f40978G.setVisibility(8);
                } else {
                    this.f40978G.setVisibility(0);
                    this.f40981J.setVisibility(0);
                    this.f40981J.setText(curriculum.getClassRoomLive().getLivePlatform().getTitle());
                    if (C33960f.m137127c(curriculum.getClassRoomLive().getLivePlatform().getDescription())) {
                        this.f40982K.setVisibility(8);
                    } else {
                        this.f40982K.setVisibility(0);
                        this.f40982K.setText(curriculum.getClassRoomLive().getLivePlatform().getDescription());
                        if (C33960f.m137137m(curriculum.getClassRoomLive().getLivePlatform().getWebUrl())) {
                            this.f40982K.setOnClickListener(this.f40993V);
                            this.f40982K.setTextColor(Color.parseColor("#FF0099FF"));
                        }
                    }
                }
            } else {
                this.f40977F.setVisibility(8);
                this.f40978G.setVisibility(8);
            }
            this.f41003j.setText(curriculum.getLocation());
            if (!C33960f.m137127c(curriculum.getOnlineLocation())) {
                this.f41004k.setText(curriculum.getOnlineLocation());
            } else if (C33960f.m137127c(curriculum.getOnlineLocationUrl())) {
                this.f41004k.setText((CharSequence) null);
            } else {
                this.f41004k.setText(C8207R.string.curriculum_online_study);
            }
            if (C33960f.m137127c(curriculum.getLocation()) && C33960f.m137127c(curriculum.getOnlineLocation()) && C33960f.m137127c(this.f40974C.getOnlineLocationUrl())) {
                this.f41003j.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_right_arrow, 0);
                this.f41003j.setVisibility(0);
                this.f41004k.setVisibility(8);
            } else {
                this.f41003j.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                if (C33960f.m137127c(curriculum.getLocation())) {
                    this.f41003j.setVisibility(8);
                } else {
                    this.f41003j.setVisibility(0);
                }
                if (C33960f.m137127c(curriculum.getOnlineLocation()) && C33960f.m137127c(curriculum.getOnlineLocationUrl())) {
                    this.f41004k.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                    this.f41004k.setVisibility(8);
                } else {
                    this.f41004k.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.ic_class_room_logo, 0, 0, 0);
                    this.f41004k.setVisibility(0);
                }
            }
            if (C33960f.m137137m(curriculum.getCourseNoteTitle()) && (C33960f.m137127c(curriculum.getCourseNoteCid()) || C33960f.m137137m(curriculum.getUnitNoteUrl()))) {
                this.f41006m.setText(curriculum.getCourseNoteTitle());
                this.f41006m.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            } else {
                this.f41006m.setText((CharSequence) null);
                this.f41006m.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_right_arrow, 0);
            }
            if (curriculum.getShowPunchButton() == 1) {
                this.f41010q.setVisibility(0);
                this.f41010q.setText(curriculum.getPunchButton() != null ? curriculum.getPunchButton().getText() : "");
            } else {
                this.f41010q.setVisibility(8);
            }
            setStuZhiBo(curriculum);
            return;
        }
        this.f41008o.setText(curriculum.getCourseName());
        this.f41012s.setText(curriculum.getClassName());
        if (C33960f.m137127c(curriculum.getClassId())) {
            this.f41012s.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_right_arrow, 0);
        } else {
            this.f41012s.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        this.f41014u.setText(curriculum.getTeachPlanName());
        if (C33960f.m137127c(curriculum.getTeachPlanPPT()) && C33960f.m137127c(curriculum.getTeachPlanId())) {
            this.f41014u.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_right_arrow, 0);
        } else {
            this.f41014u.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        this.f41015v.setText(curriculum.getLocation());
        if (!C33960f.m137127c(curriculum.getOnlineLocation())) {
            this.f41016w.setText(curriculum.getOnlineLocation());
        } else if (C33960f.m137127c(curriculum.getOnlineLocationUrl())) {
            this.f41016w.setText((CharSequence) null);
        } else {
            this.f41016w.setText(C8207R.string.curriculum_online_teach);
        }
        if (C33960f.m137127c(curriculum.getLocation()) && C33960f.m137127c(curriculum.getOnlineLocation()) && C33960f.m137127c(curriculum.getOnlineLocationUrl())) {
            this.f41015v.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_right_arrow, 0);
            this.f41015v.setVisibility(0);
            this.f41016w.setVisibility(8);
        } else {
            this.f41015v.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            if (C33960f.m137127c(curriculum.getLocation())) {
                this.f41015v.setVisibility(8);
            } else {
                this.f41015v.setVisibility(0);
            }
            if (C33960f.m137127c(curriculum.getOnlineLocation()) && C33960f.m137127c(curriculum.getOnlineLocationUrl())) {
                this.f41016w.setVisibility(8);
                this.f41016w.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            } else {
                this.f41016w.setVisibility(0);
                this.f41016w.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.ic_class_room_logo, 0, 0, 0);
            }
        }
        if (!C33960f.m137127c(curriculum.getCourseNoteTitle()) || (TextUtils.isEmpty(curriculum.getCourseNoteCid()) && TextUtils.isEmpty(curriculum.getUnitNoteUrl()))) {
            this.f41017x.setText(curriculum.getCourseNoteTitle());
            this.f41017x.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            this.f41017x.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_right_arrow, 0);
        }
        if (C33960f.m137137m(curriculum.getAttendanceUrl())) {
            this.f40976E.setVisibility(0);
        } else {
            this.f40976E.setVisibility(8);
        }
        if (curriculum.getShowPunchButton() == 1) {
            this.f41009p.setVisibility(0);
            this.f41009p.setText(curriculum.getPunchButton() != null ? curriculum.getPunchButton().getText() : "");
        } else {
            this.f41009p.setVisibility(8);
        }
        if (curriculum.getClassRoomLive() != null) {
            if (curriculum.getClassRoomLive().getLiveButton() == null || C33960f.m137127c(curriculum.getClassRoomLive().getLiveButton().getTitle())) {
                this.f40983L.setVisibility(8);
            } else {
                this.f40983L.setVisibility(0);
                this.f40985N.setText(curriculum.getClassRoomLive().getLiveButton().getTitle());
                if (!C33960f.m137127c(curriculum.getClassRoomLive().getLiveButton().getDescription())) {
                    this.f40986O.setText(curriculum.getClassRoomLive().getLiveButton().getDescription());
                }
                if (C0117a.m583e(curriculum.getClassRoomLive().getLiveButton().getWebUrl())) {
                    this.f40986O.setTextColor(ContextCompat.getColor(getContext(), C25727R.color.color_666666));
                } else {
                    this.f40986O.setTextColor(ContextCompat.getColor(getContext(), C8207R.color.chaoxing_blue));
                }
            }
            if (curriculum.getClassRoomLive().getLivePlatform() == null || C33960f.m137127c(curriculum.getClassRoomLive().getLivePlatform().getTitle())) {
                this.f40988Q.setVisibility(8);
                this.f40987P.setVisibility(8);
                this.f40984M.setVisibility(8);
            } else {
                this.f40984M.setVisibility(0);
                this.f40987P.setVisibility(0);
                this.f40987P.setText(curriculum.getClassRoomLive().getLivePlatform().getTitle());
                if (C33960f.m137127c(curriculum.getClassRoomLive().getLivePlatform().getDescription())) {
                    this.f40988Q.setVisibility(8);
                } else {
                    this.f40988Q.setVisibility(0);
                    this.f40988Q.setText(curriculum.getClassRoomLive().getLivePlatform().getDescription());
                    if (C33960f.m137137m(curriculum.getClassRoomLive().getLivePlatform().getWebUrl())) {
                        this.f40988Q.setOnClickListener(this.f40993V);
                        this.f40988Q.setTextColor(Color.parseColor("#FF0099FF"));
                    }
                }
            }
        } else {
            this.f40983L.setVisibility(8);
            this.f40984M.setVisibility(8);
        }
        setTeaZhiBo(curriculum);
    }

    /* renamed from: g */
    public boolean m45882g() {
        return this.f40975D;
    }

    public Curriculum getCurriculum() {
        return this.f40974C;
    }

    /* renamed from: h */
    public final void m45883h() {
        this.f40989R.setLayoutManager(new LinearLayoutManager(getContext()));
        CurriculumListAdapter curriculumListAdapter = new CurriculumListAdapter(this.f40990S);
        this.f40991T = curriculumListAdapter;
        curriculumListAdapter.m45769o(this.f40992U);
        this.f40989R.setAdapter(this.f40991T);
    }

    public void setNoteTitleClickable(boolean clickable) {
        this.f41017x.setClickable(clickable);
    }

    public void setOnOptionListener(InterfaceC11941d onOptionListener) {
        this.f40995b = onOptionListener;
    }

    public void setTeachPlanClickable(boolean clickable) {
        this.f41014u.setClickable(clickable);
    }

    public CourseCurriculumHeader(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f40990S = new ArrayList();
        this.f40992U = new C11938a();
        this.f40993V = new ViewOnClickListenerC11940c();
        m45879e();
    }

    /* renamed from: e */
    private void m45879e() {
        this.f40994a = View.inflate(getContext(), C8207R.layout.course_curriculum_header, this);
        View viewFindViewById = findViewById(C8207R.id.student_header);
        this.f40996c = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f40997d = (TextView) findViewById(C8207R.id.student_tv_course);
        this.f40998e = findViewById(C8207R.id.student_teacher);
        this.f40999f = (TextView) findViewById(C8207R.id.student_tv_teacher);
        this.f41000g = findViewById(C8207R.id.student_time);
        this.f41001h = (TextView) findViewById(C8207R.id.student_tv_time);
        this.f41002i = findViewById(C8207R.id.student_location_room);
        TextView textView = (TextView) findViewById(C8207R.id.student_tv_location_room);
        this.f41003j = textView;
        textView.setOnClickListener(this.f40993V);
        TextView textView2 = (TextView) findViewById(C8207R.id.student_tv_location_room_online);
        this.f41004k = textView2;
        textView2.setOnClickListener(this.f40993V);
        this.f41005l = findViewById(C8207R.id.student_study_note);
        TextView textView3 = (TextView) findViewById(C8207R.id.student_tv_study_note);
        this.f41006m = textView3;
        textView3.setOnClickListener(this.f40993V);
        View viewFindViewById2 = findViewById(C8207R.id.teacher_header);
        this.f41007n = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        TextView textView4 = (TextView) findViewById(C8207R.id.teacher_tv_course);
        this.f41008o = textView4;
        textView4.setOnClickListener(this.f40993V);
        TextView textView5 = (TextView) findViewById(C8207R.id.button_punch);
        this.f41009p = textView5;
        textView5.setOnClickListener(this.f40993V);
        TextView textView6 = (TextView) findViewById(C8207R.id.button_punch_stu);
        this.f41010q = textView6;
        textView6.setOnClickListener(this.f40993V);
        this.f41011r = findViewById(C8207R.id.teacher_class);
        TextView textView7 = (TextView) findViewById(C8207R.id.teacher_tv_class);
        this.f41012s = textView7;
        textView7.setOnClickListener(this.f40993V);
        this.f41013t = findViewById(C8207R.id.teacher_teach_plan);
        TextView textView8 = (TextView) findViewById(C8207R.id.teacher_tv_teach_plan);
        this.f41014u = textView8;
        textView8.setOnClickListener(this.f40993V);
        TextView textView9 = (TextView) findViewById(C8207R.id.teacher_tv_location_room);
        this.f41015v = textView9;
        textView9.setOnClickListener(this.f40993V);
        TextView textView10 = (TextView) findViewById(C8207R.id.teacher_tv_location_room_online);
        this.f41016w = textView10;
        textView10.setOnClickListener(this.f40993V);
        TextView textView11 = (TextView) findViewById(C8207R.id.teacher_tv_teacher_note);
        this.f41017x = textView11;
        textView11.setOnClickListener(this.f40993V);
        this.f41018y = findViewById(C8207R.id.student_view_zhibo);
        this.f41019z = findViewById(C8207R.id.teacher_view_zhibo);
        this.f40972A = (TextView) findViewById(C8207R.id.student_tv_zhibo);
        this.f40973B = (TextView) findViewById(C8207R.id.teacher_tv_zhibo);
        this.f40972A.setOnClickListener(this.f40993V);
        this.f40973B.setOnClickListener(this.f40993V);
        View viewFindViewById3 = this.f40994a.findViewById(C8207R.id.attend_view);
        this.f40976E = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this.f40993V);
        this.f40977F = findViewById(C8207R.id.student_view_zhibo_live);
        this.f40978G = findViewById(C8207R.id.student_view_platform);
        this.f40979H = (TextView) findViewById(C8207R.id.student_tv_zhibo_live_title);
        TextView textView12 = (TextView) findViewById(C8207R.id.student_tv_zhibo_live_description);
        this.f40980I = textView12;
        textView12.setOnClickListener(this.f40993V);
        this.f40981J = (TextView) findViewById(C8207R.id.student_tv_platform_title);
        this.f40982K = (TextView) findViewById(C8207R.id.student_tv_platform_description);
        this.f40983L = findViewById(C8207R.id.teacher_view_zhibo_live);
        this.f40984M = findViewById(C8207R.id.teacher_view_platform);
        this.f40985N = (TextView) findViewById(C8207R.id.teacher_tv_zhibo_live_title);
        this.f40986O = (TextView) findViewById(C8207R.id.teacher_tv_zhibo_live_description);
        this.f40987P = (TextView) findViewById(C8207R.id.teacher_tv_platform_title);
        this.f40988Q = (TextView) findViewById(C8207R.id.teacher_tv_platform_description);
        this.f40986O.setOnClickListener(this.f40993V);
        this.f40989R = (RecyclerView) findViewById(C8207R.id.custom_list);
        m45883h();
    }

    private void setStuZhiBo(Curriculum curriculum) {
        if (curriculum.getShowZhiBoButton() == 1) {
            this.f41018y.setVisibility(0);
            if (curriculum.getZhiBoButton() != null) {
                int code = curriculum.getZhiBoButton().getCode();
                if (code != -1) {
                    if (code != 0) {
                        if (code != 1) {
                            if (code != 3) {
                                this.f40972A.setText("");
                                this.f40972A.setTextColor(ContextCompat.getColor(getContext(), C8207R.color.color_cccccc));
                                return;
                            } else {
                                this.f40972A.setText("观看回看");
                                this.f40972A.setTextColor(ContextCompat.getColor(getContext(), C8207R.color.chaoxing_blue));
                                return;
                            }
                        }
                        this.f40972A.setText("观看直播");
                        this.f40972A.setTextColor(ContextCompat.getColor(getContext(), C8207R.color.chaoxing_blue));
                        return;
                    }
                    this.f40972A.setText("未开始");
                    this.f40972A.setTextColor(ContextCompat.getColor(getContext(), C8207R.color.color_cccccc));
                    return;
                }
                this.f40972A.setText("无回放");
                this.f40972A.setTextColor(ContextCompat.getColor(getContext(), C8207R.color.color_cccccc));
                return;
            }
            return;
        }
        this.f41018y.setVisibility(8);
    }

    private void setTeaZhiBo(Curriculum curriculum) {
        if (curriculum.getShowZhiBoButton() == 1) {
            this.f41019z.setVisibility(0);
            if (curriculum.getZhiBoButton() != null) {
                int code = curriculum.getZhiBoButton().getCode();
                if (code != -1) {
                    if (code != 0) {
                        if (code != 1) {
                            if (code != 3) {
                                this.f40973B.setText("");
                                this.f40973B.setTextColor(ContextCompat.getColor(getContext(), C8207R.color.color_cccccc));
                                return;
                            } else {
                                this.f40973B.setText("观看回看");
                                this.f40973B.setTextColor(ContextCompat.getColor(getContext(), C8207R.color.chaoxing_blue));
                                return;
                            }
                        }
                        this.f40973B.setText("观看直播");
                        this.f40973B.setTextColor(ContextCompat.getColor(getContext(), C8207R.color.chaoxing_blue));
                        return;
                    }
                    this.f40973B.setText("未开始");
                    this.f40973B.setTextColor(ContextCompat.getColor(getContext(), C8207R.color.color_cccccc));
                    return;
                }
                this.f40973B.setText("无回放");
                this.f40973B.setTextColor(ContextCompat.getColor(getContext(), C8207R.color.color_cccccc));
                return;
            }
            return;
        }
        this.f41019z.setVisibility(8);
    }
}
