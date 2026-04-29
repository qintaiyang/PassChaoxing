package com.tencent.cloud.stream.tts;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.tencent.cloud.stream.tts.core.exception.SynthesizerException;
import com.tencent.cloud.stream.tts.core.exception.SynthesizerExceptionType;
import com.tencent.cloud.stream.tts.core.p444ws.Connection;
import com.tencent.cloud.stream.tts.core.p444ws.ConnectionProfile;
import com.tencent.cloud.stream.tts.core.p444ws.Credential;
import com.tencent.cloud.stream.tts.core.p444ws.SpeechClient;
import com.tencent.cloud.stream.tts.core.p444ws.StateMachine;
import com.tencent.cloud.stream.tts.core.utils.AAILogger;
import com.tencent.cloud.stream.tts.core.utils.SignBuilder;
import com.tencent.cloud.stream.tts.core.utils.SignHelper;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FlowingSpeechSynthesizer extends StateMachine {
    public static final String TAG = "FlowingSpeechSynthesizer";
    private SpeechClient client;
    protected Connection conn;
    private Credential credential;
    protected AtomicLong lastSendTime;
    private FlowingSpeechSynthesizerListener listener;
    private FlowingSpeechSynthesizerRequest request;
    private final String sessionId;
    private final CountDownLatch startLatch;
    private final CountDownLatch stopLatch;

    public void start() throws Exception {
        start(60000L);
    }

    public void stop() throws Exception {
        stop(500L);
    }

    private String newWsRequestMessage(String text, String action) {
        HashMap map = new HashMap();
        map.put("session_id", this.request.getSessionId());
        map.put("message_id", UUID.randomUUID().toString());
        map.put("data", text);
        map.put("action", action);
        return new Gson().m107913D(map);
    }

    public void cancel() {
        AAILogger.m122759d(TAG, "cancel");
        SpeechClient speechClient = this.client;
        if (speechClient != null) {
            speechClient.cancel();
        }
    }

    public SpeechClient getClient() {
        return this.client;
    }

    public Credential getCredential() {
        return this.credential;
    }

    public FlowingSpeechSynthesizerListener getListener() {
        return this.listener;
    }

    public FlowingSpeechSynthesizerRequest getRequest() {
        return this.request;
    }

    public void markClosed() {
        String str = TAG;
        AAILogger.m122759d(str, String.format("sessionId:%s, markClosed change state from %s", this.sessionId, this.state));
        StateMachine.State stateClosed = this.state.closed();
        this.state = stateClosed;
        AAILogger.m122759d(str, String.format("sessionId:%s, markClosed change state to %s", this.sessionId, stateClosed));
        CountDownLatch countDownLatch = this.startLatch;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
        CountDownLatch countDownLatch2 = this.stopLatch;
        if (countDownLatch2 != null) {
            countDownLatch2.countDown();
        }
    }

    public void markComplete() {
        String str = TAG;
        AAILogger.m122759d(str, String.format("sessionId:%s, markComplete change state from %s", this.sessionId, this.state));
        StateMachine.State stateComplete = this.state.complete();
        this.state = stateComplete;
        AAILogger.m122759d(str, String.format("sessionId: %s, markComplete change state to %s", this.sessionId, stateComplete));
        SpeechClient speechClient = this.client;
        if (speechClient != null) {
            speechClient.disconnect();
        }
        CountDownLatch countDownLatch = this.stopLatch;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    public void markFail() {
        String str = TAG;
        AAILogger.m122759d(str, String.format("sessionId:%s, markFail change state from %s", this.sessionId, this.state));
        StateMachine.State stateFail = this.state.fail();
        this.state = stateFail;
        AAILogger.m122759d(str, String.format("sessionId:%s, markFail change state to %s ", this.sessionId, stateFail));
        CountDownLatch countDownLatch = this.startLatch;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
        CountDownLatch countDownLatch2 = this.stopLatch;
        if (countDownLatch2 != null) {
            countDownLatch2.countDown();
        }
    }

    public void markReady() {
        String str = TAG;
        AAILogger.m122759d(str, String.format("sessionId:%s,markReady change state from %s", this.sessionId, this.state));
        StateMachine.State stateSend = this.state.send();
        this.state = stateSend;
        AAILogger.m122759d(str, String.format("sessionId:%s, markReady change state to %s", this.sessionId, stateSend));
        CountDownLatch countDownLatch = this.startLatch;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    public void process(String text) throws Exception {
        StateMachine.State state = this.state;
        StateMachine.State state2 = StateMachine.State.STATE_COMPLETE;
        if (state == state2) {
            AAILogger.m122761i(TAG, String.format("state is %s stop send", state2));
            return;
        }
        if (this.lastSendTime.get() != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.lastSendTime.get();
            if (jCurrentTimeMillis > 5000) {
                AAILogger.m122762w(TAG, String.format("too large binary send interval: %d million second", Long.valueOf(jCurrentTimeMillis)));
            }
        }
        this.state.checkSend();
        if (this.conn == null) {
            String str = String.format("Connection is null, current_task_id: %s, state: %s", this.sessionId, this.state);
            AAILogger.m122760e(TAG, str);
            throw new SynthesizerException(SynthesizerExceptionType.SEND_TEXT_FAIL, str);
        }
        try {
            this.conn.sendText(newWsRequestMessage(text, TtsConstant.getFlowingSpeechSynthesizer_ACTION_SYNTHESIS()));
            this.lastSendTime.set(System.currentTimeMillis());
        } catch (Exception e11) {
            String str2 = String.format("fail to send text,current_task_id: %s, state: %s, e: %s", this.sessionId, this.state, e11.getLocalizedMessage());
            AAILogger.m122760e(TAG, str2);
            throw new SynthesizerException(SynthesizerExceptionType.SEND_TEXT_FAIL, str2);
        }
    }

    public void setClient(SpeechClient client) {
        this.client = client;
    }

    public void setCredential(Credential credential) {
        this.credential = credential;
    }

    public void setListener(FlowingSpeechSynthesizerListener listener) {
        this.listener = listener;
    }

    public void setRequest(FlowingSpeechSynthesizerRequest request) {
        this.request = request;
    }

    public void start(long milliSeconds) throws Exception {
        String str = TAG;
        AAILogger.m122759d(str, "start");
        this.state.checkStart();
        AAILogger.m122759d(str, String.format("sessionId:%s,start change state from %s.", this.sessionId, this.state));
        StateMachine.State stateStart = this.state.start();
        this.state = stateStart;
        AAILogger.m122759d(str, String.format("sessionId:%s,start change state to %s.", this.sessionId, stateStart));
        this.request.setSecretid(this.credential.getSecretId());
        this.request.setTimestamp(Long.valueOf(System.currentTimeMillis() / 1000));
        this.request.setExpired(Long.valueOf((System.currentTimeMillis() / 1000) + 86400));
        Map<String, Object> treeMap = this.request.toTreeMap();
        String str2 = TtsConstant.DEFAULT_TTS_V2_SIGN_PREFIX + SignHelper.createUrl(treeMap);
        AAILogger.m122759d(str, str2);
        String strBase64_hmac_sha1 = SignBuilder.base64_hmac_sha1(str2, this.credential.getSecretKey());
        String str3 = TtsConstant.DEFAULT_TTS_V2_REQ_URL + SignHelper.createUrl(SignHelper.encode(treeMap)) + "&Signature=" + URLEncoder.encode(strBase64_hmac_sha1, "UTF-8");
        AAILogger.m122759d(str, str3);
        this.conn = this.client.connect(new ConnectionProfile(strBase64_hmac_sha1, str3, TtsConstant.DEFAULT_HOST, this.credential.getToken()), this.listener);
        if (this.startLatch.await(milliSeconds, TimeUnit.MILLISECONDS)) {
            return;
        }
        String str4 = String.format("timeout after %d ms waiting for start confirmation.sessionId:%s,state:%s", Long.valueOf(milliSeconds), this.sessionId, this.state);
        AAILogger.m122760e(str, str4);
        throw new SynthesizerException(SynthesizerExceptionType.START_SYNTHESIZER_FAIL, str4);
    }

    public void stop(long milliSeconds) throws Exception {
        String str = TAG;
        AAILogger.m122759d(str, "stop");
        StateMachine.State state = this.state;
        StateMachine.State state2 = StateMachine.State.STATE_COMPLETE;
        if (state == state2) {
            AAILogger.m122761i(str, String.format("state is %s stop message is discarded", state2));
            return;
        }
        state.checkStop();
        this.state = this.state.stopSend();
        if (this.conn != null) {
            String strNewWsRequestMessage = newWsRequestMessage("", TtsConstant.getFlowingSpeechSynthesizer_ACTION_COMPLETE());
            AAILogger.m122759d(str, strNewWsRequestMessage);
            this.conn.sendText(strNewWsRequestMessage);
            if (milliSeconds <= 0) {
                this.stopLatch.await();
            } else {
                if (this.stopLatch.await(milliSeconds, TimeUnit.MILLISECONDS)) {
                    return;
                }
                AAILogger.m122760e(str, String.format("timeout after %d ms waiting for stop confirmation.sessionId: %s, state: %s", Long.valueOf(milliSeconds), this.sessionId, this.state));
            }
        }
    }

    public FlowingSpeechSynthesizer(SpeechClient client, Credential credential, FlowingSpeechSynthesizerRequest request, FlowingSpeechSynthesizerListener listener) throws SynthesizerException {
        String string = UUID.randomUUID().toString();
        this.sessionId = string;
        this.lastSendTime = new AtomicLong(-1L);
        AAILogger.m122759d(TAG, "init");
        if (client != null) {
            if (credential != null) {
                if (request != null) {
                    if (listener != null) {
                        if (!TextUtils.isEmpty(credential.getAppid())) {
                            if (!TextUtils.isEmpty(credential.getSecretId())) {
                                if (!TextUtils.isEmpty(credential.getSecretKey())) {
                                    if (request.getSessionId() == null) {
                                        request.setSessionId(string);
                                    }
                                    request.setAction("TextToStreamAudioWSv2");
                                    request.setAppId(Integer.valueOf(credential.getAppid()));
                                    this.request = request;
                                    this.credential = credential;
                                    this.client = client;
                                    this.listener = listener;
                                    this.stopLatch = new CountDownLatch(1);
                                    this.startLatch = new CountDownLatch(1);
                                    listener.setSpeechSynthesizer(this);
                                    return;
                                }
                                throw new SynthesizerException(SynthesizerExceptionType.SECRETKEY_IS_EMPTY);
                            }
                            throw new SynthesizerException(SynthesizerExceptionType.SECRETID_IS_EMPTY);
                        }
                        throw new SynthesizerException(SynthesizerExceptionType.APPID_IS_EMPTY);
                    }
                    throw new SynthesizerException(SynthesizerExceptionType.LISTENER_CANNOT_BE_NULL);
                }
                throw new SynthesizerException(SynthesizerExceptionType.REQUEST_CANNOT_BE_NULL);
            }
            throw new SynthesizerException(SynthesizerExceptionType.CREDENTIAL_CANNOT_BE_NULL);
        }
        throw new SynthesizerException(SynthesizerExceptionType.CLIENT_CANNOT_BE_NULL);
    }

    public static String version() {
        return BuildConfig.SDK_VERSION;
    }
}
