package a;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.widget.ImageView;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class su extends Property {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f559a = 1;
    public final Object b;

    public su() {
        super(Matrix.class, "imageMatrixProperty");
        this.b = new Matrix();
    }

    public su(int i) {
        super(PointF.class, "boundsOrigin");
        this.b = new Rect();
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f559a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((Drawable) obj).copyBounds((Rect) this.b);
                Rect rect = (Rect) this.b;
                return new PointF(rect.left, rect.top);
            default:
                ((Matrix) this.b).set(((ImageView) obj).getImageMatrix());
                return (Matrix) this.b;
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f559a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                Drawable drawable = (Drawable) obj;
                PointF pointF = (PointF) obj2;
                drawable.copyBounds((Rect) this.b);
                ((Rect) this.b).offsetTo(Math.round(pointF.x), Math.round(pointF.y));
                drawable.setBounds((Rect) this.b);
                break;
            default:
                ((ImageView) obj).setImageMatrix((Matrix) obj2);
                break;
        }
    }
}
