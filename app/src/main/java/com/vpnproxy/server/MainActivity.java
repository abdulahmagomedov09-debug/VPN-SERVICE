package com.vpnproxy.server;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;
import android.graphics.drawable.GradientDrawable;

public class MainActivity extends Activity {

    int blue = Color.rgb(25,145,255);
    int background = Color.rgb(5,16,32);
    TextView status;
    boolean connected = false;

    GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        return t;
    }

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setGravity(Gravity.CENTER);
        root.setPadding(25,35,25,25);
        root.setBackgroundColor(background);

        TextView title = text("🛡 VPN ПРОКСИ СЕРВЕР",22,Color.WHITE);
        title.setTypeface(null,Typeface.BOLD);
        root.addView(title);

        TextView subtitle = text("БЫСТРО • НАДЁЖНО • БЕЗОПАСНО",12,blue);
        root.addView(subtitle);

        Space space = new Space(this);
        root.addView(space,new LinearLayout.LayoutParams(1,55));

        status = text("VPN ОТКЛЮЧЁН",20,Color.WHITE);
        root.addView(status);

        Space gap = new Space(this);
        root.addView(gap,new LinearLayout.LayoutParams(1,25));

        Button connect = new Button(this);
        connect.setText("ВКЛЮЧИТЬ VPN");
        connect.setTextColor(Color.WHITE);
        connect.setBackground(shape(blue,100));
        root.addView(connect,new LinearLayout.LayoutParams(
            -1,65));

        connect.setOnClickListener(v -> {
            connected = !connected;
            status.setText(connected ?
                "ИНТЕРФЕЙС: ВКЛЮЧЁН" : "VPN ОТКЛЮЧЁН");
            connect.setText(connected ?
                "ОТКЛЮЧИТЬ" : "ВКЛЮЧИТЬ VPN");
        });

        Space gap2 = new Space(this);
        root.addView(gap2,new LinearLayout.LayoutParams(1,35));

        TextView server = text("🌍 Выбор сервера\nАвтоматически",17,Color.WHITE);
        server.setBackground(shape(Color.rgb(15,35,60),25));
        root.addView(server,new LinearLayout.LayoutParams(-1,85));

        Space gap3 = new Space(this);
        root.addView(gap3,new LinearLayout.LayoutParams(1,15));

        TextView tariff = text("💎 МОЯ ПОДПИСКА\nТарифы и оплата",17,Color.WHITE);
        tariff.setBackground(shape(Color.rgb(15,35,60),25));
        root.addView(tariff,new LinearLayout.LayoutParams(-1,85));

        setContentView(root);
    }
}
