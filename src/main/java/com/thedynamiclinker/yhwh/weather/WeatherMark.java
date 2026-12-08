package com.thedynamiclinker.yhwh.weather;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;

final class WeatherMark extends View {
    private static final Shader CLOUD = new LinearGradient(0, 20, 0, 80,
        0xffdcecff, 0xff7699c7, Shader.TileMode.CLAMP);
    private static final Shader FIRE = new LinearGradient(0, 10, 0, 89,
        0xffffae9f, 0xffef394c, Shader.TileMode.CLAMP);
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path path = new Path();
    private final Weather.Mark mark;

    WeatherMark(Context context, Weather.Mark mark) {
        super(context);
        this.mark = mark;
        setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);
    }

    @Override protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float side = Math.min(getWidth(), getHeight());
        canvas.save();
        canvas.translate((getWidth() - side) / 2f, (getHeight() - side) / 2f);
        canvas.scale(side / 100f, side / 100f);
        paint.setStyle(Paint.Style.FILL);
        switch (mark) {
            case CLOUD -> {
                paint.setShader(CLOUD);
                path.reset();
                path.moveTo(23, 77);
                path.cubicTo(5, 77, 4, 53, 22, 50);
                path.cubicTo(23, 39, 34, 33, 43, 36);
                path.cubicTo(51, 15, 82, 19, 84, 45);
                path.cubicTo(101, 53, 96, 77, 79, 77);
                path.close();
                canvas.drawPath(path, paint);
            }
            case FIRE -> {
                paint.setShader(FIRE);
                path.reset();
                path.moveTo(56, 10);
                path.cubicTo(52, 28, 78, 33, 80, 57);
                path.cubicTo(84, 75, 72, 87, 55, 89);
                path.cubicTo(34, 93, 19, 83, 19, 64);
                path.cubicTo(19, 52, 26, 46, 31, 37);
                path.cubicTo(29, 58, 44, 53, 44, 42);
                path.cubicTo(43, 31, 51, 20, 56, 10);
                path.close();
                canvas.drawPath(path, paint);
                paint.setShader(null);
                paint.setColor(0xffffddd2);
                path.reset();
                path.moveTo(56, 50);
                path.cubicTo(57, 62, 66, 64, 65, 73);
                path.cubicTo(64, 87, 43, 89, 41, 75);
                path.cubicTo(40, 66, 51, 61, 56, 50);
                path.close();
                canvas.drawPath(path, paint);
            }
            case COLD -> {
                paint.setColor(0xffbce2f5);
                paint.setTypeface(Typeface.create("monospace", Typeface.BOLD));
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setTextSize(37);
                canvas.drawText("©LD", 50, 63, paint);
            }
            case SUN -> {
                paint.setColor(0xffff8588);
                canvas.drawCircle(50, 50, 24, paint);
                paint.setStrokeWidth(4);
                paint.setStrokeCap(Paint.Cap.ROUND);
                for (int i = 0; i < 8; i++) {
                    canvas.drawLine(50, 9, 50, 17, paint);
                    canvas.rotate(45, 50, 50);
                }
            }
        }
        paint.setShader(null);
        canvas.restore();
    }
}
