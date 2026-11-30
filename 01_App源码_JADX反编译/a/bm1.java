package a;

/* loaded from: classes.dex */
public abstract class bm1 extends am1 {
    public static String G2(String str, int i) {
        if (i < 0) {
            throw new IllegalArgumentException(dl1.f("Requested character count ", i, " is less than zero.").toString());
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        String substring = str.substring(0, i);
        xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }
}
