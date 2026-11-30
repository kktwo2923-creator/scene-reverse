package a;

import android.graphics.drawable.Drawable;
import android.util.LruCache;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class zh extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ai h;
    public final /* synthetic */ wh i;
    public final /* synthetic */ ImageView j;
    public final /* synthetic */ String k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh(ai aiVar, wh whVar, ImageView imageView, String str, kz kzVar) {
        super(2, kzVar);
        this.h = aiVar;
        this.i = whVar;
        this.j = imageView;
        this.k = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new zh(this.h, this.i, this.j, this.k, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            int i2 = ai.l;
            ai aiVar = this.h;
            aiVar.getClass();
            wh whVar = this.i;
            String packageName = whVar.getPackageName();
            LruCache lruCache = aiVar.k;
            Drawable drawable = (Drawable) lruCache.get(packageName);
            if (drawable == null && !whVar.getNotFound()) {
                try {
                    Drawable applicationIcon = aiVar.c.getPackageManager().getApplicationIcon(packageName);
                    xk1.z(applicationIcon, "context.packageManager.g…licationIcon(packageName)");
                    lruCache.put(packageName, applicationIcon);
                } catch (Exception unused) {
                    whVar.setNotFound(true);
                }
                drawable = (Drawable) lruCache.get(packageName);
            }
            if (drawable != null) {
                ImageView imageView = this.j;
                if (xk1.g(imageView.getTag(), this.k)) {
                    j40 j40Var = za0.f763a;
                    y01 y01Var = a11.f10a;
                    yh yhVar = new yh(imageView, drawable, null);
                    this.g = 1;
                    if (q30.L1(y01Var, yhVar, this) == m00Var) {
                        return m00Var;
                    }
                }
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
        return ((zh) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
