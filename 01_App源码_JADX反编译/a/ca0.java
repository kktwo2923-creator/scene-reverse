package a;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;

/* loaded from: classes.dex */
public final class ca0 extends om1 implements as0 {
    public final /* synthetic */ w31 g;
    public final /* synthetic */ String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca0(w31 w31Var, String str, kz kzVar) {
        super(2, kzVar);
        this.g = w31Var;
        this.h = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ca0(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ((Activity) this.g.d).startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.h)));
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ca0 ca0Var = (ca0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ca0Var.e(ur1Var);
        return ur1Var;
    }
}
