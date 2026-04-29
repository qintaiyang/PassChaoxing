package p1089xk;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.personal.model.JobLocation;
import com.chaoxing.mobile.personal.model.JobPosition;
import com.chaoxing.study.common.httpclient.ResponseMsg;
import es.C32896n;
import es.C32898p;
import java.util.List;
import na.C37898a;
import org.json.JSONObject;
import p011aa.C0117a;
import p678j9.C35095f;
import p678j9.C35109t;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xk.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41427m {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xk.m$a */
    public class a implements InterfaceC39210l<C35109t<String>, C35109t<ResponseData<Pair<String, String>>>> {
        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C35109t<ResponseData<Pair<String, String>>> invoke(C35109t<String> response) {
            ResponseData responseData;
            if (!response.isSuccessful()) {
                return C35109t.m139284i(response.m139288j(), response.m139289q());
            }
            try {
                JSONObject jSONObject = new JSONObject(response.m139286g());
                if (jSONObject.optBoolean("status")) {
                    responseData = new ResponseData(1, new Pair(jSONObject.optString("photoUrl"), jSONObject.optString("objectid")), null);
                } else {
                    responseData = new ResponseData(0, null, jSONObject.optString("msg"));
                }
                return C35109t.m139285p(response.m139288j(), responseData);
            } catch (Exception e11) {
                return C35109t.m139284i(response.m139288j(), e11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xk.m$b */
    public class b implements InterfaceC39210l<C35109t<ResponseMsg<String>>, C35109t<ResponseData<String>>> {
        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C35109t<ResponseData<String>> invoke(C35109t<ResponseMsg<String>> response) {
            if (response.isSuccessful()) {
                return C35109t.m139285p(response.m139288j(), new ResponseData(response.m139286g().getResult(), response.m139286g().getMsg(), response.m139286g().getErrorMsg()));
            }
            return C35109t.m139284i(response.m139288j(), response.m139289q());
        }
    }

    /* renamed from: a */
    public static LiveData<C35109t<ResponseData<String>>> m167723a(@NonNull String objectId) {
        return Transformations.map(((InterfaceC41415a) C35095f.m139223e("https://learn.chaoxing.com/").m140461n(C32898p.m133724f()).m140462o(InterfaceC41415a.class)).m167719d(objectId), new b());
    }

    /* renamed from: b */
    public static LiveData<C35109t<ResponseData<List<JobLocation>>>> m167724b() {
        return C32896n.m133717e(((InterfaceC41415a) C35095f.m139223e("https://useryd.chaoxing.com/").m140461n(C32898p.m133723e(C32898p.f126771b)).m140462o(InterfaceC41415a.class)).m167721f());
    }

    /* renamed from: c */
    public static LiveData<C35109t<ResponseData<List<JobPosition>>>> m167725c(@Nullable String keyword) {
        if (keyword == null) {
            keyword = "";
        }
        return C32896n.m133717e(((InterfaceC41415a) C35095f.m139223e("https://useryd.chaoxing.com/").m140461n(C32898p.m133723e(C32898p.f126771b)).m140462o(InterfaceC41415a.class)).m167720e(keyword));
    }

    /* renamed from: d */
    public static LiveData<C35109t<ResponseData<Pair<String, String>>>> m167726d(@NonNull String puid) {
        return Transformations.map(((InterfaceC41415a) C35095f.m139223e("https://photo.chaoxing.com/").m140462o(InterfaceC41415a.class)).m167722g(puid, C0117a.m579a(C37898a.m155882b(puid + "uWwjeEKsriwwewdf"))), new a());
    }

    /* renamed from: e */
    public static LiveData<C35109t<ResponseData<UserProfile>>> m167727e(@NonNull String myPuid, @NonNull String puid, @NonNull String uid) {
        return C32896n.m133718f(((InterfaceC41415a) C35095f.m139223e("https://useryd.chaoxing.com/").m140461n(C32898p.m133724f()).m140462o(InterfaceC41415a.class)).m167718c(myPuid, puid, uid));
    }

    /* renamed from: f */
    public static LiveData<C35109t<ResponseData<Boolean>>> m167728f(@NonNull String puid, @Nullable String jobPosition) {
        if (jobPosition == null) {
            jobPosition = "";
        }
        return C32896n.m133717e(((InterfaceC41415a) C35095f.m139223e("https://useryd.chaoxing.com/").m140461n(C32898p.m133723e(C32898p.f126771b)).m140462o(InterfaceC41415a.class)).m167717b(puid, jobPosition));
    }

    /* renamed from: g */
    public static LiveData<C35109t<ResponseData<Boolean>>> m167729g(@NonNull String puid, @Nullable String province, @Nullable String city) {
        if (province == null) {
            province = "";
        }
        if (city == null) {
            city = "";
        }
        return C32896n.m133717e(((InterfaceC41415a) C35095f.m139223e("https://useryd.chaoxing.com/").m140461n(C32898p.m133723e(C32898p.f126771b)).m140462o(InterfaceC41415a.class)).m167716a(puid, province, city));
    }
}
