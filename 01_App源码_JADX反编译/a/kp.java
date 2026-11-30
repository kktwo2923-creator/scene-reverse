package a;

import android.content.pm.PackageInfo;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class kp extends om1 implements as0 {
    public int g;
    public /* synthetic */ Object h;
    public final /* synthetic */ List i;
    public final /* synthetic */ ql j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp(List list, ql qlVar, int i, kz kzVar) {
        super(2, kzVar);
        this.i = list;
        this.j = qlVar;
        this.k = i;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        kp kpVar = new kp(this.i, this.j, this.k, kzVar);
        kpVar.h = obj;
        return kpVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a.nr
    public final Object e(Object obj) {
        Object o;
        int P;
        m00 m00Var = m00.c;
        int i = this.g;
        ql qlVar = this.j;
        if (i == 0) {
            xk1.B1(obj);
            l00 l00Var = (l00) this.h;
            List list = this.i;
            ArrayList arrayList = new ArrayList(sq.Y1(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(q30.d(l00Var, null, new jp(qlVar, (PackageInfo) it.next(), this.k, null), 3));
            }
            this.g = 1;
            if (arrayList.isEmpty()) {
                o = ud0.c;
            } else {
                s40[] s40VarArr = (s40[]) arrayList.toArray(new s40[0]);
                fr frVar = new fr(s40VarArr);
                gu guVar = new gu(xk1.A0(this));
                guVar.p();
                int length = s40VarArr.length;
                dr[] drVarArr = new dr[length];
                for (int i2 = 0; i2 < length; i2++) {
                    uw0 uw0Var = (uw0) s40VarArr[i2];
                    do {
                        P = uw0Var.P(uw0Var.C());
                        if (P != 0) {
                        }
                        dr drVar = new dr(frVar, guVar);
                        drVar.h = uw0Var.G(false, true, drVar);
                        drVarArr[i2] = drVar;
                    } while (P != 1);
                    dr drVar2 = new dr(frVar, guVar);
                    drVar2.h = uw0Var.G(false, true, drVar2);
                    drVarArr[i2] = drVar2;
                }
                er erVar = new er(drVarArr);
                for (int i3 = 0; i3 < length; i3++) {
                    dr drVar3 = drVarArr[i3];
                    drVar3.getClass();
                    dr.j.set(drVar3, erVar);
                }
                if (!(gu.i.get(guVar) instanceof f51)) {
                    erVar.c();
                } else {
                    guVar.r(erVar);
                }
                o = guVar.o();
            }
            if (o == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        SQLiteDatabase writableDatabase = ((g3) qlVar.f).getWritableDatabase();
        writableDatabase.delete("activities", "package_name NOT IN (SELECT package_name FROM apps)", new String[0]);
        writableDatabase.delete("providers", "package_name NOT IN (SELECT package_name FROM apps)", new String[0]);
        writableDatabase.delete("services", "package_name NOT IN (SELECT package_name FROM apps)", new String[0]);
        writableDatabase.delete("receivers", "package_name NOT IN (SELECT package_name FROM apps)", new String[0]);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((kp) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
