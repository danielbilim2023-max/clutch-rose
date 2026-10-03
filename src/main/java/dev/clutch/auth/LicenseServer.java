package dev.clutch.auth;

import dev.clutch.auth.StrDec;

public final class LicenseServer {
   private static final String ENDPOINT = "auth/verify/v2";

   private static int sbox(int v0, int v1) {
      return (v0 ^ v1) * -1640531527;
   }

   public static boolean verify(String v0) {
      return v0 != null;
   }
}
