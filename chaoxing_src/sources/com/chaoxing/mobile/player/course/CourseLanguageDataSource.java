package com.chaoxing.mobile.player.course;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.player.course.model.C20570b;
import com.chaoxing.videoplayer.model.LanguageData;
import com.chaoxing.videoplayer.model.LanguageItem;
import com.chaoxing.videoplayer.view.LanguageListView;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import nf.C37949f;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CourseLanguageDataSource extends LanguageListView.AbstractC25035b {

    /* renamed from: b */
    public MediatorLiveData<LanguageData> f75210b = new MediatorLiveData<>();

    /* renamed from: c */
    public LifecycleOwner f75211c;

    /* renamed from: d */
    public CourseVideoPlayer f75212d;

    /* renamed from: e */
    public String f75213e;

    /* renamed from: f */
    public int f75214f;

    /* renamed from: g */
    public LanguageData f75215g;

    /* renamed from: k */
    public void m80802k() {
        this.f75211c = null;
        this.f75212d = null;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.CourseLanguageDataSource$a */
    public static class C20406a {

        /* renamed from: a */
        public int f75217a;

        /* renamed from: b */
        public CloudObject f75218b;

        public C20406a(int state, CloudObject cloudObject) {
            this.f75217a = state;
            this.f75218b = cloudObject;
        }
    }

    @Override // com.chaoxing.videoplayer.view.LanguageListView.AbstractC25035b
    /* renamed from: b */
    public LiveData<LanguageData> mo80795b() {
        return this.f75210b;
    }

    @Override // com.chaoxing.videoplayer.view.LanguageListView.AbstractC25035b
    /* renamed from: c */
    public void mo80796c(LanguageListView languageListView, final LanguageItem languageItem) {
        this.f95472a = languageItem;
        if (languageItem == null) {
            return;
        }
        if (languageItem.getItemType_().f152558a == 1) {
            m80797f();
            return;
        }
        if (!m80800i(languageItem)) {
            if (languageItem.getExtObj() instanceof C20406a) {
                m80801j(((C20406a) languageItem.getExtObj()).f75218b);
            }
        } else {
            languageItem.setExtObj(new C20406a(0, null));
            if (TextUtils.isEmpty(languageItem.getSrtObjectId())) {
                return;
            }
            C37949f.m156301f().m156304d("", languageItem.getSrtObjectId()).observe(this.f75211c, new Observer() { // from class: com.chaoxing.mobile.player.course.b
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    CourseLanguageDataSource.m80793d(this.f75559a, languageItem, (C32518b) obj);
                }
            });
        }
    }

    /* renamed from: f */
    public final void m80797f() {
        CourseVideoPlayer courseVideoPlayer = this.f75212d;
        if (courseVideoPlayer != null) {
            if (C33960f.m137127c(courseVideoPlayer.getDefaultSubTitlesUrl())) {
                this.f75212d.m102516C2();
            } else {
                CourseVideoPlayer courseVideoPlayer2 = this.f75212d;
                courseVideoPlayer2.m102262V0(courseVideoPlayer2.getDefaultSubTitlesUrl());
            }
        }
    }

    /* renamed from: g */
    public final LanguageData m80798g(LanguageData data) {
        if (data != null && data.getResult() == 1 && data.getData() != null) {
            List<LanguageItem> data2 = data.getData();
            ArrayList arrayList = new ArrayList();
            for (LanguageItem languageItem : data2) {
                if ("success".equals(languageItem.getStatus())) {
                    arrayList.add(languageItem);
                }
            }
            data.setData(arrayList);
        }
        return data;
    }

    /* renamed from: h */
    public void m80799h() {
        if (!C33960f.m137137m(this.f75213e) || this.f75214f != 0) {
            this.f75210b.postValue(this.f75215g);
            return;
        }
        this.f75215g = null;
        this.f95472a = null;
        this.f75214f = 1;
        new C20570b().m81433j(this.f75213e).observe(this.f75211c, new Observer() { // from class: com.chaoxing.mobile.player.course.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CourseLanguageDataSource.m80794e(this.f75561a, (C32518b) obj);
            }
        });
    }

    /* renamed from: j */
    public final void m80801j(CloudObject cloudObject) {
        if (this.f75212d == null || cloudObject == null || !C33960f.m137137m(cloudObject.getDownload())) {
            return;
        }
        this.f75212d.m102264W0(cloudObject.getDownload(), cloudObject.getFilename());
    }

    /* renamed from: l */
    public void m80803l(LanguageData mLanguageData) {
        this.f75215g = mLanguageData;
    }

    public CourseLanguageDataSource(LifecycleOwner owner, CourseVideoPlayer player, String objectId) {
        this.f75211c = owner;
        this.f75212d = player;
        this.f75213e = objectId;
        owner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.chaoxing.mobile.player.course.CourseLanguageDataSource.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    source.getLifecycle().removeObserver(this);
                    CourseLanguageDataSource.this.m80802k();
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ void m80793d(CourseLanguageDataSource courseLanguageDataSource, LanguageItem languageItem, C32518b c32518b) {
        courseLanguageDataSource.getClass();
        if (c32518b.m132376g()) {
            CloudObject cloudObject = (CloudObject) c32518b.f125855c;
            languageItem.setExtObj(new C20406a(1, cloudObject));
            courseLanguageDataSource.m80801j(cloudObject);
        } else if (c32518b.m132373d()) {
            languageItem.setExtObj(new C20406a(2, null));
            C6518a.m23606k(C8104e.m30969l().m30979m(), C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static /* synthetic */ void m80794e(CourseLanguageDataSource courseLanguageDataSource, C32518b c32518b) {
        courseLanguageDataSource.getClass();
        if (!c32518b.m132375f()) {
            courseLanguageDataSource.f75214f = 2;
            if (c32518b.m132376g()) {
                LanguageData languageDataM80798g = courseLanguageDataSource.m80798g((LanguageData) c32518b.f125855c);
                if (languageDataM80798g != null && languageDataM80798g.getData() != null) {
                    if (languageDataM80798g.getData().isEmpty()) {
                        LanguageData languageData = courseLanguageDataSource.f75215g;
                        if (languageData != null && languageData.getData() != null && !courseLanguageDataSource.f75215g.getData().isEmpty()) {
                            languageDataM80798g.setData(courseLanguageDataSource.f75215g.getData());
                        } else {
                            languageDataM80798g.setData(new ArrayList());
                        }
                    } else {
                        LanguageData languageData2 = courseLanguageDataSource.f75215g;
                        if (languageData2 != null && languageData2.getData() != null && !courseLanguageDataSource.f75215g.getData().isEmpty()) {
                            languageDataM80798g.getData().add(0, courseLanguageDataSource.f75215g.getData().get(0));
                        }
                    }
                }
                courseLanguageDataSource.f75215g = languageDataM80798g;
                courseLanguageDataSource.m80804m(languageDataM80798g);
                courseLanguageDataSource.f75210b.postValue(languageDataM80798g);
                return;
            }
            if (c32518b.m132373d()) {
                C6518a.m23606k(C8104e.m30969l().m30979m(), C41628a.m168537a(c32518b.f125856d)).m23623s();
                courseLanguageDataSource.f75210b.postValue(courseLanguageDataSource.f75215g);
            }
        }
    }

    /* renamed from: i */
    public final boolean m80800i(LanguageItem item) {
        if (item.getExtObj() == null) {
            return true;
        }
        if ((item.getExtObj() instanceof C20406a) && ((C20406a) item.getExtObj()).f75217a == 2) {
            return true;
        }
        return false;
    }

    /* renamed from: m */
    public final void m80804m(LanguageData data) {
    }
}
