# 超星学习通加密算法参考

## 算法总览

| # | 算法 | 密钥 | 用途 |
|---|------|------|------|
| 1 | MD5 | `P$M$rjqrtBq&#bM!` | 签到签名(enc) |
| 2 | MD5 | `2024!@#$qwePOi~` | 课程认证签名(enc) |
| 3 | AES/ECB/PKCS5Padding | UTF-8密码字节 | WebView通信 |
| 4 | AES/ECB/PKCS5Padding | SP密钥 | SharedPreferences |
| 5 | AES/ECB/PKCS5Padding | 内置字节数组 | 日志加密 |
| 6 | DES | UTF-8密码 | 聊天消息解密 |
| 7 | DES(JNI) | libencrypt.so | 聊天解密(备选) |
| 8 | RSA/ECB/PKCS1Padding | X.509公钥(Base64) | 日志上传 |
| 9 | Hex编码 | N/A | 存储编码 |

> 源码: C20077a2.java, Encrypt.java, C26104j.java, C32950d.java, C11582i0.java

---

## 1. MD5 签到签名 (enc参数)

**源码**: `com/chaoxing/mobile/office/utils/C20077a2.java`

```java
public static final String SIGN_KEY = "P$M$rjqrtBq&#bM!";

public static String sign(Object obj, String time) {
    return md5("[" + obj + "][" + SIGN_KEY + "][" + time + "]");
}
```

**公式**: `MD5([数据][P$M$rjqrtBq&#bM!][yyyyMMddHHmmss])`

**Python实现**:
```python
import hashlib
from datetime import datetime

SIGN_KEY = "P$M$rjqrtBq&#bM!"

def sign_enc(data: str, t: str = None) -> str:
    """生成签到enc签名"""
    t = t or datetime.now().strftime("%Y%m%d%H%M%S")
    return hashlib.md5(f"[{data}][{SIGN_KEY}][{t}]".encode()).hexdigest()
```

**验证**: 服务器检查 `computed_md5 == enc`，且时间差不超过1小时。

**适用API**: `submit_sign`, `submit_location_sign`, `submit_qrcode_sign`, `submit_punch`

---

## 2. MD5 课程认证签名

**源码**: `com/chaoxing/mobile/course/persistence/C11582i0.java`

```java
String ts = System.currentTimeMillis() + "";
String enc = md5(courseId + "&" + isStudent + "&" + ts + "2024!@#$qwePOi~");
```

**公式**: `MD5(courseId&isStudent&timestamp&2024!@#$qwePOi~)`

**Python实现**:
```python
import time

COZEA_KEY = "2024!@#$qwePOi~"

def coze_enc(course_id: str, is_student: str = "1") -> str:
    ts = str(int(time.time() * 1000))
    return hashlib.md5(f"{course_id}&{is_student}&{ts}{COZEA_KEY}".encode()).hexdigest()
```

**适用API**: 需要`enc`参数的课程相关API

---

## 3. AES/ECB/PKCS5Padding 解密

**源码**: `com/chaoxing/libencrypt/Encrypt.java`

```java
public static byte[] dec(String key, byte[] ciphertext) throws Exception {
    Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
    cipher.init(2, new SecretKeySpec(key.getBytes("UTF-8"), "AES"));
    return cipher.doFinal(ciphertext);
}
```

**特点**:
- 密钥来自UTF-8字符串(非标准KDF)
- 输入为Base64编码的密文
- 密钥长度必须16/24/32字节(AES-128/192/256)

**Python实现**:
```python
from Crypto.Cipher import AES
import base64

def aes_ecb_decrypt(key: str, ciphertext_b64: str) -> str:
    cipher = AES.new(key.encode('utf-8'), AES.MODE_ECB)
    data = cipher.decrypt(base64.b64decode(ciphertext_b64))
    return data[:-data[-1]].decode('utf-8')

def aes_ecb_encrypt(key: str, plaintext: str) -> str:
    cipher = AES.new(key.encode('utf-8'), AES.MODE_ECB)
    data = plaintext.encode('utf-8')
    pad = 16 - len(data) % 16
    data += bytes([pad] * pad)
    return base64.b64encode(cipher.encrypt(data)).decode()
```

**适用**: WebView通信、SharedPreferences存储

---

## 4. DES 聊天消息解密

**源码**: `com/chaoxing/mobile/chat/util/C10021j.java` + `Encrypt.java`

```java
public static final String DES = "DES";

public static byte[] desDecrypt(String key, byte[] data) throws Exception {
    SecretKey k = SecretKeyFactory.getInstance("DES")
        .generateSecret(new DESKeySpec(key.getBytes("UTF-8")));
    Cipher cipher = Cipher.getInstance("DES");
    cipher.init(Cipher.DECRYPT_MODE, k);
    return cipher.doFinal(data);
}
```

**Python实现**:
```python
from Crypto.Cipher import DES

def des_decrypt(key: str, hex_ciphertext: str) -> str:
    """DES解密(聊天消息)"""
    import binascii
    cipher = DES.new(key.encode('utf-8')[:8], DES.MODE_ECB)
    data = cipher.decrypt(binascii.unhexlify(hex_ciphertext))
    return data[:-data[-1]].decode('utf-8', errors='ignore')
```

**适用**: IM聊天消息解密

---

## 5. RSA/ECB/PKCS1Padding 日志加密

**源码**: `p563f2/C32950d.java`

