package a;

/* loaded from: classes.dex */
public final class gd1 {
    public static String a(js0 js0Var) {
        String obj = js0Var.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }
}
