package a;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class i20 extends om1 implements as0 {
    public final /* synthetic */ ArrayList g;
    public final /* synthetic */ j30 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i20(ArrayList arrayList, j30 j30Var, kz kzVar) {
        super(2, kzVar);
        this.g = arrayList;
        this.h = j30Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new i20(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        for (String str : this.g) {
            List w2 = am1.w2(str, new String[]{":"}, 3, 2);
            if (w2.size() < 3) {
                Log.e("@Scene", "[SocketReplyDecode] ".concat(str));
            } else {
                String str2 = (String) w2.get(0);
                String str3 = (String) w2.get(1);
                String str4 = (String) w2.get(2);
                int hashCode = str2.hashCode();
                j30 j30Var = this.h;
                if (hashCode != 69) {
                    if (hashCode != 77) {
                        if (hashCode == 81 && str2.equals("Q")) {
                            Integer Z1 = yl1.Z1(str4);
                            j30Var.f(Z1 != null ? Z1.intValue() : -1);
                        }
                    } else if (str2.equals("M")) {
                        try {
                            j30Var.b(str3, str4);
                        } catch (Exception e) {
                            Log.e("Scene", "Daemon-Shell onMessageOutput " + e.getMessage());
                        }
                    }
                } else if (str2.equals("E")) {
                    try {
                        j30Var.e(str3, str4);
                    } catch (Exception e2) {
                        Log.e("Scene", "Daemon-Shell onErrorOutput " + e2.getMessage());
                    }
                }
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        i20 i20Var = (i20) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        i20Var.e(ur1Var);
        return ur1Var;
    }
}
