package com.hyphenate.chat;

import androidx.annotation.NonNull;
import com.hyphenate.EMCallBack;
import com.hyphenate.EMContactListener;
import com.hyphenate.EMValueCallBack;
import com.hyphenate.chat.adapter.EMAContact;
import com.hyphenate.chat.adapter.EMAContactListener;
import com.hyphenate.chat.adapter.EMAContactManager;
import com.hyphenate.chat.adapter.EMAError;
import com.hyphenate.exceptions.HyphenateException;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMContactManager {
    EMAContactManager emaObject;
    EMClient mClient;
    private List<EMContactListener> contactListeners = Collections.synchronizedList(new ArrayList());
    private EMAContactListenerImpl contactImpl = new EMAContactListenerImpl();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class EMAContactListenerImpl extends EMAContactListener {
        public EMAContactListenerImpl() {
        }

        @Override // com.hyphenate.chat.adapter.EMAContactListener, com.hyphenate.chat.adapter.EMAContactListenerInterface
        public void onContactAdded(String str) {
            synchronized (EMContactManager.this.contactListeners) {
                try {
                    Iterator it = EMContactManager.this.contactListeners.iterator();
                    while (it.hasNext()) {
                        ((EMContactListener) it.next()).onContactAdded(str);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAContactListener, com.hyphenate.chat.adapter.EMAContactListenerInterface
        public void onContactAgreed(String str) {
            synchronized (EMContactManager.this.contactListeners) {
                try {
                    Iterator it = EMContactManager.this.contactListeners.iterator();
                    while (it.hasNext()) {
                        ((EMContactListener) it.next()).onFriendRequestAccepted(str);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAContactListener, com.hyphenate.chat.adapter.EMAContactListenerInterface
        public void onContactInvited(String str, String str2) {
            synchronized (EMContactManager.this.contactListeners) {
                try {
                    Iterator it = EMContactManager.this.contactListeners.iterator();
                    while (it.hasNext()) {
                        ((EMContactListener) it.next()).onContactInvited(str, str2);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAContactListener, com.hyphenate.chat.adapter.EMAContactListenerInterface
        public void onContactRefused(String str) {
            synchronized (EMContactManager.this.contactListeners) {
                try {
                    Iterator it = EMContactManager.this.contactListeners.iterator();
                    while (it.hasNext()) {
                        ((EMContactListener) it.next()).onFriendRequestDeclined(str);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }

        @Override // com.hyphenate.chat.adapter.EMAContactListener, com.hyphenate.chat.adapter.EMAContactListenerInterface
        public void onContactDeleted(String str) {
            EMClient.getInstance().chatManager().caches.remove(str);
            synchronized (EMContactManager.this.contactListeners) {
                try {
                    Iterator it = EMContactManager.this.contactListeners.iterator();
                    while (it.hasNext()) {
                        ((EMContactListener) it.next()).onContactDeleted(str);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    public void asyncFetchAllContactsFromServer(final EMValueCallBack<List<EMContact>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMContactManager.13
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    List<EMAContact> listFetchAllContactsFromServer = EMContactManager.this.emaObject.fetchAllContactsFromServer(eMAError);
                    EMContactManager.this.handleError(eMAError);
                    if (eMValueCallBack != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i11 = 0; i11 < listFetchAllContactsFromServer.size(); i11++) {
                            if (listFetchAllContactsFromServer.get(i11) != null) {
                                arrayList.add(new EMContact(listFetchAllContactsFromServer.get(i11)));
                            }
                        }
                        eMValueCallBack.onSuccess(arrayList);
                    }
                } catch (HyphenateException e11) {
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void deleteContact(String str) throws HyphenateException {
        deleteContact(str, false);
    }

    public void acceptInvitation(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.acceptInvitation(str, eMAError);
        handleError(eMAError);
    }

    public void addContact(String str, String str2) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.inviteContact(str, str2, eMAError);
        handleError(eMAError);
    }

    public void addUserToBlackList(String str, boolean z11) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.addToBlackList(str, z11, eMAError);
        handleError(eMAError);
    }

    public void asyncFetchAllContactsFromServer(final int i11, final String str, final EMValueCallBack<EMCursorResult<EMContact>> eMValueCallBack) {
        this.mClient.execute(new Runnable() { // from class: com.hyphenate.chat.x
            @Override // java.lang.Runnable
            public final void run() {
                EMContactManager.m112929a(this.f105631a, i11, str, eMValueCallBack);
            }
        });
    }

    public void declineInvitation(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.declineInvitation(str, eMAError);
        handleError(eMAError);
    }

    public void deleteContact(String str, boolean z11) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.deleteContact(str, eMAError, z11);
        EMClient.getInstance().chatManager().caches.remove(str);
        handleError(eMAError);
    }

    public EMContact fetchContactFromLocal(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        EMAContact eMAContactFetchContactFromLocal = this.emaObject.fetchContactFromLocal(str, eMAError);
        handleError(eMAError);
        if (eMAContactFetchContactFromLocal == null) {
            return null;
        }
        return new EMContact(eMAContactFetchContactFromLocal);
    }

    public List<String> getAllContactsFromServer() throws HyphenateException {
        EMAError eMAError = new EMAError();
        List<String> contactsFromServer = this.emaObject.getContactsFromServer(eMAError);
        handleError(eMAError);
        return contactsFromServer;
    }

    public List<String> getBlackListFromServer() throws HyphenateException {
        EMAError eMAError = new EMAError();
        List<String> blackListFromServer = this.emaObject.getBlackListFromServer(eMAError);
        handleError(eMAError);
        return blackListFromServer;
    }

    public List<String> getBlackListUsernames() {
        return this.emaObject.getBlackListFromDB(new EMAError());
    }

    public List<String> getContactsFromDB(EMAError eMAError) {
        return this.emaObject.getContactsFromDB(eMAError);
    }

    public List<String> getContactsFromLocal() throws HyphenateException {
        EMAError eMAError = new EMAError();
        List<String> contactsFromDB = getContactsFromDB(eMAError);
        handleError(eMAError);
        return contactsFromDB;
    }

    public List<String> getSelfIdsOnOtherPlatform() throws HyphenateException {
        EMAError eMAError = new EMAError();
        List<String> selfIdsOnOtherPlatform = this.emaObject.getSelfIdsOnOtherPlatform(eMAError);
        handleError(eMAError);
        return selfIdsOnOtherPlatform;
    }

    public void removeContactListener(EMContactListener eMContactListener) {
        this.contactListeners.remove(eMContactListener);
    }

    public void removeUserFromBlackList(String str) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.removeFromBlackList(str, eMAError);
        handleError(eMAError);
    }

    public void saveBlackList(List<String> list) throws HyphenateException {
        EMAError eMAError = new EMAError();
        this.emaObject.saveBlackList(list, eMAError);
        handleError(eMAError);
    }

    public void setContactListener(EMContactListener eMContactListener) {
        if (this.contactListeners.contains(eMContactListener)) {
            return;
        }
        this.contactListeners.add(eMContactListener);
    }

    public EMContactManager(EMClient eMClient, EMAContactManager eMAContactManager) {
        this.mClient = eMClient;
        EMAContactManager eMAContactManager2 = new EMAContactManager(eMAContactManager);
        this.emaObject = eMAContactManager2;
        eMAContactManager2.registerContactListener(this.contactImpl);
    }

    /* renamed from: a */
    public static /* synthetic */ void m112929a(EMContactManager eMContactManager, int i11, String str, EMValueCallBack eMValueCallBack) {
        eMContactManager.getClass();
        try {
            EMAError eMAError = new EMAError();
            EMCursorResult<EMAContact> eMCursorResultFetchAllContactsFromServer = eMContactManager.emaObject.fetchAllContactsFromServer(i11, str, eMAError);
            eMContactManager.handleError(eMAError);
            List list = (List) eMCursorResultFetchAllContactsFromServer.getData();
            ArrayList arrayList = new ArrayList();
            for (int i12 = 0; i12 < list.size(); i12++) {
                if (list.get(i12) != null) {
                    arrayList.add(new EMContact((EMAContact) list.get(i12)));
                }
            }
            EMCursorResult eMCursorResult = new EMCursorResult();
            eMCursorResult.setCursor(eMCursorResultFetchAllContactsFromServer.getCursor());
            eMCursorResult.setData(arrayList);
            if (eMValueCallBack != null) {
                eMValueCallBack.onSuccess(eMCursorResult);
            }
        } catch (HyphenateException e11) {
            if (eMValueCallBack != null) {
                eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleError(EMAError eMAError) throws HyphenateException {
        if (eMAError.errCode() == 0) {
        } else {
            throw new HyphenateException(eMAError);
        }
    }

    public void asyncAcceptInvitation(final String str, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMContactManager.8
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMContactManager.this.acceptInvitation(str);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncAddContact(final String str, final String str2, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMContactManager.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMContactManager.this.addContact(str, str2);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncAddUserToBlackList(final String str, final boolean z11, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMContactManager.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMContactManager.this.addUserToBlackList(str, z11);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncDeclineInvitation(final String str, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMContactManager.9
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMContactManager.this.declineInvitation(str);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncDeleteContact(final String str, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMContactManager.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMContactManager.this.deleteContact(str);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncFetchAllContactsFromLocal(final EMValueCallBack<List<EMContact>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMContactManager.12
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    List<EMAContact> listFetchAllContactsFromLocal = EMContactManager.this.emaObject.fetchAllContactsFromLocal(eMAError);
                    EMContactManager.this.handleError(eMAError);
                    if (eMValueCallBack != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i11 = 0; i11 < listFetchAllContactsFromLocal.size(); i11++) {
                            if (listFetchAllContactsFromLocal.get(i11) != null) {
                                arrayList.add(new EMContact(listFetchAllContactsFromLocal.get(i11)));
                            }
                        }
                        eMValueCallBack.onSuccess(arrayList);
                    }
                } catch (HyphenateException e11) {
                    EMValueCallBack eMValueCallBack2 = eMValueCallBack;
                    if (eMValueCallBack2 != null) {
                        eMValueCallBack2.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncGetAllContactsFromServer(final EMValueCallBack<List<String>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMContactManager.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMContactManager.this.getAllContactsFromServer());
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncGetBlackListFromServer(final EMValueCallBack<List<String>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMContactManager.7
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMContactManager.this.getBlackListFromServer());
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncGetSelfIdsOnOtherPlatform(final EMValueCallBack<List<String>> eMValueCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMContactManager.10
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    eMValueCallBack.onSuccess(EMContactManager.this.getSelfIdsOnOtherPlatform());
                } catch (HyphenateException e11) {
                    eMValueCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncRemoveUserFromBlackList(final String str, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMContactManager.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMContactManager.this.removeUserFromBlackList(str);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncSaveBlackList(final List<String> list, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMContactManager.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMContactManager.this.saveBlackList(list);
                    eMCallBack.onSuccess();
                } catch (HyphenateException e11) {
                    eMCallBack.onError(e11.getErrorCode(), e11.getDescription());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void asyncSetContactRemark(@NonNull final String str, @NonNull final String str2, final EMCallBack eMCallBack) {
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMContactManager.11
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    EMAError eMAError = new EMAError();
                    EMContactManager.this.emaObject.setContactRemark(str, str2, eMAError);
                    EMContactManager.this.handleError(eMAError);
                    EMCallBack eMCallBack2 = eMCallBack;
                    if (eMCallBack2 != null) {
                        eMCallBack2.onSuccess();
                    }
                } catch (HyphenateException e11) {
                    EMCallBack eMCallBack3 = eMCallBack;
                    if (eMCallBack3 != null) {
                        eMCallBack3.onError(e11.getErrorCode(), e11.getDescription());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void onLogout() {
    }
}
