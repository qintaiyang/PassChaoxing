package com.ksy.statlibrary.interval;

import android.util.Log;
import com.ksy.statlibrary.log.LogClient;
import com.ksy.statlibrary.util.Constants;
import com.ksy.statlibrary.util.PreferenceUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class IntervalTask extends Thread {
    private static final int READ_TIME_OUT_MILLS = 5000;
    public static final int TIMEOUT_MILLIS = 5000;
    private final String mAuthUrlSuffix;
    private IntervalResultListener mCallback;

    public IntervalTask(IntervalResultListener intervalResultListener, String str) {
        this.mCallback = intervalResultListener;
        this.mAuthUrlSuffix = str;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws IOException {
        super.run();
        try {
            URL url = new URL(Constants.LOG_SERVER_INTERVAL_URL + this.mAuthUrlSuffix);
            if (LogClient.getInstance().isEnableLog()) {
                Log.d("auth", "url = " + url.toString());
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setReadTimeout(5000);
            if (httpURLConnection.getResponseCode() == 200) {
                InputStreamReader inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                StringBuffer stringBuffer = new StringBuffer("");
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        stringBuffer.append(line);
                    } else {
                        try {
                            break;
                        } catch (JSONException e11) {
                            e11.printStackTrace();
                            IntervalResultListener intervalResultListener = this.mCallback;
                            if (intervalResultListener != null) {
                                intervalResultListener.onGetIntervalFailure(2000, "json result parse failed");
                            }
                        }
                    }
                }
                JSONObject jSONObject = new JSONObject(stringBuffer.toString());
                int i11 = jSONObject.getInt("errno");
                if (i11 == 0) {
                    int i12 = jSONObject.getInt("interval");
                    IntervalResultListener intervalResultListener2 = this.mCallback;
                    if (intervalResultListener2 != null) {
                        intervalResultListener2.onGetIntervalSuccess(i11, i12);
                        PreferenceUtil.saveInterval(i12);
                        PreferenceUtil.saveLastIntervalTime(System.currentTimeMillis());
                    }
                } else {
                    String string = jSONObject.getString("errmsg");
                    IntervalResultListener intervalResultListener3 = this.mCallback;
                    if (intervalResultListener3 != null) {
                        intervalResultListener3.onGetIntervalFailure(i11, string);
                    }
                }
                inputStreamReader.close();
                bufferedReader.close();
            } else {
                int responseCode = httpURLConnection.getResponseCode();
                IntervalResultListener intervalResultListener4 = this.mCallback;
                if (intervalResultListener4 != null) {
                    intervalResultListener4.onGetIntervalFailure(responseCode, null);
                }
            }
            httpURLConnection.disconnect();
        } catch (IOException e12) {
            e12.printStackTrace();
        }
    }
}
