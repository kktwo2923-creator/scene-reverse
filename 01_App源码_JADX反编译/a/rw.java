package a;

import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class rw {

    /* renamed from: a, reason: collision with root package name */
    public boolean f526a;
    public boolean b;
    public boolean c;
    public long d = -1;
    public String e = "";
    public String f = "";
    public String g = "";
    public String h = "";
    public String i = "";
    public String j = "";
    public String k = "";
    public String l = "";
    public Boolean m;
    public Boolean n;

    public static boolean a(jw0 jw0Var, String str) {
        if (!jw0Var.f295a.containsKey(str) || xk1.g(jw0Var.a(str), jw0.c)) {
            return false;
        }
        return jw0Var.b(str);
    }

    public static String b(rw rwVar, jw0 jw0Var, String str) {
        rwVar.getClass();
        return (!jw0Var.f295a.containsKey(str) || xk1.g(jw0Var.a(str), jw0.c)) ? "" : jw0Var.h(str);
    }

    public final void c(jw0 jw0Var) {
        LinkedHashMap linkedHashMap = jw0Var.f295a;
        if (linkedHashMap.containsKey("versionCode") && !xk1.g(jw0Var.a("versionCode"), jw0.c)) {
            this.d = jw0Var.g("versionCode");
        }
        this.e = b(this, jw0Var, "version");
        this.f = b(this, jw0Var, "name");
        this.g = b(this, jw0Var, "author");
        this.h = b(this, jw0Var, "target");
        this.i = b(this, jw0Var, "module");
        this.j = b(this, jw0Var, "state");
        this.k = b(this, jw0Var, "executor");
        this.l = b(this, jw0Var, "buildTime");
        if (!linkedHashMap.containsKey("features") || xk1.g(jw0Var.a("features"), jw0.c)) {
            return;
        }
        jw0 f = jw0Var.f("features");
        this.f526a = a(f, "strict");
        this.b = a(f, "pedestal");
        this.c = a(f, "reboot");
        LinkedHashMap linkedHashMap2 = f.f295a;
        if (linkedHashMap2.containsKey("fas")) {
            this.m = Boolean.valueOf(a(f, "fas"));
        }
        if (linkedHashMap2.containsKey("limiter")) {
            this.n = Boolean.valueOf(a(f, "limiter"));
        }
    }
}
