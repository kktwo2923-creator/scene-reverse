package a;

import android.os.Handler;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class s60 extends tx0 implements lr0 {
    public final /* synthetic */ Handler d;
    public final /* synthetic */ dd1 e;
    public final /* synthetic */ ql f;
    public final /* synthetic */ cd1 g;
    public final /* synthetic */ zc1 h;
    public final /* synthetic */ TextView i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s60(Handler handler, dd1 dd1Var, ql qlVar, cd1 cd1Var, zc1 zc1Var, TextView textView) {
        super(0);
        this.d = handler;
        this.e = dd1Var;
        this.f = qlVar;
        this.g = cd1Var;
        this.h = zc1Var;
        this.i = textView;
    }

    @Override // a.lr0
    public final Object b() {
        this.d.post(new s1(this.e, this.f, this.g, this.h, this.i, 2));
        return ur1.f627a;
    }
}
