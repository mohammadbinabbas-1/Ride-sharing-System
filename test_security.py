from cryptography.fernet import Fernet

key = Fernet.generate_key()
cipher_suite = Fernet(key)

def encrypt_data(plain_text):
    if not plain_text:
        return None
    return cipher_suite.encrypt(plain_text.encode())

def decrypt_data(cipher_text):
    if not cipher_text:
        return None
    return cipher_suite.decrypt(cipher_text).decode()

def test_encrypt_valid_text():
    result = encrypt_data("ID-98765-ABC")
    assert result is not None

def test_encrypt_empty_text():
    assert encrypt_data("") is None

def test_encrypt_none_text():
    assert encrypt_data(None) is None

def test_decrypt_valid_cipher():
    original = "ID-98765-ABC"
    encrypted = encrypt_data(original)
    decrypted = decrypt_data(encrypted)
    assert decrypted == original

def test_decrypt_empty_cipher():
    assert decrypt_data(None) is None