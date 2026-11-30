package a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import com.omarea.ui.fps.FrameTimeView2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class gr0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ FrameTimeView2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr0(FrameTimeView2 frameTimeView2, kz kzVar) {
        super(2, kzVar);
        this.h = frameTimeView2;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new gr0(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        Integer[] numArr;
        m00 m00Var;
        Integer[] numArr2;
        int i;
        m00 m00Var2 = m00.c;
        int i2 = this.g;
        if (i2 == 0) {
            xk1.B1(obj);
            FrameTimeView2 frameTimeView2 = this.h;
            frameTimeView2.f = Bitmap.createBitmap(frameTimeView2.getWidth(), frameTimeView2.getHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap = frameTimeView2.f;
            xk1.x(bitmap);
            Canvas canvas = new Canvas(bitmap);
            ArrayList arrayList = frameTimeView2.c;
            int size = arrayList.size();
            if (arrayList.isEmpty()) {
                m00Var = m00Var2;
            } else {
                Paint paint = frameTimeView2.e;
                paint.reset();
                paint.setStrokeWidth(2.0f);
                int i3 = 25;
                if (size >= 148) {
                    numArr = new Integer[]{0, 6, 12, 18, 24};
                } else if (size >= 127) {
                    numArr = new Integer[]{0, 7, 14, 21, 28};
                    i3 = 29;
                } else if (size >= 100) {
                    numArr = new Integer[]{0, 8, 16, 25, 33};
                    i3 = 34;
                } else if (size >= 70) {
                    numArr = new Integer[]{0, 11, 22, 33, 44};
                    i3 = 45;
                } else {
                    numArr = new Integer[]{0, 16, 32, 48};
                    i3 = 50;
                }
                Integer[] numArr3 = numArr;
                int i4 = i3;
                int W = xk1.W(frameTimeView2, 1.0f);
                float f = W;
                float f2 = f * 8.5f;
                paint.setTextSize(f2);
                StringBuilder sb = new StringBuilder();
                int length = String.valueOf(i4).length();
                for (int i5 = 0; i5 < length; i5++) {
                    sb.append("9");
                }
                float measureText = paint.measureText(sb.toString());
                float f3 = 4.0f * f;
                float f4 = measureText + f3;
                float f5 = f * 18.0f;
                Integer[] numArr4 = numArr3;
                double width = (((frameTimeView2.getWidth() - f4) - f5) * 1.0d) / 1000000000;
                float height = (float) ((((frameTimeView2.getHeight() - f5) - f3) * 1.0d) / i4);
                float height2 = frameTimeView2.getHeight() - f5;
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setStrokeWidth(1.0f);
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(Color.parseColor("#55ffffff"));
                int i6 = 0;
                int i7 = 11;
                while (i6 < i7) {
                    int i8 = W;
                    int i9 = i4;
                    float f6 = height2;
                    float f7 = ((int) (i6 * width * 100000000)) + f4;
                    canvas.drawText(i6 == 0 ? "0ms" : String.valueOf(i6 * 100), f7, (frameTimeView2.getHeight() - f5) + f2 + (i8 * 2), paint);
                    canvas.drawLine(f7, f3, f7, frameTimeView2.getHeight() - f5, paint);
                    i6++;
                    i4 = i9;
                    height2 = f6;
                    W = i8;
                    i7 = 11;
                    arrayList = arrayList;
                    height = height;
                    m00Var2 = m00Var2;
                    numArr4 = numArr4;
                }
                m00Var = m00Var2;
                int i10 = W;
                int i11 = i4;
                ArrayList arrayList2 = arrayList;
                Integer[] numArr5 = numArr4;
                float f8 = height2;
                float f9 = height;
                paint.setStrokeWidth(2.0f);
                paint.setTextAlign(Paint.Align.RIGHT);
                if (i11 >= 0) {
                    int i12 = 0;
                    while (true) {
                        if (sq.Z1(numArr5, Integer.valueOf(i12))) {
                            if (i12 > 0) {
                                paint.setColor(Color.parseColor("#ffffff"));
                                canvas.drawText(String.valueOf(i12), f4 - (i10 * 2), (f2 / 2.2f) + ((int) ((i11 - i12) * f9)) + f3, paint);
                            }
                            paint.setStrokeWidth(2.0f);
                            if (i12 != 0) {
                                paint.setColor(Color.parseColor("#55ffffff"));
                            }
                            float f10 = f3 + ((int) ((i11 - i12) * f9));
                            numArr2 = numArr5;
                            i = i12;
                            canvas.drawLine(f4, f10, frameTimeView2.getWidth() - f5, f10, paint);
                        } else {
                            numArr2 = numArr5;
                            i = i12;
                        }
                        if (i == i11) {
                            break;
                        }
                        i12 = i + 1;
                        numArr5 = numArr2;
                    }
                }
                paint.reset();
                paint.setPathEffect(null);
                Path path = new Path();
                path.moveTo(f4, f8);
                path.setFillType(Path.FillType.WINDING);
                paint.setAntiAlias(true);
                paint.setColor(Color.parseColor("#8887d3ff"));
                paint.setStyle(Paint.Style.FILL);
                Iterator it = arrayList2.iterator();
                float f11 = f4;
                while (it.hasNext()) {
                    Double d = (Double) it.next();
                    xk1.z(d, "sample");
                    float doubleValue = (float) ((d.doubleValue() * width) + f11);
                    float doubleValue2 = f8 - ((((float) d.doubleValue()) / 1000000) * f9);
                    path.lineTo(f11, f8);
                    path.lineTo(f11, doubleValue2);
                    path.lineTo(doubleValue, doubleValue2);
                    path.lineTo(doubleValue, f8);
                    f11 = doubleValue;
                }
                path.moveTo(f4, f8);
                path.close();
                paint.setColor(Color.parseColor("#83d81e06"));
                paint.setStyle(Paint.Style.FILL);
                paint.setStrokeWidth(0.0f);
                canvas.drawPath(path, paint);
                paint.setColor(Color.parseColor("#B3d81e06"));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(2.0f);
                canvas.drawPath(path, paint);
                paint.setTextSize(f2);
                paint.setColor(Color.parseColor("#d81e06"));
                paint.setTextAlign(Paint.Align.CENTER);
                canvas.drawText(dl1.m(new Object[]{frameTimeView2.d}, 1, "FPS: %.1f", "format(format, *args)"), frameTimeView2.getWidth() / 2.0f, f2, paint);
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            fr0 fr0Var = new fr0(frameTimeView2, null);
            this.g = 1;
            Object L1 = q30.L1(y01Var, fr0Var, this);
            m00 m00Var3 = m00Var;
            if (L1 == m00Var3) {
                return m00Var3;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((gr0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
