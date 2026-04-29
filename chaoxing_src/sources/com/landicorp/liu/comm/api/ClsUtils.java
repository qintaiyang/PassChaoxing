package com.landicorp.liu.comm.api;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ClsUtils {
    private static final String TAG = "ClsUtils";

    public static boolean setScanMode(Class<?> cls, BluetoothAdapter bluetoothAdapter, int i11, int i12) throws IllegalAccessException, NoSuchMethodException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls2 = Integer.TYPE;
        Boolean bool = (Boolean) cls.getMethod("setScanMode", cls2, cls2).invoke(bluetoothAdapter, Integer.valueOf(i11), Integer.valueOf(i12));
        BluetoothLog.m114694e(TAG, "setScanModeMethod returnValue=" + bool);
        return bool.booleanValue();
    }

    public static boolean cancelBondProcess(Class<?> cls, BluetoothDevice bluetoothDevice) throws Exception {
        return ((Boolean) cls.getMethod("cancelBondProcess", null).invoke(bluetoothDevice, null)).booleanValue();
    }

    public static boolean cancelPairingUserInput(Class<?> cls, BluetoothDevice bluetoothDevice) throws Exception {
        return ((Boolean) cls.getMethod("cancelPairingUserInput", null).invoke(bluetoothDevice, null)).booleanValue();
    }

    public static boolean createBond(Class<? extends BluetoothDevice> cls, BluetoothDevice bluetoothDevice) throws Exception {
        return ((Boolean) cls.getMethod("createBond", null).invoke(bluetoothDevice, null)).booleanValue();
    }

    public static BluetoothSocket createInsecureRfcommSocket(Class<?> cls, BluetoothDevice bluetoothDevice, int i11) throws IllegalAccessException, NoSuchMethodException, IOException, IllegalArgumentException, InvocationTargetException {
        BluetoothLog.m114698w(TAG, "ClsUtils--createInsecureRfcommSocket...");
        BluetoothSocket bluetoothSocket = (BluetoothSocket) cls.getMethod("createInsecureRfcommSocket", Integer.TYPE).invoke(bluetoothDevice, Integer.valueOf(i11));
        BluetoothLog.m114698w(TAG, "createInsecureRfcommSocket returnValue:" + bluetoothSocket);
        return bluetoothSocket;
    }

    public static BluetoothSocket createInsecureRfcommSocketToServiceRecord(Class<?> cls, BluetoothDevice bluetoothDevice, UUID uuid) throws IllegalAccessException, NoSuchMethodException, IOException, IllegalArgumentException, InvocationTargetException {
        BluetoothLog.m114698w(TAG, "ClsUtils--createInsecureRfcommSocketToServiceRecord...");
        BluetoothSocket bluetoothSocket = (BluetoothSocket) cls.getMethod("createInsecureRfcommSocketToServiceRecord", UUID.class).invoke(bluetoothDevice, uuid);
        BluetoothLog.m114698w(TAG, "ClsUtils--createInsecureRfcommSocketToServiceRecord returnValue:" + bluetoothSocket);
        return bluetoothSocket;
    }

    public static BluetoothSocket createRfcommSocket(Class<?> cls, BluetoothDevice bluetoothDevice, int i11) throws IllegalAccessException, NoSuchMethodException, IOException, IllegalArgumentException, InvocationTargetException {
        BluetoothLog.m114698w(TAG, "ClsUtils--createRfcommSocket...");
        BluetoothSocket bluetoothSocket = (BluetoothSocket) cls.getMethod("createRfcommSocket", Integer.TYPE).invoke(bluetoothDevice, Integer.valueOf(i11));
        BluetoothLog.m114698w(TAG, "createRfcommSocket returnValue:" + bluetoothSocket);
        return bluetoothSocket;
    }

    public static BluetoothSocket createRfcommSocketToServiceRecord(Class<?> cls, BluetoothDevice bluetoothDevice, UUID uuid) throws IllegalAccessException, NoSuchMethodException, IOException, IllegalArgumentException, InvocationTargetException {
        BluetoothLog.m114698w(TAG, "ClsUtils--createRfcommSocketToServiceRecord...");
        BluetoothSocket bluetoothSocket = (BluetoothSocket) cls.getMethod("createRfcommSocketToServiceRecord", UUID.class).invoke(bluetoothDevice, uuid);
        BluetoothLog.m114698w(TAG, "ClsUtils--createRfcommSocketToServiceRecord returnValue:" + bluetoothSocket);
        return bluetoothSocket;
    }

    public static int getScanMode(Class<?> cls, BluetoothAdapter bluetoothAdapter) throws IllegalAccessException, NoSuchMethodException, IllegalArgumentException, InvocationTargetException {
        Integer num = (Integer) cls.getMethod("getScanMode", null).invoke(bluetoothAdapter, null);
        BluetoothLog.m114694e(TAG, "getScanModeMethod returnValue=" + num);
        return num.intValue();
    }

    public static boolean removeBond(Class<?> cls, BluetoothDevice bluetoothDevice) throws Exception {
        return ((Boolean) cls.getMethod("removeBond", null).invoke(bluetoothDevice, null)).booleanValue();
    }

    public static boolean setPairingConfirmation(Class<? extends BluetoothDevice> cls, BluetoothDevice bluetoothDevice, boolean z11) throws Exception {
        try {
            BluetoothLog.m114694e(TAG, "setPairingConfirmation=" + ((Boolean) cls.getDeclaredMethod("setPairingConfirmation", Boolean.TYPE).invoke(bluetoothDevice, new Boolean(z11))));
        } catch (IllegalArgumentException e11) {
            BluetoothLog.m114694e(TAG, "setPairingConfirmation--IllegalArgumentException");
            e11.printStackTrace();
        } catch (SecurityException e12) {
            BluetoothLog.m114694e(TAG, "setPairingConfirmation--SecurityException");
            e12.printStackTrace();
        } catch (Exception e13) {
            BluetoothLog.m114694e(TAG, "setPairingConfirmation--Exception");
            e13.printStackTrace();
        }
        return true;
    }

    public static boolean setPasskey(Class<? extends BluetoothDevice> cls, BluetoothDevice bluetoothDevice, String str) throws Exception {
        try {
            BluetoothLog.m114694e(TAG, "setPasskey returnValue=" + ((Boolean) cls.getDeclaredMethod("setPasskey", Integer.TYPE).invoke(bluetoothDevice, new Integer(str))));
        } catch (IllegalArgumentException e11) {
            BluetoothLog.m114694e(TAG, "setPasskey--IllegalArgumentException");
            e11.printStackTrace();
        } catch (SecurityException e12) {
            BluetoothLog.m114694e(TAG, "setPasskey--SecurityException");
            e12.printStackTrace();
        } catch (Exception e13) {
            BluetoothLog.m114694e(TAG, "setPasskey--Exception");
            e13.printStackTrace();
        }
        return true;
    }

    public static boolean setPin(Class<? extends BluetoothDevice> cls, BluetoothDevice bluetoothDevice, String str) throws Exception {
        try {
            BluetoothLog.m114694e(TAG, "setPin returnValue=" + ((Boolean) cls.getDeclaredMethod("setPin", byte[].class).invoke(bluetoothDevice, str.getBytes())));
        } catch (IllegalArgumentException e11) {
            BluetoothLog.m114694e(TAG, "setPin--IllegalArgumentException");
            e11.printStackTrace();
        } catch (SecurityException e12) {
            BluetoothLog.m114694e(TAG, "setPin--SecurityException");
            e12.printStackTrace();
        } catch (Exception e13) {
            BluetoothLog.m114694e(TAG, "setPin--Exception");
            e13.printStackTrace();
        }
        return true;
    }

    public static boolean setRemoteOutOfBandData(Class<? extends BluetoothDevice> cls, BluetoothDevice bluetoothDevice, String str) throws Exception {
        try {
            BluetoothLog.m114694e(TAG, "setRemoteOutOfBandData+" + ((Boolean) cls.getDeclaredMethod("setRemoteOutOfBandData", null).invoke(bluetoothDevice, null)));
            return true;
        } catch (IllegalArgumentException e11) {
            BluetoothLog.m114694e(TAG, "setRemoteOutOfBandData--IllegalArgumentException");
            e11.printStackTrace();
            return true;
        } catch (SecurityException e12) {
            BluetoothLog.m114694e(TAG, "setRemoteOutOfBandData--SecurityException");
            e12.printStackTrace();
            return true;
        } catch (Exception e13) {
            BluetoothLog.m114694e(TAG, "setRemoteOutOfBandData--Exception");
            e13.printStackTrace();
            return true;
        }
    }

    public static boolean pair(String str, String str2) {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        defaultAdapter.cancelDiscovery();
        if (!defaultAdapter.isEnabled()) {
            defaultAdapter.enable();
        }
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            BluetoothLog.m114698w(TAG, "devAdd un effient!");
        }
        BluetoothDevice remoteDevice = defaultAdapter.getRemoteDevice(str);
        if (remoteDevice.getBondState() != 12) {
            try {
                BluetoothLog.m114694e(TAG, "NOT BOND_BONDED");
                setPin(remoteDevice.getClass(), remoteDevice, str2);
                createBond(remoteDevice.getClass(), remoteDevice);
                setPin(remoteDevice.getClass(), remoteDevice, str2);
                return true;
            } catch (Exception e11) {
                BluetoothLog.m114698w(TAG, "setPiN failed!");
                e11.printStackTrace();
                return false;
            }
        }
        BluetoothLog.m114694e(TAG, "HAS BOND_BONDED");
        try {
            createBond(remoteDevice.getClass(), remoteDevice);
            setPin(remoteDevice.getClass(), remoteDevice, str2);
            createBond(remoteDevice.getClass(), remoteDevice);
            return true;
        } catch (Exception e12) {
            BluetoothLog.m114698w(TAG, "setPiN failed!");
            e12.printStackTrace();
            return false;
        }
    }

    public static void printAllInform(Class<?> cls) throws SecurityException {
        try {
            Method[] methods = cls.getMethods();
            for (int i11 = 0; i11 < methods.length; i11++) {
                BluetoothLog.m114694e(TAG, "method name=" + methods[i11].getName() + ";and the i is:" + i11);
            }
            for (Field field : cls.getFields()) {
                BluetoothLog.m114694e(TAG, "Field name=" + field.getName());
            }
        } catch (IllegalArgumentException e11) {
            e11.printStackTrace();
        } catch (SecurityException e12) {
            e12.printStackTrace();
        } catch (Exception e13) {
            e13.printStackTrace();
        }
    }

    public static boolean setScanMode(Class<?> cls, BluetoothAdapter bluetoothAdapter, int i11) throws IllegalAccessException, NoSuchMethodException, IllegalArgumentException, InvocationTargetException {
        Boolean bool = (Boolean) cls.getMethod("setScanMode", Integer.TYPE).invoke(bluetoothAdapter, Integer.valueOf(i11));
        BluetoothLog.m114694e(TAG, "setScanModeMethod returnValue=" + bool);
        return bool.booleanValue();
    }
}
