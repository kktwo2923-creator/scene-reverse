package a;

import com.omarea.Scene;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class d20 extends om1 implements as0 {
    public final /* synthetic */ String g;
    public final /* synthetic */ byte[] h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d20(String str, byte[] bArr, kz kzVar) {
        super(2, kzVar);
        this.g = str;
        this.h = bArr;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new d20(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        mg1 mg1Var = f30.g;
        if (mg1Var != null) {
            byte[] bArr = this.h;
            xk1.z(bArr, "result");
            String str = new String(bArr, gv.f197a);
            String str2 = this.g;
            xk1.A(str2, "taskId");
            fq fqVar = Scene.e;
            String string = nv1.u().getString(R.string.notice_channel_task);
            xk1.z(string, "context.getString(R.string.notice_channel_task)");
            mg1Var.a(string, "#TASK " + str2 + "\n" + str);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        d20 d20Var = (d20) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        d20Var.e(ur1Var);
        return ur1Var;
    }
}
