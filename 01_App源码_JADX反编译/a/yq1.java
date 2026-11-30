package a;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class yq1 {
    public final View b;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f748a = new HashMap();
    public final ArrayList c = new ArrayList();

    public yq1(View view) {
        this.b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yq1)) {
            return false;
        }
        yq1 yq1Var = (yq1) obj;
        return this.b == yq1Var.b && this.f748a.equals(yq1Var.f748a);
    }

    public final int hashCode() {
        return this.f748a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        String e = wk1.e(("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.b + "\n", "    values:");
        HashMap hashMap = this.f748a;
        for (String str : hashMap.keySet()) {
            e = e + "    " + str + ": " + hashMap.get(str) + "\n";
        }
        return e;
    }
}
