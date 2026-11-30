package a;

/* loaded from: classes.dex */
public final class mh1 extends nu0 {
    public final int e = 10000;
    public final int f = 10000;

    @Override // a.nu0
    public final int c() {
        return this.e;
    }

    @Override // a.nu0
    public final int d() {
        return this.f;
    }

    public final void m(String str) {
        xk1.A(str, "id");
        try {
            String concat = ga1.j().concat("/pvp/user-report-delete");
            lh1 lh1Var = new lh1(str, 0);
            xw0 xw0Var = new xw0();
            lh1Var.i(xw0Var);
            String jw0Var = xw0Var.toString();
            xk1.z(jw0Var, "id: String): String? {\n …\n            }.toString()");
            k(concat, jw0Var);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final String n(String str, String str2) {
        xk1.A(str, "id1");
        xk1.A(str2, "id2");
        try {
            String concat = ga1.j().concat("/pvp/user-report-pk-url");
            cf1 cf1Var = new cf1(1, str, str2);
            xw0 xw0Var = new xw0();
            cf1Var.i(xw0Var);
            String jw0Var = xw0Var.toString();
            xk1.z(jw0Var, "id1: String, id2: String…\n            }.toString()");
            return k(concat, jw0Var);
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    public final y61 o(String str) {
        try {
            if (!am1.d2(k(ga1.j().concat("/pvp/user-report-allowed"), "{}"), "true")) {
                return null;
            }
            try {
                String concat = ga1.j().concat("/pvp/user-report-put");
                byte[] bytes = str.getBytes(gv.f197a);
                xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
                jw0 jw0Var = new jw0(nu0.j(this, concat, bytes));
                if (xk1.g(jw0Var.h("status"), "ok")) {
                    return new y61(jw0Var.h("id"), jw0Var.h("url"));
                }
                return null;
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }
}
