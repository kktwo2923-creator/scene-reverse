package a;

import android.util.SparseArray;
import java.util.Set;

/* loaded from: classes.dex */
public final class kc1 {

    /* renamed from: a, reason: collision with root package name */
    public SparseArray f309a;
    public int b;
    public Set c;

    public final jc1 a(int i) {
        SparseArray sparseArray = this.f309a;
        jc1 jc1Var = (jc1) sparseArray.get(i);
        if (jc1Var != null) {
            return jc1Var;
        }
        jc1 jc1Var2 = new jc1();
        sparseArray.put(i, jc1Var2);
        return jc1Var2;
    }
}
