
package com.vpnproxy.server;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(30, 30, 30, 30);
        root.setBackgroundColor(Color.rgb(7, 20, 38));

        TextView title = new TextView(this);
        title.setText("VPN ПРОКСИ СЕРВЕР");
        title.setTextColor(Color.WHITE);
        title.setTextSize(25);
        title.setGravity(Gravity.CENTER);

        status = new TextView(this);
        status.setText("VPN отключён");
        status.setTextColor(Color.WHITE);
        status.setTextSize(18);
        status.setGravity(Gravity.CENTER);
        status.setPadding(10, 40, 10, 40);

        TextView servers = new TextView(this);
        servers.setText("🌍 ВЫБРАТЬ СТРАНУ");
        servers.setTextColor(Color.WHITE);
        servers.setTextSize(18);
        servers.setGravity(Gravity.CENTER);
        servers.setPadding(20, 25, 20, 25);
        servers.setBackgroundColor(Color.rgb(20, 80, 150));
        servers.setOnClickListener(v -> showServers());

        root.addView(title);
        root.addView(status);
        root.addView(servers);

        setContentView(root);
    }

    private void showServers() {
        String[] countries = {
            "🇩🇪 Германия",
            "🇳🇱 Нидерланды",
            "🇫🇮 Финляндия",
            "🇷🇺 Россия",
            "🇺🇸 США",
            "🇬🇧 Великобритания",
            "🇫🇷 Франция",
            "🇹🇷 Турция",
            "🇵🇱 Польша",
            "🇨🇭 Швейцария",
            "🇸🇪 Швеция",
            "🇳🇴 Норвегия",
            "🇮🇹 Италия",
            "🇪🇸 Испания",
            "🇯🇵 Япония",
            "🇸🇬 Сингапур",
            "🇨🇦 Канада",
            "🇦🇹 Австрия",
            "🇧🇪 Бельгия",
            "🇨🇿 Чехия"
        };

        new AlertDialog.Builder(this)
            .setTitle("🌍 ВЫБЕРИ СТРАНУ")
            .setItems(countries, (dialog, which) -> {
                status.setText("Выбрана страна:\n" + countries[which]
                    + "\n\nVPN пока не подключён");
            })
            .setNegativeButton("Закрыть", null)
            .show();
    }
}

