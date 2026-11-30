package a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.FasStatSample;
import com.omarea.ui.fps.FrameTimeView3;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class jr0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ FrameTimeView3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr0(FrameTimeView3 frameTimeView3, kz kzVar) {
        super(2, kzVar);
        this.h = frameTimeView3;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new jr0(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        Integer[] numArr;
        m00 m00Var;
        int i;
        Integer[] numArr2;
        int i2;
        m00 m00Var2 = m00.c;
        int i3 = this.g;
        if (i3 == 0) {
            xk1.B1(obj);
            FrameTimeView3 frameTimeView3 = this.h;
            frameTimeView3.e = Bitmap.createBitmap(frameTimeView3.getWidth(), frameTimeView3.getHeight(), Bitmap.Config.ARGB_8888);
            Bitmap bitmap = frameTimeView3.e;
            xk1.x(bitmap);
            Canvas canvas = new Canvas(bitmap);
            ArrayList<FasStatSample> samples = frameTimeView3.c.getSamples();
            int size = samples.size();
            if (samples.isEmpty()) {
                m00Var = m00Var2;
            } else {
                Paint paint = frameTimeView3.d;
                paint.reset();
                paint.setStrokeWidth(2.0f);
                int i4 = 25;
                if (size >= 148) {
                    numArr = new Integer[]{0, 6, 12, 18, 24};
                } else if (size >= 127) {
                    numArr = new Integer[]{0, 7, 14, 21, 28};
                    i4 = 29;
                } else if (size >= 100) {
                    numArr = new Integer[]{0, 8, 16, 25, 33};
                    i4 = 34;
                } else if (size >= 70) {
                    numArr = new Integer[]{0, 11, 22, 33, 44};
                    i4 = 45;
                } else {
                    numArr = new Integer[]{0, 16, 32, 48};
                    i4 = 50;
                }
                Integer[] numArr3 = numArr;
                int i5 = i4;
                int W = xk1.W(frameTimeView3, 1.0f);
                float f = W;
                float f2 = f * 8.5f;
                paint.setTextSize(f2);
                StringBuilder sb = new StringBuilder();
                int length = String.valueOf(i5).length();
                for (int i6 = 0; i6 < length; i6++) {
                    sb.append("9");
                }
                float f3 = f * 4.0f;
                float measureText = paint.measureText(sb.toString()) + f3;
                float f4 = f * 18.0f;
                float width = (frameTimeView3.getWidth() - measureText) - f4;
                float f5 = width / size;
                Integer[] numArr4 = numArr3;
                float height = (float) ((((frameTimeView3.getHeight() - f4) - f3) * 1.0d) / i5);
                float height2 = frameTimeView3.getHeight() - f4;
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setStrokeWidth(1.0f);
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(Color.parseColor("#55ffffff"));
                int i7 = 0;
                int i8 = 11;
                while (i7 < i8) {
                    int i9 = i5;
                    float f6 = ((i7 * width) / 10) + measureText;
                    canvas.drawText(String.valueOf((i7 * size) / 10), f6, (frameTimeView3.getHeight() - f4) + f2 + (W * 2), paint);
                    canvas.drawLine(f6, f3, f6, frameTimeView3.getHeight() - f4, paint);
                    i7++;
                    i5 = i9;
                    i8 = 11;
                    height = height;
                    W = W;
                    size = size;
                    numArr4 = numArr4;
                    m00Var2 = m00Var2;
                }
                int i10 = W;
                int i11 = i5;
                float f7 = height;
                Integer[] numArr5 = numArr4;
                m00Var = m00Var2;
                Integer[] numArr6 = numArr5;
                paint.setStrokeWidth(2.0f);
                paint.setTextAlign(Paint.Align.RIGHT);
                if (i11 >= 0) {
                    int i12 = 0;
                    while (true) {
                        if (sq.Z1(numArr6, Integer.valueOf(i12))) {
                            if (i12 > 0) {
                                paint.setColor(Color.parseColor("#ffffff"));
                                canvas.drawText(String.valueOf(i12), measureText - (i10 * 2), (f2 / 2.2f) + ((int) ((i11 - i12) * f7)) + f3, paint);
                            }
                            paint.setStrokeWidth(2.0f);
                            if (i12 != 0) {
                                paint.setColor(Color.parseColor("#55ffffff"));
                            }
                            float f8 = f3 + ((int) ((i11 - i12) * f7));
                            numArr2 = numArr6;
                            i2 = i12;
                            canvas.drawLine(measureText, f8, frameTimeView3.getWidth() - f4, f8, paint);
                        } else {
                            numArr2 = numArr6;
                            i2 = i12;
                        }
                        if (i2 == i11) {
                            break;
                        }
                        i12 = i2 + 1;
                        numArr6 = numArr2;
                    }
                }
                paint.reset();
                paint.setPathEffect(null);
                paint.setAntiAlias(true);
                paint.setStyle(Paint.Style.FILL);
                Iterator<FasStatSample> it = samples.iterator();
                float f9 = measureText;
                int i13 = 0;
                long j = 0;
                while (it.hasNext()) {
                    FasStatSample next = it.next();
                    if (next.getFrameTime() > 0) {
                        i13++;
                        j += next.getFrameTime();
                    }
                    long j2 = j;
                    float f10 = f9 + f5;
                    float abs = height2 - ((Math.abs(next.getFrameTime()) / 1000000) * f7);
                    switch (hr0.f219a[next.getAction().ordinal()]) {
                        case 1:
                            i = -7829368;
                            continue;
                            paint.setColor(Color.argb(145, Color.red(i), Color.green(i), Color.blue(i)));
                            canvas.drawRect(f9, abs, f10, height2, paint);
                            j = j2;
                            f9 = f10;
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            i = Color.rgb(255, 152, 0);
                            continue;
                            paint.setColor(Color.argb(145, Color.red(i), Color.green(i), Color.blue(i)));
                            canvas.drawRect(f9, abs, f10, height2, paint);
                            j = j2;
                            f9 = f10;
                        case 3:
                            i = Color.rgb(76, 175, 80);
                            break;
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            i = Color.rgb(244, 67, 54);
                            break;
                        case 5:
                            i = Color.rgb(156, 39, 176);
                            break;
                        case ShellHandlerBase.EVENT_WRITE /* 6 */:
                            i = Color.rgb(76, 175, 80);
                            break;
                        case 7:
                            i = Color.rgb(244, 67, 54);
                            break;
                        default:
                            throw new sm0();
                    }
                    paint.setColor(Color.argb(145, Color.red(i), Color.green(i), Color.blue(i)));
                    canvas.drawRect(f9, abs, f10, height2, paint);
                    j = j2;
                    f9 = f10;
                }
                double d = j > 0 ? (i13 * 1000.0d) / (j / 1000000.0d) : 0.0d;
                paint.setTextSize(f2);
                paint.setColor(Color.parseColor("#d81e06"));
                paint.setTextAlign(Paint.Align.CENTER);
                canvas.drawText(dl1.m(new Object[]{Double.valueOf(d)}, 1, "FPS: %.1f", "format(format, *args)"), frameTimeView3.getWidth() / 2.0f, f2, paint);
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            ir0 ir0Var = new ir0(frameTimeView3, null);
            this.g = 1;
            m00 m00Var3 = m00Var;
            if (q30.L1(y01Var, ir0Var, this) == m00Var3) {
                return m00Var3;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((jr0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
