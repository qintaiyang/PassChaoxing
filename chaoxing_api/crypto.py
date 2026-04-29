"""Chaoxing encryption algorithms - Java & Native (SO) layer implementations."""
import base64
import hashlib
import hmac
from Crypto.Cipher import DES, AES
from Crypto.Util.Padding import pad, unpad
import binascii


class DESCrypto:
    """DES - com.chaoxing.libencrypt.Encrypt"""
    
    def __init__(self, key: str):
        self.key = key.encode('utf-8')[:8]
    
    def encrypt(self, data: bytes) -> bytes:
        cipher = DES.new(self.key, DES.MODE_ECB)
        padded_data = pad(data, DES.block_size)
        return cipher.encrypt(padded_data)
    
    def decrypt(self, data: bytes) -> bytes:
        cipher = DES.new(self.key, DES.MODE_ECB)
        decrypted = cipher.decrypt(data)
        return unpad(decrypted, DES.block_size)
    
    def decrypt_str(self, hex_data: str) -> str:
        data_bytes = bytes.fromhex(hex_data)
        decrypted = self.decrypt(data_bytes)
        return decrypted.decode('utf-8')


class AESCrypto:
    """AES - p199e9.SharedPreferencesC5808b"""
    
    DEFAULT_KEY = "0123456789ABCDEF"
    
    def __init__(self, key: str = None):
        self.key = (key or self.DEFAULT_KEY).encode('utf-8')[:16]
    
    def encrypt(self, data: bytes) -> bytes:
        cipher = AES.new(self.key, AES.MODE_ECB)
        padded_data = pad(data, AES.block_size)
        return cipher.encrypt(padded_data)
    
    def decrypt(self, data: bytes) -> bytes:
        cipher = AES.new(self.key, AES.MODE_ECB)
        decrypted = cipher.decrypt(data)
        return unpad(decrypted, AES.block_size)
    
    def encrypt_to_hex(self, data: str) -> str:
        data_bytes = data.encode('utf-8')
        encrypted = self.encrypt(data_bytes)
        return binascii.hexlify(encrypted).decode('utf-8')
    
    def decrypt_from_hex(self, hex_data: str) -> str:
        data_bytes = bytes.fromhex(hex_data)
        decrypted = self.decrypt(data_bytes)
        return decrypted.decode('utf-8')


class HashCrypto:
    """MD5/SHA"""
    
    @staticmethod
    def md5(data: str) -> str:
        return hashlib.md5(data.encode('utf-8')).hexdigest()
    
    @staticmethod
    def sha1(data: str) -> str:
        return hashlib.sha1(data.encode('utf-8')).hexdigest()
    
    @staticmethod
    def sha256(data: str) -> str:
        return hashlib.sha256(data.encode('utf-8')).hexdigest()


class HMACSigner:
    """HMAC"""
    
    @staticmethod
    def sign(data: str, key: str, algorithm: str = 'sha1') -> str:
        h = hmac.new(key.encode('utf-8'), data.encode('utf-8'), algorithm)
        return h.hexdigest()
    
    @staticmethod
    def sign_base64(data: str, key: str, algorithm: str = 'sha1') -> str:
        h = hmac.new(key.encode('utf-8'), data.encode('utf-8'), algorithm)
        return base64.b64encode(h.digest()).decode('utf-8')


class Base64Utils:
    """Base64"""
    
    @staticmethod
    def encode(data: bytes) -> str:
        return base64.b64encode(data).decode('utf-8')
    
    @staticmethod
    def decode(data: str) -> bytes:
        return base64.b64decode(data)
    
    @staticmethod
    def encode_url_safe(data: bytes) -> str:
        return base64.urlsafe_b64encode(data).decode('utf-8')
    
    @staticmethod
    def decode_url_safe(data: str) -> bytes:
        return base64.urlsafe_b64decode(data)


class HexUtils:
    """"""
    
    @staticmethod
    def to_bytes(hex_str: str) -> bytes:
        return bytes.fromhex(hex_str)
    
    @staticmethod
    def to_hex(data: bytes) -> str:
        return binascii.hexlify(data).decode('utf-8')
    
    @staticmethod
    def char_to_int(ch: str) -> int:
        """SharedPreferencesC5808b.m19571i"""
        if '0' <= ch <= '9':
            return int(ch)
        elif 'A' <= ch <= 'F':
            return ord(ch) - ord('A') + 10
        elif 'a' <= ch <= 'f':
            return ord(ch) - ord('a') + 10
        return 0
    
    @staticmethod
    def hex_to_bytes_v2(hex_str: str) -> bytes:
        """SharedPreferencesC5808b.m19572j"""
        length = len(hex_str) // 2
        result = bytearray(length)
        for i in range(length):
            c1 = HexUtils.char_to_int(hex_str[i * 2])
            c2 = HexUtils.char_to_int(hex_str[i * 2 + 1])
            result[i] = (c1 << 4) | c2
        return bytes(result)
    
    @staticmethod
    def bytes_to_hex_v2(data: bytes) -> str:
        """SharedPreferencesC5808b.m19570e"""
        hex_chars = "0123456789ABCDEF"
        result = bytearray(len(data) * 2)
        for i, b in enumerate(data):
            result[i * 2] = ord(hex_chars[(b >> 4) & 0xF])
            result[i * 2 + 1] = ord(hex_chars[b & 0xF])
        return result.decode('utf-8')


class ChaoxingCrypto:
    """"""
    
    DEFAULT_DES_KEY = "O)s$hk1D"
    
    def __init__(self, des_key: str = None, aes_key: str = None):
        self.des = DESCrypto(des_key or self.DEFAULT_DES_KEY)
        self.aes = AESCrypto(aes_key)
        self.hash = HashCrypto()
        self.hmac = HMACSigner()
        self.base64 = Base64Utils()
        self.hex = HexUtils()
    
    def encrypt_request_data(self, data: str, method: str = "aes") -> str:
        if method.lower() == "des":
            encrypted = self.des.encrypt(data.encode('utf-8'))
            return self.hex.to_hex(encrypted)
        else:
            return self.aes.encrypt_to_hex(data)
    
    def decrypt_response_data(self, hex_data: str, method: str = "aes") -> str:
        if method.lower() == "des":
            return self.des.decrypt_str(hex_data)
        else:
            return self.aes.decrypt_from_hex(hex_data)
    
    def sign_request(self, params: dict, secret: str = "") -> str:
        sorted_params = sorted(params.items())
        sign_str = "&".join([f"{k}={v}" for k, v in sorted_params])
        return self.hmac.sign(sign_str, secret, 'sha1')