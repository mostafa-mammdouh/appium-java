package example.catalog.mobile;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public final class CatalogActivity extends Activity {
    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        int padding = Math.round(32 * getResources().getDisplayMetrics().density);
        content.setPadding(padding, padding, padding, padding);

        TextView heading = new TextView(this);
        heading.setText("Book Catalog");
        heading.setTextSize(24);

        Button browse = new Button(this);
        browse.setText("Browse books");
        browse.setContentDescription("Browse books");

        TextView book = new TextView(this);
        book.setText("Moonlight Atlas");
        book.setContentDescription("Catalog book");
        book.setVisibility(View.GONE);
        browse.setOnClickListener(view -> book.setVisibility(View.VISIBLE));

        content.addView(heading);
        content.addView(browse);
        content.addView(book);
        setContentView(content);
    }
}
