package com.chaoxing.mobile.personalinfo.dynamic;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.personalinfo.dynamic.SubjectListFragment;
import com.chaoxing.mobile.personalinfo.dynamic.module.Subject;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p1160zk.C41945b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SubjectListViewModel extends AndroidViewModel {

    /* renamed from: f */
    public static final int f74979f = 20;

    /* renamed from: a */
    public C41945b f74980a;

    /* renamed from: b */
    public SubjectListFragment.Params f74981b;

    /* renamed from: c */
    public int f74982c;

    /* renamed from: d */
    public int f74983d;

    /* renamed from: e */
    public List<Subject> f74984e;

    /* renamed from: b */
    public SubjectListFragment.Params m80491b() {
        return this.f74981b;
    }

    /* renamed from: c */
    public List<Subject> m80492c() {
        return this.f74984e;
    }

    /* renamed from: d */
    public boolean m80493d() {
        int i11 = this.f74983d;
        return i11 == -1 || this.f74982c < i11;
    }

    /* renamed from: e */
    public LiveData<C32518b<DataModel<List<Subject>>>> m80494e() {
        return this.f74980a.m169831c(this.f74981b.puid, this.f74982c, 20);
    }

    /* renamed from: g */
    public void m80496g(SubjectListFragment.Params params) {
        this.f74981b = params;
    }

    /* renamed from: h */
    public void m80497h(int totalCount) {
        this.f74983d = totalCount;
    }

    public SubjectListViewModel(@NonNull Application application) {
        super(application);
        this.f74980a = new C41945b();
        this.f74982c = 0;
        this.f74983d = -1;
        this.f74984e = new ArrayList();
    }

    /* renamed from: a */
    public int m80490a(List<Subject> subjects) {
        int i11 = 0;
        for (Subject subject : subjects) {
            Iterator<Subject> it = this.f74984e.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Objects.equals(subject.getId(), it.next().getId())) {
                        break;
                    }
                } else {
                    this.f74984e.add(subject);
                    i11++;
                    break;
                }
            }
        }
        this.f74982c += subjects.size();
        return i11;
    }

    /* renamed from: f */
    public void m80495f(Fragment fragment, Subject subject) {
    }
}
