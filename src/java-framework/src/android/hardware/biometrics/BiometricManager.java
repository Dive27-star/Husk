package android.hardware.biometrics;

public class BiometricManager {
    public static final int BIOMETRIC_SUCCESS = 0;

    public int canAuthenticate() {
        return BIOMETRIC_SUCCESS;
    }

    public int canAuthenticate(int authenticators) {
        return BIOMETRIC_SUCCESS;
    }
}
