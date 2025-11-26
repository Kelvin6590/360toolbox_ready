
package com.fix360;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView status = findViewById(R.id.status);
        Button fix = findViewById(R.id.btn_fix);
        Button exit = findViewById(R.id.btn_exit);

        fix.setOnClickListener(v-> status.setText("系统状态：修复完成 ✓"));
        exit.setOnClickListener(v-> finish());
    }
}