```java
public static final String RSA = "RSA";

public static byte[] encrypt(String data, String publicKeyB64) throws Throwable {
    PublicKey pk = KeyFactory.getInstance("RSA")
        .generatePublic(new X509EncodedKeySpec(Base64.decode(publicKeyB64)));
    Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
    cipher.init(Cipher.ENCRYPT_MODE, pk);
    // 分块加密(每块最大117字节 for 2048-bit RSA)
    byte[] bytes = data.getBytes("UTF-8");
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    for (int i = 0; i < bytes.length; i += cipher.getBlockSize()) {
        out.write(cipher.doFinal(bytes, i, Math.min(cipher.getBlockSize(),
            bytes.length - i)));
    }
    return out.toByteArray();
}
```

**特点**:
- 使用X.509格式公钥
- PKCS1 v1.5填充
- 分块加密(2048位RSA每块最多117字节)

**Python实现**:
```python
from Crypto.Cipher import PKCS1_v1_5
from Crypto.PublicKey import RSA
import base64

def rsa_encrypt(data: str, public_key_b64: str) -> bytes:
    """RSA PKCS1加密"""
    key = RSA.import_key(base64.b64decode(public_key_b64))
    cipher = PKCS1_v1_5.new(key)
    return cipher.encrypt(data.encode('utf-8'))

def rsa_encrypt_large(data: str, public_key_b64: str) -> bytes:
    """RSA分块加密(大数据)"""
    key = RSA.import_key(base64.b64decode(public_key_b64))
    cipher = PKCS1_v1_5.new(key)
    raw = data.encode('utf-8')
    result = b''
    for i in range(0, len(raw), 117):
        result += cipher.encrypt(raw[i:i+117])
    return result
```

**适用**: 日志上传到服务器

---

## 6. 十六进制编解码

**源码**: `SharedPreferencesC5808b.java`, `Encrypt.java`

```java
// 字节转大写十六进制
public static String bytesToHex(byte[] bytes) {
    char[] hex = "0123456789ABCDEF".toCharArray();
    char[] result = new char[bytes.length * 2];
    for (int i = 0; i < bytes.length; i++) {
        result[i*2] = hex[(bytes[i] & 0xFF) >>> 4];
        result[i*2+1] = hex[bytes[i] & 0x0F];
    }
    return new String(result);
}
```

**Python实现**:
```python
def bytes_to_hex(data: bytes) -> str:
    return data.hex().upper()

def hex_to_bytes(hex_str: str) -> bytes:
    return bytes.fromhex(hex_str)
```

---

## 7. cpi参数 (非加密)

`cpi` 参数代表 "course person id"，是明文标识符，不经过加密：

```java
// C11582i0.java
map.put("cpi", personId);  // 直接使用
```

```python
# client_production.py 中自动从 get_courses() 获取
cpi = course['cpi']  # 直接使用，无需加密
```

---

## 8. JNI原生层 (SO库) 加密

> 详见 `API_DOCUMENTATION.md` 第8节，包含完整的反编译分析、ARM64地址映射和Python实现。

### Native库总览

| SO库 | 大小 | 功能 |
|------|------|------|
| `libencrypt.so` | 644KB | DES解密(JNI回调密钥) |
| `libsecuritylib.so` | 249KB | MD5/Base64/RSA/设备指纹/签名(5个JNI入口) |
| `libRiskStub.so` | 300KB | Frida检测/反调试/Hook检测(4个检测函数) |
| `libDexHelper.so` | — | 梆梆加固核心 |
| `libxhook.so` | — | PLT Hook拦截(爱奇艺开源) |

### libsecuritylib.so 核心JNI方法

| 方法 | ARM64地址 | 指令数 |
|------|----------|--------|
| `CxDevice_getDeviceInfo` | `0x78754` | 752 |
| `CxDevice_decryptDeviceInfo` | `0x79314` | 216 |
| `SecurityLib_cryptUserAgent` | `0x7a9ec` | 316 |
| `SecurityLib_verifyJsSign` | `0x7aedc` | 124 |
| `SecurityLib_webRequestSign` | `0x7b0cc` | 604 |

### libRiskStub.so Hook检测

| 检测方法 | ARM64地址 | 指令数 |
|---------|----------|--------|
| `hook_checker_get_proc_maps` | `0x2f42c` | 222 |
| `hook_checker_get_got_by_name` | `0x2f7a4` | 98 |
| `hook_checker_get_addr_by_elf` | `0x2f92c` | 121 |
| `acceleration_check` | `0x2f278` | 109 |

- **检测目标**: Frida、Xposed、IDA/GDB、模拟器、GOT/PLT篡改
- **反编译工具**: Capstone 5.0.7 (ARM64 → C)

## 加密使用总结

| 场景 | 算法 | 密钥 | 方向 |
|------|------|------|------|
| 签到提交 | MD5 | `P$M$rjqrtBq&#bM!` | 客户端→服务器 |
| 课程认证 | MD5 | `2024!@#$qwePOi~` | 客户端→服务器 |
| WebView通信 | AES-ECB | 动态密码(HTTP响应) | 服务器→客户端 |
| SharedPreferences | AES-ECB | ContentProvider密钥 | 客户端本地 |
| 聊天消息 | DES | 动态密码 | 服务器→客户端 |
| 日志上传 | RSA-2048 | 服务器公钥 | 客户端→服务器 |
| 存储编码 | Hex | N/A | 客户端本地 |
| cpi参数 | 无 | N/A | 明文使用 |
