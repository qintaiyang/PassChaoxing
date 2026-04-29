package com.chaoxing.mobile.webapp;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.webapp.C22887c;
import com.fanzhou.util.C26117w;
import com.google.gson.Gson;
import com.landicorp.android.band.LDBandControllerProxy;
import com.landicorp.android.band.bean.LDAlarmClockRecord;
import com.landicorp.android.band.bean.LDDeviceInfo;
import com.landicorp.android.band.bean.LDDisplayOptionSwitch;
import com.landicorp.android.band.bean.LDHeartRateRecord;
import com.landicorp.android.band.bean.LDPersonalInfo;
import com.landicorp.android.band.bean.LDReminderSwitch;
import com.landicorp.android.band.bean.LDSimpleSportData;
import com.landicorp.android.band.bean.LDSleepDayEnum;
import com.landicorp.android.band.bean.LDSleepRecord;
import com.landicorp.android.band.bean.LDSportDayEnum;
import com.landicorp.android.band.bean.LDSportRecord;
import com.landicorp.android.band.interfaces.LDUpdateFirmwareListener;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.pro.C30777bt;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p823op.C38269a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RunCmdHandler extends HandlerThread {
    public static final int RESULT_ERROR = 0;
    public static final int RESULT_SUCCESS = 1;
    private static final String TAG = "RunCmdHandler";
    public static final String TAG_CMD = "cmd";
    public static final String TAG_DATA = "data";
    public static final String TAG_MSG = "msg";
    public static final String TAG_RESULT = "result";
    private LDBandControllerProxy bandManager;
    private HandlerC22868b mCmdHandler;
    private Context mContext;
    private AsyncTaskC22869c mGetRealHeartTask;
    private InterfaceC22870d runCmdListener;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class UpdateResult implements Parcelable {
        public static final Parcelable.Creator<UpdateResult> CREATOR = new C22866a();
        public int progress;
        public int status;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.RunCmdHandler$UpdateResult$a */
        public class C22866a implements Parcelable.Creator<UpdateResult> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public UpdateResult createFromParcel(Parcel in2) {
                return new UpdateResult(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public UpdateResult[] newArray(int size) {
                return new UpdateResult[size];
            }
        }

        public UpdateResult() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public UpdateResult(Parcel in2) {
            this.progress = in2.readInt();
            this.status = in2.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.progress);
            dest.writeInt(this.status);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.RunCmdHandler$a */
    public class C22867a implements LDUpdateFirmwareListener {

        /* renamed from: a */
        public final /* synthetic */ UpdateResult f84456a;

        /* renamed from: b */
        public final /* synthetic */ JSONObject f84457b;

        public C22867a(final UpdateResult val$result, final JSONObject val$jsonObject) {
            this.f84456a = val$result;
            this.f84457b = val$jsonObject;
        }

        @Override // com.landicorp.android.band.interfaces.LDUpdateFirmwareListener
        public void updateComplete() {
            this.f84456a.status = 3;
            C6335d.m22919d().mo22909i(RunCmdHandler.TAG, "updateDate: status:3");
            try {
                this.f84457b.put("data", C41243d.m166798a().m107913D(this.f84456a));
                RunCmdHandler.this.setSuccessJson(this.f84457b);
                RunCmdHandler.this.sendResult(this.f84457b);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }

        @Override // com.landicorp.android.band.interfaces.LDUpdateFirmwareListener
        public void updateError(int i11) {
            this.f84456a.status = 2;
            C6335d.m22919d().mo22909i(RunCmdHandler.TAG, "updateDate: status:2");
            try {
                this.f84457b.put("data", C41243d.m166798a().m107913D(this.f84456a));
                RunCmdHandler.this.setErrorJson(this.f84457b, "更新出错");
                RunCmdHandler.this.sendResult(this.f84457b);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }

        @Override // com.landicorp.android.band.interfaces.LDUpdateFirmwareListener
        public void updateProgress(int i11) {
            C6335d.m22919d().mo22909i(RunCmdHandler.TAG, "updateDate: status:1\t progress:" + i11);
            UpdateResult updateResult = this.f84456a;
            updateResult.progress = i11;
            updateResult.status = 1;
            try {
                this.f84457b.put("data", C41243d.m166798a().m107913D(this.f84456a));
                RunCmdHandler.this.setSuccessJson(this.f84457b);
                RunCmdHandler.this.sendResult(this.f84457b);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.RunCmdHandler$b */
    public class HandlerC22868b extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC22868b() {
        }

        public HandlerC22868b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!RunCmdHandler.this.checkConnect()) {
                if (RunCmdHandler.this.runCmdListener != null) {
                    RunCmdHandler.this.runCmdListener.onDisconnect();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                try {
                    Bundle data = msg.getData();
                    jSONObject.put("cmd", msg.what);
                    int i11 = msg.what;
                    if (i11 != 65285) {
                        switch (i11) {
                            case 65:
                                RunCmdHandler.this.setPersionInfo(data, jSONObject);
                                break;
                            case 66:
                                RunCmdHandler.this.getPersionInfo(jSONObject);
                                break;
                            case 67:
                                RunCmdHandler.this.setSportGloas(data, jSONObject);
                                break;
                            case 68:
                                RunCmdHandler.this.getSportGloas(jSONObject);
                                break;
                            case 69:
                                RunCmdHandler.this.getEffctiveSportIndexs(jSONObject);
                                break;
                            case 70:
                                RunCmdHandler.this.getEffctiveSleepIndexs(jSONObject);
                                break;
                            case 71:
                                RunCmdHandler.this.getSimpleSportData(jSONObject);
                                break;
                            case 72:
                                RunCmdHandler.this.getSportData(jSONObject, data);
                                break;
                            case 73:
                                RunCmdHandler.this.getSleepData(jSONObject, data);
                                break;
                            default:
                                switch (i11) {
                                    case 80:
                                        RunCmdHandler.this.delSportData(jSONObject, data);
                                        break;
                                    case 81:
                                        RunCmdHandler.this.delSleepData(jSONObject, data);
                                        break;
                                    case 82:
                                        RunCmdHandler.this.getHeartData(jSONObject);
                                        break;
                                    case 83:
                                        RunCmdHandler.this.startRealHeart(jSONObject);
                                        break;
                                    case 84:
                                        RunCmdHandler.this.getLocalHeartData(jSONObject);
                                        break;
                                    case 85:
                                        RunCmdHandler.this.delLocalHeartData(jSONObject);
                                        break;
                                    case 86:
                                        RunCmdHandler.this.stopRealHeart(jSONObject);
                                        break;
                                    default:
                                        switch (i11) {
                                            case 40960:
                                                RunCmdHandler.this.getBattery(jSONObject);
                                                break;
                                            case 40961:
                                                RunCmdHandler.this.getBandInfo(jSONObject);
                                                break;
                                            case 40962:
                                                RunCmdHandler.this.syncTime(jSONObject);
                                                break;
                                            case C22887c.a.f84488d /* 40963 */:
                                                RunCmdHandler.this.findBand(jSONObject);
                                                break;
                                            case 40964:
                                                RunCmdHandler.this.bindBand(jSONObject);
                                                break;
                                            case C22887c.a.f84490f /* 40965 */:
                                                RunCmdHandler.this.restoreSetting(jSONObject);
                                                break;
                                            case C22887c.a.f84491g /* 40966 */:
                                                RunCmdHandler.this.updateDate(data, jSONObject);
                                                break;
                                            case C22887c.a.f84492h /* 40967 */:
                                                RunCmdHandler.this.setDisplayOptionSwitch(data, jSONObject);
                                                break;
                                            case C22887c.a.f84493i /* 40968 */:
                                                RunCmdHandler.this.getDisplayOptionSwitch(jSONObject);
                                                break;
                                            case C22887c.a.f84494j /* 40969 */:
                                                RunCmdHandler.this.setRemindSwitch(data, jSONObject);
                                                break;
                                            case C22887c.a.f84495k /* 40970 */:
                                                RunCmdHandler.this.getRemindSwitch(jSONObject);
                                                break;
                                            case C22887c.a.f84496l /* 40971 */:
                                                RunCmdHandler.this.setAlarmClock(data, jSONObject);
                                                break;
                                            case C22887c.a.f84497m /* 40972 */:
                                                RunCmdHandler.this.getAlarmClock(data, jSONObject);
                                                break;
                                        }
                                }
                        }
                    } else {
                        RunCmdHandler.this.cancelComment(jSONObject);
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            } catch (Exception unused) {
                RunCmdHandler.this.setErrorJson(jSONObject, "未知异常");
                RunCmdHandler.this.sendResult(jSONObject);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.RunCmdHandler$c */
    public class AsyncTaskC22869c extends AsyncTask<Void, Void, Void> {
        private boolean isStop;
        public transient NBSRunnableInspect nbsHandler;
        final /* synthetic */ RunCmdHandler this$0;

        private AsyncTaskC22869c(final RunCmdHandler this$0) {
            this.nbsHandler = new NBSRunnableInspect();
            this.this$0 = this$0;
            this.isStop = false;
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Void doInBackground(Void[] voids) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidDoInBackground2 = doInBackground2(voids);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidDoInBackground2;
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public Void doInBackground2(Void... voids) {
            NBSRunnableInstrumentation.preRunMethod(this);
            while (!this.isStop) {
                if (this.this$0.bandManager != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        int heartRate = this.this$0.bandManager.getHeartRate();
                        jSONObject.put("cmd", 83);
                        jSONObject.put("heartRate", heartRate);
                        this.this$0.setSuccessJson(jSONObject);
                        this.this$0.sendResult(jSONObject);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AsyncTaskC22869c(RunCmdHandler runCmdHandler, C22867a c22867a) {
            this(runCmdHandler);
            this.nbsHandler = new NBSRunnableInspect();
        }

        @Override // android.os.AsyncTask
        public void onCancelled() {
            super.onCancelled();
            this.isStop = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.RunCmdHandler$d */
    public interface InterfaceC22870d {
        /* renamed from: a */
        void mo91808a(String json);

        void onDisconnect();
    }

    public RunCmdHandler(Context context, String name) {
        super(name);
        this.mContext = context.getApplicationContext();
    }

    @Nullable
    private ExecutorData checkBundle(Bundle data, JSONObject jsonObject) throws JSONException {
        if (data == null) {
            setErrorJson(jsonObject, "参数传递出错");
            sendResult(jsonObject);
            return null;
        }
        ExecutorData executorData = (ExecutorData) data.getParcelable("data");
        if (executorData != null) {
            return executorData;
        }
        setErrorJson(jsonObject, "参数传递出错");
        sendResult(jsonObject);
        return null;
    }

    @Override // android.os.HandlerThread
    public boolean quit() {
        this.mCmdHandler = null;
        return super.quit();
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        super.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindBand(JSONObject jsonObject) throws JSONException {
        if (this.bandManager.bindBand()) {
            setSuccessJson(jsonObject);
            sendResult(jsonObject);
        } else {
            setErrorJson(jsonObject, "操作失败");
            sendResult(jsonObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelComment(JSONObject jsonObject) throws JSONException {
        this.bandManager.cancelCommand();
        setSuccessJson(jsonObject);
        sendResult(jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkConnect() {
        LDBandControllerProxy lDBandControllerProxy = this.bandManager;
        return lDBandControllerProxy != null && lDBandControllerProxy.isDeviceConnect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void delLocalHeartData(JSONObject jsonObject) throws JSONException {
        if (this.bandManager.clearHeartRateRecord()) {
            setSuccessJson(jsonObject);
            sendResult(jsonObject);
        } else {
            setErrorJson(jsonObject, "操作失败");
            sendResult(jsonObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void findBand(JSONObject jsonObject) throws JSONException {
        this.bandManager.findBand();
        setSuccessJson(jsonObject);
        sendResult(jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getBandInfo(JSONObject jsonObject) {
        try {
            LDDeviceInfo deviceInfo = this.bandManager.getDeviceInfo();
            if (deviceInfo != null) {
                setSuccessJson(jsonObject);
                setDataJson(jsonObject, new Gson().m107913D(deviceInfo));
                sendResult(jsonObject);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getBattery(JSONObject jsonObject) {
        try {
            int battery = this.bandManager.getBattery();
            setSuccessJson(jsonObject);
            jsonObject.put(C30777bt.f117949Z, battery);
            sendResult(jsonObject);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getDisplayOptionSwitch(JSONObject jsonObject) throws JSONException {
        LDDisplayOptionSwitch displayOptionSwitch = this.bandManager.getDisplayOptionSwitch();
        if (displayOptionSwitch == null) {
            setErrorJson(jsonObject, "没有拿到参数");
            sendResult(jsonObject);
        } else {
            setSuccessJson(jsonObject);
            setDataJson(jsonObject, C41243d.m166798a().m107913D(displayOptionSwitch));
            sendResult(jsonObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getEffctiveSleepIndexs(JSONObject jsonObject) throws JSONException {
        List<LDSleepDayEnum> effectiveSleepTagIndexs = this.bandManager.getEffectiveSleepTagIndexs();
        if (effectiveSleepTagIndexs == null || effectiveSleepTagIndexs.isEmpty()) {
            setErrorJson(jsonObject, "没取到数据");
            sendResult(jsonObject);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<LDSleepDayEnum> it = effectiveSleepTagIndexs.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(it.next().value()));
        }
        setDataJson(jsonObject, new Gson().m107913D(arrayList));
        setSuccessJson(jsonObject);
        sendResult(jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getEffctiveSportIndexs(JSONObject jsonObject) throws JSONException {
        List<LDSportDayEnum> effectiveSportTagIndexs = this.bandManager.getEffectiveSportTagIndexs();
        if (effectiveSportTagIndexs == null || effectiveSportTagIndexs.isEmpty()) {
            setErrorJson(jsonObject, "没取到数据");
            sendResult(jsonObject);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<LDSportDayEnum> it = effectiveSportTagIndexs.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(it.next().value()));
        }
        setDataJson(jsonObject, new Gson().m107913D(arrayList));
        setSuccessJson(jsonObject);
        sendResult(jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getHeartData(JSONObject jsonObject) throws JSONException {
        jsonObject.put("heartRate", this.bandManager.getHeartRate());
        setSuccessJson(jsonObject);
        sendResult(jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getLocalHeartData(JSONObject jsonObject) throws JSONException {
        List<LDHeartRateRecord> localHeartRateRecord = this.bandManager.getLocalHeartRateRecord();
        if (localHeartRateRecord == null || localHeartRateRecord.isEmpty()) {
            setErrorJson(jsonObject, "获取参数出错");
            sendResult(jsonObject);
        } else {
            jsonObject.put("data", new Gson().m107913D(localHeartRateRecord));
            setSuccessJson(jsonObject);
            sendResult(jsonObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getPersionInfo(JSONObject jsonObject) throws JSONException {
        LDPersonalInfo personalInfo = this.bandManager.getPersonalInfo();
        if (personalInfo == null) {
            setErrorJson(jsonObject, "没有取到数据");
            sendResult(jsonObject);
        } else {
            setDataJson(jsonObject, new Gson().m107913D(personalInfo));
            setSuccessJson(jsonObject);
            sendResult(jsonObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getRemindSwitch(JSONObject jsonObject) throws JSONException {
        LDReminderSwitch remind = this.bandManager.getRemind();
        if (remind == null) {
            setErrorJson(jsonObject, "没有拿到参数");
            sendResult(jsonObject);
        } else {
            setSuccessJson(jsonObject);
            setDataJson(jsonObject, C41243d.m166798a().m107913D(remind));
            sendResult(jsonObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getSimpleSportData(JSONObject jsonObject) throws JSONException {
        LDSimpleSportData simpleSportData = this.bandManager.getSimpleSportData();
        if (simpleSportData == null) {
            setErrorJson(jsonObject, "没取到数据");
            sendResult(jsonObject);
        } else {
            setDataJson(jsonObject, new Gson().m107913D(simpleSportData));
            setSuccessJson(jsonObject);
            sendResult(jsonObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getSportGloas(JSONObject jsonObject) throws JSONException {
        jsonObject.put("sportGloas", this.bandManager.getSportGoals());
        setSuccessJson(jsonObject);
        sendResult(jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restoreSetting(JSONObject jsonObject) throws JSONException {
        this.bandManager.restoreFactorySettings();
        setSuccessJson(jsonObject);
        sendResult(jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendResult(JSONObject jsonObject) {
        InterfaceC22870d interfaceC22870d = this.runCmdListener;
        if (interfaceC22870d != null) {
            interfaceC22870d.mo91808a(jsonObject.toString());
        }
    }

    private void setDataJson(JSONObject jsonObject, String json) throws JSONException {
        jsonObject.put("data", json);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayOptionSwitch(Bundle data, JSONObject jsonObject) throws JSONException {
        try {
            ExecutorData executorDataCheckBundle = checkBundle(data, jsonObject);
            if (executorDataCheckBundle == null) {
                return;
            }
            LDDisplayOptionSwitch displayOptionSwitch = executorDataCheckBundle.getDisplayOptionSwitch();
            if (displayOptionSwitch == null) {
                setErrorJson(jsonObject, "没有拿到参数");
                sendResult(jsonObject);
            } else {
                this.bandManager.setDisplayOptionSwitch(displayOptionSwitch);
                setSuccessJson(jsonObject);
                sendResult(jsonObject);
            }
        } catch (Exception e11) {
            setErrorJson(jsonObject, "没有拿到参数");
            sendResult(jsonObject);
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorJson(JSONObject jsonObject, String msg) throws JSONException {
        jsonObject.put("result", 0);
        jsonObject.put("msg", msg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSuccessJson(JSONObject jsonObject) throws JSONException {
        jsonObject.put("result", 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRealHeart(JSONObject jsonObject) throws JSONException {
        if (this.bandManager.startRealTimeHeartRate()) {
            setSuccessJson(jsonObject);
            sendResult(jsonObject);
        } else {
            setErrorJson(jsonObject, "操作失败");
            sendResult(jsonObject);
        }
        AsyncTaskC22869c asyncTaskC22869c = new AsyncTaskC22869c(this, null);
        this.mGetRealHeartTask = asyncTaskC22869c;
        asyncTaskC22869c.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopRealHeart(JSONObject jsonObject) throws JSONException {
        AsyncTaskC22869c asyncTaskC22869c = this.mGetRealHeartTask;
        if (asyncTaskC22869c != null) {
            asyncTaskC22869c.onCancelled();
        }
        if (this.bandManager.stopRealTimeHeartRate()) {
            setSuccessJson(jsonObject);
            sendResult(jsonObject);
        } else {
            setErrorJson(jsonObject, "操作失败");
            sendResult(jsonObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncTime(JSONObject jsonObject) {
        this.bandManager.setSysTime(new Date());
        try {
            setSuccessJson(jsonObject);
            sendResult(jsonObject);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDate(Bundle data, JSONObject jsonObject) {
        try {
            ExecutorData executorDataCheckBundle = checkBundle(data, jsonObject);
            if (executorDataCheckBundle != null && executorDataCheckBundle.getDownloadDate() != null) {
                String str = executorDataCheckBundle.getDownloadDate().name;
                String address = executorDataCheckBundle.getAddress();
                if (!C26117w.m106867s(str) && !C26117w.m106867s(address)) {
                    C6335d.m22919d().mo22909i(TAG, "updateDate: filename:" + str);
                    C6335d.m22919d().mo22909i(TAG, "updateDate: address:" + address);
                    this.bandManager.updateFirmware(address, new File(C38269a.m158002b(this.mContext, C38269a.f141192b).getDirectory(), str).getAbsolutePath(), new C22867a(new UpdateResult(), jsonObject));
                    setSuccessJson(jsonObject);
                    sendResult(jsonObject);
                    return;
                }
                setErrorJson(jsonObject, "地址为空");
                sendResult(jsonObject);
            }
        } catch (JSONException e11) {
            try {
                setErrorJson(jsonObject, "更新出错");
                sendResult(jsonObject);
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
            e11.printStackTrace();
        }
    }

    public void init(LDBandControllerProxy bandManager) {
        this.bandManager = bandManager;
        start();
        this.mCmdHandler = new HandlerC22868b(getLooper());
    }

    public boolean isConnect() {
        LDBandControllerProxy lDBandControllerProxy = this.bandManager;
        if (lDBandControllerProxy != null) {
            return lDBandControllerProxy.isDeviceConnect();
        }
        return false;
    }

    public void sendCmdMessage(int cmd, ExecutorData data) {
        if (this.mCmdHandler != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = cmd;
            Bundle bundle = new Bundle();
            bundle.putParcelable("data", data);
            messageObtain.setData(bundle);
            this.mCmdHandler.sendMessage(messageObtain);
        }
    }

    public void setRunCmdListener(InterfaceC22870d runCmdListener) {
        this.runCmdListener = runCmdListener;
    }

    public RunCmdHandler(Context context, String name, int priority) {
        super(name, priority);
        this.mContext = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void delSleepData(JSONObject jsonObject, Bundle data) throws JSONException {
        ExecutorData executorDataCheckBundle = checkBundle(data, jsonObject);
        if (executorDataCheckBundle == null) {
            return;
        }
        List<String> days = executorDataCheckBundle.getDays();
        if (days != null && !days.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = days.iterator();
            while (it.hasNext()) {
                arrayList.add(LDSleepDayEnum.fromValue(Integer.parseInt(it.next())));
            }
            this.bandManager.delSleepRecord(arrayList);
            setSuccessJson(jsonObject);
            sendResult(jsonObject);
            return;
        }
        setErrorJson(jsonObject, "参数解析出错");
        sendResult(jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void delSportData(JSONObject jsonObject, Bundle data) throws JSONException {
        ExecutorData executorDataCheckBundle = checkBundle(data, jsonObject);
        if (executorDataCheckBundle == null) {
            return;
        }
        List<String> days = executorDataCheckBundle.getDays();
        if (days != null && !days.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = days.iterator();
            while (it.hasNext()) {
                arrayList.add(LDSportDayEnum.fromValue(Integer.parseInt(it.next())));
            }
            this.bandManager.delSportRecord(arrayList);
            setSuccessJson(jsonObject);
            sendResult(jsonObject);
            return;
        }
        setErrorJson(jsonObject, "参数解析出错");
        sendResult(jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getAlarmClock(Bundle data, JSONObject jsonObject) throws JSONException {
        ExecutorData executorDataCheckBundle = checkBundle(data, jsonObject);
        if (executorDataCheckBundle != null && executorDataCheckBundle.getLdAlarmIdEnum() != null) {
            LDAlarmClockRecord alarmClock = this.bandManager.getAlarmClock(executorDataCheckBundle.getLdAlarmIdEnum());
            if (alarmClock == null) {
                setErrorJson(jsonObject, "没有拿到数据");
                sendResult(jsonObject);
                return;
            } else {
                setSuccessJson(jsonObject);
                setDataJson(jsonObject, C41243d.m166798a().m107913D(alarmClock));
                sendResult(jsonObject);
                return;
            }
        }
        setErrorJson(jsonObject, "没有拿到参数");
        sendResult(jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getSleepData(JSONObject jsonObject, Bundle data) throws JSONException {
        ExecutorData executorDataCheckBundle = checkBundle(data, jsonObject);
        if (executorDataCheckBundle == null) {
            return;
        }
        LDSleepDayEnum lDSleepDayEnumFromValue = LDSleepDayEnum.fromValue(executorDataCheckBundle.getDay());
        if (lDSleepDayEnumFromValue == null) {
            setErrorJson(jsonObject, "参数解析失败");
            sendResult(jsonObject);
            return;
        }
        LDSleepRecord sleepRecord = this.bandManager.getSleepRecord(lDSleepDayEnumFromValue);
        if (sleepRecord == null) {
            setErrorJson(jsonObject, "获取数据为空");
        }
        setDataJson(jsonObject, new Gson().m107913D(sleepRecord));
        setSuccessJson(jsonObject);
        sendResult(jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getSportData(JSONObject jsonObject, Bundle data) throws JSONException {
        ExecutorData executorDataCheckBundle = checkBundle(data, jsonObject);
        if (executorDataCheckBundle == null) {
            return;
        }
        LDSportDayEnum lDSportDayEnumFromValue = LDSportDayEnum.fromValue(executorDataCheckBundle.getDay());
        if (lDSportDayEnumFromValue == null) {
            setErrorJson(jsonObject, "参数解析失败");
            sendResult(jsonObject);
            return;
        }
        LDSportRecord sportRecord = this.bandManager.getSportRecord(lDSportDayEnumFromValue);
        if (sportRecord == null) {
            setErrorJson(jsonObject, "获取数据为空");
        }
        setDataJson(jsonObject, new Gson().m107913D(sportRecord));
        setSuccessJson(jsonObject);
        sendResult(jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlarmClock(Bundle data, JSONObject jsonObject) throws JSONException {
        ExecutorData executorDataCheckBundle = checkBundle(data, jsonObject);
        if (executorDataCheckBundle != null && executorDataCheckBundle.getLdAlarmClockRecord() != null && executorDataCheckBundle.getLdAlarmIdEnum() != null) {
            this.bandManager.setAlarmClock(executorDataCheckBundle.getLdAlarmIdEnum(), executorDataCheckBundle.getLdAlarmClockRecord());
            setSuccessJson(jsonObject);
            sendResult(jsonObject);
            return;
        }
        setErrorJson(jsonObject, "没有拿到参数");
        sendResult(jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPersionInfo(Bundle data, JSONObject jsonObject) {
        try {
            ExecutorData executorDataCheckBundle = checkBundle(data, jsonObject);
            if (executorDataCheckBundle == null) {
                return;
            }
            LDPersonalInfo ldPersonalInfo = executorDataCheckBundle.getLdPersonalInfo();
            if (ldPersonalInfo == null) {
                setErrorJson(jsonObject, "参数传递出错");
                sendResult(jsonObject);
            } else {
                this.bandManager.setPersonalInfo(ldPersonalInfo);
                setSuccessJson(jsonObject);
                sendResult(jsonObject);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRemindSwitch(Bundle data, JSONObject jsonObject) throws JSONException {
        ExecutorData executorDataCheckBundle = checkBundle(data, jsonObject);
        if (executorDataCheckBundle != null && executorDataCheckBundle.getLdReminderSwitch() != null) {
            this.bandManager.setRemind(executorDataCheckBundle.getLdReminderSwitch());
            setSuccessJson(jsonObject);
            sendResult(jsonObject);
            return;
        }
        setErrorJson(jsonObject, "没有拿到参数");
        sendResult(jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSportGloas(Bundle data, JSONObject jsonObject) throws JSONException {
        ExecutorData executorDataCheckBundle = checkBundle(data, jsonObject);
        if (executorDataCheckBundle == null) {
            setErrorJson(jsonObject, "参数传递出错");
            sendResult(jsonObject);
        } else {
            this.bandManager.setSportGoals(executorDataCheckBundle.getSportGloas());
            setSuccessJson(jsonObject);
            sendResult(jsonObject);
        }
    }
}
