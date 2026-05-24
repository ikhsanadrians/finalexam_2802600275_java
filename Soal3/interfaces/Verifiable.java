package Soal3.interfaces;

/**
 * Contract untuk third-party identity verification, misalnya simulasi Dukcapil.
 */
public interface Verifiable {
    boolean verifyIdentity(String nik, String name);
}
