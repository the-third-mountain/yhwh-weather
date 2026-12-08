package com.thedynamiclinker.yhwh.weather;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.view.View;

final class WeatherMark extends View {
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
        int color = switch (mark) {
            case CLOUD -> 0xffbbd2cc;
            case FIRE -> 0xffeca371;
            case COLD -> 0xffb9c7e2;
            case SUN -> 0xffe7c27d;
        };
        paint.setColor(color);
        switch (mark) {
            case CLOUD -> {
                canvas.drawRoundRect(12, 49, 88, 75, 13, 13, paint);
                canvas.drawCircle(40, 48, 19, paint);
                canvas.drawCircle(63, 44, 23, paint);
            }
            case FIRE -> {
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
                paint.setColor(0xfff7c88c);
                canvas.drawOval(43, 55, 64, 83, paint);
            }
            case COLD -> {
                paint.setTypeface(Typeface.create("monospace", Typeface.BOLD));
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setTextSize(37);
                canvas.drawText("©LD", 50, 63, paint);
            }
            case SUN -> {
                canvas.drawCircle(50, 50, 24, paint);
                paint.setStrokeWidth(4);
                paint.setStrokeCap(Paint.Cap.ROUND);
                for (int i = 0; i < 8; i++) {
                    canvas.drawLine(50, 9, 50, 17, paint);
                    canvas.rotate(45, 50, 50);
                }
            }
        }
        canvas.restore();
    }
}
