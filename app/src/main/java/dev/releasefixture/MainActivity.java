package dev.releasefixture;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;

public final class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView label = new TextView(this);
        label.setGravity(Gravity.CENTER);
        label.setTextSize(24);
        label.setText(getApplicationInfo().labelRes);
        setContentView(label);
    }
}
