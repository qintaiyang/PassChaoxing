package com.chaoxing.mobile.robot.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.robot.bean.ReplyEntity;
import com.chaoxing.mobile.robot.bean.RobotEntity;
import com.chaoxing.mobile.robot.datarepository.C21798a;
import de.C32518b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RobotViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<RobotEntity> f80463a;

    /* renamed from: b */
    public final MediatorLiveData<ReplyEntity> f80464b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.viewmodel.RobotViewModel$a */
    public class C21823a implements Observer<C32518b<RobotEntity>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f80465a;

        public C21823a(final LiveData val$liveData) {
            this.f80465a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<RobotEntity> response) {
            if (!response.m132375f()) {
                RobotViewModel.this.f80463a.removeSource(this.f80465a);
                if (response.m132376g()) {
                    RobotViewModel.this.f80463a.setValue(response.f125855c);
                } else if (response.m132373d()) {
                    RobotViewModel.this.f80463a.setValue(null);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.viewmodel.RobotViewModel$b */
    public class C21824b implements Observer<C32518b<ReplyEntity>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f80467a;

        public C21824b(final LiveData val$liveData) {
            this.f80467a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ReplyEntity> response) {
            if (!response.m132375f()) {
                RobotViewModel.this.f80464b.removeSource(this.f80467a);
                if (response.m132376g()) {
                    RobotViewModel.this.f80464b.setValue(response.f125855c);
                } else if (response.m132373d()) {
                    RobotViewModel.this.f80464b.setValue(null);
                }
            }
        }
    }

    /* renamed from: d */
    public MediatorLiveData<RobotEntity> m86297d() {
        return this.f80463a;
    }

    /* renamed from: f */
    public MediatorLiveData<ReplyEntity> m86299f() {
        return this.f80464b;
    }

    public RobotViewModel(@NonNull Application application) {
        super(application);
        this.f80463a = new MediatorLiveData<>();
        this.f80464b = new MediatorLiveData<>();
    }

    /* renamed from: c */
    public void m86296c(String msg) {
        LiveData<C32518b<RobotEntity>> liveDataM86192b = C21798a.m86192b(msg);
        this.f80463a.addSource(liveDataM86192b, new C21823a(liveDataM86192b));
    }

    /* renamed from: e */
    public void m86298e(String cpi, String mode) {
        LiveData<C32518b<ReplyEntity>> liveDataM86193c = C21798a.m86193c(cpi, mode);
        this.f80464b.addSource(liveDataM86193c, new C21824b(liveDataM86193c));
    }
}
