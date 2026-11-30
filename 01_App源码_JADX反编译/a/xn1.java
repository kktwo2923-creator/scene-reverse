package a;

/* loaded from: classes.dex */
public abstract class xn1 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f720a;

    public abstract boolean a();

    public abstract vk1 b(String str);

    public abstract boolean c();

    public abstract String d();

    public final boolean e(CharSequence charSequence, int i) {
        if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
            throw new IllegalArgumentException();
        }
        wn1 wn1Var = (wn1) this.f720a;
        if (wn1Var == null) {
            return c();
        }
        int c = wn1Var.c(charSequence, i);
        if (c == 0) {
            return true;
        }
        if (c != 1) {
            return c();
        }
        return false;
    }

    public abstract xn1[] f();
}
