package a;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class ku extends cc1 {

    /* renamed from: a, reason: collision with root package name */
    public final Paint f330a;
    public final List b;

    public ku() {
        Paint paint = new Paint();
        this.f330a = paint;
        this.b = Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
    }

    @Override // a.cc1
    public final void f(Canvas canvas, RecyclerView recyclerView, rc1 rc1Var) {
        Paint paint = this.f330a;
        paint.setStrokeWidth(recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width));
        for (nx0 nx0Var : this.b) {
            nx0Var.getClass();
            ThreadLocal threadLocal = yw.f754a;
            float f = 1.0f - 0.0f;
            paint.setColor(Color.argb((int) ((Color.alpha(-16776961) * 0.0f) + (Color.alpha(-65281) * f)), (int) ((Color.red(-16776961) * 0.0f) + (Color.red(-65281) * f)), (int) ((Color.green(-16776961) * 0.0f) + (Color.green(-65281) * f)), (int) ((Color.blue(-16776961) * 0.0f) + (Color.blue(-65281) * f))));
            nx0Var.getClass();
            float paddingTop = ((CarouselLayoutManager) recyclerView.getLayoutManager()).getPaddingTop();
            nx0Var.getClass();
            CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) recyclerView.getLayoutManager();
            canvas.drawLine(0.0f, paddingTop, 0.0f, carouselLayoutManager.q - carouselLayoutManager.getPaddingBottom(), paint);
        }
    }
}
