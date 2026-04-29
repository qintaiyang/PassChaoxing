package com.chaoxing.mobile.office.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.mobile.attachment.model.AttWifiCard;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.office.apiresponse.AttendanceRulesResponse;
import com.chaoxing.mobile.office.apiresponse.CommonResponse;
import com.chaoxing.mobile.office.apiresponse.PunchRecordResponse;
import com.chaoxing.mobile.office.apiresponse.PunchResponse;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.BluetoothInfoBean;
import com.chaoxing.mobile.office.bean.PunchParams;
import com.chaoxing.mobile.office.bean.PunchRecord;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.utils.C20104j1;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.viewmodel.PunchViewModel;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import de.C32518b;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p584ft.C33154n;
import pk.C39002a2;
import q50.InterfaceC39210l;
import sk.C40070i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final C40070i f73999a;

    /* renamed from: b */
    public final MutableLiveData<ASQueryParams> f74000b;

    /* renamed from: c */
    public final LiveData<C32518b<PunchRecordResponse>> f74001c;

    /* renamed from: d */
    public final MediatorLiveData<Boolean> f74002d;

    /* renamed from: e */
    public final MediatorLiveData<PunchResponse> f74003e;

    /* renamed from: f */
    public final MediatorLiveData<PunchResponse> f74004f;

    /* renamed from: g */
    public final MediatorLiveData<CommonResponse> f74005g;

    /* renamed from: h */
    public final MediatorLiveData<C32518b<AttendanceRulesResponse>> f74006h;

    /* renamed from: i */
    public final MediatorLiveData<C32518b<AttendanceRulesResponse>> f74007i;

    /* renamed from: e */
    public static /* synthetic */ void m79582e(PunchViewModel punchViewModel, LiveData liveData, C32518b c32518b) {
        if (c32518b != null) {
            punchViewModel.getClass();
            if (c32518b.m132375f()) {
                return;
            }
        }
        punchViewModel.f74007i.removeSource(liveData);
        punchViewModel.f74007i.setValue(c32518b);
    }

    /* renamed from: f */
    private ASQueryParams m79583f() {
        ASQueryParams aSQueryParams = new ASQueryParams();
        aSQueryParams.setDateTime(C20143w1.m79499p(System.currentTimeMillis()));
        aSQueryParams.setDeptId(C39002a2.m159036a());
        aSQueryParams.setUid(AccountManager.m97946E().m97969F().getPuid());
        return aSQueryParams;
    }

    /* renamed from: A */
    public void m79584A(PunchParams params, boolean isPunchGroup) {
        final LiveData<C32518b<PunchResponse>> liveDataM162856i = this.f73999a.m162856i(isPunchGroup ? m79597s(params) : m79596r(params));
        this.f74003e.addSource(liveDataM162856i, new Observer() { // from class: tk.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PunchViewModel.m79578a(this.f146897a, liveDataM162856i, (C32518b) obj);
            }
        });
    }

    /* renamed from: g */
    public final ASQueryParams m79585g(String fid, String uid) {
        ASQueryParams aSQueryParams = new ASQueryParams();
        aSQueryParams.setDateTime(C20143w1.m79499p(System.currentTimeMillis()));
        aSQueryParams.setDeptId(Integer.parseInt(fid));
        aSQueryParams.setUid(uid);
        return aSQueryParams;
    }

    /* renamed from: h */
    public MediatorLiveData<C32518b<AttendanceRulesResponse>> m79586h() {
        return this.f74006h;
    }

    /* renamed from: i */
    public MediatorLiveData<C32518b<AttendanceRulesResponse>> m79587i() {
        return this.f74007i;
    }

    /* renamed from: k */
    public final String m79589k(String chooseDate, String dateTime, String deptId) {
        return C33154n.m134641f("[clockinDate=" + chooseDate + "][datetime=" + dateTime + "][deptId=" + deptId + "][sign=officeApp][uid=" + AccountManager.m97946E().m97969F().getPuid() + "]" + C20077a2.m79228a());
    }

    /* renamed from: l */
    public MediatorLiveData<Boolean> m79590l() {
        return this.f74002d;
    }

    /* renamed from: m */
    public MediatorLiveData<PunchResponse> m79591m() {
        return this.f74003e;
    }

    /* renamed from: n */
    public void m79592n(ASQueryParams params) {
        this.f74000b.setValue(params);
    }

    /* renamed from: o */
    public LiveData<C32518b<PunchRecordResponse>> m79593o() {
        return this.f74001c;
    }

    /* renamed from: p */
    public MediatorLiveData<PunchResponse> m79594p() {
        return this.f74004f;
    }

    /* renamed from: q */
    public MediatorLiveData<CommonResponse> m79595q() {
        return this.f74005g;
    }

    /* renamed from: r */
    public final PunchRecord m79596r(PunchParams punchParams) throws NoSuchAlgorithmException {
        String strM79231d;
        String strM79239l;
        String strM79246s;
        String strM79245r;
        String bluetoothMac;
        String bluetoothName;
        PunchRecord punchRecord = new PunchRecord();
        if (punchParams.getPunchRecord() != null) {
            punchRecord = C20104j1.m79338c(punchRecord, punchParams.getPunchRecord());
        }
        if (punchParams.getPoiInfo() == null) {
            strM79231d = C20077a2.m79231d(punchParams.getBdLocation());
            strM79239l = C20077a2.m79238k(punchParams.getBdLocation());
        } else {
            strM79231d = punchParams.getPoiInfo().address + punchParams.getPoiInfo().name;
            strM79239l = C20077a2.m79239l(punchParams.getPoiInfo());
        }
        if (punchParams.getWiFiBean() != null) {
            strM79246s = C20077a2.m79246s(punchParams.getWiFiBean());
            strM79245r = C20077a2.m79245r(punchParams.getWiFiBean());
        } else {
            strM79246s = C20077a2.m79246s(C20077a2.m79244q(getApplication().getApplicationContext()));
            strM79245r = C20077a2.m79245r(C20077a2.m79244q(getApplication().getApplicationContext()));
        }
        BluetoothInfoBean bluetoothInfo = punchParams.getBluetoothInfo();
        if (C20086d1.m79259b(bluetoothInfo)) {
            bluetoothName = bluetoothInfo.getBluetoothName();
            bluetoothMac = bluetoothInfo.getBluetoothMac();
        } else {
            bluetoothMac = "";
            bluetoothName = bluetoothMac;
        }
        String[] strArrM79233f = C20077a2.m79233f();
        long jM79498o = C20143w1.m79498o();
        String strM79499p = C20143w1.m79499p(jM79498o);
        StringBuilder sb2 = new StringBuilder();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        punchRecord.setObjectId(punchParams.getObjectId());
        punchRecord.setRemark(punchParams.getRemark());
        sb2.append("[address=");
        sb2.append(strM79231d);
        sb2.append("]");
        sb2.append("[automatic=0]");
        sb2.append("[bluetoothMac=");
        sb2.append(bluetoothMac);
        sb2.append("]");
        sb2.append("[bluetoothName=");
        sb2.append(bluetoothName);
        sb2.append("]");
        sb2.append("[code=");
        sb2.append(punchParams.isAbnormalPunch() ? -1 : 0);
        sb2.append("]");
        sb2.append("[datetime=");
        sb2.append(strM79499p);
        sb2.append("]");
        sb2.append("[deptId=");
        sb2.append(punchParams.getFid());
        sb2.append("]");
        sb2.append("[device=");
        sb2.append(strArrM79233f[1] + "(" + strArrM79233f[2] + ")");
        sb2.append("]");
        sb2.append("[duty=");
        sb2.append(punchRecord.getId() != 0 ? punchRecord.getDuty() : punchParams.getDuty());
        sb2.append("]");
        sb2.append(!C6782k.m24737l(punchParams.getFacePictureBase64()) ? "[facePicture=" : "");
        sb2.append(!C6782k.m24737l(punchParams.getFacePictureBase64()) ? punchParams.getFacePictureBase64() : "");
        sb2.append(!C6782k.m24737l(punchParams.getFacePictureBase64()) ? "]" : "");
        sb2.append(punchRecord.getId() != 0 ? "[id=" : "");
        sb2.append(punchRecord.getId() != 0 ? Integer.valueOf(punchRecord.getId()) : "");
        sb2.append(punchRecord.getId() != 0 ? "]" : "");
        sb2.append("[lngLat=");
        sb2.append(strM79239l);
        sb2.append("]");
        sb2.append("[msign=");
        sb2.append(strArrM79233f[0]);
        sb2.append("]");
        sb2.append("[objectId=");
        sb2.append(punchRecord.getObjectId());
        sb2.append("]");
        sb2.append("[punchValidType=");
        sb2.append(punchParams.getPunchValidType());
        sb2.append("]");
        sb2.append("[remark=");
        sb2.append(punchRecord.getRemark());
        sb2.append("]");
        sb2.append("[seq=");
        sb2.append(punchRecord.getSeq());
        sb2.append("]");
        sb2.append("[sign=officeApp]");
        sb2.append("[uid=");
        sb2.append(puid);
        sb2.append("]");
        sb2.append("[wifiMac=");
        sb2.append(strM79245r);
        sb2.append("]");
        sb2.append("[wifiName=");
        sb2.append(strM79246s);
        sb2.append("]");
        sb2.append(C20077a2.m79228a());
        String strM134641f = C33154n.m134641f(sb2.toString());
        punchRecord.setWifiName(strM79246s);
        punchRecord.setWifiMac(strM79245r);
        punchRecord.setDuty(punchRecord.getId() != 0 ? punchRecord.getDuty() : punchParams.getDuty());
        punchRecord.setClockinAddress(strM79231d);
        punchRecord.setClockinLngLat(strM79239l);
        punchRecord.setFacePicture(punchParams.getFacePictureBase64());
        punchRecord.setInserttime(jM79498o);
        punchRecord.setCode(punchParams.isAbnormalPunch() ? -1 : 0);
        punchRecord.setSeq(punchRecord.getSeq());
        punchRecord.setUpdatetime(jM79498o);
        punchRecord.setDeptId(String.valueOf(punchParams.getFid()));
        punchRecord.setUid(puid);
        punchRecord.setClockinDate(jM79498o);
        punchRecord.setDatetime(strM79499p);
        punchRecord.setAutomatic(0);
        punchRecord.setEnc(strM134641f);
        punchRecord.setDevice(strArrM79233f[1] + "(" + strArrM79233f[2] + ")");
        punchRecord.setMsign(strArrM79233f[0]);
        punchRecord.setBluetoothName(bluetoothName);
        punchRecord.setBluetoothMac(bluetoothMac);
        punchRecord.setPunchValidType(punchParams.getPunchValidType());
        return punchRecord;
    }

    /* renamed from: s */
    public final PunchRecord m79597s(PunchParams punchParams) throws NoSuchAlgorithmException {
        int seq;
        int duty;
        String strM79231d;
        String strM79239l;
        String strM79246s;
        String strM79245r;
        String bluetoothMac;
        String bluetoothName;
        String[] strArr;
        PunchRecord punchRecord = new PunchRecord();
        if (punchParams.getPunchRecord() == null || punchParams.getPunchRecord().getClockinDate() == 0) {
            seq = punchParams.getSeq();
            duty = punchParams.getDuty();
        } else {
            punchRecord = C20104j1.m79338c(punchRecord, punchParams.getPunchRecord());
            duty = punchRecord.getDuty();
            seq = punchRecord.getSeq() == 0 ? punchParams.getSeq() : punchRecord.getSeq();
        }
        if (punchParams.getPoiInfo() == null) {
            strM79231d = C20077a2.m79231d(punchParams.getBdLocation());
            strM79239l = C20077a2.m79238k(punchParams.getBdLocation());
        } else {
            strM79231d = punchParams.getPoiInfo().address + punchParams.getPoiInfo().name;
            strM79239l = C20077a2.m79239l(punchParams.getPoiInfo());
        }
        if (punchParams.getWiFiBean() != null) {
            strM79246s = C20077a2.m79246s(punchParams.getWiFiBean());
            strM79245r = C20077a2.m79245r(punchParams.getWiFiBean());
        } else {
            strM79246s = C20077a2.m79246s(C20077a2.m79244q(getApplication().getApplicationContext()));
            strM79245r = C20077a2.m79245r(C20077a2.m79244q(getApplication().getApplicationContext()));
        }
        BluetoothInfoBean bluetoothInfo = punchParams.getBluetoothInfo();
        if (C20086d1.m79259b(bluetoothInfo)) {
            bluetoothName = bluetoothInfo.getBluetoothName();
            bluetoothMac = bluetoothInfo.getBluetoothMac();
        } else {
            bluetoothMac = "";
            bluetoothName = bluetoothMac;
        }
        String[] strArrM79233f = C20077a2.m79233f();
        long jM79498o = C20143w1.m79498o();
        String strM79499p = C20143w1.m79499p(jM79498o);
        String puid = AccountManager.m97946E().m97969F().getPuid();
        StringBuilder sb2 = new StringBuilder();
        if (punchParams.isAbnormalPunch()) {
            strArr = strArrM79233f;
            punchRecord.setRemark(punchParams.getRemark());
            punchRecord.setObjectId(punchParams.getObjectId());
        } else {
            strArr = strArrM79233f;
            punchRecord.setRemark("");
            punchRecord.setObjectId("");
        }
        sb2.append("[address=");
        sb2.append(strM79231d);
        sb2.append("]");
        sb2.append("[automatic=0]");
        sb2.append("[bluetoothMac=");
        sb2.append(bluetoothMac);
        sb2.append("]");
        sb2.append("[bluetoothName=");
        sb2.append(bluetoothName);
        sb2.append("]");
        sb2.append("[code=");
        sb2.append(punchParams.isShowIcon() ? -1 : 0);
        sb2.append("]");
        sb2.append("[datetime=");
        sb2.append(strM79499p);
        sb2.append("]");
        sb2.append("[deptId=");
        sb2.append(punchParams.getFid());
        sb2.append("]");
        sb2.append("[device=");
        StringBuilder sb3 = new StringBuilder();
        String str = bluetoothName;
        sb3.append(strArr[1]);
        sb3.append("(");
        String str2 = bluetoothMac;
        sb3.append(strArr[2]);
        sb3.append(")");
        sb2.append(sb3.toString());
        sb2.append("]");
        sb2.append("[duty=");
        sb2.append(duty);
        sb2.append("]");
        sb2.append(!C6782k.m24737l(punchParams.getFacePictureBase64()) ? "[facePicture=" : "");
        sb2.append(!C6782k.m24737l(punchParams.getFacePictureBase64()) ? punchParams.getFacePictureBase64() : "");
        sb2.append(!C6782k.m24737l(punchParams.getFacePictureBase64()) ? "]" : "");
        sb2.append(punchRecord.getId() != 0 ? "[id=" : "");
        sb2.append(punchRecord.getId() != 0 ? Integer.valueOf(punchRecord.getId()) : "");
        sb2.append(punchRecord.getId() != 0 ? "]" : "");
        sb2.append("[lngLat=");
        sb2.append(strM79239l);
        sb2.append("]");
        sb2.append("[msign=");
        sb2.append(strArr[0]);
        sb2.append("]");
        sb2.append("[objectId=");
        sb2.append(punchRecord.getObjectId());
        sb2.append("]");
        sb2.append("[punchValidType=");
        sb2.append(punchParams.getPunchValidType());
        sb2.append("]");
        sb2.append("[remark=");
        sb2.append(punchRecord.getRemark());
        sb2.append("]");
        sb2.append("[seq=");
        sb2.append(seq);
        sb2.append("]");
        sb2.append("[sign=officeApp]");
        sb2.append("[uid=");
        sb2.append(puid);
        sb2.append("]");
        sb2.append("[wifiMac=");
        sb2.append(strM79245r);
        sb2.append("]");
        sb2.append("[wifiName=");
        sb2.append(strM79246s);
        sb2.append("]");
        sb2.append(C20077a2.m79228a());
        String strM134641f = C33154n.m134641f(sb2.toString());
        punchRecord.setWifiName(strM79246s);
        punchRecord.setWifiMac(strM79245r);
        punchRecord.setDuty(duty);
        punchRecord.setClockinAddress(strM79231d);
        punchRecord.setClockinLngLat(strM79239l);
        punchRecord.setInserttime(jM79498o);
        punchRecord.setSeq(seq);
        punchRecord.setFacePicture(punchParams.getFacePictureBase64());
        punchRecord.setCode(punchParams.isShowIcon() ? -1 : 0);
        punchRecord.setUpdatetime(jM79498o);
        punchRecord.setDeptId(String.valueOf(punchParams.getFid()));
        punchRecord.setUid(puid);
        punchRecord.setClockinDate(jM79498o);
        punchRecord.setDatetime(strM79499p);
        punchRecord.setAutomatic(0);
        punchRecord.setEnc(strM134641f);
        punchRecord.setDevice(strArr[1] + "(" + strArr[2] + ")");
        punchRecord.setBluetoothMac(str2);
        punchRecord.setBluetoothName(str);
        punchRecord.setMsign(strArr[0]);
        punchRecord.setPunchValidType(punchParams.getPunchValidType());
        return punchRecord;
    }

    /* renamed from: u */
    public void m79599u(ASQueryParams queryParams) {
        final LiveData<C32518b<AttendanceRulesResponse>> liveDataM162853f = this.f73999a.m162853f(queryParams);
        this.f74006h.addSource(liveDataM162853f, new Observer() { // from class: tk.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PunchViewModel.m79579b(this.f146890a, liveDataM162853f, (C32518b) obj);
            }
        });
    }

    /* renamed from: v */
    public void m79600v(ASQueryParams queryParams) {
        final LiveData<C32518b<AttendanceRulesResponse>> liveDataM162853f = this.f73999a.m162853f(queryParams);
        this.f74007i.addSource(liveDataM162853f, new Observer() { // from class: tk.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PunchViewModel.m79582e(this.f146894a, liveDataM162853f, (C32518b) obj);
            }
        });
    }

    /* renamed from: x */
    public void m79602x(Context context, String path) {
        ArrayList arrayList = new ArrayList();
        TopicImage topicImage = new TopicImage();
        topicImage.setPosition(0);
        if (C26117w.m106867s(path) || !path.contains("http")) {
            topicImage.setLocalPath(path);
        } else {
            topicImage.setImgUrl(path);
        }
        arrayList.add(topicImage);
        TopicImageViewerActivity.m60140L5(context, arrayList, 0, false);
    }

    /* renamed from: y */
    public void m79603y(boolean show) {
        this.f74002d.setValue(Boolean.valueOf(show));
    }

    /* renamed from: z */
    public void m79604z(PunchParams params, boolean punchGroup) {
        final LiveData<C32518b<PunchResponse>> liveDataM162855h = this.f73999a.m162855h(punchGroup ? m79597s(params) : m79596r(params));
        this.f74004f.addSource(liveDataM162855h, new Observer() { // from class: tk.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PunchViewModel.m79581d(this.f146888a, liveDataM162855h, (C32518b) obj);
            }
        });
    }

    public PunchViewModel(@NonNull Application application) {
        super(application);
        MutableLiveData<ASQueryParams> mutableLiveData = new MutableLiveData<>();
        this.f74000b = mutableLiveData;
        this.f74002d = new MediatorLiveData<>();
        this.f74003e = new MediatorLiveData<>();
        this.f74004f = new MediatorLiveData<>();
        this.f74005g = new MediatorLiveData<>();
        this.f74006h = new MediatorLiveData<>();
        this.f74007i = new MediatorLiveData<>();
        final C40070i c40070iM162848d = C40070i.m162848d();
        this.f73999a = c40070iM162848d;
        Objects.requireNonNull(c40070iM162848d);
        this.f74001c = Transformations.switchMap(mutableLiveData, new InterfaceC39210l() { // from class: tk.l
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return c40070iM162848d.m162852e((ASQueryParams) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m79578a(PunchViewModel punchViewModel, LiveData liveData, C32518b c32518b) {
        punchViewModel.getClass();
        if (!C20086d1.m79259b(c32518b) || !c32518b.m132375f()) {
            punchViewModel.f74003e.removeSource(liveData);
            if (C20086d1.m79259b(c32518b)) {
                punchViewModel.f74003e.setValue((PunchResponse) c32518b.f125855c);
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m79579b(PunchViewModel punchViewModel, LiveData liveData, C32518b c32518b) {
        punchViewModel.getClass();
        if (C20086d1.m79259b(c32518b) && c32518b.m132375f()) {
            return;
        }
        punchViewModel.f74006h.removeSource(liveData);
        punchViewModel.f74006h.setValue(c32518b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ void m79580c(PunchViewModel punchViewModel, LiveData liveData, C32518b c32518b) {
        punchViewModel.getClass();
        if (!C20086d1.m79259b(c32518b) || !c32518b.m132375f()) {
            punchViewModel.f74005g.removeSource(liveData);
            if (C20086d1.m79259b(c32518b)) {
                punchViewModel.f74005g.setValue((CommonResponse) c32518b.f125855c);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ void m79581d(PunchViewModel punchViewModel, LiveData liveData, C32518b c32518b) {
        punchViewModel.getClass();
        if (!C20086d1.m79259b(c32518b) || !c32518b.m132375f()) {
            punchViewModel.f74004f.removeSource(liveData);
            if (C20086d1.m79259b(c32518b)) {
                punchViewModel.f74004f.setValue((PunchResponse) c32518b.f125855c);
            }
        }
    }

    /* renamed from: j */
    public int m79588j(List<PunchRecord> list) {
        int duty;
        if (!C22766f.m91330a(list)) {
            duty = list.get(list.size() - 1).getDuty();
        } else {
            duty = 2;
        }
        if (duty != 1) {
            return 1;
        }
        return 2;
    }

    /* renamed from: t */
    public void m79598t(AttWifiCard attWifiCard, int fid) {
        ASQueryParams aSQueryParamsM79585g;
        String strM79480C = C20143w1.m79480C(C20143w1.m79498o());
        String strM79499p = C20143w1.m79499p(C20143w1.m79498o());
        if (C20086d1.m79259b(attWifiCard)) {
            strM79480C = attWifiCard.getClockinDate();
        }
        if (C20086d1.m79259b(attWifiCard)) {
            aSQueryParamsM79585g = m79585g(attWifiCard.getDeptId(), attWifiCard.getUid());
            aSQueryParamsM79585g.setDate(strM79480C);
            aSQueryParamsM79585g.setShare(1);
            aSQueryParamsM79585g.setEnc(m79589k(strM79480C, strM79499p, attWifiCard.getDeptId()));
        } else {
            ASQueryParams aSQueryParamsM79585g2 = m79585g(String.valueOf(fid), AccountManager.m97946E().m97969F().getPuid());
            aSQueryParamsM79585g2.setDate(strM79480C);
            aSQueryParamsM79585g2.setEnc(m79589k(strM79480C, strM79499p, String.valueOf(fid)));
            aSQueryParamsM79585g = aSQueryParamsM79585g2;
        }
        this.f74000b.setValue(aSQueryParamsM79585g);
    }

    /* renamed from: w */
    public void m79601w(String latLng, String wifMac, String blueMacListStr, int fid) {
        String str;
        ASQueryParams aSQueryParamsM79583f = m79583f();
        if (fid >= 0) {
            aSQueryParamsM79583f.setDeptId(fid);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[bluetoothMacList=");
        sb2.append(blueMacListStr);
        sb2.append("]");
        sb2.append("[datetime=");
        sb2.append(aSQueryParamsM79583f.getDateTime());
        sb2.append("]");
        sb2.append("[deptId=");
        sb2.append(aSQueryParamsM79583f.getDeptId());
        sb2.append("]");
        sb2.append("[latLng=");
        String str2 = "";
        if (C26117w.m106865q(latLng)) {
            str = "";
        } else {
            str = latLng;
        }
        sb2.append(str);
        sb2.append("]");
        sb2.append("[sign=officeApp]");
        sb2.append("[uid=");
        sb2.append(aSQueryParamsM79583f.getUid());
        sb2.append("]");
        sb2.append("[wifiMac=");
        if (!C26117w.m106865q(wifMac)) {
            str2 = wifMac;
        }
        sb2.append(str2);
        sb2.append("]");
        sb2.append(C20077a2.m79228a());
        aSQueryParamsM79583f.setEnc(C33154n.m134641f(sb2.toString()));
        final LiveData<C32518b<CommonResponse>> liveDataM162854g = this.f73999a.m162854g(aSQueryParamsM79583f, wifMac, latLng, blueMacListStr);
        this.f74005g.addSource(liveDataM162854g, new Observer() { // from class: tk.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PunchViewModel.m79580c(this.f146892a, liveDataM162854g, (C32518b) obj);
            }
        });
    }
}
