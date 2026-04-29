package p1093xo;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.cxhttp.PagingData;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.mobile.user.bean.CourseRoles;
import com.chaoxing.mobile.user.bean.FollowStatus;
import com.chaoxing.mobile.user.bean.UnitList;
import com.chaoxing.mobile.user.bean.User;
import com.chaoxing.mobile.user.bean.UserGroup;
import com.chaoxing.study.common.httpclient.ResponseData2;
import es.C32896n;
import es.C32898p;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import l30.C37317b;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;
import p1057wo.C41220a;
import p678j9.C35095f;
import p678j9.C35109t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xo.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41447d {
    /* renamed from: c */
    public static LiveData<C35109t<ResponseData<String>>> m167778c(String str, String str2, int i11) {
        return C32896n.m133718f(((InterfaceC41444a) C35095f.m139223e("https://groupyd2.chaoxing.com/").m140461n(C32898p.m133724f()).m140462o(InterfaceC41444a.class)).m167766a(str, str2, i11));
    }

    /* renamed from: d */
    public static LiveData<C35109t<ResponseData<CourseRoles>>> m167779d(@NonNull String str, @NonNull String str2) {
        LiveData<C35109t<CourseRoles>> liveDataM167774i = ((InterfaceC41444a) C35095f.m139223e("https://uc1-ans.chaoxing.com/").m140462o(InterfaceC41444a.class)).m167774i(str, str2, C41220a.m166645e(str + str2 + "mic^ruso&ke@y" + new SimpleDateFormat(C37317b.f137893b, Locale.CHINA).format(new Date())).m166648b());
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveDataM167774i, new Observer() { // from class: xo.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C41447d.m167776a(mediatorLiveData, (C35109t) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: e */
    public static LiveData<C35109t<ResponseData<FollowStatus>>> m167780e(@Nullable String str, @Nullable String str2) {
        return C32896n.m133717e(((InterfaceC41444a) C35095f.m139223e("https://learn.chaoxing.com/").m140461n(C32898p.m133724f()).m140462o(InterfaceC41444a.class)).m167769d(str, str2));
    }

    /* renamed from: f */
    public static LiveData<C35109t<ResponseData<UnitList>>> m167781f(@NonNull String str, @NonNull String str2) {
        return C32896n.m133717e(((InterfaceC41444a) C35095f.m139223e("https://useryd.chaoxing.com/").m140461n(C32898p.m133724f()).m140462o(InterfaceC41444a.class)).m167772g(str, str2));
    }

    /* renamed from: g */
    public static LiveData<C35109t<ResponseData<User>>> m167782g(@NonNull String str, @Nullable String str2, @Nullable String str3) {
        return C32896n.m133718f(((InterfaceC41444a) C35095f.m139223e("https://useryd.chaoxing.com/").m140461n(C32898p.m133724f()).m140462o(InterfaceC41444a.class)).m167768c(str, str2, str3));
    }

    /* renamed from: h */
    public static LiveData<C35109t<ResponseData<Void>>> m167783h(RequestBody requestBody) {
        return C32896n.m133717e(((InterfaceC41444a) C35095f.m139223e("https://useryd.chaoxing.com/").m140461n(C32898p.m133724f()).m140462o(InterfaceC41444a.class)).m167770e(requestBody));
    }

    /* renamed from: i */
    public static LiveData<C35109t<ResponseData<Integer>>> m167784i(@NonNull String str, @NonNull String str2) {
        LiveData<C35109t<ResponseData2<String>>> liveDataM167773h = ((InterfaceC41444a) C35095f.m139223e("https://im.chaoxing.com/").m140461n(C32898p.m133724f()).m140462o(InterfaceC41444a.class)).m167773h(str, str2);
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveDataM167773h, new Observer() { // from class: xo.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C41447d.m167777b(mediatorLiveData, (C35109t) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: j */
    public static LiveData<C35109t<ResponseData<Void>>> m167785j(String str, String str2, int i11) {
        return C32896n.m133717e(((InterfaceC41444a) C35095f.m139223e("https://useryd.chaoxing.com/").m140461n(C32898p.m133724f()).m140462o(InterfaceC41444a.class)).m167771f(str, str2, i11));
    }

    /* renamed from: k */
    public static LiveData<C35109t<ResponseData<PagingData<UserGroup, Void>>>> m167786k(@NonNull RequestBody requestBody) {
        return C32896n.m133716d(C32896n.m133717e(((InterfaceC41444a) C35095f.m139223e("https://learn.chaoxing.com/").m140461n(C32898p.m133724f()).m140462o(InterfaceC41444a.class)).m167775j(requestBody)));
    }

    /* renamed from: l */
    public static LiveData<C35109t<ResponseData<Void>>> m167787l(String str, String str2, int i11) {
        return C32896n.m133717e(((InterfaceC41444a) C35095f.m139223e("https://im.chaoxing.com/").m140461n(C32898p.m133724f()).m140462o(InterfaceC41444a.class)).m167767b(str, str2, i11));
    }

    /* renamed from: a */
    public static /* synthetic */ void m167776a(MediatorLiveData mediatorLiveData, C35109t c35109t) {
        if (c35109t.isSuccessful() && c35109t.m139286g() != null) {
            boolean zIsStatus = ((CourseRoles) c35109t.m139286g()).isStatus();
            mediatorLiveData.postValue(C35109t.m139285p(c35109t.m139288j(), new ResponseData(zIsStatus ? 1 : 0, (CourseRoles) c35109t.m139286g(), ((CourseRoles) c35109t.m139286g()).getMsg())));
            return;
        }
        mediatorLiveData.postValue(C35109t.m139284i(c35109t.m139288j(), c35109t.m139289q()));
    }

    /* renamed from: b */
    public static /* synthetic */ void m167777b(MediatorLiveData mediatorLiveData, C35109t c35109t) {
        ResponseData responseData;
        if (c35109t.isSuccessful()) {
            ResponseData2 responseData2 = (ResponseData2) c35109t.m139286g();
            if (responseData2.getResult() == 1) {
                try {
                    responseData = new ResponseData(responseData2.getResult(), Integer.valueOf(new JSONObject((String) responseData2.getData()).optInt("fans")), responseData2.getMsg());
                } catch (JSONException e11) {
                    throw new RuntimeException(e11);
                }
            } else {
                responseData = new ResponseData(responseData2.getResult(), null, responseData2.getErrorMsg());
            }
            mediatorLiveData.postValue(C35109t.m139285p(c35109t.m139288j(), responseData));
            return;
        }
        mediatorLiveData.postValue(C35109t.m139284i(c35109t.m139288j(), c35109t.m139289q()));
    }
}
