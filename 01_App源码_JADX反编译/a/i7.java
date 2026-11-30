package a;

import android.widget.Switch;
import com.omarea.Scene;
import com.omarea.common.ui.SelectView;
import com.omarea.vtools.activities.ActivityFastShare;
import java.util.List;

/* loaded from: classes.dex */
public final class i7 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityFastShare h;
    public final /* synthetic */ List i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7(ActivityFastShare activityFastShare, List list, int i, int i2, kz kzVar) {
        super(2, kzVar);
        this.h = activityFastShare;
        this.i = list;
        this.j = i;
        this.k = i2;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new i7(this.h, this.i, this.j, this.k, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ex0[] ex0VarArr = ActivityFastShare.P;
            ActivityFastShare activityFastShare = this.h;
            activityFastShare.getClass();
            ex0[] ex0VarArr2 = ActivityFastShare.P;
            String value = ((SelectView) activityFastShare.B.a(ex0VarArr2[24])).getValue();
            if (value == null) {
                value = "direct";
            }
            boolean z = !xk1.g(value, "lan");
            fq fqVar = Scene.e;
            String string = nv1.E().getString("share_key", "");
            xk1.x(string);
            String str = ((Switch) activityFastShare.C.a(ex0VarArr2[25])).isChecked() ? "wpa3" : "wpa2";
            List list = this.i;
            int i2 = this.j;
            int i3 = this.k;
            this.g = 1;
            jg0 jg0Var = new jg0(list, z, 0, i2, i3, string, str);
            xw0 xw0Var = new xw0();
            jg0Var.i(xw0Var);
            f30 f30Var = f30.f142a;
            String jw0Var = xw0Var.toString();
            xk1.z(jw0Var, "request.toString()");
            if (f30.L(f30Var, "share-start", jw0Var, null, this, 12) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((i7) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
