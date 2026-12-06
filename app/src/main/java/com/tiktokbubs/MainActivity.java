package com.tiktokbubs;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public final class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.TRANSPARENT);
        getWindow().setNavigationBarColor(Color.TRANSPARENT);
        setContentView(new BubsView());
    }

    private final class BubsView extends View {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final List<ChatMessage> messages = new ArrayList<>();
        private float density;
        private float downX;
        private float downY;
        private float panelX = 36;
        private float panelY = 36;
        private float bubbleX = 720;
        private float bubbleY = 158;
        private boolean panelVisible = true;
        private boolean filterOn = false;
        private boolean draggingPanel = false;
        private boolean draggingBubble = false;
        private int scrollOffset = 0;

        BubsView() {
            super(MainActivity.this);
            density = getResources().getDisplayMetrics().density;
            setFocusable(true);
            messages.add(new ChatMessage("MiraVR", "that sunset is unreal", "Twitch", 0xFFB7A5FF));
            messages.add(new ChatMessage("bubs_fan", "hello from quest!", "Discord", 0xFFFF8FD9));
            messages.add(new ChatMessage("Kaito", "clip that moment", "TikTok LIVE", 0xFF77E7FF));
            messages.add(new ChatMessage("Nova", "what are we playing next?", "Twitch", 0xFFFFC27D));
        }

        private float d(float value) { return value * density; }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float w = getWidth();
            float h = getHeight();
            paint.setStyle(Paint.Style.FILL);
            paint.setShader(null);
            canvas.drawColor(Color.rgb(12, 9, 27));

            // Subtle liquid-glass ambient glow.
            paint.setColor(0x332D1269);
            canvas.drawCircle(w * .82f, h * .12f, d(250), paint);
            paint.setColor(0x222D8EAF);
            canvas.drawCircle(w * .12f, h * .9f, d(220), paint);

            if (panelVisible) {
                drawPanel(canvas, panelX, panelY, Math.min(w - d(72), d(590)), Math.min(h - d(72), d(500)));
                drawBubble(canvas, bubbleX, bubbleY, "LIVE", "4 new messages");
            } else {
                drawPill(canvas, d(24), d(24), "BUBS  ·  SHOW");
            }
        }

        private void drawPanel(Canvas c, float x, float y, float width, float height) {
            RectF panel = new RectF(d(x), d(y), d(x) + width, d(y) + height);
            paint.setColor(0xCC1D1638);
            c.drawRoundRect(panel, d(28), d(28), paint);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(d(1.5f));
            paint.setColor(0x66FF8CEB);
            c.drawRoundRect(panel, d(28), d(28), paint);
            paint.setStyle(Paint.Style.FILL);

            text(c, "TIKTOK BUBS", x + d(26), y + d(38), d(16), 0xFFFFFFFF, true);
            text(c, "VR CHAT OVERLAY", x + d(26), y + d(60), d(11), 0xFFAFA3CE, false);
            drawButton(c, x + width - d(92), y + d(20), d(68), d(34), filterOn ? "FILTER ON" : "FILTER", 0xFF6C36A5);
            drawButton(c, x + width - d(166), y + d(20), d(66), d(34), "HIDE", 0xFF392A68);

            float cardY = y + d(84);
            drawConnection(c, x + d(22), cardY, width - d(44), "Twitch", "NOT CONNECTED", 0xFF8E6BFF);
            drawConnection(c, x + d(22), cardY + d(58), width - d(44), "Discord", "NOT CONNECTED", 0xFF59C7FF);
            drawConnection(c, x + d(22), cardY + d(116), width - d(44), "TikFinity Mobile", "AUDIO ONLY · TEXT BRIDGE UNAVAILABLE", 0xFFFF69C9);

            float listY = cardY + d(188);
            text(c, "RECENT CHAT", x + d(24), listY, d(11), 0xFFB7ACD4, true);
            int visible = 3;
            for (int i = 0; i < visible && i + scrollOffset < messages.size(); i++) {
                ChatMessage m = messages.get(i + scrollOffset);
                drawMessage(c, x + d(22), listY + d(14) + i * d(54), width - d(44), m);
            }
            text(c, "DRAG THE PANEL OR BUBBLE TO POSITION  ·  SWIPE TO SCROLL", x + d(24), y + height - d(20), d(9), 0xFF8E83AD, false);
        }

        private void drawConnection(Canvas c, float x, float y, float width, String name, String status, int accent) {
            paint.setColor(0x44100D25);
            c.drawRoundRect(new RectF(d(x), d(y), d(x) + width, d(y) + d(46)), d(14), d(14), paint);
            paint.setColor(accent);
            c.drawCircle(d(x + 18), d(y + 23), d(6), paint);
            text(c, name, x + d(32), y + d(21), d(13), 0xFFF7F1FF, true);
            text(c, status, x + d(32), y + d(36), d(9), 0xFFBEB3D7, false);
            drawButton(c, x + width - d(72), y + d(8), d(58), d(30), "SET UP", 0x553E2E70);
        }

        private void drawMessage(Canvas c, float x, float y, float width, ChatMessage m) {
            paint.setColor(0x331B1239);
            c.drawRoundRect(new RectF(d(x), d(y), d(x) + width, d(y) + d(46)), d(12), d(12), paint);
            paint.setColor(m.color);
            c.drawCircle(d(x + 16), d(y + 16), d(5), paint);
            text(c, m.user + "  ·  " + m.source, x + d(28), y + d(17), d(10), m.color, true);
            text(c, m.body, x + d(28), y + d(34), d(12), 0xFFEFE8FF, false);
        }

        private void drawBubble(Canvas c, float x, float y, String title, String subtitle) {
            paint.setColor(0xE62A1A4A);
            c.drawRoundRect(new RectF(d(x), d(y), d(x + 220), d(y + 76)), d(24), d(24), paint);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(d(1.5f));
            paint.setColor(0x99FF83DD);
            c.drawRoundRect(new RectF(d(x), d(y), d(x + 220), d(y + 76)), d(24), d(24), paint);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(0xFFFF6FCE);
            c.drawCircle(d(x + 25), d(y + 38), d(8), paint);
            text(c, title, x + d(44), y + d(33), d(14), 0xFFFFFFFF, true);
            text(c, subtitle, x + d(44), y + d(53), d(11), 0xFFD6C9F2, false);
        }

        private void drawPill(Canvas c, float x, float y, String label) {
            paint.setColor(0xE62A1A4A);
            c.drawRoundRect(new RectF(x, y, x + d(145), y + d(42)), d(21), d(21), paint);
            text(c, label, x + d(18), y + d(27), d(11), 0xFFFFFFFF, true);
        }

        private void drawButton(Canvas c, float x, float y, float width, float height, String label, int color) {
            paint.setColor(color);
            c.drawRoundRect(new RectF(d(x), d(y), d(x) + width, d(y) + height), d(12), d(12), paint);
            text(c, label, x + width / density / 2f - label.length() * 2.7f, y + height / density / 2f + 4, d(9), 0xFFF8F2FF, true);
        }

        private void text(Canvas c, String value, float x, float y, float size, int color, boolean bold) {
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(color);
            paint.setTextSize(size);
            paint.setTypeface(bold ? android.graphics.Typeface.DEFAULT_BOLD : android.graphics.Typeface.DEFAULT);
            c.drawText(value, d(x), d(y), paint);
        }

        @Override
        public boolean onTouchEvent(MotionEvent event) {
            float x = event.getX() / density;
            float y = event.getY() / density;
            switch (event.getActionMasked()) {
                case MotionEvent.ACTION_DOWN:
                    downX = x;
                    downY = y;
                    draggingPanel = panelVisible && x >= panelX && x <= panelX + 590 && y >= panelY && y <= panelY + 76;
                    draggingBubble = panelVisible && x >= bubbleX && x <= bubbleX + 220 && y >= bubbleY && y <= bubbleY + 76;
                    return true;
                case MotionEvent.ACTION_MOVE:
                    if (draggingPanel) {
                        panelX = Math.max(8, panelX + x - downX);
                        panelY = Math.max(8, panelY + y - downY);
                        downX = x; downY = y; invalidate();
                    } else if (draggingBubble) {
                        bubbleX = Math.max(8, bubbleX + x - downX);
                        bubbleY = Math.max(8, bubbleY + y - downY);
                        downX = x; downY = y; invalidate();
                    } else if (Math.abs(y - downY) > 18 && panelVisible) {
                        scrollOffset = y < downY ? Math.min(messages.size() - 1, scrollOffset + 1) : Math.max(0, scrollOffset - 1);
                        downY = y; invalidate();
                    }
                    return true;
                case MotionEvent.ACTION_UP:
                    if (!draggingPanel && !draggingBubble && panelVisible) {
                        if (x > panelX + 590 - 180 && y < panelY + 80) {
                            if (x > panelX + 590 - 95) {
                                panelVisible = false;
                            } else {
                                filterOn = !filterOn;
                            }
                            invalidate();
                        } else if (y > panelY + 80 && y < panelY + 260) {
                            Toast.makeText(MainActivity.this, "TikFinity Mobile provides audio/TTS only. Text bubbles require Desktop DAPI.", Toast.LENGTH_LONG).show();
                        }
                    } else if (!panelVisible && x < 190 && y < 80) {
                        panelVisible = true;
                        invalidate();
                    }
                    draggingPanel = false;
                    draggingBubble = false;
                    return true;
                default:
                    return true;
            }
        }
    }

    private static final class ChatMessage {
        final String user;
        final String body;
        final String source;
        final int color;

        ChatMessage(String user, String body, String source, int color) {
            this.user = user;
            this.body = body;
            this.source = source;
            this.color = color;
        }
    }
}
