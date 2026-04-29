package p1022vo;

import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.mobile.user.Pager;
import com.chaoxing.mobile.user.PagerImpl;
import com.chaoxing.mobile.user.bean.CourseRoles;
import com.chaoxing.mobile.user.bean.FollowStatus;
import com.chaoxing.mobile.user.bean.OperationAuth;
import com.chaoxing.mobile.user.bean.UnitConfig;
import com.chaoxing.mobile.user.bean.UnitList;
import com.chaoxing.mobile.user.bean.User;
import com.chaoxing.mobile.user.model.MessagePermissionParams;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.account.model.UnitConfigInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p1093xo.C41447d;
import p678j9.C35109t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vo.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40780g {

    /* renamed from: a */
    public static volatile Pager f148499a;

    /* renamed from: h */
    public static boolean m165649h(int i11) {
        return i11 == 1 || i11 == 2 || i11 == 3 || i11 == 5;
    }

    /* renamed from: f */
    public static List<UnitConfig> m165647f(@Nullable UnitList unitList) {
        ArrayList arrayList = new ArrayList();
        if (unitList != null) {
            List<UnitConfig> configList = unitList.getConfigList();
            List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
            if (configList != null && unitConfigInfos != null) {
                for (UnitConfig unitConfig : configList) {
                    Iterator<UnitConfigInfo> it = unitConfigInfos.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (unitConfig.getFid() == it.next().getFid()) {
                                arrayList.add(unitConfig);
                                break;
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public static List<UnitConfigInfo> m165648g(@Nullable UnitList unitList) {
        ArrayList arrayList = new ArrayList();
        if (unitList != null) {
            List<Long> fidList = unitList.getFidList();
            List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
            if (fidList != null && unitConfigInfos != null) {
                Iterator<Long> it = fidList.iterator();
                while (it.hasNext()) {
                    long jLongValue = it.next().longValue();
                    Iterator<UnitConfigInfo> it2 = unitConfigInfos.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            UnitConfigInfo next = it2.next();
                            if (jLongValue == next.getFid()) {
                                arrayList.add(next);
                                break;
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public static LiveData<ResponseData<Boolean>> m165650i(@Nullable final String str, @Nullable final String str2, @Nullable MessagePermissionParams messagePermissionParams) {
        final ResponseData responseData = new ResponseData(1, Boolean.TRUE, null);
        final ResponseData responseData2 = new ResponseData(1, Boolean.FALSE, null);
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if ((str == null && str2 == null) || AccountManager.m97946E().m98012c0()) {
            mediatorLiveData.postValue(responseData2);
            return mediatorLiveData;
        }
        final Account accountM97969F = AccountManager.m97946E().m97969F();
        if ("0".equals(accountM97969F.getFid())) {
            mediatorLiveData.setValue(responseData2);
            return mediatorLiveData;
        }
        if (messagePermissionParams == null) {
            messagePermissionParams = new MessagePermissionParams();
        }
        final MessagePermissionParams messagePermissionParams2 = messagePermissionParams;
        final LiveData mutableLiveData = messagePermissionParams2.getUser() != null ? new MutableLiveData(C35109t.m139285p(null, new ResponseData(1, messagePermissionParams2.getUser(), null))) : C41447d.m167782g(accountM97969F.getPuid(), accountM97969F.getPuid(), accountM97969F.getUid());
        mediatorLiveData.addSource(mutableLiveData, new Observer() { // from class: vo.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C40780g.m165644c(mediatorLiveData, mutableLiveData, responseData, messagePermissionParams2, accountM97969F, str, str2, responseData2, (C35109t) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: j */
    public static boolean m165651j(List<UnitConfigInfo> list, UnitList unitList) {
        List<Long> fidList = unitList != null ? unitList.getFidList() : null;
        boolean z11 = false;
        if (list != null && fidList != null) {
            Iterator<UnitConfigInfo> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().getForbidSendMessageBetweenStu() == 1) {
                    Iterator<Long> it2 = fidList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (it2.next().longValue() == r1.getFid()) {
                            z11 = true;
                            break;
                        }
                    }
                }
                if (z11) {
                    break;
                }
            }
        }
        return z11;
    }

    /* renamed from: k */
    public static Pager m165652k() {
        if (f148499a == null) {
            synchronized (C40780g.class) {
                if (f148499a == null) {
                    try {
                        f148499a = (Pager) PagerImpl.class.newInstance();
                    } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e11) {
                        throw new RuntimeException(e11);
                    }
                }
            }
        }
        return f148499a;
    }

    /* renamed from: l */
    public static int m165653l(@Nullable OperationAuth operationAuth) {
        if (operationAuth != null) {
            return operationAuth.getRole();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m165642a(final MediatorLiveData mediatorLiveData, LiveData liveData, final ResponseData responseData, final MessagePermissionParams messagePermissionParams, final Account account, final ResponseData responseData2, C35109t c35109t) {
        final User user;
        LiveData liveDataM167780e;
        mediatorLiveData.removeSource(liveData);
        if (c35109t.isSuccessful() && ((ResponseData) c35109t.m139286g()).status == 1) {
            user = (User) ((ResponseData) c35109t.m139286g()).data;
        } else {
            user = null;
        }
        if (user != null && (user.getRights() & 128) != 128) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            if (messagePermissionParams.getFollowStatus() != null) {
                liveDataM167780e = new MutableLiveData(C35109t.m139285p(null, new ResponseData(1, messagePermissionParams.getFollowStatus(), null)));
            } else {
                liveDataM167780e = C41447d.m167780e(user.getPuid(), user.getUid());
            }
            final LiveData liveData2 = liveDataM167780e;
            mediatorLiveData.addSource(liveData2, new Observer() { // from class: vo.e
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C40780g.m165645d(mediatorLiveData, liveData2, atomicBoolean, messagePermissionParams, account, user, responseData2, responseData, (C35109t) obj);
                }
            });
            return;
        }
        mediatorLiveData.setValue(responseData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m165643b(final MediatorLiveData mediatorLiveData, LiveData liveData, final AtomicBoolean atomicBoolean, final ResponseData responseData, final ResponseData responseData2, Account account, User user, C35109t c35109t) {
        UnitList unitList;
        mediatorLiveData.removeSource(liveData);
        boolean z11 = true;
        if (c35109t.isSuccessful() && ((ResponseData) c35109t.m139286g()).status == 1) {
            unitList = (UnitList) ((ResponseData) c35109t.m139286g()).data;
        } else {
            unitList = null;
        }
        if (unitList == null) {
            if (!atomicBoolean.get()) {
                responseData = responseData2;
            }
            mediatorLiveData.postValue(responseData);
            return;
        }
        if (!atomicBoolean.get()) {
            List<UnitConfigInfo> listM165648g = m165648g(unitList);
            if (!listM165648g.isEmpty()) {
                int allowSendBySameUnitAndFollowedEachother = listM165648g.get(0).getAllowSendBySameUnitAndFollowedEachother();
                boolean z12 = true;
                for (int i11 = 1; i11 < listM165648g.size(); i11++) {
                    if (listM165648g.get(i11).getAllowSendBySameUnitAndFollowedEachother() != allowSendBySameUnitAndFollowedEachother) {
                        z12 = false;
                    }
                }
                if (z12 && allowSendBySameUnitAndFollowedEachother != 0) {
                    z11 = false;
                }
                atomicBoolean.set(z11);
            }
        }
        if (atomicBoolean.get()) {
            final AtomicBoolean atomicBoolean2 = new AtomicBoolean(m165651j(account.getUnitConfigInfos(), unitList));
            if (atomicBoolean2.get()) {
                final LiveData<C35109t<ResponseData<CourseRoles>>> liveDataM167779d = C41447d.m167779d(account.getPuid(), user.getPuid());
                mediatorLiveData.addSource(liveDataM167779d, new Observer() { // from class: vo.c
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        C40780g.m165646e(mediatorLiveData, liveDataM167779d, atomicBoolean2, atomicBoolean, responseData, responseData2, (C35109t) obj);
                    }
                });
                return;
            } else {
                mediatorLiveData.postValue(responseData);
                return;
            }
        }
        mediatorLiveData.postValue(responseData2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ void m165644c(final MediatorLiveData mediatorLiveData, LiveData liveData, final ResponseData responseData, final MessagePermissionParams messagePermissionParams, final Account account, String str, String str2, final ResponseData responseData2, C35109t c35109t) {
        User user;
        LiveData liveDataM167782g;
        mediatorLiveData.removeSource(liveData);
        if (c35109t.isSuccessful() && ((ResponseData) c35109t.m139286g()).status == 1) {
            user = (User) ((ResponseData) c35109t.m139286g()).data;
        } else {
            user = null;
        }
        if (user != null && m165649h(m165653l(user.getOperationAuth()))) {
            mediatorLiveData.setValue(responseData);
            return;
        }
        if (messagePermissionParams.getUser2() != null) {
            liveDataM167782g = new MutableLiveData(C35109t.m139285p(null, new ResponseData(1, messagePermissionParams.getUser2(), null)));
        } else {
            liveDataM167782g = C41447d.m167782g(account.getPuid(), str, str2);
        }
        final LiveData liveData2 = liveDataM167782g;
        mediatorLiveData.addSource(liveData2, new Observer() { // from class: vo.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C40780g.m165642a(mediatorLiveData, liveData2, responseData2, messagePermissionParams, account, responseData, (C35109t) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ void m165645d(final MediatorLiveData mediatorLiveData, LiveData liveData, final AtomicBoolean atomicBoolean, MessagePermissionParams messagePermissionParams, final Account account, final User user, final ResponseData responseData, final ResponseData responseData2, C35109t c35109t) {
        FollowStatus followStatus;
        boolean z11;
        LiveData liveDataM167781f;
        mediatorLiveData.removeSource(liveData);
        if (c35109t.isSuccessful() && ((ResponseData) c35109t.m139286g()).status == 1) {
            followStatus = (FollowStatus) ((ResponseData) c35109t.m139286g()).data;
        } else {
            followStatus = null;
        }
        if (followStatus != null && followStatus.isFollower() && followStatus.isFollowed()) {
            z11 = true;
        } else {
            z11 = false;
        }
        atomicBoolean.set(z11);
        if (messagePermissionParams.getUnitList() != null) {
            liveDataM167781f = new MutableLiveData(C35109t.m139285p(null, new ResponseData(1, messagePermissionParams.getUnitList(), null)));
        } else {
            liveDataM167781f = C41447d.m167781f(account.getPuid(), user.getPuid());
        }
        final LiveData liveData2 = liveDataM167781f;
        mediatorLiveData.addSource(liveData2, new Observer() { // from class: vo.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C40780g.m165643b(mediatorLiveData, liveData2, atomicBoolean, responseData, responseData2, account, user, (C35109t) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static /* synthetic */ void m165646e(MediatorLiveData mediatorLiveData, LiveData liveData, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, ResponseData responseData, ResponseData responseData2, C35109t c35109t) {
        CourseRoles courseRoles;
        boolean z11;
        mediatorLiveData.removeSource(liveData);
        if (c35109t.isSuccessful() && ((ResponseData) c35109t.m139286g()).status == 1) {
            courseRoles = (CourseRoles) ((ResponseData) c35109t.m139286g()).data;
        } else {
            courseRoles = null;
        }
        if (courseRoles != null) {
            if (!courseRoles.isCurUid() && !courseRoles.isTargetUid()) {
                z11 = true;
            } else {
                z11 = false;
            }
            atomicBoolean.set(z11);
        }
        atomicBoolean2.set(!atomicBoolean.get());
        if (!atomicBoolean2.get()) {
            responseData = responseData2;
        }
        mediatorLiveData.postValue(responseData);
    }
}
