package com.chaoxing.mobile.course.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.mobile.course.persistence.C11564d0;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.fanzhou.loader.Result;
import de.C32518b;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupCourseTaskViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C11564d0 f41187a;

    /* renamed from: b */
    public MediatorLiveData<Result<Course>> f41188b;

    /* renamed from: c */
    public Course f41189c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.GroupCourseTaskViewModel$a */
    public class C11980a implements Observer<C32518b<Result<Course>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41190a;

        public C11980a(final LiveData val$liveData) {
            this.f41190a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<Course>> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                GroupCourseTaskViewModel.this.f41188b.removeSource(this.f41190a);
                GroupCourseTaskViewModel.this.f41188b.postValue(apiResponse.f125855c);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* renamed from: c */
    public final String m46084c(Course course, List<Knowledge> chapterList) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", course.f23564id);
            jSONObject.put("imageurl", course.imageurl);
            jSONObject.put("name", course.name);
            JSONArray jSONArray = new JSONArray();
            if (chapterList != null && !chapterList.isEmpty()) {
                for (Knowledge knowledge : chapterList) {
                    JSONObject jSONObject2 = new JSONObject();
                    String strM164724W0 = C40492a.m164724W0("", course.f23564id, knowledge.f23564id, 0, 1, "false", "");
                    jSONObject2.put("id", knowledge.f23564id);
                    jSONObject2.put("name", knowledge.name);
                    jSONObject2.put("label", knowledge.label);
                    jSONObject2.put("url", strM164724W0);
                    jSONObject2.put("layer", knowledge.layer);
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("chapterList", jSONArray);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("selectInfo", jSONObject);
            return jSONObject3.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: d */
    public void m46085d(LifecycleOwner owner, InterfaceC22118e callback) {
        LiveData<C32518b<Result<Course>>> liveDataM44391d = this.f41187a.m44391d(owner, callback);
        this.f41188b.addSource(liveDataM44391d, new C11980a(liveDataM44391d));
    }

    /* renamed from: e */
    public MediatorLiveData<Result<Course>> m46086e() {
        return this.f41188b;
    }

    /* renamed from: f */
    public void m46087f(Course course) {
        this.f41189c = course;
    }

    public GroupCourseTaskViewModel(@NonNull Application application) {
        super(application);
        this.f41188b = new MediatorLiveData<>();
        this.f41187a = new C11564d0(application.getApplicationContext());
    }

    /* renamed from: b */
    public LiveData<C32518b<Result>> m46083b(String currentCourseId, String clazzId, Course course, List<Knowledge> chapterList) {
        return this.f41187a.m44390c(currentCourseId, clazzId, m46084c(course, chapterList));
    }
}
