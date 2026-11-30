package a;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class ag0 {

    /* renamed from: a, reason: collision with root package name */
    public String f22a;
    public String b;
    public boolean c;
    public Serializable d;

    public ag0() {
        this.f22a = "";
        this.b = "";
        this.d = "";
    }

    public ag0(jw0 jw0Var) {
        this.f22a = "";
        this.b = "";
        this.d = new ArrayList();
        LinkedHashMap linkedHashMap = jw0Var.f295a;
        if (linkedHashMap.containsKey("success")) {
            this.c = jw0Var.b("success");
        }
        if (linkedHashMap.containsKey("error")) {
            this.f22a = jw0Var.h("error");
        }
        if (linkedHashMap.containsKey("absPath")) {
            this.b = jw0Var.h("absPath");
        }
        if (linkedHashMap.containsKey("files")) {
            hw0 e = jw0Var.e("files");
            int size = e.f227a.size();
            for (int i = 0; i < size; i++) {
                ((ArrayList) this.d).add(new ff1(e.c(i)));
            }
        }
    }
}
