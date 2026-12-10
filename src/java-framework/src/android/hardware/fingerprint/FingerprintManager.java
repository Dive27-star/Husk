package android.hardware.fingerprint;

import android.os.CancellationSignal;
import android.os.Handler;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

public class FingerprintManager {

    public static final class CryptoObject {
        private final Object mCrypto;
        public CryptoObject(Signature signature) { mCrypto = signature; }
        public CryptoObject(Cipher cipher) { mCrypto = cipher; }
        public CryptoObject(Mac mac) { mCrypto = mac; }
        public Signature getSignature() { return mCrypto instanceof Signature ? (Signature) mCrypto : null; }
        public Cipher getCipher() { return mCrypto instanceof Cipher ? (Cipher) mCrypto : null; }
        public Mac getMac() { return mCrypto instanceof Mac ? (Mac) mCrypto : null; }
    }

    public static class AuthenticationResult {
        private CryptoObject mCryptoObject;
        public AuthenticationResult(CryptoObject crypto) {
            mCryptoObject = crypto;
        }
        public CryptoObject getCryptoObject() {
            return mCryptoObject;
        }
    }

    public static abstract class AuthenticationCallback {
        public void onAuthenticationError(int errorCode, CharSequence errString) {}
        public void onAuthenticationHelp(int helpCode, CharSequence
