package a;

import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFastShare;

/* loaded from: classes.dex */
public final class q7 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityFastShare e;
    public final /* synthetic */ wr0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q7(ActivityFastShare activityFastShare, wr0 wr0Var, int i) {
        super(1);
        this.d = i;
        this.e = activityFastShare;
        this.f = wr0Var;
    }

    public final Boolean a(String str) {
        int length;
        int length2;
        int i = this.d;
        boolean z = false;
        wr0 wr0Var = this.f;
        ActivityFastShare activityFastShare = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(str, "value");
                String obj = am1.D2(str).toString();
                if (obj.length() != 0 && (4 > (length = obj.length()) || length >= 11)) {
                    fq fqVar = Scene.e;
                    String string = activityFastShare.getString(R.string.fs_key_length_invalid);
                    xk1.z(string, "getString(R.string.fs_key_length_invalid)");
                    nv1.Y(string, 0);
                } else {
                    fq fqVar2 = Scene.e;
                    nv1.E().edit().putString("pull_key", obj).apply();
                    ex0[] ex0VarArr = ActivityFastShare.P;
                    activityFastShare.getClass();
                    ((TextView) activityFastShare.d.a(ActivityFastShare.P[0])).setText(obj);
                    if (wr0Var != null) {
                        wr0Var.i(obj);
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                xk1.A(str, "value");
                String obj2 = am1.D2(str).toString();
                if (obj2.length() != 0 && (4 > (length2 = obj2.length()) || length2 >= 11)) {
                    fq fqVar3 = Scene.e;
                    String string2 = activityFastShare.getString(R.string.fs_key_length_invalid);
                    xk1.z(string2, "getString(R.string.fs_key_length_invalid)");
                    nv1.Y(string2, 0);
                } else {
                    fq fqVar4 = Scene.e;
                    nv1.E().edit().putString("share_key", obj2).apply();
                    ex0[] ex0VarArr2 = ActivityFastShare.P;
                    activityFastShare.getClass();
                    ((TextView) activityFastShare.z.a(ActivityFastShare.P[22])).setText(obj2);
                    if (wr0Var != null) {
                        wr0Var.i(obj2);
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }

    @Override // a.wr0
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        switch (this.d) {
        }
        return a((String) obj);
    }
}
