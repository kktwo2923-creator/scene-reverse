package a;

import android.content.SharedPreferences;

/* loaded from: classes.dex */
public final class hr1 extends om1 implements as0 {
    public final /* synthetic */ or g;
    public final /* synthetic */ SharedPreferences h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr1(or orVar, SharedPreferences sharedPreferences, kz kzVar) {
        super(2, kzVar);
        this.g = orVar;
        this.h = sharedPreferences;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new hr1(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        or orVar = this.g;
        String o = orVar.o();
        if (!xk1.g((String) orVar.d, o)) {
            orVar.d = o;
            SharedPreferences sharedPreferences = this.h;
            if (o == null || o.length() <= 0 || xk1.g((String) orVar.d, "error")) {
                sharedPreferences.edit().remove((String) orVar.c).apply();
            } else {
                sharedPreferences.edit().putString((String) orVar.c, o).apply();
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        hr1 hr1Var = (hr1) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        hr1Var.e(ur1Var);
        return ur1Var;
    }
}
