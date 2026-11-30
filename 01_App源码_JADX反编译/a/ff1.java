package a;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class ff1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f154a;
    public String b;
    public String c;
    public final long d;
    public boolean e;
    public final String f;
    public final int g;
    public final long h;

    public ff1(jw0 jw0Var) {
        this.b = "";
        this.c = "";
        LinkedHashMap linkedHashMap = jw0Var.f295a;
        if (linkedHashMap.containsKey("isDir")) {
            this.f154a = jw0Var.b("isDir");
        }
        if (linkedHashMap.containsKey("name")) {
            this.b = jw0Var.h("name");
        }
        if (linkedHashMap.containsKey("absPath")) {
            this.c = jw0Var.h("absPath");
        }
        if (linkedHashMap.containsKey("size")) {
            this.d = jw0Var.g("size");
        }
        if (linkedHashMap.containsKey("exist")) {
            this.e = jw0Var.b("exist");
        }
        if (linkedHashMap.containsKey("items")) {
            jw0Var.d("items");
        }
        if (linkedHashMap.containsKey("symlinkPath")) {
            this.f = jw0Var.h("symlinkPath");
        }
        if (linkedHashMap.containsKey("childCount")) {
            this.g = jw0Var.d("childCount");
        }
        if (linkedHashMap.containsKey("fileMode")) {
            jw0Var.d("fileMode");
        }
        if (linkedHashMap.containsKey("modTime")) {
            this.h = jw0Var.g("modTime");
        }
    }

    public final String a() {
        int n2 = am1.n2(this.c, "/", 6);
        if (n2 <= 0) {
            return (n2 != 0 || this.c.length() <= 1) ? "" : "/";
        }
        String str = this.c;
        String substring = str.substring(0, am1.n2(str, "/", 6));
        xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final ArrayList b(String str, boolean z) {
        ArrayList arrayList;
        xk1.A(str, "suffix");
        if (!this.f154a) {
            return new ArrayList();
        }
        ag0 N = mz.N(this.c, str, z);
        return (N == null || (arrayList = (ArrayList) N.d) == null) ? new ArrayList() : arrayList;
    }
}
