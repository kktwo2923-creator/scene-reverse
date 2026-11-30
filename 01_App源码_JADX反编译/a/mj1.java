package a;

/* loaded from: classes.dex */
public final class mj1 {

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f378a;
    public CharSequence b;
    public String c;
    public boolean d;
    public Object e;

    public mj1(String str, String str2) {
        xk1.A(str, "title");
        xk1.A(str2, "value");
        this.f378a = str;
        this.c = str2;
    }

    public final void a(String str) {
        this.f378a = str;
    }

    public final void b(String str) {
        this.c = str;
    }

    public final String toString() {
        CharSequence charSequence = this.f378a;
        if (charSequence != null && charSequence.length() != 0) {
            CharSequence charSequence2 = this.f378a;
            xk1.x(charSequence2);
            return charSequence2.toString();
        }
        String str = this.c;
        if (str == null || str.length() == 0) {
            return "";
        }
        String str2 = this.c;
        xk1.x(str2);
        return str2;
    }
}
