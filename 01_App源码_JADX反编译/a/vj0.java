package a;

import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.omarea.vtools.R;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class vj0 extends om1 implements as0 {
    public final /* synthetic */ lp g;
    public final /* synthetic */ xj0 h;
    public final /* synthetic */ String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj0(lp lpVar, xj0 xj0Var, String str, kz kzVar) {
        super(2, kzVar);
        this.g = lpVar;
        this.h = xj0Var;
        this.i = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new vj0(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        lp lpVar = this.g;
        Drawable drawable = lpVar.b;
        xj0 xj0Var = this.h;
        if (drawable == null) {
            xj0Var.a();
        } else {
            try {
                TextView textView = (TextView) xj0Var.b.findViewById(R.id.confirm_message);
                String string = xj0Var.f715a.getString(R.string.appops_quickly_grant_app);
                xk1.z(string, "mContext.getString(R.str…appops_quickly_grant_app)");
                String format = String.format(string, Arrays.copyOf(new Object[]{lpVar.f353a, this.i}, 2));
                xk1.z(format, "format(format, *args)");
                textView.setText(format);
            } catch (Exception unused) {
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        vj0 vj0Var = (vj0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        vj0Var.e(ur1Var);
        return ur1Var;
    }
}
